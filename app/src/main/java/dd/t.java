package dd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.a1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ad.f f24157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24158c;

    public /* synthetic */ t(Object obj, boolean z10, ad.f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z10, (i10 & 4) != 0 ? null : fVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return isString() == tVar.isString() && Intrinsics.areEqual(getContent(), tVar.getContent());
    }

    public final ad.f getCoerceToInlineType$kotlinx_serialization_json() {
        return this.f24157b;
    }

    @Override // dd.c0
    @NotNull
    public String getContent() {
        return this.f24158c;
    }

    public int hashCode() {
        return (androidx.compose.animation.f.a(isString()) * 31) + getContent().hashCode();
    }

    @Override // dd.c0
    public boolean isString() {
        return this.f24156a;
    }

    @Override // dd.c0
    @NotNull
    public String toString() {
        if (!isString()) {
            return getContent();
        }
        StringBuilder sb2 = new StringBuilder();
        a1.printQuoted(sb2, getContent());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(@NotNull Object body, boolean z10, ad.f fVar) {
        super(null);
        Intrinsics.checkNotNullParameter(body, "body");
        this.f24156a = z10;
        this.f24157b = fVar;
        this.f24158c = body.toString();
        if (fVar != null && !fVar.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
