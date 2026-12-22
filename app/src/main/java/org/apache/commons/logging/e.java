package org.apache.commons.logging;

import java.io.IOException;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClassLoader f34447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34448b;

    public e(ClassLoader classLoader, String str) {
        this.f34447a = classLoader;
        this.f34448b = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            ClassLoader classLoader = this.f34447a;
            return classLoader != null ? classLoader.getResources(this.f34448b) : ClassLoader.getSystemResources(this.f34448b);
        } catch (IOException e10) {
            if (h.isDiagnosticsEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Exception while trying to find configuration file ");
                stringBuffer.append(this.f34448b);
                stringBuffer.append(":");
                stringBuffer.append(e10.getMessage());
                h.o(stringBuffer.toString());
            }
            return null;
        } catch (NoSuchMethodError unused) {
            return null;
        }
    }
}
