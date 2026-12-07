# Review of AI-Drafted Test Cases for ReleasePolicy

## Scope
Reviewed test case partitions and boundary values for `ReleasePolicy.requiresRating(releaseDate)` and `ReleasePolicy.isAllowed(releaseDate, rating)` against the MPAA start date (`1968-11-01`).

## Findings & Fixes
- Boundary dates: Ensure exact `1968-11-01` (`MPAA_START`), `1968-10-31` (one day before), and `1968-11-02` (one day after) are all tested instead of only arbitrary dates.
- Null `releaseDate`: Verify `NullPointerException` is thrown for both `requiresRating(null)` and `isAllowed(null, rating)`.
- Rating combinations: Test `null` and non-null `rating` both before `1968-11-01` (always allowed) and on/after `1968-11-01` (allowed only when `rating` is non-null).
- Out-of-scope rules: Keep release-year 1930 checks in `Movie`, not mixed into `ReleasePolicy` tests.

## Final Test Plan
- `requiresRating`: `null` -> `NullPointerException`; `1968-10-31` -> `false`; `1968-11-01` -> `true`; `1968-11-02` -> `true`.
- `isAllowed`: `null` date -> `NullPointerException`; `1968-10-31` with `null` or `PG` -> `true`; `1968-11-01` and `1968-11-02` with `PG` -> `true`, with `null` -> `false`.