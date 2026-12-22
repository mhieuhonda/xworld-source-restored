package com.tapjoy.internal;

import com.tapjoy.internal.g6;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class w5 extends g6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Map<String, String> f23351g = DesugarCollections.unmodifiableMap(new HashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g6.a f23352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g6.a f23353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g6.a f23354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g6.a f23355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g6.a f23356f;

    public w5() {
        g6.a aVar = new g6.a(this, "BuildConfig");
        this.f22692a.add(aVar);
        this.f23352b = aVar;
        g6.a aVar2 = new g6.a(this, "ServerFinal");
        this.f22692a.add(aVar2);
        this.f23353c = aVar2;
        g6.a aVar3 = new g6.a(this, "AppRuntime");
        this.f22692a.add(aVar3);
        this.f23354d = aVar3;
        aVar3.f22693a = new ConcurrentHashMap();
        g6.a aVar4 = new g6.a(this, "ConnectFlags");
        this.f22692a.add(aVar4);
        this.f23355e = aVar4;
        g6.a aVar5 = new g6.a(this, "ServerDefault");
        this.f22692a.add(aVar5);
        this.f23356f = aVar5;
        g6.a aVar6 = new g6.a(this, "SDKDefault");
        this.f22692a.add(aVar6);
        HashMap map = new HashMap();
        map.put("placement_request_content_retry_timeout", -1);
        map.put("placement_request_content_retry_backoff", Arrays.asList(0L, 500L, 10000L, Double.valueOf(2.0d)));
        aVar6.f22693a = map;
    }

    public void a(Map map) {
        Map<String, Object> map2;
        Map<String, Object> map3;
        if (map != null) {
            map2 = (Map) map.get("final");
            map3 = (Map) map.get("default");
        } else {
            map2 = null;
            map3 = null;
        }
        this.f23353c.f22693a = map2;
        this.f23356f.f22693a = map3;
        setChanged();
    }

    public void a(Hashtable<String, ?> hashtable) {
        HashMap map = new HashMap();
        for (Map.Entry entry : DesugarCollections.bridge_synchronizedSet(hashtable.entrySet(), hashtable)) {
            String str = f23351g.get(entry.getKey());
            if (str == null) {
                str = (String) entry.getKey();
            }
            this.f23354d.f22693a.remove(str);
            map.put(str, entry.getValue());
        }
        this.f23355e.f22693a = map;
        setChanged();
    }
}
