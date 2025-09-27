/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.order.service;

import com.hilal.coffehub.order.domain.Order;
import com.hilal.coffehub.order.repo.OrderRepository;
import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author hilal
 */

record RfmScore(UUID customerId, int r, int f, int m, int totalScore) {

};

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final OrderRepository orderRepo;
    private final Clock clock;

    public List<RfmScore> computeRfm() {
        LocalDate today = LocalDate.now(clock);
        Map<UUID, List<Order>> byCust = orderRepo.findAll().stream()
                .collect(Collectors.groupingBy(o -> o.getCustomer().getId()));

        return byCust.entrySet().stream().map(e -> {
            var orders = e.getValue();
            long daysSinceLast = orders.stream().map(Order::getOrderDate)
                    .max(LocalDate::compareTo)
                    .map(d -> ChronoUnit.DAYS.between(d, today)).orElse(999L);
            int frequency = orders.size();
            long monetary = orders.stream().mapToLong(Order::getTotalCents).sum();

            int r = daysSinceLast <= 7 ? 5 : daysSinceLast <= 30 ? 4 : daysSinceLast <= 90 ? 3 : daysSinceLast <= 180 ? 2 : 1;
            int f = frequency >= 10 ? 5 : frequency >= 5 ? 4 : frequency >= 3 ? 3 : frequency >= 2 ? 2 : 1;
            int m = monetary >= 200000 ? 5 : monetary >= 100000 ? 4 : monetary >= 50000 ? 3 : monetary >= 20000 ? 2 : 1;
            return new RfmScore(e.getKey(), r, f, m, r + f + m);
        }).sorted(Comparator.comparingInt(RfmScore::totalScore).reversed()).toList();
    }
}
