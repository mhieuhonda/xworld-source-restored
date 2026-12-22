package pro.xworld.app.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.R$mipmap;
import pro.xworld.app.net.bean.SearchKeyword;

/* JADX INFO: loaded from: classes8.dex */
public class FlowRecordLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutInflater f41892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f41893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f41894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f41895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f41896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f41897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f41902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f41903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41904m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f41905n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f41906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f41907p;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f41908a;

        public a(List list) {
            this.f41908a = list;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FlowRecordLayout.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            FlowRecordLayout flowRecordLayout = FlowRecordLayout.this;
            flowRecordLayout.setRecordView(this.f41908a, flowRecordLayout.isOverBaseLine());
        }
    }

    public interface b {
        void onExpandClick(boolean z10);

        void onTagClick(View view, int i10);
    }

    public FlowRecordLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(FlowRecordLayout flowRecordLayout, FrameLayout frameLayout, int i10, View view) {
        b bVar = flowRecordLayout.f41907p;
        if (bVar != null) {
            bVar.onTagClick(frameLayout, i10);
        }
    }

    public static /* synthetic */ void b(FlowRecordLayout flowRecordLayout, View view) {
        b bVar = flowRecordLayout.f41907p;
        if (bVar != null) {
            bVar.onExpandClick(flowRecordLayout.f41905n);
        }
    }

    public static /* synthetic */ void c(FlowRecordLayout flowRecordLayout, View view) {
        b bVar = flowRecordLayout.f41907p;
        if (bVar != null) {
            bVar.onExpandClick(flowRecordLayout.f41905n);
        }
    }

    public static /* synthetic */ void d(FlowRecordLayout flowRecordLayout, FrameLayout frameLayout, int i10, View view) {
        b bVar = flowRecordLayout.f41907p;
        if (bVar != null) {
            bVar.onTagClick(frameLayout, i10);
        }
    }

    public static /* synthetic */ void f(FlowRecordLayout flowRecordLayout, FrameLayout frameLayout, int i10, View view) {
        b bVar = flowRecordLayout.f41907p;
        if (bVar != null) {
            bVar.onTagClick(frameLayout, i10);
        }
    }

    public final FrameLayout g(SearchKeyword searchKeyword) {
        FrameLayout frameLayout = (FrameLayout) this.f41892a.inflate(R$layout.item_search_flow, (ViewGroup) this, false);
        TextView textView = (TextView) frameLayout.findViewById(R$id.tv_flow);
        try {
            textView.setText(searchKeyword.getKeywords());
            Boolean hot = searchKeyword.getHot();
            if (hot == null || !hot.booleanValue()) {
                return frameLayout;
            }
            textView.setCompoundDrawablesWithIntrinsicBounds(R$mipmap.ic_search_hot1, 0, 0, 0);
            textView.setCompoundDrawablePadding(2);
            return frameLayout;
        } catch (Exception e10) {
            e10.printStackTrace();
            return frameLayout;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public boolean getExpandable() {
        return this.f41905n;
    }

    public boolean isOverBaseLine() {
        return this.f41903l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int size = this.f41893b.size();
        int iIntValue = 0;
        for (int i14 = 0; i14 < size; i14++) {
            List list = (List) this.f41893b.get(i14);
            int size2 = list.size();
            int i15 = 0;
            for (int i16 = 0; i16 < size2; i16++) {
                View view = (View) list.get(i16);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int i17 = i15 + marginLayoutParams.leftMargin;
                int i18 = marginLayoutParams.topMargin + iIntValue;
                int measuredWidth = view.getMeasuredWidth() + i17;
                view.layout(i17, i18, measuredWidth, view.getMeasuredHeight() + i18);
                i15 = marginLayoutParams.rightMargin + measuredWidth;
            }
            iIntValue += ((Integer) this.f41895d.get(i14)).intValue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x013d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.views.FlowRecordLayout.onMeasure(int, int):void");
    }

    public void setBaseLineCount(int i10) {
        this.f41901j = i10;
    }

    public void setExpandable(final boolean z10) {
        int size;
        removeAllViews();
        this.f41892a = LayoutInflater.from(getContext());
        this.f41898g = false;
        this.f41897f = true;
        this.f41905n = z10;
        if (z10) {
            size = this.f41900i;
            if (size <= 0) {
                size = this.f41902k.size();
            }
        } else {
            size = this.f41899h;
        }
        for (final int i10 = 0; i10 < size; i10++) {
            final FrameLayout frameLayoutG = g((SearchKeyword) this.f41902k.get(i10));
            addView(frameLayoutG);
            frameLayoutG.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.views.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlowRecordLayout.d(this.f42110a, frameLayoutG, i10, view);
                }
            });
        }
        if (this.f41906o || !z10) {
            ImageView imageView = (ImageView) this.f41892a.inflate(R$layout.item_search_more, (ViewGroup) this, false);
            this.f41896e = imageView;
            addView(imageView);
            this.f41896e.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.views.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f42191a.f41907p.onExpandClick(z10);
                }
            });
        }
    }

    public void setMaxLineCount(int i10) {
        this.f41904m = i10;
    }

    public void setNeedShow(boolean z10) {
        this.f41906o = z10;
    }

    public void setOnTagClickListener(b bVar) {
        this.f41907p = bVar;
    }

    public void setRecordView(List<SearchKeyword> list) {
        this.f41893b.clear();
        this.f41898g = true;
        this.f41899h = 0;
        this.f41900i = 0;
        this.f41905n = false;
        this.f41902k = list;
        this.f41892a = LayoutInflater.from(getContext());
        removeAllViews();
        for (final int i10 = 0; i10 < list.size(); i10++) {
            final FrameLayout frameLayoutG = g(list.get(i10));
            addView(frameLayoutG);
            frameLayoutG.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.views.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FlowRecordLayout.f(this.f42921a, frameLayoutG, i10, view);
                }
            });
        }
        ImageView imageView = (ImageView) this.f41892a.inflate(R$layout.item_search_more, (ViewGroup) this, false);
        this.f41896e = imageView;
        addView(imageView);
        this.f41896e.setOnClickListener(new View.OnClickListener() { // from class: pro.xworld.app.views.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlowRecordLayout.b(this.f42098a, view);
            }
        });
        requestLayout();
    }

    public void updateChildren(List<SearchKeyword> list) {
        setRecordView(list);
        getViewTreeObserver().addOnGlobalLayoutListener(new a(list));
    }

    public FlowRecordLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowRecordLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41893b = new ArrayList();
        this.f41894c = new ArrayList();
        this.f41895d = new ArrayList();
        this.f41898g = true;
        this.f41901j = 2;
        this.f41904m = 10;
        this.f41906o = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setRecordView(java.util.List<pro.xworld.app.net.bean.SearchKeyword> r6, boolean r7) {
        /*
            r5 = this;
            r0 = 0
            r5.f41898g = r0
            r5.removeAllViews()
            r5.f41897f = r7
            android.content.Context r1 = r5.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r5.f41892a = r1
            r5.f41902k = r6
            if (r7 != 0) goto L1b
        L16:
            int r1 = r6.size()
            goto L26
        L1b:
            boolean r1 = r5.f41905n
            if (r1 != 0) goto L22
            int r1 = r5.f41899h
            goto L26
        L22:
            int r1 = r5.f41900i
            if (r1 <= 0) goto L16
        L26:
            r2 = r0
        L27:
            if (r2 >= r1) goto L41
            java.lang.Object r3 = r6.get(r2)
            pro.xworld.app.net.bean.SearchKeyword r3 = (pro.xworld.app.net.bean.SearchKeyword) r3
            android.widget.FrameLayout r3 = r5.g(r3)
            r5.addView(r3)
            pro.xworld.app.views.x r4 = new pro.xworld.app.views.x
            r4.<init>()
            r3.setOnClickListener(r4)
            int r2 = r2 + 1
            goto L27
        L41:
            if (r7 == 0) goto L64
            boolean r6 = r5.f41906o
            if (r6 != 0) goto L4b
            boolean r6 = r5.f41905n
            if (r6 != 0) goto L64
        L4b:
            android.view.LayoutInflater r6 = r5.f41892a
            int r7 = pro.xworld.app.R$layout.item_search_more
            android.view.View r6 = r6.inflate(r7, r5, r0)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r5.f41896e = r6
            r5.addView(r6)
            android.widget.ImageView r6 = r5.f41896e
            pro.xworld.app.views.y r7 = new pro.xworld.app.views.y
            r7.<init>()
            r6.setOnClickListener(r7)
        L64:
            r5.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.views.FlowRecordLayout.setRecordView(java.util.List, boolean):void");
    }
}
