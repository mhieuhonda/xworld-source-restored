package cd;

import ad.o;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v1 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f16692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.i f16693c;

    public v1(@NotNull final String serialName, @NotNull Object objectInstance) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        this.f16691a = objectInstance;
        this.f16692b = kotlin.collections.f0.emptyList();
        this.f16693c = kotlin.j.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: cd.t1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return v1.c(serialName, this);
            }
        });
    }

    public static final ad.f c(String str, final v1 v1Var) {
        return ad.m.buildSerialDescriptor(str, o.d.INSTANCE, new ad.f[0], new Function1() { // from class: cd.u1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v1.d(this.f16688a, (ad.a) obj);
            }
        });
    }

    public static final Unit d(v1 v1Var, ad.a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        buildSerialDescriptor.setAnnotations(v1Var.f16692b);
        return Unit.INSTANCE;
    }

    @Override // yc.b, yc.a
    @NotNull
    public Object deserialize(@NotNull bd.f decoder) {
        int iDecodeElementIndex;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        ad.f descriptor = getDescriptor();
        bd.d dVarBeginStructure = decoder.beginStructure(descriptor);
        if (dVarBeginStructure.decodeSequentially() || (iDecodeElementIndex = dVarBeginStructure.decodeElementIndex(getDescriptor())) == -1) {
            Unit unit = Unit.INSTANCE;
            dVarBeginStructure.endStructure(descriptor);
            return this.f16691a;
        }
        throw new SerializationException("Unexpected index " + iDecodeElementIndex);
    }

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public ad.f getDescriptor() {
        return (ad.f) this.f16693c.getValue();
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.beginStructure(getDescriptor()).endStructure(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v1(@NotNull String serialName, @NotNull Object objectInstance, @NotNull Annotation[] classAnnotations) {
        this(serialName, objectInstance);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this.f16692b = kotlin.collections.p.asList(classAnnotations);
    }
}
