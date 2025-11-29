package com.ai.SpringAiDemo.controller;

import com.ai.SpringAiDemo.service.ChatService;
import com.ai.SpringAiDemo.service.ImageService;
import com.ai.SpringAiDemo.service.RecipeService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class GenAIController {
   @Autowired
    private ChatService chatService;
    @Autowired
    private ImageService imageService;

    @Autowired
    private RecipeService recipeService;

    @GetMapping("ask-ai")
   public String getResponse(@RequestParam String prompt){
       return chatService.getResponse(prompt);
   }

   @GetMapping("ask-ai-options")
    public String getResponseOptions(String prompt){
       return chatService.getResponseOptions(prompt);
    }


    //    FOR ONE IMAGE

//    @GetMapping("generate-image")
//    public void generateImages(HttpServletResponse response, @RequestParam String prompt) throws IOException {
//        ImageResponse imageResponse= imageService.generateImage(prompt);
//       String imageUrl = imageResponse.getResult().getOutput().getUrl();
//
//        response.sendRedirect(imageUrl);
//    }



    // FOR MULTIPLE IMAGES

//    @GetMapping("generate-image")
//    public List<String>  generateImage(HttpServletResponse response, @RequestParam String prompt){
//        ImageResponse imageResponse =imageService.generateImage(prompt);
//
//      List<String> imageUrls = imageResponse.getResults().stream()
//                .map(result ->result.getOutput().getUrl())
//                .toList();
//      return imageUrls;
//    }
//

    // FOR GETTING ALL THE PARAMETER FROM USER

    @GetMapping("generate-image")
    public List<String>  generateImage(HttpServletResponse response,
                                       @RequestParam String prompt ,
                                       @RequestParam(defaultValue = "hd") String quality,
                                       @RequestParam(defaultValue = "1") int n,
                                       @RequestParam(defaultValue = "1024") int width,
                                       @RequestParam(defaultValue = "1024") int height) throws IOException {
        ImageResponse imageResponse =imageService.generateImage(prompt,quality,n,width,height);

        List<String> imageUrls = imageResponse.getResults().stream()
                .map(result ->result.getOutput().getUrl())
                .toList();
        return imageUrls;
    }


    @GetMapping("recipe-creator")
    public String generateRecipeCreator(@RequestParam String ingredients,
                                        @RequestParam(defaultValue = "any") String cuisine ,
                                        @RequestParam(defaultValue ="" ) String dietaryRestriction){

         return recipeService.createRecipe(ingredients,cuisine,dietaryRestriction);
    }


}
