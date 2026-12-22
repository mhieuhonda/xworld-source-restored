package org.slf4j.helpers;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes7.dex */
public class j implements hk.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f36569a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f36570b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedBlockingQueue f36571c = new LinkedBlockingQueue();

    public void clear() {
        this.f36570b.clear();
        this.f36571c.clear();
    }

    public LinkedBlockingQueue<org.slf4j.event.e> getEventQueue() {
        return this.f36571c;
    }

    @Override // hk.a
    public synchronized hk.d getLogger(String str) {
        i iVar;
        iVar = (i) this.f36570b.get(str);
        if (iVar == null) {
            iVar = new i(str, this.f36571c, this.f36569a);
            this.f36570b.put(str, iVar);
        }
        return iVar;
    }

    public List<String> getLoggerNames() {
        return new ArrayList(this.f36570b.keySet());
    }

    public List<i> getLoggers() {
        return new ArrayList(this.f36570b.values());
    }

    public void postInitialization() {
        this.f36569a = true;
    }
}
