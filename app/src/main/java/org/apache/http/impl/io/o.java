package org.apache.http.impl.io;

/* JADX INFO: loaded from: classes7.dex */
public class o implements ef.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f34894a = 0;

    @Override // ef.g
    public long getBytesTransferred() {
        return this.f34894a;
    }

    public void incrementBytesTransferred(long j10) {
        this.f34894a += j10;
    }

    @Override // ef.g
    public void reset() {
        this.f34894a = 0L;
    }

    public void setBytesTransferred(long j10) {
        this.f34894a = j10;
    }
}
