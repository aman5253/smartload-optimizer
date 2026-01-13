package com.teleport.smartload.controller;

import com.teleport.smartload.model.*;
import com.teleport.smartload.service.LoadOptimizerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/load-optimizer")
public class LoadOptimizerController {

    private final LoadOptimizerService svc;

    public LoadOptimizerController(LoadOptimizerService svc) {
        this.svc = svc;
    }

    @PostMapping("/optimize")
    public ResponseEntity<OptimizeResponse> hitIt(@RequestBody OptimizeRequest r) {

        if (r == null || r.getTruck() == null || r.getOrders() == null) {
            return ResponseEntity.badRequest().build();
        }

        Truck tr = r.getTruck();
        List<Order> raw = r.getOrders();

        if (raw.isEmpty()) {
            return ResponseEntity.ok(new OptimizeResponse(
                    tr.getId(), List.of(), 0, 0, 0, 0, 0));
        }

        String oCity = raw.get(0).getOrigin();
        String dCity = raw.get(0).getDestination();
        boolean haz = raw.get(0).isHazmat();

        List<Order> okOnes = raw.stream()
                .filter(x -> x.getOrigin().equals(oCity))
                .filter(x -> x.getDestination().equals(dCity))
                .filter(x -> x.isHazmat() == haz)
                .filter(x -> !x.getPickupDate().isAfter(x.getDeliveryDate()))
                .collect(Collectors.toList());

        List<Order> picked = svc.runStuff(tr, okOnes);

        long sumCash = picked.stream().mapToLong(Order::getPayoutCents).sum();
        long sumKg = picked.stream().mapToLong(Order::getWeightLbs).sum();
        long sumVol = picked.stream().mapToLong(Order::getVolumeCuft).sum();

        OptimizeResponse out = new OptimizeResponse(
                tr.getId(),
                picked.stream().map(Order::getId).collect(Collectors.toList()),
                sumCash, sumKg, sumVol,
                tr.getMaxWeightLbs() == 0 ? 0 : (double) sumKg * 100 / tr.getMaxWeightLbs(),
                tr.getMaxVolumeCuft() == 0 ? 0 : (double) sumVol * 100 / tr.getMaxVolumeCuft()
        );

        return ResponseEntity.ok(out);
    }
}
