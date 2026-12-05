package p۰۹۰z2;

import A2.g;
import Y1.n;
import c2.d;
import c2.i;
import p۰۱۱d2.a;
import p۰۴۱l2.e;
import p۰۸۶y2.o;

/* JADX INFO: renamed from: z2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۱۳b extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f۱۲۵۳۹k;

    public C۰۹۱۳b(e eVar, i iVar, int i3, int i4) {
        super(iVar, i3, i4);
        this.f۱۲۵۳۹k = eVar;
    }

    @Override // A2.g
    public final Object a(o oVar, d dVar) {
        Object objInvoke = this.f۱۲۵۳۹k.invoke(oVar, dVar);
        return objInvoke == a.f۸۰۵۰h ? objInvoke : n.f۶۷۷۲a;
    }

    @Override // A2.g
    public final g c(i iVar, int i3, int i4) {
        return new C۰۹۱۳b(this.f۱۲۵۳۹k, iVar, i3, i4);
    }

    @Override // A2.g
    public final String toString() {
        return "block[" + this.f۱۲۵۳۹k + "] -> " + super.toString();
    }
}
