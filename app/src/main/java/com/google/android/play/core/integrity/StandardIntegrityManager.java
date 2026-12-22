package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public interface StandardIntegrityManager {

    public static abstract class PrepareIntegrityTokenRequest {

        public static abstract class Builder {
            public abstract PrepareIntegrityTokenRequest build();

            public abstract Builder setCloudProjectNumber(long j10);
        }

        public static Builder builder() {
            i iVar = new i();
            iVar.a(0);
            return iVar;
        }

        public abstract int a();

        public abstract long b();

        public abstract String c();
    }

    public static abstract class StandardIntegrityDialogRequest {

        public static abstract class Builder {
            public abstract StandardIntegrityDialogRequest build();

            public abstract Builder setActivity(Activity activity);

            public abstract Builder setStandardIntegrityResponse(StandardIntegrityResponse standardIntegrityResponse);

            public abstract Builder setTypeCode(int i10);
        }

        public static abstract class StandardIntegrityResponse {

            public static final class ExceptionDetails extends StandardIntegrityResponse {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final StandardIntegrityException f18543a;

                public ExceptionDetails(StandardIntegrityException standardIntegrityException) {
                    super(null);
                    standardIntegrityException.getClass();
                    this.f18543a = standardIntegrityException;
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final void a(boolean z10) {
                    this.f18543a.a(true);
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final boolean b(int i10) {
                    if (i10 == 4 || i10 == 5) {
                        return this.f18543a.b();
                    }
                    return false;
                }

                public StandardIntegrityException getException() {
                    return this.f18543a;
                }
            }

            public static final class TokenResponse extends StandardIntegrityResponse {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final StandardIntegrityToken f18544a;

                public TokenResponse(StandardIntegrityToken standardIntegrityToken) {
                    super(null);
                    standardIntegrityToken.getClass();
                    this.f18544a = standardIntegrityToken;
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final void a(boolean z10) {
                    StandardIntegrityToken standardIntegrityToken = this.f18544a;
                    if (standardIntegrityToken instanceof bw) {
                        ((bw) standardIntegrityToken).b(true);
                    }
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final boolean b(int i10) {
                    StandardIntegrityToken standardIntegrityToken = this.f18544a;
                    if (standardIntegrityToken instanceof bw) {
                        return ((bw) standardIntegrityToken).c();
                    }
                    return false;
                }

                public StandardIntegrityToken getToken() {
                    return this.f18544a;
                }
            }

            private StandardIntegrityResponse() {
                throw null;
            }

            public abstract void a(boolean z10);

            public abstract boolean b(int i10);

            public /* synthetic */ StandardIntegrityResponse(bc bcVar) {
            }
        }

        public static Builder builder() {
            return new l();
        }

        public abstract Activity activity();

        public abstract StandardIntegrityResponse standardIntegrityResponse();

        public abstract int typeCode();
    }

    public static abstract class StandardIntegrityToken {
        @Deprecated
        public abstract Task<Integer> showDialog(Activity activity, int i10);

        public abstract String token();
    }

    public interface StandardIntegrityTokenProvider {
        Task<StandardIntegrityToken> request(StandardIntegrityTokenRequest standardIntegrityTokenRequest);
    }

    public static abstract class StandardIntegrityTokenRequest {

        public static abstract class Builder {
            public abstract StandardIntegrityTokenRequest build();

            public abstract Builder setRequestHash(String str);

            public abstract Builder setVerdictOptOut(Set<Integer> set);
        }

        public static Builder builder() {
            o oVar = new o();
            oVar.setVerdictOptOut(com.google.android.play.integrity.internal.aq.h());
            return oVar;
        }

        public abstract String requestHash();

        public abstract Set<Integer> verdictOptOut();
    }

    Task<StandardIntegrityTokenProvider> prepareIntegrityToken(PrepareIntegrityTokenRequest prepareIntegrityTokenRequest);

    Task<Integer> showDialog(StandardIntegrityDialogRequest standardIntegrityDialogRequest);
}
