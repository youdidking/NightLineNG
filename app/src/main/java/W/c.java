package W;

import B.X;
import p۰۴۳m0.l;
import p۰۴۵m2.k;
import p۰۴۵m2.q;
import p۰۶۲s0.q0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۶۱۹i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f۶۶۲۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(X x3, d dVar, q qVar) {
        super(1);
        this.f۶۶۲۰j = qVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۶۶۱۹i) {
            case 0:
                d dVar = (d) obj;
                if (!dVar.f۶۴۸۲t) {
                    return q0.f۱۰۷۱۸i;
                }
                if (!(dVar.f۶۶۲۲v == null)) {
                    Y0.d.R("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                    throw null;
                }
                dVar.f۶۶۲۲v = null;
                q qVar = this.f۶۶۲۰j;
                qVar.f۹۳۰۸h = qVar.f۹۳۰۸h;
                return q0.f۱۰۷۱۷h;
            default:
                if (!((l) obj).f۹۲۴۶w) {
                    return q0.f۱۰۷۱۷h;
                }
                this.f۶۶۲۰j.f۹۳۰۸h = false;
                return q0.f۱۰۷۱۹j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(q qVar) {
        super(1);
        this.f۶۶۲۰j = qVar;
    }
}
