package com.example.demootel;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
@RequestMapping("/users/v1")
public class UserApi {

    private final UserService userService;
    private final Logger log = LogManager.getLogger(getClass());

    public UserApi(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        try {
            var user = userService.getUser(id);
            log.info("user found by id: {}", id);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (RuntimeException e) {
            MDC.put("xa", "aaaa");
            MDC.put("xb", "bbbb");
            MDC.put("xc", "cccc");
            String stackTrace = Arrays.toString(Arrays.stream(e.getStackTrace()).limit(20).map(StackTraceElement::toString).toArray());
            String cause = "null";
            if (e.getCause() != null) cause = Arrays.toString(Arrays.stream(e.getCause().getStackTrace()).limit(20).map(StackTraceElement::toString).toArray());
            log.error("getUser by id: {}, errorMessage: {}, stackTrace: {}, cause: {}", id, e.getMessage(), stackTrace, cause);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
