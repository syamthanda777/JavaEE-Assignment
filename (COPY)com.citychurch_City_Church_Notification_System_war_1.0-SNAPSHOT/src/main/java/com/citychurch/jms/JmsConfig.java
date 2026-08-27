package com.citychurch.jms;

import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.jms.JMSConnectionFactoryDefinition;
import javax.jms.JMSDestinationDefinition;

@JMSConnectionFactoryDefinition(
    name = "java:app/jms/ChurchConnectionFactory",
    interfaceName = "javax.jms.ConnectionFactory"
)
@JMSDestinationDefinition(
    name = "java:app/jms/NotificationTopic",
    interfaceName = "javax.jms.Topic",
    destinationName = "NotificationTopic"
)
@Singleton
@Startup
public class JmsConfig {
}