package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.h;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager f14580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f14581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h.c f14582c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f14584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f14586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f14587h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e[] f14589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f14590k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14588i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f14583d = d();

    public d(@NonNull AssetManager assetManager, @NonNull Executor executor, @NonNull h.c cVar, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull File file) {
        this.f14580a = assetManager;
        this.f14581b = executor;
        this.f14582c = cVar;
        this.f14585f = str;
        this.f14586g = str2;
        this.f14587h = str3;
        this.f14584e = file;
    }

    public static byte[] d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 24) {
            return null;
        }
        if (i10 >= 31) {
            return n.f14622a;
        }
        switch (i10) {
            case 24:
            case 25:
                return n.f14626e;
            case 26:
                return n.f14625d;
            case 27:
                return n.f14624c;
            case 28:
            case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
                return n.f14623b;
            default:
                return null;
        }
    }

    public static boolean h() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 24) {
            return false;
        }
        return i10 >= 31 || i10 == 24 || i10 == 25;
    }

    public final d b(e[] eVarArr, byte[] bArr) {
        InputStream inputStreamF;
        try {
            inputStreamF = f(this.f14580a, this.f14587h);
        } catch (FileNotFoundException e10) {
            this.f14582c.onResultReceived(9, e10);
        } catch (IOException e11) {
            this.f14582c.onResultReceived(7, e11);
        } catch (IllegalStateException e12) {
            this.f14589j = null;
            this.f14582c.onResultReceived(8, e12);
        }
        if (inputStreamF == null) {
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return null;
        }
        try {
            this.f14589j = l.r(inputStreamF, l.p(inputStreamF, l.f14610b), bArr, eVarArr);
            inputStreamF.close();
            return this;
        } catch (Throwable th2) {
            try {
                inputStreamF.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void c() {
        if (!this.f14588i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    public boolean deviceAllowsProfileInstallerAotWrites() {
        if (this.f14583d == null) {
            i(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f14584e.exists()) {
            try {
                if (!this.f14584e.createNewFile()) {
                    i(4, null);
                    return false;
                }
            } catch (IOException unused) {
                i(4, null);
                return false;
            }
        } else if (!this.f14584e.canWrite()) {
            i(4, null);
            return false;
        }
        this.f14588i = true;
        return true;
    }

    public final InputStream e(AssetManager assetManager) {
        try {
            return f(assetManager, this.f14586g);
        } catch (FileNotFoundException e10) {
            this.f14582c.onResultReceived(6, e10);
            return null;
        } catch (IOException e11) {
            this.f14582c.onResultReceived(7, e11);
            return null;
        }
    }

    public final InputStream f(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f14582c.onDiagnosticReceived(5, null);
            }
            return null;
        }
    }

    public final e[] g(InputStream inputStream) {
        try {
            try {
                try {
                    e[] eVarArrX = l.x(inputStream, l.p(inputStream, l.f14609a), this.f14585f);
                    try {
                        inputStream.close();
                        return eVarArrX;
                    } catch (IOException e10) {
                        this.f14582c.onResultReceived(7, e10);
                        return eVarArrX;
                    }
                } catch (IllegalStateException e11) {
                    this.f14582c.onResultReceived(8, e11);
                    return null;
                }
            } catch (IOException e12) {
                this.f14582c.onResultReceived(7, e12);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e13) {
                this.f14582c.onResultReceived(7, e13);
            }
        }
    }

    public final void i(final int i10, final Object obj) {
        this.f14581b.execute(new Runnable() { // from class: androidx.profileinstaller.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f14577a.f14582c.onResultReceived(i10, obj);
            }
        });
    }

    @NonNull
    public d read() {
        d dVarB;
        c();
        if (this.f14583d != null) {
            InputStream inputStreamE = e(this.f14580a);
            if (inputStreamE != null) {
                this.f14589j = g(inputStreamE);
            }
            e[] eVarArr = this.f14589j;
            if (eVarArr != null && h() && (dVarB = b(eVarArr, this.f14583d)) != null) {
                return dVarB;
            }
        }
        return this;
    }

    @NonNull
    public d transcodeIfNeeded() {
        ByteArrayOutputStream byteArrayOutputStream;
        e[] eVarArr = this.f14589j;
        byte[] bArr = this.f14583d;
        if (eVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    l.F(byteArrayOutputStream, bArr);
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                this.f14582c.onResultReceived(7, e10);
            } catch (IllegalStateException e11) {
                this.f14582c.onResultReceived(8, e11);
            }
            if (!l.C(byteArrayOutputStream, bArr, eVarArr)) {
                this.f14582c.onResultReceived(5, null);
                this.f14589j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f14590k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f14589j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean write() {
        byte[] bArr = this.f14590k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f14584e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                f.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                i(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                return true;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e10) {
                i(6, e10);
                return false;
            } catch (IOException e11) {
                i(7, e11);
                return false;
            }
        } finally {
            this.f14590k = null;
            this.f14589j = null;
        }
    }
}
