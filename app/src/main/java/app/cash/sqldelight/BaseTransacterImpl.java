package app.cash.sqldelight;

import app.cash.sqldelight.k;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseTransacterImpl {

    @NotNull
    private final v6.d driver;

    public BaseTransacterImpl(@NotNull v6.d driver) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        this.driver = driver;
    }

    @NotNull
    public final String createArguments(int i10) {
        if (i10 == 0) {
            return "()";
        }
        StringBuilder sb2 = new StringBuilder(i10 + 2);
        sb2.append("(?");
        int i11 = i10 - 1;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append(",?");
        }
        sb2.append(')');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final v6.d getDriver() {
        return this.driver;
    }

    public final void notifyQueries(int i10, @NotNull Function1<? super Function1<? super String, Unit>, Unit> tableProvider) {
        Intrinsics.checkNotNullParameter(tableProvider, "tableProvider");
        final k.a aVarCurrentTransaction = this.driver.currentTransaction();
        if (aVarCurrentTransaction != null) {
            if (aVarCurrentTransaction.getRegisteredQueries$runtime().add(Integer.valueOf(i10))) {
                tableProvider.invoke(new Function1<String, Unit>() { // from class: app.cash.sqldelight.BaseTransacterImpl.notifyQueries.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        aVarCurrentTransaction.getPendingTables$runtime().add(it);
                    }
                });
            }
        } else {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            tableProvider.invoke(new Function1<String, Unit>() { // from class: app.cash.sqldelight.BaseTransacterImpl.notifyQueries.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    linkedHashSet.add(it);
                }
            });
            v6.d dVar = this.driver;
            String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
            dVar.notifyListeners((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    public final <R> R postTransactionCleanup(@NotNull k.a transaction, k.a aVar, Throwable th2, R r10) throws Throwable {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        boolean z10 = false;
        if (aVar != null) {
            if (transaction.getSuccessful$runtime() && transaction.getChildrenSuccessful$runtime()) {
                z10 = true;
            }
            aVar.setChildrenSuccessful$runtime(z10);
            aVar.getPostCommitHooks$runtime().addAll(transaction.getPostCommitHooks$runtime());
            aVar.getPostRollbackHooks$runtime().addAll(transaction.getPostRollbackHooks$runtime());
            aVar.getRegisteredQueries$runtime().addAll(transaction.getRegisteredQueries$runtime());
            aVar.getPendingTables$runtime().addAll(transaction.getPendingTables$runtime());
        } else if (transaction.getSuccessful$runtime() && transaction.getChildrenSuccessful$runtime()) {
            if (!transaction.getPendingTables$runtime().isEmpty()) {
                v6.d dVar = this.driver;
                String[] strArr = (String[]) transaction.getPendingTables$runtime().toArray(new String[0]);
                dVar.notifyListeners((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            transaction.getPendingTables$runtime().clear();
            transaction.getRegisteredQueries$runtime().clear();
            Iterator<T> it = transaction.getPostCommitHooks$runtime().iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            transaction.getPostCommitHooks$runtime().clear();
        } else {
            try {
                Iterator<T> it2 = transaction.getPostRollbackHooks$runtime().iterator();
                while (it2.hasNext()) {
                    ((Function0) it2.next()).invoke();
                }
                transaction.getPostRollbackHooks$runtime().clear();
            } catch (Throwable th3) {
                if (th2 == null) {
                    throw th3;
                }
                throw new Throwable("Exception while rolling back from an exception.\nOriginal exception: " + th2 + "\nwith cause " + th2.getCause() + "\n\nRollback exception: " + th3, th3);
            }
        }
        if (aVar == null && (th2 instanceof RollbackException)) {
            return (R) ((RollbackException) th2).getValue();
        }
        if (th2 == null) {
            return r10;
        }
        throw th2;
    }
}
