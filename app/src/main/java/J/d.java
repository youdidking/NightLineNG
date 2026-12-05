package J;

import Z1.m;
import Z1.o;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f۴۰۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f۴۰۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۴۰۱۵j = 0;

    public d(Object[] objArr) {
        this.f۴۰۱۳h = objArr;
    }

    public final void a(int i3, Object obj) {
        j(this.f۴۰۱۵j + 1);
        Object[] objArr = this.f۴۰۱۳h;
        int i4 = this.f۴۰۱۵j;
        if (i3 != i4) {
            m.a0(objArr, objArr, i3 + 1, i3, i4);
        }
        objArr[i3] = obj;
        this.f۴۰۱۵j++;
    }

    public final void b(Object obj) {
        j(this.f۴۰۱۵j + 1);
        Object[] objArr = this.f۴۰۱۳h;
        int i3 = this.f۴۰۱۵j;
        objArr[i3] = obj;
        this.f۴۰۱۵j = i3 + 1;
    }

    public final void c(int i3, d dVar) {
        if (dVar.l()) {
            return;
        }
        j(this.f۴۰۱۵j + dVar.f۴۰۱۵j);
        Object[] objArr = this.f۴۰۱۳h;
        int i4 = this.f۴۰۱۵j;
        if (i3 != i4) {
            m.a0(objArr, objArr, dVar.f۴۰۱۵j + i3, i3, i4);
        }
        m.a0(dVar.f۴۰۱۳h, objArr, i3, 0, dVar.f۴۰۱۵j);
        this.f۴۰۱۵j += dVar.f۴۰۱۵j;
    }

    public final void d(int i3, List list) {
        if (list.isEmpty()) {
            return;
        }
        j(list.size() + this.f۴۰۱۵j);
        Object[] objArr = this.f۴۰۱۳h;
        if (i3 != this.f۴۰۱۵j) {
            m.a0(objArr, objArr, list.size() + i3, i3, this.f۴۰۱۵j);
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            objArr[i3 + i4] = list.get(i4);
        }
        this.f۴۰۱۵j = list.size() + this.f۴۰۱۵j;
    }

    public final boolean f(int i3, Collection collection) {
        int i4 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        j(collection.size() + this.f۴۰۱۵j);
        Object[] objArr = this.f۴۰۱۳h;
        if (i3 != this.f۴۰۱۵j) {
            m.a0(objArr, objArr, collection.size() + i3, i3, this.f۴۰۱۵j);
        }
        for (Object obj : collection) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                o.V();
                throw null;
            }
            objArr[i4 + i3] = obj;
            i4 = i5;
        }
        this.f۴۰۱۵j = collection.size() + this.f۴۰۱۵j;
        return true;
    }

    public final List g() {
        a aVar = this.f۴۰۱۴i;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f۴۰۱۴i = aVar2;
        return aVar2;
    }

    public final void h() {
        Object[] objArr = this.f۴۰۱۳h;
        int i3 = this.f۴۰۱۵j;
        while (true) {
            i3--;
            if (-1 >= i3) {
                this.f۴۰۱۵j = 0;
                return;
            }
            objArr[i3] = null;
        }
    }

    public final boolean i(Object obj) {
        int i3 = this.f۴۰۱۵j - 1;
        if (i3 >= 0) {
            for (int i4 = 0; !j.a(this.f۴۰۱۳h[i4], obj); i4++) {
                if (i4 != i3) {
                }
            }
            return true;
        }
        return false;
    }

    public final void j(int i3) {
        Object[] objArr = this.f۴۰۱۳h;
        if (objArr.length < i3) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i3, objArr.length * 2));
            j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۴۰۱۳h = objArrCopyOf;
        }
    }

    public final int k(Object obj) {
        int i3 = this.f۴۰۱۵j;
        if (i3 <= 0) {
            return -1;
        }
        Object[] objArr = this.f۴۰۱۳h;
        int i4 = 0;
        while (!j.a(obj, objArr[i4])) {
            i4++;
            if (i4 >= i3) {
                return -1;
            }
        }
        return i4;
    }

    public final boolean l() {
        return this.f۴۰۱۵j == 0;
    }

    public final boolean m() {
        return this.f۴۰۱۵j != 0;
    }

    public final boolean n(Object obj) {
        int iK = k(obj);
        if (iK < 0) {
            return false;
        }
        o(iK);
        return true;
    }

    public final Object o(int i3) {
        Object[] objArr = this.f۴۰۱۳h;
        Object obj = objArr[i3];
        int i4 = this.f۴۰۱۵j;
        if (i3 != i4 - 1) {
            m.a0(objArr, objArr, i3, i3 + 1, i4);
        }
        int i5 = this.f۴۰۱۵j - 1;
        this.f۴۰۱۵j = i5;
        objArr[i5] = null;
        return obj;
    }

    public final void p(int i3, int i4) {
        if (i4 > i3) {
            int i5 = this.f۴۰۱۵j;
            if (i4 < i5) {
                Object[] objArr = this.f۴۰۱۳h;
                m.a0(objArr, objArr, i3, i4, i5);
            }
            int i6 = this.f۴۰۱۵j;
            int i7 = i6 - (i4 - i3);
            int i8 = i6 - 1;
            if (i7 <= i8) {
                int i9 = i7;
                while (true) {
                    this.f۴۰۱۳h[i9] = null;
                    if (i9 == i8) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            this.f۴۰۱۵j = i7;
        }
    }

    public final void q(Comparator comparator) {
        Object[] objArr = this.f۴۰۱۳h;
        int i3 = this.f۴۰۱۵j;
        j.f(objArr, "<this>");
        Arrays.sort(objArr, 0, i3, comparator);
    }
}
