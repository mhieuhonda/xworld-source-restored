package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class u implements c, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f17121c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ShapeTrimPath.Type f17122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.a f17123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.a f17124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.airbnb.lottie.animation.keyframe.a f17125g;

    public u(com.airbnb.lottie.model.layer.b bVar, ShapeTrimPath shapeTrimPath) {
        this.f17119a = shapeTrimPath.getName();
        this.f17120b = shapeTrimPath.isHidden();
        this.f17122d = shapeTrimPath.getType();
        com.airbnb.lottie.animation.keyframe.d dVarCreateAnimation = shapeTrimPath.getStart().createAnimation();
        this.f17123e = dVarCreateAnimation;
        com.airbnb.lottie.animation.keyframe.d dVarCreateAnimation2 = shapeTrimPath.getEnd().createAnimation();
        this.f17124f = dVarCreateAnimation2;
        com.airbnb.lottie.animation.keyframe.d dVarCreateAnimation3 = shapeTrimPath.getOffset().createAnimation();
        this.f17125g = dVarCreateAnimation3;
        bVar.addAnimation(dVarCreateAnimation);
        bVar.addAnimation(dVarCreateAnimation2);
        bVar.addAnimation(dVarCreateAnimation3);
        dVarCreateAnimation.addUpdateListener(this);
        dVarCreateAnimation2.addUpdateListener(this);
        dVarCreateAnimation3.addUpdateListener(this);
    }

    public void a(a.b bVar) {
        this.f17121c.add(bVar);
    }

    public ShapeTrimPath.Type b() {
        return this.f17122d;
    }

    public com.airbnb.lottie.animation.keyframe.a getEnd() {
        return this.f17124f;
    }

    @Override // com.airbnb.lottie.animation.content.c, com.airbnb.lottie.animation.content.e
    public String getName() {
        return this.f17119a;
    }

    public com.airbnb.lottie.animation.keyframe.a getOffset() {
        return this.f17125g;
    }

    public com.airbnb.lottie.animation.keyframe.a getStart() {
        return this.f17123e;
    }

    public boolean isHidden() {
        return this.f17120b;
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void onValueChanged() {
        for (int i10 = 0; i10 < this.f17121c.size(); i10++) {
            ((a.b) this.f17121c.get(i10)).onValueChanged();
        }
    }

    @Override // com.airbnb.lottie.animation.content.c, com.airbnb.lottie.animation.content.e
    public void setContents(List<c> list, List<c> list2) {
    }
}
