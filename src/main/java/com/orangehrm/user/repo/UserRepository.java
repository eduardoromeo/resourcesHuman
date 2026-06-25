package com.orangehrm.user.repo;

public interface UserRepository {
    boolean addUser(String username);
    boolean exists(String username);
}
