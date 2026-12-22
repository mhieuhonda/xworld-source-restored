package b0;

import Suddo.Sudimport;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {
    public static final Object Sudfloat = new Object();
    public static final y Sudshort = new y();
    public static final AtomicInteger Sudsuper = new AtomicInteger();

    /* JADX INFO: renamed from: Sudthrow, reason: collision with root package name */
    public static final d0 f16031Sudthrow = new d0();

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public int f16032Sudbreak;
    public final f0 Sudbyte;
    public final int Sudcase;
    public Exception Sudcatch;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public int f16033Sudchar;
    public int Sudclass;
    public int Sudconst;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final int f16034Suddo = Sudsuper.incrementAndGet();
    public final k0 Sudelse;
    public int Sudfinal;
    public final c Sudfor;
    public v Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final b f16035Sudif;
    public final e Sudint;
    public ArrayList Sudlong;
    public final q0 Sudnew;
    public Bitmap Sudthis;
    public final String Sudtry;
    public Future Sudvoid;

    public d(b bVar, c cVar, s sVar, q0 q0Var, v vVar, k0 k0Var) {
        this.f16035Sudif = bVar;
        this.Sudfor = cVar;
        this.Sudint = sVar;
        this.Sudnew = q0Var;
        this.Sudgoto = vVar;
        this.Sudtry = vVar.Sudnew;
        f0 f0Var = vVar.f16069Sudif;
        this.Sudbyte = f0Var;
        this.Sudfinal = f0Var.Sudfor;
        this.Sudcase = vVar.Sudint;
        this.f16033Sudchar = 0;
        this.Sudelse = k0Var;
        this.Sudconst = k0Var.Suddo();
    }

    public static Bitmap Suddo(Source source, f0 f0Var) throws IOException {
        fe.f fVarBuffer = fe.p0.buffer(source);
        boolean z10 = fVarBuffer.rangeEquals(0L, u0.f16067Sudif) && fVarBuffer.rangeEquals(8L, u0.Sudfor);
        f0Var.getClass();
        if (z10) {
            byte[] byteArray = fVarBuffer.readByteArray();
            return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, null);
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fVarBuffer.inputStream(), null, null);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                try {
                    Suddo(this.Sudbyte);
                    this.f16035Sudif.getClass();
                    Bitmap bitmapSuddo = Suddo();
                    this.Sudthis = bitmapSuddo;
                    if (bitmapSuddo == null) {
                        this.Sudfor.Sudfor(this);
                    } else {
                        this.Sudfor.Sudif(this);
                    }
                    Thread.currentThread().setName("SudPicasso-Idle");
                } catch (IOException e10) {
                    this.Sudcatch = e10;
                    b0 b0Var = this.Sudfor.Sudcase;
                    b0Var.sendMessageDelayed(b0Var.obtainMessage(5, this), 500L);
                    Thread.currentThread().setName("SudPicasso-Idle");
                } catch (Exception e11) {
                    this.Sudcatch = e11;
                    b0 b0Var2 = this.Sudfor.Sudcase;
                    b0Var2.sendMessage(b0Var2.obtainMessage(6, this));
                    Thread.currentThread().setName("SudPicasso-Idle");
                }
            } catch (Sudimport e12) {
                this.Sudcatch = e12;
                b0 b0Var3 = this.Sudfor.Sudcase;
                b0Var3.sendMessage(b0Var3.obtainMessage(6, this));
                Thread.currentThread().setName("SudPicasso-Idle");
            } catch (OutOfMemoryError e13) {
                StringWriter stringWriter = new StringWriter();
                this.Sudnew.Suddo().Suddo(new PrintWriter(stringWriter));
                this.Sudcatch = new RuntimeException(stringWriter.toString(), e13);
                b0 b0Var4 = this.Sudfor.Sudcase;
                b0Var4.sendMessage(b0Var4.obtainMessage(6, this));
                Thread.currentThread().setName("SudPicasso-Idle");
            }
        } catch (Throwable th2) {
            Thread.currentThread().setName("SudPicasso-Idle");
            throw th2;
        }
    }

    public static void Suddo(f0 f0Var) {
        String hexString;
        Uri uri = f0Var.f16038Suddo;
        if (uri != null) {
            hexString = String.valueOf(uri.getPath());
        } else {
            hexString = Integer.toHexString(0);
        }
        StringBuilder sb2 = (StringBuilder) Sudshort.get();
        sb2.ensureCapacity(hexString.length() + 11);
        sb2.replace(11, sb2.length(), hexString);
        Thread.currentThread().setName(sb2.toString());
    }

    public final Bitmap Suddo() {
        Bitmap bitmapCreateBitmap;
        int i10;
        Bitmap bitmap = null;
        if ((this.Sudcase & 1) == 0) {
            bitmapCreateBitmap = ((s) this.Sudint).Suddo(this.Sudtry);
            if (bitmapCreateBitmap != null) {
                this.Sudnew.f16060Sudif.sendEmptyMessage(0);
                this.f16032Sudbreak = 1;
                this.f16035Sudif.getClass();
                return bitmapCreateBitmap;
            }
        } else {
            bitmapCreateBitmap = null;
        }
        int i11 = this.Sudconst == 0 ? 4 : this.f16033Sudchar;
        this.f16033Sudchar = i11;
        j jVarSuddo = this.Sudelse.Suddo(this.Sudbyte, i11);
        if (jVarSuddo != null) {
            this.f16032Sudbreak = jVarSuddo.f16045Suddo;
            this.Sudclass = jVarSuddo.Sudint;
            bitmapCreateBitmap = jVarSuddo.f16046Sudif;
            if (bitmapCreateBitmap == null) {
                Source source = jVarSuddo.Sudfor;
                try {
                    bitmapCreateBitmap = Suddo(source, this.Sudbyte);
                } finally {
                    try {
                        source.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
        if (bitmapCreateBitmap != null) {
            this.f16035Sudif.getClass();
            q0 q0Var = this.Sudnew;
            q0Var.getClass();
            int iSuddo = u0.Suddo(bitmapCreateBitmap);
            g0 g0Var = q0Var.f16060Sudif;
            g0Var.sendMessage(g0Var.obtainMessage(2, iSuddo, 0));
            f0 f0Var = this.Sudbyte;
            f0Var.getClass();
            if (f0Var.f16039Sudif != null || this.Sudclass != 0) {
                synchronized (Sudfloat) {
                    try {
                        this.Sudbyte.getClass();
                        int i12 = this.Sudclass;
                        if (i12 != 0) {
                            f0 f0Var2 = this.Sudbyte;
                            int width = bitmapCreateBitmap.getWidth();
                            int height = bitmapCreateBitmap.getHeight();
                            f0Var2.getClass();
                            Matrix matrix = new Matrix();
                            if (i12 != 0 && i12 != 0) {
                                switch (i12) {
                                    case 3:
                                    case 4:
                                        i10 = 180;
                                        break;
                                    case 5:
                                    case 6:
                                        i10 = 90;
                                        break;
                                    case 7:
                                    case 8:
                                        i10 = 270;
                                        break;
                                    default:
                                        i10 = 0;
                                        break;
                                }
                                int i13 = (i12 == 2 || i12 == 7 || i12 == 4 || i12 == 5) ? -1 : 1;
                                if (i10 != 0) {
                                    matrix.preRotate(i10);
                                }
                                if (i13 != 1) {
                                    matrix.postScale(i13, 1.0f);
                                }
                            }
                            Bitmap bitmap2 = bitmapCreateBitmap;
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix, true);
                            if (bitmapCreateBitmap != bitmap2) {
                                bitmap2.recycle();
                            } else {
                                bitmapCreateBitmap = bitmap2;
                            }
                            this.f16035Sudif.getClass();
                        }
                        List list = this.Sudbyte.f16039Sudif;
                        if (list != null) {
                            if (list.size() <= 0) {
                                bitmap = bitmapCreateBitmap;
                            } else if (list.get(0) == null) {
                                try {
                                    throw null;
                                } catch (RuntimeException e10) {
                                    b.f16022Sudchar.post(new r0(e10));
                                }
                            } else {
                                throw new ClassCastException();
                            }
                            this.f16035Sudif.getClass();
                            bitmapCreateBitmap = bitmap;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (bitmapCreateBitmap == null) {
                    return bitmapCreateBitmap;
                }
                q0 q0Var2 = this.Sudnew;
                q0Var2.getClass();
                int iSuddo2 = u0.Suddo(bitmapCreateBitmap);
                g0 g0Var2 = q0Var2.f16060Sudif;
                g0Var2.sendMessage(g0Var2.obtainMessage(3, iSuddo2, 0));
                return bitmapCreateBitmap;
            }
        }
        return bitmapCreateBitmap;
    }

    public final void Suddo(v vVar) {
        boolean zRemove;
        if (this.Sudgoto == vVar) {
            this.Sudgoto = null;
            zRemove = true;
        } else {
            ArrayList arrayList = this.Sudlong;
            zRemove = arrayList != null ? arrayList.remove(vVar) : false;
        }
        if (zRemove && vVar.f16069Sudif.Sudfor == this.Sudfinal) {
            ArrayList arrayList2 = this.Sudlong;
            boolean z10 = (arrayList2 == null || arrayList2.isEmpty()) ? false : true;
            v vVar2 = this.Sudgoto;
            if (vVar2 != null || z10) {
                i = vVar2 != null ? vVar2.f16069Sudif.Sudfor : 1;
                if (z10) {
                    int size = this.Sudlong.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        int i11 = ((v) this.Sudlong.get(i10)).f16069Sudif.Sudfor;
                        if (i0.Suddo(i11) > i0.Suddo(i)) {
                            i = i11;
                        }
                    }
                }
            }
            this.Sudfinal = i;
        }
        this.f16035Sudif.getClass();
    }
}
