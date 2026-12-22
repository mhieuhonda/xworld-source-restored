package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.transition.p0;
import androidx.transition.u;

/* JADX INFO: loaded from: classes4.dex */
public final class Hold extends p0 {
    @Override // androidx.transition.p0
    @NonNull
    public Animator onAppear(@NonNull ViewGroup viewGroup, @NonNull View view, u uVar, u uVar2) {
        return ValueAnimator.ofFloat(0.0f);
    }

    @Override // androidx.transition.p0
    @NonNull
    public Animator onDisappear(@NonNull ViewGroup viewGroup, @NonNull View view, u uVar, u uVar2) {
        return ValueAnimator.ofFloat(0.0f);
    }
}
