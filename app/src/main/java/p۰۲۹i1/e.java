package p۰۲۹i1;

import F2.n;
import F2.o;
import G2.b;
import V2.d;
import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class e extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۵۰۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f۸۵۱۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(f fVar, int i3) {
        super(0);
        this.f۸۵۰۹i = i3;
        this.f۸۵۱۰j = fVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۸۵۰۹i) {
            case 0:
                f fVar = this.f۸۵۱۰j;
                o oVar = (o) fVar.f۸۵۱۵c.invoke();
                oVar.getClass();
                if (b.a(oVar) != -1) {
                    return n.q(oVar.f۲۱۳۰h.n(), true);
                }
                throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + fVar.f۸۵۱۵c + ", instead got " + oVar).toString());
            default:
                d dVar = f.f۸۵۱۲f;
                f fVar2 = this.f۸۵۱۰j;
                synchronized (dVar) {
                    f.f۸۵۱۱e.remove(((o) fVar2.f۸۵۱۶d.getValue()).f۲۱۳۰h.n());
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
