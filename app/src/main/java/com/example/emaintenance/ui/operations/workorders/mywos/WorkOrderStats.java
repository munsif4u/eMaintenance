package com.example.emaintenance.ui.operations.workorders.mywos;

public class WorkOrderStats {
    private int total;
    private int pending;
    private int active;
    private int completed;

    public WorkOrderStats(int total, int pending, int active, int completed) {
        this.total = total;
        this.pending = pending;
        this.active = active;
        this.completed = completed;
    }
    public int getTotal() {
        return total;
    }
    public int getPending() {
        return pending;
    }
    public int getActive() {
        return active;
    }
    public int getCompleted() {
        return completed;
    }
}
