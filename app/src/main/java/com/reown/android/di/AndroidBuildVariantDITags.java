package com.reown.android.di;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/reown/android/di/AndroidBuildVariantDITags;", "", "<init>", "(Ljava/lang/String;I)V", "DB_PASSPHRASE", "ANDROID_CORE_DATABASE", "ANDROID_CORE_DATABASE_DRIVER", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidBuildVariantDITags {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ AndroidBuildVariantDITags[] $VALUES;
    public static final AndroidBuildVariantDITags DB_PASSPHRASE = new AndroidBuildVariantDITags("DB_PASSPHRASE", 0);
    public static final AndroidBuildVariantDITags ANDROID_CORE_DATABASE = new AndroidBuildVariantDITags("ANDROID_CORE_DATABASE", 1);
    public static final AndroidBuildVariantDITags ANDROID_CORE_DATABASE_DRIVER = new AndroidBuildVariantDITags("ANDROID_CORE_DATABASE_DRIVER", 2);

    private static final /* synthetic */ AndroidBuildVariantDITags[] $values() {
        return new AndroidBuildVariantDITags[]{DB_PASSPHRASE, ANDROID_CORE_DATABASE, ANDROID_CORE_DATABASE_DRIVER};
    }

    static {
        AndroidBuildVariantDITags[] androidBuildVariantDITagsArr$values = $values();
        $VALUES = androidBuildVariantDITagsArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(androidBuildVariantDITagsArr$values);
    }

    private AndroidBuildVariantDITags(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static AndroidBuildVariantDITags valueOf(String str) {
        return (AndroidBuildVariantDITags) Enum.valueOf(AndroidBuildVariantDITags.class, str);
    }

    public static AndroidBuildVariantDITags[] values() {
        return (AndroidBuildVariantDITags[]) $VALUES.clone();
    }
}
