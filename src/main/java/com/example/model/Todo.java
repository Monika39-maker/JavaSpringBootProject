package com.example.model;

import java.util.concurrent.atomic.AtomicLong;

public class Todo {
    private static final AtomicLong ID_GEN = new AtomicLong(1);

    private final long id;
    private String title;
    private boolean done;

    public Todo() {
        this.id = ID_GEN.getAndIncrement();
    }

    public Todo(String title) {
        this();
        this.title = title;
        this.done = false;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
}
