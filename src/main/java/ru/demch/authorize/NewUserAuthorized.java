package ru.demch.authorize;

import ru.demch.store.UserData;
import ru.demch.store.Users;

/**
 * Регистрирует нового пользователя
 */
public class NewUserAuthorized extends BaseUserAuthorized implements Authorized {
    public NewUserAuthorized(String[] authorizedData) {
        super(authorizedData[0], authorizedData[1]);
    }

    @Override
    public UserData run() {
        UserData user = Users.register(this.login, this.pass);
        System.out.printf("Пользователь %s зарегистрирован%n\n", this.login);
        return user;
    }
}
