package org.apache.commons.io.filefilter;

import j$.util.DesugarCollections;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import je.a;
import je.b;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class AndFileFilter extends a implements b, Serializable {
    private static final long serialVersionUID = 7215974688563965257L;
    private final List<d> fileFilters;

    public AndFileFilter() {
        this.fileFilters = new ArrayList();
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        if (this.fileFilters.isEmpty()) {
            return false;
        }
        Iterator<d> it = this.fileFilters.iterator();
        while (it.hasNext()) {
            if (!it.next().accept(file)) {
                return false;
            }
        }
        return true;
    }

    @Override // je.b
    public void addFileFilter(d dVar) {
        this.fileFilters.add(dVar);
    }

    @Override // je.b
    public List<d> getFileFilters() {
        return DesugarCollections.unmodifiableList(this.fileFilters);
    }

    @Override // je.b
    public boolean removeFileFilter(d dVar) {
        return this.fileFilters.remove(dVar);
    }

    @Override // je.b
    public void setFileFilters(List<d> list) {
        this.fileFilters.clear();
        this.fileFilters.addAll(list);
    }

    @Override // je.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("(");
        if (this.fileFilters != null) {
            for (int i10 = 0; i10 < this.fileFilters.size(); i10++) {
                if (i10 > 0) {
                    sb2.append(",");
                }
                d dVar = this.fileFilters.get(i10);
                sb2.append(dVar == null ? kotlinx.serialization.json.internal.b.NULL : dVar.toString());
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    public AndFileFilter(List<d> list) {
        if (list == null) {
            this.fileFilters = new ArrayList();
        } else {
            this.fileFilters = new ArrayList(list);
        }
    }

    @Override // je.a, je.d, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        if (this.fileFilters.isEmpty()) {
            return false;
        }
        Iterator<d> it = this.fileFilters.iterator();
        while (it.hasNext()) {
            if (!it.next().accept(file, str)) {
                return false;
            }
        }
        return true;
    }

    public AndFileFilter(d dVar, d dVar2) {
        if (dVar != null && dVar2 != null) {
            this.fileFilters = new ArrayList(2);
            addFileFilter(dVar);
            addFileFilter(dVar2);
            return;
        }
        throw new IllegalArgumentException("The filters must not be null");
    }
}
