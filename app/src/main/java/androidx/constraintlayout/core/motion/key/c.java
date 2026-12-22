package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.b0;
import androidx.constraintlayout.core.motion.utils.g;
import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.w;
import androidx.constraintlayout.core.motion.utils.x;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class c extends a {
    public static final int KEY_TYPE = 4;
    public static final int SHAPE_BOUNCE = 6;
    public static final int SHAPE_COS_WAVE = 5;
    public static final int SHAPE_REVERSE_SAW_WAVE = 4;
    public static final int SHAPE_SAW_WAVE = 3;
    public static final int SHAPE_SIN_WAVE = 0;
    public static final int SHAPE_SQUARE_WAVE = 1;
    public static final int SHAPE_TRIANGLE_WAVE = 2;
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_PHASE = "wavePhase";
    public static final String WAVE_SHAPE = "waveShape";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10995c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10996d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10997e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10998f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10999g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11000h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11001i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11002j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11003k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11004l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11005m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11006n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11007o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11008p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11009q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11010r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11011s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f11012t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f11013u = Float.NaN;

    public c() {
        this.mType = 4;
        this.mCustom = new HashMap<>();
    }

    public void addCycleValues(HashMap<String, g> map) {
        g gVar;
        g gVar2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                r4.a aVar = this.mCustom.get(str.substring(7));
                if (aVar != null && aVar.getType() == 901 && (gVar = map.get(str)) != null) {
                    gVar.setPoint(this.mFramePosition, this.f10997e, this.f10998f, -1, this.f10999g, this.f11000h, this.f11001i, aVar.getValueToInterpolate(), aVar);
                }
            } else {
                float value = getValue(str);
                if (!Float.isNaN(value) && (gVar2 = map.get(str)) != null) {
                    gVar2.setPoint(this.mFramePosition, this.f10997e, this.f10998f, -1, this.f10999g, this.f11000h, this.f11001i, value);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void addValues(HashMap<String, p> map) {
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    /* JADX INFO: renamed from: clone */
    public a mo3801clone() {
        return null;
    }

    public void dump() {
        System.out.println("MotionKeyCycle{mWaveShape=" + this.f10997e + ", mWavePeriod=" + this.f10999g + ", mWaveOffset=" + this.f11000h + ", mWavePhase=" + this.f11001i + ", mRotation=" + this.f11005m + kotlinx.serialization.json.internal.b.END_OBJ);
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f11003k)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f11004l)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f11005m)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f11007o)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f11008p)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f11009q)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f11010r)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f11006n)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f11011s)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f11012t)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f11013u)) {
            hashSet.add("translationZ");
        }
        if (this.mCustom.size() > 0) {
            Iterator<String> it = this.mCustom.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public int getId(String str) {
        byte b10;
        str.getClass();
        switch (str.hashCode()) {
            case -1581616630:
                b10 = !str.equals(x.b.S_CUSTOM_WAVE_SHAPE) ? (byte) -1 : (byte) 0;
                break;
            case -1310311125:
                b10 = !str.equals("easing") ? (byte) -1 : (byte) 1;
                break;
            case -1249320806:
                b10 = !str.equals("rotationX") ? (byte) -1 : (byte) 2;
                break;
            case -1249320805:
                b10 = !str.equals("rotationY") ? (byte) -1 : (byte) 3;
                break;
            case -1249320804:
                b10 = !str.equals("rotationZ") ? (byte) -1 : (byte) 4;
                break;
            case -1225497657:
                b10 = !str.equals("translationX") ? (byte) -1 : (byte) 5;
                break;
            case -1225497656:
                b10 = !str.equals("translationY") ? (byte) -1 : (byte) 6;
                break;
            case -1225497655:
                b10 = !str.equals("translationZ") ? (byte) -1 : (byte) 7;
                break;
            case -1019779949:
                b10 = !str.equals("offset") ? (byte) -1 : (byte) 8;
                break;
            case -1001078227:
                b10 = !str.equals("progress") ? (byte) -1 : (byte) 9;
                break;
            case -991726143:
                b10 = !str.equals(x.b.S_WAVE_PERIOD) ? (byte) -1 : (byte) 10;
                break;
            case -987906986:
                b10 = !str.equals("pivotX") ? (byte) -1 : Ascii.VT;
                break;
            case -987906985:
                b10 = !str.equals("pivotY") ? (byte) -1 : Ascii.FF;
                break;
            case -908189618:
                b10 = !str.equals("scaleX") ? (byte) -1 : Ascii.CR;
                break;
            case -908189617:
                b10 = !str.equals("scaleY") ? (byte) -1 : Ascii.SO;
                break;
            case 92909918:
                b10 = !str.equals("alpha") ? (byte) -1 : Ascii.SI;
                break;
            case 106629499:
                b10 = !str.equals(x.b.S_WAVE_PHASE) ? (byte) -1 : (byte) 16;
                break;
            case 579057826:
                b10 = !str.equals("curveFit") ? (byte) -1 : (byte) 17;
                break;
            case 803192288:
                b10 = !str.equals("pathRotate") ? (byte) -1 : Ascii.DC2;
                break;
            case 1532805160:
                b10 = !str.equals("waveShape") ? (byte) -1 : (byte) 19;
                break;
            case 1941332754:
                b10 = !str.equals("visibility") ? (byte) -1 : Ascii.DC4;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return 422;
            case 1:
                return 420;
            case 2:
                return 308;
            case 3:
                return 309;
            case 4:
                return 310;
            case 5:
                return 304;
            case 6:
                return 305;
            case 7:
                return 306;
            case 8:
                return x.b.TYPE_WAVE_OFFSET;
            case 9:
                return 315;
            case 10:
                return x.b.TYPE_WAVE_PERIOD;
            case 11:
                return 313;
            case 12:
                return 314;
            case 13:
                return 311;
            case 14:
                return 312;
            case 15:
                return 403;
            case 16:
                return x.b.TYPE_WAVE_PHASE;
            case 17:
                return 401;
            case 18:
                return 416;
            case 19:
                return 421;
            case 20:
                return x.b.TYPE_VISIBILITY;
            default:
                return -1;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public float getValue(String str) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    b10 = 0;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b10 = 1;
                }
                break;
            case -1249320804:
                if (str.equals("rotationZ")) {
                    b10 = 2;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b10 = 3;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b10 = 4;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b10 = 5;
                }
                break;
            case -1019779949:
                if (str.equals("offset")) {
                    b10 = 6;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    b10 = 7;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b10 = 8;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b10 = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = 10;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = Ascii.VT;
                }
                break;
            case 106629499:
                if (str.equals(x.b.S_WAVE_PHASE)) {
                    b10 = Ascii.FF;
                }
                break;
            case 803192288:
                if (str.equals("pathRotate")) {
                    b10 = Ascii.CR;
                }
                break;
        }
        switch (b10) {
            case 0:
                return this.f11007o;
            case 1:
                return this.f11008p;
            case 2:
                return this.f11005m;
            case 3:
                return this.f11011s;
            case 4:
                return this.f11012t;
            case 5:
                return this.f11013u;
            case 6:
                return this.f11000h;
            case 7:
                return this.f11002j;
            case 8:
                return this.f11009q;
            case 9:
                return this.f11010r;
            case 10:
                return this.f11004l;
            case 11:
                return this.f11003k;
            case 12:
                return this.f11001i;
            case 13:
                return this.f11006n;
            default:
                return Float.NaN;
        }
    }

    public void printAttributes() {
        HashSet<String> hashSet = new HashSet<>();
        getAttributeNames(hashSet);
        b0.log(" ------------- " + this.mFramePosition + " -------------");
        b0.log("MotionKeyCycle{Shape=" + this.f10997e + ", Period=" + this.f10999g + ", Offset=" + this.f11000h + ", Phase=" + this.f11001i + kotlinx.serialization.json.internal.b.END_OBJ);
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            w.a(strArr[i10]);
            b0.log(strArr[i10] + ":" + getValue(strArr[i10]));
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, int i11) {
        if (i10 == 401) {
            this.f10996d = i11;
            return true;
        }
        if (i10 == 421) {
            this.f10997e = i11;
            return true;
        }
        if (setValue(i10, i11)) {
            return true;
        }
        return super.setValue(i10, i11);
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, String str) {
        if (i10 == 420) {
            this.f10995c = str;
            return true;
        }
        if (i10 != 422) {
            return super.setValue(i10, str);
        }
        this.f10998f = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, float f10) {
        if (i10 == 315) {
            this.f11002j = f10;
            return true;
        }
        if (i10 == 403) {
            this.f11003k = f10;
            return true;
        }
        if (i10 != 416) {
            switch (i10) {
                case 304:
                    this.f11011s = f10;
                    return true;
                case 305:
                    this.f11012t = f10;
                    return true;
                case 306:
                    this.f11013u = f10;
                    return true;
                case 307:
                    this.f11004l = f10;
                    return true;
                case 308:
                    this.f11007o = f10;
                    return true;
                case 309:
                    this.f11008p = f10;
                    return true;
                case 310:
                    this.f11005m = f10;
                    return true;
                case 311:
                    this.f11009q = f10;
                    return true;
                case 312:
                    this.f11010r = f10;
                    return true;
                default:
                    switch (i10) {
                        case x.b.TYPE_WAVE_PERIOD /* 423 */:
                            this.f10999g = f10;
                            return true;
                        case x.b.TYPE_WAVE_OFFSET /* 424 */:
                            this.f11000h = f10;
                            return true;
                        case x.b.TYPE_WAVE_PHASE /* 425 */:
                            this.f11001i = f10;
                            return true;
                        default:
                            return super.setValue(i10, f10);
                    }
            }
        }
        this.f11006n = f10;
        return true;
    }
}
