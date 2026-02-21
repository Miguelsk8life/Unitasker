package ru.itis.demo.exceptions;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.json.MappingJackson2JsonView;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ModelAndView handleException(Exception ex, HttpServletRequest request){
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        if (ex instanceof CustomException) {
            status = ((CustomException) ex).getStatus();
        }

        if (isAjax(request)) {
            return handleAjaxException(ex, status);
        } else {
            return handleNormalException(ex, status);
        }
    }

    private boolean isAjax(HttpServletRequest request) {
        return "XMLHttpRequest".equals(request.getHeader("X-Requested-With"));
    }

    private ModelAndView handleAjaxException(Exception ex, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", ex.getMessage());
        response.put("status", status.value());
        response.put("available", false);

        ModelAndView mav = new ModelAndView();
        mav.addAllObjects(response);
        mav.setStatus(status);
        mav.setView(new MappingJackson2JsonView());

        return mav;
    }

    private ModelAndView handleNormalException(Exception ex, HttpStatus status) {
        ModelAndView mav = new ModelAndView();
        mav.addObject("errorMessage", ex.getMessage());
        mav.addObject("statusCode", status.value());
        mav.setViewName("error/custom");
        mav.setStatus(status);

        return mav;
    }

}