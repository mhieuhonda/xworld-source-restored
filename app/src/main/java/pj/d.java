package pj;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tj.a f37598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rj.b f37599b;

    public d(@NotNull tj.a module, @NotNull rj.b factory) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.f37598a = module;
        this.f37599b = factory;
    }

    public static /* synthetic */ d copy$default(d dVar, tj.a aVar, rj.b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = dVar.f37598a;
        }
        if ((i10 & 2) != 0) {
            bVar = dVar.f37599b;
        }
        return dVar.copy(aVar, bVar);
    }

    @NotNull
    public final tj.a component1() {
        return this.f37598a;
    }

    @NotNull
    public final rj.b component2() {
        return this.f37599b;
    }

    @NotNull
    public final d copy(@NotNull tj.a module, @NotNull rj.b factory) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new d(module, factory);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f37598a, dVar.f37598a) && Intrinsics.areEqual(this.f37599b, dVar.f37599b);
    }

    @NotNull
    public final rj.b getFactory() {
        return this.f37599b;
    }

    @NotNull
    public final tj.a getModule() {
        return this.f37598a;
    }

    public int hashCode() {
        return (this.f37598a.hashCode() * 31) + this.f37599b.hashCode();
    }

    @NotNull
    public String toString() {
        return "KoinDefinition(module=" + this.f37598a + ", factory=" + this.f37599b + ')';
    }
}
