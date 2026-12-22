package org.koin.core.logger;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import nd.e;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lorg/koin/core/logger/Level;", "", "<init>", "(Ljava/lang/String;I)V", e.LEVEL_NAME_DEBUG, e.LEVEL_NAME_INFO, e.LEVEL_NAME_WARNING, "ERROR", e.LEVEL_NAME_NONE, "koin-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Level {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Level[] $VALUES;
    public static final Level DEBUG = new Level(e.LEVEL_NAME_DEBUG, 0);
    public static final Level INFO = new Level(e.LEVEL_NAME_INFO, 1);
    public static final Level WARNING = new Level(e.LEVEL_NAME_WARNING, 2);
    public static final Level ERROR = new Level("ERROR", 3);
    public static final Level NONE = new Level(e.LEVEL_NAME_NONE, 4);

    private static final /* synthetic */ Level[] $values() {
        return new Level[]{DEBUG, INFO, WARNING, ERROR, NONE};
    }

    static {
        Level[] levelArr$values = $values();
        $VALUES = levelArr$values;
        $ENTRIES = b.enumEntries(levelArr$values);
    }

    private Level(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static Level valueOf(String str) {
        return (Level) Enum.valueOf(Level.class, str);
    }

    public static Level[] values() {
        return (Level[]) $VALUES.clone();
    }
}
