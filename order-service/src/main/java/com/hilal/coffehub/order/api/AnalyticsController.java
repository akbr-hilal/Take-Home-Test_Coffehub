/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hilal.coffehub.order.api;

import com.hilal.coffehub.order.repo.AnalyticsRepository;
import com.hilal.coffehub.order.service.AnalyticsService;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author hilal
 */
@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsRepository repo;
    private final AnalyticsService svc;

    @GetMapping("/revenue-monthly")
    public List<Map<String, Object>> revenue(@RequestParam int year) {
        return repo.revenueMonthly(year);
    }

    @GetMapping("/top-products")
    public List<Map<String, Object>> top(@RequestParam String month, @RequestParam(defaultValue = "5") int limit) {
        return repo.topProducts(month, limit);
    }

    @GetMapping("/rfm")
    public Object rfm() {
        return svc.computeRfm();
    }
}
