package dev.nelon.wikimedia.stream;

import dev.nelon.wikimedia.producer.WikimediaProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@Slf4j
public class WikimediaSteamConsumer {
	
	private final WebClient webClient;
	private final WikimediaProducer producer;
	
	
	public WikimediaSteamConsumer(WebClient.Builder webClientBuilder, WikimediaProducer producer) {
		this.webClient = webClientBuilder.baseUrl("https://stream.wikimedia.org/v2").build();
		this.producer = producer;
	}
	
	public void consumeStreamAndPublish() {
		webClient.get()
			.uri("/stream/recentchange")
			.retrieve()
			.bodyToFlux(String.class)
			.subscribe(producer::sendMessage);
	}
	
}
