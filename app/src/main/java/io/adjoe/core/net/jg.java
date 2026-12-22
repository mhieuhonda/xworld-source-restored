package io.adjoe.core.net;

import io.adjoe.sdk.Playtime;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class jg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f26259a;

    static {
        int[] iArr = new int[Playtime.CampaignType.values().length];
        f26259a = iArr;
        try {
            iArr[Playtime.CampaignType.ORGANIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f26259a[Playtime.CampaignType.AFFILIATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f26259a[Playtime.CampaignType.INCENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f26259a[Playtime.CampaignType.NETWORK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f26259a[Playtime.CampaignType.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
