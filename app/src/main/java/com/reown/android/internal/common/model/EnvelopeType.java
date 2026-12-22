package com.reown.android.internal.common.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/reown/android/internal/common/model/EnvelopeType;", "", "id", "", "<init>", "(Ljava/lang/String;IB)V", "getId", "()B", "ZERO", "ONE", "TWO", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EnvelopeType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnvelopeType[] $VALUES;
    private final byte id;
    public static final EnvelopeType ZERO = new EnvelopeType("ZERO", 0, (byte) 0);
    public static final EnvelopeType ONE = new EnvelopeType("ONE", 1, (byte) 1);
    public static final EnvelopeType TWO = new EnvelopeType("TWO", 2, (byte) 2);

    private static final /* synthetic */ EnvelopeType[] $values() {
        return new EnvelopeType[]{ZERO, ONE, TWO};
    }

    static {
        EnvelopeType[] envelopeTypeArr$values = $values();
        $VALUES = envelopeTypeArr$values;
        $ENTRIES = b.enumEntries(envelopeTypeArr$values);
    }

    private EnvelopeType(String str, int i10, byte b10) {
        this.id = b10;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static EnvelopeType valueOf(String str) {
        return (EnvelopeType) Enum.valueOf(EnvelopeType.class, str);
    }

    public static EnvelopeType[] values() {
        return (EnvelopeType[]) $VALUES.clone();
    }

    public final byte getId() {
        return this.id;
    }
}
