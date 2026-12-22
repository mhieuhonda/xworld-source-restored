package org.apache.commons.logging;

import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f34443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ClassLoader f34444b;

    public c(String str, ClassLoader classLoader) {
        this.f34443a = str;
        this.f34444b = classLoader;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return h.createFactory(this.f34443a, this.f34444b);
    }
}
