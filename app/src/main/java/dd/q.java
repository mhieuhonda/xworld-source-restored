package dd;

import ad.d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements yc.b {

    @NotNull
    public static final q INSTANCE = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.f f24154a = ad.m.buildSerialDescriptor("kotlinx.serialization.json.JsonElement", d.b.INSTANCE, new ad.f[0], new Function1() { // from class: dd.k
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return q.g((ad.a) obj);
        }
    });

    public static final Unit g(ad.a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        ad.a.element$default(buildSerialDescriptor, "JsonPrimitive", r.a(new Function0() { // from class: dd.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q.h();
            }
        }), null, false, 12, null);
        ad.a.element$default(buildSerialDescriptor, "JsonNull", r.a(new Function0() { // from class: dd.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q.i();
            }
        }), null, false, 12, null);
        ad.a.element$default(buildSerialDescriptor, "JsonLiteral", r.a(new Function0() { // from class: dd.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q.j();
            }
        }), null, false, 12, null);
        ad.a.element$default(buildSerialDescriptor, "JsonObject", r.a(new Function0() { // from class: dd.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q.k();
            }
        }), null, false, 12, null);
        ad.a.element$default(buildSerialDescriptor, "JsonArray", r.a(new Function0() { // from class: dd.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q.l();
            }
        }), null, false, 12, null);
        return Unit.INSTANCE;
    }

    public static final ad.f h() {
        return d0.INSTANCE.getDescriptor();
    }

    public static final ad.f i() {
        return y.INSTANCE.getDescriptor();
    }

    public static final ad.f j() {
        return u.INSTANCE.getDescriptor();
    }

    public static final ad.f k() {
        return b0.INSTANCE.getDescriptor();
    }

    public static final ad.f l() {
        return c.INSTANCE.getDescriptor();
    }

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return f24154a;
    }

    @Override // yc.b, yc.a
    @NotNull
    public g deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return r.asJsonDecoder(decoder).decodeJsonElement();
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, @NotNull g value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        r.c(encoder);
        if (value instanceof c0) {
            encoder.encodeSerializableValue(d0.INSTANCE, value);
        } else if (value instanceof a0) {
            encoder.encodeSerializableValue(b0.INSTANCE, value);
        } else {
            if (!(value instanceof b)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.encodeSerializableValue(c.INSTANCE, value);
        }
    }
}
