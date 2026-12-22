package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.t0;
import androidx.datastore.preferences.protobuf.u0;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface e extends u0 {
    boolean containsPreferences(String str);

    @Override // androidx.datastore.preferences.protobuf.u0
    /* synthetic */ t0 getDefaultInstanceForType();

    @Deprecated
    Map<String, PreferencesProto$Value> getPreferences();

    int getPreferencesCount();

    Map<String, PreferencesProto$Value> getPreferencesMap();

    PreferencesProto$Value getPreferencesOrDefault(String str, PreferencesProto$Value preferencesProto$Value);

    PreferencesProto$Value getPreferencesOrThrow(String str);

    @Override // androidx.datastore.preferences.protobuf.u0
    /* synthetic */ boolean isInitialized();
}
