package org.apache.http.impl.cookie;

/* JADX INFO: loaded from: classes7.dex */
public class n0 extends l0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f34810g = {te.b.PATTERN_RFC1123, te.b.PATTERN_RFC1036, te.b.PATTERN_ASCTIME};

    public n0() {
        super(new g(), new d(), new f(), new h(), new e(f34810g));
    }

    public String toString() {
        return "rfc6265-strict";
    }

    public n0(bf.b... bVarArr) {
        super(bVarArr);
    }
}
