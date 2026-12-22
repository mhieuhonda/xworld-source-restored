package androidx.constraintlayout.core.parser;

import kotlin.jvm.internal.LongCompanionObject;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    protected static int BASE_INDENT = 2;
    protected static int MAX_LINE = 80;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f11219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11220b;
    protected b mContainer;
    protected long start = -1;
    protected long end = LongCompanionObject.MAX_VALUE;

    public c(char[] cArr) {
        this.f11219a = cArr;
    }

    public void addIndent(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(r.SP);
        }
    }

    public String content() {
        String str = new String(this.f11219a);
        long j10 = this.end;
        if (j10 != LongCompanionObject.MAX_VALUE) {
            long j11 = this.start;
            if (j10 >= j11) {
                return str.substring((int) j11, ((int) j10) + 1);
            }
        }
        long j12 = this.start;
        return str.substring((int) j12, ((int) j12) + 1);
    }

    public c getContainer() {
        return this.mContainer;
    }

    public String getDebugName() {
        if (!CLParser.f11207d) {
            return "";
        }
        return getStrClass() + " -> ";
    }

    public long getEnd() {
        return this.end;
    }

    public float getFloat() {
        if (this instanceof e) {
            return ((e) this).getFloat();
        }
        return Float.NaN;
    }

    public int getInt() {
        if (this instanceof e) {
            return ((e) this).getInt();
        }
        return 0;
    }

    public int getLine() {
        return this.f11220b;
    }

    public long getStart() {
        return this.start;
    }

    public String getStrClass() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public boolean isDone() {
        return this.end != LongCompanionObject.MAX_VALUE;
    }

    public boolean isStarted() {
        return this.start > -1;
    }

    public boolean notStarted() {
        return this.start == -1;
    }

    public void setContainer(b bVar) {
        this.mContainer = bVar;
    }

    public void setEnd(long j10) {
        if (this.end != LongCompanionObject.MAX_VALUE) {
            return;
        }
        this.end = j10;
        if (CLParser.f11207d) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        b bVar = this.mContainer;
        if (bVar != null) {
            bVar.add(this);
        }
    }

    public void setLine(int i10) {
        this.f11220b = i10;
    }

    public void setStart(long j10) {
        this.start = j10;
    }

    public String toFormattedJSON(int i10, int i11) {
        return "";
    }

    public String toJSON() {
        return "";
    }

    public String toString() {
        long j10 = this.start;
        long j11 = this.end;
        if (j10 > j11 || j11 == LongCompanionObject.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.start + "-" + this.end + ")";
        }
        return getStrClass() + " (" + this.start + " : " + this.end + ") <<" + new String(this.f11219a).substring((int) this.start, ((int) this.end) + 1) + ">>";
    }
}
