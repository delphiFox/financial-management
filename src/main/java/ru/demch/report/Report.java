package ru.demch.report;

import ru.demch.store.UserData;

public interface Report {
    void build(UserData userData);
}
