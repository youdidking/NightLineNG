package A2;

import java.util.ArrayList;
import p۰۳۸l.H;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۹۰z2.InterfaceC۰۹۱۶e;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c2.i f۱۱۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۱۱۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۱۲۰j;

    public g(c2.i iVar, int i3, int i4) {
        this.f۱۱۸h = iVar;
        this.f۱۱۹i = i3;
        this.f۱۲۰j = i4;
    }

    public abstract Object a(p۰۸۶y2.o oVar, c2.d dVar);

    public abstract g c(c2.i iVar, int i3, int i4);

    public InterfaceC۰۹۱۶e e() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    @Override // A2.r
    public final InterfaceC۰۹۱۶e h(c2.i iVar, int i3, int i4) {
        c2.i iVar2 = this.f۱۱۸h;
        c2.i iVarK = iVar.k(iVar2);
        int i5 = this.f۱۲۰j;
        int i6 = this.f۱۱۹i;
        if (i4 == 1) {
            if (i6 != -3) {
                if (i3 == -3) {
                    i3 = i6;
                } else if (i6 != -2) {
                    if (i3 == -2) {
                        i3 = i6;
                    } else {
                        i3 += i6;
                        if (i3 < 0) {
                            i3 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            i4 = i5;
        }
        return (p۰۴۵m2.j.a(iVarK, iVar2) && i3 == i6 && i4 == i5) ? this : c(iVarK, i3, i4);
    }

    @Override // p۰۹۰z2.InterfaceC۰۹۱۶e
    public Object k(InterfaceC۰۹۱۷f r3, c2.d dVar) throws Throwable {
        Object objE = AbstractC۰۸۸۳z.e(new e(r3, this, null), dVar);
        return objE == p۰۱۱d2.a.f۸۰۵۰h ? objE : Y1.n.f۶۷۷۲a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        c2.j jVar = c2.j.f۷۹۱۸h;
        c2.i iVar = this.f۱۱۸h;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i3 = this.f۱۱۹i;
        if (i3 != -3) {
            arrayList.add("capacity=" + i3);
        }
        int i4 = this.f۱۲۰j;
        if (i4 != 1) {
            arrayList.add("onBufferOverflow=".concat(H.j(i4)));
        }
        return getClass().getSimpleName() + '[' + Z1.n.k0(arrayList, ", ", null, null, null, 62) + ']';
    }
}
