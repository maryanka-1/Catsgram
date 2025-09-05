package com.example.catsgram.dao;

import com.example.catsgram.model.Message;

import java.util.Collection;

public interface ChatDao {
    public void saveMessage(Message messageRequestDto);
    public int markAsRead(Integer idMessage);
    public Collection<Message> getChat(String userFrom, String userTo);
}
