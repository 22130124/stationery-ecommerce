package com.tqk.stationeryecommercebackend.service;

import com.tqk.stationeryecommercebackend.exception.auth.ExceptionCode;
import com.tqk.stationeryecommercebackend.model.Account;
import com.tqk.stationeryecommercebackend.model.EmailVerificationToken;
import com.tqk.stationeryecommercebackend.repository.AccountRepository;
import com.tqk.stationeryecommercebackend.repository.EmailVerificationTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmailVerificationService {

    private final EmailVerificationTokenRepository tokenRepository;
    private final AccountRepository accountRepository;
    private final EmailSenderService emailSenderService;
    private final ProfileService profileService;

    // Hàm xử lý gửi email xác nhận
    public void sendVerificationEmail(Account account) {
        String token = UUID.randomUUID().toString();

        EmailVerificationToken verificationToken = new EmailVerificationToken();
        verificationToken.setToken(token);
        verificationToken.setAccount(account);
        verificationToken.setExpiryDate(LocalDateTime.now().plusHours(24)); // token 24h
        tokenRepository.save(verificationToken);

        String verificationUrl = "http://localhost:3000/verify?token=" + token;
        emailSenderService.send(account.getEmail(), "Xác thực email của bạn",
                "Click link để kích hoạt tài khoản: " + verificationUrl);
    }

    // Hàm xử lý xác minh token
    public void verifyAccount(String token) {
        EmailVerificationToken verificationToken = tokenRepository.findByToken(token)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.UNAUTHORIZED, ExceptionCode.EMAIL_TOKEN_INVALID.name()));

        if (verificationToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ExceptionCode.EMAIL_TOKEN_EXPIRED.name());
        }

        Account account = verificationToken.getAccount();
        account.setVerified(true);
        accountRepository.save(account);

        // Tạo một profile mới
        profileService.createProfile(account);

        tokenRepository.delete(verificationToken);
    }
}
