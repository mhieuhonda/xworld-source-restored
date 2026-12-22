package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.b;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Comparable {
    public static String[] C = {"position", "x", "y", "width", "height", "pathRotate"};
    public static final boolean DEBUG = false;
    public static final String TAG = "MotionPaths";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11710c;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.d f11722o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11724q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11725r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11726s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f11727t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f11728u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11708a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11709b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11711d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11712e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11713f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11714g = 0.0f;
    public float rotationY = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11715h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11716i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11717j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11718k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11719l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11720m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11721n = 0.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11723p = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f11729v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f11730w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11731x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public LinkedHashMap f11732y = new LinkedHashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f11733z = 0;
    public double[] A = new double[18];

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public double[] f11707B = new double[18];

    public final boolean a(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void addValues(HashMap<String, androidx.constraintlayout.motion.utils.d> map, int i10) {
        for (String str : map.keySet()) {
            androidx.constraintlayout.motion.utils.d dVar = map.get(str);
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
                case -1225497657:
                    if (str.equals("translationX")) {
                        b10 = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b10 = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b10 = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        b10 = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b10 = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b10 = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals(e.PIVOT_X)) {
                        b10 = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals(e.PIVOT_Y)) {
                        b10 = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        b10 = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        b10 = Ascii.VT;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        b10 = Ascii.FF;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b10 = Ascii.CR;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    dVar.setPoint(i10, Float.isNaN(this.f11714g) ? 0.0f : this.f11714g);
                    break;
                case 1:
                    dVar.setPoint(i10, Float.isNaN(this.rotationY) ? 0.0f : this.rotationY);
                    break;
                case 2:
                    dVar.setPoint(i10, Float.isNaN(this.f11719l) ? 0.0f : this.f11719l);
                    break;
                case 3:
                    dVar.setPoint(i10, Float.isNaN(this.f11720m) ? 0.0f : this.f11720m);
                    break;
                case 4:
                    dVar.setPoint(i10, Float.isNaN(this.f11721n) ? 0.0f : this.f11721n);
                    break;
                case 5:
                    dVar.setPoint(i10, Float.isNaN(this.f11730w) ? 0.0f : this.f11730w);
                    break;
                case 6:
                    dVar.setPoint(i10, Float.isNaN(this.f11715h) ? 1.0f : this.f11715h);
                    break;
                case 7:
                    dVar.setPoint(i10, Float.isNaN(this.f11716i) ? 1.0f : this.f11716i);
                    break;
                case 8:
                    dVar.setPoint(i10, Float.isNaN(this.f11717j) ? 0.0f : this.f11717j);
                    break;
                case 9:
                    dVar.setPoint(i10, Float.isNaN(this.f11718k) ? 0.0f : this.f11718k);
                    break;
                case 10:
                    dVar.setPoint(i10, Float.isNaN(this.f11713f) ? 0.0f : this.f11713f);
                    break;
                case 11:
                    dVar.setPoint(i10, Float.isNaN(this.f11712e) ? 0.0f : this.f11712e);
                    break;
                case 12:
                    dVar.setPoint(i10, Float.isNaN(this.f11729v) ? 0.0f : this.f11729v);
                    break;
                case 13:
                    dVar.setPoint(i10, Float.isNaN(this.f11708a) ? 1.0f : this.f11708a);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f11732y.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f11732y.get(str2);
                            if (dVar instanceof d.b) {
                                ((d.b) dVar).setPoint(i10, constraintAttribute);
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i10 + ", value" + constraintAttribute.getValueToInterpolate() + dVar);
                            }
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                    }
                    break;
            }
        }
    }

    public void applyParameters(View view) {
        this.f11710c = view.getVisibility();
        this.f11708a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f11711d = false;
        this.f11712e = view.getElevation();
        this.f11713f = view.getRotation();
        this.f11714g = view.getRotationX();
        this.rotationY = view.getRotationY();
        this.f11715h = view.getScaleX();
        this.f11716i = view.getScaleY();
        this.f11717j = view.getPivotX();
        this.f11718k = view.getPivotY();
        this.f11719l = view.getTranslationX();
        this.f11720m = view.getTranslationY();
        this.f11721n = view.getTranslationZ();
    }

    public void b(m mVar, HashSet hashSet) {
        if (a(this.f11708a, mVar.f11708a)) {
            hashSet.add("alpha");
        }
        if (a(this.f11712e, mVar.f11712e)) {
            hashSet.add("elevation");
        }
        int i10 = this.f11710c;
        int i11 = mVar.f11710c;
        if (i10 != i11 && this.f11709b == 0 && (i10 == 0 || i11 == 0)) {
            hashSet.add("alpha");
        }
        if (a(this.f11713f, mVar.f11713f)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f11729v) || !Float.isNaN(mVar.f11729v)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f11730w) || !Float.isNaN(mVar.f11730w)) {
            hashSet.add("progress");
        }
        if (a(this.f11714g, mVar.f11714g)) {
            hashSet.add("rotationX");
        }
        if (a(this.rotationY, mVar.rotationY)) {
            hashSet.add("rotationY");
        }
        if (a(this.f11717j, mVar.f11717j)) {
            hashSet.add(e.PIVOT_X);
        }
        if (a(this.f11718k, mVar.f11718k)) {
            hashSet.add(e.PIVOT_Y);
        }
        if (a(this.f11715h, mVar.f11715h)) {
            hashSet.add("scaleX");
        }
        if (a(this.f11716i, mVar.f11716i)) {
            hashSet.add("scaleY");
        }
        if (a(this.f11719l, mVar.f11719l)) {
            hashSet.add("translationX");
        }
        if (a(this.f11720m, mVar.f11720m)) {
            hashSet.add("translationY");
        }
        if (a(this.f11721n, mVar.f11721n)) {
            hashSet.add("translationZ");
        }
    }

    public void c(float f10, float f11, float f12, float f13) {
        this.f11725r = f10;
        this.f11726s = f11;
        this.f11727t = f12;
        this.f11728u = f13;
    }

    public void setState(View view) {
        c(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        applyParameters(view);
    }

    @Override // java.lang.Comparable
    public int compareTo(m mVar) {
        return Float.compare(this.f11724q, mVar.f11724q);
    }

    public void setState(Rect rect, View view, int i10, float f10) {
        c(rect.left, rect.top, rect.width(), rect.height());
        applyParameters(view);
        this.f11717j = Float.NaN;
        this.f11718k = Float.NaN;
        if (i10 == 1) {
            this.f11713f = f10 - 90.0f;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f11713f = f10 + 90.0f;
        }
    }

    public void setState(Rect rect, androidx.constraintlayout.widget.b bVar, int i10, int i11) {
        c(rect.left, rect.top, rect.width(), rect.height());
        applyParameters(bVar.getParameters(i11));
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            float f10 = this.f11713f + 90.0f;
            this.f11713f = f10;
            if (f10 > 180.0f) {
                this.f11713f = f10 - 360.0f;
                return;
            }
            return;
        }
        this.f11713f -= 90.0f;
    }

    public void applyParameters(b.a aVar) {
        b.d dVar = aVar.propertySet;
        int i10 = dVar.mVisibilityMode;
        this.f11709b = i10;
        int i11 = dVar.visibility;
        this.f11710c = i11;
        this.f11708a = (i11 == 0 || i10 != 0) ? dVar.alpha : 0.0f;
        b.e eVar = aVar.transform;
        this.f11711d = eVar.applyElevation;
        this.f11712e = eVar.elevation;
        this.f11713f = eVar.rotation;
        this.f11714g = eVar.rotationX;
        this.rotationY = eVar.rotationY;
        this.f11715h = eVar.scaleX;
        this.f11716i = eVar.scaleY;
        this.f11717j = eVar.transformPivotX;
        this.f11718k = eVar.transformPivotY;
        this.f11719l = eVar.translationX;
        this.f11720m = eVar.translationY;
        this.f11721n = eVar.translationZ;
        this.f11722o = androidx.constraintlayout.core.motion.utils.d.getInterpolator(aVar.motion.mTransitionEasing);
        b.c cVar = aVar.motion;
        this.f11729v = cVar.mPathRotate;
        this.f11723p = cVar.mDrawPath;
        this.f11731x = cVar.mAnimateRelativeTo;
        this.f11730w = aVar.propertySet.mProgress;
        for (String str : aVar.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.mCustomConstraints.get(str);
            if (constraintAttribute.isContinuous()) {
                this.f11732y.put(str, constraintAttribute);
            }
        }
    }
}
