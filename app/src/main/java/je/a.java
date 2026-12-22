package je;

import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements d {
    @Override // je.d, java.io.FileFilter
    public boolean accept(File file) {
        return accept(file.getParentFile(), file.getName());
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    @Override // je.d, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return accept(new File(file, str));
    }
}
