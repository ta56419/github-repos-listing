package com.atyr.github;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
final class RepositoryController {

    private final RepositoryService repositoryService;

    RepositoryController(RepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @GetMapping("/api/users/{username}/repositories")
    List<Repository> getUserRepositories(@PathVariable String username) {
        return repositoryService.getUserRepositories(username);
    }
}
