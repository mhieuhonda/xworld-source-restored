package org.junit.runner;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.FilterFactory;
import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: classes7.dex */
public class JUnitCommandLineParseResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36358a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f36359b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f36360c = new ArrayList();

    public static class CommandLineParserError extends Exception {
        private static final long serialVersionUID = 1;

        public CommandLineParserError(String str) {
            super(str);
        }
    }

    public static JUnitCommandLineParseResult parse(String[] strArr) {
        JUnitCommandLineParseResult jUnitCommandLineParseResult = new JUnitCommandLineParseResult();
        jUnitCommandLineParseResult.d(strArr);
        return jUnitCommandLineParseResult;
    }

    public final f a(f fVar) {
        try {
            Iterator it = this.f36358a.iterator();
            while (it.hasNext()) {
                fVar = fVar.filterWith(c.createFilterFromFilterSpec(fVar, (String) it.next()));
            }
            return fVar;
        } catch (FilterFactory.FilterNotCreatedException e10) {
            return c(e10);
        }
    }

    public final String[] b(String[] strArr, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        while (i10 != i11) {
            arrayList.add(strArr[i10]);
            i10++;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public final f c(Throwable th2) {
        return f.errorReport(JUnitCommandLineParseResult.class, th2);
    }

    public f createRequest(a aVar) {
        if (!this.f36360c.isEmpty()) {
            return c(new InitializationError((List<Throwable>) this.f36360c));
        }
        List list = this.f36359b;
        return a(f.classes(aVar, (Class[]) list.toArray(new Class[list.size()])));
    }

    public final void d(String[] strArr) {
        f(e(strArr));
    }

    public String[] e(String... strArr) {
        String strSubstring;
        int i10 = 0;
        while (true) {
            if (i10 == strArr.length) {
                break;
            }
            String str = strArr[i10];
            if (str.equals("--")) {
                return b(strArr, i10 + 1, strArr.length);
            }
            if (!str.startsWith("--")) {
                return b(strArr, i10, strArr.length);
            }
            if (str.startsWith("--filter=") || str.equals("--filter")) {
                if (str.equals("--filter")) {
                    i10++;
                    if (i10 >= strArr.length) {
                        this.f36360c.add(new CommandLineParserError(str + " value not specified"));
                        break;
                    }
                    strSubstring = strArr[i10];
                } else {
                    strSubstring = str.substring(str.indexOf(61) + 1);
                }
                this.f36358a.add(strSubstring);
            } else {
                this.f36360c.add(new CommandLineParserError("JUnit knows nothing about the " + str + " option"));
            }
            i10++;
        }
        return new String[0];
    }

    public void f(String[] strArr) {
        for (String str : strArr) {
            try {
                this.f36359b.add(ti.a.getClass(str));
            } catch (ClassNotFoundException e10) {
                this.f36360c.add(new IllegalArgumentException("Could not find class [" + str + "]", e10));
            }
        }
    }

    public List<Class<?>> getClasses() {
        return DesugarCollections.unmodifiableList(this.f36359b);
    }

    public List<String> getFilterSpecs() {
        return DesugarCollections.unmodifiableList(this.f36358a);
    }
}
