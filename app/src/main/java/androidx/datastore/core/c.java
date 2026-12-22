package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f13179a;

    public c(int i10) {
        this.f13179a = new AtomicInteger(i10);
    }

    public final int decrementAndGet() {
        return this.f13179a.decrementAndGet();
    }

    public final int get() {
        return this.f13179a.get();
    }

    public final int getAndIncrement() {
        return this.f13179a.getAndIncrement();
    }

    public final int incrementAndGet() {
        return this.f13179a.incrementAndGet();
    }

    public /* synthetic */ c(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
