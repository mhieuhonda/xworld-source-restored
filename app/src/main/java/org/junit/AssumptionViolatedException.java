package org.junit;

import qi.c;

/* JADX INFO: loaded from: classes7.dex */
public class AssumptionViolatedException extends org.junit.internal.AssumptionViolatedException {
    private static final long serialVersionUID = 1;

    public <T> AssumptionViolatedException(T t10, c cVar) {
        super(t10, cVar);
    }

    public <T> AssumptionViolatedException(String str, T t10, c cVar) {
        super(str, t10, cVar);
    }

    public AssumptionViolatedException(String str) {
        super(str);
    }

    public AssumptionViolatedException(String str, Throwable th2) {
        super(str, th2);
    }
}
