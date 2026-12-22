package com.vk.id.internal.auth.app;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f23680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23681b;

    public c(@NotNull ComponentName componentName, int i10) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.f23680a = componentName;
        this.f23681b = i10;
    }

    public static /* synthetic */ c copy$default(c cVar, ComponentName componentName, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            componentName = cVar.f23680a;
        }
        if ((i11 & 2) != 0) {
            i10 = cVar.f23681b;
        }
        return cVar.copy(componentName, i10);
    }

    @NotNull
    public final ComponentName component1() {
        return this.f23680a;
    }

    public final int component2() {
        return this.f23681b;
    }

    @NotNull
    public final c copy(@NotNull ComponentName componentName, int i10) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        return new c(componentName, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f23680a, cVar.f23680a) && this.f23681b == cVar.f23681b;
    }

    @NotNull
    public final ComponentName getComponentName() {
        return this.f23680a;
    }

    public final int getWeight() {
        return this.f23681b;
    }

    public int hashCode() {
        return (this.f23680a.hashCode() * 31) + this.f23681b;
    }

    @NotNull
    public String toString() {
        return "VkAuthProviderInfo(componentName=" + this.f23680a + ", weight=" + this.f23681b + ")";
    }
}
