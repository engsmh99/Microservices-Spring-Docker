
package com.summary.summary.repositories;

import com.summary.summary.enums.SummaryStatus;
import com.summary.summary.models.Summary;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SummaryRepository extends JpaRepository<Summary, Long> {

    List<Summary> findByBookId(Long bookId);

    Optional<Summary> findTopByBookIdOrderByReliabilityNumberDesc(Long bookId);


    List<Summary> findByStatus(SummaryStatus status);

    List<Summary> findByAuthorId(Long authorId);
}