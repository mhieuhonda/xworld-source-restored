package n5;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.util.i;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33418a;

    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f33419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f33420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33421c = true;

        public a(TextView textView) {
            this.f33419a = textView;
            this.f33420b = new d(textView);
        }

        @Override // n5.f.b
        public InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f33421c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // n5.f.b
        public void b(boolean z10) {
            if (z10) {
                d();
            }
        }

        @Override // n5.f.b
        public void c(boolean z10) {
            this.f33421c = z10;
            d();
            k();
        }

        @Override // n5.f.b
        public void d() {
            this.f33419a.setTransformationMethod(e(this.f33419a.getTransformationMethod()));
        }

        @Override // n5.f.b
        public TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f33421c ? l(transformationMethod) : j(transformationMethod);
        }

        public final InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f33420b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f33420b;
            return inputFilterArr2;
        }

        public final SparseArray g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        public final InputFilter[] h(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayG = g(inputFilterArr);
            if (sparseArrayG.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayG.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayG.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        public void i(boolean z10) {
            this.f33421c = z10;
        }

        @Override // n5.f.b
        public boolean isEnabled() {
            return this.f33421c;
        }

        public final TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).getOriginalTransformationMethod() : transformationMethod;
        }

        public final void k() {
            this.f33419a.setFilters(a(this.f33419a.getFilters()));
        }

        public final TransformationMethod l(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }
    }

    public static class b {
        public abstract InputFilter[] a(InputFilter[] inputFilterArr);

        public abstract void b(boolean z10);

        public abstract void c(boolean z10);

        public abstract void d();

        public abstract TransformationMethod e(TransformationMethod transformationMethod);

        public boolean isEnabled() {
            return false;
        }
    }

    public static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f33422a;

        public c(TextView textView) {
            this.f33422a = new a(textView);
        }

        @Override // n5.f.b
        public InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f33422a.a(inputFilterArr);
        }

        @Override // n5.f.b
        public void b(boolean z10) {
            if (f()) {
                return;
            }
            this.f33422a.b(z10);
        }

        @Override // n5.f.b
        public void c(boolean z10) {
            if (f()) {
                this.f33422a.i(z10);
            } else {
                this.f33422a.c(z10);
            }
        }

        @Override // n5.f.b
        public void d() {
            if (f()) {
                return;
            }
            this.f33422a.d();
        }

        @Override // n5.f.b
        public TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f33422a.e(transformationMethod);
        }

        public final boolean f() {
            return !androidx.emoji2.text.c.isConfigured();
        }

        @Override // n5.f.b
        public boolean isEnabled() {
            return this.f33422a.isEnabled();
        }
    }

    public f(@NonNull TextView textView) {
        this(textView, true);
    }

    @NonNull
    public InputFilter[] getFilters(@NonNull InputFilter[] inputFilterArr) {
        return this.f33418a.a(inputFilterArr);
    }

    public boolean isEnabled() {
        return this.f33418a.isEnabled();
    }

    public void setAllCaps(boolean z10) {
        this.f33418a.b(z10);
    }

    public void setEnabled(boolean z10) {
        this.f33418a.c(z10);
    }

    public void updateTransformationMethod() {
        this.f33418a.d();
    }

    public TransformationMethod wrapTransformationMethod(TransformationMethod transformationMethod) {
        return this.f33418a.e(transformationMethod);
    }

    public f(@NonNull TextView textView, boolean z10) {
        i.checkNotNull(textView, "textView cannot be null");
        if (z10) {
            this.f33418a = new a(textView);
        } else {
            this.f33418a = new c(textView);
        }
    }
}
