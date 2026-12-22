package androidx.room;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends o {
    public b(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    public abstract void bind(f6.i iVar, Object obj);

    public final void insert(Object obj) {
        f6.i iVarAcquire = acquire();
        try {
            bind(iVarAcquire, obj);
            iVarAcquire.executeInsert();
        } finally {
            release(iVarAcquire);
        }
    }

    public final long insertAndReturnId(Object obj) {
        f6.i iVarAcquire = acquire();
        try {
            bind(iVarAcquire, obj);
            return iVarAcquire.executeInsert();
        } finally {
            release(iVarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<Object> collection) {
        f6.i iVarAcquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            Iterator<Object> it = collection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                bind(iVarAcquire, it.next());
                jArr[i10] = iVarAcquire.executeInsert();
                i10++;
            }
            return jArr;
        } finally {
            release(iVarAcquire);
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> collection) {
        f6.i iVarAcquire = acquire();
        try {
            Long[] lArr = new Long[collection.size()];
            Iterator<Object> it = collection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                bind(iVarAcquire, it.next());
                lArr[i10] = Long.valueOf(iVarAcquire.executeInsert());
                i10++;
            }
            return lArr;
        } finally {
            release(iVarAcquire);
        }
    }

    public final List<Long> insertAndReturnIdsList(Object[] objArr) {
        f6.i iVarAcquire = acquire();
        try {
            ArrayList arrayList = new ArrayList(objArr.length);
            int i10 = 0;
            for (Object obj : objArr) {
                bind(iVarAcquire, obj);
                arrayList.add(i10, Long.valueOf(iVarAcquire.executeInsert()));
                i10++;
            }
            return arrayList;
        } finally {
            release(iVarAcquire);
        }
    }

    public final void insert(Object[] objArr) {
        f6.i iVarAcquire = acquire();
        try {
            for (Object obj : objArr) {
                bind(iVarAcquire, obj);
                iVarAcquire.executeInsert();
            }
        } finally {
            release(iVarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] objArr) {
        f6.i iVarAcquire = acquire();
        try {
            long[] jArr = new long[objArr.length];
            int i10 = 0;
            for (Object obj : objArr) {
                bind(iVarAcquire, obj);
                jArr[i10] = iVarAcquire.executeInsert();
                i10++;
            }
            return jArr;
        } finally {
            release(iVarAcquire);
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] objArr) {
        f6.i iVarAcquire = acquire();
        try {
            Long[] lArr = new Long[objArr.length];
            int i10 = 0;
            for (Object obj : objArr) {
                bind(iVarAcquire, obj);
                lArr[i10] = Long.valueOf(iVarAcquire.executeInsert());
                i10++;
            }
            return lArr;
        } finally {
            release(iVarAcquire);
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> collection) {
        f6.i iVarAcquire = acquire();
        try {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<Object> it = collection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                bind(iVarAcquire, it.next());
                arrayList.add(i10, Long.valueOf(iVarAcquire.executeInsert()));
                i10++;
            }
            return arrayList;
        } finally {
            release(iVarAcquire);
        }
    }

    public final void insert(Iterable<Object> iterable) {
        f6.i iVarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            while (it.hasNext()) {
                bind(iVarAcquire, it.next());
                iVarAcquire.executeInsert();
            }
        } finally {
            release(iVarAcquire);
        }
    }
}
