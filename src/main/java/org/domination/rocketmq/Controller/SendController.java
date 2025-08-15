package org.domination.rocketmq.Controller;


import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class SendController {
    @Autowired
    RocketMQTemplate rocketMQTemplate;

    @GetMapping("send")
    public String send(String msg) {
        rocketMQTemplate.convertAndSend("test-topic", msg);
        return "success";
    }
}
