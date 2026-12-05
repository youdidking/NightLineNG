package F2;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Comparable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f۲۱۲۹i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f۲۱۳۰h;

    static {
        String str = File.separator;
        p۰۴۵m2.j.e(str, "separator");
        f۲۱۲۹i = str;
    }

    public o(c cVar) {
        p۰۴۵m2.j.f(cVar, "bytes");
        this.f۲۱۳۰h = cVar;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = G2.b.a(this);
        c cVar = this.f۲۱۳۰h;
        if (iA == -1) {
            iA = 0;
        } else if (iA < cVar.b() && cVar.g(iA) == 92) {
            iA++;
        }
        int iB = cVar.b();
        int i3 = iA;
        while (iA < iB) {
            if (cVar.g(iA) == 47 || cVar.g(iA) == 92) {
                arrayList.add(cVar.l(i3, iA));
                i3 = iA + 1;
            }
            iA++;
        }
        if (i3 < cVar.b()) {
            arrayList.add(cVar.l(i3, cVar.b()));
        }
        return arrayList;
    }

    public final String b() {
        c cVar = G2.b.f۲۵۱۹a;
        c cVar2 = G2.b.f۲۵۱۹a;
        c cVarM = this.f۲۱۳۰h;
        int i3 = c.i(cVarM, cVar2);
        if (i3 == -1) {
            i3 = c.i(cVarM, G2.b.f۲۵۲۰b);
        }
        if (i3 != -1) {
            cVarM = c.m(cVarM, i3 + 1, 0, 2);
        } else if (g() != null && cVarM.b() == 2) {
            cVarM = c.f۲۰۹۹k;
        }
        return cVarM.n();
    }

    public final o c() {
        c cVar = G2.b.f۲۵۲۲d;
        c cVar2 = this.f۲۱۳۰h;
        if (p۰۴۵m2.j.a(cVar2, cVar)) {
            return null;
        }
        c cVar3 = G2.b.f۲۵۱۹a;
        if (p۰۴۵m2.j.a(cVar2, cVar3)) {
            return null;
        }
        c cVar4 = G2.b.f۲۵۲۰b;
        if (p۰۴۵m2.j.a(cVar2, cVar4)) {
            return null;
        }
        c cVar5 = G2.b.f۲۵۲۳e;
        cVar2.getClass();
        p۰۴۵m2.j.f(cVar5, "suffix");
        int iB = cVar2.b();
        byte[] bArr = cVar5.f۲۱۰۰h;
        if (cVar2.j(iB - bArr.length, cVar5, bArr.length) && (cVar2.b() == 2 || cVar2.j(cVar2.b() - 3, cVar3, 1) || cVar2.j(cVar2.b() - 3, cVar4, 1))) {
            return null;
        }
        int i3 = c.i(cVar2, cVar3);
        if (i3 == -1) {
            i3 = c.i(cVar2, cVar4);
        }
        if (i3 == 2 && g() != null) {
            if (cVar2.b() == 3) {
                return null;
            }
            return new o(c.m(cVar2, 0, 3, 1));
        }
        if (i3 == 1) {
            p۰۴۵m2.j.f(cVar4, "prefix");
            if (cVar2.j(0, cVar4, cVar4.f۲۱۰۰h.length)) {
                return null;
            }
        }
        if (i3 != -1 || g() == null) {
            if (i3 == -1) {
                return new o(cVar);
            }
            return i3 == 0 ? new o(c.m(cVar2, 0, 1, 1)) : new o(c.m(cVar2, 0, i3, 1));
        }
        if (cVar2.b() == 2) {
            return null;
        }
        return new o(c.m(cVar2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        o oVar = (o) obj;
        p۰۴۵m2.j.f(oVar, "other");
        return this.f۲۱۳۰h.compareTo(oVar.f۲۱۳۰h);
    }

    public final o d(String str) {
        p۰۴۵m2.j.f(str, "child");
        a aVar = new a();
        aVar.L(str);
        return G2.b.b(this, G2.b.d(aVar, false), false);
    }

    public final File e() {
        return new File(this.f۲۱۳۰h.n());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o) && p۰۴۵m2.j.a(((o) obj).f۲۱۳۰h, this.f۲۱۳۰h);
    }

    public final Path f() {
        Path path = Paths.get(this.f۲۱۳۰h.n(), new String[0]);
        p۰۴۵m2.j.e(path, "get(toString())");
        return path;
    }

    public final Character g() {
        c cVar = G2.b.f۲۵۱۹a;
        c cVar2 = this.f۲۱۳۰h;
        if (c.e(cVar2, cVar) != -1 || cVar2.b() < 2 || cVar2.g(1) != 58) {
            return null;
        }
        char cG = (char) cVar2.g(0);
        if (('a' > cG || cG >= '{') && ('A' > cG || cG >= '[')) {
            return null;
        }
        return Character.valueOf(cG);
    }

    public final int hashCode() {
        return this.f۲۱۳۰h.hashCode();
    }

    public final String toString() {
        return this.f۲۱۳۰h.n();
    }
}
