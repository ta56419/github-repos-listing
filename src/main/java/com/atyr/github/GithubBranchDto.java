package com.atyr.github;

record GithubBranchDto(String name, CommitDto commit) {

    record CommitDto(String sha) {
    }
}
