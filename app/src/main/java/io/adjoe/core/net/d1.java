package io.adjoe.core.net;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25976a;

    public d1(String str, int i10) {
        super(str);
        this.f25976a = i10;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return "statusCode:" + this.f25976a + ", message: " + getMessage();
    }

    public d1(int i10, String str, Throwable th2) {
        super(str, th2);
        this.f25976a = i10;
    }

    public d1(int i10, Exception exc) {
        super(exc);
        this.f25976a = i10;
    }
}
