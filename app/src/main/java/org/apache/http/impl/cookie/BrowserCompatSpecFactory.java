package org.apache.http.impl.cookie;

import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class BrowserCompatSpecFactory implements bf.h, bf.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecurityLevel f34780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bf.g f34781b;

    public enum SecurityLevel {
        SECURITYLEVEL_DEFAULT,
        SECURITYLEVEL_IE_MEDIUM
    }

    public BrowserCompatSpecFactory(String[] strArr, SecurityLevel securityLevel) {
        this.f34780a = securityLevel;
        this.f34781b = new k(strArr, securityLevel);
    }

    @Override // bf.i
    public bf.g create(org.apache.http.protocol.f fVar) {
        return this.f34781b;
    }

    @Override // bf.h
    public bf.g newInstance(ff.d dVar) {
        if (dVar == null) {
            return new k(null, this.f34780a);
        }
        Collection collection = (Collection) dVar.getParameter("http.protocol.cookie-datepatterns");
        return new k(collection != null ? (String[]) collection.toArray(new String[collection.size()]) : null, this.f34780a);
    }

    public BrowserCompatSpecFactory(String[] strArr) {
        this(null, SecurityLevel.SECURITYLEVEL_DEFAULT);
    }

    public BrowserCompatSpecFactory() {
        this(null, SecurityLevel.SECURITYLEVEL_DEFAULT);
    }
}
