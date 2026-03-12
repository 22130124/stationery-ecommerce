package com.tqk.stationeryecommercebackend.controller;

import com.tqk.stationeryecommercebackend.dto.request.AvatarUpdateRequest;
import com.tqk.stationeryecommercebackend.dto.request.ProfileUpdateRequest;
import com.tqk.stationeryecommercebackend.dto.response.ProfileResponse;
import com.tqk.stationeryecommercebackend.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profiles")
@RequiredArgsConstructor
public class ProfileController {
    private final ProfileService profileService;

    @GetMapping("/current")
    public ResponseEntity<?> getCurrenProfile(Authentication authentication) {
        Integer accountId = (Integer) authentication.getPrincipal();
        ProfileResponse profile = profileService.getProfileResponseByAccountId(accountId);
        return ResponseEntity.ok(profile);
    }

    @GetMapping("/by-account/{accountId}")
    public ResponseEntity<?> getProfileByAccountId(@PathVariable Integer accountId) {
        ProfileResponse profile = profileService.getProfileResponseByAccountId(accountId);
        return ResponseEntity.ok(profile);
    }

    @PutMapping
    public ResponseEntity<?> updateProfile(Authentication authentication, @RequestBody ProfileUpdateRequest request){
        Integer accountId = (Integer) authentication.getPrincipal();
        ProfileResponse profile = profileService.updateProfle(accountId, request);
        return ResponseEntity.ok(profile);
    }

    @PutMapping("/avatar")
    public ResponseEntity<?> updateAvatar(Authentication authentication, @RequestBody AvatarUpdateRequest request) {
        Integer accountId = (Integer) authentication.getPrincipal();
        ProfileResponse profile = profileService.updateAvatar(accountId, request);
        return ResponseEntity.ok(profile);
    }

    @PostMapping
    public ResponseEntity<?> createProfile(@RequestBody Integer accountId) {
        profileService.createProfile(accountId);
        return ResponseEntity.ok().build();
    }
}
