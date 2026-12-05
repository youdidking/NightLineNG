package F0;

import F2.n;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p۰۴۵m2.j;
import p۰۴۵m2.x;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f۲۰۸۶a = new n(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f۲۰۸۷b = new HashMap(0, 0.75f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f۲۰۸۸c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۲۰۸۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۲۰۹۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۲۰۹۱f;

    public final Object a(Object obj) {
        synchronized (this.f۲۰۸۶a) {
            Object obj2 = this.f۲۰۸۷b.get(obj);
            if (obj2 == null) {
                this.f۲۰۹۱f++;
                return null;
            }
            this.f۲۰۸۸c.remove(obj);
            this.f۲۰۸۸c.add(obj);
            this.f۲۰۹۰e++;
            return obj2;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        Object objD0;
        Object obj3;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (this.f۲۰۸۶a) {
            try {
                this.f۲۰۸۹d = d() + 1;
                objPut = this.f۲۰۸۷b.put(obj, obj2);
                if (objPut != null) {
                    this.f۲۰۸۹d = d() - 1;
                }
                if (this.f۲۰۸۸c.contains(obj)) {
                    this.f۲۰۸۸c.remove(obj);
                }
                this.f۲۰۸۸c.add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (this.f۲۰۸۶a) {
                try {
                    if (d() >= 0 && (!this.f۲۰۸۷b.isEmpty() || d() == 0)) {
                        if (this.f۲۰۸۷b.isEmpty() != this.f۲۰۸۸c.isEmpty()) {
                            break;
                        }
                        if (d() <= 16 || this.f۲۰۸۷b.isEmpty()) {
                            objD0 = null;
                            obj3 = null;
                        } else {
                            objD0 = Z1.n.d0(this.f۲۰۸۸c);
                            obj3 = this.f۲۰۸۷b.get(objD0);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            x.c(this.f۲۰۸۷b).remove(objD0);
                            x.a(this.f۲۰۸۸c).remove(objD0);
                            int iD = d();
                            j.c(objD0);
                            this.f۲۰۸۹d = iD - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objD0 == null && obj3 == null) {
                return objPut;
            }
            j.c(objD0);
            j.c(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public final Object c(Object obj) {
        Object objRemove;
        synchronized (this.f۲۰۸۶a) {
            objRemove = this.f۲۰۸۷b.remove(obj);
            this.f۲۰۸۸c.remove(obj);
            if (objRemove != null) {
                this.f۲۰۸۹d = d() - 1;
            }
        }
        return objRemove;
    }

    public final int d() {
        int i3;
        synchronized (this.f۲۰۸۶a) {
            i3 = this.f۲۰۸۹d;
        }
        return i3;
    }

    public final String toString() {
        String str;
        synchronized (this.f۲۰۸۶a) {
            try {
                int i3 = this.f۲۰۹۰e;
                int i4 = this.f۲۰۹۱f + i3;
                str = "LruCache[maxSize=16,hits=" + this.f۲۰۹۰e + ",misses=" + this.f۲۰۹۱f + ",hitRate=" + (i4 != 0 ? (i3 * 100) / i4 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
