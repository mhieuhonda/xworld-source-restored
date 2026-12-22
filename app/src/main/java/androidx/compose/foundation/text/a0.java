package androidx.compose.foundation.text;

import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f6060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f6061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f6063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6064f;

    public a0() {
        this(0, 1, null);
    }

    public static /* synthetic */ void snapshotIfNeeded$default(a0 a0Var, TextFieldValue textFieldValue, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = c0.timeNowMillis();
        }
        a0Var.snapshotIfNeeded(textFieldValue, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r3 = this;
            androidx.compose.foundation.text.a0$a r0 = r3.f6060b
            r1 = 0
            if (r0 == 0) goto La
            androidx.compose.foundation.text.a0$a r2 = r0.getNext()
            goto Lb
        La:
            r2 = r1
        Lb:
            if (r2 != 0) goto Le
            goto L25
        Le:
            if (r0 == 0) goto L1b
            androidx.compose.foundation.text.a0$a r2 = r0.getNext()
            if (r2 == 0) goto L1b
            androidx.compose.foundation.text.a0$a r2 = r2.getNext()
            goto L1c
        L1b:
            r2 = r1
        L1c:
            if (r2 == 0) goto L23
            androidx.compose.foundation.text.a0$a r0 = r0.getNext()
            goto Le
        L23:
            if (r0 != 0) goto L26
        L25:
            return
        L26:
            r0.setNext(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.a0.a():void");
    }

    public final void forceNextSnapshot() {
        this.f6064f = true;
    }

    public final int getMaxStoredCharacters() {
        return this.f6059a;
    }

    public final void makeSnapshot(@NotNull TextFieldValue textFieldValue) {
        TextFieldValue value;
        this.f6064f = false;
        a aVar = this.f6060b;
        if (Intrinsics.areEqual(textFieldValue, aVar != null ? aVar.getValue() : null)) {
            return;
        }
        String text = textFieldValue.getText();
        a aVar2 = this.f6060b;
        if (Intrinsics.areEqual(text, (aVar2 == null || (value = aVar2.getValue()) == null) ? null : value.getText())) {
            a aVar3 = this.f6060b;
            if (aVar3 == null) {
                return;
            }
            aVar3.setValue(textFieldValue);
            return;
        }
        this.f6060b = new a(this.f6060b, textFieldValue);
        this.f6061c = null;
        int length = this.f6062d + textFieldValue.getText().length();
        this.f6062d = length;
        if (length > this.f6059a) {
            a();
        }
    }

    public final TextFieldValue redo() {
        a aVar = this.f6061c;
        if (aVar == null) {
            return null;
        }
        this.f6061c = aVar.getNext();
        this.f6060b = new a(this.f6060b, aVar.getValue());
        this.f6062d += aVar.getValue().getText().length();
        return aVar.getValue();
    }

    public final void snapshotIfNeeded(@NotNull TextFieldValue textFieldValue, long j10) {
        if (!this.f6064f) {
            Long l10 = this.f6063e;
            if (j10 <= (l10 != null ? l10.longValue() : 0L) + ((long) b0.getSNAPSHOTS_INTERVAL_MILLIS())) {
                return;
            }
        }
        this.f6063e = Long.valueOf(j10);
        makeSnapshot(textFieldValue);
    }

    public final TextFieldValue undo() {
        a next;
        a aVar = this.f6060b;
        if (aVar == null || (next = aVar.getNext()) == null) {
            return null;
        }
        this.f6060b = next;
        this.f6062d -= aVar.getValue().getText().length();
        this.f6061c = new a(this.f6061c, aVar.getValue());
        return next.getValue();
    }

    public a0(int i10) {
        this.f6059a = i10;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f6065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextFieldValue f6066b;

        public a(a aVar, @NotNull TextFieldValue textFieldValue) {
            this.f6065a = aVar;
            this.f6066b = textFieldValue;
        }

        public final a getNext() {
            return this.f6065a;
        }

        @NotNull
        public final TextFieldValue getValue() {
            return this.f6066b;
        }

        public final void setNext(a aVar) {
            this.f6065a = aVar;
        }

        public final void setValue(@NotNull TextFieldValue textFieldValue) {
            this.f6066b = textFieldValue;
        }

        public /* synthetic */ a(a aVar, TextFieldValue textFieldValue, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : aVar, textFieldValue);
        }
    }

    public /* synthetic */ a0(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AndroidComposeViewAccessibilityDelegateCompat.ParcelSafeTextLength : i10);
    }
}
