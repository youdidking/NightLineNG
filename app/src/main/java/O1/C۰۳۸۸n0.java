package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۶۴e;
import I1.C۰۲۹۰m1;
import android.content.Context;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۸۸n0 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۷۱۴h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۷۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۷۱۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۷۱۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۵۷۱۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۵۷۱۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۵۷۲۰n;

    public /* synthetic */ C۰۳۸۸n0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, Context context, p۰۴۱l2.a aVar) {
        this.f۵۷۱۵i = eVar;
        this.f۵۷۱۶j = r3;
        this.f۵۷۱۷k = r4;
        this.f۵۷۱۹m = r5;
        this.f۵۷۱۸l = context;
        this.f۵۷۲۰n = aVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Object objS;
        switch (this.f۵۷۱۴h) {
            case 0:
                InterfaceC۰۱۸۲d0 r7 = this.f۵۷۱۶j;
                if (((String) r7.getValue()) == null) {
                    C۰۲۶۴e r5 = (C۰۲۶۴e) this.f۵۷۱۹m;
                    r7.setValue(r5.f۳۶۹۰a);
                    AbstractC۰۸۸۳z.r(this.f۵۷۱۵i, null, 0, new C۰۴۱۷v0((String) this.f۵۷۲۰n, r5, (Context) this.f۵۷۱۸l, r7, this.f۵۷۱۷k, null), 3);
                }
                break;
            case 1:
                List list = AbstractC۰۳۵۷f1.f۵۴۳۵a;
                this.f۵۷۱۶j.setValue(Boolean.FALSE);
                L1.e eVar = (L1.e) this.f۵۷۱۷k.getValue();
                if (eVar != null) {
                    InterfaceC۰۱۸۲d0 r8 = (InterfaceC۰۱۸۲d0) this.f۵۷۱۹m;
                    if (!((Boolean) r8.getValue()).booleanValue()) {
                        r8.setValue(Boolean.TRUE);
                        AbstractC۰۸۸۳z.r(this.f۵۷۱۵i, null, 0, new C۰۳۴۱b1(eVar, (Context) this.f۵۷۱۸l, (p۰۴۱l2.a) this.f۵۷۲۰n, r8, null), 3);
                    }
                }
                break;
            case 2:
                InterfaceC۰۱۸۲d0 r9 = this.f۵۷۱۶j;
                if (!((Boolean) r9.getValue()).booleanValue()) {
                    r9.setValue(Boolean.TRUE);
                    InterfaceC۰۱۸۲d0 r10 = this.f۵۷۱۷k;
                    AbstractC۰۸۸۳z.r(this.f۵۷۱۵i, null, 0, new w2((String) this.f۵۷۲۰n, (String) this.f۵۷۱۹m, (InterfaceC۰۱۸۲d0) ((H.Y0) this.f۵۷۱۸l), r10, r9, null), 3);
                }
                break;
            default:
                List list2 = S2.f۵۱۸۵a;
                String str = (String) this.f۵۷۱۶j.getValue();
                this.f۵۷۱۷k.setValue(Boolean.FALSE);
                p۰۴۵m2.j.f(str, "text");
                try {
                    objS = Boolean.valueOf(p۰۴۵m2.j.a(new JSONObject(p۰۷۱u2.g.d0(str).toString()).optString("format"), "nightlineng-backup"));
                } catch (Throwable th) {
                    objS = Y0.d.s(th);
                }
                Object obj = Boolean.FALSE;
                if (objS instanceof Y1.i) {
                    objS = obj;
                }
                boolean zBooleanValue = ((Boolean) objS).booleanValue();
                String str2 = (String) this.f۵۷۲۰n;
                if (zBooleanValue) {
                    AbstractC۰۸۸۳z.r(this.f۵۷۱۵i, null, 0, new G2(str, (String) this.f۵۷۱۸l, str2, null), 3);
                } else {
                    List<C۰۲۹۰m1> listT0 = p۰۳۶k0.c.t0(str);
                    if (listT0.isEmpty()) {
                        M1.w.c(str2);
                    } else {
                        for (C۰۲۹۰m1 r3 : listT0) {
                            p۰۴۱l2.c cVar = I1.E.f۳۴۳۵a;
                            I1.E.a(r3);
                        }
                        p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
                        M1.w.d(String.format((String) this.f۵۷۱۹m, Arrays.copyOf(new Object[]{Integer.valueOf(listT0.size())}, 1)));
                    }
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ C۰۳۸۸n0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, String str, String str2, String str3) {
        this.f۵۷۱۵i = eVar;
        this.f۵۷۲۰n = str;
        this.f۵۷۱۹m = str2;
        this.f۵۷۱۶j = r3;
        this.f۵۷۱۷k = r4;
        this.f۵۷۱۸l = str3;
    }

    public /* synthetic */ C۰۳۸۸n0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, String str, String str2, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7) {
        this.f۵۷۱۵i = eVar;
        this.f۵۷۱۶j = r3;
        this.f۵۷۲۰n = str;
        this.f۵۷۱۹m = str2;
        this.f۵۷۱۸l = r6;
        this.f۵۷۱۷k = r7;
    }

    public /* synthetic */ C۰۳۸۸n0(C۰۲۶۴e r3, B2.e eVar, InterfaceC۰۱۸۲d0 r4, String str, Context context, InterfaceC۰۱۸۲d0 r7) {
        this.f۵۷۱۹m = r3;
        this.f۵۷۱۵i = eVar;
        this.f۵۷۱۶j = r4;
        this.f۵۷۲۰n = str;
        this.f۵۷۱۸l = context;
        this.f۵۷۱۷k = r7;
    }
}
