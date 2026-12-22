package androidx.compose.ui.platform;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class x5 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.b f10094a = new androidx.compose.runtime.collection.b(new Reference[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReferenceQueue f10095b = new ReferenceQueue();

    public final void a() {
        Reference referencePoll;
        do {
            referencePoll = this.f10095b.poll();
            if (referencePoll != null) {
                this.f10094a.remove(referencePoll);
            }
        } while (referencePoll != null);
    }

    public final int getSize() {
        a();
        return this.f10094a.getSize();
    }

    public final Object pop() {
        a();
        while (this.f10094a.isNotEmpty()) {
            Object obj = ((Reference) this.f10094a.removeAt(r0.getSize() - 1)).get();
            if (obj != null) {
                return obj;
            }
        }
        return null;
    }

    public final void push(Object obj) {
        a();
        this.f10094a.add(new WeakReference(obj, this.f10095b));
    }
}
