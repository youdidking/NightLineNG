package p۰۶۲s0;

import H.C۰۲۱۴u;
import J.d;
import T.a;
import T.o;
import T.p;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f۱۰۶۱۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۱۰۶۱۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f۱۰۶۱۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f۱۰۶۱۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۱۰۶۱۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C۰۲۱۴u f۱۰۶۱۷f;

    public W(C۰۲۱۴u r3, p pVar, int i3, d dVar, d dVar2, boolean z3) {
        this.f۱۰۶۱۷f = r3;
        this.f۱۰۶۱۲a = pVar;
        this.f۱۰۶۱۳b = i3;
        this.f۱۰۶۱۴c = dVar;
        this.f۱۰۶۱۵d = dVar2;
        this.f۱۰۶۱۶e = z3;
    }

    public final boolean a(int i3, int i4) {
        d dVar = this.f۱۰۶۱۴c;
        int i5 = this.f۱۰۶۱۳b;
        o oVar = (o) dVar.f۴۰۱۳h[i3 + i5];
        o oVar2 = (o) this.f۱۰۶۱۵d.f۴۰۱۳h[i5 + i4];
        X x3 = Y.f۱۰۶۱۸a;
        return j.a(oVar, oVar2) || a.a(oVar, oVar2);
    }
}
