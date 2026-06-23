package com.atyr.github;

import java.util.List;

record Repository(String repositoryName, String ownerLogin, List<Branch> branches) {
}
