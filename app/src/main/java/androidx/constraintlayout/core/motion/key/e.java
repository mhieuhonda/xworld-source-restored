package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.b0;
import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.u;
import androidx.constraintlayout.core.motion.utils.y;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class e extends a {
    public static final int KEY_TYPE = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11017d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11018e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11019f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11020g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11021h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11022i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11023j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11024k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11025l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11026m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11027n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11028o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11029p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11030q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f11031r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11032s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f11033t = 0.0f;

    public e() {
        this.mType = 3;
        this.mCustom = new HashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void addTimeValues(HashMap<String, u> map) {
        for (String str : map.keySet()) {
            u uVar = map.get(str);
            if (uVar != null) {
                byte b10 = 7;
                if (!str.startsWith("CUSTOM")) {
                    switch (str.hashCode()) {
                        case -1249320806:
                            b10 = str.equals("rotationX") ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            b10 = str.equals("rotationY") ? (byte) 1 : (byte) -1;
                            break;
                        case -1249320804:
                            b10 = str.equals("rotationZ") ? (byte) 2 : (byte) -1;
                            break;
                        case -1225497657:
                            b10 = str.equals("translationX") ? (byte) 3 : (byte) -1;
                            break;
                        case -1225497656:
                            b10 = str.equals("translationY") ? (byte) 4 : (byte) -1;
                            break;
                        case -1225497655:
                            b10 = str.equals("translationZ") ? (byte) 5 : (byte) -1;
                            break;
                        case -1001078227:
                            b10 = str.equals("progress") ? (byte) 6 : (byte) -1;
                            break;
                        case -908189618:
                            if (!str.equals("scaleX")) {
                                b10 = -1;
                            }
                            break;
                        case -908189617:
                            b10 = str.equals("scaleY") ? (byte) 8 : (byte) -1;
                            break;
                        case -4379043:
                            b10 = str.equals("elevation") ? (byte) 9 : (byte) -1;
                            break;
                        case 92909918:
                            b10 = str.equals("alpha") ? (byte) 10 : (byte) -1;
                            break;
                        case 803192288:
                            b10 = str.equals("pathRotate") ? Ascii.VT : (byte) -1;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            if (!Float.isNaN(this.f11021h)) {
                                uVar.setPoint(this.mFramePosition, this.f11021h, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.f11022i)) {
                                uVar.setPoint(this.mFramePosition, this.f11022i, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f11020g)) {
                                uVar.setPoint(this.mFramePosition, this.f11020g, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f11026m)) {
                                uVar.setPoint(this.mFramePosition, this.f11026m, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f11027n)) {
                                uVar.setPoint(this.mFramePosition, this.f11027n, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f11028o)) {
                                uVar.setPoint(this.mFramePosition, this.f11028o, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f11029p)) {
                                uVar.setPoint(this.mFramePosition, this.f11029p, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f11024k)) {
                                uVar.setPoint(this.mFramePosition, this.f11024k, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f11025l)) {
                                uVar.setPoint(this.mFramePosition, this.f11025l, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.f11028o)) {
                                uVar.setPoint(this.mFramePosition, this.f11028o, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f11018e)) {
                                uVar.setPoint(this.mFramePosition, this.f11018e, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f11023j)) {
                                uVar.setPoint(this.mFramePosition, this.f11023j, this.f11032s, this.f11030q, this.f11033t);
                            }
                            break;
                        default:
                            b0.loge("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    r4.a aVar = this.mCustom.get(str.substring(7));
                    if (aVar != null) {
                        ((u.a) uVar).setPoint(this.mFramePosition, aVar, this.f11032s, this.f11030q, this.f11033t);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void addValues(HashMap<String, p> map) {
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f11018e)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f11019f)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f11020g)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f11021h)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f11022i)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f11024k)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f11025l)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f11023j)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f11026m)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f11027n)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f11028o)) {
            hashSet.add("translationZ");
        }
        if (this.mCustom.size() > 0) {
            Iterator<String> it = this.mCustom.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public int getId(String str) {
        return y.a(str);
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, int i11) {
        if (i10 == 100) {
            this.mFramePosition = i11;
            return true;
        }
        if (i10 != 421) {
            return super.setValue(i10, i11);
        }
        this.f11030q = i11;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    /* JADX INFO: renamed from: clone */
    public a mo3801clone() {
        return new e().copy((a) this);
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public e copy(a aVar) {
        super.copy(aVar);
        e eVar = (e) aVar;
        this.f11016c = eVar.f11016c;
        this.f11017d = eVar.f11017d;
        this.f11030q = eVar.f11030q;
        this.f11032s = eVar.f11032s;
        this.f11033t = eVar.f11033t;
        this.f11029p = eVar.f11029p;
        this.f11018e = eVar.f11018e;
        this.f11019f = eVar.f11019f;
        this.f11020g = eVar.f11020g;
        this.f11023j = eVar.f11023j;
        this.f11021h = eVar.f11021h;
        this.f11022i = eVar.f11022i;
        this.f11024k = eVar.f11024k;
        this.f11025l = eVar.f11025l;
        this.f11026m = eVar.f11026m;
        this.f11027n = eVar.f11027n;
        this.f11028o = eVar.f11028o;
        return this;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, float f10) {
        if (i10 == 315) {
            this.f11029p = a(Float.valueOf(f10));
            return true;
        }
        if (i10 == 401) {
            this.f11017d = b(Float.valueOf(f10));
            return true;
        }
        if (i10 == 403) {
            this.f11018e = f10;
            return true;
        }
        if (i10 == 416) {
            this.f11023j = a(Float.valueOf(f10));
            return true;
        }
        if (i10 == 423) {
            this.f11032s = a(Float.valueOf(f10));
            return true;
        }
        if (i10 != 424) {
            switch (i10) {
                case 304:
                    this.f11026m = a(Float.valueOf(f10));
                    return true;
                case 305:
                    this.f11027n = a(Float.valueOf(f10));
                    return true;
                case 306:
                    this.f11028o = a(Float.valueOf(f10));
                    return true;
                case 307:
                    this.f11019f = a(Float.valueOf(f10));
                    return true;
                case 308:
                    this.f11021h = a(Float.valueOf(f10));
                    return true;
                case 309:
                    this.f11022i = a(Float.valueOf(f10));
                    return true;
                case 310:
                    this.f11020g = a(Float.valueOf(f10));
                    return true;
                case 311:
                    this.f11024k = a(Float.valueOf(f10));
                    return true;
                case 312:
                    this.f11025l = a(Float.valueOf(f10));
                    return true;
                default:
                    return super.setValue(i10, f10);
            }
        }
        this.f11033t = a(Float.valueOf(f10));
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, String str) {
        if (i10 == 420) {
            this.f11016c = str;
            return true;
        }
        if (i10 != 421) {
            return super.setValue(i10, str);
        }
        this.f11030q = 7;
        this.f11031r = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, boolean z10) {
        return super.setValue(i10, z10);
    }
}
