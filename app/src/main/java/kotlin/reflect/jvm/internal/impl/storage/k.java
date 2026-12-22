package kotlin.reflect.jvm.internal.impl.storage;

/* JADX INFO: loaded from: classes6.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Thread f32192b = Thread.currentThread();

    public k(Object obj) {
        this.f32191a = obj;
    }

    public Object getValue() {
        if (hasValue()) {
            return this.f32191a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean hasValue() {
        return this.f32192b == Thread.currentThread();
    }
}
