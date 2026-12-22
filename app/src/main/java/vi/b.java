package vi;

import org.junit.runner.f;
import org.junit.runner.h;
import org.junit.runner.manipulation.NoTestsRemainException;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f47204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zi.a f47205b;

    public b(f fVar, zi.a aVar) {
        this.f47204a = fVar;
        this.f47205b = aVar;
    }

    @Override // org.junit.runner.f
    public h getRunner() {
        try {
            h runner = this.f47204a.getRunner();
            this.f47205b.apply(runner);
            return runner;
        } catch (NoTestsRemainException unused) {
            return new org.junit.internal.runners.a(zi.a.class, new Exception(String.format("No tests found matching %s from %s", this.f47205b.describe(), this.f47204a.toString())));
        }
    }
}
