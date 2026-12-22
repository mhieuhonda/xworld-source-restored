package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i0 extends f0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f15338g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f15339h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f15340i = true;

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void setAnimationMatrix(@NonNull View view, Matrix matrix) {
        if (f15338g) {
            try {
                view.setAnimationMatrix(matrix);
            } catch (NoSuchMethodError unused) {
                f15338g = false;
            }
        }
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void transformMatrixToGlobal(@NonNull View view, @NonNull Matrix matrix) {
        if (f15339h) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f15339h = false;
            }
        }
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void transformMatrixToLocal(@NonNull View view, @NonNull Matrix matrix) {
        if (f15340i) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f15340i = false;
            }
        }
    }
}
