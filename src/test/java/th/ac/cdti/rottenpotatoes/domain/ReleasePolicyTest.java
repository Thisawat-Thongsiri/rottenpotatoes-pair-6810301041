package th.ac.cdti.rottenpotatoes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class ReleasePolicyTest {

  @Test
  void ratingIsRequiredOn1Nov1968() {
    assertThat(ReleasePolicy.requiresRating(ReleasePolicy.MPAA_START))
            .as("rating required on 1968-11-01")
            .isTrue();
  }

  @Test
  void ratingIsNotRequiredBefore1Nov1968() {
    assertThat(ReleasePolicy.requiresRating(LocalDate.of(1968, 10, 31)))
            .as("rating not required on 1968-10-31")
            .isFalse();
  }

  @Test
  void ratedMovieIsAlwaysAllowed() {
    Rating sampleRating = Rating.values()[0];

    assertThat(ReleasePolicy.isAllowed(LocalDate.of(1968, 10, 31), sampleRating))
            .as("rated movie allowed before 1968-11-01")
            .isTrue();
    assertThat(ReleasePolicy.isAllowed(ReleasePolicy.MPAA_START, sampleRating))
            .as("rated movie allowed on 1968-11-01")
            .isTrue();
    assertThat(ReleasePolicy.isAllowed(LocalDate.of(1968, 11, 2), sampleRating))
            .as("rated movie allowed after 1968-11-01")
            .isTrue();
  }

  @Test
  void unratedMovieIsAllowedOnlyBeforeTheBoundary() {
    assertThat(ReleasePolicy.isAllowed(LocalDate.of(1968, 10, 31), null))
            .as("unrated movie released on 1968-10-31")
            .isTrue();
    assertThat(ReleasePolicy.isAllowed(ReleasePolicy.MPAA_START, null))
            .as("unrated movie released on 1968-11-01")
            .isFalse();
  }

  @Test
  void nullReleaseDateIsRejected() {
    Rating sampleRating = Rating.values()[0];

    assertThatThrownBy(() -> ReleasePolicy.requiresRating(null))
            .isInstanceOf(NullPointerException.class);
    assertThatThrownBy(() -> ReleasePolicy.isAllowed(null, null))
            .isInstanceOf(NullPointerException.class);
    assertThatThrownBy(() -> ReleasePolicy.isAllowed(null, sampleRating))
            .isInstanceOf(NullPointerException.class);
  }
}