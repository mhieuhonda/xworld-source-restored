package cj;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements a {
    public boolean a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (isShadowedBy((c) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // cj.a
    public abstract /* synthetic */ Annotation getAnnotation(Class cls);

    @Override // cj.a
    public abstract /* synthetic */ Annotation[] getAnnotations();

    public abstract Class<?> getDeclaringClass();

    public abstract int getModifiers();

    public abstract String getName();

    public abstract Class<?> getType();

    public boolean isPublic() {
        return Modifier.isPublic(getModifiers());
    }

    public abstract boolean isShadowedBy(c cVar);

    public boolean isStatic() {
        return Modifier.isStatic(getModifiers());
    }
}
