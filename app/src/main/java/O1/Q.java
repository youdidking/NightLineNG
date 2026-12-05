package O1;

import H.C۰۱۹۲i0;
import H.InterfaceC۰۱۸۲d0;
import J1.EnumC۰۳۳۳i;
import android.content.Context;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۰۹۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۵۰۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ EnumC۰۳۳۳i f۵۰۹۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f۵۰۹۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۰۹۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ R.r f۵۰۹۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۹۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C۰۱۹۲i0 f۵۱۰۰o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Context context, EnumC۰۳۳۳i r3, List list, InterfaceC۰۸۸۲y r4, R.r rVar, InterfaceC۰۱۸۲d0 r6, C۰۱۹۲i0 r7, c2.d dVar) {
        super(2, dVar);
        this.f۵۰۹۴i = context;
        this.f۵۰۹۵j = r3;
        this.f۵۰۹۶k = list;
        this.f۵۰۹۷l = r4;
        this.f۵۰۹۸m = rVar;
        this.f۵۰۹۹n = r6;
        this.f۵۱۰۰o = r7;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new Q(this.f۵۰۹۴i, this.f۵۰۹۵j, this.f۵۰۹۶k, this.f۵۰۹۷l, this.f۵۰۹۸m, this.f۵۰۹۹n, this.f۵۱۰۰o, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۰۹۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            P p3 = new P(this.f۵۰۹۴i, this.f۵۰۹۵j, this.f۵۰۹۶k, this.f۵۰۹۷l, this.f۵۰۹۸m, null);
            this.f۵۰۹۳h = 1;
            obj = AbstractC۰۸۸۳z.z(cVar, p3, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f۵۰۹۹n.setValue(Boolean.FALSE);
        C۰۱۹۲i0 r3 = this.f۵۱۰۰o;
        r3.i(r3.h() + 1);
        Context context = this.f۵۰۹۴i;
        if (zBooleanValue) {
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            String string = context.getString(R.string.aether_register_done);
            p۰۴۵m2.j.e(string, "getString(...)");
            M1.w.d(string);
        } else {
            p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
            String string2 = context.getString(R.string.aether_register_failed);
            p۰۴۵m2.j.e(string2, "getString(...)");
            M1.w.c(string2);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
