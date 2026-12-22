package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.f f31044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uc.i f31045b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(@NotNull kotlin.reflect.jvm.internal.impl.name.f underlyingPropertyName, @NotNull uc.i underlyingType) {
        super(null);
        Intrinsics.checkNotNullParameter(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        this.f31044a = underlyingPropertyName;
        this.f31045b = underlyingType;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f getUnderlyingPropertyName() {
        return this.f31044a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.y0
    @NotNull
    public List<Pair<kotlin.reflect.jvm.internal.impl.name.f, uc.i>> getUnderlyingPropertyNamesToTypes() {
        return kotlin.collections.e0.listOf(kotlin.m.to(this.f31044a, this.f31045b));
    }

    @NotNull
    public final uc.i getUnderlyingType() {
        return this.f31045b;
    }

    @NotNull
    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f31044a + ", underlyingType=" + this.f31045b + ')';
    }
}
