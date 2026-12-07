package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * The release rules of Rotten Potatoes that depend on the release date.
 *
 * <p>A rating is required for every movie released on or after 1 November 1968, the day the MPAA
 * rating system started. Movies released before that day may be shown without a rating. The other
 * release rule, release year 1930 or later, belongs to {@link Movie} and is not repeated here.
 *
 * <p>This class has no state; all methods are pure functions of their arguments.
 */
public final class ReleasePolicy {

  /** First day on which a rating is required. */
  public static final LocalDate MPAA_START = LocalDate.of(1968, 11, 1);

  private ReleasePolicy() {}

  /**
   * Tells whether a movie released on this date must carry a rating.
   *
   * @param releaseDate the release date of the movie
   * @return {@code true} if and only if {@code releaseDate} is on or after 1 November 1968
   *     ({@link #MPAA_START}), and {@code false} if before that date
   * @throws NullPointerException if {@code releaseDate} is {@code null}
   */
  public static boolean requiresRating(LocalDate releaseDate) {
    Objects.requireNonNull(releaseDate, "releaseDate");
    return false; // stub
  }

  /**
   * Tells whether a movie with this release date and rating satisfies the policy.
   *
   * @param releaseDate the release date of the movie
   * @param rating the rating of the movie, or {@code null} if the movie has no rating
   * @return {@code true} when {@code rating} is non-null or when {@code releaseDate} does not
   *     require a rating
   * @throws NullPointerException if {@code releaseDate} is {@code null}
   */
  public static boolean isAllowed(LocalDate releaseDate, Rating rating) {
    Objects.requireNonNull(releaseDate, "releaseDate");
    return false; // stub
  }
}