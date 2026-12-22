package androidx.privacysandbox.ads.adservices.topics;

import j$.util.Objects;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f14566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f14568c;

    public a(@NotNull byte[] encryptedTopic, @NotNull String keyIdentifier, @NotNull byte[] encapsulatedKey) {
        Intrinsics.checkNotNullParameter(encryptedTopic, "encryptedTopic");
        Intrinsics.checkNotNullParameter(keyIdentifier, "keyIdentifier");
        Intrinsics.checkNotNullParameter(encapsulatedKey, "encapsulatedKey");
        this.f14566a = encryptedTopic;
        this.f14567b = keyIdentifier;
        this.f14568c = encapsulatedKey;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Arrays.equals(this.f14566a, aVar.f14566a) && this.f14567b.contentEquals(aVar.f14567b) && Arrays.equals(this.f14568c, aVar.f14568c);
    }

    @NotNull
    public final byte[] getEncapsulatedKey() {
        return this.f14568c;
    }

    @NotNull
    public final byte[] getEncryptedTopic() {
        return this.f14566a;
    }

    @NotNull
    public final String getKeyIdentifier() {
        return this.f14567b;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(Arrays.hashCode(this.f14566a)), this.f14567b, Integer.valueOf(Arrays.hashCode(this.f14568c)));
    }

    @NotNull
    public String toString() {
        return "EncryptedTopic { " + ("EncryptedTopic=" + kotlin.text.z.decodeToString(this.f14566a) + ", KeyIdentifier=" + this.f14567b + ", EncapsulatedKey=" + kotlin.text.z.decodeToString(this.f14568c) + " }");
    }
}
