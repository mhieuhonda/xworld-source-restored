package com.getkeepsafe.relinker;

import android.content.Context;
import android.util.Log;
import com.getkeepsafe.relinker.b;
import com.sensorsdata.analytics.android.sdk.plugin.property.beans.SAPropertyFilter;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import t7.i;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    protected boolean force;
    protected final b.a libraryInstaller;
    protected final b.InterfaceC0267b libraryLoader;
    protected final Set<String> loadedLibraries;
    protected b.d logger;
    protected boolean recursive;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f18251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f18252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f18253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b.c f18254d;

        public a(Context context, String str, String str2, b.c cVar) {
            this.f18251a = context;
            this.f18252b = str;
            this.f18253c = str2;
            this.f18254d = cVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                c.this.b(this.f18251a, this.f18252b, this.f18253c);
                this.f18254d.success();
            } catch (MissingLibraryException e10) {
                this.f18254d.failure(e10);
            } catch (UnsatisfiedLinkError e11) {
                this.f18254d.failure(e11);
            }
        }
    }

    public class b implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f18256a;

        public b(String str) {
            this.f18256a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f18256a);
        }
    }

    public c() {
        this(new d(), new com.getkeepsafe.relinker.a());
    }

    public final void b(Context context, String str, String str2) throws Throwable {
        c cVar;
        Context context2;
        i iVar;
        if (this.loadedLibraries.contains(str) && !this.force) {
            log("%s already loaded previously!", str);
            return;
        }
        try {
            this.libraryLoader.loadLibrary(str);
            this.loadedLibraries.add(str);
            log("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e10) {
            log("Loading the library normally failed: %s", Log.getStackTraceString(e10));
            log("%s (%s) was not loaded normally, re-linking...", str, str2);
            File workaroundLibFile = getWorkaroundLibFile(context, str, str2);
            if (!workaroundLibFile.exists() || this.force) {
                if (this.force) {
                    log("Forcing a re-link of %s (%s)...", str, str2);
                }
                cleanupOldLibFiles(context, str, str2);
                cVar = this;
                context2 = context;
                this.libraryInstaller.installLibrary(context2, this.libraryLoader.supportedAbis(), this.libraryLoader.mapLibraryName(str), workaroundLibFile, cVar);
            } else {
                cVar = this;
                context2 = context;
            }
            try {
                if (cVar.recursive) {
                    try {
                        iVar = new i(workaroundLibFile);
                        try {
                            List<String> neededDependencies = iVar.parseNeededDependencies();
                            iVar.close();
                            Iterator<String> it = neededDependencies.iterator();
                            while (it.hasNext()) {
                                loadLibrary(context2, cVar.libraryLoader.unmapLibraryName(it.next()));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            Throwable th3 = th;
                            if (iVar == null) {
                                throw th3;
                            }
                            iVar.close();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        iVar = null;
                    }
                }
            } catch (IOException unused) {
            }
            cVar.libraryLoader.loadPath(workaroundLibFile.getAbsolutePath());
            cVar.loadedLibraries.add(str);
            log("%s (%s) was re-linked!", str, str2);
        }
    }

    public void cleanupOldLibFiles(Context context, String str, String str2) {
        File workaroundLibDir = getWorkaroundLibDir(context);
        File workaroundLibFile = getWorkaroundLibFile(context, str, str2);
        File[] fileArrListFiles = workaroundLibDir.listFiles(new b(this.libraryLoader.mapLibraryName(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.force || !file.getAbsolutePath().equals(workaroundLibFile.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public c force() {
        this.force = true;
        return this;
    }

    public File getWorkaroundLibDir(Context context) {
        return context.getDir(SAPropertyFilter.LIB, 0);
    }

    public File getWorkaroundLibFile(Context context, String str, String str2) {
        String strMapLibraryName = this.libraryLoader.mapLibraryName(str);
        if (e.isEmpty(str2)) {
            return new File(getWorkaroundLibDir(context), strMapLibraryName);
        }
        return new File(getWorkaroundLibDir(context), strMapLibraryName + v8.a.JWT_DELIMITER + str2);
    }

    public void loadLibrary(Context context, String str) {
        loadLibrary(context, str, null, null);
    }

    public c log(b.d dVar) {
        return this;
    }

    public c recursively() {
        this.recursive = true;
        return this;
    }

    public c(b.InterfaceC0267b interfaceC0267b, b.a aVar) {
        this.loadedLibraries = new HashSet();
        if (interfaceC0267b == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.libraryLoader = interfaceC0267b;
        this.libraryInstaller = aVar;
    }

    public void loadLibrary(Context context, String str, String str2) {
        loadLibrary(context, str, str2, null);
    }

    public void log(String str) {
    }

    public void loadLibrary(Context context, String str, b.c cVar) {
        loadLibrary(context, str, null, cVar);
    }

    public void log(String str, Object... objArr) {
        log(String.format(Locale.US, str, objArr));
    }

    public void loadLibrary(Context context, String str, String str2, b.c cVar) {
        if (context != null) {
            if (!e.isEmpty(str)) {
                log("Beginning load of %s...", str);
                if (cVar == null) {
                    b(context, str, str2);
                    return;
                } else {
                    new Thread(new a(context, str, str2, cVar)).start();
                    return;
                }
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }
}
