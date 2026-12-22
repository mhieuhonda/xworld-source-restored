package com.tapjoy.internal;

import com.tapjoy.internal.r3;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q3 extends r3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet<String> f23097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f23098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23099e;

    public q3(r3.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(bVar);
        this.f23097c = new HashSet<>(hashSet);
        this.f23098d = jSONObject;
        this.f23099e = j10;
    }
}
