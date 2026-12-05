package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۶۴e;
import I1.C۰۲۹۱n;
import android.content.Context;
import java.util.Arrays;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۲۰w0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۹۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۵۹۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۴e f۵۹۷۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۵۹۷۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f۵۹۷۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۹۷۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۹۷۷n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۲۰w0(Context context, C۰۲۶۴e r3, String str, String str2, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, c2.d dVar) {
        super(2, dVar);
        this.f۵۹۷۲i = context;
        this.f۵۹۷۳j = r3;
        this.f۵۹۷۴k = str;
        this.f۵۹۷۵l = str2;
        this.f۵۹۷۶m = r5;
        this.f۵۹۷۷n = r6;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۴۲۰w0(this.f۵۹۷۲i, this.f۵۹۷۳j, this.f۵۹۷۴k, this.f۵۹۷۵l, this.f۵۹۷۶m, this.f۵۹۷۷n, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۴۲۰w0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objC;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۹۷۱h;
        C۰۲۶۴e r3 = this.f۵۹۷۳j;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۲۹۱n r5 = C۰۲۹۱n.f۳۸۳۸a;
            this.f۵۹۷۱h = 1;
            objC = r5.c(r3, this.f۵۹۷۲i, this);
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
        this.f۵۹۷۶m.setValue(null);
        if (!(objC instanceof Y1.i)) {
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            M1.w.d(String.format(this.f۵۹۷۴k, Arrays.copyOf(new Object[]{r3.f۳۶۹۰a}, 1)));
        } else {
            p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
            M1.w.c(this.f۵۹۷۵l);
        }
        InterfaceC۰۱۸۲d0 r6 = this.f۵۹۷۷n;
        r6.setValue(Integer.valueOf(((Number) r6.getValue()).intValue() + 1));
        return Y1.n.f۶۷۷۲a;
    }
}
