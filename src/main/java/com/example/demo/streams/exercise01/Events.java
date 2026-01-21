package com.example.demo.streams.exercise01;

import com.example.demo.dto.Event;

import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Stream;

public class Events {

    static Stream<String> usersWithValidEvents(
            Stream<Event> events
    ){
        return events
                .filter(event -> "SUCCESS".equals(event.type()))
                .map(Event::userId);
    }

    public static void main(String[] args) {
        System.out.println("Events class executed.");
        Stream<Event> events = Stream.of(
                new Event("user1", "SUCCESS"),
                new Event("user1", "SUCCESS"),
                new Event("user2", "FAILURE"),
                new Event("user3", "SUCCESS"),
                new Event("user4", "PENDING")
        );

        usersWithValidEvents(events).forEach(System.out::println);

    }
}
