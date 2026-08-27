package com.citychurch.jms;

import com.citychurch.websocket.NotificationEndpoint;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;

@MessageDriven(activationConfig = {
    @ActivationConfigProperty(
        propertyName = "destinationType", 
        propertyValue = "javax.jms.Topic"
    ),
    @ActivationConfigProperty(
        propertyName = "destinationLookup", 
        propertyValue = "java:app/jms/NotificationTopic"
    )
})
public class NotificationMDB implements MessageListener {

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof TextMessage) {
                TextMessage textMessage = (TextMessage) message;
                String content = textMessage.getText();
                // Relays received JMS announcement directly to WebSockets
                NotificationEndpoint.broadcastMessage(content);
            }
        } catch (JMSException e) {
            System.err.println("Error processing JMS message: " + e.getMessage());
        }
    }
}