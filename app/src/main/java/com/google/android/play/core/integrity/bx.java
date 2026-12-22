package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class bx implements StandardIntegrityManager.StandardIntegrityTokenProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f18656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f18657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ by f18658c;

    public bx(by byVar, long j10, long j11, int i10) {
        this.f18656a = j10;
        this.f18657b = j11;
        Objects.requireNonNull(byVar);
        this.f18658c = byVar;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider
    public final Task<StandardIntegrityManager.StandardIntegrityToken> request(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
        return this.f18658c.f18659a.d(standardIntegrityTokenRequest, this.f18656a, this.f18657b, 0);
    }
}
