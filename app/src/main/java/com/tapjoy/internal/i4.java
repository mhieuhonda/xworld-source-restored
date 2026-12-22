package com.tapjoy.internal;

import com.tapjoy.FiveRocksIntegration;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJPlacement;

/* JADX INFO: loaded from: classes6.dex */
public class i4 implements l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f22742a;

    public class a implements TJActionRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22743a;

        public a(i4 i4Var, String str) {
            this.f22743a = str;
        }

        @Override // com.tapjoy.TJActionRequest
        public void cancelled() {
        }

        @Override // com.tapjoy.TJActionRequest
        public void completed() {
        }

        @Override // com.tapjoy.TJActionRequest
        public String getRequestId() {
            return this.f22743a;
        }

        @Override // com.tapjoy.TJActionRequest
        public String getToken() {
            return null;
        }
    }

    public class b implements TJActionRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f22745b;

        public b(i4 i4Var, String str, String str2) {
            this.f22744a = str;
            this.f22745b = str2;
        }

        @Override // com.tapjoy.TJActionRequest
        public void cancelled() {
        }

        @Override // com.tapjoy.TJActionRequest
        public void completed() {
        }

        @Override // com.tapjoy.TJActionRequest
        public String getRequestId() {
            return this.f22744a;
        }

        @Override // com.tapjoy.TJActionRequest
        public String getToken() {
            return this.f22745b;
        }
    }

    public i4(j4 j4Var, String str) {
        this.f22742a = str;
    }

    public void a(String str, String str2) {
        TJPlacement tJPlacement;
        synchronized (FiveRocksIntegration.f21880a) {
            tJPlacement = FiveRocksIntegration.f21880a.get(this.f22742a);
        }
        if (tJPlacement == null || tJPlacement.a() == null) {
            return;
        }
        tJPlacement.a().onPurchaseRequest(tJPlacement, new a(this, str), str2);
    }

    public void a(String str, String str2, int i10, String str3) {
        TJPlacement tJPlacement;
        synchronized (FiveRocksIntegration.f21880a) {
            tJPlacement = FiveRocksIntegration.f21880a.get(this.f22742a);
        }
        if (tJPlacement == null || tJPlacement.a() == null) {
            return;
        }
        tJPlacement.a().onRewardRequest(tJPlacement, new b(this, str, str3), str2, i10);
    }
}
