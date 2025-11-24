package com.pgu.albumstore.service;

import com.pgu.albumstore.service.exception.UserIsAlreadyExistedException;
import com.pgu.albumstore.model.User;

public interface UserSerivce {

    public void saveUser(String name, String password) throws UserIsAlreadyExistedException;

    public User findUserByUsername(String user);

    public User saveUser(User user);

    public User updateUser(User user);



}
