package com.google.firebase.platforminfo;

import kotlin.g;

/* JADX INFO: loaded from: classes5.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            return g.CURRENT.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
