package B;

import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۲u;
import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۴w;
import androidx.datastore.preferences.protobuf.C۰۴۶۹g;
import androidx.datastore.preferences.protobuf.C۰۴۷۵m;
import androidx.datastore.preferences.protobuf.C۰۴۸۵x;
import androidx.datastore.preferences.protobuf.C۰۴۸۶y;
import androidx.datastore.preferences.protobuf.y0;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: renamed from: B.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۱۸o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۳۲۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۳۲۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۳۲۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۳۲۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f۳۳۰e;

    public /* synthetic */ C۰۰۱۸o() {
        this.f۳۲۶a = 1;
    }

    public void A(int i3) throws C۰۴۸۵x {
        if ((this.f۳۲۷b & 7) != i3) {
            throw C۰۴۸۶y.b();
        }
    }

    public boolean B() {
        int i3;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (eVar.f() || (i3 = this.f۳۲۷b) == this.f۳۲۸c) {
            return false;
        }
        return eVar.A(i3);
    }

    public C۰۰۱۹p a(int i3) {
        return new C۰۰۱۹p(p۰۰۰a.a.Z((B0.G) this.f۳۳۰e, i3), i3, 1L);
    }

    public int b() {
        return this.f۳۲۹d - this.f۳۲۸c;
    }

    public int c() {
        int i3 = this.f۳۲۹d;
        if (i3 != 0) {
            this.f۳۲۷b = i3;
            this.f۳۲۹d = 0;
        } else {
            this.f۳۲۷b = ((p۰۰۲a2.e) this.f۳۳۰e).x();
        }
        int i4 = this.f۳۲۷b;
        if (i4 == 0 || i4 == this.f۳۲۸c) {
            return Integer.MAX_VALUE;
        }
        return i4 >>> 3;
    }

    public int d(int i3) {
        return ((I.H) this.f۳۳۰e).f۳۳۴۸l[this.f۳۲۸c + i3];
    }

    public Object e(int i3) {
        return ((I.H) this.f۳۳۰e).f۳۳۵۰n[this.f۳۲۹d + i3];
    }

    public void f(Object obj, androidx.datastore.preferences.protobuf.X x3, C۰۴۷۵m r5) {
        int i3 = this.f۳۲۸c;
        this.f۳۲۸c = ((this.f۳۲۷b >>> 3) << 3) | 4;
        try {
            x3.b(obj, this, r5);
            if (this.f۳۲۷b != this.f۳۲۸c) {
                throw new C۰۴۸۶y("Failed to parse the message.");
            }
            this.f۳۲۸c = i3;
        } catch (Throwable th) {
            this.f۳۲۸c = i3;
            throw th;
        }
    }

    public void g(Object obj, androidx.datastore.preferences.protobuf.X x3, C۰۴۷۵m r7) throws C۰۴۸۶y {
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        int iY = eVar.y();
        if (eVar.f۷۰۰۱h >= eVar.f۷۰۰۲i) {
            throw new C۰۴۸۶y("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iH = eVar.h(iY);
        eVar.f۷۰۰۱h++;
        x3.b(obj, this, r7);
        eVar.c(0);
        eVar.f۷۰۰۱h--;
        eVar.g(iH);
    }

    public void h(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 0) {
            do {
                list.add(Boolean.valueOf(eVar.i()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iD = eVar.d() + eVar.y();
        do {
            list.add(Boolean.valueOf(eVar.i()));
        } while (eVar.d() < iD);
        z(iD);
    }

    public C۰۴۶۹g i() throws C۰۴۸۵x {
        A(2);
        return ((p۰۰۲a2.e) this.f۳۳۰e).j();
    }

    public void j(List list) throws C۰۴۸۵x {
        int iX;
        if ((this.f۳۲۷b & 7) != 2) {
            throw C۰۴۸۶y.b();
        }
        do {
            list.add(i());
            p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
            if (eVar.f()) {
                return;
            } else {
                iX = eVar.x();
            }
        } while (iX == this.f۳۲۷b);
        this.f۳۲۹d = iX;
    }

    public void k(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 1) {
            do {
                list.add(Double.valueOf(eVar.k()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iY = eVar.y();
        if ((iY & 7) != 0) {
            throw new C۰۴۸۶y("Failed to parse the message.");
        }
        int iD = eVar.d() + iY;
        do {
            list.add(Double.valueOf(eVar.k()));
        } while (eVar.d() < iD);
    }

    public void l(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 0) {
            do {
                list.add(Integer.valueOf(eVar.l()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iD = eVar.d() + eVar.y();
        do {
            list.add(Integer.valueOf(eVar.l()));
        } while (eVar.d() < iD);
        z(iD);
    }

    public Object m(y0 y0Var, Class cls, C۰۴۷۵m r8) throws C۰۴۸۶y {
        int iOrdinal = y0Var.ordinal();
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        switch (iOrdinal) {
            case 0:
                A(1);
                return Double.valueOf(eVar.k());
            case 1:
                A(5);
                return Float.valueOf(eVar.o());
            case 2:
                A(0);
                return Long.valueOf(eVar.q());
            case 3:
                A(0);
                return Long.valueOf(eVar.z());
            case 4:
                A(0);
                return Integer.valueOf(eVar.p());
            case 5:
                A(1);
                return Long.valueOf(eVar.n());
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                A(5);
                return Integer.valueOf(eVar.m());
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                A(0);
                return Boolean.valueOf(eVar.i());
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                A(2);
                return eVar.w();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                A(2);
                androidx.datastore.preferences.protobuf.X xA = androidx.datastore.preferences.protobuf.U.f۷۳۱۰c.a(cls);
                AbstractC۰۴۸۲u r7 = xA.g();
                g(r7, xA, r8);
                xA.h(r7);
                return r7;
            case 11:
                return i();
            case 12:
                A(0);
                return Integer.valueOf(eVar.y());
            case 13:
                A(0);
                return Integer.valueOf(eVar.l());
            case 14:
                A(5);
                return Integer.valueOf(eVar.r());
            case 15:
                A(1);
                return Long.valueOf(eVar.s());
            case 16:
                A(0);
                return Integer.valueOf(eVar.t());
            case 17:
                A(0);
                return Long.valueOf(eVar.u());
        }
    }

    public void n(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 2) {
            int iY = eVar.y();
            if ((iY & 3) != 0) {
                throw new C۰۴۸۶y("Failed to parse the message.");
            }
            int iD = eVar.d() + iY;
            do {
                list.add(Integer.valueOf(eVar.m()));
            } while (eVar.d() < iD);
            return;
        }
        if (i3 != 5) {
            throw C۰۴۸۶y.b();
        }
        do {
            list.add(Integer.valueOf(eVar.m()));
            if (eVar.f()) {
                return;
            } else {
                iX = eVar.x();
            }
        } while (iX == this.f۳۲۷b);
        this.f۳۲۹d = iX;
    }

    public void o(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 1) {
            do {
                list.add(Long.valueOf(eVar.n()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iY = eVar.y();
        if ((iY & 7) != 0) {
            throw new C۰۴۸۶y("Failed to parse the message.");
        }
        int iD = eVar.d() + iY;
        do {
            list.add(Long.valueOf(eVar.n()));
        } while (eVar.d() < iD);
    }

    public void p(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 2) {
            int iY = eVar.y();
            if ((iY & 3) != 0) {
                throw new C۰۴۸۶y("Failed to parse the message.");
            }
            int iD = eVar.d() + iY;
            do {
                list.add(Float.valueOf(eVar.o()));
            } while (eVar.d() < iD);
            return;
        }
        if (i3 != 5) {
            throw C۰۴۸۶y.b();
        }
        do {
            list.add(Float.valueOf(eVar.o()));
            if (eVar.f()) {
                return;
            } else {
                iX = eVar.x();
            }
        } while (iX == this.f۳۲۷b);
        this.f۳۲۹d = iX;
    }

    public void q(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 0) {
            do {
                list.add(Integer.valueOf(eVar.p()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iD = eVar.d() + eVar.y();
        do {
            list.add(Integer.valueOf(eVar.p()));
        } while (eVar.d() < iD);
        z(iD);
    }

    public void r(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 0) {
            do {
                list.add(Long.valueOf(eVar.q()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iD = eVar.d() + eVar.y();
        do {
            list.add(Long.valueOf(eVar.q()));
        } while (eVar.d() < iD);
        z(iD);
    }

    public void s(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 2) {
            int iY = eVar.y();
            if ((iY & 3) != 0) {
                throw new C۰۴۸۶y("Failed to parse the message.");
            }
            int iD = eVar.d() + iY;
            do {
                list.add(Integer.valueOf(eVar.r()));
            } while (eVar.d() < iD);
            return;
        }
        if (i3 != 5) {
            throw C۰۴۸۶y.b();
        }
        do {
            list.add(Integer.valueOf(eVar.r()));
            if (eVar.f()) {
                return;
            } else {
                iX = eVar.x();
            }
        } while (iX == this.f۳۲۷b);
        this.f۳۲۹d = iX;
    }

    public void t(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 1) {
            do {
                list.add(Long.valueOf(eVar.s()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iY = eVar.y();
        if ((iY & 7) != 0) {
            throw new C۰۴۸۶y("Failed to parse the message.");
        }
        int iD = eVar.d() + iY;
        do {
            list.add(Long.valueOf(eVar.s()));
        } while (eVar.d() < iD);
    }

    public String toString() {
        switch (this.f۳۲۶a) {
            case 0:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i3 = this.f۳۲۷b;
                sb.append(i3);
                sb.append('-');
                B0.G g3 = (B0.G) this.f۳۳۰e;
                sb.append(p۰۰۰a.a.Z(g3, i3));
                sb.append(',');
                int i4 = this.f۳۲۸c;
                sb.append(i4);
                sb.append('-');
                sb.append(p۰۰۰a.a.Z(g3, i4));
                sb.append("), prevOffset=");
                return A.k.j(sb, this.f۳۲۹d, ')');
            case 1:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 0) {
            do {
                list.add(Integer.valueOf(eVar.t()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iD = eVar.d() + eVar.y();
        do {
            list.add(Integer.valueOf(eVar.t()));
        } while (eVar.d() < iD);
        z(iD);
    }

    public void v(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 0) {
            do {
                list.add(Long.valueOf(eVar.u()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iD = eVar.d() + eVar.y();
        do {
            list.add(Long.valueOf(eVar.u()));
        } while (eVar.d() < iD);
        z(iD);
    }

    public void w(List list, boolean z3) throws C۰۴۸۵x {
        String strV;
        int iX;
        int iX2;
        if ((this.f۳۲۷b & 7) != 2) {
            throw C۰۴۸۶y.b();
        }
        boolean z4 = list instanceof androidx.datastore.preferences.protobuf.B;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (z4 && !z3) {
            androidx.datastore.preferences.protobuf.B b3 = (androidx.datastore.preferences.protobuf.B) list;
            do {
                b3.h(i());
                if (eVar.f()) {
                    return;
                } else {
                    iX2 = eVar.x();
                }
            } while (iX2 == this.f۳۲۷b);
            this.f۳۲۹d = iX2;
            return;
        }
        do {
            if (z3) {
                A(2);
                strV = eVar.w();
            } else {
                A(2);
                strV = eVar.v();
            }
            list.add(strV);
            if (eVar.f()) {
                return;
            } else {
                iX = eVar.x();
            }
        } while (iX == this.f۳۲۷b);
        this.f۳۲۹d = iX;
    }

    public void x(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 0) {
            do {
                list.add(Integer.valueOf(eVar.y()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iD = eVar.d() + eVar.y();
        do {
            list.add(Integer.valueOf(eVar.y()));
        } while (eVar.d() < iD);
        z(iD);
    }

    public void y(List list) throws C۰۴۸۶y {
        int iX;
        int i3 = this.f۳۲۷b & 7;
        p۰۰۲a2.e eVar = (p۰۰۲a2.e) this.f۳۳۰e;
        if (i3 == 0) {
            do {
                list.add(Long.valueOf(eVar.z()));
                if (eVar.f()) {
                    return;
                } else {
                    iX = eVar.x();
                }
            } while (iX == this.f۳۲۷b);
            this.f۳۲۹d = iX;
            return;
        }
        if (i3 != 2) {
            throw C۰۴۸۶y.b();
        }
        int iD = eVar.d() + eVar.y();
        do {
            list.add(Long.valueOf(eVar.z()));
        } while (eVar.d() < iD);
        z(iD);
    }

    public void z(int i3) throws C۰۴۸۶y {
        if (((p۰۰۲a2.e) this.f۳۳۰e).d() != i3) {
            throw C۰۴۸۶y.e();
        }
    }

    public C۰۰۱۸o(int i3, int i4, int i5, B0.G g3) {
        this.f۳۲۶a = 0;
        this.f۳۲۷b = i3;
        this.f۳۲۸c = i4;
        this.f۳۲۹d = i5;
        this.f۳۳۰e = g3;
    }

    public C۰۰۱۸o(I.H h3) {
        this.f۳۲۶a = 2;
        this.f۳۳۰e = h3;
    }

    public C۰۰۱۸o(p۰۰۲a2.e eVar) {
        this.f۳۲۶a = 3;
        this.f۳۲۹d = 0;
        Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
        this.f۳۳۰e = eVar;
        eVar.f۷۰۰۴k = this;
    }
}
