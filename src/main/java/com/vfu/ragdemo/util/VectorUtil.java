package com.vfu.ragdemo.util;

import java.util.List;

public class VectorUtil {

    public static double cosine(
            List<Double> a,
            List<Double> b) {

        double dot = 0, na = 0, nb = 0;

        for (int i = 0; i < a.size(); i++) {
            dot += a.get(i) * b.get(i);
            na += Math.pow(a.get(i), 2);
            nb += Math.pow(b.get(i), 2);
        }

        return dot / (
                Math.sqrt(na) *
                        Math.sqrt(nb) + 0.00001);
    }
}
