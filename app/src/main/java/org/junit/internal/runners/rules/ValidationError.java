package org.junit.internal.runners.rules;

import cj.c;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes7.dex */
class ValidationError extends Exception {
    public ValidationError(c cVar, Class<? extends Annotation> cls, String str) {
        super(String.format("The @%s '%s' %s", cls.getSimpleName(), cVar.getName(), str));
    }
}
