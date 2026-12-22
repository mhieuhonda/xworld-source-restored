package cd;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l2 extends d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16646c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(@NotNull ad.f primitive) {
        super(primitive, null);
        Intrinsics.checkNotNullParameter(primitive, "primitive");
        this.f16646c = primitive.getSerialName() + "Array";
    }

    @Override // cd.d1, ad.f
    @NotNull
    public String getSerialName() {
        return this.f16646c;
    }
}
