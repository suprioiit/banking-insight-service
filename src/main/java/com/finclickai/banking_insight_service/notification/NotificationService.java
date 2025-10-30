package com.finclickai.banking_insight_service.notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service

public class NotificationService {
    private final JavaMailSender mailSender;
    @Autowired
    NotificationService(JavaMailSender mailSender){
        this.mailSender=mailSender;
    }

    public void sendLoanInterestMail(String to, String userName, String loanType) {
        String subject = "Thank You for Exploring Our Loan Options";

        String message = String.format(
            """
            Dear ,

            Thank you for showing interest in our services.
            We noticed that you recently interacted with our loan application section, and we’d love to assist you further.

            Here are your next steps:

            ✅ Check Eligibility: Instantly know how much you can borrow based on your profile.
            📄 Upload Documents: Complete your application securely online.
            🔍 Track Status: Monitor your application anytime using your registered email or mobile number.

            💥 Exclusive Offer: Apply before November 15, 2025 and enjoy an interest rate starting from 8.25%% p.a. with flexible repayment options.

            If you have any questions, our loan specialists are happy to help.
            📞 Call us: 1800-123-4567
            📧 Email: support@societegenerale.com

            Thank you for choosing Societe Generale.
            We look forward to helping you achieve your financial goals.

            Warm regards,
            Loan Services Team
            Societe Generale
            https://www.societegenerale.com
            """,
            userName, loanType
        );

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(to);
        mailMessage.setSubject(subject);
        mailMessage.setText(message);
        mailSender.send(mailMessage);
    }
}
