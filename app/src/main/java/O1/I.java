package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: loaded from: classes.dex */
public final class I implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۰۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۰۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۹۰۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۹۰۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C۰۲۹۰m1 f۴۹۰۹n;

    public /* synthetic */ I(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, C۰۲۹۰m1 r8, int i3) {
        this.f۴۹۰۳h = i3;
        this.f۴۹۰۴i = r3;
        this.f۴۹۰۵j = r4;
        this.f۴۹۰۶k = r5;
        this.f۴۹۰۷l = r6;
        this.f۴۹۰۸m = r7;
        this.f۴۹۰۹n = r8;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        InterfaceC۰۱۸۲d0 r6;
        switch (this.f۴۹۰۳h) {
            case 0:
                C۰۲۰۷q r14 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r14.F()) {
                    r14.U();
                } else {
                    InterfaceC۰۱۸۲d0 r13 = this.f۴۹۰۴i;
                    String str = (String) r13.getValue();
                    r14.Z(122916119);
                    boolean zG = r14.g(r13);
                    Object objP = r14.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    Object obj4 = objP;
                    if (zG || objP == x3) {
                        C۰۳۷۹l r3 = new C۰۳۷۹l(20, r13);
                        r14.j0(r3);
                        obj4 = r3;
                    }
                    r14.r(false);
                    p۰۰۰a.a.v(str, (p۰۴۱l2.c) obj4, p۰۶۸u.k.l(R.string.aether_listen_port, r14), false, false, false, 0, r14, 0, 120);
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.aether_listen_port_hint, r14) + " " + ((H1.o) this.f۴۹۰۷l.getValue()).f۳۲۶۳z0, r14, 0);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.aether_exit_node, r14), r14, 0);
                    r14.Z(122929944);
                    p۰۰۲a2.b bVarU = X.d.u();
                    bVarU.add(new Y1.g("", p۰۶۸u.k.l(R.string.aether_exit_node_none, r14)));
                    List list = (List) this.f۴۹۰۸m.getValue();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            C۰۲۹۰m1 r4 = (C۰۲۹۰m1) next;
                            if (!r4.b()) {
                                C۰۲۹۰m1 r5 = this.f۴۹۰۹n;
                                if (!p۰۴۵m2.j.a(r4.f۳۷۸۹a, r5 != null ? r5.f۳۷۸۹a : null)) {
                                    arrayList.add(next);
                                }
                            }
                        } else {
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                String str2 = ((C۰۲۹۰m1) it2.next()).f۳۷۹۱b;
                                bVarU.add(new Y1.g(str2, str2));
                            }
                            p۰۰۲a2.b bVarM = X.d.m(bVarU);
                            r14.r(false);
                            ArrayList arrayList2 = new ArrayList(Z1.p.W(bVarM));
                            ListIterator listIterator = bVarM.listIterator(0);
                            while (true) {
                                R.v vVar = (R.v) listIterator;
                                if (vVar.hasNext()) {
                                    arrayList2.add((String) ((Y1.g) vVar.next()).f۶۷۶۲i);
                                } else {
                                    ListIterator listIterator2 = bVarM.listIterator(0);
                                    int i3 = 0;
                                    while (true) {
                                        R.v vVar2 = (R.v) listIterator2;
                                        boolean zHasNext = vVar2.hasNext();
                                        r6 = this.f۴۹۰۵j;
                                        if (!zHasNext) {
                                            i3 = -1;
                                        } else if (!p۰۴۵m2.j.a(((Y1.g) vVar2.next()).f۶۷۶۱h, (String) r6.getValue())) {
                                            i3++;
                                        }
                                    }
                                    Integer numValueOf = i3 >= 0 ? Integer.valueOf(i3) : null;
                                    int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
                                    r14.Z(122946625);
                                    boolean zG2 = r14.g(r6) | r14.i(bVarM);
                                    Object objP2 = r14.P();
                                    Object obj5 = objP2;
                                    if (zG2 || objP2 == x3) {
                                        H h3 = new H(bVarM, r6, 0);
                                        r14.j0(h3);
                                        obj5 = h3;
                                    }
                                    r14.r(false);
                                    p۰۵۳o2.a.l(arrayList2, iIntValue2, (p۰۴۱l2.c) obj5, r14, 0);
                                    InterfaceC۰۱۸۲d0 r15 = this.f۴۹۰۶k;
                                    String str3 = (String) r15.getValue();
                                    r14.Z(122952280);
                                    boolean zG3 = r14.g(r15);
                                    Object objP3 = r14.P();
                                    Object obj6 = objP3;
                                    if (zG3 || objP3 == x3) {
                                        C۰۳۷۹l r7 = new C۰۳۷۹l(21, r15);
                                        r14.j0(r7);
                                        obj6 = r7;
                                    }
                                    r14.r(false);
                                    p۰۰۰a.a.v(str3, (p۰۴۱l2.c) obj6, p۰۶۸u.k.l(R.string.aether_command, r14), false, false, false, 2, r14, 1769472, 24);
                                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.aether_command_hint, r14), r14, 0);
                                }
                            }
                        }
                    }
                }
                break;
            default:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && r8.F()) {
                    r8.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-286861902, new I(this.f۴۹۰۴i, this.f۴۹۰۵j, this.f۴۹۰۶k, (InterfaceC۰۱۸۲d0) this.f۴۹۰۷l, (InterfaceC۰۱۸۲d0) this.f۴۹۰۸m, this.f۴۹۰۹n, 0), r8), r8, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
