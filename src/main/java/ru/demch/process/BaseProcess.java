package ru.demch.process;

import ru.demch.store.UserData;

import java.util.Scanner;

public class BaseProcess {
    final UserData userData;
    final Scanner sc;

    public BaseProcess(UserData userData, Scanner sc) {
        this.userData = userData;
        this.sc = sc;
    }
}
