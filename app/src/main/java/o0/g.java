package o0;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final ArrayList Sudbyte = new ArrayList();
    public final boolean Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public boolean f33985Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final int f33986Suddo;
    public String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final String f33987Sudif;
    public final File Sudint;
    public File Sudnew;
    public final v.c Sudtry;

    public g(int i10, String str, File file, String str2) {
        this.f33986Suddo = i10;
        this.f33987Sudif = str;
        this.Sudint = file;
        if (i0.d.Suddo(str2)) {
            this.Sudtry = new v.c();
            this.Sudcase = true;
        } else {
            this.Sudtry = new v.c(str2);
            this.Sudcase = false;
            this.Sudnew = new File(file, str2);
        }
    }

    public final g Suddo() {
        g gVar = new g(this.f33986Suddo, this.f33987Sudif, this.Sudint, this.Sudtry.f46915Suddo, this.Sudcase);
        gVar.f33985Sudchar = this.f33985Sudchar;
        ArrayList arrayList = this.Sudbyte;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            e eVar = (e) obj;
            gVar.Sudbyte.add(new e(eVar.f33981Suddo, eVar.f33982Sudif, eVar.Sudfor.get()));
        }
        return gVar;
    }

    public final long Sudfor() {
        if (this.f33985Sudchar) {
            return Sudint();
        }
        Object[] array = this.Sudbyte.toArray();
        long j10 = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof e) {
                    j10 += ((e) obj).f33982Sudif;
                }
            }
        }
        return j10;
    }

    public final File Sudif() {
        String str = this.Sudtry.f46915Suddo;
        if (str == null) {
            return null;
        }
        if (this.Sudnew == null) {
            this.Sudnew = new File(this.Sudint, str);
        }
        return this.Sudnew;
    }

    public final long Sudint() {
        Object[] array = this.Sudbyte.toArray();
        long j10 = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof e) {
                    j10 = ((e) obj).Sudfor.get() + j10;
                }
            }
        }
        return j10;
    }

    public final String toString() {
        return "id[" + this.f33986Suddo + "] url[" + this.f33987Sudif + "] etag[" + this.Sudfor + "] taskOnlyProvidedParentPath[" + this.Sudcase + "] parent path[" + this.Sudint + "] filename[" + this.Sudtry.f46915Suddo + "] block(s):" + this.Sudbyte.toString();
    }

    public final boolean Suddo(k0.e eVar) {
        if (!this.Sudint.equals(eVar.Sudshort) || !this.f33987Sudif.equals(eVar.Sudfor)) {
            return false;
        }
        String str = eVar.Sudfinal.f46915Suddo;
        if (str != null && str.equals(this.Sudtry.f46915Suddo)) {
            return true;
        }
        if (this.Sudcase && eVar.Sudconst) {
            return str == null || str.equals(this.Sudtry.f46915Suddo);
        }
        return false;
    }

    public g(int i10, String str, File file, String str2, boolean z10) {
        this.f33986Suddo = i10;
        this.f33987Sudif = str;
        this.Sudint = file;
        if (i0.d.Suddo(str2)) {
            this.Sudtry = new v.c();
        } else {
            this.Sudtry = new v.c(str2);
        }
        this.Sudcase = z10;
    }
}
