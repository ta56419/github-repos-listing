package com.atyr.github;

final class GithubUserNotFoundException extends RuntimeException {

    GithubUserNotFoundException(String username) {
        super("User " + username + " not found");
    }
}
