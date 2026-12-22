package com.tapjoy.internal;

import java.util.Observable;

/* JADX INFO: loaded from: classes6.dex */
public class s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23171a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23172b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f23173c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23174d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23175e = new a();

    public static class a extends Observable {
        @Override // java.util.Observable
        public void notifyObservers() {
            setChanged();
            super.notifyObservers();
        }

        @Override // java.util.Observable
        public void notifyObservers(Object obj) {
            setChanged();
            super.notifyObservers(obj);
        }
    }
}
