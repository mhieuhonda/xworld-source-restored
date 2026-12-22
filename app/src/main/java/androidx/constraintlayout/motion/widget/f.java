package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R$styleable;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class f extends e {
    public static final int KEY_TYPE = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11612f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11613g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11614h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11615i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11616j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11617k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11618l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11619m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11620n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11621o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11622p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11623q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11624r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11625s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f11626t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f11627u = Float.NaN;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static SparseIntArray f11628a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f11628a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyAttribute_android_alpha, 1);
            f11628a.append(R$styleable.KeyAttribute_android_elevation, 2);
            f11628a.append(R$styleable.KeyAttribute_android_rotation, 4);
            f11628a.append(R$styleable.KeyAttribute_android_rotationX, 5);
            f11628a.append(R$styleable.KeyAttribute_android_rotationY, 6);
            f11628a.append(R$styleable.KeyAttribute_android_transformPivotX, 19);
            f11628a.append(R$styleable.KeyAttribute_android_transformPivotY, 20);
            f11628a.append(R$styleable.KeyAttribute_android_scaleX, 7);
            f11628a.append(R$styleable.KeyAttribute_transitionPathRotate, 8);
            f11628a.append(R$styleable.KeyAttribute_transitionEasing, 9);
            f11628a.append(R$styleable.KeyAttribute_motionTarget, 10);
            f11628a.append(R$styleable.KeyAttribute_framePosition, 12);
            f11628a.append(R$styleable.KeyAttribute_curveFit, 13);
            f11628a.append(R$styleable.KeyAttribute_android_scaleY, 14);
            f11628a.append(R$styleable.KeyAttribute_android_translationX, 15);
            f11628a.append(R$styleable.KeyAttribute_android_translationY, 16);
            f11628a.append(R$styleable.KeyAttribute_android_translationZ, 17);
            f11628a.append(R$styleable.KeyAttribute_motionProgress, 18);
        }

        public static void read(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f11628a.get(index)) {
                    case 1:
                        fVar.f11614h = typedArray.getFloat(index, fVar.f11614h);
                        break;
                    case 2:
                        fVar.f11615i = typedArray.getDimension(index, fVar.f11615i);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f11628a.get(index));
                        break;
                    case 4:
                        fVar.f11616j = typedArray.getFloat(index, fVar.f11616j);
                        break;
                    case 5:
                        fVar.f11617k = typedArray.getFloat(index, fVar.f11617k);
                        break;
                    case 6:
                        fVar.f11618l = typedArray.getFloat(index, fVar.f11618l);
                        break;
                    case 7:
                        fVar.f11622p = typedArray.getFloat(index, fVar.f11622p);
                        break;
                    case 8:
                        fVar.f11621o = typedArray.getFloat(index, fVar.f11621o);
                        break;
                    case 9:
                        fVar.f11611e = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.IS_IN_EDIT_MODE) {
                            int resourceId = typedArray.getResourceId(index, fVar.f11608b);
                            fVar.f11608b = resourceId;
                            if (resourceId == -1) {
                                fVar.f11609c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            fVar.f11609c = typedArray.getString(index);
                        } else {
                            fVar.f11608b = typedArray.getResourceId(index, fVar.f11608b);
                        }
                        break;
                    case 12:
                        fVar.f11607a = typedArray.getInt(index, fVar.f11607a);
                        break;
                    case 13:
                        fVar.f11612f = typedArray.getInteger(index, fVar.f11612f);
                        break;
                    case 14:
                        fVar.f11623q = typedArray.getFloat(index, fVar.f11623q);
                        break;
                    case 15:
                        fVar.f11624r = typedArray.getDimension(index, fVar.f11624r);
                        break;
                    case 16:
                        fVar.f11625s = typedArray.getDimension(index, fVar.f11625s);
                        break;
                    case 17:
                        fVar.f11626t = typedArray.getDimension(index, fVar.f11626t);
                        break;
                    case 18:
                        fVar.f11627u = typedArray.getFloat(index, fVar.f11627u);
                        break;
                    case 19:
                        fVar.f11619m = typedArray.getDimension(index, fVar.f11619m);
                        break;
                    case 20:
                        fVar.f11620n = typedArray.getDimension(index, fVar.f11620n);
                        break;
                }
            }
        }
    }

    public f() {
        this.mType = 1;
        this.f11610d = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.motion.widget.e
    public void addValues(HashMap<String, androidx.constraintlayout.motion.utils.d> map) {
        for (String str : map.keySet()) {
            androidx.constraintlayout.motion.utils.d dVar = map.get(str);
            if (dVar != null) {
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
                        case -760884510:
                            b10 = str.equals(e.PIVOT_X) ? (byte) 8 : (byte) -1;
                            break;
                        case -760884509:
                            b10 = str.equals(e.PIVOT_Y) ? (byte) 9 : (byte) -1;
                            break;
                        case -40300674:
                            b10 = str.equals("rotation") ? (byte) 10 : (byte) -1;
                            break;
                        case -4379043:
                            b10 = str.equals("elevation") ? Ascii.VT : (byte) -1;
                            break;
                        case 37232917:
                            b10 = str.equals("transitionPathRotate") ? Ascii.FF : (byte) -1;
                            break;
                        case 92909918:
                            b10 = str.equals("alpha") ? Ascii.CR : (byte) -1;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            if (!Float.isNaN(this.f11617k)) {
                                dVar.setPoint(this.f11607a, this.f11617k);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.f11618l)) {
                                dVar.setPoint(this.f11607a, this.f11618l);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f11624r)) {
                                dVar.setPoint(this.f11607a, this.f11624r);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f11625s)) {
                                dVar.setPoint(this.f11607a, this.f11625s);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f11626t)) {
                                dVar.setPoint(this.f11607a, this.f11626t);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f11627u)) {
                                dVar.setPoint(this.f11607a, this.f11627u);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f11622p)) {
                                dVar.setPoint(this.f11607a, this.f11622p);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f11623q)) {
                                dVar.setPoint(this.f11607a, this.f11623q);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f11617k)) {
                                dVar.setPoint(this.f11607a, this.f11619m);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.f11618l)) {
                                dVar.setPoint(this.f11607a, this.f11620n);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f11616j)) {
                                dVar.setPoint(this.f11607a, this.f11616j);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f11615i)) {
                                dVar.setPoint(this.f11607a, this.f11615i);
                            }
                            break;
                        case 12:
                            if (!Float.isNaN(this.f11621o)) {
                                dVar.setPoint(this.f11607a, this.f11621o);
                            }
                            break;
                        case 13:
                            if (!Float.isNaN(this.f11614h)) {
                                dVar.setPoint(this.f11607a, this.f11614h);
                            }
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f11610d.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((d.b) dVar).setPoint(this.f11607a, constraintAttribute);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public e copy(e eVar) {
        super.copy(eVar);
        f fVar = (f) eVar;
        this.f11612f = fVar.f11612f;
        this.f11613g = fVar.f11613g;
        this.f11614h = fVar.f11614h;
        this.f11615i = fVar.f11615i;
        this.f11616j = fVar.f11616j;
        this.f11617k = fVar.f11617k;
        this.f11618l = fVar.f11618l;
        this.f11619m = fVar.f11619m;
        this.f11620n = fVar.f11620n;
        this.f11621o = fVar.f11621o;
        this.f11622p = fVar.f11622p;
        this.f11623q = fVar.f11623q;
        this.f11624r = fVar.f11624r;
        this.f11625s = fVar.f11625s;
        this.f11626t = fVar.f11626t;
        this.f11627u = fVar.f11627u;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f11614h)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f11615i)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f11616j)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f11617k)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f11618l)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f11619m)) {
            hashSet.add(e.PIVOT_X);
        }
        if (!Float.isNaN(this.f11620n)) {
            hashSet.add(e.PIVOT_Y);
        }
        if (!Float.isNaN(this.f11624r)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f11625s)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f11626t)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f11621o)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f11622p)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f11623q)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f11627u)) {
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
        a.read(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyAttribute));
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void setInterpolation(HashMap<String, Integer> map) {
        if (this.f11612f == -1) {
            return;
        }
        if (!Float.isNaN(this.f11614h)) {
            map.put("alpha", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11615i)) {
            map.put("elevation", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11616j)) {
            map.put("rotation", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11617k)) {
            map.put("rotationX", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11618l)) {
            map.put("rotationY", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11619m)) {
            map.put(e.PIVOT_X, Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11620n)) {
            map.put(e.PIVOT_Y, Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11624r)) {
            map.put("translationX", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11625s)) {
            map.put("translationY", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11626t)) {
            map.put("translationZ", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11621o)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11622p)) {
            map.put("scaleX", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11623q)) {
            map.put("scaleY", Integer.valueOf(this.f11612f));
        }
        if (!Float.isNaN(this.f11627u)) {
            map.put("progress", Integer.valueOf(this.f11612f));
        }
        if (this.f11610d.size() > 0) {
            Iterator it = this.f11610d.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f11612f));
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
            case -760884510:
                if (str.equals(e.PIVOT_X)) {
                    b10 = 9;
                }
                break;
            case -760884509:
                if (str.equals(e.PIVOT_Y)) {
                    b10 = 10;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = Ascii.VT;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = Ascii.FF;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = Ascii.CR;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = Ascii.SO;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    b10 = Ascii.SI;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b10 = 16;
                }
                break;
        }
        switch (b10) {
            case 0:
                this.f11627u = c(obj);
                break;
            case 1:
                this.f11611e = obj.toString();
                break;
            case 2:
                this.f11617k = c(obj);
                break;
            case 3:
                this.f11618l = c(obj);
                break;
            case 4:
                this.f11624r = c(obj);
                break;
            case 5:
                this.f11625s = c(obj);
                break;
            case 6:
                this.f11626t = c(obj);
                break;
            case 7:
                this.f11622p = c(obj);
                break;
            case 8:
                this.f11623q = c(obj);
                break;
            case 9:
                this.f11619m = c(obj);
                break;
            case 10:
                this.f11620n = c(obj);
                break;
            case 11:
                this.f11616j = c(obj);
                break;
            case 12:
                this.f11615i = c(obj);
                break;
            case 13:
                this.f11621o = c(obj);
                break;
            case 14:
                this.f11614h = c(obj);
                break;
            case 15:
                this.f11612f = d(obj);
                break;
            case 16:
                this.f11613g = b(obj);
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.e
    /* JADX INFO: renamed from: clone */
    public e mo3802clone() {
        return new f().copy(this);
    }
}
