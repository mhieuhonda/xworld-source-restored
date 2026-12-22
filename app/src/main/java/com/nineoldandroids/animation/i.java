package com.nineoldandroids.animation;

import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends m {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Map f19647H;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Object f19648E;
    public String F;
    public d8.c G;

    static {
        HashMap map = new HashMap();
        f19647H = map;
        map.put("alpha", j.f19649a);
        map.put("pivotX", j.f19650b);
        map.put("pivotY", j.f19651c);
        map.put("translationX", j.f19652d);
        map.put("translationY", j.f19653e);
        map.put("rotation", j.f19654f);
        map.put("rotationX", j.f19655g);
        map.put("rotationY", j.f19656h);
        map.put("scaleX", j.f19657i);
        map.put("scaleY", j.f19658j);
        map.put("scrollX", j.f19659k);
        map.put("scrollY", j.f19660l);
        map.put("x", j.f19661m);
        map.put("y", j.f19662n);
    }

    public i() {
    }

    public static i ofFloat(Object obj, String str, float... fArr) {
        i iVar = new i(obj, str);
        iVar.setFloatValues(fArr);
        return iVar;
    }

    public static i ofInt(Object obj, String str, int... iArr) {
        i iVar = new i(obj, str);
        iVar.setIntValues(iArr);
        return iVar;
    }

    public static i ofObject(Object obj, String str, l lVar, Object... objArr) {
        i iVar = new i(obj, str);
        iVar.setObjectValues(objArr);
        iVar.setEvaluator(lVar);
        return iVar;
    }

    public static i ofPropertyValuesHolder(Object obj, k... kVarArr) {
        i iVar = new i();
        iVar.f19648E = obj;
        iVar.setValues(kVarArr);
        return iVar;
    }

    public String getPropertyName() {
        return this.F;
    }

    public Object getTarget() {
        return this.f19648E;
    }

    @Override // com.nineoldandroids.animation.m
    public void l(float f10) {
        super.l(f10);
        int length = this.f19710s.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f19710s[i10].f(this.f19648E);
        }
    }

    @Override // com.nineoldandroids.animation.m
    public void p() {
        if (this.f19703l) {
            return;
        }
        if (this.G == null && e8.a.NEEDS_PROXY && (this.f19648E instanceof View)) {
            Map map = f19647H;
            if (map.containsKey(this.F)) {
                setProperty((d8.c) map.get(this.F));
            }
        }
        int length = this.f19710s.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f19710s[i10].j(this.f19648E);
        }
        super.p();
    }

    @Override // com.nineoldandroids.animation.m
    public void setFloatValues(float... fArr) {
        k[] kVarArr = this.f19710s;
        if (kVarArr != null && kVarArr.length != 0) {
            super.setFloatValues(fArr);
            return;
        }
        d8.c cVar = this.G;
        if (cVar != null) {
            setValues(k.ofFloat(cVar, fArr));
        } else {
            setValues(k.ofFloat(this.F, fArr));
        }
    }

    @Override // com.nineoldandroids.animation.m
    public void setIntValues(int... iArr) {
        k[] kVarArr = this.f19710s;
        if (kVarArr != null && kVarArr.length != 0) {
            super.setIntValues(iArr);
            return;
        }
        d8.c cVar = this.G;
        if (cVar != null) {
            setValues(k.ofInt(cVar, iArr));
        } else {
            setValues(k.ofInt(this.F, iArr));
        }
    }

    @Override // com.nineoldandroids.animation.m
    public void setObjectValues(Object... objArr) {
        k[] kVarArr = this.f19710s;
        if (kVarArr != null && kVarArr.length != 0) {
            super.setObjectValues(objArr);
            return;
        }
        d8.c cVar = this.G;
        if (cVar != null) {
            setValues(k.ofObject(cVar, (l) null, objArr));
        } else {
            setValues(k.ofObject(this.F, (l) null, objArr));
        }
    }

    public void setProperty(d8.c cVar) {
        k[] kVarArr = this.f19710s;
        if (kVarArr != null) {
            k kVar = kVarArr[0];
            String propertyName = kVar.getPropertyName();
            kVar.setProperty(cVar);
            this.f19711t.remove(propertyName);
            this.f19711t.put(this.F, kVar);
        }
        if (this.G != null) {
            this.F = cVar.getName();
        }
        this.G = cVar;
        this.f19703l = false;
    }

    public void setPropertyName(String str) {
        k[] kVarArr = this.f19710s;
        if (kVarArr != null) {
            k kVar = kVarArr[0];
            String propertyName = kVar.getPropertyName();
            kVar.setPropertyName(str);
            this.f19711t.remove(propertyName);
            this.f19711t.put(str, kVar);
        }
        this.F = str;
        this.f19703l = false;
    }

    @Override // com.nineoldandroids.animation.a
    public void setTarget(Object obj) {
        Object obj2 = this.f19648E;
        if (obj2 != obj) {
            this.f19648E = obj;
            if (obj2 == null || obj == null || obj2.getClass() != obj.getClass()) {
                this.f19703l = false;
            }
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void setupEndValues() {
        p();
        int length = this.f19710s.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f19710s[i10].g(this.f19648E);
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void setupStartValues() {
        p();
        int length = this.f19710s.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f19710s[i10].l(this.f19648E);
        }
    }

    @Override // com.nineoldandroids.animation.m, com.nineoldandroids.animation.a
    public void start() {
        super.start();
    }

    @Override // com.nineoldandroids.animation.m
    public String toString() {
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + this.f19648E;
        if (this.f19710s != null) {
            for (int i10 = 0; i10 < this.f19710s.length; i10++) {
                str = str + "\n    " + this.f19710s[i10].toString();
            }
        }
        return str;
    }

    public i(Object obj, String str) {
        this.f19648E = obj;
        setPropertyName(str);
    }

    public static <T> i ofFloat(T t10, d8.c cVar, float... fArr) {
        i iVar = new i(t10, cVar);
        iVar.setFloatValues(fArr);
        return iVar;
    }

    public static <T> i ofInt(T t10, d8.c cVar, int... iArr) {
        i iVar = new i(t10, cVar);
        iVar.setIntValues(iArr);
        return iVar;
    }

    @Override // com.nineoldandroids.animation.m, com.nineoldandroids.animation.a
    public i setDuration(long j10) {
        super.setDuration(j10);
        return this;
    }

    public static <T, V> i ofObject(T t10, d8.c cVar, l lVar, V... vArr) {
        i iVar = new i(t10, cVar);
        iVar.setObjectValues(vArr);
        iVar.setEvaluator(lVar);
        return iVar;
    }

    @Override // com.nineoldandroids.animation.m, com.nineoldandroids.animation.a
    /* JADX INFO: renamed from: clone */
    public i mo4218clone() {
        return (i) super.mo4218clone();
    }

    public i(Object obj, d8.c cVar) {
        this.f19648E = obj;
        setProperty(cVar);
    }
}
