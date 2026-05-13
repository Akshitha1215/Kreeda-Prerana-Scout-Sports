package com.example.kreedapreranascoutsports;

public class PerformanceModel {

    String name;
    String event;
    String score;
    String timing;

    public PerformanceModel() {

    }

    public PerformanceModel(String name,
                            String event,
                            String score,
                            String timing) {

        this.name = name;
        this.event = event;
        this.score = score;
        this.timing = timing;
    }

    public String getName() {
        return name;
    }

    public String getEvent() {
        return event;
    }

    public String getScore() {
        return score;
    }

    public String getTiming() {
        return timing;
    }
}