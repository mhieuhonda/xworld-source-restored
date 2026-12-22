package com.fasterxml.jackson.databind.type;

import com.facebook.appevents.AppEventsConstants;
import com.fasterxml.jackson.databind.JavaType;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    protected final Class<?> _current;
    protected final a _parent;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f18209a;

    public a(Class<?> cls) {
        this(null, cls);
    }

    public void addSelfReference(ResolvedRecursiveType resolvedRecursiveType) {
        if (this.f18209a == null) {
            this.f18209a = new ArrayList();
        }
        this.f18209a.add(resolvedRecursiveType);
    }

    public a child(Class<?> cls) {
        return new a(this, cls);
    }

    public a find(Class<?> cls) {
        if (this._current == cls) {
            return this;
        }
        for (a aVar = this._parent; aVar != null; aVar = aVar._parent) {
            if (aVar._current == cls) {
                return aVar;
            }
        }
        return null;
    }

    public void resolveSelfReferences(JavaType javaType) {
        ArrayList arrayList = this.f18209a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ResolvedRecursiveType) it.next()).setReference(javaType);
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[ClassStack (self-refs: ");
        ArrayList arrayList = this.f18209a;
        sb2.append(arrayList == null ? AppEventsConstants.EVENT_PARAM_VALUE_NO : String.valueOf(arrayList.size()));
        sb2.append(')');
        for (a aVar = this; aVar != null; aVar = aVar._parent) {
            sb2.append(r.SP);
            sb2.append(aVar._current.getName());
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
        return sb2.toString();
    }

    public a(a aVar, Class cls) {
        this._parent = aVar;
        this._current = cls;
    }
}
