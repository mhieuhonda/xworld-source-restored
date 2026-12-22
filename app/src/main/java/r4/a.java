package r4;

import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f44965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f44966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f44967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f44968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f44969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f44970f;

    public a(a aVar) {
        this.f44967c = Integer.MIN_VALUE;
        this.f44968d = Float.NaN;
        this.f44969e = null;
        this.f44965a = aVar.f44965a;
        this.f44966b = aVar.f44966b;
        this.f44967c = aVar.f44967c;
        this.f44968d = aVar.f44968d;
        this.f44969e = aVar.f44969e;
        this.f44970f = aVar.f44970f;
    }

    public static int a(int i10) {
        int i11 = (i10 & (~(i10 >> 31))) - 255;
        return (i11 & (i11 >> 31)) + 255;
    }

    public static String colorString(int i10) {
        return "#" + ("00000000" + Integer.toHexString(i10)).substring(r2.length() - 8);
    }

    public static int hsvToRgb(float f10, float f11, float f12) {
        float f13 = f10 * 6.0f;
        int i10 = (int) f13;
        float f14 = f13 - i10;
        float f15 = f12 * 255.0f;
        int i11 = (int) (((1.0f - f11) * f15) + 0.5f);
        int i12 = (int) (((1.0f - (f14 * f11)) * f15) + 0.5f);
        int i13 = (int) (((1.0f - ((1.0f - f14) * f11)) * f15) + 0.5f);
        int i14 = (int) (f15 + 0.5f);
        if (i10 == 0) {
            return ((i14 << 16) + (i13 << 8) + i11) | (-16777216);
        }
        if (i10 == 1) {
            return ((i12 << 16) + (i14 << 8) + i11) | (-16777216);
        }
        if (i10 == 2) {
            return ((i11 << 16) + (i14 << 8) + i13) | (-16777216);
        }
        if (i10 == 3) {
            return ((i11 << 16) + (i12 << 8) + i14) | (-16777216);
        }
        if (i10 == 4) {
            return ((i13 << 16) + (i11 << 8) + i14) | (-16777216);
        }
        if (i10 != 5) {
            return 0;
        }
        return ((i14 << 16) + (i11 << 8) + i12) | (-16777216);
    }

    public static int rgbaTocColor(float f10, float f11, float f12, float f13) {
        int iA = a((int) (f10 * 255.0f));
        int iA2 = a((int) (f11 * 255.0f));
        return (iA << 16) | (a((int) (f13 * 255.0f)) << 24) | (iA2 << 8) | a((int) (f12 * 255.0f));
    }

    public void applyToWidget(e eVar) {
        int i10 = this.f44966b;
        switch (i10) {
            case 900:
            case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
            case 906:
                eVar.setCustomAttribute(this.f44965a, i10, this.f44967c);
                break;
            case IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE /* 901 */:
            case 905:
                eVar.setCustomAttribute(this.f44965a, i10, this.f44968d);
                break;
            case 903:
                eVar.setCustomAttribute(this.f44965a, i10, this.f44969e);
                break;
            case 904:
                eVar.setCustomAttribute(this.f44965a, i10, this.f44970f);
                break;
        }
    }

    public a copy() {
        return new a(this);
    }

    public boolean diff(a aVar) {
        int i10;
        if (aVar != null && (i10 = this.f44966b) == aVar.f44966b) {
            switch (i10) {
                case 900:
                case 906:
                    if (this.f44967c == aVar.f44967c) {
                        return true;
                    }
                    break;
                case IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE /* 901 */:
                    return this.f44968d == aVar.f44968d;
                case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                    return this.f44967c == aVar.f44967c;
                case 903:
                    return this.f44967c == aVar.f44967c;
                case 904:
                    return this.f44970f == aVar.f44970f;
                case 905:
                    return this.f44968d == aVar.f44968d;
                default:
                    return false;
            }
        }
        return false;
    }

    public boolean getBooleanValue() {
        return this.f44970f;
    }

    public int getColorValue() {
        return this.f44967c;
    }

    public float getFloatValue() {
        return this.f44968d;
    }

    public int getIntegerValue() {
        return this.f44967c;
    }

    public int getInterpolatedColor(float[] fArr) {
        return (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
    }

    public String getName() {
        return this.f44965a;
    }

    public String getStringValue() {
        return this.f44969e;
    }

    public int getType() {
        return this.f44966b;
    }

    public float getValueToInterpolate() {
        switch (this.f44966b) {
            case 900:
                return this.f44967c;
            case IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE /* 901 */:
                return this.f44968d;
            case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                return this.f44970f ? 1.0f : 0.0f;
            case 905:
                return this.f44968d;
            default:
                return Float.NaN;
        }
    }

    public void getValuesToInterpolate(float[] fArr) {
        switch (this.f44966b) {
            case 900:
                fArr[0] = this.f44967c;
                return;
            case IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE /* 901 */:
                fArr[0] = this.f44968d;
                return;
            case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                int i10 = (this.f44967c >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i10 / 255.0f;
                return;
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                fArr[0] = this.f44970f ? 1.0f : 0.0f;
                return;
            case 905:
                fArr[0] = this.f44968d;
                return;
            default:
                return;
        }
    }

    public boolean isContinuous() {
        int i10 = this.f44966b;
        return (i10 == 903 || i10 == 904 || i10 == 906) ? false : true;
    }

    public int numberOfInterpolatedValues() {
        return this.f44966b != 902 ? 1 : 4;
    }

    public void setBooleanValue(boolean z10) {
        this.f44970f = z10;
    }

    public void setFloatValue(float f10) {
        this.f44968d = f10;
    }

    public void setIntValue(int i10) {
        this.f44967c = i10;
    }

    public void setInterpolatedValue(e eVar, float[] fArr) {
        int i10 = this.f44966b;
        switch (i10) {
            case 900:
                eVar.setCustomAttribute(this.f44965a, i10, (int) fArr[0]);
                return;
            case IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE /* 901 */:
            case 905:
                eVar.setCustomAttribute(this.f44965a, i10, fArr[0]);
                return;
            case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                eVar.setCustomAttribute(this.f44965a, this.f44966b, (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)));
                return;
            case 903:
            case 906:
                throw new RuntimeException("unable to interpolate " + this.f44965a);
            case 904:
                eVar.setCustomAttribute(this.f44965a, i10, fArr[0] > 0.5f);
                return;
            default:
                return;
        }
    }

    public void setStringValue(String str) {
        this.f44969e = str;
    }

    public void setValue(float[] fArr) {
        switch (this.f44966b) {
            case 900:
            case 906:
                this.f44967c = (int) fArr[0];
                return;
            case IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE /* 901 */:
            case 905:
                this.f44968d = fArr[0];
                return;
            case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                this.f44967c = ((Math.round(fArr[3] * 255.0f) & 255) << 24) | ((Math.round(((float) Math.pow(fArr[0], 0.5d)) * 255.0f) & 255) << 16) | ((Math.round(((float) Math.pow(fArr[1], 0.5d)) * 255.0f) & 255) << 8) | (Math.round(((float) Math.pow(fArr[2], 0.5d)) * 255.0f) & 255);
                return;
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                this.f44970f = ((double) fArr[0]) > 0.5d;
                return;
            default:
                return;
        }
    }

    public String toString() {
        String str = this.f44965a + kotlinx.serialization.json.internal.b.COLON;
        switch (this.f44966b) {
            case 900:
                return str + this.f44967c;
            case IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE /* 901 */:
                return str + this.f44968d;
            case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                return str + colorString(this.f44967c);
            case 903:
                return str + this.f44969e;
            case 904:
                return str + Boolean.valueOf(this.f44970f);
            case 905:
                return str + this.f44968d;
            default:
                return str + "????";
        }
    }

    public a(String str, int i10, String str2) {
        this.f44967c = Integer.MIN_VALUE;
        this.f44968d = Float.NaN;
        this.f44965a = str;
        this.f44966b = i10;
        this.f44969e = str2;
    }

    public void setValue(Object obj) {
        switch (this.f44966b) {
            case 900:
            case 906:
                this.f44967c = ((Integer) obj).intValue();
                break;
            case IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE /* 901 */:
                this.f44968d = ((Float) obj).floatValue();
                break;
            case IMediaPlayer.MEDIA_INFO_SUBTITLE_TIMED_OUT /* 902 */:
                this.f44967c = ((Integer) obj).intValue();
                break;
            case 903:
                this.f44969e = (String) obj;
                break;
            case 904:
                this.f44970f = ((Boolean) obj).booleanValue();
                break;
            case 905:
                this.f44968d = ((Float) obj).floatValue();
                break;
        }
    }

    public a(String str, int i10, int i11) {
        this.f44967c = Integer.MIN_VALUE;
        this.f44968d = Float.NaN;
        this.f44969e = null;
        this.f44965a = str;
        this.f44966b = i10;
        if (i10 == 901) {
            this.f44968d = i11;
        } else {
            this.f44967c = i11;
        }
    }

    public a(String str, int i10, float f10) {
        this.f44967c = Integer.MIN_VALUE;
        this.f44969e = null;
        this.f44965a = str;
        this.f44966b = i10;
        this.f44968d = f10;
    }

    public a(String str, int i10, boolean z10) {
        this.f44967c = Integer.MIN_VALUE;
        this.f44968d = Float.NaN;
        this.f44969e = null;
        this.f44965a = str;
        this.f44966b = i10;
        this.f44970f = z10;
    }

    public a(String str, int i10) {
        this.f44967c = Integer.MIN_VALUE;
        this.f44968d = Float.NaN;
        this.f44969e = null;
        this.f44965a = str;
        this.f44966b = i10;
    }

    public a(String str, int i10, Object obj) {
        this.f44967c = Integer.MIN_VALUE;
        this.f44968d = Float.NaN;
        this.f44969e = null;
        this.f44965a = str;
        this.f44966b = i10;
        setValue(obj);
    }

    public a(a aVar, Object obj) {
        this.f44967c = Integer.MIN_VALUE;
        this.f44968d = Float.NaN;
        this.f44969e = null;
        this.f44965a = aVar.f44965a;
        this.f44966b = aVar.f44966b;
        setValue(obj);
    }
}
