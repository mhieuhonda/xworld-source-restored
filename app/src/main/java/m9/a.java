package m9;

import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.g0;
import kotlin.coroutines.e;
import kotlin.jvm.internal.Intrinsics;
import n9.g;
import n9.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f33100a;

    public a(@NotNull g authenticateResponseTopicDaoQueries) {
        Intrinsics.checkNotNullParameter(authenticateResponseTopicDaoQueries, "authenticateResponseTopicDaoQueries");
        this.f33100a = authenticateResponseTopicDaoQueries;
    }

    public final /* synthetic */ Object delete(String str, e eVar) throws SQLiteException {
        this.f33100a.deleteByPairingTopic(str);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Object getResponseTopics(e eVar) throws SQLiteException {
        List<Object> listExecuteAsList = this.f33100a.getListOfTopics().executeAsList();
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(listExecuteAsList, 10));
        Iterator<T> it = listExecuteAsList.iterator();
        while (it.hasNext()) {
            arrayList.add(((h) it.next()).getResponseTopic());
        }
        return arrayList;
    }

    public final /* synthetic */ Object insertOrAbort(String str, String str2, e eVar) throws SQLiteException {
        this.f33100a.insertOrAbort(str, str2);
        return Unit.INSTANCE;
    }
}
