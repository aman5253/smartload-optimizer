package com.teleport.smartload.service;

import com.teleport.smartload.model.Order;
import com.teleport.smartload.model.Truck;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoadOptimizerService {

    private long maxMoneySeen;
    private List<Order> finalBag;

    public List<Order> runStuff(Truck t, List<Order> pile) {
        maxMoneySeen = 0;
        finalBag = new ArrayList<>();
        dig(pile, 0, t.getMaxWeightLbs(), t.getMaxVolumeCuft(), 0, new ArrayList<>());
        return finalBag;
    }

    private void dig(List<Order> pile, int idx, long leftKg, long leftSpace,
                     long cashNow, List<Order> tempBox) {

        if (cashNow > maxMoneySeen) {
            maxMoneySeen = cashNow;
            finalBag = new ArrayList<>(tempBox);
        }

        if (idx >= pile.size()) return;

        Order o = pile.get(idx);

        if (o.getWeightLbs() <= leftKg && o.getVolumeCuft() <= leftSpace) {
            tempBox.add(o);
            dig(pile, idx + 1, leftKg - o.getWeightLbs(),
                    leftSpace - o.getVolumeCuft(),
                    cashNow + o.getPayoutCents(), tempBox);
            tempBox.remove(tempBox.size() - 1);
        }

        dig(pile, idx + 1, leftKg, leftSpace, cashNow, tempBox);
    }
}
