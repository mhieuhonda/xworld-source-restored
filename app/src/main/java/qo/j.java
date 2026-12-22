package qo;

import java.io.File;
import java.io.FilenameFilter;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        int i10 = LogUtils.V;
        return str.matches("^" + LogUtils.Sudfor.Sudfor + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }
}
