package com.reown.android.internal.common.crypto.kmr;

import com.reown.android.internal.common.model.MissingKeyException;
import com.reown.android.push.notifications.PushMessagingService;
import com.reown.foundation.common.model.Key;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import q8.b;
import q8.c;
import q8.e;
import v8.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\rJ#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0003\u001a\u00020\u000bH&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u000bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013H&¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010\"\u001a\u00020\u000bH&¢\u0006\u0004\b!\u0010\u001dJ'\u0010)\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH&¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b-\u0010+J\u001f\u00101\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH&¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH&¢\u0006\u0004\b4\u00105¨\u00067À\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/crypto/kmr/KeyManagementRepository;", "", "Lcom/reown/foundation/common/model/Key;", a.DID_METHOD_KEY, "", "tag", "", "setKey", "(Lcom/reown/foundation/common/model/Key;Ljava/lang/String;)V", "removeKeys", "(Ljava/lang/String;)V", "Lq8/c;", "getPublicKey-p9DwDrs", "(Ljava/lang/String;)Ljava/lang/String;", "getPublicKey", "Lcom/reown/android/internal/common/model/SymmetricKey;", "getSymmetricKey-p84wnz8", "getSymmetricKey", "Lkotlin/Pair;", "Lq8/b;", "getKeyPair-wSlyqho", "(Ljava/lang/String;)Lkotlin/Pair;", "getKeyPair", "publicKey", "privateKey", "setKeyPair-TSAVemk", "(Ljava/lang/String;Ljava/lang/String;)V", "setKeyPair", "generateAndStoreEd25519KeyPair-uN_RPug", "()Ljava/lang/String;", "generateAndStoreEd25519KeyPair", "deriveAndStoreEd25519KeyPair--tqZPjU", "deriveAndStoreEd25519KeyPair", "generateAndStoreX25519KeyPair-uN_RPug", "generateAndStoreX25519KeyPair", "Lq8/e;", PushMessagingService.KEY_TOPIC, "self", "peer", "setKeyAgreement-tzQMq24", "(Lq8/e;Ljava/lang/String;Ljava/lang/String;)V", "setKeyAgreement", "getSelfPublicFromKeyAgreement-p9DwDrs", "(Lq8/e;)Ljava/lang/String;", "getSelfPublicFromKeyAgreement", "generateAndStoreSymmetricKey-p84wnz8", "generateAndStoreSymmetricKey", "generateSymmetricKeyFromKeyAgreement-rMsFr_I", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "generateSymmetricKeyFromKeyAgreement", "getTopicFromKey", "(Lcom/reown/foundation/common/model/Key;)Lq8/e;", "generateTopicFromKeyAgreement-V_lFtQw", "(Ljava/lang/String;Ljava/lang/String;)Lq8/e;", "generateTopicFromKeyAgreement", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KeyManagementRepository {
    @NotNull
    /* JADX INFO: renamed from: deriveAndStoreEd25519KeyPair--tqZPjU */
    String mo4225deriveAndStoreEd25519KeyPairtqZPjU(@NotNull String privateKey);

    @NotNull
    /* JADX INFO: renamed from: generateAndStoreEd25519KeyPair-uN_RPug */
    String mo4226generateAndStoreEd25519KeyPairuN_RPug();

    @NotNull
    /* JADX INFO: renamed from: generateAndStoreSymmetricKey-p84wnz8 */
    String mo4227generateAndStoreSymmetricKeyp84wnz8(@NotNull e topic);

    @NotNull
    /* JADX INFO: renamed from: generateAndStoreX25519KeyPair-uN_RPug */
    String mo4228generateAndStoreX25519KeyPairuN_RPug();

    @NotNull
    /* JADX INFO: renamed from: generateSymmetricKeyFromKeyAgreement-rMsFr_I */
    String mo4229generateSymmetricKeyFromKeyAgreementrMsFr_I(@NotNull String self, @NotNull String peer);

    @NotNull
    /* JADX INFO: renamed from: generateTopicFromKeyAgreement-V_lFtQw */
    e mo4230generateTopicFromKeyAgreementV_lFtQw(@NotNull String self, @NotNull String peer);

    @NotNull
    /* JADX INFO: renamed from: getKeyPair-wSlyqho */
    Pair<c, b> mo4231getKeyPairwSlyqho(@NotNull String key);

    @NotNull
    /* JADX INFO: renamed from: getPublicKey-p9DwDrs */
    String mo4232getPublicKeyp9DwDrs(@NotNull String tag);

    @NotNull
    /* JADX INFO: renamed from: getSelfPublicFromKeyAgreement-p9DwDrs */
    String mo4233getSelfPublicFromKeyAgreementp9DwDrs(@NotNull e topic);

    @NotNull
    /* JADX INFO: renamed from: getSymmetricKey-p84wnz8 */
    String mo4234getSymmetricKeyp84wnz8(@NotNull String tag);

    @NotNull
    e getTopicFromKey(@NotNull Key key);

    void removeKeys(@NotNull String tag) throws MissingKeyException;

    void setKey(@NotNull Key key, @NotNull String tag);

    /* JADX INFO: renamed from: setKeyAgreement-tzQMq24 */
    void mo4235setKeyAgreementtzQMq24(@NotNull e topic, @NotNull String self, @NotNull String peer);

    /* JADX INFO: renamed from: setKeyPair-TSAVemk */
    void mo4236setKeyPairTSAVemk(@NotNull String publicKey, @NotNull String privateKey);
}
