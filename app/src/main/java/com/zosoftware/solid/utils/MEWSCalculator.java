package com.zosoftware.solid.utils;

public class MEWSCalculator {

    public static int calculateEwsScore(int heartRate, int systolicBp, int respiratoryRate, double temperature, int consciousnessLevel) {
        int score = 0;

        // 心率评分
        if (heartRate >= 130) {
            score += 3;
        } else if (heartRate >= 111) {
            score += 2;
        } else if (heartRate >= 101 || heartRate >= 41 && heartRate <= 50) {
            score += 1;
        } else if (heartRate <= 40) {
            score += 2;
        }

        // 收缩压评分
        if (systolicBp <= 70) {
            score += 3;
        } else if ((systolicBp >= 71 && systolicBp <= 80) || (systolicBp >= 200)) {
            score += 2;
        } else if (systolicBp >= 81 && systolicBp <= 100) {
            score += 1;
        }

        // 呼吸频率评分
        if (respiratoryRate >= 30) {
            score += 3;
        } else if ((respiratoryRate >= 21 && respiratoryRate <= 29) || (respiratoryRate < 9)) {
            score += 2;
        } else if (respiratoryRate >= 15 && respiratoryRate <= 20) {
            score += 1;
        }

        // 体温评分
        if (temperature < 35.0 || temperature >= 38.5) {
            score += 2;
        }

        // 意识状态评分
        if (consciousnessLevel == 3) { // 昏迷
            score += 3;
        } else if (consciousnessLevel == 2) { // 昏睡
            score += 2;
        } else if (consciousnessLevel == 1) { // 嗜睡
            score += 1;
        }

        return score;
    }

    public static String getRiskLevel(int score) {
        if (score > 8) {
            return "高风险";
        } else if (score >= 5 && score <= 7) {
            return "中等风险";
        } else if (score >= 1 && score <= 4){
            return "低风险";
        } else {
            return "无风险";
        }
    }
}
