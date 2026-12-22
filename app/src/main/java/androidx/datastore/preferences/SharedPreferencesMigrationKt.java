package androidx.datastore.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.migrations.SharedPreferencesMigration;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ub.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SharedPreferencesMigrationKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f13225a = new LinkedHashSet();

    @NotNull
    public static final SharedPreferencesMigration SharedPreferencesMigration(@NotNull Context context, @NotNull String sharedPreferencesName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        return SharedPreferencesMigration$default(context, sharedPreferencesName, null, 4, null);
    }

    public static /* synthetic */ SharedPreferencesMigration SharedPreferencesMigration$default(Function0 function0, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            set = f13225a;
        }
        return SharedPreferencesMigration((Function0<? extends SharedPreferences>) function0, (Set<String>) set);
    }

    public static final n a() {
        return new SharedPreferencesMigrationKt$getMigrationFunction$1(null);
    }

    public static final Function2 b(Set set) {
        return new SharedPreferencesMigrationKt$getShouldRunMigration$1(set, null);
    }

    @NotNull
    public static final Set<String> getMIGRATE_ALL_KEYS() {
        return f13225a;
    }

    @NotNull
    public static final SharedPreferencesMigration SharedPreferencesMigration(@NotNull Function0<? extends SharedPreferences> produceSharedPreferences) {
        Intrinsics.checkNotNullParameter(produceSharedPreferences, "produceSharedPreferences");
        return SharedPreferencesMigration$default(produceSharedPreferences, null, 2, null);
    }

    @NotNull
    public static final SharedPreferencesMigration SharedPreferencesMigration(@NotNull Function0<? extends SharedPreferences> produceSharedPreferences, @NotNull Set<String> keysToMigrate) {
        Intrinsics.checkNotNullParameter(produceSharedPreferences, "produceSharedPreferences");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        if (keysToMigrate == f13225a) {
            return new SharedPreferencesMigration(produceSharedPreferences, (Set) null, b(keysToMigrate), a(), 2, (DefaultConstructorMarker) null);
        }
        return new SharedPreferencesMigration(produceSharedPreferences, keysToMigrate, (Function2<Object, ? super kotlin.coroutines.e<? super Boolean>, ? extends Object>) b(keysToMigrate), a());
    }

    public static /* synthetic */ SharedPreferencesMigration SharedPreferencesMigration$default(Context context, String str, Set set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = f13225a;
        }
        return SharedPreferencesMigration(context, str, set);
    }

    @NotNull
    public static final SharedPreferencesMigration SharedPreferencesMigration(@NotNull Context context, @NotNull String sharedPreferencesName, @NotNull Set<String> keysToMigrate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        if (keysToMigrate == f13225a) {
            return new SharedPreferencesMigration(context, sharedPreferencesName, null, b(keysToMigrate), a(), 4, null);
        }
        return new SharedPreferencesMigration(context, sharedPreferencesName, keysToMigrate, b(keysToMigrate), a());
    }
}
