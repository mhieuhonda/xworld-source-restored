package androidx.transition;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.transition.n;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class r extends n {
    public static final int ORDERING_SEQUENTIAL = 1;
    public static final int ORDERING_TOGETHER = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f15400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15404e;

    public class a extends o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f15405a;

        public a(n nVar) {
            this.f15405a = nVar;
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionEnd(@NonNull n nVar) {
            this.f15405a.runAnimators();
            nVar.removeListener(this);
        }
    }

    public static class b extends o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public r f15407a;

        public b(r rVar) {
            this.f15407a = rVar;
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionEnd(@NonNull n nVar) {
            r rVar = this.f15407a;
            int i10 = rVar.f15402c - 1;
            rVar.f15402c = i10;
            if (i10 == 0) {
                rVar.f15403d = false;
                rVar.end();
            }
            nVar.removeListener(this);
        }

        @Override // androidx.transition.o, androidx.transition.n.g
        public void onTransitionStart(@NonNull n nVar) {
            r rVar = this.f15407a;
            if (rVar.f15403d) {
                return;
            }
            rVar.start();
            this.f15407a.f15403d = true;
        }
    }

    public r() {
        this.f15400a = new ArrayList();
        this.f15401b = true;
        this.f15403d = false;
        this.f15404e = 0;
    }

    @NonNull
    public r addTransition(@NonNull n nVar) {
        s(nVar);
        long j10 = this.mDuration;
        if (j10 >= 0) {
            nVar.setDuration(j10);
        }
        if ((this.f15404e & 1) != 0) {
            nVar.setInterpolator(getInterpolator());
        }
        if ((this.f15404e & 2) != 0) {
            nVar.setPropagation(getPropagation());
        }
        if ((this.f15404e & 4) != 0) {
            nVar.setPathMotion(getPathMotion());
        }
        if ((this.f15404e & 8) != 0) {
            nVar.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    @Override // androidx.transition.n
    public void cancel() {
        super.cancel();
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.f15400a.get(i10)).cancel();
        }
    }

    @Override // androidx.transition.n
    public void captureEndValues(@NonNull u uVar) {
        if (isValidTarget(uVar.view)) {
            for (n nVar : this.f15400a) {
                if (nVar.isValidTarget(uVar.view)) {
                    nVar.captureEndValues(uVar);
                    uVar.f15411a.add(nVar);
                }
            }
        }
    }

    @Override // androidx.transition.n
    public void capturePropagationValues(u uVar) {
        super.capturePropagationValues(uVar);
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.f15400a.get(i10)).capturePropagationValues(uVar);
        }
    }

    @Override // androidx.transition.n
    public void captureStartValues(@NonNull u uVar) {
        if (isValidTarget(uVar.view)) {
            for (n nVar : this.f15400a) {
                if (nVar.isValidTarget(uVar.view)) {
                    nVar.captureStartValues(uVar);
                    uVar.f15411a.add(nVar);
                }
            }
        }
    }

    @Override // androidx.transition.n
    public void createAnimators(ViewGroup viewGroup, v vVar, v vVar2, ArrayList<u> arrayList, ArrayList<u> arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) this.f15400a.get(i10);
            if (startDelay > 0 && (this.f15401b || i10 == 0)) {
                long startDelay2 = nVar.getStartDelay();
                if (startDelay2 > 0) {
                    nVar.setStartDelay(startDelay2 + startDelay);
                } else {
                    nVar.setStartDelay(startDelay);
                }
            }
            nVar.createAnimators(viewGroup, vVar, vVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.n
    @NonNull
    public n excludeTarget(@NonNull View view, boolean z10) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).excludeTarget(view, z10);
        }
        return super.excludeTarget(view, z10);
    }

    @Override // androidx.transition.n
    public void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.f15400a.get(i10)).forceToEnd(viewGroup);
        }
    }

    public int getOrdering() {
        return !this.f15401b ? 1 : 0;
    }

    public n getTransitionAt(int i10) {
        if (i10 < 0 || i10 >= this.f15400a.size()) {
            return null;
        }
        return (n) this.f15400a.get(i10);
    }

    public int getTransitionCount() {
        return this.f15400a.size();
    }

    @Override // androidx.transition.n
    public void pause(View view) {
        super.pause(view);
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.f15400a.get(i10)).pause(view);
        }
    }

    @NonNull
    public r removeTransition(@NonNull n nVar) {
        this.f15400a.remove(nVar);
        nVar.mParent = null;
        return this;
    }

    @Override // androidx.transition.n
    public void resume(View view) {
        super.resume(view);
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.f15400a.get(i10)).resume(view);
        }
    }

    @Override // androidx.transition.n
    public void runAnimators() {
        if (this.f15400a.isEmpty()) {
            start();
            end();
            return;
        }
        t();
        if (this.f15401b) {
            Iterator it = this.f15400a.iterator();
            while (it.hasNext()) {
                ((n) it.next()).runAnimators();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10 - 1)).addListener(new a((n) this.f15400a.get(i10)));
        }
        n nVar = (n) this.f15400a.get(0);
        if (nVar != null) {
            nVar.runAnimators();
        }
    }

    public final void s(n nVar) {
        this.f15400a.add(nVar);
        nVar.mParent = this;
    }

    @Override // androidx.transition.n
    public void setCanRemoveViews(boolean z10) {
        super.setCanRemoveViews(z10);
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.f15400a.get(i10)).setCanRemoveViews(z10);
        }
    }

    @Override // androidx.transition.n
    public void setEpicenterCallback(n.f fVar) {
        super.setEpicenterCallback(fVar);
        this.f15404e |= 8;
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.f15400a.get(i10)).setEpicenterCallback(fVar);
        }
    }

    @NonNull
    public r setOrdering(int i10) {
        if (i10 == 0) {
            this.f15401b = true;
            return this;
        }
        if (i10 == 1) {
            this.f15401b = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // androidx.transition.n
    public void setPathMotion(h hVar) {
        super.setPathMotion(hVar);
        this.f15404e |= 4;
        if (this.f15400a != null) {
            for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
                ((n) this.f15400a.get(i10)).setPathMotion(hVar);
            }
        }
    }

    @Override // androidx.transition.n
    public void setPropagation(q qVar) {
        super.setPropagation(qVar);
        this.f15404e |= 2;
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.f15400a.get(i10)).setPropagation(qVar);
        }
    }

    public final void t() {
        b bVar = new b(this);
        Iterator it = this.f15400a.iterator();
        while (it.hasNext()) {
            ((n) it.next()).addListener(bVar);
        }
        this.f15402c = this.f15400a.size();
    }

    @Override // androidx.transition.n
    public String toString(String str) {
        String string = super.toString(str);
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(he.f.LINE_SEPARATOR_UNIX);
            sb2.append(((n) this.f15400a.get(i10)).toString(str + "  "));
            string = sb2.toString();
        }
        return string;
    }

    @Override // androidx.transition.n
    @NonNull
    public r addListener(@NonNull n.g gVar) {
        return (r) super.addListener(gVar);
    }

    @Override // androidx.transition.n
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public n mo3811clone() {
        r rVar = (r) super.mo3811clone();
        rVar.f15400a = new ArrayList();
        int size = this.f15400a.size();
        for (int i10 = 0; i10 < size; i10++) {
            rVar.s(((n) this.f15400a.get(i10)).mo3811clone());
        }
        return rVar;
    }

    @Override // androidx.transition.n
    @NonNull
    public r removeListener(@NonNull n.g gVar) {
        return (r) super.removeListener(gVar);
    }

    @Override // androidx.transition.n
    @NonNull
    public r setDuration(long j10) {
        ArrayList arrayList;
        super.setDuration(j10);
        if (this.mDuration >= 0 && (arrayList = this.f15400a) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((n) this.f15400a.get(i10)).setDuration(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.n
    @NonNull
    public r setInterpolator(TimeInterpolator timeInterpolator) {
        this.f15404e |= 1;
        ArrayList arrayList = this.f15400a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((n) this.f15400a.get(i10)).setInterpolator(timeInterpolator);
            }
        }
        return (r) super.setInterpolator(timeInterpolator);
    }

    @Override // androidx.transition.n
    @NonNull
    public r setStartDelay(long j10) {
        return (r) super.setStartDelay(j10);
    }

    @Override // androidx.transition.n
    @NonNull
    public /* bridge */ /* synthetic */ n addTarget(@NonNull Class cls) {
        return addTarget((Class<?>) cls);
    }

    @Override // androidx.transition.n
    @NonNull
    public /* bridge */ /* synthetic */ n removeTarget(@NonNull Class cls) {
        return removeTarget((Class<?>) cls);
    }

    @Override // androidx.transition.n
    @NonNull
    public n excludeTarget(@NonNull String str, boolean z10) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).excludeTarget(str, z10);
        }
        return super.excludeTarget(str, z10);
    }

    @Override // androidx.transition.n
    @NonNull
    public r addTarget(@NonNull View view) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).addTarget(view);
        }
        return (r) super.addTarget(view);
    }

    @Override // androidx.transition.n
    @NonNull
    public r removeTarget(int i10) {
        for (int i11 = 0; i11 < this.f15400a.size(); i11++) {
            ((n) this.f15400a.get(i11)).removeTarget(i10);
        }
        return (r) super.removeTarget(i10);
    }

    @SuppressLint({"RestrictedApi"})
    public r(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15400a = new ArrayList();
        this.f15401b = true;
        this.f15403d = false;
        this.f15404e = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f15357i);
        setOrdering(v4.k.getNamedInt(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.n
    @NonNull
    public n excludeTarget(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f15400a.size(); i11++) {
            ((n) this.f15400a.get(i11)).excludeTarget(i10, z10);
        }
        return super.excludeTarget(i10, z10);
    }

    @Override // androidx.transition.n
    @NonNull
    public r addTarget(int i10) {
        for (int i11 = 0; i11 < this.f15400a.size(); i11++) {
            ((n) this.f15400a.get(i11)).addTarget(i10);
        }
        return (r) super.addTarget(i10);
    }

    @Override // androidx.transition.n
    @NonNull
    public r removeTarget(@NonNull View view) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).removeTarget(view);
        }
        return (r) super.removeTarget(view);
    }

    @Override // androidx.transition.n
    @NonNull
    public n excludeTarget(@NonNull Class<?> cls, boolean z10) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).excludeTarget(cls, z10);
        }
        return super.excludeTarget(cls, z10);
    }

    @Override // androidx.transition.n
    @NonNull
    public r addTarget(@NonNull String str) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).addTarget(str);
        }
        return (r) super.addTarget(str);
    }

    @Override // androidx.transition.n
    @NonNull
    public r removeTarget(@NonNull Class<?> cls) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).removeTarget(cls);
        }
        return (r) super.removeTarget(cls);
    }

    @Override // androidx.transition.n
    @NonNull
    public r addTarget(@NonNull Class<?> cls) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).addTarget(cls);
        }
        return (r) super.addTarget(cls);
    }

    @Override // androidx.transition.n
    @NonNull
    public r removeTarget(@NonNull String str) {
        for (int i10 = 0; i10 < this.f15400a.size(); i10++) {
            ((n) this.f15400a.get(i10)).removeTarget(str);
        }
        return (r) super.removeTarget(str);
    }
}
