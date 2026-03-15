package com.example.demootelconsumer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bank/users/v1")
public class UserApi {

    private final UserService userService;
    private final Logger log = LogManager.getLogger(getClass());

    public UserApi(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) throws InterruptedException {
        try {
            var user = userService.getUser(id);
//            Thread.sleep(3000);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (RuntimeException e) {
            log.error("handling getUser by id: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
