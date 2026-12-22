package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.f;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R$styleable;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class k extends e {
    public static final int KEY_TYPE = 3;
    public static final int SHAPE_BOUNCE = 6;
    public static final int SHAPE_COS_WAVE = 5;
    public static final int SHAPE_REVERSE_SAW_WAVE = 4;
    public static final int SHAPE_SAW_WAVE = 3;
    public static final int SHAPE_SIN_WAVE = 0;
    public static final int SHAPE_SQUARE_WAVE = 1;
    public static final int SHAPE_TRIANGLE_WAVE = 2;
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_SHAPE = "waveShape";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11667f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11668g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11669h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11670i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11671j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11672k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11673l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11674m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11675n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11676o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11677p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11678q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11679r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11680s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f11681t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f11682u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f11683v = 0.0f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static SparseIntArray f11684a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f11684a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyTimeCycle_android_alpha, 1);
            f11684a.append(R$styleable.KeyTimeCycle_android_elevation, 2);
            f11684a.append(R$styleable.KeyTimeCycle_android_rotation, 4);
            f11684a.append(R$styleable.KeyTimeCycle_android_rotationX, 5);
            f11684a.append(R$styleable.KeyTimeCycle_android_rotationY, 6);
            f11684a.append(R$styleable.KeyTimeCycle_android_scaleX, 7);
            f11684a.append(R$styleable.KeyTimeCycle_transitionPathRotate, 8);
            f11684a.append(R$styleable.KeyTimeCycle_transitionEasing, 9);
            f11684a.append(R$styleable.KeyTimeCycle_motionTarget, 10);
            f11684a.append(R$styleable.KeyTimeCycle_framePosition, 12);
            f11684a.append(R$styleable.KeyTimeCycle_curveFit, 13);
            f11684a.append(R$styleable.KeyTimeCycle_android_scaleY, 14);
            f11684a.append(R$styleable.KeyTimeCycle_android_translationX, 15);
            f11684a.append(R$styleable.KeyTimeCycle_android_translationY, 16);
            f11684a.append(R$styleable.KeyTimeCycle_android_translationZ, 17);
            f11684a.append(R$styleable.KeyTimeCycle_motionProgress, 18);
            f11684a.append(R$styleable.KeyTimeCycle_wavePeriod, 20);
            f11684a.append(R$styleable.KeyTimeCycle_waveOffset, 21);
            f11684a.append(R$styleable.KeyTimeCycle_waveShape, 19);
        }

        public static void read(k kVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f11684a.get(index)) {
                    case 1:
                        kVar.f11668g = typedArray.getFloat(index, kVar.f11668g);
                        break;
                    case 2:
                        kVar.f11669h = typedArray.getDimension(index, kVar.f11669h);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f11684a.get(index));
                        break;
                    case 4:
                        kVar.f11670i = typedArray.getFloat(index, kVar.f11670i);
                        break;
                    case 5:
                        kVar.f11671j = typedArray.getFloat(index, kVar.f11671j);
                        break;
                    case 6:
                        kVar.f11672k = typedArray.getFloat(index, kVar.f11672k);
                        break;
                    case 7:
                        kVar.f11674m = typedArray.getFloat(index, kVar.f11674m);
                        break;
                    case 8:
                        kVar.f11673l = typedArray.getFloat(index, kVar.f11673l);
                        break;
                    case 9:
                        kVar.f11666e = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, kVar.f11608b);
                            kVar.f11608b = resourceId;
                            if (resourceId == -1) {
                                kVar.f11609c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            kVar.f11609c = typedArray.getString(index);
                        } else {
                            kVar.f11608b = typedArray.getResourceId(index, kVar.f11608b);
                        }
                        break;
                    case 12:
                        kVar.f11607a = typedArray.getInt(index, kVar.f11607a);
                        break;
                    case 13:
                        kVar.f11667f = typedArray.getInteger(index, kVar.f11667f);
                        break;
                    case 14:
                        kVar.f11675n = typedArray.getFloat(index, kVar.f11675n);
                        break;
                    case 15:
                        kVar.f11676o = typedArray.getDimension(index, kVar.f11676o);
                        break;
                    case 16:
                        kVar.f11677p = typedArray.getDimension(index, kVar.f11677p);
                        break;
                    case 17:
                        kVar.f11678q = typedArray.getDimension(index, kVar.f11678q);
                        break;
                    case 18:
                        kVar.f11679r = typedArray.getFloat(index, kVar.f11679r);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            kVar.f11681t = typedArray.getString(index);
                            kVar.f11680s = 7;
                        } else {
                            kVar.f11680s = typedArray.getInt(index, kVar.f11680s);
                        }
                        break;
                    case 20:
                        kVar.f11682u = typedArray.getFloat(index, kVar.f11682u);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            kVar.f11683v = typedArray.getDimension(index, kVar.f11683v);
                        } else {
                            kVar.f11683v = typedArray.getFloat(index, kVar.f11683v);
                        }
                        break;
                }
            }
        }
    }

    public k() {
        this.mType = 3;
        this.f11610d = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void addTimeValues(HashMap<String, androidx.constraintlayout.motion.utils.f> map) {
        for (String str : map.keySet()) {
            androidx.constraintlayout.motion.utils.f fVar = map.get(str);
            if (fVar != null) {
                byte b10 = 7;
                if (!str.startsWith("CUSTOM")) {
                    switch (str.hashCode()) {
                        case -1249320806:
                            b10 = str.equals("rotationX") ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            b10 = str.equals("rotationY") ? (byte) 1 : (byte) -1;
                            break;
                        case -1225497657:
                            b10 = str.equals("translationX") ? (byte) 2 : (byte) -1;
                            break;
                        case -1225497656:
                            b10 = str.equals("translationY") ? (byte) 3 : (byte) -1;
                            break;
                        case -1225497655:
                            b10 = str.equals("translationZ") ? (byte) 4 : (byte) -1;
                            break;
                        case -1001078227:
                            b10 = str.equals("progress") ? (byte) 5 : (byte) -1;
                            break;
                        case -908189618:
                            b10 = str.equals("scaleX") ? (byte) 6 : (byte) -1;
                            break;
                        case -908189617:
                            if (!str.equals("scaleY")) {
                                b10 = -1;
                            }
                            break;
                        case -40300674:
                            b10 = str.equals("rotation") ? (byte) 8 : (byte) -1;
                            break;
                        case -4379043:
                            b10 = str.equals("elevation") ? (byte) 9 : (byte) -1;
                            break;
                        case 37232917:
                            b10 = str.equals("transitionPathRotate") ? (byte) 10 : (byte) -1;
                            break;
                        case 92909918:
                            b10 = str.equals("alpha") ? Ascii.VT : (byte) -1;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            if (!Float.isNaN(this.f11671j)) {
                                fVar.setPoint(this.f11607a, this.f11671j, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.f11672k)) {
                                fVar.setPoint(this.f11607a, this.f11672k, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f11676o)) {
                                fVar.setPoint(this.f11607a, this.f11676o, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f11677p)) {
                                fVar.setPoint(this.f11607a, this.f11677p, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f11678q)) {
                                fVar.setPoint(this.f11607a, this.f11678q, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f11679r)) {
                                fVar.setPoint(this.f11607a, this.f11679r, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f11674m)) {
                                fVar.setPoint(this.f11607a, this.f11674m, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f11675n)) {
                                fVar.setPoint(this.f11607a, this.f11675n, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f11670i)) {
                                fVar.setPoint(this.f11607a, this.f11670i, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.f11669h)) {
                                fVar.setPoint(this.f11607a, this.f11669h, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f11673l)) {
                                fVar.setPoint(this.f11607a, this.f11673l, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f11668g)) {
                                fVar.setPoint(this.f11607a, this.f11668g, this.f11682u, this.f11680s, this.f11683v);
                            }
                            break;
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f11610d.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((f.b) fVar).setPoint(this.f11607a, constraintAttribute, this.f11682u, this.f11680s, this.f11683v);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void addValues(HashMap<String, androidx.constraintlayout.motion.utils.d> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public e copy(e eVar) {
        super.copy(eVar);
        k kVar = (k) eVar;
        this.f11666e = kVar.f11666e;
        this.f11667f = kVar.f11667f;
        this.f11680s = kVar.f11680s;
        this.f11682u = kVar.f11682u;
        this.f11683v = kVar.f11683v;
        this.f11679r = kVar.f11679r;
        this.f11668g = kVar.f11668g;
        this.f11669h = kVar.f11669h;
        this.f11670i = kVar.f11670i;
        this.f11673l = kVar.f11673l;
        this.f11671j = kVar.f11671j;
        this.f11672k = kVar.f11672k;
        this.f11674m = kVar.f11674m;
        this.f11675n = kVar.f11675n;
        this.f11676o = kVar.f11676o;
        this.f11677p = kVar.f11677p;
        this.f11678q = kVar.f11678q;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f11668g)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f11669h)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f11670i)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f11671j)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f11672k)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f11676o)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f11677p)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f11678q)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f11673l)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f11674m)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f11675n)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f11679r)) {
            hashSet.add("progress");
        }
        if (this.f11610d.size() > 0) {
            Iterator it = this.f11610d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void load(Context context, AttributeSet attributeSet) {
        a.read(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyTimeCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void setInterpolation(HashMap<String, Integer> map) {
        if (this.f11667f == -1) {
            return;
        }
        if (!Float.isNaN(this.f11668g)) {
            map.put("alpha", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11669h)) {
            map.put("elevation", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11670i)) {
            map.put("rotation", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11671j)) {
            map.put("rotationX", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11672k)) {
            map.put("rotationY", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11676o)) {
            map.put("translationX", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11677p)) {
            map.put("translationY", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11678q)) {
            map.put("translationZ", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11673l)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11674m)) {
            map.put("scaleX", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11674m)) {
            map.put("scaleY", Integer.valueOf(this.f11667f));
        }
        if (!Float.isNaN(this.f11679r)) {
            map.put("progress", Integer.valueOf(this.f11667f));
        }
        if (this.f11610d.size() > 0) {
            Iterator it = this.f11610d.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f11667f));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.motion.widget.e
    public void setValue(String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals(e.MOTIONPROGRESS)) {
                    b10 = 0;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    b10 = 1;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    b10 = 2;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b10 = 3;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b10 = 4;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b10 = 5;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b10 = 6;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b10 = 7;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b10 = 8;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = 10;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = Ascii.VT;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = Ascii.FF;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b10 = Ascii.CR;
                }
                break;
            case 184161818:
                if (str.equals("wavePeriod")) {
                    b10 = Ascii.SO;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    b10 = Ascii.SI;
                }
                break;
            case 1532805160:
                if (str.equals("waveShape")) {
                    b10 = 16;
                }
                break;
        }
        switch (b10) {
            case 0:
                this.f11679r = c(obj);
                break;
            case 1:
                this.f11666e = obj.toString();
                break;
            case 2:
                this.f11671j = c(obj);
                break;
            case 3:
                this.f11672k = c(obj);
                break;
            case 4:
                this.f11676o = c(obj);
                break;
            case 5:
                this.f11677p = c(obj);
                break;
            case 6:
                this.f11678q = c(obj);
                break;
            case 7:
                this.f11674m = c(obj);
                break;
            case 8:
                this.f11675n = c(obj);
                break;
            case 9:
                this.f11670i = c(obj);
                break;
            case 10:
                this.f11669h = c(obj);
                break;
            case 11:
                this.f11673l = c(obj);
                break;
            case 12:
                this.f11668g = c(obj);
                break;
            case 13:
                this.f11683v = c(obj);
                break;
            case 14:
                this.f11682u = c(obj);
                break;
            case 15:
                this.f11667f = d(obj);
                break;
            case 16:
                if (!(obj instanceof Integer)) {
                    this.f11680s = 7;
                    this.f11681t = obj.toString();
                } else {
                    this.f11680s = d(obj);
                }
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    /* JADX INFO: renamed from: clone */
    public e mo3802clone() {
        return new k().copy(this);
    }
}
