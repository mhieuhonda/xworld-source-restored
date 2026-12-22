package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;

/* JADX INFO: loaded from: classes6.dex */
public class g6 extends Observable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a> f22692a = new ArrayList();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Map<String, Object> f22693a;

        public a(g6 g6Var, String str) {
        }

        public Object a(String str) {
            Map<String, Object> map = this.f22693a;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }
    }

    public boolean a(String str, boolean z10) {
        Iterator<a> it = this.f22692a.iterator();
        while (it.hasNext()) {
            Object objA = it.next().a(str);
            if (objA != null) {
                if (objA instanceof Boolean) {
                    return ((Boolean) objA).booleanValue();
                }
                if (!(objA instanceof String)) {
                    continue;
                } else {
                    if ("true".equals(objA)) {
                        return true;
                    }
                    if (TJAdUnitConstants.String.FALSE.equals(objA)) {
                        return false;
                    }
                }
            }
        }
        return z10;
    }

    @Override // java.util.Observable
    public void setChanged() {
        super.setChanged();
        notifyObservers();
    }

    public static long a(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            return Long.parseLong((String) obj);
        }
        throw new IllegalArgumentException();
    }
}
