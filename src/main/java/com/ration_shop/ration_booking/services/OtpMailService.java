package com.ration_shop.ration_booking.services;

import com.azure.identity.ClientSecretCredential;
import com.azure.identity.ClientSecretCredentialBuilder;
import com.microsoft.graph.models.*;
import com.microsoft.graph.requests.GraphServiceClient;
import com.microsoft.graph.authentication.TokenCredentialAuthProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OtpMailService {

    private final GraphServiceClient<?> graphClient;
    private final String senderEmail;

    public OtpMailService(
            @Value("${azure.client-id}") String clientId,
            @Value("${azure.tenant-id}") String tenantId,
            @Value("${azure.client-secret}") String clientSecret,
            @Value("${azure.scope}") String scope,
            @Value("${azure.sender-email}") String senderEmail
    ) {
        this.senderEmail = senderEmail;

        // ✅ Use Azure Identity to get tokens automatically
        ClientSecretCredential clientSecretCredential = new ClientSecretCredentialBuilder()
                .clientId(clientId)
                .tenantId(tenantId)
                .clientSecret(clientSecret)
                .build();

        TokenCredentialAuthProvider authProvider =
                new TokenCredentialAuthProvider(List.of(scope), clientSecretCredential);

        this.graphClient = GraphServiceClient
                .builder()
                .authenticationProvider(authProvider)
                .buildClient();
    }

    public void sendOtpEmail(String recipient, String otp) {
        Message message = new Message();
        message.subject = "Your OTP Code";

        ItemBody body = new ItemBody();
        body.contentType = BodyType.TEXT;
        body.content = "Your OTP is: " + otp;
        message.body = body;

        Recipient toRecipient = new Recipient();
        EmailAddress emailAddress = new EmailAddress();
        emailAddress.address = recipient;
        toRecipient.emailAddress = emailAddress;
        message.toRecipients = java.util.Arrays.asList(toRecipient);

        // ✅ Use sender mailbox instead of `.me()`
        try {
            graphClient.users(senderEmail)
                .sendMail(UserSendMailParameterSet
                    .newBuilder()
                    .withMessage(message)
                    .withSaveToSentItems(false)
                    .build())
                .buildRequest()
                .post();

            System.out.println("✅ OTP mail sent to: " + recipient);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("❌ Failed to send OTP: " + e.getMessage());
        }
        
    }
}
