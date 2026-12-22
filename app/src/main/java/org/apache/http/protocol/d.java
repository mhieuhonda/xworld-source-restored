package org.apache.http.protocol;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f34946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f34947b;

    public d(f fVar, f fVar2) {
        this.f34946a = (f) jf.a.notNull(fVar, "HTTP context");
        this.f34947b = fVar2;
    }

    @Override // org.apache.http.protocol.f
    public Object getAttribute(String str) {
        Object attribute = this.f34946a.getAttribute(str);
        return attribute == null ? this.f34947b.getAttribute(str) : attribute;
    }

    public f getDefaults() {
        return this.f34947b;
    }

    @Override // org.apache.http.protocol.f
    public Object removeAttribute(String str) {
        return this.f34946a.removeAttribute(str);
    }

    @Override // org.apache.http.protocol.f
    public void setAttribute(String str, Object obj) {
        this.f34946a.setAttribute(str, obj);
    }

    public String toString() {
        return "[local: " + this.f34946a + "defaults: " + this.f34947b + "]";
    }
}
