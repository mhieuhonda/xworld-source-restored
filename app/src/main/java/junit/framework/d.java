package junit.framework;

import org.junit.runner.Description;

/* JADX INFO: loaded from: classes6.dex */
public class d implements f, org.junit.runner.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Description f29808a;

    public d(Description description) {
        this.f29808a = description;
    }

    @Override // junit.framework.f
    public int countTestCases() {
        return 1;
    }

    @Override // org.junit.runner.b
    public Description getDescription() {
        return this.f29808a;
    }

    @Override // junit.framework.f
    public void run(j jVar) {
        throw new RuntimeException("This test stub created only for informational purposes.");
    }

    public String toString() {
        return getDescription().toString();
    }
}
