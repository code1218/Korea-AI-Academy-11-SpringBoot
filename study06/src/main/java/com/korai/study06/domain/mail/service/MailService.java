package com.korai.study06.domain.mail.service;

import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    public void sendText() {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo("skjil1218@kakao.com");
        message.setSubject("메일 제목입니다.");
        message.setText("단순 텍스트 메일 내용입니다.");
        mailSender.send(message);
    }

    public void sendHTML() {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
            helper.setFrom(from);
            helper.setTo("skjil1218@kakao.com");
            helper.setSubject("메일 제목입니다.");
            helper.setText("<html><body><button onclick=\"alert('확인 버튼 클릭')\">확인</button></body></html>", true);

            mailSender.send(message);
        } catch (MessagingException e) {
            throw new BusinessException(ErrorCode.FIELD_MAIL_SEND);
        }
    }

}
