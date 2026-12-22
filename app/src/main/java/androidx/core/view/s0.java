package androidx.core.view;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface s0 extends u0 {
    /* synthetic */ int getNestedScrollAxes();

    /* synthetic */ boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10);

    /* synthetic */ boolean onNestedPreFling(@NonNull View view, float f10, float f11);

    /* synthetic */ void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr);

    void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12);

    /* synthetic */ void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13);

    void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14);

    /* synthetic */ void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10);

    void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11);

    /* synthetic */ boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10);

    boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10, int i11);

    /* synthetic */ void onStopNestedScroll(@NonNull View view);

    void onStopNestedScroll(@NonNull View view, int i10);
}
