package androidx.credentials.provider;

import android.os.Bundle;
import androidx.credentials.l1;
import androidx.credentials.p1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f13031c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final u createFrom$credentials_release(@NotNull String id2, @NotNull String type, @NotNull Bundle candidateQueryData) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
            return Intrinsics.areEqual(type, l1.TYPE_PASSWORD_CREDENTIAL) ? y.Companion.createFrom$credentials_release(candidateQueryData, id2) : Intrinsics.areEqual(type, p1.TYPE_PUBLIC_KEY_CREDENTIAL) ? z.Companion.createFrom$credentials_release(candidateQueryData, id2) : new x(id2, type, candidateQueryData);
        }

        public a() {
        }
    }

    public u(@NotNull String id2, @NotNull String type, @NotNull Bundle candidateQueryData) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
        this.f13029a = id2;
        this.f13030b = type;
        this.f13031c = candidateQueryData;
    }

    @NotNull
    public final Bundle getCandidateQueryData() {
        return this.f13031c;
    }

    @NotNull
    public final String getId() {
        return this.f13029a;
    }

    @NotNull
    public final String getType() {
        return this.f13030b;
    }
}
