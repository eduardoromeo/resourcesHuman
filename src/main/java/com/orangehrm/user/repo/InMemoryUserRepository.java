package com.orangehrm.user.repo;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class InMemoryUserRepository implements UserRepository {
    private final Set<String> usernames = Collections.synchronizedSet(new HashSet<>());
    private static final InMemoryUserRepository INSTANCE = new InMemoryUserRepository();

    private InMemoryUserRepository() {
        // seed with a default admin user to satisfy duplicate test scenarios
        usernames.add("admin");
    }

    public static InMemoryUserRepository getInstance() {
        return INSTANCE;
    }

    @Override
    public boolean addUser(String username) {
        if (username == null || username.isEmpty()) return false;
        synchronized (usernames) {
            if (usernames.contains(username)) {
                return false;
            }
            usernames.add(username);
            return true;
        }
    }

    @Override
    public boolean exists(String username) {
        return username != null && usernames.contains(username);
    }

    // Helper used by tests to reset state
    public void clearForTests() {
        synchronized (usernames) {
            usernames.clear();
            usernames.add("admin");
        }
    }
}
