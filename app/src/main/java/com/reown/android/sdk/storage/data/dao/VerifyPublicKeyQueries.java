package com.reown.android.sdk.storage.data.dao;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\r\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/VerifyPublicKeyQueries;", "Lapp/cash/sqldelight/m;", "Lv6/d;", "driver", "<init>", "(Lv6/d;)V", "", o5.a.GPS_DIRECTION_TRUE, "Lkotlin/Function2;", "", "", "mapper", "Lapp/cash/sqldelight/c;", "getKey", "(Lkotlin/jvm/functions/Function2;)Lapp/cash/sqldelight/c;", "Lcom/reown/android/sdk/storage/data/dao/VerifyPublicKey;", "()Lapp/cash/sqldelight/c;", v8.a.DID_METHOD_KEY, "expires_at", "", "upsertKey", "(Ljava/lang/String;J)V", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VerifyPublicKeyQueries extends app.cash.sqldelight.m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyPublicKeyQueries(@NotNull v6.d driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getKey$lambda$0(Function2 function2, v6.c cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        Long l10 = cursor.getLong(1);
        Intrinsics.checkNotNull(l10);
        return function2.invoke(string, l10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VerifyPublicKey getKey$lambda$1(String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new VerifyPublicKey(key, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit upsertKey$lambda$2(String str, long j10, v6.e execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, str);
        execute.bindLong(1, Long.valueOf(j10));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit upsertKey$lambda$3(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("VerifyPublicKey");
        return Unit.INSTANCE;
    }

    @NotNull
    public final <T> app.cash.sqldelight.c getKey(@NotNull final Function2<? super String, ? super Long, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return app.cash.sqldelight.d.Query(-962554474, new String[]{"VerifyPublicKey"}, getDriver(), "VerifyPublicKey.sq", "getKey", "SELECT key, expires_at\nFROM VerifyPublicKey", new Function1() { // from class: com.reown.android.sdk.storage.data.dao.i2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VerifyPublicKeyQueries.getKey$lambda$0(mapper, (v6.c) obj);
            }
        });
    }

    public final void upsertKey(@NotNull final String key, final long expires_at) {
        Intrinsics.checkNotNullParameter(key, "key");
        getDriver().execute(66605347, "INSERT OR REPLACE INTO VerifyPublicKey(key, expires_at)\nVALUES (?, ?)", 2, new Function1() { // from class: com.reown.android.sdk.storage.data.dao.j2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VerifyPublicKeyQueries.upsertKey$lambda$2(key, expires_at, (v6.e) obj);
            }
        });
        notifyQueries(66605347, new Function1() { // from class: com.reown.android.sdk.storage.data.dao.k2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VerifyPublicKeyQueries.upsertKey$lambda$3((Function1) obj);
            }
        });
    }

    @NotNull
    public final app.cash.sqldelight.c getKey() {
        return getKey(new Function2() { // from class: com.reown.android.sdk.storage.data.dao.l2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VerifyPublicKeyQueries.getKey$lambda$1((String) obj, ((Long) obj2).longValue());
            }
        });
    }
}
