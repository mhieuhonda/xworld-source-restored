package org.junit.runner;

import androidx.appcompat.app.d0;
import org.junit.runner.FilterFactory;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static FilterFactory a(Class cls) throws FilterFactory.FilterNotCreatedException {
        try {
            d0.a(cls.getConstructor(null).newInstance(null));
            return null;
        } catch (Exception e10) {
            throw new FilterFactory.FilterNotCreatedException(e10);
        }
    }

    public static FilterFactory b(String str) throws FilterFactory.FilterNotCreatedException {
        try {
            a(ti.a.getClass(str).asSubclass(FilterFactory.class));
            return null;
        } catch (Exception e10) {
            throw new FilterFactory.FilterNotCreatedException(e10);
        }
    }

    public static zi.a createFilter(String str, d dVar) throws FilterFactory.FilterNotCreatedException {
        b(str);
        throw null;
    }

    public static zi.a createFilterFromFilterSpec(f fVar, String str) throws FilterFactory.FilterNotCreatedException {
        Description description = fVar.getRunner().getDescription();
        String[] strArrSplit = str.contains("=") ? str.split("=", 2) : new String[]{str, ""};
        return createFilter(strArrSplit[0], new d(description, strArrSplit[1]));
    }

    public static zi.a createFilter(Class<? extends FilterFactory> cls, d dVar) throws FilterFactory.FilterNotCreatedException {
        a(cls);
        throw null;
    }
}
