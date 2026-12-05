package p۰۴۲m;

import H.InterfaceC۰۱۸۲d0;
import H.J;
import H.Y0;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.r;
import java.util.Iterator;
import java.util.List;
import p۰۰۵b1.AbstractC۰۵۳۴l;
import p۰۰۵b1.AbstractC۰۵۴۰s;
import p۰۳۳j1.i;
import p۰۵۵q.l;
import p۰۵۵q.m;
import p۰۵۵q.n;
import p۰۵۸r.a0;
import p۰۶۴t.G;
import p۰۶۵t0.O;
import p۰۶۵t0.P;
import s1.h;

/* JADX INFO: loaded from: classes.dex */
public final class I implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۸۹۵۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۸۹۵۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f۸۹۵۷c;

    public /* synthetic */ I(Object obj, int i3, Object obj2) {
        this.f۸۹۵۵a = i3;
        this.f۸۹۵۶b = obj;
        this.f۸۹۵۷c = obj2;
    }

    @Override // H.J
    public final void a() {
        d0 d0Var;
        Object obj = this.f۸۹۵۷c;
        Object obj2 = this.f۸۹۵۶b;
        switch (this.f۸۹۵۵a) {
            case 0:
                ((H) obj2).f۸۹۵۱a.n((E) obj);
                break;
            case 1:
                ((g0) obj2).f۹۱۲۱j.remove((g0) obj);
                break;
            case 2:
                g0 g0Var = (g0) obj2;
                g0Var.getClass();
                Z z3 = (Z) ((a0) obj).f۹۰۴۹b.getValue();
                if (z3 != null && (d0Var = z3.f۹۰۳۹h) != null) {
                    g0Var.f۹۱۲۰i.remove(d0Var);
                    break;
                }
                break;
            case 3:
                ((g0) obj2).f۹۱۲۰i.remove((d0) obj);
                break;
            case 4:
                ((InterfaceC۰۵۰۶t) obj2).e().f((r) obj);
                break;
            case 5:
                a0 a0Var = (a0) obj2;
                int i3 = a0Var.f۱۰۲۱۱t - 1;
                a0Var.f۱۰۲۱۱t = i3;
                if (i3 == 0) {
                    int i4 = AbstractC۰۵۴۰s.f۷۸۵۳a;
                    View view = (View) obj;
                    AbstractC۰۵۳۴l.u(view, null);
                    AbstractC۰۵۴۰s.a(view, null);
                    view.removeOnAttachStateChangeListener(a0Var.f۱۰۲۱۲u);
                }
                break;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                ((G) obj2).f۱۰۹۱۸c.add(obj);
                break;
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((O) obj);
                break;
            case i.BYTES_FIELD_NUMBER /* 8 */:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((P) obj);
                break;
            case 9:
                ((h) obj2).f۱۰۷۹۲o.f((r) obj);
                break;
            case 10:
                Iterator it = ((List) ((Y0) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((p۰۶۶t1.i) obj).b().b((h) it.next());
                }
                break;
            default:
                InterfaceC۰۱۸۲d0 r3 = (InterfaceC۰۱۸۲d0) obj2;
                n nVar = (n) r3.getValue();
                if (nVar != null) {
                    m mVar = new m(nVar);
                    l lVar = (l) obj;
                    if (lVar != null) {
                        lVar.c(mVar);
                    }
                    r3.setValue(null);
                }
                break;
        }
    }
}
