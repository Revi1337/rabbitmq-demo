package revi1337.hellomessagequeue.step2;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final WorkQueueProducer workQueueProducer;

    public MessageController(WorkQueueProducer workQueueProducer) {
        this.workQueueProducer = workQueueProducer;
    }

    @PostMapping("/workqueue")
    public String sendMessage(String message, int duration) {
        workQueueProducer.sendWorkQueue(message, duration);
        return "Work queue sent =  " + message + ", (" + duration + ")";
    }
}
