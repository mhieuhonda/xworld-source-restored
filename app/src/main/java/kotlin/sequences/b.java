package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends kotlin.collections.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f32405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f32406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f32407e;

    public b(@NotNull Iterator<Object> source, @NotNull Function1<Object, Object> keySelector) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        this.f32405c = source;
        this.f32406d = keySelector;
        this.f32407e = new HashSet();
    }

    @Override // kotlin.collections.c
    public void computeNext() {
        while (this.f32405c.hasNext()) {
            Object next = this.f32405c.next();
            if (this.f32407e.add(this.f32406d.invoke(next))) {
                setNext(next);
                return;
            }
        }
        done();
    }
}
