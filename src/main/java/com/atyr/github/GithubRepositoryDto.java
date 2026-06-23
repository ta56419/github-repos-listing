package com.atyr.github;

record GithubRepositoryDto(String name, boolean fork, OwnerDto owner) {

    record OwnerDto(String login) {
    }
}
