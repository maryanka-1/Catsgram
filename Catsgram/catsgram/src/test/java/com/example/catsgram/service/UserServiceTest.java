package com.example.catsgram.service;

import com.example.catsgram.model.User;
import com.example.catsgram.model.UserState;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


@Transactional
//@Rollback(value = false)
//@SpringJUnitConfig( {PersistanceConfig.class, UserService.class, UserRepository.class})
@SpringBootTest
@TestPropertySource(properties = {"db.name=cats"})
@RequiredArgsConstructor(onConstructor_ = @Autowired)
class UserServiceTest {

    private final UserService userService;
    private final User user = User.builder()
            .nickname("buba")
            .id("bububa")
            .birthday(LocalDate.of(2000, 3, 4))
            .email("buba@mail.ru")
            .username("Buba Biba")
            .state(UserState.ACTIVE)
            .build();

    @Test
    void shouldGetAllUsers() {
        int expected = 3;
        int actual = userService.getListUsers().size();
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void shouldAddAndGetOneMoreUsers() {
        int expected = userService.getListUsers().size() + 1;
        userService.addUser(user);
        List<User> listUsers=userService.getListUsers();
        int actual = listUsers.size();
        assertThat(expected).isEqualTo(actual);
        assertThat(listUsers.contains(user)).isTrue();
    }

    @Test
    void shouldGetUserByEmail(){
        User user = userService.findUserByEmail("grumpy@mail.ru");
        assertThat(user.getNickname()).isEqualTo("sca_a_a_ry");
    }

    @Test
    void shouldGetUserById(){
        User user = userService.findUserById("grumpy");
        assertThat(user.getNickname()).isEqualTo("sca_a_a_ry");
    }

    @Test
    void shouldGetUserByNick(){
        User user = userService.findUserByNick("sca_a_a_ry");
        assertThat(user.getId()).isEqualTo("grumpy");
    }
}