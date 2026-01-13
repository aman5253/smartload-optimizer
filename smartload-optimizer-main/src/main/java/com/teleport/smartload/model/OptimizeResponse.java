package com.teleport.smartload.model;

import java.util.List;

public class OptimizeResponse {
    private String truckId;
    private List<String> selectedOrderIds;
    private long totalPayoutCents;
    private long totalWeightLbs;
    private long totalVolumeCuft;
    private double utilizationWeightPercent;
    private double utilizationVolumePercent;

    public OptimizeResponse(String truckId, List<String> selectedOrderIds,
                            long totalPayoutCents, long totalWeightLbs,
                            long totalVolumeCuft, double utilizationWeightPercent,
                            double utilizationVolumePercent) {
        this.truckId = truckId;
        this.selectedOrderIds = selectedOrderIds;
        this.totalPayoutCents = totalPayoutCents;
        this.totalWeightLbs = totalWeightLbs;
        this.totalVolumeCuft = totalVolumeCuft;
        this.utilizationWeightPercent = utilizationWeightPercent;
        this.utilizationVolumePercent = utilizationVolumePercent;
    }

    public String getTruckId() { return truckId; }
    public List<String> getSelectedOrderIds() { return selectedOrderIds; }
    public long getTotalPayoutCents() { return totalPayoutCents; }
    public long getTotalWeightLbs() { return totalWeightLbs; }
    public long getTotalVolumeCuft() { return totalVolumeCuft; }
    public double getUtilizationWeightPercent() { return utilizationWeightPercent; }
    public double getUtilizationVolumePercent() { return utilizationVolumePercent; }
}
