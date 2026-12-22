package org.apache.http.message;

import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public class k implements org.apache.http.g {
    protected final List<org.apache.http.d> allHeaders;
    protected String headerName;
    protected int currentIndex = findNext(-1);
    protected int lastIndex = -1;

    public k(List<org.apache.http.d> list, String str) {
        this.allHeaders = (List) jf.a.notNull(list, "Header list");
        this.headerName = str;
    }

    public boolean filterHeader(int i10) {
        if (this.headerName == null) {
            return true;
        }
        return this.headerName.equalsIgnoreCase(this.allHeaders.get(i10).getName());
    }

    public int findNext(int i10) {
        if (i10 < -1) {
            return -1;
        }
        int size = this.allHeaders.size() - 1;
        boolean zFilterHeader = false;
        while (!zFilterHeader && i10 < size) {
            i10++;
            zFilterHeader = filterHeader(i10);
        }
        if (zFilterHeader) {
            return i10;
        }
        return -1;
    }

    @Override // org.apache.http.g, java.util.Iterator
    public boolean hasNext() {
        return this.currentIndex >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return nextHeader();
    }

    @Override // org.apache.http.g
    public org.apache.http.d nextHeader() throws NoSuchElementException {
        int i10 = this.currentIndex;
        if (i10 < 0) {
            throw new NoSuchElementException("Iteration already finished.");
        }
        this.lastIndex = i10;
        this.currentIndex = findNext(i10);
        return this.allHeaders.get(i10);
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        jf.b.check(this.lastIndex >= 0, "No header to remove");
        this.allHeaders.remove(this.lastIndex);
        this.lastIndex = -1;
        this.currentIndex--;
    }
}
