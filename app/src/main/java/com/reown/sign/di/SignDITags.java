package com.reown.sign.di;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/reown/sign/di/SignDITags;", "", "<init>", "(Ljava/lang/String;I)V", "SERIALIZER_SET", "DESERIALIZER_MAP", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SignDITags {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ SignDITags[] $VALUES;
    public static final SignDITags SERIALIZER_SET = new SignDITags("SERIALIZER_SET", 0);
    public static final SignDITags DESERIALIZER_MAP = new SignDITags("DESERIALIZER_MAP", 1);

    private static final /* synthetic */ SignDITags[] $values() {
        return new SignDITags[]{SERIALIZER_SET, DESERIALIZER_MAP};
    }

    static {
        SignDITags[] signDITagsArr$values = $values();
        $VALUES = signDITagsArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(signDITagsArr$values);
    }

    private SignDITags(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static SignDITags valueOf(String str) {
        return (SignDITags) Enum.valueOf(SignDITags.class, str);
    }

    public static SignDITags[] values() {
        return (SignDITags[]) $VALUES.clone();
    }
}
