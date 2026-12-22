package b5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.graphics.g;
import androidx.core.graphics.n;
import java.nio.ByteBuffer;
import java.util.Map;
import v4.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    @Deprecated
    public static final String PARCEL_FONT_RESULTS = "font_results";

    public static class a {
        public static final int STATUS_OK = 0;
        public static final int STATUS_UNEXPECTED_DATA_PROVIDED = 2;
        public static final int STATUS_WRONG_CERTIFICATES = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b[] f16116b;

        @Deprecated
        public a(int i10, b[] bVarArr) {
            this.f16115a = i10;
            this.f16116b = bVarArr;
        }

        public static a a(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] getFonts() {
            return this.f16116b;
        }

        public int getStatusCode() {
            return this.f16115a;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f16117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f16118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f16120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f16121e;

        @Deprecated
        public b(@NonNull Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f16117a = (Uri) androidx.core.util.i.checkNotNull(uri);
            this.f16118b = i10;
            this.f16119c = i11;
            this.f16120d = z10;
            this.f16121e = i12;
        }

        public static b a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int getResultCode() {
            return this.f16121e;
        }

        public int getTtcIndex() {
            return this.f16118b;
        }

        @NonNull
        public Uri getUri() {
            return this.f16117a;
        }

        public int getWeight() {
            return this.f16119c;
        }

        public boolean isItalic() {
            return this.f16120d;
        }
    }

    public static Typeface buildTypeface(@NonNull Context context, CancellationSignal cancellationSignal, @NonNull b[] bVarArr) {
        return androidx.core.graphics.g.createFromFontInfo(context, cancellationSignal, bVarArr, 0);
    }

    @NonNull
    public static a fetchFonts(@NonNull Context context, CancellationSignal cancellationSignal, @NonNull f fVar) throws PackageManager.NameNotFoundException {
        return e.e(context, fVar, cancellationSignal);
    }

    @Deprecated
    public static Typeface getFontSync(Context context, f fVar, h.f fVar2, Handler handler, boolean z10, int i10, int i11) {
        return requestFont(context, fVar, i11, z10, i10, h.f.getHandler(handler), new g.a(fVar2));
    }

    @Deprecated
    public static ProviderInfo getProvider(@NonNull PackageManager packageManager, @NonNull f fVar, Resources resources) throws PackageManager.NameNotFoundException {
        return e.f(packageManager, fVar, resources);
    }

    @Deprecated
    public static Map<Uri, ByteBuffer> prepareFontData(Context context, b[] bVarArr, CancellationSignal cancellationSignal) {
        return n.readFontInfoIntoByteBuffer(context, bVarArr, cancellationSignal);
    }

    public static void requestFont(@NonNull Context context, @NonNull f fVar, @NonNull c cVar, @NonNull Handler handler) {
        b5.a aVar = new b5.a(cVar);
        g.d(context.getApplicationContext(), fVar, 0, i.b(handler), aVar);
    }

    @Deprecated
    public static void resetCache() {
        g.f();
    }

    public static void resetTypefaceCache() {
        g.f();
    }

    public static Typeface requestFont(@NonNull Context context, @NonNull f fVar, int i10, boolean z10, int i11, @NonNull Handler handler, @NonNull c cVar) {
        b5.a aVar = new b5.a(cVar, handler);
        if (z10) {
            return g.e(context, fVar, aVar, i10, i11);
        }
        return g.d(context, fVar, i10, null, aVar);
    }

    public static class c {
        public static final int FAIL_REASON_FONT_LOAD_ERROR = -3;
        public static final int FAIL_REASON_FONT_NOT_FOUND = 1;
        public static final int FAIL_REASON_FONT_UNAVAILABLE = 2;
        public static final int FAIL_REASON_MALFORMED_QUERY = 3;
        public static final int FAIL_REASON_PROVIDER_NOT_FOUND = -1;
        public static final int FAIL_REASON_SECURITY_VIOLATION = -4;
        public static final int FAIL_REASON_WRONG_CERTIFICATES = -2;

        @Deprecated
        public static final int RESULT_OK = 0;

        public void onTypefaceRequestFailed(int i10) {
        }

        public void onTypefaceRetrieved(Typeface typeface) {
        }
    }
}
