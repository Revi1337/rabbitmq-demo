package revi1337.hellomessagequeue.step3;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class StompController {

    private final SimpMessagingTemplate messagingTemplate;

    public StompController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/send") // 클라이언트가 /app/send 로 보내면 /app 을 떼고 여기로 매칭 (/app은 WebSocketConfig에 등록한 setApplicationDestinationPrefixes 경로)
    public void sendMessage(NotificationMessage notificationMessage) {
        String message = notificationMessage.getMessage();
        System.out.println("[#] message = " + message);
        messagingTemplate.convertAndSend(NotificationSubscriber.NOTIFICATION_DESTINATION, message);
    }
}
