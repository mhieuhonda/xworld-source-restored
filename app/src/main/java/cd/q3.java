package cd;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q3 implements yc.b {

    @NotNull
    public static final q3 INSTANCE = new q3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f16668a = new v1("kotlin.Unit", Unit.INSTANCE);

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public void m3898deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.f16668a.deserialize(decoder);
    }

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return this.f16668a.getDescriptor();
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, @NotNull Unit value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f16668a.serialize(encoder, value);
    }

    @Override // yc.b, yc.a
    public /* bridge */ /* synthetic */ Object deserialize(bd.f fVar) {
        m3898deserialize(fVar);
        return Unit.INSTANCE;
    }
}
