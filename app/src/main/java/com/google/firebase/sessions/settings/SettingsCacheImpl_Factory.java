package com.google.firebase.sessions.settings;

import androidx.datastore.core.h;
import com.google.firebase.sessions.TimeProvider;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import jb.a;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
public final class SettingsCacheImpl_Factory implements Factory<SettingsCacheImpl> {
    private final a backgroundDispatcherProvider;
    private final a sessionConfigsDataStoreProvider;
    private final a timeProvider;

    public SettingsCacheImpl_Factory(a aVar, a aVar2, a aVar3) {
        this.backgroundDispatcherProvider = aVar;
        this.timeProvider = aVar2;
        this.sessionConfigsDataStoreProvider = aVar3;
    }

    public static SettingsCacheImpl_Factory create(a aVar, a aVar2, a aVar3) {
        return new SettingsCacheImpl_Factory(aVar, aVar2, aVar3);
    }

    public static SettingsCacheImpl newInstance(CoroutineContext coroutineContext, TimeProvider timeProvider, h hVar) {
        return new SettingsCacheImpl(coroutineContext, timeProvider, hVar);
    }

    @Override // com.google.firebase.sessions.dagger.internal.Factory, com.google.firebase.sessions.dagger.internal.Provider, jb.a
    public SettingsCacheImpl get() {
        return newInstance((CoroutineContext) this.backgroundDispatcherProvider.get(), (TimeProvider) this.timeProvider.get(), (h) this.sessionConfigsDataStoreProvider.get());
    }
}
