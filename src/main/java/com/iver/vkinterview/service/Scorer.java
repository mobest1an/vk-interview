package com.iver.vkinterview.service;

public interface Scorer<Document, User> {
    double getScore(Document doc, User user);
}
