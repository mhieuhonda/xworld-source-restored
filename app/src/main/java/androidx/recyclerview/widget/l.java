package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14929e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14933i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14925a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14930f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14931g = 0;

    public boolean a(RecyclerView.z zVar) {
        int i10 = this.f14927c;
        return i10 >= 0 && i10 < zVar.getItemCount();
    }

    public View b(RecyclerView.v vVar) {
        View viewForPosition = vVar.getViewForPosition(this.f14927c);
        this.f14927c += this.f14928d;
        return viewForPosition;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f14926b + ", mCurrentPosition=" + this.f14927c + ", mItemDirection=" + this.f14928d + ", mLayoutDirection=" + this.f14929e + ", mStartLine=" + this.f14930f + ", mEndLine=" + this.f14931g + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
