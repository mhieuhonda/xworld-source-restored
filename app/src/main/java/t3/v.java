package t3;

import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v extends u {
    public static final int $stable = 0;

    @Override // java.util.Iterator
    @NotNull
    public Map.Entry<Object, Object> next() {
        x3.a.m6811assert(hasNextKey());
        setIndex(getIndex() + 2);
        return new b(getBuffer()[getIndex() - 2], getBuffer()[getIndex() - 1]);
    }
}
