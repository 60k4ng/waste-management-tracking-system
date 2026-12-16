# Security and privacy review

**Review date:** 16 December 2026  
**Scope:** The ten recovered Java source files and original Maven POM included in this portfolio snapshot.

## Findings

| Check | Result |
| --- | --- |
| Hardcoded credentials, common API tokens and private-key markers | No candidates detected |
| Email addresses, phone-number candidates, numeric identity-number candidates and student-number candidates | No candidates detected in the original code or POM |
| Database connection strings and hardcoded Windows user paths | No candidates detected |
| Hardcoded IP address candidates | No candidates detected |
| Declared third-party application dependencies | None |
| Source review | No network requests, database connection, file persistence or authentication in the recovered application |

The review used manual source inspection and pattern checks. It is not a comprehensive penetration test or a guarantee that all secrets, vulnerabilities, build-tool risks or personal information have been identified. Maven plugin and JDK vulnerability scans were not performed.

## Publication cleanup

- Included only the Java source, POM, README, security and validation notes, and ignore rules.
- Excluded generated `target/` content, compiled classes, unrelated coursework, assignment submissions and academic identifiers.
- Did not import the archive's original Git history or any other repository metadata.
- Preserved the original code and POM unchanged because no sensitive hardcoded values requiring redaction were found.

## Remaining application risks and privacy considerations

The application accepts names, phone numbers and physical addresses at runtime. The original implementation stores them in memory without authentication or role-based access control. Names may be displayed in the console. Anyone with access to the running terminal can interact with the current session. Use fictional demonstration data, and do not publish screenshots or logs containing real household or collector information.

Other issues retained from the academic prototype include duplicate household IDs, some unchecked numeric input, acceptance of positive infinity as a weight, and competing Scanners over standard input. Data does not persist. These are development limitations, not protections appropriate for production handling of personal data.

Before any real deployment, introduce input validation, unique identifiers, authorization, secure persistence with data minimization, and tests. Review any new dependencies and configuration separately. Keep the repository private until the owner has approved public disclosure.
