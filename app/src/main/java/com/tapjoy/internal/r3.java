package com.tapjoy.internal;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r3 extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f23143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f23144b;

    public interface a {
    }

    public interface b {
    }

    public r3(b bVar) {
        this.f23144b = bVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f23143a;
        if (aVar != null) {
            s3 s3Var = (s3) aVar;
            s3Var.f23168d = null;
            s3Var.a();
        }
    }
}
