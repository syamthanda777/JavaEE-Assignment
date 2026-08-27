package com.citychurch.store;

import com.citychurch.model.User;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserStore {
    private static final Map<String, User> users = new ConcurrentHashMap<>();

    public static boolean addUser(User user) {
        if (users.containsKey(user.getUsername())) {
            return false;
        }
        users.put(user.getUsername(), user);
        return true;
    }

    public static User getUser(String username) {
        return users.get(username);
    }
}