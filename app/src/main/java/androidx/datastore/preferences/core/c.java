package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.collections.c1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f13231a;

        public a(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f13231a = name;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Intrinsics.areEqual(this.f13231a, ((a) obj).f13231a);
            }
            return false;
        }

        @NotNull
        public final String getName() {
            return this.f13231a;
        }

        public int hashCode() {
            return this.f13231a.hashCode();
        }

        @NotNull
        public final b to(Object obj) {
            return new b(this, obj);
        }

        @NotNull
        public String toString() {
            return this.f13231a;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f13232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f13233b;

        public b(@NotNull a key, Object obj) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f13232a = key;
            this.f13233b = obj;
        }

        @NotNull
        public final a getKey$datastore_preferences_core_release() {
            return this.f13232a;
        }

        public final Object getValue$datastore_preferences_core_release() {
            return this.f13233b;
        }
    }

    @NotNull
    public abstract Map<a, Object> asMap();

    public abstract <T> boolean contains(@NotNull a aVar);

    public abstract <T> T get(@NotNull a aVar);

    @NotNull
    public final MutablePreferences toMutablePreferences() {
        return new MutablePreferences(c1.toMutableMap(asMap()), false);
    }

    @NotNull
    public final c toPreferences() {
        return new MutablePreferences(c1.toMutableMap(asMap()), true);
    }
}
