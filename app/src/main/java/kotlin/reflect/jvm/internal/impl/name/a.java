package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0447a f31661e = new C0447a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f31662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f31663g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f31665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f31666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f31667d;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.name.a$a, reason: collision with other inner class name */
    public static final class C0447a {
        public /* synthetic */ C0447a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0447a() {
        }
    }

    static {
        f fVar = h.LOCAL;
        f31662f = fVar;
        c cVar = c.topLevel(fVar);
        Intrinsics.checkNotNullExpressionValue(cVar, "topLevel(LOCAL_NAME)");
        f31663g = cVar;
    }

    public a(@NotNull c packageName, c cVar, @NotNull f callableName, c cVar2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callableName, "callableName");
        this.f31664a = packageName;
        this.f31665b = cVar;
        this.f31666c = callableName;
        this.f31667d = cVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f31664a, aVar.f31664a) && Intrinsics.areEqual(this.f31665b, aVar.f31665b) && Intrinsics.areEqual(this.f31666c, aVar.f31666c) && Intrinsics.areEqual(this.f31667d, aVar.f31667d);
    }

    public int hashCode() {
        int iHashCode = this.f31664a.hashCode() * 31;
        c cVar = this.f31665b;
        int iHashCode2 = (((iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31) + this.f31666c.hashCode()) * 31;
        c cVar2 = this.f31667d;
        return iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strAsString = this.f31664a.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "packageName.asString()");
        sb2.append(z.replace$default(strAsString, he.e.EXTENSION_SEPARATOR, '/', false, 4, (Object) null));
        sb2.append("/");
        c cVar = this.f31665b;
        if (cVar != null) {
            sb2.append(cVar);
            sb2.append(v8.a.JWT_DELIMITER);
        }
        sb2.append(this.f31666c);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ a(c cVar, c cVar2, f fVar, c cVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2, fVar, (i10 & 8) != 0 ? null : cVar3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull c packageName, @NotNull f callableName) {
        this(packageName, null, callableName, null, 8, null);
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callableName, "callableName");
    }
}
