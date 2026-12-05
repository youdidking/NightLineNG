package c2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f۷۹۱۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f۷۹۱۵i;

    public c(g gVar, i iVar) {
        p۰۴۵m2.j.f(iVar, "left");
        p۰۴۵m2.j.f(gVar, "element");
        this.f۷۹۱۴h = iVar;
        this.f۷۹۱۵i = gVar;
    }

    @Override // c2.i
    public final i A(h hVar) {
        p۰۴۵m2.j.f(hVar, "key");
        g gVar = this.f۷۹۱۵i;
        g gVarO = gVar.O(hVar);
        i iVar = this.f۷۹۱۴h;
        if (gVarO != null) {
            return iVar;
        }
        i iVarA = iVar.A(hVar);
        if (iVarA == iVar) {
            return this;
        }
        return iVarA == j.f۷۹۱۸h ? gVar : new c(gVar, iVarA);
    }

    @Override // c2.i
    public final Object G(Object obj, p۰۴۱l2.e eVar) {
        return eVar.invoke(this.f۷۹۱۴h.G(obj, eVar), this.f۷۹۱۵i);
    }

    @Override // c2.i
    public final g O(h hVar) {
        p۰۴۵m2.j.f(hVar, "key");
        c cVar = this;
        while (true) {
            g gVarO = cVar.f۷۹۱۵i.O(hVar);
            if (gVarO != null) {
                return gVarO;
            }
            i iVar = cVar.f۷۹۱۴h;
            if (!(iVar instanceof c)) {
                return iVar.O(hVar);
            }
            cVar = (c) iVar;
        }
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            cVar.getClass();
            int i3 = 2;
            c cVar2 = cVar;
            int i4 = 2;
            while (true) {
                i iVar = cVar2.f۷۹۱۴h;
                cVar2 = iVar instanceof c ? (c) iVar : null;
                if (cVar2 == null) {
                    break;
                }
                i4++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.f۷۹۱۴h;
                cVar3 = iVar2 instanceof c ? (c) iVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i3++;
            }
            if (i4 != i3) {
                return false;
            }
            c cVar4 = this;
            while (true) {
                g gVar = cVar4.f۷۹۱۵i;
                if (!p۰۴۵m2.j.a(cVar.O(gVar.getKey()), gVar)) {
                    zA = false;
                    break;
                }
                i iVar3 = cVar4.f۷۹۱۴h;
                if (!(iVar3 instanceof c)) {
                    p۰۴۵m2.j.d(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    g gVar2 = (g) iVar3;
                    zA = p۰۴۵m2.j.a(cVar.O(gVar2.getKey()), gVar2);
                    break;
                }
                cVar4 = (c) iVar3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f۷۹۱۵i.hashCode() + this.f۷۹۱۴h.hashCode();
    }

    @Override // c2.i
    public final i k(i iVar) {
        p۰۴۵m2.j.f(iVar, "context");
        return iVar == j.f۷۹۱۸h ? this : (i) iVar.G(this, b.f۷۹۱۲k);
    }

    public final String toString() {
        return "[" + ((String) G("", b.f۷۹۱۱j)) + ']';
    }
}
