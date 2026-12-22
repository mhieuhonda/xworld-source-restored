package io.adjoe.foundation;

import io.adjoe.internal.lifecycle.AppState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27051a;

    static {
        int[] iArr = new int[AppState.values().length];
        try {
            iArr[AppState.FOREGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppState.BACKGROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f27051a = iArr;
    }
}
