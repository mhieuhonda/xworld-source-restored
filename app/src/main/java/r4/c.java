package r4;

import androidx.constraintlayout.core.motion.utils.b0;
import androidx.constraintlayout.core.motion.utils.n;
import androidx.constraintlayout.core.motion.utils.p;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class c implements Comparable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static String[] f45003B = {"position", "x", "y", "width", "height", "pathRotate"};
    public static final boolean DEBUG = false;
    public static final String TAG = "MotionPaths";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45006c;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f45019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f45020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f45021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f45022s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f45023t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f45004a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45005b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f45007d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f45008e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f45009f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f45010g = 0.0f;
    public float rotationY = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f45011h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f45012i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f45013j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f45014k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f45015l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f45016m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f45017n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f45018o = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f45024u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f45025v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f45026w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public LinkedHashMap f45027x = new LinkedHashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f45028y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public double[] f45029z = new double[18];
    public double[] A = new double[18];

    public final boolean a(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void addValues(HashMap<String, p> map, int i10) {
        for (String str : map.keySet()) {
            p pVar = map.get(str);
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
                case -1001078227:
                    if (str.equals("progress")) {
                        b10 = 6;
                    }
                    break;
                case -987906986:
                    if (str.equals("pivotX")) {
                        b10 = 7;
                    }
                    break;
                case -987906985:
                    if (str.equals("pivotY")) {
                        b10 = 8;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b10 = 9;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b10 = 10;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b10 = Ascii.VT;
                    }
                    break;
                case 803192288:
                    if (str.equals("pathRotate")) {
                        b10 = Ascii.FF;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    pVar.setPoint(i10, Float.isNaN(this.f45010g) ? 0.0f : this.f45010g);
                    break;
                case 1:
                    pVar.setPoint(i10, Float.isNaN(this.rotationY) ? 0.0f : this.rotationY);
                    break;
                case 2:
                    pVar.setPoint(i10, Float.isNaN(this.f45009f) ? 0.0f : this.f45009f);
                    break;
                case 3:
                    pVar.setPoint(i10, Float.isNaN(this.f45015l) ? 0.0f : this.f45015l);
                    break;
                case 4:
                    pVar.setPoint(i10, Float.isNaN(this.f45016m) ? 0.0f : this.f45016m);
                    break;
                case 5:
                    pVar.setPoint(i10, Float.isNaN(this.f45017n) ? 0.0f : this.f45017n);
                    break;
                case 6:
                    pVar.setPoint(i10, Float.isNaN(this.f45025v) ? 0.0f : this.f45025v);
                    break;
                case 7:
                    pVar.setPoint(i10, Float.isNaN(this.f45013j) ? 0.0f : this.f45013j);
                    break;
                case 8:
                    pVar.setPoint(i10, Float.isNaN(this.f45014k) ? 0.0f : this.f45014k);
                    break;
                case 9:
                    pVar.setPoint(i10, Float.isNaN(this.f45011h) ? 1.0f : this.f45011h);
                    break;
                case 10:
                    pVar.setPoint(i10, Float.isNaN(this.f45012i) ? 1.0f : this.f45012i);
                    break;
                case 11:
                    pVar.setPoint(i10, Float.isNaN(this.f45004a) ? 1.0f : this.f45004a);
                    break;
                case 12:
                    pVar.setPoint(i10, Float.isNaN(this.f45024u) ? 0.0f : this.f45024u);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f45027x.containsKey(str2)) {
                            a aVar = (a) this.f45027x.get(str2);
                            if (pVar instanceof p.c) {
                                ((p.c) pVar).setPoint(i10, aVar);
                            } else {
                                b0.loge("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i10 + ", value" + aVar.getValueToInterpolate() + pVar);
                            }
                        }
                    } else {
                        b0.loge("MotionPaths", "UNKNOWN spline " + str);
                    }
                    break;
            }
        }
    }

    public void applyParameters(e eVar) {
        this.f45006c = eVar.getVisibility();
        this.f45004a = eVar.getVisibility() != 4 ? 0.0f : eVar.getAlpha();
        this.f45007d = false;
        this.f45009f = eVar.getRotationZ();
        this.f45010g = eVar.getRotationX();
        this.rotationY = eVar.getRotationY();
        this.f45011h = eVar.getScaleX();
        this.f45012i = eVar.getScaleY();
        this.f45013j = eVar.getPivotX();
        this.f45014k = eVar.getPivotY();
        this.f45015l = eVar.getTranslationX();
        this.f45016m = eVar.getTranslationY();
        this.f45017n = eVar.getTranslationZ();
        for (String str : eVar.getCustomAttributeNames()) {
            a customAttribute = eVar.getCustomAttribute(str);
            if (customAttribute != null && customAttribute.isContinuous()) {
                this.f45027x.put(str, customAttribute);
            }
        }
    }

    public void b(c cVar, HashSet hashSet) {
        if (a(this.f45004a, cVar.f45004a)) {
            hashSet.add("alpha");
        }
        if (a(this.f45008e, cVar.f45008e)) {
            hashSet.add("translationZ");
        }
        int i10 = this.f45006c;
        int i11 = cVar.f45006c;
        if (i10 != i11 && this.f45005b == 0 && (i10 == 4 || i11 == 4)) {
            hashSet.add("alpha");
        }
        if (a(this.f45009f, cVar.f45009f)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f45024u) || !Float.isNaN(cVar.f45024u)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f45025v) || !Float.isNaN(cVar.f45025v)) {
            hashSet.add("progress");
        }
        if (a(this.f45010g, cVar.f45010g)) {
            hashSet.add("rotationX");
        }
        if (a(this.rotationY, cVar.rotationY)) {
            hashSet.add("rotationY");
        }
        if (a(this.f45013j, cVar.f45013j)) {
            hashSet.add("pivotX");
        }
        if (a(this.f45014k, cVar.f45014k)) {
            hashSet.add("pivotY");
        }
        if (a(this.f45011h, cVar.f45011h)) {
            hashSet.add("scaleX");
        }
        if (a(this.f45012i, cVar.f45012i)) {
            hashSet.add("scaleY");
        }
        if (a(this.f45015l, cVar.f45015l)) {
            hashSet.add("translationX");
        }
        if (a(this.f45016m, cVar.f45016m)) {
            hashSet.add("translationY");
        }
        if (a(this.f45017n, cVar.f45017n)) {
            hashSet.add("translationZ");
        }
        if (a(this.f45008e, cVar.f45008e)) {
            hashSet.add("elevation");
        }
    }

    public void c(float f10, float f11, float f12, float f13) {
        this.f45020q = f10;
        this.f45021r = f11;
        this.f45022s = f12;
        this.f45023t = f13;
    }

    public void setState(e eVar) {
        c(eVar.getX(), eVar.getY(), eVar.getWidth(), eVar.getHeight());
        applyParameters(eVar);
    }

    @Override // java.lang.Comparable
    public int compareTo(c cVar) {
        return Float.compare(this.f45019p, cVar.f45019p);
    }

    public void setState(n nVar, e eVar, int i10, float f10) {
        c(nVar.left, nVar.top, nVar.width(), nVar.height());
        applyParameters(eVar);
        this.f45013j = Float.NaN;
        this.f45014k = Float.NaN;
        if (i10 == 1) {
            this.f45009f = f10 - 90.0f;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f45009f = f10 + 90.0f;
        }
    }
}
