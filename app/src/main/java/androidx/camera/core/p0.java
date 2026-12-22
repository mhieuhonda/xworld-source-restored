package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    public static final int BIT_DEPTH_10_BIT = 10;
    public static final int BIT_DEPTH_8_BIT = 8;
    public static final int BIT_DEPTH_UNSPECIFIED = 0;
    public static final int ENCODING_DOLBY_VISION = 6;
    public static final int ENCODING_HDR10 = 4;
    public static final int ENCODING_HDR10_PLUS = 5;
    public static final int ENCODING_HDR_UNSPECIFIED = 2;
    public static final int ENCODING_HLG = 3;
    public static final int ENCODING_SDR = 1;
    public static final int ENCODING_UNSPECIFIED = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3158b;
    public static final p0 UNSPECIFIED = new p0(0, 0);
    public static final p0 SDR = new p0(1, 8);
    public static final p0 HDR_UNSPECIFIED_10_BIT = new p0(2, 10);
    public static final p0 HLG_10_BIT = new p0(3, 10);
    public static final p0 HDR10_10_BIT = new p0(4, 10);
    public static final p0 HDR10_PLUS_10_BIT = new p0(5, 10);
    public static final p0 DOLBY_VISION_10_BIT = new p0(6, 10);
    public static final p0 DOLBY_VISION_8_BIT = new p0(6, 8);

    public p0(int i10, int i11) {
        this.f3157a = i10;
        this.f3158b = i11;
    }

    public static String a(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p0) {
            p0 p0Var = (p0) obj;
            if (this.f3157a == p0Var.getEncoding() && this.f3158b == p0Var.getBitDepth()) {
                return true;
            }
        }
        return false;
    }

    public int getBitDepth() {
        return this.f3158b;
    }

    public int getEncoding() {
        return this.f3157a;
    }

    public int hashCode() {
        return ((this.f3157a ^ 1000003) * 1000003) ^ this.f3158b;
    }

    public boolean is10BitHdr() {
        return isFullySpecified() && getEncoding() != 1 && getBitDepth() == 10;
    }

    public boolean isFullySpecified() {
        return (getEncoding() == 0 || getEncoding() == 2 || getBitDepth() == 0) ? false : true;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + a(this.f3157a) + ", bitDepth=" + this.f3158b + "}";
    }
}
