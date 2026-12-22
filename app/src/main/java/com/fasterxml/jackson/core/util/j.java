package com.fasterxml.jackson.core.util;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18018a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f18019b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReferenceQueue f18020c = new ReferenceQueue();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f18021a = new j();
    }

    public static j instance() {
        return a.f18021a;
    }

    public final void a() {
        while (true) {
            SoftReference softReference = (SoftReference) this.f18020c.poll();
            if (softReference == null) {
                return;
            } else {
                this.f18019b.remove(softReference);
            }
        }
    }

    public int releaseBuffers() {
        int i10;
        synchronized (this.f18018a) {
            try {
                a();
                Iterator it = this.f18019b.keySet().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    ((SoftReference) it.next()).clear();
                    i10++;
                }
                this.f18019b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    public SoftReference<com.fasterxml.jackson.core.util.a> wrapAndTrack(com.fasterxml.jackson.core.util.a aVar) {
        SoftReference<com.fasterxml.jackson.core.util.a> softReference = new SoftReference<>(aVar, this.f18020c);
        this.f18019b.put(softReference, Boolean.TRUE);
        a();
        return softReference;
    }
}
