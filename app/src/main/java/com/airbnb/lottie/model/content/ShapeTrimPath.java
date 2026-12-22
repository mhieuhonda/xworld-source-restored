package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.u;
import com.airbnb.lottie.h;
import d7.b;
import e7.c;

/* JADX INFO: loaded from: classes3.dex */
public class ShapeTrimPath implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f17307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f17308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f17309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f17310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17311f;

    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public ShapeTrimPath(String str, Type type, b bVar, b bVar2, b bVar3, boolean z10) {
        this.f17306a = str;
        this.f17307b = type;
        this.f17308c = bVar;
        this.f17309d = bVar2;
        this.f17310e = bVar3;
        this.f17311f = z10;
    }

    public b getEnd() {
        return this.f17309d;
    }

    public String getName() {
        return this.f17306a;
    }

    public b getOffset() {
        return this.f17310e;
    }

    public b getStart() {
        return this.f17308c;
    }

    public Type getType() {
        return this.f17307b;
    }

    public boolean isHidden() {
        return this.f17311f;
    }

    @Override // e7.c
    public com.airbnb.lottie.animation.content.c toContent(LottieDrawable lottieDrawable, h hVar, com.airbnb.lottie.model.layer.b bVar) {
        return new u(bVar, this);
    }

    public String toString() {
        return "Trim Path: {start: " + this.f17308c + ", end: " + this.f17309d + ", offset: " + this.f17310e + "}";
    }
}
