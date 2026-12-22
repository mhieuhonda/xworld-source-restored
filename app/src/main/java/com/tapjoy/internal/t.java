package com.tapjoy.internal;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class t implements Iterator<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f23181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23183c = 0;

    public t(ViewGroup viewGroup) {
        this.f23181a = viewGroup;
        this.f23182b = viewGroup.getChildCount();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f23183c < this.f23182b;
    }

    @Override // java.util.Iterator
    public View next() {
        ViewGroup viewGroup = this.f23181a;
        int i10 = this.f23183c;
        this.f23183c = i10 + 1;
        return viewGroup.getChildAt(i10);
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f23181a.removeViewAt(this.f23183c - 1);
    }
}
