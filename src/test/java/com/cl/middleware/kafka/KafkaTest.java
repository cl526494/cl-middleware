package com.cl.middleware.kafka;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Properties;

/**
 * 测试 kafka
 * @author lanchen
 * @version [版本号, 2025/10/6]
 * @see [相关类/方法]
 * @since [产品/模块版本]
 */
public class KafkaTest {

    private static final String BOOTSTRAP_SERVERS = "localhost:9092";

    @Test
    @DisplayName("发送Kafka消息")
    public void testProducer(){
        KafkaProducer producer = new KafkaProducer(getProperties());
        producer.send(new ProducerRecord("test", "hello kafka"));
    }

    @Test
    @DisplayName("消费Kafka消息")
    public void testConsumer(){

    }


    public Properties getProperties(){
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP_SERVERS);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.ACKS_CONFIG, "all");
        props.put(ProducerConfig.RETRIES_CONFIG, 1);
        return props;
    }


}
