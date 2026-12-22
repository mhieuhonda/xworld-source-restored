package xi;

import cj.h;
import org.junit.internal.AssumptionViolatedException;

/* JADX INFO: loaded from: classes7.dex */
public class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f47733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f47734b;

    public a(h hVar, Class<? extends Throwable> cls) {
        this.f47733a = hVar;
        this.f47734b = cls;
    }

    @Override // cj.h
    public void evaluate() throws Exception {
        try {
            this.f47733a.evaluate();
            throw new AssertionError("Expected exception: " + this.f47734b.getName());
        } catch (AssumptionViolatedException e10) {
            throw e10;
        } catch (Throwable th2) {
            if (this.f47734b.isAssignableFrom(th2.getClass())) {
                return;
            }
            throw new Exception("Unexpected exception, expected<" + this.f47734b.getName() + "> but was<" + th2.getClass().getName() + ">", th2);
        }
    }
}
