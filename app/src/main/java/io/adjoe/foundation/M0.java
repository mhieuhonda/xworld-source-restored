package io.adjoe.foundation;

import io.adjoe.monitoring.model.MetricRecord;
import io.adjoe.storage.Storage;
import io.adjoe.utils.TimeKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f26936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f26937b;

    public M0(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f26936a = storage;
        List objectList = storage.getObjectList("sdk-metrics-cache", MetricRecord.class, kotlin.collections.f0.emptyList());
        this.f26937b = objectList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : objectList) {
            if (((MetricRecord) obj).f27322e.compareTo(TimeKt.now().minus(TimeKt.days(7L))) >= 0) {
                arrayList.add(obj);
            }
        }
        this.f26936a.setObjectList("sdk-metrics-cache", arrayList, MetricRecord.class);
        this.f26937b = arrayList;
    }
}
