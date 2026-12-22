package kotlin.io.path;

import java.nio.file.FileSystemLoopException;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class w {
    public static /* synthetic */ FileSystemLoopException a(String str) {
        return new FileSystemLoopException(str);
    }
}
