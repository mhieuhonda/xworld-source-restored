package junit.framework;

import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.manipulation.NoTestsRemainException;

/* JADX INFO: loaded from: classes6.dex */
public class c implements f, zi.b, zi.c, org.junit.runner.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f29805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.junit.runner.h f29806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JUnit4TestAdapterCache f29807c;

    public c(Class<?> cls) {
        this(cls, JUnit4TestAdapterCache.getDefault());
    }

    public final boolean a(Description description) {
        return description.getAnnotation(si.h.class) != null;
    }

    public final Description b(Description description) {
        if (a(description)) {
            return Description.EMPTY;
        }
        Description descriptionChildlessCopy = description.childlessCopy();
        Iterator<Description> it = description.getChildren().iterator();
        while (it.hasNext()) {
            Description descriptionB = b(it.next());
            if (!descriptionB.isEmpty()) {
                descriptionChildlessCopy.addChild(descriptionB);
            }
        }
        return descriptionChildlessCopy;
    }

    @Override // junit.framework.f
    public int countTestCases() {
        return this.f29806b.testCount();
    }

    @Override // zi.b
    public void filter(zi.a aVar) throws NoTestsRemainException {
        aVar.apply(this.f29806b);
    }

    @Override // org.junit.runner.b
    public Description getDescription() {
        return b(this.f29806b.getDescription());
    }

    public Class<?> getTestClass() {
        return this.f29805a;
    }

    public List<f> getTests() {
        return this.f29807c.asTestList(getDescription());
    }

    @Override // junit.framework.f
    public void run(j jVar) {
        this.f29806b.run(this.f29807c.getNotifier(jVar, this));
    }

    @Override // zi.c
    public void sort(zi.d dVar) {
        dVar.apply(this.f29806b);
    }

    public String toString() {
        return this.f29805a.getName();
    }

    public c(Class<?> cls, JUnit4TestAdapterCache jUnit4TestAdapterCache) {
        this.f29807c = jUnit4TestAdapterCache;
        this.f29805a = cls;
        this.f29806b = org.junit.runner.f.classWithoutSuiteMethod(cls).getRunner();
    }
}
