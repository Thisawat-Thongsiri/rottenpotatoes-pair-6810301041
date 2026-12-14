warning: in the working copy of 'src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java', LF will be replaced by CRLF the next time Git touches it
[1mdiff --git a/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java b/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[1mindex 823e5ce..891a94c 100644[m
[1m--- a/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[1m+++ b/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[36m@@ -35,4 +35,29 @@[m [mpublic final class MovieCatalog {[m
                 .filter(movie -> movie.title().equalsIgnoreCase(title))[m
                 .findFirst();[m
     }[m
[32m+[m
[32m+[m[32m/**[m
[32m+[m[32m   * Returns the movies that have exactly the given rating.[m
[32m+[m[32m   *[m
[32m+[m[32m   * <p>Contract (committed before any implementation, A1):[m
[32m+[m[32m   *[m
[32m+[m[32m   * <ul>[m
[32m+[m[32m   *   <li>The result contains every movie whose {@link Movie#rating()} equals {@code rating} and[m
[32m+[m[32m   *       no other movie.[m
[32m+[m[32m   *   <li>The result keeps the catalogue order, that is the order the movies were given to the[m
[32m+[m[32m   *       constructor. It is not sorted.[m
[32m+[m[32m   *   <li>The result is unmodifiable: {@code add}, {@code remove} and {@code set} on it throw[m
[32m+[m[32m   *       {@link UnsupportedOperationException}.[m
[32m+[m[32m   *   <li>When no movie has the rating, the result is an empty list, never {@code null}.[m
[32m+[m[32m   *   <li>A {@code null} rating throws {@link NullPointerException} whose message names the[m
[32m+[m[32m   *       parameter {@code rating}.[m
[32m+[m[32m   * </ul>[m
[32m+[m[32m   *[m
[32m+[m[32m   * @param rating the rating to match[m
[32m+[m[32m   * @return an unmodifiable list of the matching movies in catalogue order, empty when none[m
[32m+[m[32m   * @throws NullPointerException if {@code rating} is {@code null}[m
[32m+[m[32m   */[m
[32m+[m[32m  public List<Movie> findByRating(Rating rating) {[m
[32m+[m[32m    throw new UnsupportedOperationException("A1: not implemented yet, see the Javadoc contract");[m
[32m+[m[32m  }[m
 }[m
\ No newline at end of file[m
warning: in the working copy of 'src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java', LF will be replaced by CRLF the next time Git touches it
[1mdiff --git a/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java b/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[1mindex 823e5ce..891a94c 100644[m
[1m--- a/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[1m+++ b/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[36m@@ -35,4 +35,29 @@[m [mpublic final class MovieCatalog {[m
                 .filter(movie -> movie.title().equalsIgnoreCase(title))[m
                 .findFirst();[m
     }[m
[32m+[m
[32m+[m[32m/**[m
[32m+[m[32m   * Returns the movies that have exactly the given rating.[m
[32m+[m[32m   *[m
[32m+[m[32m   * <p>Contract (committed before any implementation, A1):[m
[32m+[m[32m   *[m
[32m+[m[32m   * <ul>[m
[32m+[m[32m   *   <li>The result contains every movie whose {@link Movie#rating()} equals {@code rating} and[m
[32m+[m[32m   *       no other movie.[m
[32m+[m[32m   *   <li>The result keeps the catalogue order, that is the order the movies were given to the[m
[32m+[m[32m   *       constructor. It is not sorted.[m
[32m+[m[32m   *   <li>The result is unmodifiable: {@code add}, {@code remove} and {@code set} on it throw[m
[32m+[m[32m   *       {@link UnsupportedOperationException}.[m
[32m+[m[32m   *   <li>When no movie has the rating, the result is an empty list, never {@code null}.[m
[32m+[m[32m   *   <li>A {@code null} rating throws {@link NullPointerException} whose message names the[m
[32m+[m[32m   *       parameter {@code rating}.[m
[32m+[m[32m   * </ul>[m
[32m+[m[32m   *[m
[32m+[m[32m   * @param rating the rating to match[m
[32m+[m[32m   * @return an unmodifiable list of the matching movies in catalogue order, empty when none[m
[32m+[m[32m   * @throws NullPointerException if {@code rating} is {@code null}[m
[32m+[m[32m   */[m
[32m+[m[32m  public List<Movie> findByRating(Rating rating) {[m
[32m+[m[32m    throw new UnsupportedOperationException("A1: not implemented yet, see the Javadoc contract");[m
[32m+[m[32m  }[m
 }[m
\ No newline at end of file[m
warning: in the working copy of 'src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java', LF will be replaced by CRLF the next time Git touches it
[1mdiff --git a/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java b/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[1mindex 823e5ce..891a94c 100644[m
[1m--- a/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[1m+++ b/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[36m@@ -35,4 +35,29 @@[m [mpublic final class MovieCatalog {[m
                 .filter(movie -> movie.title().equalsIgnoreCase(title))[m
                 .findFirst();[m
     }[m
[32m+[m
[32m+[m[32m/**[m
[32m+[m[32m   * Returns the movies that have exactly the given rating.[m
[32m+[m[32m   *[m
[32m+[m[32m   * <p>Contract (committed before any implementation, A1):[m
[32m+[m[32m   *[m
[32m+[m[32m   * <ul>[m
[32m+[m[32m   *   <li>The result contains every movie whose {@link Movie#rating()} equals {@code rating} and[m
[32m+[m[32m   *       no other movie.[m
[32m+[m[32m   *   <li>The result keeps the catalogue order, that is the order the movies were given to the[m
[32m+[m[32m   *       constructor. It is not sorted.[m
[32m+[m[32m   *   <li>The result is unmodifiable: {@code add}, {@code remove} and {@code set} on it throw[m
[32m+[m[32m   *       {@link UnsupportedOperationException}.[m
[32m+[m[32m   *   <li>When no movie has the rating, the result is an empty list, never {@code null}.[m
[32m+[m[32m   *   <li>A {@code null} rating throws {@link NullPointerException} whose message names the[m
[32m+[m[32m   *       parameter {@code rating}.[m
[32m+[m[32m   * </ul>[m
[32m+[m[32m   *[m
[32m+[m[32m   * @param rating the rating to match[m
[32m+[m[32m   * @return an unmodifiable list of the matching movies in catalogue order, empty when none[m
[32m+[m[32m   * @throws NullPointerException if {@code rating} is {@code null}[m
[32m+[m[32m   */[m
[32m+[m[32m  public List<Movie> findByRating(Rating rating) {[m
[32m+[m[32m    throw new UnsupportedOperationException("A1: not implemented yet, see the Javadoc contract");[m
[32m+[m[32m  }[m
 }[m
\ No newline at end of file[m
warning: in the working copy of 'src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java', LF will be replaced by CRLF the next time Git touches it
[1mdiff --git a/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java b/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[1mindex 823e5ce..891a94c 100644[m
[1m--- a/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[1m+++ b/src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java[m
[36m@@ -35,4 +35,29 @@[m [mpublic final class MovieCatalog {[m
                 .filter(movie -> movie.title().equalsIgnoreCase(title))[m
                 .findFirst();[m
     }[m
[32m+[m
[32m+[m[32m/**[m
[32m+[m[32m   * Returns the movies that have exactly the given rating.[m
[32m+[m[32m   *[m
[32m+[m[32m   * <p>Contract (committed before any implementation, A1):[m
[32m+[m[32m   *[m
[32m+[m[32m   * <ul>[m
[32m+[m[32m   *   <li>The result contains every movie whose {@link Movie#rating()} equals {@code rating} and[m
[32m+[m[32m   *       no other movie.[m
[32m+[m[32m   *   <li>The result keeps the catalogue order, that is the order the movies were given to the[m
[32m+[m[32m   *       constructor. It is not sorted.[m
[32m+[m[32m   *   <li>The result is unmodifiable: {@code add}, {@code remove} and {@code set} on it throw[m
[32m+[m[32m   *       {@link UnsupportedOperationException}.[m
[32m+[m[32m   *   <li>When no movie has the rating, the result is an empty list, never {@code null}.[m
[32m+[m[32m   *   <li>A {@code null} rating throws {@link NullPointerException} whose message names the[m
[32m+[m[32m   *       parameter {@code rating}.[m
[32m+[m[32m   * </ul>[m
[32m+[m[32m   *[m
[32m+[m[32m   * @param rating the rating to match[m
[32m+[m[32m   * @return an unmodifiable list of the matching movies in catalogue order, empty when none[m
[32m+[m[32m   * @throws NullPointerException if {@code rating} is {@code null}[m
[32m+[m[32m   */[m
[32m+[m[32m  public List<Movie> findByRating(Rating rating) {[m
[32m+[m[32m    throw new UnsupportedOperationException("A1: not implemented yet, see the Javadoc contract");[m
[32m+[m[32m  }[m
 }[m
\ No newline at end of file[m
