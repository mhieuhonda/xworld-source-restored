package od;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.locks.ReentrantLock;
import net.mikaelzero.mojito.view.sketch.core.util.DiskLruCache;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    public static final String DISK_CACHE_DIR_NAME = "sketch";
    public static final int DISK_CACHE_MAX_SIZE = 104857600;
    public static final int DISK_CACHE_RESERVED_SPACE_SIZE = 209715200;

    public interface a {
        void abort();

        void commit() throws DiskLruCache.ClosedException, DiskLruCache.EditorChangedException, IOException, DiskLruCache.FileNotExistException;

        OutputStream newOutputStream() throws IOException;
    }

    public interface b {
        boolean delete();

        @NonNull
        File getFile();

        @NonNull
        String getKey();

        @NonNull
        InputStream newInputStream() throws IOException;
    }

    void clear();

    void close();

    a edit(@NonNull String str);

    boolean exist(@NonNull String str);

    b get(@NonNull String str);

    @NonNull
    File getCacheDir();

    @NonNull
    ReentrantLock getEditLock(@NonNull String str);

    long getMaxSize();

    long getSize();

    boolean isClosed();

    boolean isDisabled();

    @NonNull
    String keyEncode(@NonNull String str);

    void setDisabled(boolean z10);
}
