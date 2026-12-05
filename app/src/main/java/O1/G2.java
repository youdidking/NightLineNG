package O1;

import java.util.Arrays;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class G2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۴۸۸۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۴۸۸۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۴۸۹۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۴۸۹۱k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G2(String str, String str2, String str3, c2.d dVar) {
        super(2, dVar);
        this.f۴۸۸۹i = str;
        this.f۴۸۹۰j = str2;
        this.f۴۸۹۱k = str3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new G2(this.f۴۸۸۹i, this.f۴۸۹۰j, this.f۴۸۹۱k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((G2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۸۸۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            H1.t tVar = H1.t.f۳۲۸۵a;
            this.f۴۸۸۸h = 1;
            objB = tVar.b(this.f۴۸۸۹i, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            objB = ((Y1.j) obj).f۶۷۶۴h;
        }
        if (Y1.j.a(objB) == null) {
            Y1.g gVar = (Y1.g) objB;
            int iIntValue = ((Number) gVar.f۶۷۶۱h).intValue();
            int iIntValue2 = ((Number) gVar.f۶۷۶۲i).intValue();
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            M1.w.d(String.format(this.f۴۸۹۰j, Arrays.copyOf(new Object[]{new Integer(iIntValue), new Integer(iIntValue2)}, 2)));
        } else {
            p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
            M1.w.c(this.f۴۸۹۱k);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
