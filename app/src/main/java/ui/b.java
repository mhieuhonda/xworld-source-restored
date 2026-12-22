package ui;

import java.lang.reflect.Modifier;
import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: classes7.dex */
public class b extends cj.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cj.f f46712b;

    public b(cj.f fVar) {
        this.f46712b = fVar;
    }

    public org.junit.runner.h buildRunner(Class<? extends org.junit.runner.h> cls, Class<?> cls2) throws Exception {
        try {
            return cls.getConstructor(Class.class).newInstance(cls2);
        } catch (NoSuchMethodException unused) {
            try {
                return cls.getConstructor(Class.class, cj.f.class).newInstance(cls2, this.f46712b);
            } catch (NoSuchMethodException unused2) {
                String simpleName = cls.getSimpleName();
                throw new InitializationError(String.format("Custom runner class %s should have a public constructor with signature %s(Class testClass)", simpleName, simpleName));
            }
        }
    }

    public final Class d(Class cls) {
        if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return null;
        }
        return cls.getEnclosingClass();
    }

    @Override // cj.f
    public org.junit.runner.h runnerForClass(Class<?> cls) throws Exception {
        Class clsD = cls;
        while (clsD != null) {
            org.junit.runner.g gVar = (org.junit.runner.g) clsD.getAnnotation(org.junit.runner.g.class);
            if (gVar != null) {
                return buildRunner(gVar.value(), cls);
            }
            clsD = d(clsD);
        }
        return null;
    }
}
