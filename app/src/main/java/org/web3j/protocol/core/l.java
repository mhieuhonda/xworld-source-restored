package org.web3j.protocol.core;

import io.reactivex.Flowable;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static AtomicLong f37327g = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f37330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f37331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.web3j.protocol.g f37332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Class f37333f;

    public l() {
        this.f37328a = "2.0";
    }

    public Flowable<m> flowable() {
        return new j(new Callable() { // from class: org.web3j.protocol.core.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f37326a.send();
            }
        }).flowable();
    }

    public long getId() {
        return this.f37331d;
    }

    public String getJsonrpc() {
        return this.f37328a;
    }

    public String getMethod() {
        return this.f37329b;
    }

    public List<Object> getParams() {
        return this.f37330c;
    }

    @com.fasterxml.jackson.annotation.m
    public Class<m> getResponseType() {
        return this.f37333f;
    }

    public m send() throws IOException {
        return this.f37332e.send(this, this.f37333f);
    }

    public CompletableFuture<m> sendAsync() {
        return this.f37332e.sendAsync(this, this.f37333f);
    }

    public void setId(long j10) {
        this.f37331d = j10;
    }

    public void setJsonrpc(String str) {
        this.f37328a = str;
    }

    public void setMethod(String str) {
        this.f37329b = str;
    }

    public void setParams(List<Object> list) {
        this.f37330c = list;
    }

    public l(String str, List<Object> list, org.web3j.protocol.g gVar, Class<m> cls) {
        this.f37328a = "2.0";
        this.f37329b = str;
        this.f37330c = list;
        this.f37331d = f37327g.getAndIncrement();
        this.f37332e = gVar;
        this.f37333f = cls;
    }
}
