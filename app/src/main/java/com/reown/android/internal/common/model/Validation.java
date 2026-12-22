package com.reown.android.internal.common.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/reown/android/internal/common/model/Validation;", "", "<init>", "(Ljava/lang/String;I)V", "VALID", "INVALID", "UNKNOWN", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Validation {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Validation[] $VALUES;
    public static final Validation VALID = new Validation("VALID", 0);
    public static final Validation INVALID = new Validation("INVALID", 1);
    public static final Validation UNKNOWN = new Validation("UNKNOWN", 2);

    private static final /* synthetic */ Validation[] $values() {
        return new Validation[]{VALID, INVALID, UNKNOWN};
    }

    static {
        Validation[] validationArr$values = $values();
        $VALUES = validationArr$values;
        $ENTRIES = b.enumEntries(validationArr$values);
    }

    private Validation(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static Validation valueOf(String str) {
        return (Validation) Enum.valueOf(Validation.class, str);
    }

    public static Validation[] values() {
        return (Validation[]) $VALUES.clone();
    }
}
