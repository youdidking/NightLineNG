package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۶۴e;
import android.content.Context;
import java.util.Arrays;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۱۷v0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۹۱۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۹۱۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۴e f۵۹۱۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f۵۹۱۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۹۲۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۹۲۱m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۱۷v0(String str, C۰۲۶۴e r3, Context context, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, c2.d dVar) {
        super(2, dVar);
        this.f۵۹۱۷i = str;
        this.f۵۹۱۸j = r3;
        this.f۵۹۱۹k = context;
        this.f۵۹۲۰l = r4;
        this.f۵۹۲۱m = r5;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۴۱۷v0(this.f۵۹۱۷i, this.f۵۹۱۸j, this.f۵۹۱۹k, this.f۵۹۲۰l, this.f۵۹۲۱m, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۴۱۷v0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۹۱۶h;
        C۰۲۶۴e r3 = this.f۵۹۱۸j;
        if (i3 == 0) {
            Y0.d.T(obj);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            C۰۴۱۴u0 r4 = new C۰۴۱۴u0(r3, this.f۵۹۱۹k, null);
            this.f۵۹۱۶h = 1;
            if (AbstractC۰۸۸۳z.z(cVar, r4, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        this.f۵۹۲۰l.setValue(null);
        p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
        M1.w.b(String.format(this.f۵۹۱۷i, Arrays.copyOf(new Object[]{r3.f۳۶۹۰a}, 1)));
        InterfaceC۰۱۸۲d0 r7 = this.f۵۹۲۱m;
        r7.setValue(Integer.valueOf(((Number) r7.getValue()).intValue() + 1));
        return Y1.n.f۶۷۷۲a;
    }
}
