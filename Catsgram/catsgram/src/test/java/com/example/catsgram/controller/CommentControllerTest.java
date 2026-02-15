package com.example.catsgram.controller;

import com.example.catsgram.model.dto.CommentResponse;
import com.example.catsgram.service.CommentService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Map;

import static com.example.catsgram.model.UserState.ACTIVE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CommentControllerTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    ObjectMapper objectMapper;

//    @MockBean
//    CommentService commentService;

//    CommentResponse.UserDTO user;
//    CommentResponse.PostDTO post;
//    CommentResponse comment;

//    @BeforeEach
//    void setUp() {
//        user = CommentResponse.UserDTO.builder()
//                .id("grumpy")
//                .nickname("Gru")
////                .email("gru@mail.ru")
//                .birthday(LocalDate.of(2020, 3, 3))
//                .username("Vasya")
//                .state(ACTIVE)
//                .build();
//        post = CommentResponse.PostDTO.builder()
//                .id(1L)
//                .description("First post")
//                .photoUrl("url")
//                .author(user.getId())
//                .build();
//        comment = CommentResponse.builder()
//                .id(CommentResponse.CommentIdDTO.builder()
//                        .postId(post.getId())
//                        .serviceNumber(1L)
//                        .build())
//                .text("first comment")
//                .post(post)
//                .author(user)
//                .build();
//    }

    private JsonNode json(MvcResult r) throws IOException {
        return objectMapper.readTree(r.getResponse().getContentAsByteArray());
    }
//
//    @Test
//    void shouldAddCommentAndReturn200() throws Exception {
//        var body = Map.of("userId", "grumpy",
//                "postId", 1L,
//                "text", "first comment");
//        when(commentService.add(1L, "grumpy", "first comment")).thenReturn(comment);
//        mvc.perform(post("/comments")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .characterEncoding(StandardCharsets.UTF_8)
//                        .content(objectMapper.writeValueAsString(body)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id.postId").value(1L))
//                .andExpect(jsonPath("$.id.serviceNumber").value(1L))
//                .andExpect(jsonPath("$.text").value("first comment"))
//                .andExpect(jsonPath("$.post.description").value("First post"))
//                .andExpect(jsonPath("$.author.id").value("grumpy"));
//    }
//
//    @Test
//    void shouldAddCommentAndReturn200_AJ() throws Exception {
//        var body = Map.of("userId", "grumpy",
//                "postId", 1L,
//                "text", "first comment");
//        when(commentService.add(1L, "grumpy", "first comment")).thenReturn(comment);
//        MvcResult result = mvc.perform(post("/comments")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .characterEncoding(StandardCharsets.UTF_8)
//                        .content(objectMapper.writeValueAsString(body)))
//                .andReturn();
//        assertThat(result.getResponse().getStatus()).isEqualTo(200);
//        JsonNode responseBody = json(result);
//        assertThat(responseBody.path("id").path("postId").asLong()).isEqualTo(1L);
//        assertThat(responseBody.path("text").asText()).isEqualTo("first comment");
//    }

    @Test
    @Transactional
    void shouldReturnCommentsListFromH2() throws Exception {
        MvcResult result = mvc.perform(get("/comments/{postId}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .characterEncoding(StandardCharsets.UTF_8)
                        .param("size", "3")
                        .param("page", "0"))
                .andReturn();
        assertThat(result.getResponse().getStatus()).isEqualTo(200);
        JsonNode responseBody = json(result);
        assertThat(responseBody.size()).isEqualTo(3);
        assertThat(responseBody.get(0).path("textComment").asText()).isEqualTo("производитель шерсти!");
    }
}