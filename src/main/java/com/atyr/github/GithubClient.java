package com.atyr.github;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
final class GithubClient {

    private final RestClient restClient;

    GithubClient(RestClient.Builder builder, @Value("${github.api.url}") String baseUrl) {
        this.restClient = builder.baseUrl(baseUrl).build();
    }

    List<GithubRepositoryDto> getUserRepositories(String username) {
        GithubRepositoryDto[] repos = restClient.get()
                .uri("/users/{username}/repos", username)
                .retrieve()
                .onStatus(status -> status.value() == HttpStatus.NOT_FOUND.value(), (request, response) -> {
                    throw new GithubUserNotFoundException(username);
                })
                .body(GithubRepositoryDto[].class);
        return List.of(repos);
    }

    List<GithubBranchDto> getRepositoryBranches(String owner, String repo) {
        GithubBranchDto[] branches = restClient.get()
                .uri("/repos/{owner}/{repo}/branches", owner, repo)
                .retrieve()
                .body(GithubBranchDto[].class);
        return List.of(branches);
    }
}
