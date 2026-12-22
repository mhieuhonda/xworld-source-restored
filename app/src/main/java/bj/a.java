package bj;

import androidx.appcompat.app.d0;
import cj.d;
import cj.h;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.junit.Test;
import org.junit.runner.Description;
import org.junit.runners.model.InitializationError;
import si.i;
import xi.e;
import xi.f;

/* JADX INFO: loaded from: classes7.dex */
public class a extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f16203f;

    /* JADX INFO: renamed from: bj.a$a, reason: collision with other inner class name */
    public class C0247a extends wi.b {
        public C0247a() {
        }

        @Override // wi.b
        public Object runReflectiveCall() throws Throwable {
            return a.this.createTest();
        }
    }

    public a(Class<?> cls) throws InitializationError {
        super(cls);
        this.f16203f = new ConcurrentHashMap();
    }

    @Override // bj.b
    public void collectInitializationErrors(List<Throwable> list) {
        super.collectInitializationErrors(list);
        validateNoNonStaticInnerClass(list);
        validateConstructor(list);
        validateInstanceMethods(list);
        validateFields(list);
        p(list);
    }

    public List<d> computeTestMethods() {
        return getTestClass().getAnnotatedMethods(Test.class);
    }

    public Object createTest() throws Exception {
        return getTestClass().getOnlyConstructor().newInstance(null);
    }

    @Override // bj.b
    public List<d> getChildren() {
        return computeTestMethods();
    }

    public List<yi.c> getTestRules(Object obj) {
        List<yi.c> annotatedMethodValues = getTestClass().getAnnotatedMethodValues(obj, i.class, yi.c.class);
        annotatedMethodValues.addAll(getTestClass().getAnnotatedFieldValues(obj, i.class, yi.c.class));
        return annotatedMethodValues;
    }

    public final boolean k(Test test) {
        return l(test) != null;
    }

    public final Class l(Test test) {
        if (test == null || test.expected() == Test.None.class) {
            return null;
        }
        return test.expected();
    }

    public final List m(Object obj) {
        return rules(obj);
    }

    public h methodBlock(d dVar) {
        try {
            Object objRun = new C0247a().run();
            return r(dVar, objRun, withAfters(dVar, objRun, withBefores(dVar, objRun, withPotentialTimeout(dVar, objRun, possiblyExpectingExceptions(dVar, objRun, methodInvoker(dVar, objRun))))));
        } catch (Throwable th2) {
            return new xi.b(th2);
        }
    }

    public h methodInvoker(d dVar, Object obj) {
        return new xi.d(dVar, obj);
    }

    public final long n(Test test) {
        if (test == null) {
            return 0L;
        }
        return test.timeout();
    }

    public final boolean o() {
        return getTestClass().getJavaClass().getConstructors().length == 1;
    }

    public final void p(List list) {
        org.junit.internal.runners.rules.a.RULE_METHOD_VALIDATOR.validate(getTestClass(), list);
    }

    public h possiblyExpectingExceptions(d dVar, Object obj, h hVar) {
        Test test = (Test) dVar.getAnnotation(Test.class);
        return k(test) ? new xi.a(hVar, l(test)) : hVar;
    }

    public final h q(d dVar, List list, Object obj, h hVar) {
        Iterator it = m(obj).iterator();
        while (it.hasNext()) {
            d0.a(it.next());
            if (!list.contains(null)) {
                throw null;
            }
        }
        return hVar;
    }

    public final h r(d dVar, Object obj, h hVar) {
        List<yi.c> testRules = getTestRules(obj);
        return s(dVar, testRules, q(dVar, testRules, obj, hVar));
    }

    public List<yi.a> rules(Object obj) {
        List<yi.a> annotatedMethodValues = getTestClass().getAnnotatedMethodValues(obj, i.class, yi.a.class);
        annotatedMethodValues.addAll(getTestClass().getAnnotatedFieldValues(obj, i.class, yi.a.class));
        return annotatedMethodValues;
    }

    public final h s(d dVar, List list, h hVar) {
        return list.isEmpty() ? hVar : new yi.b(hVar, list, describeChild(dVar));
    }

    public String testName(d dVar) {
        return dVar.getName();
    }

    public void validateConstructor(List<Throwable> list) {
        validateOnlyOneConstructor(list);
        validateZeroArgConstructor(list);
    }

    public void validateFields(List<Throwable> list) {
        org.junit.internal.runners.rules.a.RULE_VALIDATOR.validate(getTestClass(), list);
    }

    @Deprecated
    public void validateInstanceMethods(List<Throwable> list) {
        validatePublicVoidNoArgMethods(si.a.class, false, list);
        validatePublicVoidNoArgMethods(si.d.class, false, list);
        validateTestMethods(list);
        if (computeTestMethods().size() == 0) {
            list.add(new Exception("No runnable methods"));
        }
    }

    public void validateNoNonStaticInnerClass(List<Throwable> list) {
        if (getTestClass().isANonStaticInnerClass()) {
            list.add(new Exception("The inner class " + getTestClass().getName() + " is not static."));
        }
    }

    public void validateOnlyOneConstructor(List<Throwable> list) {
        if (o()) {
            return;
        }
        list.add(new Exception("Test class should have exactly one public constructor"));
    }

    public void validateTestMethods(List<Throwable> list) {
        validatePublicVoidNoArgMethods(Test.class, false, list);
    }

    public void validateZeroArgConstructor(List<Throwable> list) {
        if (getTestClass().isANonStaticInnerClass() || !o() || getTestClass().getOnlyConstructor().getParameterTypes().length == 0) {
            return;
        }
        list.add(new Exception("Test class should have exactly one public zero-argument constructor"));
    }

    public h withAfters(d dVar, Object obj, h hVar) {
        List<d> annotatedMethods = getTestClass().getAnnotatedMethods(si.a.class);
        return annotatedMethods.isEmpty() ? hVar : new e(hVar, annotatedMethods, obj);
    }

    public h withBefores(d dVar, Object obj, h hVar) {
        List<d> annotatedMethods = getTestClass().getAnnotatedMethods(si.d.class);
        return annotatedMethods.isEmpty() ? hVar : new f(hVar, annotatedMethods, obj);
    }

    @Deprecated
    public h withPotentialTimeout(d dVar, Object obj, h hVar) {
        long jN = n((Test) dVar.getAnnotation(Test.class));
        return jN <= 0 ? hVar : xi.c.builder().withTimeout(jN, TimeUnit.MILLISECONDS).build(hVar);
    }

    @Override // bj.b
    public Description describeChild(d dVar) {
        Description description = (Description) this.f16203f.get(dVar);
        if (description != null) {
            return description;
        }
        Description descriptionCreateTestDescription = Description.createTestDescription(getTestClass().getJavaClass(), testName(dVar), dVar.getAnnotations());
        this.f16203f.putIfAbsent(dVar, descriptionCreateTestDescription);
        return descriptionCreateTestDescription;
    }

    @Override // bj.b
    public boolean isIgnored(d dVar) {
        return dVar.getAnnotation(si.h.class) != null;
    }

    @Override // bj.b
    public void runChild(d dVar, aj.b bVar) {
        Description descriptionDescribeChild = describeChild(dVar);
        if (isIgnored(dVar)) {
            bVar.fireTestIgnored(descriptionDescribeChild);
        } else {
            runLeaf(methodBlock(dVar), descriptionDescribeChild, bVar);
        }
    }
}
