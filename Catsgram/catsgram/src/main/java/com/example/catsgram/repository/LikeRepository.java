package com.example.catsgram.repository;

import com.example.catsgram.model.Like;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findByUserIdAndPostId(String userId, Long postId);

//    @Query(value = """
//            select l from Like l
//            join fetch l.user u
//            join fetch l.post p
//            where p.id = :postId
//            """
//            ,
//            countQuery = """
//                    select count(l)
//                    from Like l
//                    where l.post.id = :postId
//                    """)//работает без countQuery, ???
//    Page<Like> findLikes(@Param("postId") Long postId, Pageable pageable);

        Page<Like> findByPost_Id(Long postId, Pageable pageable);

    int countByPost_Id(Long postId);

}
