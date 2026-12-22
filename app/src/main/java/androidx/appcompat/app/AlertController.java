package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.q1;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class AlertController {
    public NestedScrollView A;
    public Drawable C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public ImageView f627D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public TextView f628E;
    public TextView F;
    public View G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ListAdapter f629H;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public Handler R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ListView f636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f640k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f641l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f642m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f645p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f646q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f647r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f648s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CharSequence f649t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Message f650u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f651v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Button f652w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f653x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Message f654y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Drawable f655z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f643n = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f626B = 0;
    public int I = -1;
    public int Q = 0;
    public final View.OnClickListener S = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f657b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public void setHasDecor(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f656a, getPaddingRight(), z11 ? getPaddingBottom() : this.f657b);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecycleListView);
            this.f657b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f656a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingTopNoTitle, -1);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message messageObtain = (view != alertController.f644o || (message3 = alertController.f646q) == null) ? (view != alertController.f648s || (message2 = alertController.f650u) == null) ? (view != alertController.f652w || (message = alertController.f654y) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f631b).sendToTarget();
        }
    }

    public static class b {
        public ListAdapter mAdapter;
        public boolean[] mCheckedItems;
        public final Context mContext;
        public Cursor mCursor;
        public View mCustomTitleView;
        public boolean mForceInverseBackground;
        public Drawable mIcon;
        public final LayoutInflater mInflater;
        public String mIsCheckedColumn;
        public boolean mIsMultiChoice;
        public boolean mIsSingleChoice;
        public CharSequence[] mItems;
        public String mLabelColumn;
        public CharSequence mMessage;
        public Drawable mNegativeButtonIcon;
        public DialogInterface.OnClickListener mNegativeButtonListener;
        public CharSequence mNegativeButtonText;
        public Drawable mNeutralButtonIcon;
        public DialogInterface.OnClickListener mNeutralButtonListener;
        public CharSequence mNeutralButtonText;
        public DialogInterface.OnCancelListener mOnCancelListener;
        public DialogInterface.OnMultiChoiceClickListener mOnCheckboxClickListener;
        public DialogInterface.OnClickListener mOnClickListener;
        public DialogInterface.OnDismissListener mOnDismissListener;
        public AdapterView.OnItemSelectedListener mOnItemSelectedListener;
        public DialogInterface.OnKeyListener mOnKeyListener;
        public e mOnPrepareListViewListener;
        public Drawable mPositiveButtonIcon;
        public DialogInterface.OnClickListener mPositiveButtonListener;
        public CharSequence mPositiveButtonText;
        public CharSequence mTitle;
        public View mView;
        public int mViewLayoutResId;
        public int mViewSpacingBottom;
        public int mViewSpacingLeft;
        public int mViewSpacingRight;
        public int mViewSpacingTop;
        public int mIconId = 0;
        public int mIconAttrId = 0;
        public boolean mViewSpacingSpecified = false;
        public int mCheckedItem = -1;
        public boolean mRecycleOnMeasure = true;
        public boolean mCancelable = true;

        public class a extends ArrayAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ RecycleListView f659a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f659a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = b.this.mCheckedItems;
                if (zArr != null && zArr[i10]) {
                    this.f659a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        public class C0010b extends CursorAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f662b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ RecycleListView f663c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ AlertController f664d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0010b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f663c = recycleListView;
                this.f664d = alertController;
                Cursor cursor2 = getCursor();
                this.f661a = cursor2.getColumnIndexOrThrow(b.this.mLabelColumn);
                this.f662b = cursor2.getColumnIndexOrThrow(b.this.mIsCheckedColumn);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f661a));
                this.f663c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f662b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.mInflater.inflate(this.f664d.M, viewGroup, false);
            }
        }

        public class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AlertController f666a;

            public c(AlertController alertController) {
                this.f666a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                b.this.mOnClickListener.onClick(this.f666a.f631b, i10);
                if (b.this.mIsSingleChoice) {
                    return;
                }
                this.f666a.f631b.dismiss();
            }
        }

        public class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ RecycleListView f668a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AlertController f669b;

            public d(RecycleListView recycleListView, AlertController alertController) {
                this.f668a = recycleListView;
                this.f669b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                boolean[] zArr = b.this.mCheckedItems;
                if (zArr != null) {
                    zArr[i10] = this.f668a.isItemChecked(i10);
                }
                b.this.mOnCheckboxClickListener.onClick(this.f669b.f631b, i10, this.f668a.isItemChecked(i10));
            }
        }

        public interface e {
        }

        public b(Context context) {
            this.mContext = context;
            this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public final void a(AlertController alertController) {
            b bVar;
            AlertController alertController2;
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.mInflater.inflate(alertController.L, (ViewGroup) null);
            if (!this.mIsMultiChoice) {
                bVar = this;
                alertController2 = alertController;
                int i10 = bVar.mIsSingleChoice ? alertController2.N : alertController2.O;
                if (bVar.mCursor != null) {
                    dVar = new SimpleCursorAdapter(bVar.mContext, i10, bVar.mCursor, new String[]{bVar.mLabelColumn}, new int[]{R.id.text1});
                } else {
                    dVar = bVar.mAdapter;
                    if (dVar == null) {
                        dVar = new d(bVar.mContext, i10, R.id.text1, bVar.mItems);
                    }
                }
            } else if (this.mCursor == null) {
                bVar = this;
                dVar = bVar.new a(this.mContext, alertController.M, R.id.text1, this.mItems, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                bVar = this;
                alertController2 = alertController;
                dVar = bVar.new C0010b(bVar.mContext, bVar.mCursor, false, recycleListView, alertController2);
            }
            alertController2.f629H = dVar;
            alertController2.I = bVar.mCheckedItem;
            if (bVar.mOnClickListener != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (bVar.mOnCheckboxClickListener != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.mOnItemSelectedListener;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (bVar.mIsSingleChoice) {
                recycleListView.setChoiceMode(1);
            } else if (bVar.mIsMultiChoice) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f636g = recycleListView;
        }

        public void apply(AlertController alertController) {
            AlertController alertController2;
            View view = this.mCustomTitleView;
            if (view != null) {
                alertController.setCustomTitle(view);
            } else {
                CharSequence charSequence = this.mTitle;
                if (charSequence != null) {
                    alertController.setTitle(charSequence);
                }
                Drawable drawable = this.mIcon;
                if (drawable != null) {
                    alertController.setIcon(drawable);
                }
                int i10 = this.mIconId;
                if (i10 != 0) {
                    alertController.setIcon(i10);
                }
                int i11 = this.mIconAttrId;
                if (i11 != 0) {
                    alertController.setIcon(alertController.getIconAttributeResId(i11));
                }
            }
            CharSequence charSequence2 = this.mMessage;
            if (charSequence2 != null) {
                alertController.setMessage(charSequence2);
            }
            CharSequence charSequence3 = this.mPositiveButtonText;
            if (charSequence3 == null && this.mPositiveButtonIcon == null) {
                alertController2 = alertController;
            } else {
                alertController.setButton(-1, charSequence3, this.mPositiveButtonListener, null, this.mPositiveButtonIcon);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.mNegativeButtonText;
            if (charSequence4 != null || this.mNegativeButtonIcon != null) {
                alertController2.setButton(-2, charSequence4, this.mNegativeButtonListener, null, this.mNegativeButtonIcon);
            }
            CharSequence charSequence5 = this.mNeutralButtonText;
            if (charSequence5 != null || this.mNeutralButtonIcon != null) {
                alertController2.setButton(-3, charSequence5, this.mNeutralButtonListener, null, this.mNeutralButtonIcon);
            }
            if (this.mItems != null || this.mCursor != null || this.mAdapter != null) {
                a(alertController2);
            }
            View view2 = this.mView;
            if (view2 != null) {
                if (this.mViewSpacingSpecified) {
                    alertController2.setView(view2, this.mViewSpacingLeft, this.mViewSpacingTop, this.mViewSpacingRight, this.mViewSpacingBottom);
                    return;
                } else {
                    alertController2.setView(view2);
                    return;
                }
            }
            int i12 = this.mViewLayoutResId;
            if (i12 != 0) {
                alertController2.setView(i12);
            }
        }
    }

    public static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference f671a;

        public c(DialogInterface dialogInterface) {
            this.f671a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f671a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public static class d extends ArrayAdapter {
        public d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, w wVar, Window window) {
        this.f630a = context;
        this.f631b = wVar;
        this.f632c = window;
        this.R = new c(wVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.AlertDialog, R$attr.alertDialogStyle, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_android_layout, 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listLayout, 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.O = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listItemLayout, 0);
        this.P = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AlertDialog_showTitle, true);
        this.f633d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        wVar.supportRequestWindowFeature(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public final void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public final ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final int d() {
        int i10 = this.K;
        return i10 == 0 ? this.J : this.Q == 1 ? i10 : this.J;
    }

    public final void e(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f632c.findViewById(R$id.scrollIndicatorUp);
        View viewFindViewById2 = this.f632c.findViewById(R$id.scrollIndicatorDown);
        q1.setScrollIndicators(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    public final void f(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f644o = button;
        button.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f645p) && this.f647r == null) {
            this.f644o.setVisibility(8);
            i10 = 0;
        } else {
            this.f644o.setText(this.f645p);
            Drawable drawable = this.f647r;
            if (drawable != null) {
                int i11 = this.f633d;
                drawable.setBounds(0, 0, i11, i11);
                this.f644o.setCompoundDrawables(this.f647r, null, null, null);
            }
            this.f644o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f648s = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f649t) && this.f651v == null) {
            this.f648s.setVisibility(8);
        } else {
            this.f648s.setText(this.f649t);
            Drawable drawable2 = this.f651v;
            if (drawable2 != null) {
                int i12 = this.f633d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f648s.setCompoundDrawables(this.f651v, null, null, null);
            }
            this.f648s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f652w = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f653x) && this.f655z == null) {
            this.f652w.setVisibility(8);
        } else {
            this.f652w.setText(this.f653x);
            Drawable drawable3 = this.f655z;
            if (drawable3 != null) {
                int i13 = this.f633d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f652w.setCompoundDrawables(this.f655z, null, null, null);
            }
            this.f652w.setVisibility(0);
            i10 |= 4;
        }
        if (k(this.f630a)) {
            if (i10 == 1) {
                b(this.f644o);
            } else if (i10 == 2) {
                b(this.f648s);
            } else if (i10 == 4) {
                b(this.f652w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    public final void g(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f632c.findViewById(R$id.scrollView);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f635f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f636g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f636g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    public Button getButton(int i10) {
        if (i10 == -3) {
            return this.f652w;
        }
        if (i10 == -2) {
            return this.f648s;
        }
        if (i10 != -1) {
            return null;
        }
        return this.f644o;
    }

    public int getIconAttributeResId(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f630a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView getListView() {
        return this.f636g;
    }

    public final void h(ViewGroup viewGroup) {
        View viewInflate = this.f637h;
        if (viewInflate == null) {
            viewInflate = this.f638i != 0 ? LayoutInflater.from(this.f630a).inflate(this.f638i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !a(viewInflate)) {
            this.f632c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f632c.findViewById(R$id.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f643n) {
            frameLayout.setPadding(this.f639j, this.f640k, this.f641l, this.f642m);
        }
        if (this.f636g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    public final void i(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f632c.findViewById(R$id.title_template).setVisibility(8);
            return;
        }
        this.f627D = (ImageView) this.f632c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f634e) || !this.P) {
            this.f632c.findViewById(R$id.title_template).setVisibility(8);
            this.f627D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f632c.findViewById(R$id.alertTitle);
        this.f628E = textView;
        textView.setText(this.f634e);
        int i10 = this.f626B;
        if (i10 != 0) {
            this.f627D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.C;
        if (drawable != null) {
            this.f627D.setImageDrawable(drawable);
        } else {
            this.f628E.setPadding(this.f627D.getPaddingLeft(), this.f627D.getPaddingTop(), this.f627D.getPaddingRight(), this.f627D.getPaddingBottom());
            this.f627D.setVisibility(8);
        }
    }

    public void installContent() {
        this.f631b.setContentView(d());
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f632c.findViewById(R$id.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(R$id.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(R$id.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(R$id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(R$id.customPanel);
        h(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(R$id.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(R$id.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(R$id.buttonPanel);
        ViewGroup viewGroupC = c(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupC2 = c(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupC3 = c(viewFindViewById9, viewFindViewById6);
        g(viewGroupC2);
        f(viewGroupC3);
        i(viewGroupC);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupC == null || viewGroupC.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupC3 == null || viewGroupC3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupC2 != null && (viewFindViewById2 = viewGroupC2.findViewById(R$id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f635f == null && this.f636g == null) ? null : viewGroupC.findViewById(R$id.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupC2 != null && (viewFindViewById = viewGroupC2.findViewById(R$id.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f636g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).setHasDecor(z11, z12);
        }
        if (!z10) {
            View view = this.f636g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                e(viewGroupC2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f636g;
        if (listView2 == null || (listAdapter = this.f629H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    public void setButton(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f653x = charSequence;
            this.f654y = message;
            this.f655z = drawable;
        } else if (i10 == -2) {
            this.f649t = charSequence;
            this.f650u = message;
            this.f651v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f645p = charSequence;
            this.f646q = message;
            this.f647r = drawable;
        }
    }

    public void setButtonPanelLayoutHint(int i10) {
        this.Q = i10;
    }

    public void setCustomTitle(View view) {
        this.G = view;
    }

    public void setIcon(int i10) {
        this.C = null;
        this.f626B = i10;
        ImageView imageView = this.f627D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f627D.setImageResource(this.f626B);
            }
        }
    }

    public void setMessage(CharSequence charSequence) {
        this.f635f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f634e = charSequence;
        TextView textView = this.f628E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(int i10) {
        this.f637h = null;
        this.f638i = i10;
        this.f643n = false;
    }

    public void setView(View view) {
        this.f637h = view;
        this.f638i = 0;
        this.f643n = false;
    }

    public void setIcon(Drawable drawable) {
        this.C = drawable;
        this.f626B = 0;
        ImageView imageView = this.f627D;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setVisibility(0);
                this.f627D.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setView(View view, int i10, int i11, int i12, int i13) {
        this.f637h = view;
        this.f638i = 0;
        this.f643n = true;
        this.f639j = i10;
        this.f640k = i11;
        this.f641l = i12;
        this.f642m = i13;
    }
}
