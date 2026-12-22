package pro.xworld.app.adapter.rich;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import pro.xworld.app.net.bean.rich.RichOtherContent;

/* JADX INFO: loaded from: classes7.dex */
public class e extends a {
    public e(Context context) {
        super(new View(context));
        RecyclerView.p pVar = new RecyclerView.p(-1, -2);
        ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = this.paragraphMargin;
        this.itemView.setLayoutParams(pVar);
    }

    public void show(RichOtherContent richOtherContent) {
    }
}
