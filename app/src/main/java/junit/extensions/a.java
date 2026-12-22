package junit.extensions;

import junit.framework.f;
import junit.framework.j;

/* JADX INFO: loaded from: classes6.dex */
public class a extends junit.framework.a implements f {
    protected f fTest;

    public a(f fVar) {
        this.fTest = fVar;
    }

    public void basicRun(j jVar) {
        this.fTest.run(jVar);
    }

    @Override // junit.framework.f
    public int countTestCases() {
        return this.fTest.countTestCases();
    }

    public f getTest() {
        return this.fTest;
    }

    @Override // junit.framework.f
    public void run(j jVar) {
        basicRun(jVar);
    }

    public String toString() {
        return this.fTest.toString();
    }
}
