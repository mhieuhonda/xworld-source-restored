package org.apache.http.impl.client;

import java.net.URI;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class c0 extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f34568a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f34569b = new ArrayList();

    public void add(URI uri) {
        this.f34568a.add(uri);
        this.f34569b.add(uri);
    }

    public boolean contains(URI uri) {
        return this.f34568a.contains(uri);
    }

    public List<URI> getAll() {
        return new ArrayList(this.f34569b);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        URI uri = (URI) obj;
        URI uri2 = (URI) this.f34569b.set(i10, uri);
        this.f34568a.remove(uri2);
        this.f34568a.add(uri);
        if (this.f34569b.size() != this.f34568a.size()) {
            this.f34568a.addAll(this.f34569b);
        }
        return uri2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f34569b.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f34568a.contains(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public URI get(int i10) {
        return (URI) this.f34569b.get(i10);
    }

    public boolean remove(URI uri) {
        boolean zRemove = this.f34568a.remove(uri);
        if (zRemove) {
            Iterator it = this.f34569b.iterator();
            while (it.hasNext()) {
                if (((URI) it.next()).equals(uri)) {
                    it.remove();
                }
            }
        }
        return zRemove;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        URI uri = (URI) obj;
        this.f34569b.add(i10, uri);
        this.f34568a.add(uri);
    }

    @Override // java.util.AbstractList, java.util.List
    public URI remove(int i10) {
        URI uri = (URI) this.f34569b.remove(i10);
        this.f34568a.remove(uri);
        if (this.f34569b.size() != this.f34568a.size()) {
            this.f34568a.addAll(this.f34569b);
        }
        return uri;
    }
}
