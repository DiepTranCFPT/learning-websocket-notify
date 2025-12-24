package com.example.notifywebsocket.controller;

import com.example.notifywebsocket.dto.NotificationPayload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/demo")
public class NotifyController {

    private final SimpMessagingTemplate template;

    public NotifyController(SimpMessagingTemplate template) {
        this.template = template;
    }

    @PostMapping("/submit")
    public String submit(@RequestParam String studentId, @RequestParam String parentId) {

        NotificationPayload payload = new NotificationPayload(
                "EXAM_SUBMITTED",
                studentId,
                "Học sinh " + studentId + " đã nộp bài!"
        );

        template.convertAndSendToUser(parentId, "/queue/notifications", payload);
        return "sent to " + parentId;
    }
}

