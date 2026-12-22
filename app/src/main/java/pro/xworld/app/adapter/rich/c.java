package pro.xworld.app.adapter.rich;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import pro.xworld.app.net.bean.rich.RichContent;
import pro.xworld.app.net.bean.rich.RichGifContent;
import pro.xworld.app.widget.rich.RichGifContentView;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RichGifContentView f38005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View.OnClickListener f38006b;

    public c(Context context) {
        super(new RichGifContentView(context));
        RecyclerView.p pVar = new RecyclerView.p(-1, -2);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 18.0f, this.itemView.getResources().getDisplayMetrics());
        ((ViewGroup.MarginLayoutParams) pVar).leftMargin = iApplyDimension;
        ((ViewGroup.MarginLayoutParams) pVar).rightMargin = iApplyDimension;
        ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = this.paragraphMargin;
        this.itemView.setLayoutParams(pVar);
        this.f38005a = (RichGifContentView) this.itemView;
    }

    public void setMediaClickListener(View.OnClickListener onClickListener) {
        this.f38006b = onClickListener;
    }

    public void show(List<RichContent> list, int i10, RichGifContent richGifContent) {
        RecyclerView.p pVar = (RecyclerView.p) this.itemView.getLayoutParams();
        this.f38005a.show(richGifContent);
        if (this.f38005a.getVisibility() != 0) {
            ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = 0;
            return;
        }
        int i11 = i10 + 1;
        if (i11 >= list.size() || !list.get(i11).isMedia()) {
            ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = this.paragraphMargin;
        } else {
            ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = (int) TypedValue.applyDimension(1, 2.0f, this.itemView.getResources().getDisplayMetrics());
        }
        this.f38005a.setOnClickListener(this.f38006b);
        this.f38005a.setTag(Integer.valueOf(a.indexOfMedia(list, i10)));
    }
}
