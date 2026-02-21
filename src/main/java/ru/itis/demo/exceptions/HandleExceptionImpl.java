/*
package ru.itis.demo.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

public class HandleExceptionImpl implements HandleException{
    private final ResponseEntity<Map<String , Object>> response;
    private final ModelAndView modelAndView;

    public HandleExceptionImpl(ResponseEntity<Map<String , Object>> response, ModelAndView modelAndView) {
        this.response = response;
        this.modelAndView = modelAndView;
    }

    @Override
    public Object getModelAndView() {
        return modelAndView;
    }

    @Override
    public Object getResponseEntity() {
        return response;
    }

    @Override
    public Object getModelAndViewOrResponseEntity(Exception ex, HttpServletRequest request) {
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

    private ResponseEntity<Map<String,Object>> handleAjaxException(Exception ex, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        //response.put("success", false);
        response.put("message", ex.getMessage());
        response.put("status", status.value());
        response.put("available" , false);

        return new ResponseEntity<>(response, status);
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
*/
