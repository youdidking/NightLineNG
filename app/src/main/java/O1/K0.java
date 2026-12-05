package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۶۵e0;
import I1.C۰۲۶۶e1;
import I1.C۰۳۱۱u;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۴۹۵۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۵۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۵۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۵۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۵۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۵۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۶۰n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(String str, String str2, InterfaceC۰۱۸۲d0 r3, String str3, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, c2.d dVar) {
        super(2, dVar);
        this.f۴۹۵۵i = str;
        this.f۴۹۵۶j = str2;
        this.f۴۹۵۷k = r3;
        this.f۴۹۵۸l = str3;
        this.f۴۹۵۹m = r5;
        this.f۴۹۶۰n = r6;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new K0(this.f۴۹۵۵i, this.f۴۹۵۶j, this.f۴۹۵۷k, this.f۴۹۵۸l, this.f۴۹۵۹m, this.f۴۹۶۰n, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objC;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۹۵۴h;
        String str = "";
        InterfaceC۰۱۸۲d0 r4 = this.f۴۹۵۹m;
        String str2 = this.f۴۹۵۵i;
        InterfaceC۰۱۸۲d0 r6 = this.f۴۹۶۰n;
        try {
            try {
                try {
                    if (i3 == 0) {
                        Y0.d.T(obj);
                        C۰۳۱۱u r12 = C۰۳۱۱u.f۳۹۴۳p;
                        C۰۲۶۵e0 r3 = H1.m.a().f۳۲۱۶b0;
                        this.f۴۹۵۴h = 1;
                        objC = r12.c(r3, this);
                        if (objC == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Y0.d.T(obj);
                        objC = ((Y1.j) obj).f۶۷۶۴h;
                    }
                    String str3 = this.f۴۹۵۶j;
                    InterfaceC۰۱۸۲d0 r5 = this.f۴۹۵۷k;
                    String str4 = this.f۴۹۵۸l;
                    Throwable thA = Y1.j.a(objC);
                    if (thA == null) {
                        List list = (List) objC;
                        r5.setValue(new Integer(list.size()));
                        p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
                        M1.w.d(String.format(str3, Arrays.copyOf(new Object[]{new Integer(list.size())}, 1)));
                    } else {
                        if (!(thA instanceof C۰۲۶۶e1)) {
                            String message = thA.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            str4 = String.format(str2, Arrays.copyOf(new Object[]{message}, 1));
                        }
                        r4.setValue(str4);
                    }
                } catch (Throwable th) {
                    I1.L.f۳۵۲۶a.b("MASQUE", "Generation failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                    if (!(th instanceof Exception)) {
                        I1.C1.p0(th);
                    }
                    String message2 = th.getMessage();
                    if (message2 != null) {
                        str = message2;
                    }
                    r4.setValue(String.format(str2, Arrays.copyOf(new Object[]{str}, 1)));
                }
                r6.setValue(Boolean.FALSE);
                return Y1.n.f۶۷۷۲a;
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Throwable th2) {
            r6.setValue(Boolean.FALSE);
            throw th2;
        }
    }
}
