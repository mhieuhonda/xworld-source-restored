package b0;

import android.content.Context;
import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends n {

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static final String[] f16050Sudif = {TJAdUnitConstants.String.ORIENTATION};

    public l0(Context context) {
        super(context);
    }

    @Override // b0.n, b0.k0
    public final boolean Suddo(f0 f0Var) {
        Uri uri = f0Var.f16038Suddo;
        return FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && ShareConstants.WEB_DIALOG_PARAM_MEDIA.equals(uri.getAuthority());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[PHI: r9
      0x0020: PHI (r9v7 int) = (r9v6 int), (r9v2 int) binds: [B:8:0x001c, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // b0.n, b0.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final b0.j Suddo(b0.f0 r8, int r9) throws java.lang.Throwable {
        /*
            r7 = this;
            android.content.Context r9 = r7.f16052Suddo
            android.content.ContentResolver r0 = r9.getContentResolver()
            android.net.Uri r1 = r8.f16038Suddo
            r9 = 0
            r6 = 0
            java.lang.String[] r2 = b0.l0.f16050Sudif     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L33
            r4 = 0
            r5 = 0
            r3 = 0
            android.database.Cursor r1 = r0.query(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L33
            if (r1 == 0) goto L28
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L34
            if (r2 != 0) goto L1c
            goto L28
        L1c:
            int r9 = r1.getInt(r9)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L34
        L20:
            r1.close()
            goto L39
        L24:
            r0 = move-exception
            r8 = r0
            r6 = r1
            goto L2d
        L28:
            if (r1 == 0) goto L39
            goto L20
        L2b:
            r0 = move-exception
            r8 = r0
        L2d:
            if (r6 == 0) goto L32
            r6.close()
        L32:
            throw r8
        L33:
            r1 = r6
        L34:
            if (r1 == 0) goto L39
            r1.close()
        L39:
            android.net.Uri r1 = r8.f16038Suddo
            java.lang.String r0 = r0.getType(r1)
            if (r0 == 0) goto L46
            java.lang.String r1 = "video/"
            r0.startsWith(r1)
        L46:
            android.content.Context r0 = r7.f16052Suddo
            android.content.ContentResolver r0 = r0.getContentResolver()
            android.net.Uri r8 = r8.f16038Suddo
            java.io.InputStream r8 = r0.openInputStream(r8)
            okio.Source r8 = fe.p0.source(r8)
            b0.j r0 = new b0.j
            r1 = 2
            r0.<init>(r6, r8, r1, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.l0.Suddo(b0.f0, int):b0.j");
    }
}
