package org.bouncycastle.util;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public interface r extends j {
    boolean add(String str);

    String get(int i10);

    @Override // org.bouncycastle.util.j, java.lang.Iterable
    /* synthetic */ Iterator iterator();

    int size();

    String[] toStringArray();

    String[] toStringArray(int i10, int i11);
}
