package io.adjoe.foundation;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: renamed from: io.adjoe.foundation.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1153z0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return nb.h.compareValues(((File) obj).getName(), ((File) obj2).getName());
    }
}
