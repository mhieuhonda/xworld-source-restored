package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final int a(androidx.compose.runtime.collection.b bVar, int i10) {
        int size = bVar.getSize() - 1;
        int i11 = 0;
        while (i11 < size) {
            int i12 = ((size - i11) / 2) + i11;
            int startIndex = ((c.a) bVar.getContent()[i12]).getStartIndex();
            if (startIndex != i10) {
                if (startIndex < i10) {
                    i11 = i12 + 1;
                    if (i10 < ((c.a) bVar.getContent()[i11]).getStartIndex()) {
                    }
                } else {
                    size = i12 - 1;
                }
            }
            return i12;
        }
        return i11;
    }
}
