package com.tapjoy;

import com.tapjoy.internal.e6;

/* JADX INFO: loaded from: classes6.dex */
public class TJPrivacyPolicy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TJPrivacyPolicy f22130a = new TJPrivacyPolicy();

    public static TJPrivacyPolicy getInstance() {
        return f22130a;
    }

    public void setBelowConsentAge(boolean z10) {
        e6.f22605h.a(z10);
    }

    public void setSubjectToGDPR(boolean z10) {
        e6.f22605h.b(z10);
    }

    public void setUSPrivacy(String str) {
        e6.f22605h.a(str);
    }

    public void setUserConsent(String str) {
        e6.f22605h.b(str);
    }
}
