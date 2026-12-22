package org.junit.internal;

import qi.b;
import qi.c;
import qi.e;
import qi.f;

/* JADX INFO: loaded from: classes7.dex */
public class AssumptionViolatedException extends RuntimeException implements e {
    private static final long serialVersionUID = 2;
    private final String fAssumption;
    private final c fMatcher;
    private final Object fValue;
    private final boolean fValueMatcher;

    @Deprecated
    public AssumptionViolatedException(String str, boolean z10, Object obj, c cVar) {
        this.fAssumption = str;
        this.fValue = obj;
        this.fValueMatcher = z10;
        if (obj instanceof Throwable) {
            initCause((Throwable) obj);
        }
    }

    @Override // qi.e
    public void describeTo(b bVar) {
        String str = this.fAssumption;
        if (str != null) {
            bVar.appendText(str);
        }
        if (this.fValueMatcher) {
            if (this.fAssumption != null) {
                bVar.appendText(": ");
            }
            bVar.appendText("got: ");
            bVar.appendValue(this.fValue);
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return f.asString(this);
    }

    @Deprecated
    public AssumptionViolatedException(Object obj, c cVar) {
        this(null, true, obj, cVar);
    }

    @Deprecated
    public AssumptionViolatedException(String str, Object obj, c cVar) {
        this(str, true, obj, cVar);
    }

    @Deprecated
    public AssumptionViolatedException(String str) {
        this(str, false, null, null);
    }

    @Deprecated
    public AssumptionViolatedException(String str, Throwable th2) {
        this(str, false, null, null);
        initCause(th2);
    }
}
