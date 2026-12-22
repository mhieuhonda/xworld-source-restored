package com.reown.android.internal.common.jwt.clientid;

import android.content.SharedPreferences;
import com.reown.android.internal.common.di.CoreNetworkModuleKt;
import com.reown.android.internal.common.jwt.clientid.GenerateJwtStoreClientIdUseCase;
import com.reown.android.utils.ExtensionsKt;
import com.reown.foundation.crypto.data.repository.ClientIdJwtRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/reown/android/internal/common/jwt/clientid/GenerateJwtStoreClientIdUseCase;", "", "clientIdJwtRepository", "Lcom/reown/foundation/crypto/data/repository/ClientIdJwtRepository;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Lcom/reown/foundation/crypto/data/repository/ClientIdJwtRepository;Landroid/content/SharedPreferences;)V", "invoke", "", "relayUrl", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenerateJwtStoreClientIdUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenerateJwtStoreClientIdUseCase.kt\ncom/reown/android/internal/common/jwt/clientid/GenerateJwtStoreClientIdUseCase\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,22:1\n39#2,12:23\n*S KotlinDebug\n*F\n+ 1 GenerateJwtStoreClientIdUseCase.kt\ncom/reown/android/internal/common/jwt/clientid/GenerateJwtStoreClientIdUseCase\n*L\n18#1:23,12\n*E\n"})
public final class GenerateJwtStoreClientIdUseCase {

    @NotNull
    private final ClientIdJwtRepository clientIdJwtRepository;

    @NotNull
    private final SharedPreferences sharedPreferences;

    public GenerateJwtStoreClientIdUseCase(@NotNull ClientIdJwtRepository clientIdJwtRepository, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(clientIdJwtRepository, "clientIdJwtRepository");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.clientIdJwtRepository = clientIdJwtRepository;
        this.sharedPreferences = sharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(GenerateJwtStoreClientIdUseCase generateJwtStoreClientIdUseCase, String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        SharedPreferences.Editor editorEdit = generateJwtStoreClientIdUseCase.sharedPreferences.edit();
        editorEdit.putString(CoreNetworkModuleKt.KEY_CLIENT_ID, clientId);
        editorEdit.apply();
        return Unit.INSTANCE;
    }

    @NotNull
    public final String invoke(@NotNull String relayUrl) {
        Intrinsics.checkNotNullParameter(relayUrl, "relayUrl");
        return this.clientIdJwtRepository.generateJWT(ExtensionsKt.strippedUrl(relayUrl), new Function1() { // from class: j8.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GenerateJwtStoreClientIdUseCase.invoke$lambda$1(this.f29696a, (String) obj);
            }
        });
    }
}
