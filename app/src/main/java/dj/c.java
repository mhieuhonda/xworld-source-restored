package dj;

import cj.i;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements dj.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f24252a;

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final dj.b f24253a = new dj.b();

        public b() {
        }

        public abstract Iterable a(i iVar);

        public final List b(cj.a aVar) {
            ArrayList arrayList = new ArrayList();
            for (Annotation annotation : aVar.getAnnotations()) {
                f fVar = (f) annotation.annotationType().getAnnotation(f.class);
                if (fVar != null) {
                    arrayList.addAll(c(f24253a.createAnnotationValidator(fVar), aVar));
                }
            }
            return arrayList;
        }

        public abstract List c(dj.a aVar, cj.a aVar2);

        public List<Exception> validateTestClass(i iVar) {
            ArrayList arrayList = new ArrayList();
            Iterator it = a(iVar).iterator();
            while (it.hasNext()) {
                arrayList.addAll(b((cj.a) it.next()));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: dj.c$c, reason: collision with other inner class name */
    public static class C0353c extends b {
        public C0353c() {
            super();
        }

        @Override // dj.c.b
        public Iterable a(i iVar) {
            return Collections.singletonList(iVar);
        }

        @Override // dj.c.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List c(dj.a aVar, i iVar) {
            return aVar.validateAnnotatedClass(iVar);
        }
    }

    public static class d extends b {
        public d() {
            super();
        }

        @Override // dj.c.b
        public Iterable a(i iVar) {
            return iVar.getAnnotatedFields();
        }

        @Override // dj.c.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List c(dj.a aVar, cj.b bVar) {
            return aVar.validateAnnotatedField(bVar);
        }
    }

    public static class e extends b {
        public e() {
            super();
        }

        @Override // dj.c.b
        public Iterable a(i iVar) {
            return iVar.getAnnotatedMethods();
        }

        @Override // dj.c.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List c(dj.a aVar, cj.d dVar) {
            return aVar.validateAnnotatedMethod(dVar);
        }
    }

    static {
        f24252a = Arrays.asList(new C0353c(), new e(), new d());
    }

    @Override // dj.e
    public List<Exception> validateTestClass(i iVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = f24252a.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((b) it.next()).validateTestClass(iVar));
        }
        return arrayList;
    }
}
