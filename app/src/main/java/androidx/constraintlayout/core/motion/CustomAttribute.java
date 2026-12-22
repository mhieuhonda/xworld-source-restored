package androidx.constraintlayout.core.motion;

import androidx.core.view.q1;

/* JADX INFO: loaded from: classes3.dex */
public class CustomAttribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AttributeType f10969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10974h;

    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10975a;

        static {
            int[] iArr = new int[AttributeType.values().length];
            f10975a = iArr;
            try {
                iArr[AttributeType.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10975a[AttributeType.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10975a[AttributeType.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10975a[AttributeType.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10975a[AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10975a[AttributeType.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10975a[AttributeType.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10975a[AttributeType.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public CustomAttribute(String str, AttributeType attributeType) {
        this.f10967a = false;
        this.f10968b = str;
        this.f10969c = attributeType;
    }

    public static int a(int i10) {
        int i11 = (i10 & (~(i10 >> 31))) - 255;
        return (i11 & (i11 >> 31)) + 255;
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

    public boolean diff(CustomAttribute customAttribute) {
        AttributeType attributeType;
        if (customAttribute != null && (attributeType = this.f10969c) == customAttribute.f10969c) {
            switch (a.f10975a[attributeType.ordinal()]) {
                case 1:
                case 6:
                    if (this.f10970d == customAttribute.f10970d) {
                        return true;
                    }
                    break;
                case 2:
                    return this.f10973g == customAttribute.f10973g;
                case 3:
                    return this.f10970d == customAttribute.f10970d;
                case 4:
                case 5:
                    return this.f10974h == customAttribute.f10974h;
                case 7:
                    return this.f10971e == customAttribute.f10971e;
                case 8:
                    return this.f10971e == customAttribute.f10971e;
                default:
                    return false;
            }
        }
        return false;
    }

    public AttributeType getType() {
        return this.f10969c;
    }

    public float getValueToInterpolate() {
        switch (a.f10975a[this.f10969c.ordinal()]) {
            case 2:
                return this.f10973g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.f10970d;
            case 7:
                return this.f10971e;
            case 8:
                return this.f10971e;
            default:
                return Float.NaN;
        }
    }

    public void getValuesToInterpolate(float[] fArr) {
        switch (a.f10975a[this.f10969c.ordinal()]) {
            case 2:
                fArr[0] = this.f10973g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i10 = (this.f10974h >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i10 / 255.0f;
                return;
            case 6:
                fArr[0] = this.f10970d;
                return;
            case 7:
                fArr[0] = this.f10971e;
                return;
            case 8:
                fArr[0] = this.f10971e;
                return;
            default:
                return;
        }
    }

    public boolean isContinuous() {
        int i10 = a.f10975a[this.f10969c.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3) ? false : true;
    }

    public int numberOfInterpolatedValues() {
        int i10 = a.f10975a[this.f10969c.ordinal()];
        return (i10 == 4 || i10 == 5) ? 4 : 1;
    }

    public void setColorValue(int i10) {
        this.f10974h = i10;
    }

    public void setFloatValue(float f10) {
        this.f10971e = f10;
    }

    public void setIntValue(int i10) {
        this.f10970d = i10;
    }

    public void setStringValue(String str) {
        this.f10972f = str;
    }

    public void setValue(float[] fArr) {
        switch (a.f10975a[this.f10969c.ordinal()]) {
            case 1:
            case 6:
                this.f10970d = (int) fArr[0];
                return;
            case 2:
                this.f10973g = ((double) fArr[0]) > 0.5d;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int iHsvToRgb = hsvToRgb(fArr[0], fArr[1], fArr[2]);
                this.f10974h = iHsvToRgb;
                this.f10974h = (a((int) (fArr[3] * 255.0f)) << 24) | (iHsvToRgb & q1.MEASURED_SIZE_MASK);
                return;
            case 7:
                this.f10971e = fArr[0];
                return;
            case 8:
                this.f10971e = fArr[0];
                return;
            default:
                return;
        }
    }

    public CustomAttribute(String str, AttributeType attributeType, Object obj, boolean z10) {
        this.f10968b = str;
        this.f10969c = attributeType;
        this.f10967a = z10;
        setValue(obj);
    }

    public void setValue(Object obj) {
        switch (a.f10975a[this.f10969c.ordinal()]) {
            case 1:
            case 6:
                this.f10970d = ((Integer) obj).intValue();
                break;
            case 2:
                this.f10973g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f10972f = (String) obj;
                break;
            case 4:
            case 5:
                this.f10974h = ((Integer) obj).intValue();
                break;
            case 7:
                this.f10971e = ((Float) obj).floatValue();
                break;
            case 8:
                this.f10971e = ((Float) obj).floatValue();
                break;
        }
    }

    public CustomAttribute(CustomAttribute customAttribute, Object obj) {
        this.f10967a = false;
        this.f10968b = customAttribute.f10968b;
        this.f10969c = customAttribute.f10969c;
        setValue(obj);
    }
}
