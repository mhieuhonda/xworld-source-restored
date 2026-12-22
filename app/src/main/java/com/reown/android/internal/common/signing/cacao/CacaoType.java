package com.reown.android.internal.common.signing.cacao;

import com.reown.android.internal.common.signing.cacao.Cacao;
import kotlin.Metadata;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/reown/android/internal/common/signing/cacao/CacaoType;", "", "header", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "EIP4361", "CAIP222", "toHeader", "Lcom/reown/android/internal/common/signing/cacao/Cacao$Header;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CacaoType {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ CacaoType[] $VALUES;

    @NotNull
    private final String header;
    public static final CacaoType EIP4361 = new CacaoType("EIP4361", 0, "eip4361");
    public static final CacaoType CAIP222 = new CacaoType("CAIP222", 1, "caip222");

    private static final /* synthetic */ CacaoType[] $values() {
        return new CacaoType[]{EIP4361, CAIP222};
    }

    static {
        CacaoType[] cacaoTypeArr$values = $values();
        $VALUES = cacaoTypeArr$values;
        $ENTRIES = b.enumEntries(cacaoTypeArr$values);
    }

    private CacaoType(String str, int i10, String str2) {
        this.header = str2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static CacaoType valueOf(String str) {
        return (CacaoType) Enum.valueOf(CacaoType.class, str);
    }

    public static CacaoType[] values() {
        return (CacaoType[]) $VALUES.clone();
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final Cacao.Header toHeader() {
        return new Cacao.Header(this.header);
    }
}
