package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f18098a;

    static {
        d dVar;
        try {
            dVar = (d) com.fasterxml.jackson.databind.util.g.createInstance(e.class, false);
        } catch (Throwable unused) {
            dVar = null;
        }
        f18098a = dVar;
    }

    public static d instance() {
        return f18098a;
    }

    public abstract PropertyName findConstructorName(AnnotatedParameter annotatedParameter);

    public abstract Boolean findTransient(com.fasterxml.jackson.databind.introspect.a aVar);

    public abstract Boolean hasCreatorAnnotation(com.fasterxml.jackson.databind.introspect.a aVar);
}
