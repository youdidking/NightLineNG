package L;

import Z1.m;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c implements K.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f۴۳۹۶i = new i(new Object[0]);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object[] f۴۳۹۷h;

    public i(Object[] objArr) {
        this.f۴۳۹۷h = objArr;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        return this.f۴۳۹۷h.length;
    }

    @Override // L.c
    public final c c(int i3, Object obj) {
        Object[] objArr = this.f۴۳۹۷h;
        p۰۳۶k0.c.L(i3, objArr.length);
        if (i3 == objArr.length) {
            return g(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            m.c0(objArr, objArr2, 0, i3, 6);
            m.a0(objArr, objArr2, i3 + 1, i3, objArr.length);
            objArr2[i3] = obj;
            return new i(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, size)");
        m.a0(objArr, objArrCopyOf, i3 + 1, i3, objArr.length - 1);
        objArrCopyOf[i3] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new e(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // L.c
    public final c g(Object obj) {
        Object[] objArr = this.f۴۳۹۷h;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new e(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[objArr.length] = obj;
        return new i(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i3) {
        p۰۳۶k0.c.J(i3, b());
        return this.f۴۳۹۷h[i3];
    }

    @Override // L.c
    public final c i(Collection collection) {
        Object[] objArr = this.f۴۳۹۷h;
        if (collection.size() + objArr.length > 32) {
            f fVarJ = j();
            fVarJ.addAll(collection);
            return fVarJ.g();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new i(objArrCopyOf);
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final int indexOf(Object obj) {
        return m.h0(this.f۴۳۹۷h, obj);
    }

    @Override // L.c
    public final f j() {
        return new f(this, null, this.f۴۳۹۷h, 0);
    }

    @Override // L.c
    public final c k(b bVar) {
        Object[] objArr = this.f۴۳۹۷h;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z3 = false;
        for (int i3 = 0; i3 < length2; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) bVar.i(obj)).booleanValue()) {
                if (!z3) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, size)");
                    z3 = true;
                    length = i3;
                }
            } else if (z3) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f۴۳۹۶i : new i(m.e0(objArrCopyOf, 0, length));
    }

    @Override // L.c
    public final c l(int i3) {
        Object[] objArr = this.f۴۳۹۷h;
        p۰۳۶k0.c.J(i3, objArr.length);
        if (objArr.length == 1) {
            return f۴۳۹۶i;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        m.a0(objArr, objArrCopyOf, i3, i3 + 1, objArr.length);
        return new i(objArrCopyOf);
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f۴۳۹۷h;
        p۰۴۵m2.j.f(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i3 = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i3 < 0) {
                    return -1;
                }
                length = i3;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i4 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i4 < 0) {
                    return -1;
                }
                length2 = i4;
            }
        }
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final ListIterator listIterator(int i3) {
        p۰۳۶k0.c.L(i3, b());
        return new d(this.f۴۳۹۷h, i3, b());
    }

    @Override // L.c
    public final c m(int i3, Object obj) {
        p۰۳۶k0.c.J(i3, b());
        Object[] objArr = this.f۴۳۹۷h;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i3] = obj;
        return new i(objArrCopyOf);
    }
}
