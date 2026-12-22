package androidx.compose.ui.platform;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i5 implements Sequence {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f10024a = new ArrayList();

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<h5> iterator() {
        return this.f10024a.iterator();
    }

    public final void set(@NotNull String str, Object obj) {
        this.f10024a.add(new h5(str, obj));
    }
}
