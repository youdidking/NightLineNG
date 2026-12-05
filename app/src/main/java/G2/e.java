package G2;

import F2.n;
import F2.o;
import F2.x;
import Y1.k;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends F2.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f۲۵۳۰c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f۲۵۳۱b;

    static {
        String str = o.f۲۱۲۹i;
        f۲۵۳۰c = n.q("/", false);
    }

    public e(ClassLoader classLoader) {
        this.f۲۵۳۱b = X.k.E(new A.h(5, classLoader));
    }

    public static String i(o oVar) throws EOFException {
        o oVarD;
        o oVar2 = f۲۵۳۰c;
        oVar2.getClass();
        j.f(oVar, "child");
        o oVarB = b.b(oVar2, oVar, true);
        int iA = b.a(oVarB);
        F2.c cVar = oVarB.f۲۱۳۰h;
        o oVar3 = iA == -1 ? null : new o(cVar.l(0, iA));
        int iA2 = b.a(oVar2);
        F2.c cVar2 = oVar2.f۲۱۳۰h;
        if (!j.a(oVar3, iA2 != -1 ? new o(cVar2.l(0, iA2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + oVarB + " and " + oVar2).toString());
        }
        ArrayList arrayListA = oVarB.a();
        ArrayList arrayListA2 = oVar2.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i3 = 0;
        while (i3 < iMin && j.a(arrayListA.get(i3), arrayListA2.get(i3))) {
            i3++;
        }
        if (i3 == iMin && cVar.b() == cVar2.b()) {
            String str = o.f۲۱۲۹i;
            oVarD = n.q(".", false);
        } else {
            if (arrayListA2.subList(i3, arrayListA2.size()).indexOf(b.f۲۵۲۳e) != -1) {
                throw new IllegalArgumentException(("Impossible relative path to resolve: " + oVarB + " and " + oVar2).toString());
            }
            F2.a aVar = new F2.a();
            F2.c cVarC = b.c(oVar2);
            if (cVarC == null && (cVarC = b.c(oVarB)) == null) {
                cVarC = b.f(o.f۲۱۲۹i);
            }
            int size = arrayListA2.size();
            for (int i4 = i3; i4 < size; i4++) {
                aVar.B(b.f۲۵۲۳e);
                aVar.B(cVarC);
            }
            int size2 = arrayListA.size();
            while (i3 < size2) {
                aVar.B((F2.c) arrayListA.get(i3));
                aVar.B(cVarC);
                i3++;
            }
            oVarD = b.d(aVar, false);
        }
        return oVarD.f۲۱۳۰h.n();
    }

    @Override // F2.g
    public final void a(o oVar, o oVar2) throws IOException {
        j.f(oVar2, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // F2.g
    public final void b(o oVar) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // F2.g
    public final void c(o oVar) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // F2.g
    public final F2.f e(o oVar) throws EOFException {
        j.f(oVar, "path");
        if (!n.a(oVar)) {
            return null;
        }
        String strI = i(oVar);
        for (Y1.g gVar : (List) this.f۲۵۳۱b.getValue()) {
            F2.f fVarE = ((F2.g) gVar.f۶۷۶۱h).e(((o) gVar.f۶۷۶۲i).d(strI));
            if (fVarE != null) {
                return fVarE;
            }
        }
        return null;
    }

    @Override // F2.g
    public final F2.j f(o oVar) throws EOFException, FileNotFoundException {
        j.f(oVar, "file");
        if (!n.a(oVar)) {
            throw new FileNotFoundException("file not found: " + oVar);
        }
        String strI = i(oVar);
        for (Y1.g gVar : (List) this.f۲۵۳۱b.getValue()) {
            try {
                return ((F2.g) gVar.f۶۷۶۱h).f(((o) gVar.f۶۷۶۲i).d(strI));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + oVar);
    }

    @Override // F2.g
    public final F2.j g(o oVar) throws IOException {
        j.f(oVar, "file");
        throw new IOException("resources are not writable");
    }

    @Override // F2.g
    public final x h(o oVar) throws EOFException, FileNotFoundException {
        j.f(oVar, "file");
        if (!n.a(oVar)) {
            throw new FileNotFoundException("file not found: " + oVar);
        }
        String strI = i(oVar);
        for (Y1.g gVar : (List) this.f۲۵۳۱b.getValue()) {
            try {
                return ((F2.g) gVar.f۶۷۶۱h).h(((o) gVar.f۶۷۶۲i).d(strI));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + oVar);
    }
}
