package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public class o extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f11151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11152d;

    public o(String str) {
        this.f11084a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f11151c = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i10 = iIndexOf2 + 1;
        this.f11152d = Double.parseDouble(str.substring(i10, str.indexOf(44, i10)).trim());
    }

    public final double a(double d10) {
        double d11 = this.f11152d;
        if (d10 < d11) {
            double d12 = this.f11151c;
            return ((d12 * d11) * d11) / ((((d11 - d10) * d12) + d10) * ((d12 * (d11 - d10)) + d10));
        }
        double d13 = this.f11151c;
        return (((d11 - 1.0d) * d13) * (d11 - 1.0d)) / (((((-d13) * (d11 - d10)) - d10) + 1.0d) * ((((-d13) * (d11 - d10)) - d10) + 1.0d));
    }

    public final double b(double d10) {
        double d11 = this.f11152d;
        return d10 < d11 ? (d11 * d10) / (d10 + (this.f11151c * (d11 - d10))) : ((1.0d - d11) * (d10 - 1.0d)) / ((1.0d - d10) - (this.f11151c * (d11 - d10)));
    }

    @Override // androidx.constraintlayout.core.motion.utils.d
    public double get(double d10) {
        return b(d10);
    }

    @Override // androidx.constraintlayout.core.motion.utils.d
    public double getDiff(double d10) {
        return a(d10);
    }
}
