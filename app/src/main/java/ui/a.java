package ui;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a extends cj.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f46711b;

    public a(boolean z10) {
        this.f46711b = z10;
    }

    public b annotatedBuilder() {
        return new b(this);
    }

    public c ignoredBuilder() {
        return new c();
    }

    public e junit3Builder() {
        return new e();
    }

    public f junit4Builder() {
        return new f();
    }

    @Override // cj.f
    public org.junit.runner.h runnerForClass(Class<?> cls) throws Throwable {
        Iterator it = Arrays.asList(ignoredBuilder(), annotatedBuilder(), suiteMethodBuilder(), junit3Builder(), junit4Builder()).iterator();
        while (it.hasNext()) {
            org.junit.runner.h hVarSafeRunnerForClass = ((cj.f) it.next()).safeRunnerForClass(cls);
            if (hVarSafeRunnerForClass != null) {
                return hVarSafeRunnerForClass;
            }
        }
        return null;
    }

    public cj.f suiteMethodBuilder() {
        return this.f46711b ? new h() : new g();
    }
}
