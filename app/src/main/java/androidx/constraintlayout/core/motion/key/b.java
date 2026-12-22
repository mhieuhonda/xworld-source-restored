package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.w;
import androidx.constraintlayout.core.motion.utils.x;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class b extends a {
    public static final int KEY_TYPE = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10979d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10980e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10981f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10982g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10983h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10984i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10985j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10986k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10987l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10988m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10989n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10990o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10991p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10992q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10993r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10994s = Float.NaN;

    public b() {
        this.mType = 1;
        this.mCustom = new HashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.core.motion.key.a
    public void addValues(HashMap<String, p> map) {
        for (String str : map.keySet()) {
            p pVar = map.get(str);
            if (pVar != null) {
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
                        case -987906986:
                            if (!str.equals("pivotX")) {
                                b10 = -1;
                            }
                            break;
                        case -987906985:
                            b10 = str.equals("pivotY") ? (byte) 8 : (byte) -1;
                            break;
                        case -908189618:
                            b10 = str.equals("scaleX") ? (byte) 9 : (byte) -1;
                            break;
                        case -908189617:
                            b10 = str.equals("scaleY") ? (byte) 10 : (byte) -1;
                            break;
                        case -4379043:
                            b10 = str.equals("elevation") ? Ascii.VT : (byte) -1;
                            break;
                        case 92909918:
                            b10 = str.equals("alpha") ? Ascii.FF : (byte) -1;
                            break;
                        case 803192288:
                            b10 = str.equals("pathRotate") ? Ascii.CR : (byte) -1;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            if (!Float.isNaN(this.f10984i)) {
                                pVar.setPoint(this.mFramePosition, this.f10984i);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.f10985j)) {
                                pVar.setPoint(this.mFramePosition, this.f10985j);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f10983h)) {
                                pVar.setPoint(this.mFramePosition, this.f10983h);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f10991p)) {
                                pVar.setPoint(this.mFramePosition, this.f10991p);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f10992q)) {
                                pVar.setPoint(this.mFramePosition, this.f10992q);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f10993r)) {
                                pVar.setPoint(this.mFramePosition, this.f10993r);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f10994s)) {
                                pVar.setPoint(this.mFramePosition, this.f10994s);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f10984i)) {
                                pVar.setPoint(this.mFramePosition, this.f10986k);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f10985j)) {
                                pVar.setPoint(this.mFramePosition, this.f10987l);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.f10989n)) {
                                pVar.setPoint(this.mFramePosition, this.f10989n);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f10990o)) {
                                pVar.setPoint(this.mFramePosition, this.f10990o);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f10982g)) {
                                pVar.setPoint(this.mFramePosition, this.f10982g);
                            }
                            break;
                        case 12:
                            if (!Float.isNaN(this.f10981f)) {
                                pVar.setPoint(this.mFramePosition, this.f10981f);
                            }
                            break;
                        case 13:
                            if (!Float.isNaN(this.f10988m)) {
                                pVar.setPoint(this.mFramePosition, this.f10988m);
                            }
                            break;
                        default:
                            System.err.println("not supported by KeyAttributes " + str);
                            break;
                    }
                } else {
                    r4.a aVar = this.mCustom.get(str.substring(7));
                    if (aVar != null) {
                        ((p.c) pVar).setPoint(this.mFramePosition, aVar);
                    }
                }
            }
        }
    }

    public final float c(int i10) {
        if (i10 == 100) {
            return this.mFramePosition;
        }
        switch (i10) {
            case 303:
                return this.f10981f;
            case 304:
                return this.f10991p;
            case 305:
                return this.f10992q;
            case 306:
                return this.f10993r;
            case 307:
                return this.f10982g;
            case 308:
                return this.f10984i;
            case 309:
                return this.f10985j;
            case 310:
                return this.f10983h;
            case 311:
                return this.f10989n;
            case 312:
                return this.f10990o;
            case 313:
                return this.f10986k;
            case 314:
                return this.f10987l;
            case 315:
                return this.f10994s;
            case x.a.TYPE_PATH_ROTATE /* 316 */:
                return this.f10988m;
            default:
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    /* JADX INFO: renamed from: clone */
    public a mo3801clone() {
        return null;
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f10981f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f10982g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f10983h)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f10984i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f10985j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f10986k)) {
            hashSet.add("pivotX");
        }
        if (!Float.isNaN(this.f10987l)) {
            hashSet.add("pivotY");
        }
        if (!Float.isNaN(this.f10991p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f10992q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f10993r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f10988m)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f10989n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f10990o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f10994s)) {
            hashSet.add("progress");
        }
        if (this.mCustom.size() > 0) {
            Iterator<String> it = this.mCustom.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    public int getCurveFit() {
        return this.f10979d;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public int getId(String str) {
        return w.a(str);
    }

    public void printAttributes() {
        HashSet<String> hashSet = new HashSet<>();
        getAttributeNames(hashSet);
        System.out.println(" ------------- " + this.mFramePosition + " -------------");
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            int iA = w.a(strArr[i10]);
            System.out.println(strArr[i10] + ":" + c(iA));
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a
    public void setInterpolation(HashMap<String, Integer> map) {
        if (!Float.isNaN(this.f10981f)) {
            map.put("alpha", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10982g)) {
            map.put("elevation", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10983h)) {
            map.put("rotationZ", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10984i)) {
            map.put("rotationX", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10985j)) {
            map.put("rotationY", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10986k)) {
            map.put("pivotX", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10987l)) {
            map.put("pivotY", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10991p)) {
            map.put("translationX", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10992q)) {
            map.put("translationY", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10993r)) {
            map.put("translationZ", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10988m)) {
            map.put("pathRotate", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10989n)) {
            map.put("scaleX", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10990o)) {
            map.put("scaleY", Integer.valueOf(this.f10979d));
        }
        if (!Float.isNaN(this.f10994s)) {
            map.put("progress", Integer.valueOf(this.f10979d));
        }
        if (this.mCustom.size() > 0) {
            Iterator<String> it = this.mCustom.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f10979d));
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, int i11) {
        if (i10 == 100) {
            this.mFramePosition = i11;
            return true;
        }
        if (i10 == 301) {
            this.f10979d = i11;
            return true;
        }
        if (i10 == 302) {
            this.f10980e = i11;
            return true;
        }
        if (setValue(i10, i11)) {
            return true;
        }
        return super.setValue(i10, i11);
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, float f10) {
        if (i10 != 100) {
            switch (i10) {
                case 303:
                    this.f10981f = f10;
                    return true;
                case 304:
                    this.f10991p = f10;
                    return true;
                case 305:
                    this.f10992q = f10;
                    return true;
                case 306:
                    this.f10993r = f10;
                    return true;
                case 307:
                    this.f10982g = f10;
                    return true;
                case 308:
                    this.f10984i = f10;
                    return true;
                case 309:
                    this.f10985j = f10;
                    return true;
                case 310:
                    this.f10983h = f10;
                    return true;
                case 311:
                    this.f10989n = f10;
                    return true;
                case 312:
                    this.f10990o = f10;
                    return true;
                case 313:
                    this.f10986k = f10;
                    return true;
                case 314:
                    this.f10987l = f10;
                    return true;
                case 315:
                    this.f10994s = f10;
                    return true;
                case x.a.TYPE_PATH_ROTATE /* 316 */:
                    this.f10988m = f10;
                    return true;
                default:
                    return super.setValue(i10, f10);
            }
        }
        this.f10988m = f10;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.a, androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, String str) {
        if (i10 == 101) {
            this.f10977b = str;
            return true;
        }
        if (i10 != 317) {
            return super.setValue(i10, str);
        }
        this.f10978c = str;
        return true;
    }
}
