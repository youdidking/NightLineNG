package I;

import B.C۰۰۱۸o;
import H.C۰۱۷۹c;
import H.C۰۲۱۴u;
import H.C۰۲۱۵u0;
import H.D0;
import H.InterfaceC۰۱۸۳e;
import H.J0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q extends G {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f۳۳۸۳e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q f۳۳۸۵g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f۳۳۸۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f۳۳۸۲d = new q(1, 2, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f۳۳۸۴f = new q(1, 2, 2);

    static {
        int i3 = 1;
        f۳۳۸۳e = new q(i3, i3, 1);
        int i4 = 1;
        f۳۳۸۵g = new q(i4, i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i3, int i4, int i5) {
        super(i3, i4);
        this.f۳۳۸۶c = i5;
    }

    @Override // I.G
    public final void a(C۰۰۱۸o r5, InterfaceC۰۱۸۳e r6, J0 j3, C۰۲۱۴u r8) {
        int iC;
        int iO;
        switch (this.f۳۳۸۶c) {
            case 0:
                Object objInvoke = ((p۰۴۱l2.a) r5.e(0)).invoke();
                C۰۱۷۹c r3 = (C۰۱۷۹c) r5.e(1);
                int iD = r5.d(0);
                p۰۴۵m2.j.d(r6, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                r3.getClass();
                j3.P(j3.c(r3), objInvoke);
                r6.d(iD, objInvoke);
                r6.b(objInvoke);
                break;
            case 1:
                C۰۱۷۹c r4 = (C۰۱۷۹c) r5.e(0);
                int iD2 = r5.d(0);
                r6.c();
                r4.getClass();
                r6.a(iD2, j3.y(j3.c(r4)));
                break;
            case 2:
                Object objE = r5.e(0);
                C۰۱۷۹c r7 = (C۰۱۷۹c) r5.e(1);
                int iD3 = r5.d(0);
                if (objE instanceof D0) {
                    ((ArrayList) r8.f۲۸۵۳c).add(((D0) objE).f۲۵۸۶a);
                }
                int iC2 = j3.c(r7);
                int iG = j3.g(j3.H(iC2, iD3));
                Object[] objArr = j3.f۲۶۳۸c;
                Object obj = objArr[iG];
                objArr[iG] = objE;
                if (obj instanceof D0) {
                    int iO2 = j3.o() - j3.H(iC2, iD3);
                    D0 d3 = (D0) obj;
                    C۰۱۷۹c r9 = d3.f۲۵۸۷b;
                    if (r9 == null || !r9.a()) {
                        iC = -1;
                        iO = -1;
                    } else {
                        iC = j3.c(r9);
                        iO = j3.o() - j3.f(j3.f۲۶۳۷b, j3.p(j3.q(iC) + iC));
                    }
                    r8.h(d3.f۲۵۸۶a, iO2, iC, iO);
                } else if (obj instanceof C۰۲۱۵u0) {
                    ((C۰۲۱۵u0) obj).d();
                }
                break;
            default:
                Object objE2 = r5.e(0);
                int iD4 = r5.d(0);
                if (objE2 instanceof D0) {
                    ((ArrayList) r8.f۲۸۵۳c).add(((D0) objE2).f۲۵۸۶a);
                }
                int iG2 = j3.g(j3.H(j3.f۲۶۵۴s, iD4));
                Object[] objArr2 = j3.f۲۶۳۸c;
                Object obj2 = objArr2[iG2];
                objArr2[iG2] = objE2;
                if (obj2 instanceof D0) {
                    r8.h(((D0) obj2).f۲۵۸۶a, j3.o() - j3.H(j3.f۲۶۵۴s, iD4), -1, -1);
                } else if (obj2 instanceof C۰۲۱۵u0) {
                    ((C۰۲۱۵u0) obj2).d();
                }
                break;
        }
    }

    @Override // I.G
    public final String b(int i3) {
        switch (this.f۳۳۸۶c) {
            case 0:
                return p۰۰۰a.a.T(i3, 0) ? "insertIndex" : super.b(i3);
            case 1:
                return p۰۰۰a.a.T(i3, 0) ? "insertIndex" : super.b(i3);
            case 2:
                return p۰۰۰a.a.T(i3, 0) ? "groupSlotIndex" : super.b(i3);
            default:
                return p۰۰۰a.a.T(i3, 0) ? "groupSlotIndex" : super.b(i3);
        }
    }

    @Override // I.G
    public final String c(int i3) {
        switch (this.f۳۳۸۶c) {
            case 0:
                if (p۰۳۶k0.c.X(i3, 0)) {
                    return "factory";
                }
                return p۰۳۶k0.c.X(i3, 1) ? "groupAnchor" : super.c(i3);
            case 1:
                return p۰۳۶k0.c.X(i3, 0) ? "groupAnchor" : super.c(i3);
            case 2:
                if (p۰۳۶k0.c.X(i3, 0)) {
                    return "value";
                }
                return p۰۳۶k0.c.X(i3, 1) ? "anchor" : super.c(i3);
            default:
                return p۰۳۶k0.c.X(i3, 0) ? "value" : super.c(i3);
        }
    }
}
