package dev.nelon.wikimedia.rest;

import dev.nelon.wikimedia.stream.WikimediaSteamConsumer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/wikimedia")
@RequiredArgsConstructor
public class WikimediaController {

	private final WikimediaSteamConsumer steamConsumer;
	
	@GetMapping
	public void startPublishing() {
		steamConsumer.consumeStreamAndPublish();
	}
	
}
