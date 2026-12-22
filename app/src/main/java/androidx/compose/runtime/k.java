package androidx.compose.runtime;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface k {

    @NotNull
    public static final a Companion = a.f8090a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f8090a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Object f8091b = new C0135a();

        /* JADX INFO: renamed from: androidx.compose.runtime.k$a$a, reason: collision with other inner class name */
        public static final class C0135a {
            @NotNull
            public String toString() {
                return "Empty";
            }
        }

        @NotNull
        public final Object getEmpty() {
            return f8091b;
        }

        public final void setTracer(@NotNull b0 b0Var) {
            m.access$setCompositionTracer$p(b0Var);
        }
    }

    <V, T> void apply(V v10, @NotNull Function2<? super T, ? super V, Unit> function2);

    @NotNull
    o buildContext();

    boolean changed(byte b10);

    boolean changed(char c10);

    boolean changed(double d10);

    boolean changed(float f10);

    boolean changed(int i10);

    boolean changed(long j10);

    boolean changed(Object obj);

    boolean changed(short s10);

    boolean changed(boolean z10);

    boolean changedInstance(Object obj);

    void collectParameterInformation();

    <T> T consume(@NotNull s sVar);

    <T> void createNode(@NotNull Function0<? extends T> function0);

    void deactivateToEndGroup(boolean z10);

    void disableReusing();

    void disableSourceInformation();

    void enableReusing();

    void endDefaults();

    void endMovableGroup();

    void endNode();

    void endProvider();

    void endProviders();

    void endReplaceGroup();

    void endReplaceableGroup();

    t2 endRestartGroup();

    void endReusableGroup();

    void endToMarker(int i10);

    @NotNull
    f getApplier();

    @NotNull
    CoroutineContext getApplyCoroutineContext();

    @NotNull
    d0 getComposition();

    @NotNull
    androidx.compose.runtime.tooling.b getCompositionData();

    int getCompoundKeyHash();

    @NotNull
    v getCurrentCompositionLocalMap();

    int getCurrentMarker();

    boolean getDefaultsInvalid();

    boolean getInserting();

    g2 getRecomposeScope();

    Object getRecomposeScopeIdentity();

    boolean getSkipping();

    void insertMovableContent(@NotNull g1 g1Var, Object obj);

    void insertMovableContentReferences(@NotNull List<Pair<i1, i1>> list);

    @NotNull
    Object joinKey(Object obj, Object obj2);

    void recordSideEffect(@NotNull Function0<Unit> function0);

    void recordUsed(@NotNull g2 g2Var);

    Object rememberedValue();

    void skipCurrentGroup();

    void skipToGroupEnd();

    void sourceInformation(@NotNull String str);

    void sourceInformationMarkerEnd();

    void sourceInformationMarkerStart(int i10, @NotNull String str);

    void startDefaults();

    void startMovableGroup(int i10, Object obj);

    void startNode();

    void startProvider(@NotNull f2 f2Var);

    void startProviders(@NotNull f2[] f2VarArr);

    void startReplaceGroup(int i10);

    void startReplaceableGroup(int i10);

    @NotNull
    k startRestartGroup(int i10);

    void startReusableGroup(int i10, Object obj);

    void startReusableNode();

    void updateRememberedValue(Object obj);

    void useNode();
}
