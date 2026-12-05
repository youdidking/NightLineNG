package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۶۴e;
import I1.C۰۲۹۱n;
import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۱۱t0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۸۶۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۵۸۶۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۴e f۵۸۶۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Uri f۵۸۶۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۶۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f۵۸۶۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۸۶۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۸۶۷o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۱۱t0(Context context, C۰۲۶۴e r3, Uri uri, String str, String str2, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, c2.d dVar) {
        super(2, dVar);
        this.f۵۸۶۱i = context;
        this.f۵۸۶۲j = r3;
        this.f۵۸۶۳k = uri;
        this.f۵۸۶۴l = str;
        this.f۵۸۶۵m = str2;
        this.f۵۸۶۶n = r6;
        this.f۵۸۶۷o = r7;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۴۱۱t0(this.f۵۸۶۱i, this.f۵۸۶۲j, this.f۵۸۶۳k, this.f۵۸۶۴l, this.f۵۸۶۵m, this.f۵۸۶۶n, this.f۵۸۶۷o, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۴۱۱t0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objE;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۸۶۰h;
        C۰۲۶۴e r3 = this.f۵۸۶۲j;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۲۹۱n r6 = C۰۲۹۱n.f۳۸۳۸a;
            this.f۵۸۶۰h = 1;
            objE = r6.e(this.f۵۸۶۱i, r3, this.f۵۸۶۳k, this);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            objE = ((Y1.j) obj).f۶۷۶۴h;
        }
        this.f۵۸۶۶n.setValue(null);
        if (!(objE instanceof Y1.i)) {
            p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
            M1.w.d(String.format(this.f۵۸۶۴l, Arrays.copyOf(new Object[]{r3.f۳۶۹۰a}, 1)));
        } else {
            p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
            M1.w.c(String.format(this.f۵۸۶۵m, Arrays.copyOf(new Object[]{r3.f۳۶۹۰a}, 1)));
        }
        InterfaceC۰۱۸۲d0 r7 = this.f۵۸۶۷o;
        r7.setValue(Integer.valueOf(((Number) r7.getValue()).intValue() + 1));
        return Y1.n.f۶۷۷۲a;
    }
}
