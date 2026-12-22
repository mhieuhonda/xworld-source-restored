package tech.sud.runtime.component.a;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayDeque;
import java.util.Iterator;
import org.web3j.abi.datatypes.d;

/* JADX INFO: loaded from: classes8.dex */
class b extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayDeque<c> f46120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f46121b;

    public b(Context context, int i10) {
        super(context);
        this.f46120a = new ArrayDeque<>();
        this.f46121b = 30000L;
        if (i10 > 0) {
            this.f46121b = i10 * 1000;
        }
        setOrientation(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        int childCount = getChildCount();
        if (childCount <= 1 || getChildAt(childCount - 1).getBottom() <= getContext().getResources().getDisplayMetrics().heightPixels - b()) {
            return;
        }
        removeViewAt(0);
        post(new Runnable() { // from class: tech.sud.runtime.component.a.b.3
            @Override // java.lang.Runnable
            public void run() {
                b.this.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        ArrayDeque arrayDeque = new ArrayDeque();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            Long l10 = (Long) childAt.getTag();
            if (l10 != null && jCurrentTimeMillis - l10.longValue() >= this.f46121b) {
                arrayDeque.addLast(childAt);
            }
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            removeView((View) it.next());
        }
        arrayDeque.clear();
    }

    private int b() {
        Context context = getContext();
        if (context.getResources().getIdentifier("config_showNavigationBar", d.TYPE_NAME, "android") == 0) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    public void a(int i10, String str) {
        if (str != null) {
            this.f46120a.addLast(new c(i10, str));
        }
    }

    public void a() {
        if (this.f46120a.isEmpty()) {
            return;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        for (c cVar : this.f46120a) {
            TextView textViewA = a(cVar.a());
            textViewA.setTag(lValueOf);
            textViewA.setBackgroundColor(-16777216);
            textViewA.setAlpha(0.5f);
            addView(textViewA);
            int iB = cVar.b();
            if (iB == 1) {
                textViewA.setTextColor(-256);
            } else if (iB == 2) {
                textViewA.setTextColor(y4.a.CATEGORY_MASK);
            }
        }
        this.f46120a.clear();
        post(new Runnable() { // from class: tech.sud.runtime.component.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.c();
            }
        });
        if (this.f46121b > 0) {
            postDelayed(new Runnable() { // from class: tech.sud.runtime.component.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.d();
                }
            }, this.f46121b);
        }
    }

    private TextView a(String str) {
        TextView textView = new TextView(getContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setBackgroundColor(y4.a.CATEGORY_MASK);
        textView.getBackground().setAlpha(a.f46110a);
        textView.setText(str);
        textView.setTextSize(0, a.f46111b);
        textView.setGravity(16);
        textView.setPadding(5, 0, 0, 0);
        return textView;
    }
}
