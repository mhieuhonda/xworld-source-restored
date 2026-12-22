package androidx.datastore.preferences;

import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.t0;
import androidx.datastore.preferences.protobuf.u0;

/* JADX INFO: loaded from: classes3.dex */
public interface h extends u0 {
    boolean getBoolean();

    ByteString getBytes();

    @Override // androidx.datastore.preferences.protobuf.u0
    /* synthetic */ t0 getDefaultInstanceForType();

    double getDouble();

    float getFloat();

    int getInteger();

    long getLong();

    String getString();

    ByteString getStringBytes();

    f getStringSet();

    PreferencesProto$Value.ValueCase getValueCase();

    boolean hasBoolean();

    boolean hasBytes();

    boolean hasDouble();

    boolean hasFloat();

    boolean hasInteger();

    boolean hasLong();

    boolean hasString();

    boolean hasStringSet();

    @Override // androidx.datastore.preferences.protobuf.u0
    /* synthetic */ boolean isInitialized();
}
