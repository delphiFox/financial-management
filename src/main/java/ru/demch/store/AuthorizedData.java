package ru.demch.store;

public record AuthorizedData(String login, byte[] salt, String hash) {
}
