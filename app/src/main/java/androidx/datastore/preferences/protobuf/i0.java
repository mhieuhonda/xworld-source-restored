package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface i0 {
    void makeImmutableListAt(Object obj, long j10);

    <L> void mergeListsAt(Object obj, Object obj2, long j10);

    <L> List<L> mutableListAt(Object obj, long j10);
}
