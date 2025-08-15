package org.domination.rocketmq;

import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;


public class Producer {
    public static void main(String[] args) throws Exception {
        DefaultMQProducer producer = new DefaultMQProducer("group1");
        producer.setNamesrvAddr("192.168.5.16:9876");
        producer.start();
        for (int i = 0; i < 10; i++) {
            SendResult sendResult = producer.send(new Message("TopicTest", "TagA", ("Hello RocketMQ " + i).getBytes()));
            System.out.println(sendResult);
        }
        producer.shutdown();
    }
}
