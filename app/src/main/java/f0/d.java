package f0;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final File f24608Suddo;
    public boolean Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final OutputStream f24609Sudif;

    public d(File file) throws FileNotFoundException {
        this.f24608Suddo = file;
        try {
            this.f24609Sudif = Files.newOutputStream(file.toPath(), new OpenOption[0]);
        } catch (FileNotFoundException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public final InputStream Suddo() {
        return Files.newInputStream(this.f24608Suddo.toPath(), new OpenOption[0]);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            if (!this.Sudfor) {
                this.f24609Sudif.close();
                this.Sudfor = true;
            }
        } finally {
            if (this.f24608Suddo.exists() && !this.f24608Suddo.delete()) {
                this.f24608Suddo.deleteOnExit();
            }
        }
    }
}
