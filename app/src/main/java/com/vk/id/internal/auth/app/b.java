package com.vk.id.internal.auth.app;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f23678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23679b;

    public b(@NotNull ComponentName componentName, int i10) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.f23678a = componentName;
        this.f23679b = i10;
    }

    public static /* synthetic */ b copy$default(b bVar, ComponentName componentName, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            componentName = bVar.f23678a;
        }
        if ((i11 & 2) != 0) {
            i10 = bVar.f23679b;
        }
        return bVar.copy(componentName, i10);
    }

    @NotNull
    public final ComponentName component1() {
        return this.f23678a;
    }

    public final int component2() {
        return this.f23679b;
    }

    @NotNull
    public final b copy(@NotNull ComponentName componentName, int i10) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        return new b(componentName, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f23678a, bVar.f23678a) && this.f23679b == bVar.f23679b;
    }

    @NotNull
    public final ComponentName getComponentName() {
        return this.f23678a;
    }

    public final int getWeight() {
        return this.f23679b;
    }

    public int hashCode() {
        return (this.f23678a.hashCode() * 31) + this.f23679b;
    }

    @NotNull
    public String toString() {
        return "SilentAuthProviderData(componentName=" + this.f23678a + ", weight=" + this.f23679b + ")";
    }
}
