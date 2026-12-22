package dd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.json.internal.b1;
import kotlinx.serialization.json.internal.d1;
import kotlinx.serialization.json.internal.i0;
import kotlinx.serialization.json.internal.j0;
import kotlinx.serialization.json.internal.u0;
import kotlinx.serialization.json.internal.x0;
import kotlinx.serialization.json.internal.y0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements yc.a0 {

    @NotNull
    public static final C0351a Default = new C0351a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f24124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.serialization.modules.d f24125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.serialization.json.internal.u f24126c;

    /* JADX INFO: renamed from: dd.a$a, reason: collision with other inner class name */
    public static final class C0351a extends a {
        public /* synthetic */ C0351a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0351a() {
            super(new e(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), kotlinx.serialization.modules.f.EmptySerializersModule(), null);
        }
    }

    public /* synthetic */ a(e eVar, kotlinx.serialization.modules.d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, dVar);
    }

    public final <T> T decodeFromJsonElement(@NotNull yc.a deserializer, @NotNull g element) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(element, "element");
        return (T) b1.readJson(this, element, deserializer);
    }

    public final /* synthetic */ <T> T decodeFromString(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        kotlinx.serialization.modules.d serializersModule = getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, o5.a.GPS_DIRECTION_TRUE);
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) decodeFromString(yc.v.serializer(serializersModule, (kotlin.reflect.q) null), string);
    }

    @NotNull
    public final <T> g encodeToJsonElement(@NotNull yc.n serializer, T t10) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return d1.writeJson(this, t10, serializer);
    }

    @Override // yc.a0
    @NotNull
    public final <T> String encodeToString(@NotNull yc.n serializer, T t10) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        j0 j0Var = new j0();
        try {
            i0.encodeByWriter(this, j0Var, serializer, t10);
            return j0Var.toString();
        } finally {
            j0Var.release();
        }
    }

    @NotNull
    public final e getConfiguration() {
        return this.f24124a;
    }

    @Override // yc.a0, yc.l
    @NotNull
    public kotlinx.serialization.modules.d getSerializersModule() {
        return this.f24125b;
    }

    @NotNull
    public final kotlinx.serialization.json.internal.u get_schemaCache$kotlinx_serialization_json() {
        return this.f24126c;
    }

    @NotNull
    public final g parseToJsonElement(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return (g) decodeFromString(q.INSTANCE, string);
    }

    public a(e eVar, kotlinx.serialization.modules.d dVar) {
        this.f24124a = eVar;
        this.f24125b = dVar;
        this.f24126c = new kotlinx.serialization.json.internal.u();
    }

    @Override // yc.a0
    public final <T> T decodeFromString(@NotNull yc.a deserializer, @NotNull String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        x0 x0VarStringJsonLexer = y0.StringJsonLexer(this, string);
        T t10 = (T) new u0(this, WriteMode.OBJ, x0VarStringJsonLexer, deserializer.getDescriptor(), null).decodeSerializableValue(deserializer);
        x0VarStringJsonLexer.expectEof();
        return t10;
    }

    public static /* synthetic */ void get_schemaCache$kotlinx_serialization_json$annotations() {
    }
}
