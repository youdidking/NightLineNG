package s1;

import G0.C۰۱۷۲l;
import Z1.C۰۴۳۷c;
import java.util.ArrayList;
import java.util.Iterator;
import p۰۳۱j.I;

/* JADX INFO: loaded from: classes.dex */
public class w extends u implements Iterable, p۰۴۹n2.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f۱۰۸۵۴u = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final I f۱۰۸۵۵q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f۱۰۸۵۶r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f۱۰۸۵۷s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f۱۰۸۵۸t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(F f3) {
        super(f3);
        p۰۴۵m2.j.f(f3, "navGraphNavigator");
        this.f۱۰۸۵۵q = new I(0);
    }

    @Override // s1.u
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w)) {
            return false;
        }
        if (super.equals(obj)) {
            I i3 = this.f۱۰۸۵۵q;
            int iF = i3.f();
            w wVar = (w) obj;
            I i4 = wVar.f۱۰۸۵۵q;
            if (iF == i4.f() && this.f۱۰۸۵۶r == wVar.f۱۰۸۵۶r) {
                for (u uVar : p۰۶۷t2.h.k(new C۰۴۳۷c(1, i3))) {
                    if (!uVar.equals(i4.c(uVar.f۱۰۸۴۹n))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // s1.u
    public final t g(C۰۱۷۲l r5) {
        t tVarG = super.g(r5);
        ArrayList arrayList = new ArrayList();
        v vVar = new v(this);
        while (vVar.hasNext()) {
            t tVarG2 = ((u) vVar.next()).g(r5);
            if (tVarG2 != null) {
                arrayList.add(tVarG2);
            }
        }
        t[] tVarArr = {tVarG, (t) Z1.n.n0(arrayList)};
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < 2; i3++) {
            t tVar = tVarArr[i3];
            if (tVar != null) {
                arrayList2.add(tVar);
            }
        }
        return (t) Z1.n.n0(arrayList2);
    }

    @Override // s1.u
    public final int hashCode() {
        int iD = this.f۱۰۸۵۶r;
        I i3 = this.f۱۰۸۵۵q;
        int iF = i3.f();
        for (int i4 = 0; i4 < iF; i4++) {
            iD = (((iD * 31) + i3.d(i4)) * 31) + ((u) i3.g(i4)).hashCode();
        }
        return iD;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new v(this);
    }

    public final u k(int i3, boolean z3) {
        w wVar;
        u uVar = (u) this.f۱۰۸۵۵q.c(i3);
        if (uVar != null) {
            return uVar;
        }
        if (!z3 || (wVar = this.f۱۰۸۴۴i) == null) {
            return null;
        }
        return wVar.k(i3, true);
    }

    public final u l(String str, boolean z3) {
        w wVar;
        Object next;
        p۰۴۵m2.j.f(str, "route");
        int iHashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        I i3 = this.f۱۰۸۵۵q;
        u uVar = (u) i3.c(iHashCode);
        if (uVar == null) {
            Iterator it = p۰۶۷t2.h.k(new C۰۴۳۷c(1, i3)).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((u) next).i(str) == null);
            uVar = (u) next;
        }
        if (uVar != null) {
            return uVar;
        }
        if (!z3 || (wVar = this.f۱۰۸۴۴i) == null || p۰۷۱u2.g.H(str)) {
            return null;
        }
        return wVar.l(str, true);
    }

    public final t m(C۰۱۷۲l r3) {
        return super.g(r3);
    }

    @Override // s1.u
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str2 = this.f۱۰۸۵۸t;
        u uVarL = (str2 == null || p۰۷۱u2.g.H(str2)) ? null : l(str2, true);
        if (uVarL == null) {
            uVarL = k(this.f۱۰۸۵۶r, true);
        }
        sb.append(" startDestination=");
        if (uVarL == null) {
            str = this.f۱۰۸۵۸t;
            if (str == null && (str = this.f۱۰۸۵۷s) == null) {
                str = "0x" + Integer.toHexString(this.f۱۰۸۵۶r);
            }
        } else {
            sb.append("{");
            sb.append(uVarL.toString());
            str = "}";
        }
        sb.append(str);
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "sb.toString()");
        return string;
    }
}
