package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f13077c;

    @Deprecated
    public c(Context context, int i10, Cursor cursor) {
        super(context, cursor);
        this.f13076b = i10;
        this.f13075a = i10;
        this.f13077c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.a
    public View newDropDownView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f13077c.inflate(this.f13076b, viewGroup, false);
    }

    @Override // androidx.cursoradapter.widget.a
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f13077c.inflate(this.f13075a, viewGroup, false);
    }

    public void setDropDownViewResource(int i10) {
        this.f13076b = i10;
    }

    public void setViewResource(int i10) {
        this.f13075a = i10;
    }

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f13076b = i10;
        this.f13075a = i10;
        this.f13077c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public c(Context context, int i10, Cursor cursor, int i11) {
        super(context, cursor, i11);
        this.f13076b = i10;
        this.f13075a = i10;
        this.f13077c = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
