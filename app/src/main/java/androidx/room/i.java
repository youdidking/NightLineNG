package androidx.room;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends C {
    public abstract void bind(p۰۸۵y1.e eVar, Object obj);

    public final int handle(Object obj) {
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            return eVarAcquire.v();
        } finally {
            release(eVarAcquire);
        }
    }

    public final int handleMultiple(Iterable<Object> iterable) {
        p۰۴۵m2.j.f(iterable, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            int iV = 0;
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                iV += eVarAcquire.v();
            }
            release(eVarAcquire);
            return iV;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final int handleMultiple(Object[] objArr) {
        p۰۴۵m2.j.f(objArr, "entities");
        p۰۸۵y1.e eVarAcquire = acquire();
        try {
            int iV = 0;
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                iV += eVarAcquire.v();
            }
            release(eVarAcquire);
            return iV;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }
}
