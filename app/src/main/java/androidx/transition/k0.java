package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k0 extends i0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f15342j = true;

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void setLeftTopRightBottom(@NonNull View view, int i10, int i11, int i12, int i13) {
        if (f15342j) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f15342j = false;
            }
        }
    }
}
