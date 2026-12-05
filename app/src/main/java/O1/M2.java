package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۳۱۳u1;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class M2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۰۰۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۰۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۰۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۰۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۰۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۱۰n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2(String str, InterfaceC۰۱۸۲d0 r3, String str2, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, c2.d dVar) {
        super(2, dVar);
        this.f۵۰۰۵i = str;
        this.f۵۰۰۶j = r3;
        this.f۵۰۰۷k = str2;
        this.f۵۰۰۸l = r4;
        this.f۵۰۰۹m = r5;
        this.f۵۰۱۰n = r6;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new M2(this.f۵۰۰۵i, this.f۵۰۰۶j, this.f۵۰۰۷k, this.f۵۰۰۸l, this.f۵۰۰۹m, this.f۵۰۱۰n, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objJ;
        Object objD;
        Throwable thA;
        InterfaceC۰۱۸۲d0 r3;
        Object objL;
        Throwable thA2;
        InterfaceC۰۱۸۲d0 r4;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۰۰۴h;
        String str = this.f۵۰۰۷k;
        String str2 = this.f۵۰۰۵i;
        if (i3 != 0) {
            if (i3 == 1) {
                Y0.d.T(obj);
                objJ = ((Y1.j) obj).f۶۷۶۴h;
            } else if (i3 == 2) {
                Y0.d.T(obj);
                objD = ((Y1.j) obj).f۶۷۶۴h;
                thA = Y1.j.a(objD);
                r3 = this.f۵۰۰۸l;
                if (thA == null) {
                    List list = S2.f۵۱۸۵a;
                    r3.setValue((String) objD);
                } else {
                    List list2 = S2.f۵۱۸۵a;
                    r3.setValue(str);
                }
                I1.X0 x3 = I1.X0.f۳۶۳۵a;
                this.f۵۰۰۴h = 3;
                objL = x3.l(262144, str2, this);
                if (objL == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
                objL = ((Y1.j) obj).f۶۷۶۴h;
            }
            thA2 = Y1.j.a(objL);
            r4 = this.f۵۰۰۹m;
            if (thA2 == null) {
                r4.setValue(S2.e((C۰۳۱۳u1) objL));
            } else {
                List list3 = S2.f۵۱۸۵a;
                r4.setValue(str);
            }
            this.f۵۰۱۰n.setValue(Boolean.FALSE);
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        I1.X0 x4 = I1.X0.f۳۶۳۵a;
        this.f۵۰۰۴h = 1;
        objJ = x4.j(str2, this);
        if (objJ == aVar) {
            return aVar;
        }
        Throwable thA3 = Y1.j.a(objJ);
        InterfaceC۰۱۸۲d0 r5 = this.f۵۰۰۶j;
        if (thA3 == null) {
            Y1.g gVar = (Y1.g) objJ;
            String str3 = ((Number) gVar.f۶۷۶۱h).intValue() + " · " + ((Number) gVar.f۶۷۶۲i).longValue() + " ms";
            List list4 = S2.f۵۱۸۵a;
            r5.setValue(str3);
        } else {
            List list5 = S2.f۵۱۸۵a;
            r5.setValue(str);
        }
        I1.X0 x5 = I1.X0.f۳۶۳۵a;
        this.f۵۰۰۴h = 2;
        objD = x5.d(str2, this);
        if (objD == aVar) {
            return aVar;
        }
        thA = Y1.j.a(objD);
        r3 = this.f۵۰۰۸l;
        if (thA == null) {
            List list6 = S2.f۵۱۸۵a;
            r3.setValue((String) objD);
        } else {
            List list7 = S2.f۵۱۸۵a;
            r3.setValue(str);
        }
        I1.X0 x6 = I1.X0.f۳۶۳۵a;
        this.f۵۰۰۴h = 3;
        objL = x6.l(262144, str2, this);
        if (objL == aVar) {
            return aVar;
        }
        thA2 = Y1.j.a(objL);
        r4 = this.f۵۰۰۹m;
        if (thA2 == null) {
            r4.setValue(S2.e((C۰۳۱۳u1) objL));
        } else {
            List list8 = S2.f۵۱۸۵a;
            r4.setValue(str);
        }
        this.f۵۰۱۰n.setValue(Boolean.FALSE);
        return Y1.n.f۶۷۷۲a;
    }
}
