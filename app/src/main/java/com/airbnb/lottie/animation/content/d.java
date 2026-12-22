package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.utils.OffscreenLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class d implements e, m, a.b, c7.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OffscreenLayer.a f16993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f16994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OffscreenLayer f16995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f16996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f16997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f16998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f17001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LottieDrawable f17002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f17003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.airbnb.lottie.animation.keyframe.p f17004l;

    public d(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.b bVar, e7.k kVar, com.airbnb.lottie.h hVar) {
        this(lottieDrawable, bVar, kVar.getName(), kVar.isHidden(), a(lottieDrawable, hVar, bVar, kVar.getItems()), b(kVar.getItems()));
    }

    public static List a(LottieDrawable lottieDrawable, com.airbnb.lottie.h hVar, com.airbnb.lottie.model.layer.b bVar, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            c content = ((e7.c) list.get(i10)).toContent(lottieDrawable, hVar, bVar);
            if (content != null) {
                arrayList.add(content);
            }
        }
        return arrayList;
    }

    public static d7.n b(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            e7.c cVar = (e7.c) list.get(i10);
            if (cVar instanceof d7.n) {
                return (d7.n) cVar;
            }
        }
        return null;
    }

    @Override // c7.e
    public <T> void addValueCallback(T t10, com.airbnb.lottie.value.c cVar) {
        com.airbnb.lottie.animation.keyframe.p pVar = this.f17004l;
        if (pVar != null) {
            pVar.applyValueCallback(t10, cVar);
        }
    }

    public List c() {
        if (this.f17003k == null) {
            this.f17003k = new ArrayList();
            for (int i10 = 0; i10 < this.f17001i.size(); i10++) {
                c cVar = (c) this.f17001i.get(i10);
                if (cVar instanceof m) {
                    this.f17003k.add((m) cVar);
                }
            }
        }
        return this.f17003k;
    }

    public Matrix d() {
        com.airbnb.lottie.animation.keyframe.p pVar = this.f17004l;
        if (pVar != null) {
            return pVar.getMatrix();
        }
        this.f16996d.reset();
        return this.f16996d;
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void draw(Canvas canvas, Matrix matrix, int i10, com.airbnb.lottie.utils.d dVar) {
        if (this.f17000h) {
            return;
        }
        this.f16996d.set(matrix);
        com.airbnb.lottie.animation.keyframe.p pVar = this.f17004l;
        if (pVar != null) {
            this.f16996d.preConcat(pVar.getMatrix());
            i10 = (int) (((((this.f17004l.getOpacity() == null ? 100 : ((Integer) this.f17004l.getOpacity().getValue()).intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = (this.f17002j.isApplyingOpacityToLayersEnabled() && e() && i10 != 255) || (dVar != null && this.f17002j.isApplyingShadowToLayersEnabled() && e());
        int i11 = z10 ? 255 : i10;
        if (z10) {
            this.f16994b.set(0.0f, 0.0f, 0.0f, 0.0f);
            getBounds(this.f16994b, matrix, true);
            OffscreenLayer.a aVar = this.f16993a;
            aVar.alpha = i10;
            if (dVar != null) {
                dVar.applyTo(aVar);
                dVar = null;
            } else {
                aVar.shadow = null;
            }
            canvas = this.f16995c.start(canvas, this.f16994b, this.f16993a);
        } else if (dVar != null) {
            com.airbnb.lottie.utils.d dVar2 = new com.airbnb.lottie.utils.d(dVar);
            dVar2.multiplyOpacity(i11);
            dVar = dVar2;
        }
        for (int size = this.f17001i.size() - 1; size >= 0; size--) {
            Object obj = this.f17001i.get(size);
            if (obj instanceof e) {
                ((e) obj).draw(canvas, this.f16996d, i11, dVar);
            }
        }
        if (z10) {
            this.f16995c.finish();
        }
    }

    public final boolean e() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f17001i.size(); i11++) {
            if ((this.f17001i.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void getBounds(RectF rectF, Matrix matrix, boolean z10) {
        this.f16996d.set(matrix);
        com.airbnb.lottie.animation.keyframe.p pVar = this.f17004l;
        if (pVar != null) {
            this.f16996d.preConcat(pVar.getMatrix());
        }
        this.f16998f.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f17001i.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f17001i.get(size);
            if (cVar instanceof e) {
                ((e) cVar).getBounds(this.f16998f, this.f16996d, z10);
                rectF.union(this.f16998f);
            }
        }
    }

    public List<c> getContents() {
        return this.f17001i;
    }

    @Override // com.airbnb.lottie.animation.content.e
    public String getName() {
        return this.f16999g;
    }

    @Override // com.airbnb.lottie.animation.content.m
    public Path getPath() {
        this.f16996d.reset();
        com.airbnb.lottie.animation.keyframe.p pVar = this.f17004l;
        if (pVar != null) {
            this.f16996d.set(pVar.getMatrix());
        }
        this.f16997e.reset();
        if (this.f17000h) {
            return this.f16997e;
        }
        for (int size = this.f17001i.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f17001i.get(size);
            if (cVar instanceof m) {
                this.f16997e.addPath(((m) cVar).getPath(), this.f16996d);
            }
        }
        return this.f16997e;
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void onValueChanged() {
        this.f17002j.invalidateSelf();
    }

    @Override // c7.e
    public void resolveKeyPath(c7.d dVar, int i10, List<c7.d> list, c7.d dVar2) {
        if (dVar.matches(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                dVar2 = dVar2.addKey(getName());
                if (dVar.fullyResolvesTo(getName(), i10)) {
                    list.add(dVar2.resolve(this));
                }
            }
            if (dVar.propagateToChildren(getName(), i10)) {
                int iIncrementDepthBy = i10 + dVar.incrementDepthBy(getName(), i10);
                for (int i11 = 0; i11 < this.f17001i.size(); i11++) {
                    c cVar = (c) this.f17001i.get(i11);
                    if (cVar instanceof c7.e) {
                        ((c7.e) cVar).resolveKeyPath(dVar, iIncrementDepthBy, list, dVar2);
                    }
                }
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void setContents(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f17001i.size());
        arrayList.addAll(list);
        for (int size = this.f17001i.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f17001i.get(size);
            cVar.setContents(arrayList, this.f17001i.subList(0, size));
            arrayList.add(cVar);
        }
    }

    public d(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.b bVar, String str, boolean z10, List list, d7.n nVar) {
        this.f16993a = new OffscreenLayer.a();
        this.f16994b = new RectF();
        this.f16995c = new OffscreenLayer();
        this.f16996d = new Matrix();
        this.f16997e = new Path();
        this.f16998f = new RectF();
        this.f16999g = str;
        this.f17002j = lottieDrawable;
        this.f17000h = z10;
        this.f17001i = list;
        if (nVar != null) {
            com.airbnb.lottie.animation.keyframe.p pVarCreateAnimation = nVar.createAnimation();
            this.f17004l = pVarCreateAnimation;
            pVarCreateAnimation.addAnimationsToLayer(bVar);
            this.f17004l.addListener(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = (c) list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).absorbContent(list.listIterator(list.size()));
        }
    }
}
