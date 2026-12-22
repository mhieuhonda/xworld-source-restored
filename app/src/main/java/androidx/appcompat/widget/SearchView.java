package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import androidx.core.view.q1;
import androidx.customview.view.AbsSavedState;
import com.google.android.gms.actions.SearchIntents;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements s1.c {
    public static final o V;
    public boolean A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f1278B;
    public boolean C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f1279D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f1280E;
    public boolean F;
    public CharSequence G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public CharSequence f1281H;
    public boolean I;
    public int J;
    public SearchableInfo K;
    public Bundle L;
    public final Runnable M;
    public Runnable N;
    public final WeakHashMap O;
    public final View.OnClickListener P;
    public View.OnKeyListener Q;
    public final TextView.OnEditorActionListener R;
    public final AdapterView.OnItemClickListener S;
    public final AdapterView.OnItemSelectedListener T;
    public TextWatcher U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchAutoComplete f1282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f1284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f1286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f1287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f1288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f1289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f1290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f1291j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f1292k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect f1293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f1294m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f1295n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImageView f1296o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Drawable f1297p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1298q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f1299r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Intent f1300s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Intent f1301t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CharSequence f1302u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View.OnFocusChangeListener f1303v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View.OnClickListener f1304w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1305x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1306y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public androidx.cursoradapter.widget.a f1307z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean isIconified;

        public class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.isIconified + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.isIconified));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.isIconified = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SearchView f1309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Runnable f1311d;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.c();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        public void a() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.V.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        public boolean b() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        public void c() {
            if (this.f1310c) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1310c = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1308a <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1310c) {
                removeCallbacks(this.f1311d);
                post(this.f1311d);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f1309b.z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1309b.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f1309b.hasFocus() && getVisibility() == 0) {
                this.f1310c = true;
                if (SearchView.n(getContext())) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f1310c = false;
                removeCallbacks(this.f1311d);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f1310c = true;
                    return;
                }
                this.f1310c = false;
                removeCallbacks(this.f1311d);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f1309b = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f1308a = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R$attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f1311d = new a();
            this.f1308a = getThreshold();
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.y(charSequence);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.E();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.cursoradapter.widget.a aVar = SearchView.this.f1307z;
            if (aVar instanceof h0) {
                aVar.changeCursor(null);
            }
        }
    }

    public class d implements View.OnFocusChangeListener {
        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1303v;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    public class e implements View.OnLayoutChangeListener {
        public e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.d();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1286e) {
                searchView.v();
                return;
            }
            if (view == searchView.f1288g) {
                searchView.s();
                return;
            }
            if (view == searchView.f1287f) {
                searchView.w();
            } else if (view == searchView.f1289h) {
                searchView.A();
            } else if (view == searchView.f1282a) {
                searchView.j();
            }
        }
    }

    public class g implements View.OnKeyListener {
        public g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.K == null) {
                return false;
            }
            if (searchView.f1282a.isPopupShowing() && SearchView.this.f1282a.getListSelection() != -1) {
                return SearchView.this.x(view, i10, keyEvent);
            }
            if (SearchView.this.f1282a.b() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.q(0, null, searchView2.f1282a.getText().toString());
            return true;
        }
    }

    public class h implements TextView.OnEditorActionListener {
        public h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.w();
            return true;
        }
    }

    public class i implements AdapterView.OnItemClickListener {
        public i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.t(i10, 0, null);
        }
    }

    public class j implements AdapterView.OnItemSelectedListener {
        public j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.u(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public static class k {
        public static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        public static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
    }

    public interface m {
    }

    public interface n {
    }

    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Method f1323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f1324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Method f1325c;

        public o() {
            this.f1323a = null;
            this.f1324b = null;
            this.f1325c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f1323a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f1324b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1325c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        public static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        public void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1324b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        public void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1323a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        public void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1325c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static class p extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f1326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f1327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f1328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rect f1329d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1330e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1331f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1330e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1327b = new Rect();
            this.f1329d = new Rect();
            this.f1328c = new Rect();
            setBounds(rect, rect2);
            this.f1326a = view;
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f1331f;
                    if (z11 && !this.f1329d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else {
                    if (action == 3) {
                        z11 = this.f1331f;
                        this.f1331f = false;
                    }
                    z10 = true;
                    z12 = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f1327b.contains(x10, y10)) {
                this.f1331f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.f1328c.contains(x10, y10)) {
                Rect rect = this.f1328c;
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(this.f1326a.getWidth() / 2, this.f1326a.getHeight() / 2);
            }
            return this.f1326a.dispatchTouchEvent(motionEvent);
        }

        public void setBounds(Rect rect, Rect rect2) {
            this.f1327b.set(rect);
            this.f1329d.set(rect);
            Rect rect3 = this.f1329d;
            int i10 = this.f1330e;
            rect3.inset(-i10, -i10);
            this.f1328c.set(rect2);
        }
    }

    static {
        V = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.abc_search_view_preferred_width);
    }

    public static boolean n(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public void A() {
        SearchableInfo searchableInfo = this.K;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(h(this.f1300s, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(g(this.f1301t, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    public final void B() {
        post(this.M);
    }

    public final void C(int i10) {
        Editable text = this.f1282a.getText();
        Cursor cursor = this.f1307z.getCursor();
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.f1307z.convertToString(cursor);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    public final void D() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f1282a.getText());
        this.f1288g.setVisibility(!zIsEmpty || (this.f1305x && !this.I) ? 0 : 8);
        Drawable drawable = this.f1288g.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void E() {
        int[] iArr = this.f1282a.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f1284c.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1285d.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void F() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1282a;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(l(queryHint));
    }

    public final void G() {
        this.f1282a.setThreshold(this.K.getSuggestThreshold());
        this.f1282a.setImeOptions(this.K.getImeOptions());
        int inputType = this.K.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.K.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f1282a.setInputType(inputType);
        androidx.cursoradapter.widget.a aVar = this.f1307z;
        if (aVar != null) {
            aVar.changeCursor(null);
        }
        if (this.K.getSuggestAuthority() != null) {
            h0 h0Var = new h0(getContext(), this, this.K, this.O);
            this.f1307z = h0Var;
            this.f1282a.setAdapter(h0Var);
            ((h0) this.f1307z).setQueryRefinement(this.C ? 2 : 1);
        }
    }

    public final void H() {
        this.f1285d.setVisibility((o() && (this.f1287f.getVisibility() == 0 || this.f1289h.getVisibility() == 0)) ? 0 : 8);
    }

    public final void I(boolean z10) {
        this.f1287f.setVisibility((this.A && o() && hasFocus() && (z10 || !this.F)) ? 0 : 8);
    }

    public final void J(boolean z10) {
        this.f1306y = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f1282a.getText());
        this.f1286e.setVisibility(i11);
        I(!zIsEmpty);
        this.f1283b.setVisibility(z10 ? 8 : 0);
        if (this.f1296o.getDrawable() != null && !this.f1305x) {
            i10 = 0;
        }
        this.f1296o.setVisibility(i10);
        D();
        K(zIsEmpty);
        H();
    }

    public final void K(boolean z10) {
        int i10 = 8;
        if (this.F && !isIconified() && z10) {
            this.f1287f.setVisibility(8);
            i10 = 0;
        }
        this.f1289h.setVisibility(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1279D = true;
        super.clearFocus();
        this.f1282a.clearFocus();
        this.f1282a.setImeVisibility(false);
        this.f1279D = false;
    }

    public void d() {
        if (this.f1290i.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1284c.getPaddingLeft();
            Rect rect = new Rect();
            boolean zIsLayoutRtl = x0.isLayoutRtl(this);
            int dimensionPixelSize = this.f1305x ? resources.getDimensionPixelSize(R$dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R$dimen.abc_dropdownitem_text_padding_left) : 0;
            this.f1282a.getDropDownBackground().getPadding(rect);
            this.f1282a.setDropDownHorizontalOffset(zIsLayoutRtl ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f1282a.setDropDownWidth((((this.f1290i.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public final Intent e(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1281H);
        if (str3 != null) {
            intent.putExtra(SearchIntents.EXTRA_QUERY, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.L;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.K.getSearchActivity());
        return intent;
    }

    public final Intent f(Cursor cursor, int i10, String str) {
        int position;
        String columnString;
        try {
            String columnString2 = h0.getColumnString(cursor, "suggest_intent_action");
            if (columnString2 == null) {
                columnString2 = this.K.getSuggestIntentAction();
            }
            if (columnString2 == null) {
                columnString2 = "android.intent.action.SEARCH";
            }
            String str2 = columnString2;
            String columnString3 = h0.getColumnString(cursor, "suggest_intent_data");
            if (columnString3 == null) {
                columnString3 = this.K.getSuggestIntentData();
            }
            if (columnString3 != null && (columnString = h0.getColumnString(cursor, "suggest_intent_data_id")) != null) {
                columnString3 = columnString3 + "/" + Uri.encode(columnString);
            }
            return e(str2, columnString3 == null ? null : Uri.parse(columnString3), h0.getColumnString(cursor, "suggest_intent_extra_data"), h0.getColumnString(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            return null;
        }
    }

    public final Intent g(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.L;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public int getImeOptions() {
        return this.f1282a.getImeOptions();
    }

    public int getInputType() {
        return this.f1282a.getInputType();
    }

    public int getMaxWidth() {
        return this.f1280E;
    }

    public CharSequence getQuery() {
        return this.f1282a.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1278B;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.K;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f1302u : getContext().getText(this.K.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f1299r;
    }

    public int getSuggestionRowLayout() {
        return this.f1298q;
    }

    public androidx.cursoradapter.widget.a getSuggestionsAdapter() {
        return this.f1307z;
    }

    public final Intent h(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    public final void i() {
        this.f1282a.dismissDropDown();
    }

    public boolean isIconfiedByDefault() {
        return this.f1305x;
    }

    public boolean isIconified() {
        return this.f1306y;
    }

    public boolean isQueryRefinementEnabled() {
        return this.C;
    }

    public boolean isSubmitButtonEnabled() {
        return this.A;
    }

    public void j() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f1282a);
            return;
        }
        o oVar = V;
        oVar.b(this.f1282a);
        oVar.a(this.f1282a);
    }

    public final void k(View view, Rect rect) {
        view.getLocationInWindow(this.f1294m);
        getLocationInWindow(this.f1295n);
        int[] iArr = this.f1294m;
        int i10 = iArr[1];
        int[] iArr2 = this.f1295n;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    public final CharSequence l(CharSequence charSequence) {
        if (!this.f1305x || this.f1297p == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f1282a.getTextSize()) * 1.25d);
        this.f1297p.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1297p), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public final boolean m() {
        SearchableInfo searchableInfo = this.K;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = this.K.getVoiceSearchLaunchWebSearch() ? this.f1300s : this.K.getVoiceSearchLaunchRecognizer() ? this.f1301t : null;
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean o() {
        return (this.A || this.F) && !isIconified();
    }

    @Override // s1.c
    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        J(true);
        this.f1282a.setImeOptions(this.J);
        this.I = false;
    }

    @Override // s1.c
    public void onActionViewExpanded() {
        if (this.I) {
            return;
        }
        this.I = true;
        int imeOptions = this.f1282a.getImeOptions();
        this.J = imeOptions;
        this.f1282a.setImeOptions(imeOptions | MediaHttpDownloader.MAXIMUM_CHUNK_SIZE);
        this.f1282a.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.M);
        post(this.N);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            k(this.f1282a, this.f1292k);
            Rect rect = this.f1293l;
            Rect rect2 = this.f1292k;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            p pVar = this.f1291j;
            if (pVar != null) {
                pVar.setBounds(this.f1293l, this.f1292k);
                return;
            }
            p pVar2 = new p(this.f1293l, this.f1292k, this.f1282a);
            this.f1291j = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        if (isIconified()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f1280E;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f1280E;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f1280E) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public void onQueryRefine(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        J(savedState.isIconified);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.isIconified = isIconified();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        B();
    }

    public final void p(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e("SearchView", "Failed launch activity: " + intent, e10);
        }
    }

    public void q(int i10, String str, String str2) {
        getContext().startActivity(e("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    public final boolean r(int i10, int i11, String str) {
        Cursor cursor = this.f1307z.getCursor();
        if (cursor == null || !cursor.moveToPosition(i10)) {
            return false;
        }
        p(f(cursor, i11, str));
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.f1279D || !isFocusable()) {
            return false;
        }
        if (isIconified()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f1282a.requestFocus(i10, rect);
        if (zRequestFocus) {
            J(false);
        }
        return zRequestFocus;
    }

    public void s() {
        if (!TextUtils.isEmpty(this.f1282a.getText())) {
            this.f1282a.setText("");
            this.f1282a.requestFocus();
            this.f1282a.setImeVisibility(true);
        } else if (this.f1305x) {
            clearFocus();
            J(true);
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.L = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            s();
        } else {
            v();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f1305x == z10) {
            return;
        }
        this.f1305x = z10;
        J(z10);
        F();
    }

    public void setImeOptions(int i10) {
        this.f1282a.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f1282a.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f1280E = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1303v = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1304w = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
    }

    public void setQuery(CharSequence charSequence, boolean z10) {
        this.f1282a.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1282a;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1281H = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        w();
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f1278B = charSequence;
        F();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.C = z10;
        androidx.cursoradapter.widget.a aVar = this.f1307z;
        if (aVar instanceof h0) {
            ((h0) aVar).setQueryRefinement(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.K = searchableInfo;
        if (searchableInfo != null) {
            G();
            F();
        }
        boolean zM = m();
        this.F = zM;
        if (zM) {
            this.f1282a.setPrivateImeOptions("nm");
        }
        J(isIconified());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.A = z10;
        J(isIconified());
    }

    public void setSuggestionsAdapter(androidx.cursoradapter.widget.a aVar) {
        this.f1307z = aVar;
        this.f1282a.setAdapter(aVar);
    }

    public boolean t(int i10, int i11, String str) {
        r(i10, 0, null);
        this.f1282a.setImeVisibility(false);
        i();
        return true;
    }

    public boolean u(int i10) {
        C(i10);
        return true;
    }

    public void v() {
        J(false);
        this.f1282a.requestFocus();
        this.f1282a.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1304w;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void w() {
        Editable text = this.f1282a.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.K != null) {
            q(0, null, text.toString());
        }
        this.f1282a.setImeVisibility(false);
        i();
    }

    public boolean x(View view, int i10, KeyEvent keyEvent) {
        if (this.K != null && this.f1307z != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return t(this.f1282a.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.f1282a.setSelection(i10 == 21 ? 0 : this.f1282a.length());
                this.f1282a.setListSelection(0);
                this.f1282a.clearListSelection();
                this.f1282a.a();
                return true;
            }
            if (i10 == 19) {
                this.f1282a.getListSelection();
                return false;
            }
        }
        return false;
    }

    public void y(CharSequence charSequence) {
        Editable text = this.f1282a.getText();
        this.f1281H = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        I(!zIsEmpty);
        K(zIsEmpty);
        D();
        H();
        this.G = charSequence.toString();
    }

    public void z() {
        J(isIconified());
        B();
        if (this.f1282a.hasFocus()) {
            j();
        }
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.searchViewStyle);
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1292k = new Rect();
        this.f1293l = new Rect();
        this.f1294m = new int[2];
        this.f1295n = new int[2];
        this.M = new b();
        this.N = new c();
        this.O = new WeakHashMap();
        f fVar = new f();
        this.P = fVar;
        this.Q = new g();
        h hVar = new h();
        this.R = hVar;
        i iVar = new i();
        this.S = iVar;
        j jVar = new j();
        this.T = jVar;
        this.U = new a();
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(context, attributeSet, R$styleable.SearchView, i10, 0);
        q1.saveAttributeDataForStyleable(this, context, R$styleable.SearchView, attributeSet, m0VarObtainStyledAttributes.getWrappedTypeArray(), i10, 0);
        LayoutInflater.from(context).inflate(m0VarObtainStyledAttributes.getResourceId(R$styleable.SearchView_layout, R$layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R$id.search_src_text);
        this.f1282a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1283b = findViewById(R$id.search_edit_frame);
        View viewFindViewById = findViewById(R$id.search_plate);
        this.f1284c = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.submit_area);
        this.f1285d = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R$id.search_button);
        this.f1286e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.search_go_btn);
        this.f1287f = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R$id.search_close_btn);
        this.f1288g = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R$id.search_voice_btn);
        this.f1289h = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R$id.search_mag_icon);
        this.f1296o = imageView5;
        q1.setBackground(viewFindViewById, m0VarObtainStyledAttributes.getDrawable(R$styleable.SearchView_queryBackground));
        q1.setBackground(viewFindViewById2, m0VarObtainStyledAttributes.getDrawable(R$styleable.SearchView_submitBackground));
        imageView.setImageDrawable(m0VarObtainStyledAttributes.getDrawable(R$styleable.SearchView_searchIcon));
        imageView2.setImageDrawable(m0VarObtainStyledAttributes.getDrawable(R$styleable.SearchView_goIcon));
        imageView3.setImageDrawable(m0VarObtainStyledAttributes.getDrawable(R$styleable.SearchView_closeIcon));
        imageView4.setImageDrawable(m0VarObtainStyledAttributes.getDrawable(R$styleable.SearchView_voiceIcon));
        imageView5.setImageDrawable(m0VarObtainStyledAttributes.getDrawable(R$styleable.SearchView_searchIcon));
        this.f1297p = m0VarObtainStyledAttributes.getDrawable(R$styleable.SearchView_searchHintIcon);
        r0.setTooltipText(imageView, getResources().getString(R$string.abc_searchview_description_search));
        this.f1298q = m0VarObtainStyledAttributes.getResourceId(R$styleable.SearchView_suggestionRowLayout, R$layout.abc_search_dropdown_item_icons_2line);
        this.f1299r = m0VarObtainStyledAttributes.getResourceId(R$styleable.SearchView_commitIcon, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.U);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.Q);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(m0VarObtainStyledAttributes.getBoolean(R$styleable.SearchView_iconifiedByDefault, true));
        int dimensionPixelSize = m0VarObtainStyledAttributes.getDimensionPixelSize(R$styleable.SearchView_android_maxWidth, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f1302u = m0VarObtainStyledAttributes.getText(R$styleable.SearchView_defaultQueryHint);
        this.f1278B = m0VarObtainStyledAttributes.getText(R$styleable.SearchView_queryHint);
        int i11 = m0VarObtainStyledAttributes.getInt(R$styleable.SearchView_android_imeOptions, -1);
        if (i11 != -1) {
            setImeOptions(i11);
        }
        int i12 = m0VarObtainStyledAttributes.getInt(R$styleable.SearchView_android_inputType, -1);
        if (i12 != -1) {
            setInputType(i12);
        }
        setFocusable(m0VarObtainStyledAttributes.getBoolean(R$styleable.SearchView_android_focusable, true));
        m0VarObtainStyledAttributes.recycle();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f1300s = intent;
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1301t = intent2;
        intent2.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f1290i = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        J(this.f1305x);
        F();
    }

    private void setQuery(CharSequence charSequence) {
        this.f1282a.setText(charSequence);
        this.f1282a.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }
}
