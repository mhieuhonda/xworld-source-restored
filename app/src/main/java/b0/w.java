package b0;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public final long Sudbyte;
    public final long Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final long f16070Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final int f16071Suddo;
    public final long Sudelse;
    public final long Sudfor;
    public final int Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final int f16072Sudif;
    public final long Sudint;
    public final int Sudlong;
    public final long Sudnew;
    public final int Sudthis;
    public final long Sudtry;
    public final long Sudvoid;

    public w(int i10, int i11, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, int i12, int i13, int i14, long j18) {
        this.f16071Suddo = i10;
        this.f16072Sudif = i11;
        this.Sudfor = j10;
        this.Sudint = j11;
        this.Sudnew = j12;
        this.Sudtry = j13;
        this.Sudbyte = j14;
        this.Sudcase = j15;
        this.f16070Sudchar = j16;
        this.Sudelse = j17;
        this.Sudgoto = i12;
        this.Sudlong = i13;
        this.Sudthis = i14;
        this.Sudvoid = j18;
    }

    public final void Suddo(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.f16071Suddo);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.f16072Sudif);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((this.f16072Sudif / this.f16071Suddo) * 100.0f));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.Sudfor);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.Sudint);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.Sudgoto);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.Sudnew);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.Sudcase);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.Sudlong);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.Sudtry);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.Sudthis);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.Sudbyte);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.f16070Sudchar);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.Sudelse);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public final String toString() {
        return "StatsSnapshot{maxSize=" + this.f16071Suddo + ", size=" + this.f16072Sudif + ", cacheHits=" + this.Sudfor + ", cacheMisses=" + this.Sudint + ", downloadCount=" + this.Sudgoto + ", totalDownloadSize=" + this.Sudnew + ", averageDownloadSize=" + this.Sudcase + ", totalOriginalBitmapSize=" + this.Sudtry + ", totalTransformedBitmapSize=" + this.Sudbyte + ", averageOriginalBitmapSize=" + this.f16070Sudchar + ", averageTransformedBitmapSize=" + this.Sudelse + ", originalBitmapCount=" + this.Sudlong + ", transformedBitmapCount=" + this.Sudthis + ", timeStamp=" + this.Sudvoid + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
