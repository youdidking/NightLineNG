package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.Arrays;
import java.util.Set;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class U1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۲۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H1.z f۵۲۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۲۳۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۵۲۳۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f۵۲۳۶l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U1(H1.z zVar, InterfaceC۰۱۸۲d0 r3, String str, String str2, c2.d dVar) {
        super(2, dVar);
        this.f۵۲۳۳i = zVar;
        this.f۵۲۳۴j = r3;
        this.f۵۲۳۵k = str;
        this.f۵۲۳۶l = str2;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new U1(this.f۵۲۳۳i, this.f۵۲۳۴j, this.f۵۲۳۵k, this.f۵۲۳۶l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۲۳۲h;
        H1.z zVar = this.f۵۲۳۳i;
        if (i3 == 0) {
            Y0.d.T(obj);
            I1.x1 x1Var = I1.x1.f۳۹۷۰a;
            this.f۵۲۳۲h = 1;
            objD = x1Var.d(zVar, this);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            objD = ((Y1.j) obj).f۶۷۶۴h;
        }
        InterfaceC۰۱۸۲d0 r3 = this.f۵۲۳۴j;
        r3.setValue(Z1.H.V((Set) r3.getValue(), zVar.f۳۳۰۳a));
        Throwable thA = Y1.j.a(objD);
        if (thA == null) {
            int iIntValue = ((Number) objD).intValue();
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            M1.w.d(String.format(this.f۵۲۳۵k, Arrays.copyOf(new Object[]{zVar.f۳۳۰۴b, new Integer(iIntValue)}, 2)));
        } else {
            p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
            String message = thA.getMessage();
            if (message == null) {
                message = "";
            }
            M1.w.c(String.format(this.f۵۲۳۶l, Arrays.copyOf(new Object[]{message}, 1)));
        }
        return Y1.n.f۶۷۷۲a;
    }
}
