package d0;

import Sudchar.Sudint;
import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.SparseArray;
import com.facebook.share.internal.ShareInternalUtility;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final ThreadPoolExecutor Suddouble = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new i0.b("OkDownload file io"));

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public volatile Thread f23807Sudbreak;
    public final int Sudbyte;
    public final int Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final o0.g f23808Sudchar;
    public final h Sudclass;
    public String Sudconst;
    public final k0.e Sudelse;
    public IOException Sudfinal;
    public final ArrayList Sudfloat;
    public final o0.d Sudgoto;
    public final boolean Sudlong;
    public ArrayList Sudshort;
    public final boolean Sudthis;
    public final int Sudtry;
    public volatile Future Sudvoid;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final SparseArray f23809Suddo = new SparseArray();

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final SparseArray f23810Sudif = new SparseArray();
    public final AtomicLong Sudfor = new AtomicLong();
    public final AtomicLong Sudint = new AtomicLong();
    public boolean Sudnew = false;
    public final SparseArray Sudcatch = new SparseArray();
    public final a Sudsuper = new a();

    /* JADX INFO: renamed from: Sudthrow, reason: collision with root package name */
    public final a f23811Sudthrow = new a();
    public volatile boolean Sudwhile = true;

    public b(k0.e eVar, o0.g gVar, o0.d dVar) {
        this.Sudelse = eVar;
        this.Sudtry = eVar.f29823Sudchar;
        this.Sudbyte = eVar.Sudelse;
        this.Sudcase = eVar.Sudgoto;
        this.f23808Sudchar = gVar;
        this.Sudgoto = dVar;
        f fVar = k0.f.Suddo().Sudnew;
        this.Sudlong = true;
        c cVar = k0.f.Suddo().Sudtry;
        f fVar2 = k0.f.Suddo().Sudnew;
        this.Sudthis = true;
        this.Sudfloat = new ArrayList();
        this.Sudclass = new h(this);
        File fileSudbyte = eVar.Sudbyte();
        if (fileSudbyte != null) {
            this.Sudconst = fileSudbyte.getAbsolutePath();
        }
    }

    public final void Suddo(int i10, boolean z10) {
        if (this.Sudvoid == null || this.Sudvoid.isDone()) {
            return;
        }
        if (!z10) {
            this.Sudcatch.put(i10, Thread.currentThread());
        }
        if (this.f23807Sudbreak != null) {
            LockSupport.unpark(this.f23807Sudbreak);
        } else {
            while (this.f23807Sudbreak == null) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(25L));
            }
            LockSupport.unpark(this.f23807Sudbreak);
        }
        if (!z10) {
            LockSupport.park();
            return;
        }
        LockSupport.unpark(this.f23807Sudbreak);
        try {
            this.Sudvoid.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public final void Sudfor() {
        int i10;
        int i11;
        int i12 = this.Sudelse.f29824Sudif;
        this.f23807Sudbreak = Thread.currentThread();
        long jUptimeMillis = this.Sudcase;
        Suddo();
        while (true) {
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(jUptimeMillis));
            Suddo(this.f23811Sudthrow);
            a aVar = this.f23811Sudthrow;
            if (aVar.f23805Suddo || aVar.Sudfor.size() > 0) {
                a aVar2 = this.f23811Sudthrow;
                boolean z10 = aVar2.f23805Suddo;
                Objects.toString(aVar2.Sudfor);
                if (this.Sudfor.get() > 0) {
                    Suddo();
                }
                ArrayList arrayList = this.f23811Sudthrow.Sudfor;
                int size = arrayList.size();
                int i13 = 0;
                while (i13 < size) {
                    Object obj = arrayList.get(i13);
                    i13++;
                    Integer num = (Integer) obj;
                    Thread thread = (Thread) this.Sudcatch.get(num.intValue());
                    this.Sudcatch.remove(num.intValue());
                    if (thread != null) {
                        LockSupport.unpark(thread);
                    }
                }
                if (this.f23811Sudthrow.f23805Suddo) {
                    break;
                }
            } else {
                if (this.Sudfor.get() < this.Sudbyte) {
                    i11 = this.Sudcase;
                } else {
                    jUptimeMillis = ((long) this.Sudcase) - (SystemClock.uptimeMillis() - this.Sudint.get());
                    if (jUptimeMillis <= 0) {
                        Suddo();
                        i11 = this.Sudcase;
                    }
                }
                jUptimeMillis = i11;
            }
        }
        int size2 = this.Sudcatch.size();
        for (i10 = 0; i10 < size2; i10++) {
            Thread thread2 = (Thread) this.Sudcatch.valueAt(i10);
            if (thread2 != null) {
                LockSupport.unpark(thread2);
            }
        }
        this.Sudcatch.clear();
        int i14 = this.Sudelse.f29824Sudif;
    }

    public final void Sudif(int i10) {
        this.Sudfloat.add(Integer.valueOf(i10));
        try {
            IOException iOException = this.Sudfinal;
            if (iOException != null) {
                throw iOException;
            }
            if (this.Sudvoid != null && !this.Sudvoid.isDone()) {
                AtomicLong atomicLong = (AtomicLong) this.f23810Sudif.get(i10);
                if (atomicLong != null && atomicLong.get() > 0) {
                    Suddo(this.Sudsuper);
                    Suddo(i10, this.Sudsuper.f23805Suddo);
                }
            } else if (this.Sudvoid == null) {
                int i11 = this.Sudelse.f29824Sudif;
            } else {
                this.Sudvoid.isDone();
                int i12 = this.Sudelse.f29824Sudif;
            }
            Suddo(i10);
        } catch (Throwable th2) {
            Suddo(i10);
            throw th2;
        }
    }

    public final synchronized void Suddo(int i10) {
        d dVar = (d) this.f23809Suddo.get(i10);
        if (dVar != null) {
            e eVar = (e) dVar;
            eVar.Sudfor.close();
            eVar.Sudint.close();
            eVar.f23814Sudif.close();
            this.f23809Suddo.remove(i10);
            int i11 = this.Sudelse.f29824Sudif;
        }
    }

    public final void Sudif() throws IOException {
        IOException iOException = this.Sudfinal;
        if (iOException == null) {
            if (this.Sudvoid == null) {
                synchronized (this.Sudclass) {
                    try {
                        if (this.Sudvoid == null) {
                            this.Sudvoid = Suddouble.submit(this.Sudclass);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void Suddo(a aVar) {
        aVar.Sudfor.clear();
        if (new HashSet((List) this.Sudfloat.clone()).size() != this.Sudshort.size()) {
            int i10 = this.Sudelse.f29824Sudif;
            this.Sudshort.size();
            aVar.f23805Suddo = false;
        } else {
            int i11 = this.Sudelse.f29824Sudif;
            this.Sudshort.size();
            aVar.f23805Suddo = true;
        }
        SparseArray sparseArrayClone = this.f23809Suddo.clone();
        int size = sparseArrayClone.size();
        for (int i12 = 0; i12 < size; i12++) {
            int iKeyAt = sparseArrayClone.keyAt(i12);
            if (this.Sudfloat.contains(Integer.valueOf(iKeyAt)) && !aVar.f23806Sudif.contains(Integer.valueOf(iKeyAt))) {
                aVar.f23806Sudif.add(Integer.valueOf(iKeyAt));
                aVar.Sudfor.add(Integer.valueOf(iKeyAt));
            }
        }
    }

    public final synchronized d Sudfor(int i10) {
        Uri uriFromFile;
        try {
            d dVar = (d) this.f23809Suddo.get(i10);
            if (dVar != null) {
                return dVar;
            }
            boolean zEquals = this.Sudelse.Sudint.getScheme().equals(ShareInternalUtility.STAGING_PARAM);
            if (zEquals) {
                File fileSudbyte = this.Sudelse.Sudbyte();
                if (fileSudbyte != null) {
                    File file = this.Sudelse.Sudshort;
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IOException("Create parent folder failed!");
                    }
                    if (fileSudbyte.createNewFile()) {
                        fileSudbyte.getName();
                    }
                    uriFromFile = Uri.fromFile(fileSudbyte);
                } else {
                    throw new FileNotFoundException("Filename is not ready!");
                }
            } else {
                uriFromFile = this.Sudelse.Sudint;
            }
            f fVar = k0.f.Suddo().Sudnew;
            e eVar = new e(k0.f.Suddo().Sudcase, uriFromFile, this.Sudtry);
            if (this.Sudlong) {
                o0.e eVar2 = (o0.e) this.f23808Sudchar.Sudbyte.get(i10);
                long j10 = eVar2.Sudfor.get() + eVar2.f33981Suddo;
                if (j10 > 0) {
                    eVar.f23813Suddo.position(j10);
                    int i11 = this.Sudelse.f29824Sudif;
                }
            }
            if (this.Sudwhile) {
                this.Sudgoto.Suddo(this.Sudelse.f29824Sudif);
            }
            if (!this.f23808Sudchar.f33985Sudchar && this.Sudwhile && this.Sudthis) {
                long jSudfor = this.f23808Sudchar.Sudfor();
                if (zEquals) {
                    File fileSudbyte2 = this.Sudelse.Sudbyte();
                    long length = jSudfor - fileSudbyte2.length();
                    if (length > 0) {
                        long jSuddo = i0.d.Suddo(new StatFs(fileSudbyte2.getAbsolutePath()));
                        if (jSuddo >= length) {
                            eVar.Suddo(jSudfor);
                        } else {
                            throw new Sudint(length, jSuddo);
                        }
                    }
                } else {
                    eVar.Suddo(jSudfor);
                }
            }
            synchronized (this.f23810Sudif) {
                this.f23809Suddo.put(i10, eVar);
                this.f23810Sudif.put(i10, new AtomicLong());
            }
            this.Sudwhile = false;
            return eVar;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void Suddo() {
        int size;
        long j10;
        synchronized (this.f23810Sudif) {
            size = this.f23810Sudif.size();
        }
        SparseArray sparseArray = new SparseArray(size);
        int i10 = 0;
        while (true) {
            j10 = 0;
            if (i10 >= size) {
                break;
            }
            try {
                int iKeyAt = this.f23809Suddo.keyAt(i10);
                long j11 = ((AtomicLong) this.f23810Sudif.get(iKeyAt)).get();
                if (j11 > 0) {
                    sparseArray.put(iKeyAt, Long.valueOf(j11));
                    e eVar = (e) ((d) this.f23809Suddo.get(iKeyAt));
                    eVar.Sudfor.flush();
                    eVar.f23814Sudif.getFileDescriptor().sync();
                }
                i10++;
            } catch (IOException e10) {
                e10.toString();
                return;
            }
        }
        int size2 = sparseArray.size();
        for (int i11 = 0; i11 < size2; i11++) {
            int iKeyAt2 = sparseArray.keyAt(i11);
            long jLongValue = ((Long) sparseArray.valueAt(i11)).longValue();
            this.Sudgoto.Suddo(this.f23808Sudchar, iKeyAt2, jLongValue);
            j10 += jLongValue;
            ((AtomicLong) this.f23810Sudif.get(iKeyAt2)).addAndGet(-jLongValue);
            int i12 = this.Sudelse.f29824Sudif;
            ((o0.e) this.f23808Sudchar.Sudbyte.get(iKeyAt2)).Sudfor.get();
        }
        this.Sudfor.addAndGet(-j10);
        this.Sudint.set(SystemClock.uptimeMillis());
    }
}
