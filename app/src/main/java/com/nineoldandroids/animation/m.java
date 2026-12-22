package com.nineoldandroids.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.nineoldandroids.animation.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class m extends com.nineoldandroids.animation.a {
    public static final int INFINITE = -1;
    public static final int RESTART = 1;
    public static final int REVERSE = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f19693b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f19699h;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public k[] f19710s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public HashMap f19711t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static ThreadLocal f19687u = new ThreadLocal();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ThreadLocal f19688v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ThreadLocal f19689w = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final ThreadLocal f19690x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final ThreadLocal f19691y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final ThreadLocal f19692z = new e();
    public static final Interpolator A = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final l f19685B = new com.nineoldandroids.animation.e();
    public static final l C = new com.nineoldandroids.animation.c();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static long f19686D = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19694c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19695d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19696e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19697f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19698g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19700i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f19701j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19702k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19703l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f19704m = 300;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f19705n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19706o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19707p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Interpolator f19708q = A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f19709r = null;

    public static class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public ArrayList<m> initialValue() {
            return new ArrayList<>();
        }
    }

    public static class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public ArrayList<m> initialValue() {
            return new ArrayList<>();
        }
    }

    public static class c extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public ArrayList<m> initialValue() {
            return new ArrayList<>();
        }
    }

    public static class d extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public ArrayList<m> initialValue() {
            return new ArrayList<>();
        }
    }

    public static class e extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public ArrayList<m> initialValue() {
            return new ArrayList<>();
        }
    }

    public static class f extends Handler {
        public f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z10;
            ArrayList arrayList = (ArrayList) m.f19688v.get();
            ArrayList arrayList2 = (ArrayList) m.f19690x.get();
            int i10 = message.what;
            if (i10 == 0) {
                ArrayList arrayList3 = (ArrayList) m.f19689w.get();
                z10 = arrayList.size() <= 0 && arrayList2.size() <= 0;
                while (arrayList3.size() > 0) {
                    ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                    arrayList3.clear();
                    int size = arrayList4.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        m mVar = (m) arrayList4.get(i11);
                        if (mVar.f19705n == 0) {
                            mVar.r();
                        } else {
                            arrayList2.add(mVar);
                        }
                    }
                }
            } else if (i10 != 1) {
                return;
            } else {
                z10 = true;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ArrayList arrayList5 = (ArrayList) m.f19692z.get();
            ArrayList arrayList6 = (ArrayList) m.f19691y.get();
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                m mVar2 = (m) arrayList2.get(i12);
                if (mVar2.n(jCurrentAnimationTimeMillis)) {
                    arrayList5.add(mVar2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i13 = 0; i13 < size3; i13++) {
                    m mVar3 = (m) arrayList5.get(i13);
                    mVar3.r();
                    mVar3.f19701j = true;
                    arrayList2.remove(mVar3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i14 = 0;
            while (i14 < size4) {
                m mVar4 = (m) arrayList.get(i14);
                if (mVar4.m(jCurrentAnimationTimeMillis)) {
                    arrayList6.add(mVar4);
                }
                if (arrayList.size() == size4) {
                    i14++;
                } else {
                    size4--;
                    arrayList6.remove(mVar4);
                }
            }
            if (arrayList6.size() > 0) {
                for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                    ((m) arrayList6.get(i15)).o();
                }
                arrayList6.clear();
            }
            if (z10) {
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                sendEmptyMessageDelayed(1, Math.max(0L, m.f19686D - (AnimationUtils.currentAnimationTimeMillis() - jCurrentAnimationTimeMillis)));
            }
        }

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    public interface g {
        void onAnimationUpdate(m mVar);
    }

    public static void clearAllAnimations() {
        ((ArrayList) f19688v.get()).clear();
        ((ArrayList) f19689w.get()).clear();
        ((ArrayList) f19690x.get()).clear();
    }

    public static int getCurrentAnimationsCount() {
        return ((ArrayList) f19688v.get()).size();
    }

    public static long getFrameDelay() {
        return f19686D;
    }

    public static m ofFloat(float... fArr) {
        m mVar = new m();
        mVar.setFloatValues(fArr);
        return mVar;
    }

    public static m ofInt(int... iArr) {
        m mVar = new m();
        mVar.setIntValues(iArr);
        return mVar;
    }

    public static m ofObject(l lVar, Object... objArr) {
        m mVar = new m();
        mVar.setObjectValues(objArr);
        mVar.setEvaluator(lVar);
        return mVar;
    }

    public static m ofPropertyValuesHolder(k... kVarArr) {
        m mVar = new m();
        mVar.setValues(kVarArr);
        return mVar;
    }

    public static void setFrameDelay(long j10) {
        f19686D = j10;
    }

    public void addUpdateListener(g gVar) {
        if (this.f19709r == null) {
            this.f19709r = new ArrayList();
        }
        this.f19709r.add(gVar);
    }

    @Override // com.nineoldandroids.animation.a
    public void cancel() {
        ArrayList arrayList;
        if (this.f19700i != 0 || ((ArrayList) f19689w.get()).contains(this) || ((ArrayList) f19690x.get()).contains(this)) {
            if (this.f19701j && (arrayList = this.f19625a) != null) {
                Iterator it = ((ArrayList) arrayList.clone()).iterator();
                while (it.hasNext()) {
                    ((a.InterfaceC0300a) it.next()).onAnimationCancel(this);
                }
            }
            o();
        }
    }

    @Override // com.nineoldandroids.animation.a
    public void end() {
        if (!((ArrayList) f19688v.get()).contains(this) && !((ArrayList) f19689w.get()).contains(this)) {
            this.f19698g = false;
            r();
        } else if (!this.f19703l) {
            p();
        }
        int i10 = this.f19706o;
        if (i10 <= 0 || (i10 & 1) != 1) {
            l(1.0f);
        } else {
            l(0.0f);
        }
        o();
    }

    public float getAnimatedFraction() {
        return this.f19697f;
    }

    public Object getAnimatedValue() {
        k[] kVarArr = this.f19710s;
        if (kVarArr == null || kVarArr.length <= 0) {
            return null;
        }
        return kVarArr[0].b();
    }

    public long getCurrentPlayTime() {
        if (!this.f19703l || this.f19700i == 0) {
            return 0L;
        }
        return AnimationUtils.currentAnimationTimeMillis() - this.f19693b;
    }

    @Override // com.nineoldandroids.animation.a
    public long getDuration() {
        return this.f19704m;
    }

    public Interpolator getInterpolator() {
        return this.f19708q;
    }

    public int getRepeatCount() {
        return this.f19706o;
    }

    public int getRepeatMode() {
        return this.f19707p;
    }

    @Override // com.nineoldandroids.animation.a
    public long getStartDelay() {
        return this.f19705n;
    }

    public k[] getValues() {
        return this.f19710s;
    }

    @Override // com.nineoldandroids.animation.a
    public boolean isRunning() {
        return this.f19700i == 1 || this.f19701j;
    }

    @Override // com.nineoldandroids.animation.a
    public boolean isStarted() {
        return this.f19702k;
    }

    public void l(float f10) {
        float interpolation = this.f19708q.getInterpolation(f10);
        this.f19697f = interpolation;
        int length = this.f19710s.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f19710s[i10].a(interpolation);
        }
        ArrayList arrayList = this.f19709r;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((g) this.f19709r.get(i11)).onAnimationUpdate(this);
            }
        }
    }

    public boolean m(long j10) {
        boolean z10 = true;
        if (this.f19700i == 0) {
            this.f19700i = 1;
            long j11 = this.f19694c;
            if (j11 < 0) {
                this.f19693b = j10;
            } else {
                this.f19693b = j10 - j11;
                this.f19694c = -1L;
            }
        }
        int i10 = this.f19700i;
        if (i10 != 1 && i10 != 2) {
            return false;
        }
        long j12 = this.f19704m;
        float fMin = j12 > 0 ? (j10 - this.f19693b) / j12 : 1.0f;
        if (fMin >= 1.0f) {
            int i11 = this.f19696e;
            int i12 = this.f19706o;
            if (i11 < i12 || i12 == -1) {
                ArrayList arrayList = this.f19625a;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        ((a.InterfaceC0300a) this.f19625a.get(i13)).onAnimationRepeat(this);
                    }
                }
                if (this.f19707p == 2) {
                    this.f19695d = !this.f19695d;
                }
                this.f19696e += (int) fMin;
                fMin %= 1.0f;
                this.f19693b += this.f19704m;
                z10 = false;
            } else {
                fMin = Math.min(fMin, 1.0f);
            }
        } else {
            z10 = false;
        }
        if (this.f19695d) {
            fMin = 1.0f - fMin;
        }
        l(fMin);
        return z10;
    }

    public final boolean n(long j10) {
        if (!this.f19698g) {
            this.f19698g = true;
            this.f19699h = j10;
            return false;
        }
        long j11 = j10 - this.f19699h;
        long j12 = this.f19705n;
        if (j11 <= j12) {
            return false;
        }
        this.f19693b = j10 - (j11 - j12);
        this.f19700i = 1;
        return true;
    }

    public final void o() {
        ArrayList arrayList;
        ((ArrayList) f19688v.get()).remove(this);
        ((ArrayList) f19689w.get()).remove(this);
        ((ArrayList) f19690x.get()).remove(this);
        this.f19700i = 0;
        if (this.f19701j && (arrayList = this.f19625a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a.InterfaceC0300a) arrayList2.get(i10)).onAnimationEnd(this);
            }
        }
        this.f19701j = false;
        this.f19702k = false;
    }

    public void p() {
        if (this.f19703l) {
            return;
        }
        int length = this.f19710s.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f19710s[i10].e();
        }
        this.f19703l = true;
    }

    public final void q(boolean z10) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.f19695d = z10;
        this.f19696e = 0;
        this.f19700i = 0;
        this.f19702k = true;
        this.f19698g = false;
        ((ArrayList) f19689w.get()).add(this);
        if (this.f19705n == 0) {
            setCurrentPlayTime(getCurrentPlayTime());
            this.f19700i = 0;
            this.f19701j = true;
            ArrayList arrayList = this.f19625a;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((a.InterfaceC0300a) arrayList2.get(i10)).onAnimationStart(this);
                }
            }
        }
        f fVar = (f) f19687u.get();
        if (fVar == null) {
            fVar = new f(null);
            f19687u.set(fVar);
        }
        fVar.sendEmptyMessage(0);
    }

    public final void r() {
        ArrayList arrayList;
        p();
        ((ArrayList) f19688v.get()).add(this);
        if (this.f19705n <= 0 || (arrayList = this.f19625a) == null) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((a.InterfaceC0300a) arrayList2.get(i10)).onAnimationStart(this);
        }
    }

    public void removeAllUpdateListeners() {
        ArrayList arrayList = this.f19709r;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
        this.f19709r = null;
    }

    public void removeUpdateListener(g gVar) {
        ArrayList arrayList = this.f19709r;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(gVar);
        if (this.f19709r.size() == 0) {
            this.f19709r = null;
        }
    }

    public void reverse() {
        this.f19695d = !this.f19695d;
        if (this.f19700i != 1) {
            q(true);
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f19693b = jCurrentAnimationTimeMillis - (this.f19704m - (jCurrentAnimationTimeMillis - this.f19693b));
    }

    public void setCurrentPlayTime(long j10) {
        p();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.f19700i != 1) {
            this.f19694c = j10;
            this.f19700i = 2;
        }
        this.f19693b = jCurrentAnimationTimeMillis - j10;
        m(jCurrentAnimationTimeMillis);
    }

    public void setEvaluator(l lVar) {
        k[] kVarArr;
        if (lVar == null || (kVarArr = this.f19710s) == null || kVarArr.length <= 0) {
            return;
        }
        kVarArr[0].setEvaluator(lVar);
    }

    public void setFloatValues(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        k[] kVarArr = this.f19710s;
        if (kVarArr == null || kVarArr.length == 0) {
            setValues(k.ofFloat("", fArr));
        } else {
            kVarArr[0].setFloatValues(fArr);
        }
        this.f19703l = false;
    }

    public void setIntValues(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        k[] kVarArr = this.f19710s;
        if (kVarArr == null || kVarArr.length == 0) {
            setValues(k.ofInt("", iArr));
        } else {
            kVarArr[0].setIntValues(iArr);
        }
        this.f19703l = false;
    }

    @Override // com.nineoldandroids.animation.a
    public void setInterpolator(Interpolator interpolator) {
        if (interpolator != null) {
            this.f19708q = interpolator;
        } else {
            this.f19708q = new LinearInterpolator();
        }
    }

    public void setObjectValues(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        k[] kVarArr = this.f19710s;
        if (kVarArr == null || kVarArr.length == 0) {
            setValues(k.ofObject("", (l) null, objArr));
        } else {
            kVarArr[0].setObjectValues(objArr);
        }
        this.f19703l = false;
    }

    public void setRepeatCount(int i10) {
        this.f19706o = i10;
    }

    public void setRepeatMode(int i10) {
        this.f19707p = i10;
    }

    @Override // com.nineoldandroids.animation.a
    public void setStartDelay(long j10) {
        this.f19705n = j10;
    }

    public void setValues(k... kVarArr) {
        int length = kVarArr.length;
        this.f19710s = kVarArr;
        this.f19711t = new HashMap(length);
        for (k kVar : kVarArr) {
            this.f19711t.put(kVar.getPropertyName(), kVar);
        }
        this.f19703l = false;
    }

    @Override // com.nineoldandroids.animation.a
    public void start() {
        q(false);
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.f19710s != null) {
            for (int i10 = 0; i10 < this.f19710s.length; i10++) {
                str = str + "\n    " + this.f19710s[i10].toString();
            }
        }
        return str;
    }

    @Override // com.nineoldandroids.animation.a
    public m setDuration(long j10) {
        if (j10 >= 0) {
            this.f19704m = j10;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j10);
    }

    @Override // com.nineoldandroids.animation.a
    /* JADX INFO: renamed from: clone */
    public m mo4218clone() {
        m mVar = (m) super.mo4218clone();
        ArrayList arrayList = this.f19709r;
        if (arrayList != null) {
            mVar.f19709r = new ArrayList();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                mVar.f19709r.add(arrayList.get(i10));
            }
        }
        mVar.f19694c = -1L;
        mVar.f19695d = false;
        mVar.f19696e = 0;
        mVar.f19703l = false;
        mVar.f19700i = 0;
        mVar.f19698g = false;
        k[] kVarArr = this.f19710s;
        if (kVarArr != null) {
            int length = kVarArr.length;
            mVar.f19710s = new k[length];
            mVar.f19711t = new HashMap(length);
            for (int i11 = 0; i11 < length; i11++) {
                k kVarMo4221clone = kVarArr[i11].mo4221clone();
                mVar.f19710s[i11] = kVarMo4221clone;
                mVar.f19711t.put(kVarMo4221clone.getPropertyName(), kVarMo4221clone);
            }
        }
        return mVar;
    }

    public Object getAnimatedValue(String str) {
        k kVar = (k) this.f19711t.get(str);
        if (kVar != null) {
            return kVar.b();
        }
        return null;
    }
}
