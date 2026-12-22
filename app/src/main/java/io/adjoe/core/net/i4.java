package io.adjoe.core.net;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class i4 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j4 f26198a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(j4 j4Var) {
        super(0);
        this.f26198a = j4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BottomSheetDialog bottomSheetDialog = this.f26198a.f26232i;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        this.f26198a.f26232i = null;
        return Unit.INSTANCE;
    }
}
