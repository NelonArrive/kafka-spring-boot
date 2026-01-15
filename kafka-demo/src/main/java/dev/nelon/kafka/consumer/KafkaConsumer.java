package dev.nelon.kafka.consumer;

import dev.nelon.kafka.payload.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumer {
	
	// @KafkaListener(topics = "nelon-string", groupId = "myGroup")
	public void consumeMessage(String message) {
		log.info("Consuming the message from nelon Topic={}", message);
	}
	
	@KafkaListener(topics = "nelon", groupId = "myGroup")
	public void consumeJsonMessage(Student student) {
		log.info("Consuming the student from nelon Topic={}", student.toString());
	}
}
