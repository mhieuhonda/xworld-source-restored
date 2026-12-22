package androidx.preference;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class e extends RecyclerView.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f14470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f14471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f14472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14474e;

    public e(View view) {
        super(view);
        SparseArray sparseArray = new SparseArray(4);
        this.f14472c = sparseArray;
        TextView textView = (TextView) view.findViewById(R.id.title);
        sparseArray.put(R.id.title, textView);
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        int i10 = R$id.icon_frame;
        sparseArray.put(i10, view.findViewById(i10));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
        this.f14470a = view.getBackground();
        if (textView != null) {
            this.f14471b = textView.getTextColors();
        }
    }

    @NonNull
    public static e createInstanceForTests(@NonNull View view) {
        return new e(view);
    }

    public View findViewById(int i10) {
        View view = (View) this.f14472c.get(i10);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.itemView.findViewById(i10);
        if (viewFindViewById != null) {
            this.f14472c.put(i10, viewFindViewById);
        }
        return viewFindViewById;
    }

    public boolean isDividerAllowedAbove() {
        return this.f14473d;
    }

    public boolean isDividerAllowedBelow() {
        return this.f14474e;
    }

    public void setDividerAllowedAbove(boolean z10) {
        this.f14473d = z10;
    }

    public void setDividerAllowedBelow(boolean z10) {
        this.f14474e = z10;
    }
}
