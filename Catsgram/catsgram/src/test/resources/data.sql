INSERT INTO cat_user (id, username, nickname, birthday, email, state) VALUES ('tom', 'Thomas C. Andersun', 'neoc@t', '2000-03-28', 'tom@mail.ru', 'ACTIVE');
INSERT INTO cat_user (id, username, nickname, birthday, email, state) VALUES ('grumpy', 'Альфред Хичкот', 'sca_a_a_ry', '2012-03-01', 'grumpy@mail.ru', 'ACTIVE');
INSERT INTO cat_user (id, username, nickname, birthday, email, state) VALUES ('puss_in_boots', 'Basileus Felis F.', 'under_wood', '1988-03-28', 'pib@mail.ru', 'ACTIVE');

INSERT INTO cat_post (author_id, description, photo_url, creation_date) VALUES ('tom', 'я и мой кот Том', 'file:///storage/catsgram/tom/1/image.png', '2022-03-28 19:22:29.000000');
INSERT INTO cat_post (author_id, description, photo_url, creation_date) VALUES ('tom', 'первый пост)', 'file:///storage/catsgram/tom/2/image.png', '2022-03-13 15:32:54.000000');
INSERT INTO cat_post (author_id, description, photo_url, creation_date) VALUES ('grumpy', 'ВсЕм ПрИвЕт!!!111', 'file:///storage/catsgram/grumpy/1/image.png', '2022-02-28 15:24:03.000000');

INSERT INTO cat_comment (post_id, service_number, author_id, text, creation_date) VALUES (1, 1, 'grumpy', 'производитель шерсти!', '2022-03-28 20:00:00');
INSERT INTO cat_comment (post_id, service_number, author_id, text, creation_date) VALUES (1, 2, 'puss_in_boots', 'Милый кот!', '2022-03-28 21:15:00');
INSERT INTO cat_comment (post_id, service_number, author_id, text, creation_date) VALUES (2, 1, 'grumpy', 'Первый коммент', '2022-03-13 16:00:00');
INSERT INTO cat_comment (post_id, service_number, author_id, text, creation_date) VALUES (3, 1, 'tom', 'Привет от Тома!', '2022-02-28 16:30:00');
INSERT INTO cat_comment (post_id, service_number, author_id, text, creation_date) VALUES (1, 3, 'puss_in_boots', 'Милый кот!', '2022-03-28 21:15:00');

INSERT INTO cat_chat (sender_id, recipient_id, send_date, message, user_read) VALUES ('tom', 'grumpy', '2022-03-29 10:00:00', 'Привет, как дела?', true);
INSERT INTO cat_chat (sender_id, recipient_id, send_date, message, user_read) VALUES ('grumpy', 'tom', '2022-03-29 10:05:00', 'Нормально, а у тебя?', false);
INSERT INTO cat_chat (sender_id, recipient_id, send_date, message, user_read) VALUES ('puss_in_boots', 'tom', '2022-03-29 11:00:00', 'Том, как твой кот?', true);
INSERT INTO cat_chat (sender_id, recipient_id, send_date, message, user_read) VALUES ('grumpy', 'puss_in_boots', '2022-03-29 12:00:00', 'Давай поболтаем', false);

INSERT INTO cat_like (user_id, post_id) VALUES ('grumpy', 1);
INSERT INTO cat_like (user_id, post_id) VALUES ('puss_in_boots', 1);
INSERT INTO cat_like (user_id, post_id) VALUES ('puss_in_boots', 2);
INSERT INTO cat_like (user_id, post_id) VALUES ('tom', 3);

INSERT INTO cat_feed (user_id) VALUES ('tom');
INSERT INTO cat_feed (user_id) VALUES ('grumpy');
INSERT INTO cat_feed (user_id) VALUES ('puss_in_boots');

INSERT INTO feed_friends (feed_id, friends_email) VALUES (1, 'grumpy@mail.ru');
INSERT INTO feed_friends (feed_id, friends_email) VALUES (1, 'pib@mail.ru');
INSERT INTO feed_friends (feed_id, friends_email) VALUES (2, 'tom@mail.ru');
INSERT INTO feed_friends (feed_id, friends_email) VALUES (3, 'tom@mail.ru');

INSERT INTO cat_follow (id, author_id, follower_id) VALUES ('tomgrumpy', 'tom', 'grumpy');
INSERT INTO cat_follow (id, author_id, follower_id) VALUES ('tompuss_in_boots', 'tom', 'puss_in_boots');
INSERT INTO cat_follow (id, author_id, follower_id) VALUES ('grumpypuss_in_boots', 'grumpy', 'puss_in_boots');
INSERT INTO cat_follow (id, author_id, follower_id) VALUES ('puss_in_bootstom', 'puss_in_boots', 'tom');
