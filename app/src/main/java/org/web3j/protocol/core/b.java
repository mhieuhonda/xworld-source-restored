package org.web3j.protocol.core;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f37312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f37313b;

    public b(List<l> list, List<? extends m> list2) {
        this.f37312a = list;
        this.f37313b = list2;
    }

    public List<l> getRequests() {
        return this.f37312a;
    }

    public List<? extends m> getResponses() {
        return this.f37313b;
    }
}
