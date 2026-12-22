package org.apache.commons.logging;

import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f34450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34451b;

    public g(String str, String str2) {
        this.f34450a = str;
        this.f34451b = str2;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return System.getProperty(this.f34450a, this.f34451b);
    }
}
