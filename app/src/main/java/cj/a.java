package cj;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    <T extends Annotation> T getAnnotation(Class<T> cls);

    Annotation[] getAnnotations();
}
