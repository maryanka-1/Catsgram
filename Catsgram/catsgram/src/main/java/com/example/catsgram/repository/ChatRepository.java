package com.example.catsgram.repository;

import com.example.catsgram.model.Message;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

@Repository
public interface ChatRepository extends JpaRepository <Message, String> {
    @Query("select m from Message m where (m.userFrom.id = ?1 and m.userTo.id = ?2) or (m.userFrom.id = ?2 and m.userTo.id = ?1) order by m.data desc")
    Collection<Message> findChatByUsersIds(String userFrom, String userTo);

    @Modifying
    @Transactional
    @Query("update Message set userRead = true where id=?1")
    public int markAsRead(Long id);
}
