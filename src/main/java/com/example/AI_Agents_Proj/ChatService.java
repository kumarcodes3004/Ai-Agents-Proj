package com.example.AI_Agents_Proj;


import com.example.AI_Agents_Proj.aitools.CalculatorTool;
import com.example.AI_Agents_Proj.aitools.CurrencyExchangeTool;
import com.example.AI_Agents_Proj.aitools.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {

    private final CalculatorTool calculatorTool;
    private final ChatClient chatClient;
    private final WeatherTool weatherTool;
    private final CurrencyExchangeTool currencyExchangeTool;
    private final List<Message> history = new ArrayList<>();

    public ChatService(CalculatorTool calculatorTool, ChatClient.Builder chatClientBuilder, WeatherTool weatherTool, CurrencyExchangeTool currencyExchangeTool) {
        this.calculatorTool = calculatorTool;
        this.chatClient = chatClientBuilder.build();
        this.weatherTool = weatherTool;
        this.currencyExchangeTool = currencyExchangeTool;
    }

    private static final String SYSTEM_PROMPT = """
             Follow these rules:
              1. For arithmetic calculations, ALWAYS use the calculator tool.
              2. For current weather, ALWAYS use the currentWeather tool.
              3. For currency conversion or exchange rates, ALWAYS use the convertCurrency tool.
              4. You may call multiple tools when solving a multi-step request.
              5. After receiving tool results, explain the answer naturally.
              6. Never invent current weather or exchange-rate information.
            """;


    public String chat(String message) {

        //USER role
        history.add(new UserMessage(message));

        //System + conversation history
        String response = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                .tools(calculatorTool, weatherTool, currencyExchangeTool)
                .call()
                .content();

        //ASSISTANT role
        history.add(new AssistantMessage(response));

        return response;


    }


}
