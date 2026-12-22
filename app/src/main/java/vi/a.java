package vi;

import org.junit.runner.f;
import org.junit.runner.h;

/* JADX INFO: loaded from: classes7.dex */
public class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f47200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f47201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile h f47203d;

    public a(Class<?> cls, boolean z10) {
        this.f47200a = new Object();
        this.f47201b = cls;
        this.f47202c = z10;
    }

    @Override // org.junit.runner.f
    public h getRunner() {
        if (this.f47203d == null) {
            synchronized (this.f47200a) {
                try {
                    if (this.f47203d == null) {
                        this.f47203d = new ui.a(this.f47202c).safeRunnerForClass(this.f47201b);
                    }
                } finally {
                }
            }
        }
        return this.f47203d;
    }

    public a(Class<?> cls) {
        this(cls, true);
    }
}
