package p۰۶۵t0;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.H0;
import H.J0;
import H.X;
import S.b;
import Y1.n;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.youdidking.nightlineng.R;
import java.util.Set;
import p۰۴۱l2.e;
import p۰۴۵m2.k;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۳۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p1 f۱۱۳۰۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۱۱۳۰۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1(p1 p1Var, e eVar, int i3) {
        super(2);
        this.f۱۱۳۰۶i = i3;
        this.f۱۱۳۰۷j = p1Var;
        this.f۱۱۳۰۸k = eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۱۱۳۰۶i;
        C۰۲۰۷q r7 = (C۰۲۰۷q) obj;
        int iIntValue = ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                if ((iIntValue & 3) == 2 && r7.F()) {
                    r7.U();
                } else {
                    AndroidCompositionLocals_androidKt.a(this.f۱۱۳۰۷j.f۱۱۳۱۴h, this.f۱۱۳۰۸k, r7, 0);
                }
                break;
            default:
                if ((iIntValue & 3) == 2 && r7.F()) {
                    r7.U();
                } else {
                    p1 p1Var = this.f۱۱۳۰۷j;
                    Object tag = p1Var.f۱۱۳۱۴h.getTag(R.id.inspection_slot_table_set);
                    Set set = (tag instanceof Set) && (!(tag instanceof a) || (tag instanceof p۰۴۹n2.e)) ? (Set) tag : null;
                    C۰۸۴۵t r3 = p1Var.f۱۱۳۱۴h;
                    if (set == null) {
                        Object parent = r3.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof a) && !(tag2 instanceof p۰۴۹n2.e))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(r7.f۲۸۱۳c);
                        r7.f۲۸۲۶p = true;
                        r7.f۲۷۹۷B = true;
                        r7.f۲۸۱۳c.c();
                        r7.f۲۸۰۱G.c();
                        J0 j3 = r7.f۲۸۰۲H;
                        H0 h1 = j3.f۲۶۳۶a;
                        j3.f۲۶۴۰e = h1.f۲۶۲۹p;
                        j3.f۲۶۴۱f = h1.f۲۶۳۰q;
                    }
                    boolean zI = r7.i(p1Var);
                    Object objP = r7.P();
                    X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (zI || objP == x3) {
                        objP = new m1(p1Var, null);
                        r7.j0(objP);
                    }
                    C۰۱۸۱d.e(r7, r3, (e) objP);
                    boolean zI2 = r7.i(p1Var);
                    Object objP2 = r7.P();
                    if (zI2 || objP2 == x3) {
                        objP2 = new n1(p1Var, null);
                        r7.j0(objP2);
                    }
                    C۰۱۸۱d.e(r7, r3, (e) objP2);
                    C۰۱۸۱d.a(b.f۶۳۹۴a.a(set), P.b.c(-1193460702, new o1(p1Var, this.f۱۱۳۰۸k, 0), r7), r7, 56);
                }
                break;
        }
        return n.f۶۷۷۲a;
    }
}
