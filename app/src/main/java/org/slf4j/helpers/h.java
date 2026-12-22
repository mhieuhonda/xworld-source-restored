package org.slf4j.helpers;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f36561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f36562c;

    public h(String str, Object[] objArr, Throwable th2) {
        this.f36560a = str;
        this.f36561b = objArr;
        this.f36562c = th2;
    }

    public static Throwable getThrowableCandidate(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    public static h normalize(String str, Object[] objArr, Throwable th2) {
        if (th2 != null) {
            return new h(str, objArr, th2);
        }
        if (objArr == null || objArr.length == 0) {
            return new h(str, objArr, th2);
        }
        Throwable throwableCandidate = getThrowableCandidate(objArr);
        return throwableCandidate != null ? new h(str, d.trimmedCopy(objArr), throwableCandidate) : new h(str, objArr);
    }

    public static Object[] trimmedCopy(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        return objArr2;
    }

    public Object[] getArguments() {
        return this.f36561b;
    }

    public String getMessage() {
        return this.f36560a;
    }

    public Throwable getThrowable() {
        return this.f36562c;
    }

    public h(String str, Object[] objArr) {
        this(str, objArr, null);
    }

    public static h normalize(org.slf4j.event.d dVar) {
        return normalize(dVar.getMessage(), dVar.getArgumentArray(), dVar.getThrowable());
    }
}
