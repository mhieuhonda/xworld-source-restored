package io.adjoe.internal;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lio/adjoe/internal/InitType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "AUTO", "EXPLICIT", "IMPLICIT", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InitType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ InitType[] $VALUES;
    public static final InitType AUTO = new InitType("AUTO", 0, "autoInit");
    public static final InitType EXPLICIT = new InitType("EXPLICIT", 1, "explicitInit");
    public static final InitType IMPLICIT = new InitType("IMPLICIT", 2, "implicitInit");

    @NotNull
    private final String type;

    private static final /* synthetic */ InitType[] $values() {
        return new InitType[]{AUTO, EXPLICIT, IMPLICIT};
    }

    static {
        InitType[] initTypeArr$values = $values();
        $VALUES = initTypeArr$values;
        $ENTRIES = b.enumEntries(initTypeArr$values);
    }

    private InitType(String str, int i10, String str2) {
        this.type = str2;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static InitType valueOf(String str) {
        return (InitType) Enum.valueOf(InitType.class, str);
    }

    public static InitType[] values() {
        return (InitType[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
