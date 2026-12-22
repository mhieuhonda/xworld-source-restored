package org.apache.commons.io.filefilter;

import he.e;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import je.a;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class WildcardFilter extends a implements Serializable {
    private static final long serialVersionUID = -5037645902506953517L;
    private final String[] wildcards;

    public WildcardFilter(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The wildcard must not be null");
        }
        this.wildcards = new String[]{str};
    }

    @Override // je.a, je.d, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        if (file != null && new File(file, str).isDirectory()) {
            return false;
        }
        for (String str2 : this.wildcards) {
            if (e.wildcardMatch(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public WildcardFilter(String... strArr) {
        if (strArr != null) {
            String[] strArr2 = new String[strArr.length];
            this.wildcards = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            return;
        }
        throw new IllegalArgumentException("The wildcard array must not be null");
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        if (file.isDirectory()) {
            return false;
        }
        for (String str : this.wildcards) {
            if (e.wildcardMatch(file.getName(), str)) {
                return true;
            }
        }
        return false;
    }

    public WildcardFilter(List<String> list) {
        if (list != null) {
            this.wildcards = (String[]) list.toArray(d.EMPTY_STRING_ARRAY);
            return;
        }
        throw new IllegalArgumentException("The wildcard list must not be null");
    }
}
