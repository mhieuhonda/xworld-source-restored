package androidx.camera.core.impl;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Set f2874a = new HashSet();

    public void addAll(List<Object> list) {
        this.f2874a.addAll(list);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract t2 m178clone();

    public List<Object> getAllItems() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.f2874a));
    }
}
