package org.apache.http.impl.cookie;

/* JADX INFO: loaded from: classes7.dex */
public class x implements bf.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f34824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile bf.g f34825b;

    public x(String[] strArr) {
        this.f34824a = strArr;
    }

    @Override // bf.i
    public bf.g create(org.apache.http.protocol.f fVar) {
        if (this.f34825b == null) {
            synchronized (this) {
                try {
                    if (this.f34825b == null) {
                        this.f34825b = new v(this.f34824a);
                    }
                } finally {
                }
            }
        }
        return this.f34825b;
    }

    public x() {
        this(null);
    }
}
