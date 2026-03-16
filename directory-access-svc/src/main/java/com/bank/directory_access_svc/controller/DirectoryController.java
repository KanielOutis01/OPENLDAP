package com.bank.directory_access_svc.controller;

import com.bank.directory_access_svc.model.PartnerUser;
import com.bank.directory_access_svc.service.LdapUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/directory")
public class DirectoryController {

    @Autowired
    private LdapUserService ldapUserService;

    @PostMapping("/users")
    public ResponseEntity<String> createUser(@RequestBody PartnerUser user) {
        ldapUserService.createUser(user);
        return ResponseEntity.status(201).body("User created: " + user.getUid());
    }

    @GetMapping("/users/{uid}")
    public ResponseEntity<PartnerUser> getUser(
            @PathVariable String uid,
            @RequestParam String org) {
        PartnerUser user = ldapUserService.getUser(uid, org);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/users/{uid}")
    public ResponseEntity<String> deleteUser(
            @PathVariable String uid,
            @RequestParam String org) {
        ldapUserService.deleteUser(uid, org);
        return ResponseEntity.ok("User deleted: " + uid);
    }

    @PostMapping("/auth")
    public ResponseEntity<String> authenticate(
            @RequestBody Map<String, String> creds) {
        boolean valid = ldapUserService.authenticate(
                creds.get("uid"),
                creds.get("organization"),
                creds.get("password")
        );
        return valid
                ? ResponseEntity.ok("AUTHENTICATED")
                : ResponseEntity.status(401).body("INVALID CREDENTIALS");
    }
}