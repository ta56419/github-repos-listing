# GitHub Repository Listing

A proxy application that lists non-fork GitHub repositories for a given user, including branch details.

## Technology Stack

- Java 25
- Spring Boot 4.0.6
- Gradle (Kotlin DSL)

## How to Run

```bash
./gradlew bootRun
```

The application starts on port `8080` by default.

## API

### List user repositories

```
GET /api/users/{username}/repositories
```

Returns all non-fork repositories for the given GitHub user with branch information.

**Response 200:**

```json
[
  {
    "repositoryName": "repo-name",
    "ownerLogin": "username",
    "branches": [
      {
        "name": "main",
        "sha": "abc123def456"
      }
    ]
  }
]
```

**Response 404 (user not found):**

```json
{
  "status": 404,
  "message": "User username not found"
}
```

## How to Build and Test

```bash
./gradlew build
```

This compiles the code and runs integration tests. Tests use WireMock to emulate the GitHub API.
