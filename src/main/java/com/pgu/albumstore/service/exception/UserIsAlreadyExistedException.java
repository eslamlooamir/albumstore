package com.pgu.albumstore.service.exception;

public class UserIsAlreadyExistedException extends Exception{
    public UserIsAlreadyExistedException() {
        super("You have already an account!");
    }
}
