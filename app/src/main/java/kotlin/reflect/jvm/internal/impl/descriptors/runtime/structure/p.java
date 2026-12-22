package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends r implements hc.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f31031a;

    public p(@NotNull Field member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f31031a = member;
    }

    @Override // hc.n
    public boolean getHasConstantNotNullInitializer() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r
    @NotNull
    public Field getMember() {
        return this.f31031a;
    }

    @Override // hc.n
    public boolean isEnumEntry() {
        return getMember().isEnumConstant();
    }

    @Override // hc.n
    @NotNull
    public x getType() {
        x.a aVar = x.Factory;
        Type genericType = getMember().getGenericType();
        Intrinsics.checkNotNullExpressionValue(genericType, "member.genericType");
        return aVar.create(genericType);
    }
}
