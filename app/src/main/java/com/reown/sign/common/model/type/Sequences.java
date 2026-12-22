package com.reown.sign.common.model.type;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/reown/sign/common/model/type/Sequences;", "", "<init>", "(Ljava/lang/String;I)V", "SESSION", "PAIRING", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Sequences {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Sequences[] $VALUES;
    public static final Sequences SESSION = new Sequences("SESSION", 0);
    public static final Sequences PAIRING = new Sequences("PAIRING", 1);

    private static final /* synthetic */ Sequences[] $values() {
        return new Sequences[]{SESSION, PAIRING};
    }

    static {
        Sequences[] sequencesArr$values = $values();
        $VALUES = sequencesArr$values;
        $ENTRIES = b.enumEntries(sequencesArr$values);
    }

    private Sequences(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static Sequences valueOf(String str) {
        return (Sequences) Enum.valueOf(Sequences.class, str);
    }

    public static Sequences[] values() {
        return (Sequences[]) $VALUES.clone();
    }
}
