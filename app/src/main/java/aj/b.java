package aj;

import aj.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.StoppedByUserException;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f391a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f392b = false;

    public class a extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Description f393c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Description description) {
            super(b.this);
            this.f393c = description;
        }

        @Override // aj.b.h
        public void notifyListener(aj.a aVar) throws Exception {
            aVar.testRunStarted(this.f393c);
        }
    }

    /* JADX INFO: renamed from: aj.b$b, reason: collision with other inner class name */
    public class C0009b extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Result f395c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0009b(Result result) {
            super(b.this);
            this.f395c = result;
        }

        @Override // aj.b.h
        public void notifyListener(aj.a aVar) throws Exception {
            aVar.testRunFinished(this.f395c);
        }
    }

    public class c extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Description f397c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Description description) {
            super(b.this);
            this.f397c = description;
        }

        @Override // aj.b.h
        public void notifyListener(aj.a aVar) throws Exception {
            aVar.testStarted(this.f397c);
        }
    }

    public class d extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f399c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list, List list2) {
            super(list);
            this.f399c = list2;
        }

        @Override // aj.b.h
        public void notifyListener(aj.a aVar) throws Exception {
            Iterator it = this.f399c.iterator();
            while (it.hasNext()) {
                aVar.testFailure((Failure) it.next());
            }
        }
    }

    public class e extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Failure f401c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Failure failure) {
            super(b.this);
            this.f401c = failure;
        }

        @Override // aj.b.h
        public void notifyListener(aj.a aVar) throws Exception {
            aVar.testAssumptionFailure(this.f401c);
        }
    }

    public class f extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Description f403c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Description description) {
            super(b.this);
            this.f403c = description;
        }

        @Override // aj.b.h
        public void notifyListener(aj.a aVar) throws Exception {
            aVar.testIgnored(this.f403c);
        }
    }

    public class g extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Description f405c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Description description) {
            super(b.this);
            this.f405c = description;
        }

        @Override // aj.b.h
        public void notifyListener(aj.a aVar) throws Exception {
            aVar.testFinished(this.f405c);
        }
    }

    public abstract class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f407a;

        public h(b bVar) {
            this(bVar.f391a);
        }

        public void a() {
            int size = this.f407a.size();
            ArrayList arrayList = new ArrayList(size);
            ArrayList arrayList2 = new ArrayList(size);
            for (aj.a aVar : this.f407a) {
                try {
                    notifyListener(aVar);
                    arrayList.add(aVar);
                } catch (Exception e10) {
                    arrayList2.add(new Failure(Description.TEST_MECHANISM, e10));
                }
            }
            b.this.c(arrayList, arrayList2);
        }

        public abstract void notifyListener(aj.a aVar) throws Exception;

        public h(List list) {
            this.f407a = list;
        }
    }

    public void addFirstListener(aj.a aVar) {
        if (aVar == null) {
            throw new NullPointerException("Cannot add a null listener");
        }
        this.f391a.add(0, d(aVar));
    }

    public void addListener(aj.a aVar) {
        if (aVar == null) {
            throw new NullPointerException("Cannot add a null listener");
        }
        this.f391a.add(d(aVar));
    }

    public final void c(List list, List list2) {
        if (list2.isEmpty()) {
            return;
        }
        new d(list, list2).a();
    }

    public aj.a d(aj.a aVar) {
        return aVar.getClass().isAnnotationPresent(a.InterfaceC0008a.class) ? aVar : new aj.c(aVar, this);
    }

    public void fireTestAssumptionFailed(Failure failure) {
        new e(failure).a();
    }

    public void fireTestFailure(Failure failure) {
        c(this.f391a, Arrays.asList(failure));
    }

    public void fireTestFinished(Description description) {
        new g(description).a();
    }

    public void fireTestIgnored(Description description) {
        new f(description).a();
    }

    public void fireTestRunFinished(Result result) {
        new C0009b(result).a();
    }

    public void fireTestRunStarted(Description description) {
        new a(description).a();
    }

    public void fireTestStarted(Description description) throws StoppedByUserException {
        if (this.f392b) {
            throw new StoppedByUserException();
        }
        new c(description).a();
    }

    public void pleaseStop() {
        this.f392b = true;
    }

    public void removeListener(aj.a aVar) {
        if (aVar == null) {
            throw new NullPointerException("Cannot remove a null listener");
        }
        this.f391a.remove(d(aVar));
    }
}
