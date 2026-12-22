package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.animation.content.s;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class m extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e7.i f17161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f17162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Path f17163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Path f17164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f17165k;

    public m(List<com.airbnb.lottie.value.a> list) {
        super(list);
        this.f17161g = new e7.i();
        this.f17162h = new Path();
    }

    public void setShapeModifiers(List<s> list) {
        this.f17165k = list;
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public boolean skipCache() {
        List list = this.f17165k;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public Path getValue(com.airbnb.lottie.value.a aVar, float f10) {
        e7.i iVar = (e7.i) aVar.startValue;
        e7.i iVar2 = (e7.i) aVar.endValue;
        this.f17161g.interpolateBetween(iVar, iVar2 == null ? iVar : iVar2, f10);
        e7.i iVarModifyShape = this.f17161g;
        List list = this.f17165k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                iVarModifyShape = ((s) this.f17165k.get(size)).modifyShape(iVarModifyShape);
            }
        }
        com.airbnb.lottie.utils.l.getPathFromData(iVarModifyShape, this.f17162h);
        if (this.valueCallback == null) {
            return this.f17162h;
        }
        if (this.f17163i == null) {
            this.f17163i = new Path();
            this.f17164j = new Path();
        }
        com.airbnb.lottie.utils.l.getPathFromData(iVar, this.f17163i);
        if (iVar2 != null) {
            com.airbnb.lottie.utils.l.getPathFromData(iVar2, this.f17164j);
        }
        com.airbnb.lottie.value.c cVar = this.valueCallback;
        float f11 = aVar.startFrame;
        float fFloatValue = aVar.endFrame.floatValue();
        Path path = this.f17163i;
        return (Path) cVar.getValueInternal(f11, fFloatValue, path, iVar2 == null ? path : this.f17164j, f10, b(), getProgress());
    }
}
