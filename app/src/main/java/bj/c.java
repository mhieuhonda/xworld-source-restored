package bj;

import cj.f;
import j$.util.DesugarCollections;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.h;
import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: classes7.dex */
public class c extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f16218f;

    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        Class[] value();
    }

    public c(Class<?> cls, f fVar) throws InitializationError {
        this(fVar, cls, k(cls));
    }

    public static h emptySuite() {
        try {
            return new c((Class<?>) null, (Class<?>[]) new Class[0]);
        } catch (InitializationError unused) {
            throw new RuntimeException("This shouldn't be possible");
        }
    }

    public static Class[] k(Class cls) throws InitializationError {
        a aVar = (a) cls.getAnnotation(a.class);
        if (aVar != null) {
            return aVar.value();
        }
        throw new InitializationError(String.format("class '%s' must have a SuiteClasses annotation", cls.getName()));
    }

    @Override // bj.b
    public List<h> getChildren() {
        return this.f16218f;
    }

    public c(f fVar, Class<?>[] clsArr) throws InitializationError {
        this((Class<?>) null, fVar.runners((Class<?>) null, clsArr));
    }

    @Override // bj.b
    public Description describeChild(h hVar) {
        return hVar.getDescription();
    }

    @Override // bj.b
    public void runChild(h hVar, aj.b bVar) {
        hVar.run(bVar);
    }

    public c(Class<?> cls, Class<?>[] clsArr) throws InitializationError {
        this(new ui.a(true), cls, clsArr);
    }

    public c(f fVar, Class<?> cls, Class<?>[] clsArr) throws InitializationError {
        this(cls, fVar.runners(cls, clsArr));
    }

    public c(Class<?> cls, List<h> list) throws InitializationError {
        super(cls);
        this.f16218f = DesugarCollections.unmodifiableList(list);
    }
}
