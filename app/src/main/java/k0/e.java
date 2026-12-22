package k0;

import android.net.Uri;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import o0.g;
import o0.k;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i0.a implements Comparable {

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public final int f29822Sudbreak;
    public final int Sudbyte;
    public final int Sudcase;
    public volatile u0.b Sudcatch;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final int f29823Sudchar;
    public final AtomicLong Sudclass = new AtomicLong();
    public final boolean Sudconst;
    public final int Sudelse;
    public final v.c Sudfinal;
    public final File Sudfloat;
    public final String Sudfor;
    public final int Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final int f29824Sudif;
    public final Uri Sudint;
    public final Integer Sudlong;
    public final Map Sudnew;
    public final File Sudshort;
    public File Sudsuper;
    public final boolean Sudthis;

    /* JADX INFO: renamed from: Sudthrow, reason: collision with root package name */
    public String f29825Sudthrow;
    public g Sudtry;
    public final boolean Sudvoid;
    public final Map Sudwhile;

    public e(String str, Uri uri, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, HashMap map, String str2, boolean z11, Boolean bool, Integer num, HashMap map2) {
        String str3;
        int iSudif;
        Boolean bool2;
        String name;
        Boolean bool3;
        String name2;
        this.Sudfor = str;
        this.Sudint = uri;
        this.Sudbyte = i10;
        this.Sudcase = i11;
        this.f29823Sudchar = i12;
        this.Sudelse = i13;
        this.Sudgoto = i14;
        this.Sudvoid = z10;
        this.f29822Sudbreak = i15;
        this.Sudnew = map;
        this.Sudthis = z11;
        this.Sudlong = num;
        this.Sudwhile = map2;
        int i16 = 0;
        if (uri.getScheme().equals(ShareInternalUtility.STAGING_PARAM)) {
            File file = new File(uri.getPath());
            if (bool != null) {
                if (bool.booleanValue()) {
                    if (file.exists() && file.isFile()) {
                        throw new IllegalArgumentException("If you want filename from response please make sure you provide path is directory " + file.getPath());
                    }
                    name2 = !i0.d.Suddo(str2) ? null : str2;
                    this.Sudshort = file;
                } else {
                    if (file.exists() && file.isDirectory() && i0.d.Suddo(str2)) {
                        throw new IllegalArgumentException("If you don't want filename from response please make sure you have already provided valid filename or not directory path " + file.getPath());
                    }
                    if (i0.d.Suddo(str2)) {
                        name2 = file.getName();
                        File parentFile = file.getParentFile();
                        this.Sudshort = parentFile == null ? new File("/") : parentFile;
                    } else {
                        this.Sudshort = file;
                        name2 = str2;
                    }
                }
                bool3 = bool;
            } else {
                if (file.exists() && file.isDirectory()) {
                    bool2 = Boolean.TRUE;
                    this.Sudshort = file;
                } else {
                    bool2 = Boolean.FALSE;
                    if (file.exists()) {
                        if (!i0.d.Suddo(str2) && !file.getName().equals(str2)) {
                            throw new IllegalArgumentException("Uri already provided filename!");
                        }
                        name = file.getName();
                        File parentFile2 = file.getParentFile();
                        this.Sudshort = parentFile2 == null ? new File("/") : parentFile2;
                    } else if (i0.d.Suddo(str2)) {
                        name = file.getName();
                        File parentFile3 = file.getParentFile();
                        this.Sudshort = parentFile3 == null ? new File("/") : parentFile3;
                    } else {
                        this.Sudshort = file;
                    }
                    bool3 = bool2;
                    name2 = name;
                }
                bool3 = bool2;
                name2 = str2;
            }
            this.Sudconst = bool3.booleanValue();
            str3 = name2;
        } else {
            this.Sudconst = false;
            this.Sudshort = new File(uri.getPath());
            str3 = str2;
        }
        if (i0.d.Suddo(str3)) {
            this.Sudfinal = new v.c();
            this.Sudfloat = this.Sudshort;
        } else {
            this.Sudfinal = new v.c(str3);
            File file2 = new File(this.Sudshort, str3);
            this.Sudsuper = file2;
            this.Sudfloat = file2;
        }
        k kVar = f.Suddo().Sudfor.f33980Sudif;
        synchronized (kVar) {
            try {
                Integer num2 = (Integer) kVar.Sudfor.f33983Suddo.get(str + uri + this.Sudfinal.f46915Suddo);
                Integer num3 = num2 != null ? num2 : null;
                if (num3 == null) {
                    int size = kVar.f33992Suddo.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 < size) {
                            g gVar = (g) kVar.f33992Suddo.valueAt(i17);
                            if (gVar != null && gVar.Suddo(this)) {
                                iSudif = gVar.f33986Suddo;
                                break;
                            }
                            i17++;
                        } else {
                            int size2 = kVar.Sudint.size();
                            while (true) {
                                if (i16 >= size2) {
                                    iSudif = kVar.Sudif();
                                    kVar.Sudint.put(iSudif, new c(iSudif, this));
                                    o0.f fVar = kVar.Sudfor;
                                    fVar.getClass();
                                    String str4 = this.Sudfor + this.Sudint + this.Sudfinal.f46915Suddo;
                                    fVar.f33983Suddo.put(str4, Integer.valueOf(iSudif));
                                    fVar.f33984Sudif.put(iSudif, str4);
                                    break;
                                }
                                i0.a aVar = (i0.a) kVar.Sudint.valueAt(i16);
                                if (aVar != null && aVar.Suddo(this)) {
                                    iSudif = aVar.Sudif();
                                    break;
                                }
                                i16++;
                            }
                        }
                    }
                } else {
                    iSudif = num3.intValue();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f29824Sudif = iSudif;
    }

    public final File Sudbyte() {
        String str = this.Sudfinal.f46915Suddo;
        if (str == null) {
            return null;
        }
        if (this.Sudsuper == null) {
            this.Sudsuper = new File(this.Sudshort, str);
        }
        return this.Sudsuper;
    }

    @Override // i0.a
    public final String Suddo() {
        return this.Sudfinal.f46915Suddo;
    }

    @Override // i0.a
    public final File Sudfor() {
        return this.Sudshort;
    }

    @Override // i0.a
    public final int Sudif() {
        return this.f29824Sudif;
    }

    @Override // i0.a
    public final File Sudint() {
        return this.Sudfloat;
    }

    @Override // i0.a
    public final String Sudnew() {
        return this.Sudfor;
    }

    public final void Sudtry() {
        u.a aVar = f.Suddo().f29827Suddo;
        aVar.Sudcase.incrementAndGet();
        synchronized (aVar) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                aVar.Suddo(this, arrayList, arrayList2);
                aVar.Suddo(arrayList, arrayList2);
                if (arrayList.size() <= 0) {
                    arrayList2.size();
                }
            } catch (Throwable th2) {
                aVar.Suddo(arrayList, arrayList2);
                throw th2;
            }
        }
        aVar.Sudcase.decrementAndGet();
        aVar.Sudif();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ((e) obj).Sudbyte - this.Sudbyte;
    }

    public final boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (eVar.f29824Sudif == this.f29824Sudif) {
            return true;
        }
        return Suddo(eVar);
    }

    public final int hashCode() {
        return (this.Sudfor + this.Sudfloat.toString() + this.Sudfinal.f46915Suddo).hashCode();
    }

    public final String toString() {
        return super.toString() + "@" + this.f29824Sudif + "@" + this.Sudfor + "@" + this.Sudshort.toString() + "/" + this.Sudfinal.f46915Suddo;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000e, B:6:0x0015, B:8:0x0035, B:10:0x0039, B:16:0x0048, B:18:0x0052, B:20:0x0058, B:44:0x00be, B:46:0x00c4, B:49:0x00df, B:50:0x00e3, B:52:0x010b, B:59:0x0123, B:60:0x013f, B:54:0x0113, B:56:0x0119, B:58:0x011e, B:24:0x0067, B:26:0x006d, B:30:0x007b, B:32:0x0085, B:33:0x008a, B:37:0x009e, B:40:0x00a5, B:42:0x00b3, B:62:0x0141, B:64:0x0149, B:66:0x0151, B:69:0x015a, B:71:0x016b, B:72:0x0170), top: B:81:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000e, B:6:0x0015, B:8:0x0035, B:10:0x0039, B:16:0x0048, B:18:0x0052, B:20:0x0058, B:44:0x00be, B:46:0x00c4, B:49:0x00df, B:50:0x00e3, B:52:0x010b, B:59:0x0123, B:60:0x013f, B:54:0x0113, B:56:0x0119, B:58:0x011e, B:24:0x0067, B:26:0x006d, B:30:0x007b, B:32:0x0085, B:33:0x008a, B:37:0x009e, B:40:0x00a5, B:42:0x00b3, B:62:0x0141, B:64:0x0149, B:66:0x0151, B:69:0x015a, B:71:0x016b, B:72:0x0170), top: B:81:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000e, B:6:0x0015, B:8:0x0035, B:10:0x0039, B:16:0x0048, B:18:0x0052, B:20:0x0058, B:44:0x00be, B:46:0x00c4, B:49:0x00df, B:50:0x00e3, B:52:0x010b, B:59:0x0123, B:60:0x013f, B:54:0x0113, B:56:0x0119, B:58:0x011e, B:24:0x0067, B:26:0x006d, B:30:0x007b, B:32:0x0085, B:33:0x008a, B:37:0x009e, B:40:0x00a5, B:42:0x00b3, B:62:0x0141, B:64:0x0149, B:66:0x0151, B:69:0x015a, B:71:0x016b, B:72:0x0170), top: B:81:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0149 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000e, B:6:0x0015, B:8:0x0035, B:10:0x0039, B:16:0x0048, B:18:0x0052, B:20:0x0058, B:44:0x00be, B:46:0x00c4, B:49:0x00df, B:50:0x00e3, B:52:0x010b, B:59:0x0123, B:60:0x013f, B:54:0x0113, B:56:0x0119, B:58:0x011e, B:24:0x0067, B:26:0x006d, B:30:0x007b, B:32:0x0085, B:33:0x008a, B:37:0x009e, B:40:0x00a5, B:42:0x00b3, B:62:0x0141, B:64:0x0149, B:66:0x0151, B:69:0x015a, B:71:0x016b, B:72:0x0170), top: B:81:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0174 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Suddo(u0.b r15) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.e.Suddo(u0.b):void");
    }
}
