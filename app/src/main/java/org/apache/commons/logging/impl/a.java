package org.apache.commons.logging.impl;

import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f34461a;

    public a(String str) {
        this.f34461a = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        ClassLoader contextClassLoader = SimpleLog.getContextClassLoader();
        return contextClassLoader != null ? contextClassLoader.getResourceAsStream(this.f34461a) : ClassLoader.getSystemResourceAsStream(this.f34461a);
    }
}
