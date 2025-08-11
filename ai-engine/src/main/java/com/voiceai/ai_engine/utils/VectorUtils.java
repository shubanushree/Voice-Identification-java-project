package com.voiceai.ai_engine.utils;

import java.util.Arrays;

public class VectorUtils {

    /**
     * Converts a comma-separated String vector (e.g., "0.1,0.2,0.3")
     * into a double array.
     */
    public static double[] fromString(String vectorStr) {
        if (vectorStr == null || vectorStr.trim().isEmpty()) return new double[0];

        return Arrays.stream(vectorStr.split(","))
                     .mapToDouble(Double::parseDouble)
                     .toArray();
    }

    /**
     * Converts a double[] vector into a comma-separated string
     * (e.g., [0.1, 0.2, 0.3] -> "0.1,0.2,0.3")
     */
    public static String toString(double[] vector) {
        if (vector == null || vector.length == 0) return "";
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vector.length; i++) {
            sb.append(vector[i]);
            if (i < vector.length - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /**
     * Computes cosine similarity between two double vectors.
     */
    public static double cosineSimilarity(double[] v1, double[] v2) {
        if (v1 == null || v2 == null || v1.length != v2.length || v1.length == 0)
            return 0.0;

        double dot = 0.0, normA = 0.0, normB = 0.0;

        for (int i = 0; i < v1.length; i++) {
            dot += v1[i] * v2[i];
            normA += v1[i] * v1[i];
            normB += v2[i] * v2[i];
        }

        if (normA == 0 || normB == 0) return 0.0;

        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
    }
}
