package com.appsflyer.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class AFi1qSDK {
    public int AFInAppEventParameterName;
    public int AFInAppEventType;
    public int valueOf;

    public static void AFInAppEventType(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }

    public static int AFInAppEventType(int i10) {
        int[][] iArr = AFi1xSDK.AFKeystoreWrapper.AFInAppEventType;
        return ((iArr[0][(i10 >>> 24) & 255] + iArr[1][(i10 >>> 16) & 255]) ^ iArr[2][(i10 >>> 8) & 255]) + iArr[3][i10 & 255];
    }
}
