package org.junit.internal.runners.rules;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static final a CLASS_RULE_METHOD_VALIDATOR;
    public static final a CLASS_RULE_VALIDATOR;
    public static final a RULE_METHOD_VALIDATOR;
    public static final a RULE_VALIDATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f36352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f36354c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class f36355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f36356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f36357c;

        public a d() {
            return new a(this);
        }

        public b e() {
            this.f36356b = true;
            return this;
        }

        public b f(k kVar) {
            this.f36357c.add(kVar);
            return this;
        }

        public b(Class cls) {
            this.f36355a = cls;
            this.f36356b = false;
            this.f36357c = new ArrayList();
        }
    }

    public static final class c implements k {
        public c() {
        }

        public final boolean a(cj.c cVar) {
            return Modifier.isPublic(cVar.getDeclaringClass().getModifiers());
        }

        @Override // org.junit.internal.runners.rules.a.k
        public void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (a(cVar)) {
                return;
            }
            list.add(new ValidationError(cVar, cls, "must be declared in a public class."));
        }
    }

    public static final class d implements k {
        public d() {
        }

        @Override // org.junit.internal.runners.rules.a.k
        public void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (a.f(cVar)) {
                return;
            }
            list.add(new ValidationError(cVar, cls, "must implement MethodRule or TestRule."));
        }
    }

    public static final class e implements k {
        public e() {
        }

        @Override // org.junit.internal.runners.rules.a.k
        public void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (a.g(cVar)) {
                return;
            }
            list.add(new ValidationError(cVar, cls, "must implement TestRule."));
        }
    }

    public static final class f implements k {
        public f() {
        }

        @Override // org.junit.internal.runners.rules.a.k
        public void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            boolean zE = a.e(cVar);
            boolean z10 = cVar.getAnnotation(si.f.class) != null;
            if (cVar.isStatic()) {
                if (zE || !z10) {
                    list.add(new ValidationError(cVar, cls, a.e(cVar) ? "must not be static." : "must not be static or it must be annotated with @ClassRule."));
                }
            }
        }
    }

    public static final class g implements k {
        public g() {
        }

        @Override // org.junit.internal.runners.rules.a.k
        public void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (cVar.isPublic()) {
                return;
            }
            list.add(new ValidationError(cVar, cls, "must be public."));
        }
    }

    public static final class h implements k {
        public h() {
        }

        @Override // org.junit.internal.runners.rules.a.k
        public void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (cVar.isStatic()) {
                return;
            }
            list.add(new ValidationError(cVar, cls, "must be static."));
        }
    }

    public static final class i implements k {
        public i() {
        }

        @Override // org.junit.internal.runners.rules.a.k
        public void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (a.f(cVar)) {
                return;
            }
            list.add(new ValidationError(cVar, cls, "must return an implementation of MethodRule or TestRule."));
        }
    }

    public static final class j implements k {
        public j() {
        }

        @Override // org.junit.internal.runners.rules.a.k
        public void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (a.g(cVar)) {
                return;
            }
            list.add(new ValidationError(cVar, cls, "must return an implementation of TestRule."));
        }
    }

    public interface k {
        void validate(cj.c cVar, Class<? extends Annotation> cls, List<Throwable> list);
    }

    static {
        CLASS_RULE_VALIDATOR = d().f(new c()).f(new h()).f(new g()).f(new e()).d();
        RULE_VALIDATOR = h().f(new f()).f(new g()).f(new d()).d();
        CLASS_RULE_METHOD_VALIDATOR = d().e().f(new c()).f(new h()).f(new g()).f(new j()).d();
        RULE_METHOD_VALIDATOR = h().e().f(new f()).f(new g()).f(new i()).d();
    }

    public a(b bVar) {
        this.f36352a = bVar.f36355a;
        this.f36353b = bVar.f36356b;
        this.f36354c = bVar.f36357c;
    }

    public static b d() {
        return new b(si.f.class);
    }

    public static boolean e(cj.c cVar) {
        return yi.a.class.isAssignableFrom(cVar.getType());
    }

    public static boolean f(cj.c cVar) {
        return e(cVar) || g(cVar);
    }

    public static boolean g(cj.c cVar) {
        return yi.c.class.isAssignableFrom(cVar.getType());
    }

    public static b h() {
        return new b(si.i.class);
    }

    public final void i(cj.c cVar, List list) {
        Iterator it = this.f36354c.iterator();
        while (it.hasNext()) {
            ((k) it.next()).validate(cVar, this.f36352a, list);
        }
    }

    public void validate(cj.i iVar, List<Throwable> list) {
        Iterator it = (this.f36353b ? iVar.getAnnotatedMethods(this.f36352a) : iVar.getAnnotatedFields(this.f36352a)).iterator();
        while (it.hasNext()) {
            i((cj.c) it.next(), list);
        }
    }
}
