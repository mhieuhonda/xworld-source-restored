package n5;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.core.util.i;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33404c;

    /* JADX INFO: renamed from: n5.a$a, reason: collision with other inner class name */
    public static class C0483a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EditText f33405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f33406b;

        public C0483a(EditText editText, boolean z10) {
            this.f33405a = editText;
            g gVar = new g(editText, z10);
            this.f33406b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(n5.b.getInstance());
        }

        @Override // n5.a.b
        public KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // n5.a.b
        public boolean b() {
            return this.f33406b.isEnabled();
        }

        @Override // n5.a.b
        public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f33405a, inputConnection, editorInfo);
        }

        @Override // n5.a.b
        public void d(int i10) {
            this.f33406b.c(i10);
        }

        @Override // n5.a.b
        public void e(boolean z10) {
            this.f33406b.setEnabled(z10);
        }

        @Override // n5.a.b
        public void f(int i10) {
            this.f33406b.d(i10);
        }
    }

    public static class b {
        public abstract KeyListener a(KeyListener keyListener);

        public abstract boolean b();

        public abstract InputConnection c(InputConnection inputConnection, EditorInfo editorInfo);

        public abstract void d(int i10);

        public abstract void e(boolean z10);

        public abstract void f(int i10);
    }

    public a(@NonNull EditText editText) {
        this(editText, true);
    }

    public int getEmojiReplaceStrategy() {
        return this.f33404c;
    }

    public KeyListener getKeyListener(KeyListener keyListener) {
        return this.f33402a.a(keyListener);
    }

    public int getMaxEmojiCount() {
        return this.f33403b;
    }

    public boolean isEnabled() {
        return this.f33402a.b();
    }

    public InputConnection onCreateInputConnection(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f33402a.c(inputConnection, editorInfo);
    }

    public void setEmojiReplaceStrategy(int i10) {
        this.f33404c = i10;
        this.f33402a.d(i10);
    }

    public void setEnabled(boolean z10) {
        this.f33402a.e(z10);
    }

    public void setMaxEmojiCount(int i10) {
        i.checkArgumentNonnegative(i10, "maxEmojiCount should be greater than 0");
        this.f33403b = i10;
        this.f33402a.f(i10);
    }

    public a(@NonNull EditText editText, boolean z10) {
        this.f33403b = Integer.MAX_VALUE;
        this.f33404c = 0;
        i.checkNotNull(editText, "editText cannot be null");
        this.f33402a = new C0483a(editText, z10);
    }
}
