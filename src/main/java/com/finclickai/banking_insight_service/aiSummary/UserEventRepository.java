package com.finclickai.banking_insight_service.aiSummary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserEventRepository extends JpaRepository<UserEvent, Long> {
    @Query("SELECT e.componentName, COUNT(e) FROM UserEvent e GROUP BY e.componentName ORDER BY COUNT(e) DESC")
    List<Object[]> findTopUsedComponents();

    @Query("SELECT COUNT(DISTINCT e.sessionId) FROM UserEvent e")
    Long countDistinctUsers();

    @Query("""
        SELECT e.componentName,
               AVG(e.duration),
               COUNT(e)
        FROM UserEvent e
        GROUP BY e.componentName
        """)
    List<Object[]> findComponentEngagement();
}
