package com.atyr.github;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
final class RepositoryService {

    private final GithubClient githubClient;

    RepositoryService(GithubClient githubClient) {
        this.githubClient = githubClient;
    }

    List<Repository> getUserRepositories(String username) {
        return githubClient.getUserRepositories(username).stream()
                .filter(repo -> !repo.fork())
                .map(repo -> {
                    List<Branch> branches = githubClient.getRepositoryBranches(repo.owner().login(), repo.name()).stream()
                            .map(branch -> new Branch(branch.name(), branch.commit().sha()))
                            .toList();
                    return new Repository(repo.name(), repo.owner().login(), branches);
                })
                .toList();
    }
}
