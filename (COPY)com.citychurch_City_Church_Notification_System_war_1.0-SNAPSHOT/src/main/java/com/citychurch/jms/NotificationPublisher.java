package com.citychurch.jms;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.jms.JMSContext;
import javax.jms.Topic;

@Stateless
public class NotificationPublisher {

    @Inject
    private JMSContext jmsContext;

    @Resource(lookup = "java:app/jms/NotificationTopic")
    private Topic notificationTopic;

    public void publishNotification(String messageText) {
        if (messageText != null && !messageText.trim().isEmpty()) {
            jmsContext.createProducer().send(notificationTopic, messageText);
        }
    }
}