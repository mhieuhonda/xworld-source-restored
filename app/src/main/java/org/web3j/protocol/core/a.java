package org.web3j.protocol.core;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.web3j.protocol.g f37310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f37311b = new ArrayList();

    public a(org.web3j.protocol.g gVar) {
        this.f37310a = gVar;
    }

    public a add(l lVar) {
        this.f37311b.add(lVar);
        return this;
    }

    public List<l> getRequests() {
        return this.f37311b;
    }

    public b send() throws IOException {
        return this.f37310a.sendBatch(this);
    }

    public CompletableFuture<b> sendAsync() {
        return this.f37310a.sendBatchAsync(this);
    }
}
