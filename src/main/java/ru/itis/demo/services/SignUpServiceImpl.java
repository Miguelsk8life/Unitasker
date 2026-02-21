package ru.itis.demo.services;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.itis.demo.dto.UserForm;
import ru.itis.demo.exceptions.CustomException;
import ru.itis.demo.exceptions.EmailAlreadyExistsException;
import ru.itis.demo.exceptions.EmailAndUsernameAlreadyExists;
import ru.itis.demo.exceptions.UsernameAlreadyExistsException;
import ru.itis.demo.models.User;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component
public class SignUpServiceImpl implements SignUpService {
    private static final Logger logger = LoggerFactory.getLogger(SignUpServiceImpl.class);
    private static final Logger errorLogger = LoggerFactory.getLogger("ERROR_LOGGER");

    private final Map<String, String> confirmationCodes = new ConcurrentHashMap<>();
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final MailService mailService;
    private final RoleService roleService;

    public SignUpServiceImpl(UserService userService, PasswordEncoder passwordEncoder,
                             MailService mailService, RoleService roleService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.mailService = mailService;
        this.roleService = roleService;
        logger.info("SignUpServiceImpl initialized");
    }

    @Override
    public void sendEmailWithConfirmationCode(String email) {
        try {
            logger.debug("Trying to send confirmation code to: {}", email);
            String confirmationCode = generateConfirmationCode();
            confirmationCodes.put(email, confirmationCode);
            mailService.sendEmailForConfirm(email, confirmationCode);
            logger.info("Confirmation code sent to: {}", email);
        } catch (Exception e) {
            errorLogger.error("Error sending confirmation code to: {}", email, e);
            throw e;
        }
    }

    @Override
    public boolean saveUser(UserForm userForm){

        if (userService.existsUserByUsername(userForm.getUsername()) && userService.existsUserByEmail(userForm.getEmail())) {
            throw new EmailAndUsernameAlreadyExists(userForm.getEmail(), userForm.getUsername());
        }
        else if (userService.existsUserByUsername(userForm.getUsername()) && !userService.existsUserByEmail(userForm.getEmail())) {
            throw new UsernameAlreadyExistsException(userForm.getUsername());
        }
        else if (!userService.existsUserByUsername(userForm.getUsername()) && userService.existsUserByEmail(userForm.getEmail())) {
            throw new EmailAlreadyExistsException(userForm.getEmail());
        }

        try {
            logger.debug("Trying to save user: {}", userForm.getUsername());
            User user = User.builder()
                    .username(userForm.getUsername())
                    .name(userForm.getName())
                    .lastname(userForm.getLastname())
                    .email(userForm.getEmail())
                    .password(passwordEncoder.encode(userForm.getPassword()))
                    .build();

            userService.saveUser(user);
            roleService.addRoleToUser(userForm.getUsername(), "USER");
            sendEmailWithConfirmationCode(userForm.getEmail());

                logger.info("User successfully saved: {}", userForm.getUsername());
            return true;
        } catch (Exception e) {
            errorLogger.error("Error while saving user: {}", userForm.getUsername(), e);
            throw e;
        }
    }

    @Override
    public boolean verifyConfirmationCode(String email, String code) {
        try {
            logger.debug("Checking code for: {}", email);
            String storedCode = confirmationCodes.get(email);
            if (storedCode != null && storedCode.equals(code)) {
                userService.findUserByEmail(email).ifPresent(user -> {
                    user.setVerified(true);
                    userService.saveUser(user);
                    confirmationCodes.remove(email);
                });
                    logger.info("Code verified correctly for: {}", email);
                return true;
            }
            logger.warn("Invalid or not found code for: {}", email);
            return false;
        } catch (Exception e) {
            errorLogger.error("Error checking code for: {}", email, e);
            throw e;
        }
    }

    public String generateConfirmationCode() {
        String code = String.format("%06d", new Random().nextInt(999999));
        logger.debug("Generated code: {}", code);
        return code;
    }
}