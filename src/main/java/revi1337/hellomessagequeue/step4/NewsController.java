package revi1337.hellomessagequeue.step4;

import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
public class NewsController {

    private final NewsPublisher newsPublisher;

    public NewsController(NewsPublisher newsPublisher) {
        this.newsPublisher = newsPublisher;
    }

    @MessageMapping("/subscribe") // 클라이언트가 /app/subscribe 로 보내면 /app 을 떼고 여기로 매칭 (/app은 WebSocketConfig에 등록한 setApplicationDestinationPrefixes 경로)
    public void handleSubscribe(@Header("newsType") String newsType) {
        System.out.println("[#] newsType: " + newsType);
        String newsMessage = newsPublisher.publish(newsType);
        System.out.println("# newsMessage: " + newsMessage);
    }
}
