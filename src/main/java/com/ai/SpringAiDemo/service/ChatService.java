package com.ai.SpringAiDemo.service;

import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    @Autowired
    private ChatModel chatModel;

    //  BASIC PROMPT
    public String getResponse(String prompt) {
        return chatModel.call(prompt);
    }

    //  PROMPT WITH OPTIONS
    public String getResponseOptions(String prompt) {

        OpenAiChatOptions options = OpenAiChatOptions.builder()
                .model("gpt-4o")
                .temperature(0.4)
                .build();

        Prompt p = new Prompt(new UserMessage(prompt), options);

        return chatModel.call(p)
                .getResult()
                .getOutput()
                .getText();
    }
}
