package io.adjoe.foundation;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1119i extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f27026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f27027b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1119i(Function1 function1, Bitmap bitmap) {
        super(0);
        this.f27026a = function1;
        this.f27027b = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.f27026a;
        Bitmap image = this.f27027b;
        Intrinsics.checkNotNullExpressionValue(image, "$image");
        function1.invoke(image);
        return Unit.INSTANCE;
    }
}
