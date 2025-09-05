package com.example.catsgram.controller;


import com.example.catsgram.model.Message;
import com.example.catsgram.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/chat")
public class ChatController {
    private final ChatService chatService;

    @PostMapping
    public void sendMessage(@RequestBody Message request){
        log.info(request.toString());
        chatService.sendMessage(request);
    }

    @GetMapping
    public List<Message> getChat(@RequestParam String userFrom,
                                 @RequestParam String userTo){
        log.info("Запрошен чат между {} и {}", userFrom, userTo);
        return chatService.getChat(userFrom, userTo);
    }


    @PatchMapping("/{idMessage}/read")
    public boolean chatIsRead(@PathVariable Long idMessage){
        return chatService.chatIsRead(idMessage);
    }
}
