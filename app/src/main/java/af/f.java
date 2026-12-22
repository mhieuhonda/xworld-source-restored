package af;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Arrays;
import org.apache.commons.logging.h;
import org.apache.http.conn.util.DomainType;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile e f336a;

    public static e a(InputStream inputStream) {
        return new e(new d().parseByType(new InputStreamReader(inputStream, org.apache.http.b.UTF_8)));
    }

    public static e getDefault() {
        if (f336a == null) {
            synchronized (f.class) {
                if (f336a == null) {
                    URL resource = f.class.getResource("/mozilla/public-suffix-list.txt");
                    if (resource != null) {
                        try {
                            f336a = load(resource);
                        } catch (IOException e10) {
                            org.apache.commons.logging.a log = h.getLog(f.class);
                            if (log.isWarnEnabled()) {
                                log.warn("Failure loading public suffix list from default resource", e10);
                            }
                        }
                    } else {
                        f336a = new e(DomainType.ICANN, Arrays.asList("com"), null);
                    }
                }
            }
        }
        return f336a;
    }

    public static e load(URL url) throws IOException {
        jf.a.notNull(url, "URL");
        InputStream inputStreamOpenStream = url.openStream();
        try {
            return a(inputStreamOpenStream);
        } finally {
            inputStreamOpenStream.close();
        }
    }

    public static e load(File file) throws IOException {
        jf.a.notNull(file, "File");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return a(fileInputStream);
        } finally {
            fileInputStream.close();
        }
    }
}
