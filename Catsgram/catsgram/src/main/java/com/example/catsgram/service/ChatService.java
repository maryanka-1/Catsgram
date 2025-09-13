package com.example.catsgram.service;

import com.example.catsgram.model.Message;
import com.example.catsgram.repository.ChatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatRepository chatRepository;

    public void sendMessage(Message requestDto) {
        chatRepository.save(requestDto);
    }

    public List<Message> getChat(String userFrom, String userTo) {
        return (List<Message>) chatRepository.findChatByUsersIds(userFrom, userTo);
    }

    public boolean chatIsRead(Long idMessage) {
        return chatRepository.markAsRead(idMessage) > 0;
    }

}
