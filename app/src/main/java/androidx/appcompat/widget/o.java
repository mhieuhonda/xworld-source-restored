package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f1473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextClassifier f1474b;

    public static final class a {
        @NonNull
        public static TextClassifier a(@NonNull TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    public o(TextView textView) {
        this.f1473a = (TextView) androidx.core.util.i.checkNotNull(textView);
    }

    @NonNull
    public TextClassifier getTextClassifier() {
        TextClassifier textClassifier = this.f1474b;
        return textClassifier == null ? a.a(this.f1473a) : textClassifier;
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        this.f1474b = textClassifier;
    }
}
