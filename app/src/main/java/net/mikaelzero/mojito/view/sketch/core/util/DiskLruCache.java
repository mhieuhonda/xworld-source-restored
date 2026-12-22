package net.mikaelzero.mojito.view.sketch.core.util;

import he.f;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public final class DiskLruCache implements Closeable {
    public static final String JOURNAL_FILE = "journal";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Charset f33724n = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f33725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f33726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f33727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f33729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33730f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Writer f33732h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f33734j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f33731g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f33733i = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f33735k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ExecutorService f33736l = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Callable f33737m = new a();

    public static class ClosedException extends Exception {
        public ClosedException(String str) {
            super(str);
        }
    }

    public static class EditorChangedException extends Exception {
    }

    public static class FileNotExistException extends Exception {
        public FileNotExistException(String str) {
            super(str);
        }
    }

    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (DiskLruCache.this) {
                try {
                    if (DiskLruCache.this.f33732h == null) {
                        return null;
                    }
                    DiskLruCache.this.w();
                    if (DiskLruCache.this.r()) {
                        DiskLruCache.this.v();
                        DiskLruCache.this.f33734j = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f33739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f33740b;

        public class a extends FilterOutputStream {
            public /* synthetic */ a(b bVar, OutputStream outputStream, a aVar) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    b.this.f33740b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    b.this.f33740b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i10) {
                try {
                    ((FilterOutputStream) this).out.write(i10);
                } catch (IOException unused) {
                    b.this.f33740b = true;
                }
            }

            public a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i10, int i11) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i10, i11);
                } catch (IOException unused) {
                    b.this.f33740b = true;
                }
            }
        }

        public /* synthetic */ b(DiskLruCache diskLruCache, c cVar, a aVar) {
            this(cVar);
        }

        public void abort() throws EditorChangedException, IOException, FileNotExistException {
            DiskLruCache.this.m(this, false);
        }

        public void commit() throws ClosedException, EditorChangedException, IOException, FileNotExistException {
            if (!this.f33740b) {
                DiskLruCache.this.m(this, true);
            } else {
                DiskLruCache.this.m(this, false);
                DiskLruCache.this.remove(this.f33739a.f33743a);
            }
        }

        public String getString(int i10) throws IOException {
            InputStream inputStreamNewInputStream = newInputStream(i10);
            if (inputStreamNewInputStream != null) {
                return DiskLruCache.q(inputStreamNewInputStream);
            }
            return null;
        }

        public InputStream newInputStream(int i10) throws IOException {
            synchronized (DiskLruCache.this) {
                try {
                    if (this.f33739a.f33746d != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f33739a.f33745c) {
                        return null;
                    }
                    return new FileInputStream(this.f33739a.getCleanFile(i10));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public OutputStream newOutputStream(int i10) throws IOException {
            a aVar;
            synchronized (DiskLruCache.this) {
                try {
                    if (this.f33739a.f33746d != this) {
                        throw new IllegalStateException();
                    }
                    aVar = new a(this, new FileOutputStream(this.f33739a.getDirtyFile(i10)), null);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar;
        }

        public void set(int i10, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(newOutputStream(i10), DiskLruCache.f33724n);
                try {
                    outputStreamWriter2.write(str);
                    DiskLruCache.closeQuietly(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    DiskLruCache.closeQuietly(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public b(c cVar) {
            this.f33739a = cVar;
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f33744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f33746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f33747e;

        public /* synthetic */ c(DiskLruCache diskLruCache, String str, a aVar) {
            this(str);
        }

        public File getCleanFile(int i10) {
            return new File(DiskLruCache.this.f33725a, this.f33743a + v8.a.JWT_DELIMITER + i10);
        }

        public File getDirtyFile(int i10) {
            return new File(DiskLruCache.this.f33725a, this.f33743a + v8.a.JWT_DELIMITER + i10 + ".tmp");
        }

        public String getLengths() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f33744b) {
                sb2.append(r.SP);
                sb2.append(j10);
            }
            return sb2.toString();
        }

        public final IOException j(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public final void k(String[] strArr) throws IOException {
            if (strArr.length != DiskLruCache.this.f33730f) {
                throw j(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f33744b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw j(strArr);
                }
            }
        }

        public c(String str) {
            this.f33743a = str;
            this.f33744b = new long[DiskLruCache.this.f33730f];
        }
    }

    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DiskLruCache f33750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f33751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final File[] f33752d;

        public /* synthetic */ d(DiskLruCache diskLruCache, String str, long j10, File[] fileArr, DiskLruCache diskLruCache2, a aVar) {
            this(str, j10, fileArr, diskLruCache2);
        }

        public b edit() throws ClosedException, IOException {
            return DiskLruCache.this.p(this.f33749a, this.f33751c);
        }

        public DiskLruCache getDiskLruCache() {
            return this.f33750b;
        }

        public File getFile(int i10) {
            return this.f33752d[i10];
        }

        public String getKey() {
            return this.f33749a;
        }

        public String getString(int i10) throws IOException {
            return DiskLruCache.q(newInputStream(i10));
        }

        public InputStream newInputStream(int i10) throws FileNotFoundException {
            return new FileInputStream(this.f33752d[i10]);
        }

        public d(String str, long j10, File[] fileArr, DiskLruCache diskLruCache) {
            this.f33749a = str;
            this.f33751c = j10;
            this.f33752d = fileArr;
            this.f33750b = diskLruCache;
        }
    }

    public final class e implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f33755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InputStream[] f33756c;

        public /* synthetic */ e(DiskLruCache diskLruCache, String str, long j10, InputStream[] inputStreamArr, a aVar) {
            this(str, j10, inputStreamArr);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f33756c) {
                DiskLruCache.closeQuietly(inputStream);
            }
        }

        public b edit() throws ClosedException, IOException {
            return DiskLruCache.this.p(this.f33754a, this.f33755b);
        }

        public InputStream getInputStream(int i10) {
            return this.f33756c[i10];
        }

        public String getString(int i10) throws IOException {
            return DiskLruCache.q(getInputStream(i10));
        }

        public e(String str, long j10, InputStream[] inputStreamArr) {
            this.f33754a = str;
            this.f33755b = j10;
            this.f33756c = inputStreamArr;
        }
    }

    public DiskLruCache(File file, int i10, int i11, long j10) {
        this.f33725a = file;
        this.f33728d = i10;
        this.f33726b = new File(file, JOURNAL_FILE);
        this.f33727c = new File(file, "journal.tmp");
        this.f33730f = i11;
        this.f33729e = j10;
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static void deleteContents(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                deleteContents(file2);
            }
            if (!file2.delete()) {
                nd.e.w("DiskLruCache", "failed to delete file: %s", file2.getPath());
            }
        }
    }

    public static Object[] n(Object[] objArr, int i10, int i11) {
        int length = objArr.length;
        if (i10 > i11) {
            throw new IllegalArgumentException();
        }
        if (i10 < 0 || i10 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        int iMin = Math.min(i12, length - i10);
        Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i12);
        System.arraycopy(objArr, i10, objArr2, 0, iMin);
        return objArr2;
    }

    public static void o(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static DiskLruCache open(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        DiskLruCache diskLruCache = new DiskLruCache(file, i10, i11, j10);
        if (diskLruCache.f33726b.exists()) {
            try {
                diskLruCache.t();
                diskLruCache.s();
                diskLruCache.f33732h = new BufferedWriter(new FileWriter(diskLruCache.f33726b, true), 8192);
                return diskLruCache;
            } catch (IOException unused) {
                diskLruCache.delete();
            }
        }
        file.mkdirs();
        DiskLruCache diskLruCache2 = new DiskLruCache(file, i10, i11, j10);
        diskLruCache2.v();
        return diskLruCache2;
    }

    public static String q(InputStream inputStream) {
        return readFully(new InputStreamReader(inputStream, f33724n));
    }

    public static String readAsciiLine(InputStream inputStream) throws IOException {
        StringBuilder sb2 = new StringBuilder(80);
        while (true) {
            int i10 = inputStream.read();
            if (i10 == -1) {
                throw new EOFException();
            }
            if (i10 == 10) {
                int length = sb2.length();
                if (length > 0) {
                    int i11 = length - 1;
                    if (sb2.charAt(i11) == '\r') {
                        sb2.setLength(i11);
                    }
                }
                return sb2.toString();
            }
            sb2.append((char) i10);
        }
    }

    public static String readFully(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i10 = reader.read(cArr);
                if (i10 == -1) {
                    String string = stringWriter.toString();
                    reader.close();
                    return string;
                }
                stringWriter.write(cArr, 0, i10);
            }
        } catch (Throwable th2) {
            reader.close();
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f33732h == null) {
            return;
        }
        for (c cVar : new ArrayList(this.f33733i.values())) {
            if (cVar.f33746d != null) {
                try {
                    try {
                        cVar.f33746d.abort();
                    } catch (EditorChangedException e10) {
                        e10.printStackTrace();
                    }
                } catch (FileNotExistException e11) {
                    e11.printStackTrace();
                }
            }
        }
        try {
            w();
        } catch (ClosedException e12) {
            e12.printStackTrace();
        }
        this.f33732h.close();
        this.f33732h = null;
    }

    public void delete() throws IOException {
        close();
        deleteContents(this.f33725a);
    }

    public b edit(String str) throws ClosedException, IOException {
        return p(str, -1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean exist(java.lang.String r6) throws net.mikaelzero.mojito.view.sketch.core.util.DiskLruCache.ClosedException, java.io.IOException {
        /*
            r5 = this;
            monitor-enter(r5)
            r5.l()     // Catch: java.lang.Throwable -> L3e
            r5.x(r6)     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r0 = r5.f33733i     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L3e
            net.mikaelzero.mojito.view.sketch.core.util.DiskLruCache$c r0 = (net.mikaelzero.mojito.view.sketch.core.util.DiskLruCache.c) r0     // Catch: java.lang.Throwable -> L3e
            int r1 = r5.f33734j     // Catch: java.lang.Throwable -> L3e
            r2 = 1
            int r1 = r1 + r2
            r5.f33734j = r1     // Catch: java.lang.Throwable -> L3e
            java.io.Writer r1 = r5.f33732h     // Catch: java.lang.Throwable -> L3e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
            r3.<init>()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r4 = "READ "
            r3.append(r4)     // Catch: java.lang.Throwable -> L3e
            r3.append(r6)     // Catch: java.lang.Throwable -> L3e
            r6 = 10
            r3.append(r6)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L3e
            r1.append(r6)     // Catch: java.lang.Throwable -> L3e
            boolean r6 = r5.r()     // Catch: java.lang.Throwable -> L3e
            if (r6 == 0) goto L40
            java.util.concurrent.ExecutorService r6 = r5.f33736l     // Catch: java.lang.Throwable -> L3e
            java.util.concurrent.Callable r1 = r5.f33737m     // Catch: java.lang.Throwable -> L3e
            r6.submit(r1)     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3e:
            r6 = move-exception
            goto L4c
        L40:
            if (r0 == 0) goto L49
            boolean r6 = net.mikaelzero.mojito.view.sketch.core.util.DiskLruCache.c.e(r0)     // Catch: java.lang.Throwable -> L3e
            if (r6 == 0) goto L49
            goto L4a
        L49:
            r2 = 0
        L4a:
            monitor-exit(r5)
            return r2
        L4c:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3e
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.mikaelzero.mojito.view.sketch.core.util.DiskLruCache.exist(java.lang.String):boolean");
    }

    public synchronized void flush() throws ClosedException, IOException {
        l();
        w();
        this.f33732h.flush();
    }

    public synchronized e get(String str) throws Throwable {
        Throwable th2;
        try {
            try {
                l();
                x(str);
                c cVar = (c) this.f33733i.get(str);
                if (cVar == null) {
                    return null;
                }
                if (!cVar.f33745c) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.f33730f];
                for (int i10 = 0; i10 < this.f33730f; i10++) {
                    try {
                        try {
                            inputStreamArr[i10] = new FileInputStream(cVar.getCleanFile(i10));
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
                this.f33734j++;
                this.f33732h.append((CharSequence) ("READ " + str + '\n'));
                if (r()) {
                    this.f33736l.submit(this.f33737m);
                }
                return new e(this, str, cVar.f33747e, inputStreamArr, null);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        th2 = th;
        throw th2;
    }

    public File getDirectory() {
        return this.f33725a;
    }

    public synchronized d getSimpleSnapshot(String str) throws Throwable {
        Throwable th2;
        try {
            try {
                l();
                x(str);
                c cVar = (c) this.f33733i.get(str);
                if (cVar == null) {
                    return null;
                }
                if (!cVar.f33745c) {
                    return null;
                }
                File[] fileArr = new File[this.f33730f];
                for (int i10 = 0; i10 < this.f33730f; i10++) {
                    try {
                        fileArr[i10] = cVar.getCleanFile(i10);
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                this.f33734j++;
                this.f33732h.append((CharSequence) ("READ " + str + '\n'));
                if (r()) {
                    this.f33736l.submit(this.f33737m);
                }
                return new d(this, str, cVar.f33747e, fileArr, this, null);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        throw th2;
    }

    public boolean isClosed() {
        return this.f33732h == null;
    }

    public final void l() throws ClosedException {
        if (this.f33732h == null) {
            throw new ClosedException("cache is closed");
        }
    }

    public final synchronized void m(b bVar, boolean z10) {
        try {
            c cVar = bVar.f33739a;
            if (cVar.f33746d != bVar) {
                throw new EditorChangedException();
            }
            if (z10 && !cVar.f33745c) {
                for (int i10 = 0; i10 < this.f33730f; i10++) {
                    if (!cVar.getDirtyFile(i10).exists()) {
                        bVar.abort();
                        throw new FileNotExistException("edit didn't create file " + i10);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f33730f; i11++) {
                File dirtyFile = cVar.getDirtyFile(i11);
                if (!z10) {
                    o(dirtyFile);
                } else if (dirtyFile.exists()) {
                    File cleanFile = cVar.getCleanFile(i11);
                    dirtyFile.renameTo(cleanFile);
                    long j10 = cVar.f33744b[i11];
                    long length = cleanFile.length();
                    cVar.f33744b[i11] = length;
                    this.f33731g = (this.f33731g - j10) + length;
                }
            }
            this.f33734j++;
            cVar.f33746d = null;
            if (cVar.f33745c || z10) {
                cVar.f33745c = true;
                this.f33732h.write("CLEAN " + cVar.f33743a + cVar.getLengths() + '\n');
                this.f33732h.flush();
                if (z10) {
                    long j11 = this.f33735k;
                    this.f33735k = 1 + j11;
                    cVar.f33747e = j11;
                }
            } else {
                this.f33733i.remove(cVar.f33743a);
                this.f33732h.write("REMOVE " + cVar.f33743a + '\n');
                this.f33732h.flush();
            }
            if (this.f33731g > this.f33729e || r()) {
                this.f33736l.submit(this.f33737m);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public long maxSize() {
        return this.f33729e;
    }

    public final synchronized b p(String str, long j10) {
        l();
        x(str);
        c cVar = (c) this.f33733i.get(str);
        a aVar = null;
        if (j10 != -1 && (cVar == null || cVar.f33747e != j10)) {
            return null;
        }
        if (cVar == null) {
            cVar = new c(this, str, aVar);
            this.f33733i.put(str, cVar);
        } else if (cVar.f33746d != null) {
            return null;
        }
        b bVar = new b(this, cVar, aVar);
        cVar.f33746d = bVar;
        this.f33732h.write("DIRTY " + str + '\n');
        this.f33732h.flush();
        return bVar;
    }

    public final boolean r() {
        int i10 = this.f33734j;
        return i10 >= 2000 && i10 >= this.f33733i.size();
    }

    public synchronized boolean remove(String str) throws ClosedException, IOException {
        try {
            l();
            x(str);
            c cVar = (c) this.f33733i.get(str);
            if (cVar != null && cVar.f33746d == null) {
                for (int i10 = 0; i10 < this.f33730f; i10++) {
                    File cleanFile = cVar.getCleanFile(i10);
                    if (cleanFile.exists() && !cleanFile.delete()) {
                        throw new IOException("failed to delete " + cleanFile);
                    }
                    this.f33731g -= cVar.f33744b[i10];
                    cVar.f33744b[i10] = 0;
                }
                this.f33734j++;
                this.f33732h.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f33733i.remove(str);
                if (r()) {
                    this.f33736l.submit(this.f33737m);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public final void s() throws IOException {
        o(this.f33727c);
        Iterator it = this.f33733i.values().iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i10 = 0;
            if (cVar.f33746d == null) {
                while (i10 < this.f33730f) {
                    this.f33731g += cVar.f33744b[i10];
                    i10++;
                }
            } else {
                cVar.f33746d = null;
                while (i10 < this.f33730f) {
                    o(cVar.getCleanFile(i10));
                    o(cVar.getDirtyFile(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    public synchronized long size() {
        return this.f33731g;
    }

    public final void t() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f33726b), 8192);
        try {
            String asciiLine = readAsciiLine(bufferedInputStream);
            String asciiLine2 = readAsciiLine(bufferedInputStream);
            String asciiLine3 = readAsciiLine(bufferedInputStream);
            String asciiLine4 = readAsciiLine(bufferedInputStream);
            String asciiLine5 = readAsciiLine(bufferedInputStream);
            if (!"libcore.io.DiskLruCache".equals(asciiLine) || !"1".equals(asciiLine2) || !Integer.toString(this.f33728d).equals(asciiLine3) || !Integer.toString(this.f33730f).equals(asciiLine4) || !"".equals(asciiLine5)) {
                throw new IOException("unexpected journal header: [" + asciiLine + ", " + asciiLine2 + ", " + asciiLine4 + ", " + asciiLine5 + "]");
            }
            while (true) {
                try {
                    u(readAsciiLine(bufferedInputStream));
                } catch (EOFException unused) {
                    return;
                }
            }
        } finally {
            closeQuietly(bufferedInputStream);
        }
    }

    public final void u(String str) throws IOException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length < 2) {
            throw new IOException("unexpected journal line: " + str);
        }
        String str2 = strArrSplit[1];
        if (strArrSplit[0].equals("REMOVE") && strArrSplit.length == 2) {
            this.f33733i.remove(str2);
            return;
        }
        c cVar = (c) this.f33733i.get(str2);
        a aVar = null;
        if (cVar == null) {
            cVar = new c(this, str2, aVar);
            this.f33733i.put(str2, cVar);
        }
        if (strArrSplit[0].equals("CLEAN") && strArrSplit.length == this.f33730f + 2) {
            cVar.f33745c = true;
            cVar.f33746d = null;
            cVar.k((String[]) n(strArrSplit, 2, strArrSplit.length));
        } else if (strArrSplit[0].equals("DIRTY") && strArrSplit.length == 2) {
            cVar.f33746d = new b(this, cVar, aVar);
        } else {
            if (strArrSplit[0].equals("READ") && strArrSplit.length == 2) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
    }

    public final synchronized void v() {
        try {
            Writer writer = this.f33732h;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.f33727c), 8192);
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write(f.LINE_SEPARATOR_UNIX);
            bufferedWriter.write("1");
            bufferedWriter.write(f.LINE_SEPARATOR_UNIX);
            bufferedWriter.write(Integer.toString(this.f33728d));
            bufferedWriter.write(f.LINE_SEPARATOR_UNIX);
            bufferedWriter.write(Integer.toString(this.f33730f));
            bufferedWriter.write(f.LINE_SEPARATOR_UNIX);
            bufferedWriter.write(f.LINE_SEPARATOR_UNIX);
            for (c cVar : this.f33733i.values()) {
                if (cVar.f33746d != null) {
                    bufferedWriter.write("DIRTY " + cVar.f33743a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + cVar.f33743a + cVar.getLengths() + '\n');
                }
            }
            bufferedWriter.close();
            this.f33727c.renameTo(this.f33726b);
            this.f33732h = new BufferedWriter(new FileWriter(this.f33726b, true), 8192);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void w() throws ClosedException, IOException {
        while (this.f33731g > this.f33729e) {
            remove((String) ((Map.Entry) this.f33733i.entrySet().iterator().next()).getKey());
        }
    }

    public final void x(String str) {
        if (str.contains(" ") || str.contains(f.LINE_SEPARATOR_UNIX) || str.contains("\r")) {
            throw new IllegalArgumentException("keys must not contain spaces or newlines: \"" + str + "\"");
        }
    }
}
