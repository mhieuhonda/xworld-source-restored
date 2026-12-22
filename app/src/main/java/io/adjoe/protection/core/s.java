package io.adjoe.protection.core;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    public static class a implements Iterator<v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UsageEvents f27479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private v f27480b = a();

        public a(@NonNull UsageEvents usageEvents) {
            this.f27479a = usageEvents;
        }

        private v a() {
            v vVar = null;
            while (vVar == null && this.f27479a.hasNextEvent()) {
                UsageEvents.Event event = new UsageEvents.Event();
                this.f27479a.getNextEvent(event);
                String packageName = event.getPackageName();
                switch (event.getEventType()) {
                    case 12:
                        if (w.a(packageName)) {
                            vVar = new v(event.getPackageName(), event.getTimeStamp());
                        }
                        break;
                }
            }
            return vVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f27480b != null;
        }

        @Override // java.util.Iterator
        public final v next() {
            v vVar = this.f27480b;
            if (vVar == null) {
                return null;
            }
            this.f27480b = a();
            return vVar;
        }
    }

    public static Set<x> a(Context context) {
        if (t.a(context)) {
            return Collections.EMPTY_SET;
        }
        UsageStatsManager usageStatsManager = (UsageStatsManager) ContextCompat.getSystemService(context, UsageStatsManager.class);
        if (usageStatsManager == null) {
            return Collections.EMPTY_SET;
        }
        Map<String, UsageStats> mapQueryAndAggregateUsageStats = usageStatsManager.queryAndAggregateUsageStats(System.currentTimeMillis() - 14400000, System.currentTimeMillis());
        HashSet hashSet = new HashSet(mapQueryAndAggregateUsageStats.size());
        for (Map.Entry<String, UsageStats> entry : mapQueryAndAggregateUsageStats.entrySet()) {
            String key = entry.getKey();
            if (w.a(key)) {
                hashSet.add(new x(key, entry.getValue().getLastTimeUsed()));
            }
        }
        Collection<? extends x> collectionA = i.a(new a(usageStatsManager.queryEvents(System.currentTimeMillis() - 14400000, System.currentTimeMillis())));
        HashSet hashSet2 = new HashSet(collectionA.size() + hashSet.size());
        hashSet2.addAll(hashSet);
        hashSet2.addAll(collectionA);
        return DesugarCollections.unmodifiableSet(hashSet2);
    }
}
