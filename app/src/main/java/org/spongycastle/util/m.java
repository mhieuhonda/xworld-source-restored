package org.spongycastle.util;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public interface m extends g {
    boolean add(String str);

    String get(int i10);

    @Override // org.spongycastle.util.g, java.lang.Iterable
    /* synthetic */ Iterator iterator();

    int size();

    String[] toStringArray();

    String[] toStringArray(int i10, int i11);
}
