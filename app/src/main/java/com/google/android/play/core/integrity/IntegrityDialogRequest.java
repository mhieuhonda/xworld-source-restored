package com.google.android.play.core.integrity;

import android.app.Activity;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IntegrityDialogRequest {

    public static abstract class Builder {
        public abstract IntegrityDialogRequest build();

        public abstract Builder setActivity(Activity activity);

        public abstract Builder setIntegrityResponse(IntegrityResponse integrityResponse);

        public abstract Builder setTypeCode(int i10);
    }

    public static abstract class IntegrityResponse {

        public static final class ExceptionDetails extends IntegrityResponse {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IntegrityServiceException f18533a;

            public ExceptionDetails(IntegrityServiceException integrityServiceException) {
                super(null);
                integrityServiceException.getClass();
                this.f18533a = integrityServiceException;
            }

            @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.IntegrityResponse
            public final void a(boolean z10) {
                this.f18533a.a(true);
            }

            @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.IntegrityResponse
            public final boolean b(int i10) {
                if (i10 == 4 || i10 == 5) {
                    return this.f18533a.b();
                }
                return false;
            }
        }

        public static final class TokenResponse extends IntegrityResponse {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IntegrityTokenResponse f18534a;

            public TokenResponse(IntegrityTokenResponse integrityTokenResponse) {
                super(null);
                integrityTokenResponse.getClass();
                this.f18534a = integrityTokenResponse;
            }

            @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.IntegrityResponse
            public final void a(boolean z10) {
                IntegrityTokenResponse integrityTokenResponse = this.f18534a;
                if (integrityTokenResponse instanceof av) {
                    ((av) integrityTokenResponse).b(true);
                }
            }

            @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.IntegrityResponse
            public final boolean b(int i10) {
                IntegrityTokenResponse integrityTokenResponse = this.f18534a;
                if (integrityTokenResponse instanceof av) {
                    return ((av) integrityTokenResponse).c();
                }
                return false;
            }

            public final IntegrityTokenResponse c() {
                return this.f18534a;
            }
        }

        private IntegrityResponse() {
            throw null;
        }

        public abstract void a(boolean z10);

        public abstract boolean b(int i10);

        public /* synthetic */ IntegrityResponse(af afVar) {
        }
    }

    public static Builder builder() {
        return new c();
    }

    public abstract Activity activity();

    public abstract IntegrityResponse integrityResponse();

    public abstract int typeCode();
}
