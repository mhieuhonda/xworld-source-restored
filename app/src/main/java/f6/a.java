package f6;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements h {

    @NotNull
    public static final C0359a Companion = new C0359a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f24671b;

    /* JADX INFO: renamed from: f6.a$a, reason: collision with other inner class name */
    public static final class C0359a {
        public /* synthetic */ C0359a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(g gVar, int i10, Object obj) {
            if (obj == null) {
                gVar.bindNull(i10);
                return;
            }
            if (obj instanceof byte[]) {
                gVar.bindBlob(i10, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                gVar.bindDouble(i10, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                gVar.bindDouble(i10, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                gVar.bindLong(i10, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                gVar.bindLong(i10, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                gVar.bindLong(i10, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                gVar.bindLong(i10, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                gVar.bindString(i10, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                gVar.bindLong(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        public final void bind(@NotNull g statement, Object[] objArr) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                a(statement, i10, obj);
            }
        }

        public C0359a() {
        }
    }

    public a(@NotNull String query, Object[] objArr) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.f24670a = query;
        this.f24671b = objArr;
    }

    public static final void bind(@NotNull g gVar, Object[] objArr) {
        Companion.bind(gVar, objArr);
    }

    @Override // f6.h
    public void bindTo(@NotNull g statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        Companion.bind(statement, this.f24671b);
    }

    @Override // f6.h
    public int getArgCount() {
        Object[] objArr = this.f24671b;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    @Override // f6.h
    @NotNull
    public String getSql() {
        return this.f24670a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String query) {
        this(query, null);
        Intrinsics.checkNotNullParameter(query, "query");
    }
}
