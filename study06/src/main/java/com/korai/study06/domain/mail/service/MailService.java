package com.korai.study06.domain.mail.service;

import com.korai.study06.global.exception.BusinessException;
import com.korai.study06.global.exception.ErrorCode;
import com.korai.study06.global.util.jwt.JwtProvider;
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
    private final JwtProvider jwtProvider;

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

    public void sendSignupEmailVerified(String to, int userId) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject("SpringStudy사이트 회원가입 인증");

            StringBuilder html = new StringBuilder();

            html.append("<html>");
            html.append("<head>");
            html.append("</head>");
            html.append("<body>");

            html.append("<div>");
            html.append("<h1>SpringStudy사이트 회원가입 인증</h1>");
            html.append("<a href=\"http://localhost:8080/api/auth/email?token=");
            html.append(jwtProvider.createEmailVerifiedToken(userId));
            html.append("\">인증하기</a>");
            html.append("</div>");

            html.append("</body>");
            html.append("</html>");

            helper.setText(html.toString(), true);

            mailSender.send(message);
        } catch (MessagingException e) {
            throw new BusinessException(ErrorCode.FIELD_MAIL_SEND);
        }
    }

}
