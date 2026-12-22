package junit.framework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;

/* JADX INFO: loaded from: classes6.dex */
public class JUnit4TestAdapterCache extends HashMap<Description, f> {
    private static final JUnit4TestAdapterCache fInstance = new JUnit4TestAdapterCache();
    private static final long serialVersionUID = 1;

    public class a extends aj.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f29798a;

        public a(j jVar) {
            this.f29798a = jVar;
        }

        @Override // aj.a
        public void testFailure(Failure failure) throws Exception {
            this.f29798a.addError(JUnit4TestAdapterCache.this.asTest(failure.getDescription()), failure.getException());
        }

        @Override // aj.a
        public void testFinished(Description description) throws Exception {
            this.f29798a.endTest(JUnit4TestAdapterCache.this.asTest(description));
        }

        @Override // aj.a
        public void testStarted(Description description) throws Exception {
            this.f29798a.startTest(JUnit4TestAdapterCache.this.asTest(description));
        }
    }

    public static JUnit4TestAdapterCache getDefault() {
        return fInstance;
    }

    public f asTest(Description description) {
        if (description.isSuite()) {
            return createTest(description);
        }
        if (!containsKey(description)) {
            put(description, createTest(description));
        }
        return get(description);
    }

    public List<f> asTestList(Description description) {
        if (description.isTest()) {
            return Arrays.asList(asTest(description));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Description> it = description.getChildren().iterator();
        while (it.hasNext()) {
            arrayList.add(asTest(it.next()));
        }
        return arrayList;
    }

    public f createTest(Description description) {
        if (description.isTest()) {
            return new d(description);
        }
        k kVar = new k(description.getDisplayName());
        Iterator<Description> it = description.getChildren().iterator();
        while (it.hasNext()) {
            kVar.addTest(asTest(it.next()));
        }
        return kVar;
    }

    public aj.b getNotifier(j jVar, c cVar) {
        aj.b bVar = new aj.b();
        bVar.addListener(new a(jVar));
        return bVar;
    }
}
