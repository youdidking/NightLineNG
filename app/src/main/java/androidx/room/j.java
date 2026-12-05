package androidx.room;

import Z1.C۰۴۳۷c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends C {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(u uVar) {
        super(uVar);
        p۰۴۵m2.j.f(uVar, "database");
    }

    public abstract void bind(p۰۸۵y1.e eVar, Object obj);

    public final void insert(Iterable<Object> iterable) {
        p۰۴۵m2.j.f(iterable, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                eVarAcquire.K();
            }
            release(eVarAcquire);
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final long insertAndReturnId(Object obj) {
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            return eVarAcquire.K();
        } finally {
            release(eVarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<Object> collection) {
        p۰۴۵m2.j.f(collection, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            int i3 = 0;
            for (Object obj : collection) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    Z1.o.V();
                    throw null;
                }
                bind(eVarAcquire, obj);
                jArr[i3] = eVarAcquire.K();
                i3 = i4;
            }
            release(eVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> collection) {
        p۰۴۵m2.j.f(collection, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        Iterator<Object> it = collection.iterator();
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i3 = 0; i3 < size; i3++) {
                bind(eVarAcquire, it.next());
                lArr[i3] = Long.valueOf(eVarAcquire.K());
            }
            release(eVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> collection) {
        p۰۴۵m2.j.f(collection, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            p۰۰۲a2.b bVarU = X.d.u();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                bVarU.add(Long.valueOf(eVarAcquire.K()));
            }
            return X.d.m(bVarU);
        } finally {
            release(eVarAcquire);
        }
    }

    public final void insert(Object obj) {
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            eVarAcquire.K();
        } finally {
            release(eVarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] objArr) {
        p۰۴۵m2.j.f(objArr, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            long[] jArr = new long[objArr.length];
            int length = objArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = i4 + 1;
                bind(eVarAcquire, objArr[i3]);
                jArr[i4] = eVarAcquire.K();
                i3++;
                i4 = i5;
            }
            release(eVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] objArr) {
        p۰۴۵m2.j.f(objArr, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        C۰۴۳۷c r3 = p۰۴۵m2.j.h(objArr);
        try {
            int length = objArr.length;
            Long[] lArr = new Long[length];
            for (int i3 = 0; i3 < length; i3++) {
                bind(eVarAcquire, r3.next());
                lArr[i3] = Long.valueOf(eVarAcquire.K());
            }
            release(eVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Object[] objArr) {
        p۰۴۵m2.j.f(objArr, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            p۰۰۲a2.b bVarU = X.d.u();
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                bVarU.add(Long.valueOf(eVarAcquire.K()));
            }
            return X.d.m(bVarU);
        } finally {
            release(eVarAcquire);
        }
    }

    public final void insert(Object[] objArr) {
        p۰۴۵m2.j.f(objArr, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                eVarAcquire.K();
            }
            release(eVarAcquire);
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }
}
