package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Policy rules governing MPAA rating requirements based on a movie's release date.
 */
public final class ReleasePolicy {

  /** The effective start date of the MPAA film rating system (1 November 1968). */
  public static final LocalDate MPAA_START = LocalDate.of(1968, 11, 1);

  private ReleasePolicy() {
    // Utility class
  }

  /**
   * Determines whether a movie released on the given date requires an MPAA rating.
   *
   * @param releaseDate the movie's release date (must not be null)
   * @return {@code true} if {@code releaseDate} is on or after {@link #MPAA_START}, {@code false}
   *     otherwise
   * @throws NullPointerException if {@code releaseDate} is {@code null}
   */
  public static boolean requiresRating(LocalDate releaseDate) {
    Objects.requireNonNull(releaseDate, "releaseDate must not be null");
    return !releaseDate.isBefore(MPAA_START);
  }

  /**
   * Determines whether a movie with the given release date and rating is allowed under policy.
   *
   * @param releaseDate the movie's release date (must not be null)
   * @param rating the movie's MPAA rating, or {@code null} if unrated
   * @return {@code true} if released before {@link #MPAA_START}, or if rated on or after {@link
   *     #MPAA_START}; {@code false} otherwise
   * @throws NullPointerException if {@code releaseDate} is {@code null}
   */
  public static boolean isAllowed(LocalDate releaseDate, Rating rating) {
    Objects.requireNonNull(releaseDate, "releaseDate must not be null");
    if (!requiresRating(releaseDate)) {
      return true;
    }
    return rating != null;
  }
}