package androidx.camera.core.impl;

import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f2701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f2702c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2703a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Set f2704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set f2705c;

        public d3 build() {
            return new d3(this.f2703a, this.f2704b, this.f2705c);
        }

        public b forceDisableQuirks(Set<Class<? extends c3>> set) {
            this.f2705c = new HashSet(set);
            return this;
        }

        public b forceEnableQuirks(Set<Class<? extends c3>> set) {
            this.f2704b = new HashSet(set);
            return this;
        }

        public b setEnabledWhenDeviceHasQuirk(boolean z10) {
            this.f2703a = z10;
            return this;
        }
    }

    public static d3 withAllQuirksDisabled() {
        return new b().setEnabledWhenDeviceHasQuirk(false).build();
    }

    public static d3 withDefaultBehavior() {
        return new b().setEnabledWhenDeviceHasQuirk(true).build();
    }

    public static d3 withQuirksForceDisabled(Set<Class<? extends c3>> set) {
        return new b().forceDisableQuirks(set).build();
    }

    public static d3 withQuirksForceEnabled(Set<Class<? extends c3>> set) {
        return new b().forceEnableQuirks(set).build();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d3)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        d3 d3Var = (d3) obj;
        return this.f2700a == d3Var.f2700a && Objects.equals(this.f2701b, d3Var.f2701b) && Objects.equals(this.f2702c, d3Var.f2702c);
    }

    public Set<Class<? extends c3>> getForceDisabledQuirks() {
        return DesugarCollections.unmodifiableSet(this.f2702c);
    }

    public Set<Class<? extends c3>> getForceEnabledQuirks() {
        return DesugarCollections.unmodifiableSet(this.f2701b);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f2700a), this.f2701b, this.f2702c);
    }

    public boolean isEnabledWhenDeviceHasQuirk() {
        return this.f2700a;
    }

    public boolean shouldEnableQuirk(Class<? extends c3> cls, boolean z10) {
        if (this.f2701b.contains(cls)) {
            return true;
        }
        return !this.f2702c.contains(cls) && this.f2700a && z10;
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f2700a + ", forceEnabledQuirks=" + this.f2701b + ", forceDisabledQuirks=" + this.f2702c + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public d3(boolean z10, Set set, Set set2) {
        this.f2700a = z10;
        this.f2701b = set == null ? Collections.EMPTY_SET : new HashSet(set);
        this.f2702c = set2 == null ? Collections.EMPTY_SET : new HashSet(set2);
    }
}
