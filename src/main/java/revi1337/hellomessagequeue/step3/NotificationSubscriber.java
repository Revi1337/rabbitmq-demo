package revi1337.hellomessagequeue.step3;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationSubscriber {

    public static final String NOTIFICATION_DESTINATION = "/topic/notifications";

    private final SimpMessagingTemplate messagingTemplate;

    public NotificationSubscriber(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void subscriber(String message) {
        System.out.println("Received Notification: " + message);
        messagingTemplate.convertAndSend(NOTIFICATION_DESTINATION, message);
    }
}
