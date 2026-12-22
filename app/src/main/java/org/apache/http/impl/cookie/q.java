package org.apache.http.impl.cookie;

/* JADX INFO: loaded from: classes7.dex */
public class q implements bf.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile bf.g f34811a;

    @Override // bf.i
    public bf.g create(org.apache.http.protocol.f fVar) {
        if (this.f34811a == null) {
            synchronized (this) {
                try {
                    if (this.f34811a == null) {
                        this.f34811a = new o();
                    }
                } finally {
                }
            }
        }
        return this.f34811a;
    }
}
