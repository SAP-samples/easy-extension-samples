# Easy API

Exposes the easy extension framework as REST APIs. Every request needs an API key in the header `x-api-key`. The full
description is at `/easyrest/swagger`.

| Method | Path below `/easyrest` | Action |
|---|---|---|
| GET | `easyapi/repositories` | List the repositories |
| POST | `easyapi/repository/{repositoryCode}/update` | Update a repository |
| POST | `easyapi/repository/{repositoryCode}/install` | Install all extensions of a repository |
| POST | `easyapi/repository/{repositoryCode}/reinstall` | Reload all installed extensions of a repository |
| POST | `easyapi/repository/{repositoryCode}/uninstall` | Uninstall all extensions of a repository |
| GET | `easyapi/repository/{repositoryCode}/extensions` | List the extensions of a repository |
| GET | `easyapi/repository/{repositoryCode}/extension/{extensionId}` | Show an extension |
| POST | `easyapi/repository/{repositoryCode}/extension/{extensionCode}/install` | Install an extension |
| POST | `easyapi/repository/{repositoryCode}/extension/{extensionCode}/reinstall` | Reload an extension |
| POST | `easyapi/repository/{repositoryCode}/extension/{extensionCode}/uninstall` | Uninstall an extension |
| GET | `easyapi/geteasyeventlogs/{eventId}` | Show the state and the logs of an event |

The POST requests answer with an event id. With `?async=true` they answer at once, otherwise when the work is done.

## All extensions of a repository

These three actions are switched off by default. Allow them with **Actions for All Extensions** at the repository in Backoffice.
They need a version of the framework that has this attribute.

- The extensions are processed in the order of their dependencies. An uninstallation uses the opposite order.
- The installation also updates installed extensions that have a newer revision in the repository. Every commit in the
  repository is a new revision for all its extensions.
- Everything is checked first. If something is missing, nothing is changed, and the answer names all reasons.
- Extensions that need a configuration get it in the body of the installation request, by extension id. The body is `{}` if
  none needs one:

```json
{
  "demo": { "site": "electronics" }
}
```

- The event logs list the event of every extension in `extensionEvents`. If one fails, the others that do not depend on it
  are still processed, and the event has the status `FAILED`.
