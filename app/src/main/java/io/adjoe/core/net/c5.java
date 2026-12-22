package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeEngagementType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f25947a;

    static {
        int[] iArr = new int[PlaytimeEngagementType.values().length];
        try {
            iArr[PlaytimeEngagementType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PlaytimeEngagementType.ENGAGED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f25947a = iArr;
    }
}
