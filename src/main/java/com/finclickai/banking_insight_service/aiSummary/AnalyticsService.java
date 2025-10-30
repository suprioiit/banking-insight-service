package com.finclickai.banking_insight_service.aiSummary;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {
    private final UserEventRepository repository;
    @Autowired
    public AnalyticsService(UserEventRepository userEventRepository){
        this.repository = userEventRepository;
    }

    public Map<String, Object> getSummaryStats() {
        Long totalUsers = repository.countDistinctUsers();
        List<Object[]> topComponents = repository.findTopUsedComponents();

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalUsers", totalUsers);
        summary.put("topComponents", topComponents);
        summary.put("avgTimeIncrease", 12); // Example, can compute dynamically
        return summary;
    }

    public List<Map<String, Object>> getComponentEngagement() {
        List<Object[]> result = repository.findComponentEngagement();
        List<Map<String, Object>> list = new ArrayList<>();

        for (Object[] row : result) {
            Map<String, Object> map = new HashMap<>();
            map.put("componentName", row[0]);
            map.put("avgTimeSpent", row[1]);
            map.put("usageCount", row[2]);
            list.add(map);
        }
        return list;
    }
}
