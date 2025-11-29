package com.ai.SpringAiDemo.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Service
public class RecipeService {
    @Autowired
    private ChatModel chatModel;

    public String createRecipe(String ingredients,
                               String cuisine,
                               String dietaryRestrictions){

        var template = """
                I want to create a recipe using the following requirements: {ingredients}.
                The cuisine type I prefer is {cuisine},
                Please consider the following  dietary restrictions: {dietaryRestrictions}.
                Please provide me with a detailed recipe including title,
                list of ingredients, and cooking instructions
                """;

        PromptTemplate promptTemplate= new PromptTemplate(template);
        Map<String, Object> params = Map.of(
                "ingredients",ingredients,
                "cuisine",cuisine,
                "dietaryRestrictions",dietaryRestrictions
        );

        Prompt prompt =promptTemplate.create(params);
      return chatModel.call(prompt).getResult().getOutput().getText();
    }


}
