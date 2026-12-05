package E;

import java.util.Iterator;
import p۰۰۳b.InterfaceC۰۵۱۷c;
import p۰۶۵t0.C۰۸۳۵n0;

/* JADX INFO: loaded from: classes.dex */
public final class N0 implements H.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۴۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۴۱b;

    public /* synthetic */ N0(int i3, Object obj) {
        this.f۱۰۴۰a = i3;
        this.f۱۰۴۱b = obj;
    }

    @Override // H.J
    public final void a() {
        switch (this.f۱۰۴۰a) {
            case 0:
                DialogC۰۱۰۷p0 r3 = (DialogC۰۱۰۷p0) this.f۱۰۴۱b;
                r3.dismiss();
                r3.f۱۶۰۲n.d();
                break;
            case 1:
                Q0.t tVar = (Q0.t) this.f۱۰۴۱b;
                tVar.dismiss();
                tVar.f۶۲۳۱n.d();
                break;
            case 2:
                Q0.w wVar = (Q0.w) this.f۱۰۴۱b;
                wVar.d();
                wVar.getClass();
                androidx.lifecycle.J.k(wVar, null);
                wVar.f۶۲۵۲u.removeViewImmediate(wVar);
                break;
            case 3:
                Iterator it = ((c.c) this.f۱۰۴۱b).f۷۶۹۸b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC۰۵۱۷c) it.next()).cancel();
                }
                break;
            case 4:
                ((p۰۶۴t.p) this.f۱۰۴۱b).f۱۰۹۷۱d = null;
                break;
            case 5:
                ((p۰۶۴t.y) this.f۱۰۴۱b).f۱۰۹۹۳c = null;
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۶۴t.u uVar = (p۰۶۴t.u) this.f۱۰۴۱b;
                int iA = uVar.a();
                for (int i3 = 0; i3 < iA; i3++) {
                    uVar.c();
                }
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C۰۸۳۵n0) this.f۱۰۴۱b).f۱۱۲۹۶a.invoke();
                break;
            default:
                ((B.Z) this.f۱۰۴۱b).m();
                break;
        }
    }
}
