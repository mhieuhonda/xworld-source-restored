package pro.xworld.app.adapter.rich;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import pro.xworld.app.net.bean.rich.RichContent;
import pro.xworld.app.net.bean.rich.RichImageContent;
import pro.xworld.app.widget.rich.RichImageContentView;

/* JADX INFO: loaded from: classes7.dex */
public class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RichImageContentView f38007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View.OnClickListener f38008b;

    public d(Context context) {
        super(new RichImageContentView(context));
        RecyclerView.p pVar = new RecyclerView.p(-1, -2);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 18.0f, this.itemView.getResources().getDisplayMetrics());
        ((ViewGroup.MarginLayoutParams) pVar).leftMargin = iApplyDimension;
        ((ViewGroup.MarginLayoutParams) pVar).rightMargin = iApplyDimension;
        ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = this.paragraphMargin;
        this.itemView.setLayoutParams(pVar);
        this.f38007a = (RichImageContentView) this.itemView;
    }

    public void setMediaClickListener(View.OnClickListener onClickListener) {
        this.f38008b = onClickListener;
    }

    public void show(List<RichContent> list, int i10, RichImageContent richImageContent) {
        RecyclerView.p pVar = (RecyclerView.p) this.itemView.getLayoutParams();
        this.f38007a.show(richImageContent);
        if (this.f38007a.getVisibility() != 0) {
            ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = 0;
            return;
        }
        int i11 = i10 + 1;
        if (i11 >= list.size() || !list.get(i11).isMedia()) {
            ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = this.paragraphMargin;
        } else {
            ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = (int) TypedValue.applyDimension(1, 2.0f, this.itemView.getResources().getDisplayMetrics());
        }
        this.f38007a.setOnClickListener(this.f38008b);
        this.f38007a.setTag(Integer.valueOf(a.indexOfMedia(list, i10)));
    }
}
