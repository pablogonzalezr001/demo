package com.example.demo.streams.exercise01;

import com.example.demo.dto.Session;
import com.example.demo.dto.User;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class UserSessions {

    public static Stream<User> usersWithoutValidSession(
            Stream<User> users,
            Stream<Stream<Session>> sessions
    ) {
        List<List<Session>> sessionsList = sessions
                .map(s -> s.filter(Objects::nonNull).toList())
                .toList();

        return users.filter(user ->
                sessionsList.stream()
                        .flatMap(List::stream)
                        .filter(session -> !session.valid())
                        .anyMatch(session -> session.userId().equals(user.id())));

        /* sessions.filter(s -> s != null)
                .flatMap(s -> s.filter(session -> !session.valid()))
                .filter(session -> users.anyMatch(user -> user.id().equals(session.userId())));*/
    }


    public static void main(String[] args) {
        System.out.println("UserSessions main method executed.");

        Stream<User> users = Stream.of(
                new User("user1", true),
                new User("user2", false),
                new User("user3", true)
        );

        Stream<Stream<Session>> sessions =  Stream.of(
                Stream.of(new Session("user1", true), new Session("user1", false)),
                Stream.of(new Session("user2", false)),
                Stream.of(new Session("user3", false), new Session("user3", false)),
                Stream.of(new Session("user4", true))
        );

        usersWithoutValidSession(users, sessions)
                .forEach(user -> System.out.println("User without valid session: " + user.id()));
    }
}
