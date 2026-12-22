package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f15334f = true;

    @Override // androidx.transition.o0
    public void clearNonTransitionAlpha(@NonNull View view) {
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public float getTransitionAlpha(@NonNull View view) {
        if (f15334f) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f15334f = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.o0
    public void saveNonTransitionAlpha(@NonNull View view) {
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void setTransitionAlpha(@NonNull View view, float f10) {
        if (f15334f) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f15334f = false;
            }
        }
        view.setAlpha(f10);
    }
}
