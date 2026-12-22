package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text2.input.l;
import androidx.compose.foundation.text2.input.t;
import androidx.compose.runtime.j3;
import androidx.compose.runtime.s1;
import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.e0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f6644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.foundation.text2.input.internal.l f6645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s1 f6646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f6647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.collection.b f6648e;

    public interface a {
        void onChange(@NotNull n nVar, @NotNull n nVar2);
    }

    public static final class b implements androidx.compose.runtime.saveable.d {
        public static final int $stable = 0;

        @NotNull
        public static final b INSTANCE = new b();

        @Override // androidx.compose.runtime.saveable.d
        public r restore(@NotNull Object obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Object obj3 = list.get(1);
            Object obj4 = list.get(2);
            Object obj5 = list.get(3);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            long jTextRange = e0.TextRange(iIntValue, ((Integer) obj4).intValue());
            t.a.C0106a c0106a = t.a.C0106a.INSTANCE;
            Intrinsics.checkNotNull(obj5);
            t tVarRestore = c0106a.restore(obj5);
            Intrinsics.checkNotNull(tVarRestore);
            return new r(str, jTextRange, tVarRestore, (DefaultConstructorMarker) null);
        }

        @Override // androidx.compose.runtime.saveable.d
        public Object save(@NotNull androidx.compose.runtime.saveable.e eVar, @NotNull r rVar) {
            return f0.listOf(rVar.getText().toString(), Integer.valueOf(d0.m3328getStartimpl(rVar.getText().mo1103getSelectionInCharsd9O1mEE())), Integer.valueOf(d0.m3323getEndimpl(rVar.getText().mo1103getSelectionInCharsd9O1mEE())), t.a.C0106a.INSTANCE.save(eVar, rVar.getTextUndoManager$foundation_release()));
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextFieldEditUndoBehavior.values().length];
            try {
                iArr[TextFieldEditUndoBehavior.ClearHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextFieldEditUndoBehavior.MergeIfPossible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextFieldEditUndoBehavior.NeverMerge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ r(String str, long j10, t tVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, tVar);
    }

    public static /* synthetic */ void editAsUser$foundation_release$default(r rVar, g gVar, boolean z10, TextFieldEditUndoBehavior textFieldEditUndoBehavior, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        n text = rVar.getText();
        rVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        function1.invoke(rVar.getMainBuffer$foundation_release());
        if (rVar.getMainBuffer$foundation_release().getChangeTracker().getChangeCount() == 0 && d0.m3321equalsimpl0(text.mo1103getSelectionInCharsd9O1mEE(), rVar.getMainBuffer$foundation_release().m1049getSelectiond9O1mEE()) && Intrinsics.areEqual(text.mo1102getCompositionInCharsMzsxiRA(), rVar.getMainBuffer$foundation_release().m1048getCompositionMzsxiRA())) {
            return;
        }
        rVar.a(text, gVar, z10, textFieldEditUndoBehavior);
    }

    public static /* synthetic */ void getMainBuffer$foundation_release$annotations() {
    }

    public static /* synthetic */ void getUndoState$annotations() {
    }

    public final void a(n nVar, g gVar, boolean z10, TextFieldEditUndoBehavior textFieldEditUndoBehavior) {
        n nVarM1104TextFieldCharSequence3r_uNRQ = o.m1104TextFieldCharSequence3r_uNRQ(this.f6645b.toString(), this.f6645b.m1049getSelectiond9O1mEE(), this.f6645b.m1048getCompositionMzsxiRA());
        if (gVar == null) {
            n text = getText();
            d(nVarM1104TextFieldCharSequence3r_uNRQ);
            if (z10) {
                b(text, nVarM1104TextFieldCharSequence3r_uNRQ);
            }
            c(nVar, getText(), this.f6645b.getChangeTracker(), textFieldEditUndoBehavior);
            return;
        }
        n text2 = getText();
        if (nVarM1104TextFieldCharSequence3r_uNRQ.contentEquals(text2) && d0.m3321equalsimpl0(nVarM1104TextFieldCharSequence3r_uNRQ.mo1103getSelectionInCharsd9O1mEE(), text2.mo1103getSelectionInCharsd9O1mEE())) {
            d(nVarM1104TextFieldCharSequence3r_uNRQ);
            if (z10) {
                b(text2, nVarM1104TextFieldCharSequence3r_uNRQ);
                return;
            }
            return;
        }
        l lVar = new l(nVarM1104TextFieldCharSequence3r_uNRQ, this.f6645b.getChangeTracker(), text2);
        gVar.transformInput(text2, lVar);
        n nVarM1101toTextFieldCharSequenceOEnZFl4$foundation_release = lVar.m1101toTextFieldCharSequenceOEnZFl4$foundation_release(nVarM1104TextFieldCharSequence3r_uNRQ.mo1102getCompositionInCharsMzsxiRA());
        if (Intrinsics.areEqual(nVarM1101toTextFieldCharSequenceOEnZFl4$foundation_release, nVarM1104TextFieldCharSequence3r_uNRQ)) {
            d(nVarM1101toTextFieldCharSequenceOEnZFl4$foundation_release);
            if (z10) {
                b(text2, nVarM1104TextFieldCharSequence3r_uNRQ);
            }
        } else {
            resetStateAndNotifyIme$foundation_release(nVarM1101toTextFieldCharSequenceOEnZFl4$foundation_release);
        }
        c(nVar, getText(), lVar.getChanges(), textFieldEditUndoBehavior);
    }

    public final void addNotifyImeListener$foundation_release(@NotNull a aVar) {
        this.f6648e.add(aVar);
    }

    public final void b(n nVar, n nVar2) {
        androidx.compose.runtime.collection.b bVar = this.f6648e;
        int size = bVar.getSize();
        if (size > 0) {
            Object[] content = bVar.getContent();
            int i10 = 0;
            do {
                ((a) content[i10]).onChange(nVar, nVar2);
                i10++;
            } while (i10 < size);
        }
    }

    public final void c(n nVar, n nVar2, l.a aVar, TextFieldEditUndoBehavior textFieldEditUndoBehavior) {
        int i10 = c.$EnumSwitchMapping$0[textFieldEditUndoBehavior.ordinal()];
        if (i10 == 1) {
            this.f6644a.clearHistory();
        } else if (i10 == 2) {
            u.recordChanges(this.f6644a, nVar, nVar2, aVar, true);
        } else {
            if (i10 != 3) {
                return;
            }
            u.recordChanges(this.f6644a, nVar, nVar2, aVar, false);
        }
    }

    public final void commitEdit(@NotNull l lVar) {
        boolean z10 = lVar.getChanges().getChangeCount() > 0;
        boolean zM3321equalsimpl0 = d0.m3321equalsimpl0(lVar.m1097getSelectionInCharsd9O1mEE(), this.f6645b.m1049getSelectiond9O1mEE());
        if (z10 || !zM3321equalsimpl0) {
            resetStateAndNotifyIme$foundation_release(l.m1096toTextFieldCharSequenceOEnZFl4$foundation_release$default(lVar, null, 1, null));
        }
        this.f6644a.clearHistory();
    }

    public final void d(n nVar) {
        this.f6646c.setValue(nVar);
    }

    public final void edit(@NotNull Function1<? super l, Unit> function1) {
        l lVarStartEdit = startEdit(getText());
        function1.invoke(lVarStartEdit);
        commitEdit(lVarStartEdit);
    }

    public final void editAsUser$foundation_release(g gVar, boolean z10, @NotNull TextFieldEditUndoBehavior textFieldEditUndoBehavior, @NotNull Function1<? super androidx.compose.foundation.text2.input.internal.l, Unit> function1) {
        n text = getText();
        getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        function1.invoke(getMainBuffer$foundation_release());
        if (getMainBuffer$foundation_release().getChangeTracker().getChangeCount() == 0 && d0.m3321equalsimpl0(text.mo1103getSelectionInCharsd9O1mEE(), getMainBuffer$foundation_release().m1049getSelectiond9O1mEE()) && Intrinsics.areEqual(text.mo1102getCompositionInCharsMzsxiRA(), getMainBuffer$foundation_release().m1048getCompositionMzsxiRA())) {
            return;
        }
        a(text, gVar, z10, textFieldEditUndoBehavior);
    }

    public final void editWithNoSideEffects$foundation_release(@NotNull Function1<? super androidx.compose.foundation.text2.input.internal.l, Unit> function1) {
        n text = getText();
        getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        function1.invoke(getMainBuffer$foundation_release());
        n nVarM1104TextFieldCharSequence3r_uNRQ = o.m1104TextFieldCharSequence3r_uNRQ(getMainBuffer$foundation_release().toString(), getMainBuffer$foundation_release().m1049getSelectiond9O1mEE(), getMainBuffer$foundation_release().m1048getCompositionMzsxiRA());
        d(nVarM1104TextFieldCharSequence3r_uNRQ);
        b(text, nVarM1104TextFieldCharSequence3r_uNRQ);
    }

    @NotNull
    public final androidx.compose.foundation.text2.input.internal.l getMainBuffer$foundation_release() {
        return this.f6645b;
    }

    @NotNull
    public final n getText() {
        return (n) this.f6646c.getValue();
    }

    @NotNull
    public final t getTextUndoManager$foundation_release() {
        return this.f6644a;
    }

    @NotNull
    public final v getUndoState() {
        return this.f6647d;
    }

    public final void removeNotifyImeListener$foundation_release(@NotNull a aVar) {
        this.f6648e.remove(aVar);
    }

    public final void resetStateAndNotifyIme$foundation_release(@NotNull n nVar) {
        n nVarM1104TextFieldCharSequence3r_uNRQ = o.m1104TextFieldCharSequence3r_uNRQ(this.f6645b.toString(), this.f6645b.m1049getSelectiond9O1mEE(), this.f6645b.m1048getCompositionMzsxiRA());
        boolean zAreEqual = Intrinsics.areEqual(nVar.mo1102getCompositionInCharsMzsxiRA(), this.f6645b.m1048getCompositionMzsxiRA());
        boolean z10 = true;
        boolean z11 = false;
        if (!nVarM1104TextFieldCharSequence3r_uNRQ.contentEquals(nVar)) {
            this.f6645b = new androidx.compose.foundation.text2.input.internal.l(nVar.toString(), nVar.mo1103getSelectionInCharsd9O1mEE(), (DefaultConstructorMarker) null);
        } else if (d0.m3321equalsimpl0(nVarM1104TextFieldCharSequence3r_uNRQ.mo1103getSelectionInCharsd9O1mEE(), nVar.mo1103getSelectionInCharsd9O1mEE())) {
            z10 = false;
        } else {
            this.f6645b.setSelection(d0.m3328getStartimpl(nVar.mo1103getSelectionInCharsd9O1mEE()), d0.m3323getEndimpl(nVar.mo1103getSelectionInCharsd9O1mEE()));
            z11 = true;
            z10 = false;
        }
        d0 d0VarMo1102getCompositionInCharsMzsxiRA = nVar.mo1102getCompositionInCharsMzsxiRA();
        if (d0VarMo1102getCompositionInCharsMzsxiRA == null || d0.m3322getCollapsedimpl(d0VarMo1102getCompositionInCharsMzsxiRA.m3332unboximpl())) {
            this.f6645b.commitComposition();
        } else {
            this.f6645b.setComposition(d0.m3326getMinimpl(d0VarMo1102getCompositionInCharsMzsxiRA.m3332unboximpl()), d0.m3325getMaximpl(d0VarMo1102getCompositionInCharsMzsxiRA.m3332unboximpl()));
        }
        if (z10 || (!z11 && !zAreEqual)) {
            this.f6645b.commitComposition();
        }
        if (!z10) {
            nVar = nVarM1104TextFieldCharSequence3r_uNRQ;
        }
        n nVarM1104TextFieldCharSequence3r_uNRQ2 = o.m1104TextFieldCharSequence3r_uNRQ(nVar, this.f6645b.m1049getSelectiond9O1mEE(), this.f6645b.m1048getCompositionMzsxiRA());
        d(nVarM1104TextFieldCharSequence3r_uNRQ2);
        b(nVarM1104TextFieldCharSequence3r_uNRQ, nVarM1104TextFieldCharSequence3r_uNRQ2);
    }

    public final void setMainBuffer$foundation_release(@NotNull androidx.compose.foundation.text2.input.internal.l lVar) {
        this.f6645b = lVar;
    }

    @NotNull
    public final l startEdit(@NotNull n nVar) {
        return new l(nVar, null, null, 6, null);
    }

    @NotNull
    public String toString() {
        return "TextFieldState(selectionInChars=" + ((Object) d0.m3331toStringimpl(getText().mo1103getSelectionInCharsd9O1mEE())) + ", text=\"" + ((Object) getText()) + "\")";
    }

    public /* synthetic */ r(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10);
    }

    public r(String str, long j10, t tVar) {
        this.f6644a = tVar;
        this.f6645b = new androidx.compose.foundation.text2.input.internal.l(str, e0.m3342coerceIn8ffj60Q(j10, 0, str.length()), (DefaultConstructorMarker) null);
        this.f6646c = j3.mutableStateOf$default(o.m1106TextFieldCharSequenceFDrldGo(str, j10), null, 2, null);
        this.f6647d = new v(this);
        this.f6648e = new androidx.compose.runtime.collection.b(new a[16], 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ r(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i10 & 1) != 0 ? "" : str;
        this(str, (i10 & 2) != 0 ? e0.TextRange(str.length()) : j10, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(String str, long j10) {
        this(str, j10, new t(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), (DefaultConstructorMarker) null);
    }
}
