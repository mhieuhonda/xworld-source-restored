package rj;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sj.b f45267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yj.b f45268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.reflect.d f45269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vj.a f45270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final uj.a f45271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public vj.d f45273g;

    public d(@NotNull sj.b logger, @NotNull yj.b scope, @NotNull kotlin.reflect.d clazz, vj.a aVar, uj.a aVar2) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.f45267a = logger;
        this.f45268b = scope;
        this.f45269c = clazz;
        this.f45270d = aVar;
        this.f45271e = aVar2;
        this.f45272f = "t:'" + bk.a.getFullName(clazz) + "' - q:'" + aVar + '\'';
    }

    @NotNull
    public final kotlin.reflect.d getClazz() {
        return this.f45269c;
    }

    @NotNull
    public final String getDebugTag() {
        return this.f45272f;
    }

    @NotNull
    public final sj.b getLogger() {
        return this.f45267a;
    }

    public final uj.a getParameters() {
        return this.f45271e;
    }

    public final vj.a getQualifier() {
        return this.f45270d;
    }

    @NotNull
    public final yj.b getScope() {
        return this.f45268b;
    }

    public final vj.d getScopeArchetype() {
        return this.f45273g;
    }

    @NotNull
    public final d newContextForScope(@NotNull yj.b s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        d dVar = new d(this.f45267a, s10, this.f45269c, this.f45270d, this.f45271e);
        dVar.f45273g = s10.getScopeArchetype();
        return dVar;
    }

    public final void setScopeArchetype(vj.d dVar) {
        this.f45273g = dVar;
    }

    public /* synthetic */ d(sj.b bVar, yj.b bVar2, kotlin.reflect.d dVar, vj.a aVar, uj.a aVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, bVar2, dVar, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? null : aVar2);
    }
}
