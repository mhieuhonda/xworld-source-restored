package org.apache.http.cookie;

import bf.c;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class CookiePathComparator implements Serializable, Comparator<c> {
    public static final CookiePathComparator INSTANCE = new CookiePathComparator();
    private static final long serialVersionUID = 7523645369616405818L;

    private String normalizePath(c cVar) {
        String path = cVar.getPath();
        if (path == null) {
            path = "/";
        }
        if (path.endsWith("/")) {
            return path;
        }
        return path + '/';
    }

    @Override // java.util.Comparator
    public int compare(c cVar, c cVar2) {
        String strNormalizePath = normalizePath(cVar);
        String strNormalizePath2 = normalizePath(cVar2);
        if (strNormalizePath.equals(strNormalizePath2)) {
            return 0;
        }
        if (strNormalizePath.startsWith(strNormalizePath2)) {
            return -1;
        }
        return strNormalizePath2.startsWith(strNormalizePath) ? 1 : 0;
    }
}
