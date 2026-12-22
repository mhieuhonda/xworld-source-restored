package org.apache.commons.io.file;

import ie.h;

/* JADX INFO: loaded from: classes7.dex */
public enum StandardDeleteOption implements h {
    OVERRIDE_READ_ONLY;

    public static boolean overrideReadOnly(h[] hVarArr) {
        if (hVarArr != null && hVarArr.length != 0) {
            for (h hVar : hVarArr) {
                if (hVar == OVERRIDE_READ_ONLY) {
                    return true;
                }
            }
        }
        return false;
    }
}
