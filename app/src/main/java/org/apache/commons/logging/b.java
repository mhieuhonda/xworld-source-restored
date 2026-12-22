package org.apache.commons.logging;

import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public Object run() {
        return h.directGetContextClassLoader();
    }
}
