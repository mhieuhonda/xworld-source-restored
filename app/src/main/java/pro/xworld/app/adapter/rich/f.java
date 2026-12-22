package pro.xworld.app.adapter.rich;

import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;
import pro.xworld.app.net.bean.rich.RichContent;
import pro.xworld.app.net.bean.rich.RichTextContent;
import pro.xworld.app.widget.rich.RichTextContentView;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f38009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RichTextContentView f38010b;

    public f(Context context) {
        super(new LinearLayout(context));
        RecyclerView.p pVar = new RecyclerView.p(-1, -2);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 18.0f, this.itemView.getResources().getDisplayMetrics());
        ((ViewGroup.MarginLayoutParams) pVar).leftMargin = iApplyDimension;
        ((ViewGroup.MarginLayoutParams) pVar).rightMargin = iApplyDimension;
        ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = this.paragraphMargin;
        this.itemView.setLayoutParams(pVar);
        LinearLayout linearLayout = (LinearLayout) this.itemView;
        linearLayout.setOrientation(0);
        this.f38009a = new TextView(context);
        this.f38010b = new RichTextContentView(context);
        linearLayout.addView(this.f38009a, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(this.f38010b, new LinearLayout.LayoutParams(-1, -2));
    }

    public final int b(List list, int i10) {
        RichContent richContent = (RichContent) list.get(i10);
        int i11 = 0;
        if (!(richContent instanceof RichTextContent)) {
            return 0;
        }
        RichTextContent richTextContent = (RichTextContent) richContent;
        for (int i12 = i10 - 1; i12 >= 0; i12--) {
            RichContent richContent2 = (RichContent) list.get(i12);
            if (!(richContent2 instanceof RichTextContent) || ((RichTextContent) richContent2).getFormat() != richTextContent.getFormat()) {
                break;
            }
            i11++;
        }
        return i11;
    }

    public void show(List<RichContent> list, int i10, RichTextContent richTextContent) {
        RecyclerView.p pVar = (RecyclerView.p) this.itemView.getLayoutParams();
        this.f38010b.show(richTextContent);
        if (this.f38010b.getVisibility() != 0) {
            ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = 0;
            return;
        }
        ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = this.paragraphMargin;
        if (!richTextContent.isList()) {
            this.f38009a.setVisibility(8);
            return;
        }
        this.f38009a.setTextColor(this.f38010b.getTextColors());
        this.f38009a.setTextSize(0, this.f38010b.getTextSize());
        RichTextContent.RichTextFormat format = richTextContent.getFormat();
        if (RichTextContent.RichTextFormat.UL == format) {
            this.f38009a.setText("•  ");
        } else if (RichTextContent.RichTextFormat.OL == format) {
            this.f38009a.setText(String.format(Locale.ENGLISH, "%d. ", Integer.valueOf(b(list, i10) + 1)));
        }
        if (i10 < list.size() - 1) {
            int i11 = i10 + 1;
            if ((list.get(i11) instanceof RichTextContent) && ((RichTextContent) list.get(i11)).getFormat() == format) {
                ((ViewGroup.MarginLayoutParams) pVar).bottomMargin = 0;
            }
        }
        this.f38009a.setVisibility(0);
    }
}
