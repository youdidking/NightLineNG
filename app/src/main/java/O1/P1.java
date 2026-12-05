package O1;

import B0.C۰۰۳۴f;
import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import p۰۶۵t0.C۰۸۲۲h;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P1 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۰۷۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۷۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۸۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۸۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۸۲l;

    public /* synthetic */ P1(B2.e eVar, String str, InterfaceC۰۱۸۲d0 r4, Context context) {
        this.f۵۰۷۸h = 4;
        this.f۵۰۸۲l = eVar;
        this.f۵۰۷۹i = str;
        this.f۵۰۸۱k = r4;
        this.f۵۰۸۰j = context;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۵۰۷۸h) {
            case 0:
                p۰۳۶k0.c.q((InterfaceC۰۱۸۲d0) this.f۵۰۸۰j, false);
                C۰۰۳۴f r3 = ((C۰۸۲۲h) ((InterfaceC۰۸۱۹f0) this.f۵۰۸۲l)).a();
                String str = r3 != null ? r3.f۴۶۳a : null;
                if (str == null) {
                    str = "";
                }
                p۰۳۶k0.c.x((String) this.f۵۰۸۱k, str, (String) this.f۵۰۷۹i);
                break;
            case 1:
                String str2 = (String) ((InterfaceC۰۱۸۲d0) this.f۵۰۸۰j).getValue();
                ((InterfaceC۰۱۸۲d0) this.f۵۰۸۲l).setValue(Boolean.FALSE);
                p۰۳۶k0.c.x((String) this.f۵۰۸۱k, str2, (String) this.f۵۰۷۹i);
                break;
            case 2:
                boolean z3 = ((H1.o) ((H.Y0) this.f۵۰۷۹i).getValue()).f۳۲۱۸c0;
                H1.z zVar = (H1.z) this.f۵۰۸۲l;
                if (z3) {
                    ((InterfaceC۰۱۸۲d0) this.f۵۰۸۰j).setValue(zVar);
                } else {
                    AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) this.f۵۰۸۱k, null, 0, new A2(zVar, null), 3);
                }
                break;
            case 3:
                ((InterfaceC۰۱۸۲d0) this.f۵۰۸۰j).setValue("");
                ((InterfaceC۰۱۸۲d0) this.f۵۰۸۲l).setValue("");
                ((InterfaceC۰۱۸۲d0) this.f۵۰۷۹i).setValue(null);
                ((InterfaceC۰۱۸۲d0) this.f۵۰۸۱k).setValue(Boolean.TRUE);
                break;
            default:
                AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) this.f۵۰۸۲l, null, 0, new E2((String) this.f۵۰۷۹i, (InterfaceC۰۱۸۲d0) ((H.Y0) this.f۵۰۸۱k), (Context) this.f۵۰۸۰j, null), 3);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ P1(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6) {
        this.f۵۰۷۸h = 3;
        this.f۵۰۸۰j = r3;
        this.f۵۰۸۲l = r4;
        this.f۵۰۷۹i = r5;
        this.f۵۰۸۱k = r6;
    }

    public /* synthetic */ P1(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, String str, String str2) {
        this.f۵۰۷۸h = 1;
        this.f۵۰۷۹i = str;
        this.f۵۰۸۰j = r3;
        this.f۵۰۸۲l = r4;
        this.f۵۰۸۱k = str2;
    }

    public /* synthetic */ P1(Object obj, Object obj2, InterfaceC۰۱۸۲d0 r3, Object obj3, int i3) {
        this.f۵۰۷۸h = i3;
        this.f۵۰۸۲l = obj;
        this.f۵۰۷۹i = obj2;
        this.f۵۰۸۰j = r3;
        this.f۵۰۸۱k = obj3;
    }
}
