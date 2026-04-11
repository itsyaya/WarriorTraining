package com.warriortraining.utils;

public final class MathUtil {

    private MathUtil() {
    }

    public static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    public static double clamp01(double value) {
        return clamp(value, 0.0, 1.0);
    }

    public static double lerp(double start, double end, double alpha) {
        return start + (end - start) * clamp01(alpha);
    }

    public static double smoothStep(double value) {
        double t = clamp01(value);
        return t * t * (3.0 - 2.0 * t);
    }
}