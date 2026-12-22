package org.apache.commons.logging;

import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClassLoader f34445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34446b;

    public d(ClassLoader classLoader, String str) {
        this.f34445a = classLoader;
        this.f34446b = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        ClassLoader classLoader = this.f34445a;
        return classLoader != null ? classLoader.getResourceAsStream(this.f34446b) : ClassLoader.getSystemResourceAsStream(this.f34446b);
    }
}
