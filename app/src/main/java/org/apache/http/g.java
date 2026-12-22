package org.apache.http;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public interface g extends Iterator {
    @Override // java.util.Iterator
    boolean hasNext();

    d nextHeader();
}
