package f5;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.NonNull;
import androidx.core.view.d2;
import androidx.core.view.q1;
import j$.util.Objects;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f24669b;

    /* JADX INFO: renamed from: f5.a$a, reason: collision with other inner class name */
    public static class C0358a {
        public static Bundle a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    public static class b {
        public static AutofillId a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j10) {
            return contentCaptureSession.newAutofillId(autofillId, j10);
        }

        public static ViewStructure b(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        public static ViewStructure c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j10) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j10);
        }

        public static void d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        public static void e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }

        public static void notifyViewTextChanged(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }
    }

    public static class c {
        public static void a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    public a(ContentCaptureSession contentCaptureSession, View view) {
        this.f24668a = contentCaptureSession;
        this.f24669b = view;
    }

    @NonNull
    public static a toContentCaptureSessionCompat(@NonNull ContentCaptureSession contentCaptureSession, @NonNull View view) {
        return new a(contentCaptureSession, view);
    }

    public AutofillId newAutofillId(long j10) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionA = h4.c.a(this.f24668a);
        e5.a autofillId = q1.getAutofillId(this.f24669b);
        Objects.requireNonNull(autofillId);
        return b.a(contentCaptureSessionA, autofillId.toAutofillId(), j10);
    }

    public d2 newVirtualViewStructure(@NonNull AutofillId autofillId, long j10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d2.toViewStructureCompat(b.c(h4.c.a(this.f24668a), autofillId, j10));
        }
        return null;
    }

    public void notifyViewTextChanged(@NonNull AutofillId autofillId, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.notifyViewTextChanged(h4.c.a(this.f24668a), autofillId, charSequence);
        }
    }

    public void notifyViewsAppeared(@NonNull List<ViewStructure> list) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            c.a(h4.c.a(this.f24668a), list);
            return;
        }
        if (i10 >= 29) {
            ViewStructure viewStructureB = b.b(h4.c.a(this.f24668a), this.f24669b);
            C0358a.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(h4.c.a(this.f24668a), viewStructureB);
            for (int i11 = 0; i11 < list.size(); i11++) {
                b.d(h4.c.a(this.f24668a), list.get(i11));
            }
            ViewStructure viewStructureB2 = b.b(h4.c.a(this.f24668a), this.f24669b);
            C0358a.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(h4.c.a(this.f24668a), viewStructureB2);
        }
    }

    public void notifyViewsDisappeared(@NonNull long[] jArr) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            ContentCaptureSession contentCaptureSessionA = h4.c.a(this.f24668a);
            e5.a autofillId = q1.getAutofillId(this.f24669b);
            Objects.requireNonNull(autofillId);
            b.e(contentCaptureSessionA, autofillId.toAutofillId(), jArr);
            return;
        }
        if (i10 >= 29) {
            ViewStructure viewStructureB = b.b(h4.c.a(this.f24668a), this.f24669b);
            C0358a.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(h4.c.a(this.f24668a), viewStructureB);
            ContentCaptureSession contentCaptureSessionA2 = h4.c.a(this.f24668a);
            e5.a autofillId2 = q1.getAutofillId(this.f24669b);
            Objects.requireNonNull(autofillId2);
            b.e(contentCaptureSessionA2, autofillId2.toAutofillId(), jArr);
            ViewStructure viewStructureB2 = b.b(h4.c.a(this.f24668a), this.f24669b);
            C0358a.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(h4.c.a(this.f24668a), viewStructureB2);
        }
    }

    @NonNull
    public ContentCaptureSession toContentCaptureSession() {
        return h4.c.a(this.f24668a);
    }
}
