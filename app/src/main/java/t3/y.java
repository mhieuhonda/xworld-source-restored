package t3;

import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y extends u {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f45904d;

    public y(@NotNull i iVar) {
        this.f45904d = iVar;
    }

    @Override // java.util.Iterator
    @NotNull
    public Map.Entry<Object, Object> next() {
        x3.a.m6811assert(hasNextKey());
        setIndex(getIndex() + 2);
        return new c(this.f45904d, getBuffer()[getIndex() - 2], getBuffer()[getIndex() - 1]);
    }
}
