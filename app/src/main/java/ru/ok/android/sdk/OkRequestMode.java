package ru.ok.android.sdk;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes8.dex */
public enum OkRequestMode {
    SIGNED,
    UNSIGNED,
    SDK_SESSION;

    public static final EnumSet<OkRequestMode> DEFAULT = EnumSet.of(SIGNED);
}
