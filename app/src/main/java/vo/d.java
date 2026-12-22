package vo;

import java.io.EOFException;
import java.util.TreeSet;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements Interceptor {
    public static boolean Sudint = false;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public volatile TreeSet f47226Suddo = new TreeSet();

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final b f47227Sudif = new b();
    public volatile int Sudfor = 1;

    public static boolean Suddo(fe.d dVar) {
        try {
            fe.d dVar2 = new fe.d();
            dVar.copyTo(dVar2, 0L, Math.min(dVar.size(), 64L));
            for (int i10 = 0; i10 < 16; i10++) {
                if (dVar2.exhausted()) {
                    return true;
                }
                int utf8CodePoint = dVar2.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0188  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r32) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1183
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vo.d.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
