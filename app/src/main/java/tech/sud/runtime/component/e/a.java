package tech.sud.runtime.component.e;

import android.R;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import tech.sud.runtime.component.h.e;

/* JADX INFO: loaded from: classes8.dex */
public class a extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f46245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditText f46246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f46247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f46248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Window f46249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f46250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f46251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0681a f46252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f46253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f46254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f46255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextWatcher f46256l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View.OnClickListener f46257m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView.OnEditorActionListener f46258n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnFocusChangeListener f46259o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private e.a f46260p;

    /* JADX INFO: renamed from: tech.sud.runtime.component.e.a$a, reason: collision with other inner class name */
    public interface InterfaceC0681a {
        void a(int i10);

        void a(String str);

        void b(String str);

        void c(String str);
    }

    public a(Context context, InterfaceC0681a interfaceC0681a, Integer num) {
        super(context);
        this.f46253i = false;
        this.f46254j = "";
        this.f46256l = new TextWatcher() { // from class: tech.sud.runtime.component.e.a.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String string = editable.toString();
                if (string.equals(a.this.f46254j)) {
                    return;
                }
                a.this.f46254j = string;
                a.this.f46252h.a(string);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        };
        this.f46257m = new View.OnClickListener() { // from class: tech.sud.runtime.component.e.a.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.f46252h.b(a.this.getInputString());
                if (a.this.f46251g) {
                    return;
                }
                e.b(a.this.getContext(), a.this.f46246b);
            }
        };
        this.f46258n = new TextView.OnEditorActionListener() { // from class: tech.sud.runtime.component.e.a.5
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                a.this.f46252h.b(a.this.getInputString());
                boolean unused = a.this.f46251g;
                return false;
            }
        };
        this.f46259o = new View.OnFocusChangeListener() { // from class: tech.sud.runtime.component.e.a.6
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z10) {
                if (z10) {
                    return;
                }
                e.b(a.this.getContext(), a.this.f46246b);
            }
        };
        this.f46260p = new e.a() { // from class: tech.sud.runtime.component.e.a.7
            @Override // tech.sud.runtime.component.h.e.a
            public void a(int i10) {
                if (i10 > 0) {
                    Integer num2 = a.this.f46255k;
                    if (num2 != null) {
                        i10 += num2.intValue();
                    }
                    a.this.a(i10);
                } else if (i10 == 0) {
                    a.this.c();
                }
                a.this.setPadding(0, 0, 0, i10);
            }
        };
        setOrientation(1);
        this.f46255k = num;
        this.f46252h = interfaceC0681a;
        Window window = tech.sud.runtime.component.h.c.a(context).getWindow();
        this.f46249e = window;
        this.f46250f = window.getDecorView();
        e.a(getContext(), window, this.f46260p);
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getInputString() {
        Editable text = this.f46246b.getText();
        return text == null ? "" : text.toString();
    }

    private void d() {
        this.f46248d = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        this.f46248d.setLayoutParams(layoutParams);
        this.f46248d.setOnClickListener(new View.OnClickListener() { // from class: tech.sud.runtime.component.e.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.c();
                e.b(a.this.getContext(), a.this.f46246b);
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f46245a = linearLayout;
        linearLayout.setOrientation(0);
        this.f46245a.setGravity(17);
        this.f46245a.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f46246b = new EditText(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.weight = 1.0f;
        this.f46246b.setLayoutParams(layoutParams2);
        this.f46246b.setImeActionLabel("完成", 6);
        this.f46246b.setImeActionLabel("下一个", 5);
        this.f46246b.setImeActionLabel("搜索", 3);
        this.f46246b.setImeActionLabel("前往", 2);
        this.f46246b.setImeActionLabel("发送", 4);
        this.f46246b.addTextChangedListener(this.f46256l);
        this.f46246b.setOnFocusChangeListener(this.f46259o);
        int iA = tech.sud.runtime.component.h.d.a(getContext(), 16.0f);
        int iA2 = tech.sud.runtime.component.h.d.a(getContext(), 13.0f);
        this.f46246b.setPadding(iA, iA2, iA, iA2);
        this.f46246b.setBackgroundColor(-1);
        this.f46246b.setTextSize(16.0f);
        this.f46246b.setTextColor(-16777216);
        Button button = new Button(getContext());
        this.f46247c = button;
        button.setText(R.string.ok);
        this.f46247c.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f46247c.setOnClickListener(this.f46257m);
    }

    public void b() {
        EditText editText = this.f46246b;
        if (editText == null || editText.getParent() == null) {
            return;
        }
        this.f46245a.removeAllViews();
        removeAllViews();
        this.f46252h.c(getInputString());
    }

    public void c() {
        if (this.f46253i) {
            this.f46253i = false;
            e.b(getContext(), this.f46246b);
            b();
        }
    }

    public void a() {
        e.a(this.f46249e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[PHI: r5
      0x0045: PHI (r5v7 int) = (r5v6 int), (r5v8 int) binds: [B:12:0x003d, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r4, int r5, boolean r6, boolean r7, int r8) {
        /*
            r3 = this;
            android.widget.EditText r0 = r3.f46246b
            r0.setText(r4)
            r4 = 0
            r0 = 1
            if (r5 <= 0) goto L18
            android.widget.EditText r1 = r3.f46246b
            android.text.InputFilter$LengthFilter r2 = new android.text.InputFilter$LengthFilter
            r2.<init>(r5)
            android.text.InputFilter[] r5 = new android.text.InputFilter[r0]
            r5[r4] = r2
            r1.setFilters(r5)
            goto L1f
        L18:
            android.widget.EditText r5 = r3.f46246b
            android.text.InputFilter[] r4 = new android.text.InputFilter[r4]
            r5.setFilters(r4)
        L1f:
            if (r6 == 0) goto L36
            android.widget.EditText r4 = r3.f46246b
            r5 = 8
            r4.setMaxLines(r5)
            android.widget.EditText r4 = r3.f46246b
            r5 = 131073(0x20001, float:1.83672E-40)
            r4.setInputType(r5)
            android.widget.EditText r4 = r3.f46246b
            r4.setImeOptions(r0)
            goto L5c
        L36:
            r4 = 6
            if (r8 == 0) goto L4a
            if (r8 == r0) goto L49
            r5 = 3
            r1 = 2
            if (r8 == r1) goto L45
            if (r8 == r5) goto L47
            r5 = 4
            if (r8 == r5) goto L45
            goto L4a
        L45:
            r4 = r5
            goto L4a
        L47:
            r4 = r1
            goto L4a
        L49:
            r4 = 5
        L4a:
            r5 = 33554432(0x2000000, float:9.403955E-38)
            r4 = r4 | r5
            android.widget.EditText r5 = r3.f46246b
            r5.setSingleLine(r0)
            android.widget.EditText r5 = r3.f46246b
            r5.setInputType(r0)
            android.widget.EditText r5 = r3.f46246b
            r5.setImeOptions(r4)
        L5c:
            android.widget.EditText r4 = r3.f46246b
            android.view.ViewParent r4 = r4.getParent()
            if (r4 != 0) goto L8c
            android.view.View r4 = r3.f46248d
            r3.addView(r4)
            android.widget.LinearLayout r4 = r3.f46245a
            r3.addView(r4)
            android.widget.LinearLayout r4 = r3.f46245a
            android.widget.EditText r5 = r3.f46246b
            r4.addView(r5)
            if (r6 == 0) goto L85
            android.widget.LinearLayout r4 = r3.f46245a
            android.widget.Button r5 = r3.f46247c
            r4.addView(r5)
            android.widget.EditText r4 = r3.f46246b
            r5 = 0
            r4.setOnEditorActionListener(r5)
            goto L8c
        L85:
            android.widget.EditText r4 = r3.f46246b
            android.widget.TextView$OnEditorActionListener r5 = r3.f46258n
            r4.setOnEditorActionListener(r5)
        L8c:
            r3.f46251g = r7
            tech.sud.runtime.component.e.a$1 r4 = new tech.sud.runtime.component.e.a$1
            r4.<init>()
            r3.post(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.sud.runtime.component.e.a.a(java.lang.String, int, boolean, boolean, int):void");
    }

    public void a(String str) {
        this.f46246b.setText(str);
        this.f46246b.setSelection(str.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        if (this.f46253i || this.f46246b.getParent() == null) {
            return;
        }
        this.f46253i = true;
        this.f46252h.a(i10);
    }
}
