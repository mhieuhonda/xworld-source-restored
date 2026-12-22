package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.concurrent.futures.b f14611a = androidx.concurrent.futures.b.create();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f14612b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f14613c = null;

    public static class a {
        public static PackageInfo a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f14616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f14617d;

        public b(int i10, int i11, long j10, long j11) {
            this.f14614a = i10;
            this.f14615b = i11;
            this.f14616c = j10;
            this.f14617d = j11;
        }

        public static b a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        public void b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f14614a);
                dataOutputStream.writeInt(this.f14615b);
                dataOutputStream.writeLong(this.f14616c);
                dataOutputStream.writeLong(this.f14617d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f14615b == bVar.f14615b && this.f14616c == bVar.f14616c && this.f14614a == bVar.f14614a && this.f14617d == bVar.f14617d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f14615b), Long.valueOf(this.f14616c), Integer.valueOf(this.f14614a), Long.valueOf(this.f14617d));
        }
    }

    public static class c {
        public static final int RESULT_CODE_COMPILED_WITH_PROFILE = 1;
        public static final int RESULT_CODE_COMPILED_WITH_PROFILE_NON_MATCHING = 3;
        public static final int RESULT_CODE_ERROR_CACHE_FILE_EXISTS_BUT_CANNOT_BE_READ = 131072;
        public static final int RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE = 196608;
        public static final int RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED = 327680;
        public static final int RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST = 65536;
        public static final int RESULT_CODE_ERROR_UNSUPPORTED_API_VERSION = 262144;

        @Deprecated
        public static final int RESULT_CODE_NO_PROFILE = 0;
        public static final int RESULT_CODE_NO_PROFILE_INSTALLED = 0;
        public static final int RESULT_CODE_PROFILE_ENQUEUED_FOR_COMPILATION = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f14619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f14620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f14621d;

        public c(int i10, boolean z10, boolean z11, boolean z12) {
            this.f14618a = i10;
            this.f14620c = z11;
            this.f14619b = z10;
            this.f14621d = z12;
        }

        public boolean appApkHasEmbeddedProfile() {
            return this.f14621d;
        }

        public int getProfileInstallResultCode() {
            return this.f14618a;
        }

        public boolean hasProfileEnqueuedForCompilation() {
            return this.f14620c;
        }

        public boolean isCompiledWithProfile() {
            return this.f14619b;
        }
    }

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static c b(int i10, boolean z10, boolean z11, boolean z12) {
        c cVar = new c(i10, z10, z11, z12);
        f14613c = cVar;
        f14611a.set(cVar);
        return f14613c;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.profileinstaller.m.c c(android.content.Context r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.m.c(android.content.Context, boolean):androidx.profileinstaller.m$c");
    }

    @NonNull
    public static ListenableFuture<c> getCompilationStatusAsync() {
        return f14611a;
    }

    @NonNull
    public static c writeProfileVerification(@NonNull Context context) {
        return c(context, false);
    }
}
