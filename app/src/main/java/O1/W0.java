package O1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.youdidking.nightlineng.R;
import java.util.Iterator;
import java.util.Map;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class W0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۲۷۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۲۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۲۷۸j;

    public /* synthetic */ W0(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, int i3) {
        this.f۵۲۷۶h = i3;
        this.f۵۲۷۷i = r3;
        this.f۵۲۷۸j = r4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x0154  */
    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i3;
        int i4;
        N1.e eVar;
        switch (this.f۵۲۷۶h) {
            case 0:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    r3.Z(1034234014);
                    Iterator it = AbstractC۰۳۵۷f1.f۵۴۳۵a.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        T.n nVar = T.n.f۶۴۶۹b;
                        if (zHasNext) {
                            String str = (String) it.next();
                            EnumC۰۴۰۹s2 r5 = (EnumC۰۴۰۹s2) ((Map) this.f۵۲۷۷i.getValue()).get(str);
                            if (r5 == null) {
                                r5 = EnumC۰۴۰۹s2.f۵۸۵۱h;
                            }
                            EnumC۰۴۰۹s2 r27 = r5;
                            T.q qVarI = androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.c(nVar, 1.0f), 0.0f, 8, 1);
                            p۰۵۸r.T tA = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۷d, T.b.f۶۴۵۱r, r3, 54);
                            int i5 = r3.f۲۸۱۰P;
                            InterfaceC۰۲۰۶p0 r8 = r3.n();
                            T.q qVarD = T.a.d(r3, qVarI);
                            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                            C۰۷۸۰o r9 = C۰۷۷۵j.f۱۰۶۹۵b;
                            if (!(r3.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                                C۰۱۸۱d.J();
                                throw null;
                            }
                            r3.d0();
                            if (r3.f۲۸۰۹O) {
                                r3.m(r9);
                            } else {
                                r3.m0();
                            }
                            C۰۱۸۱d.V(r3, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                            C۰۱۸۱d.V(r3, r8, C۰۷۷۵j.f۱۰۶۹۷d);
                            C۰۷۷۴i r6 = C۰۷۷۵j.f۱۰۶۹۹f;
                            if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), Integer.valueOf(i5))) {
                                A.k.p(i5, r3, i5, r6);
                            }
                            C۰۱۸۱d.V(r3, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                            switch (str) {
                                case "storage":
                                    i3 = R.string.install_stage_storage;
                                    break;
                                case "account":
                                    i3 = R.string.install_stage_account;
                                    break;
                                case "package":
                                    i3 = R.string.install_stage_package;
                                    break;
                                case "worker":
                                    i3 = R.string.install_stage_worker;
                                    break;
                                case "publish":
                                    i3 = R.string.install_stage_publish;
                                    break;
                                case "security":
                                    i3 = R.string.install_stage_security;
                                    break;
                                default:
                                    i3 = R.string.install_stage_verify;
                                    break;
                            }
                            String strL = p۰۶۸u.k.l(i3, r3);
                            B0.J j3 = ((E.i2) r3.l(E.j2.f۱۵۳۵a)).f۱۵۲۳k;
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            C۰۲۰۷q r29 = r3;
                            E.h2.b(strL, new LayoutWeightElement(X.k.p(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j3, r29, 0, 0, 65532);
                            int iOrdinal = r27.ordinal();
                            if (iOrdinal == 0) {
                                i4 = R.string.install_stage_waiting;
                            } else if (iOrdinal == 1) {
                                i4 = R.string.install_stage_running;
                            } else if (iOrdinal == 2) {
                                i4 = R.string.install_stage_done;
                            } else {
                                if (iOrdinal != 3) {
                                    throw new B1.c();
                                }
                                i4 = R.string.install_stage_error;
                            }
                            String strL2 = p۰۶۸u.k.l(i4, r29);
                            int iOrdinal2 = r27.ordinal();
                            if (iOrdinal2 != 0) {
                                eVar = iOrdinal2 != 3 ? N1.e.f۴۶۳۲i : N1.e.f۴۶۳۳j;
                            } else {
                                eVar = N1.e.f۴۶۳۱h;
                            }
                            p۰۰۰a.a.c(strL2, eVar, r29, 0);
                            r29.r(true);
                            r3 = r29;
                        } else {
                            C۰۲۰۷q r7 = r3;
                            r7.r(false);
                            AbstractC۰۷۴۵e.a(r7, androidx.compose.foundation.layout.c.e(nVar, 6));
                            p۰۰۰a.a.z(((Number) this.f۵۲۷۸j.getValue()).intValue() / 100.0f, 0, r7, 0, 2);
                        }
                    }
                }
                return Y1.n.f۶۷۷۲a;
            default:
                C۰۲۰۷q r10 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r10.F()) {
                    r10.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1601853255, new W0(this.f۵۲۷۷i, this.f۵۲۷۸j, 0), r10), r10, 384, 3);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
