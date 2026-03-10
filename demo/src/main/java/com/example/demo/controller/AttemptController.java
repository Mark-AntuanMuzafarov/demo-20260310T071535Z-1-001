package com.example.demo.controller;

import com.example.demo.repository.model.AttemptEntity;
import com.example.demo.repository.model.AttemptInfo;
import com.example.demo.repository.model.AttemptRepository;
import com.example.demo.repository.model.UserEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AttemptController {
    private final AttemptRepository attemptRepository;
    public AttemptController(AttemptRepository attemptRepository) {
        this.attemptRepository = attemptRepository;
    }
    /*@PostMapping("/users")
    public ResponseEntity<UserInfo> createUser(@RequestBody UserInfo userInfo) {
        UserEntity savedUser = userRepository.save(new UserEntity(userInfo.getFirstName(), userInfo.getLastName()));
        return ResponseEntity.ok(new UserInfo(savedUser.getId(), userInfo.getFirstName(), userInfo.getLastName()));
    }*/
    @PostMapping("/number")
    public ResponseEntity<AttemptInfo> createUser(@RequestParam int num) {
        AttemptInfo attemptInfo = new AttemptInfo(num);
        AttemptEntity savedUser = attemptRepository.save(new AttemptEntity(attemptInfo.getNum(), attemptInfo.getBik(), attemptInfo.getCow()));
        return ResponseEntity.ok(attemptInfo);
    }

    @PutMapping("/number")
    public ResponseEntity<void> reSTART() {
        attemptRepository.deleteAll();
        AttemptInfo.newNumber();
    }
}
