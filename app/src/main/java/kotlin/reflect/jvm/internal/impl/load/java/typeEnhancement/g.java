package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f31320b;

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final List<k> getParametersInfo() {
        return this.f31320b;
    }

    public final k getReturnTypeInfo() {
        return this.f31319a;
    }

    public g(k kVar, @NotNull List<k> parametersInfo) {
        Intrinsics.checkNotNullParameter(parametersInfo, "parametersInfo");
        this.f31319a = kVar;
        this.f31320b = parametersInfo;
    }

    public /* synthetic */ g(k kVar, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : kVar, (i10 & 2) != 0 ? f0.emptyList() : list);
    }
}
