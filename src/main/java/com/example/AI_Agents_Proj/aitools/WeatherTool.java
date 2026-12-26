package com.example.AI_Agents_Proj.aitools;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Slf4j
public class WeatherTool {

    private final RestClient restClient;
    private final String apiKey;

    public WeatherTool(RestClient.Builder builder, @Value("${weather.api.key}") String apiKey) {
        this.restClient = builder.baseUrl("https://api.weatherapi.com/v1").build();
        this.apiKey = apiKey;
    }

    @Tool(description = """
            This tool provides weather information for a given location.
            It takes one parameter: the location (city name or coordinates).
            The tool returns the current weather conditions for that location.
            """)
    public String getWeather(
            @ToolParam(description = "The city for which to get weather information") String city) {

        log.info("WeatherTool called with city: {}", city);
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                .path("/current.json")
                        .queryParam("key", apiKey)
                        .queryParam("q", city)
                        .build())
                .retrieve()
                .body(String.class);

    }


}
