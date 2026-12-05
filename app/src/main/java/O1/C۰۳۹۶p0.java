package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۳۲۳z;
import android.content.Context;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۹۶p0 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۷۹۴h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۷۹۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۷۹۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۷۹۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۵۷۹۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۵۷۹۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۵۸۰۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f۵۸۰۱o;

    public /* synthetic */ C۰۳۹۶p0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, InterfaceC۰۱۸۲d0 r8) {
        this.f۵۷۹۵i = eVar;
        this.f۵۷۹۶j = r3;
        this.f۵۷۹۷k = r4;
        this.f۵۷۹۸l = r5;
        this.f۵۷۹۹m = r6;
        this.f۵۸۰۰n = r7;
        this.f۵۸۰۱o = r8;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        InterfaceC۰۸۸۲y r3 = this.f۵۷۹۵i;
        Object obj = this.f۵۸۰۱o;
        Object obj2 = this.f۵۸۰۰n;
        Object obj3 = this.f۵۷۹۹m;
        Object obj4 = this.f۵۷۹۸l;
        switch (this.f۵۷۹۴h) {
            case 0:
                InterfaceC۰۱۸۲d0 r10 = this.f۵۷۹۶j;
                if (!((Boolean) r10.getValue()).booleanValue()) {
                    r10.setValue(Boolean.TRUE);
                    AbstractC۰۸۸۳z.r(r3, null, 0, new C۰۴۰۳r0((String) obj4, (String) obj3, (String) obj2, (String) obj, this.f۵۷۹۷k, r10, null), 3);
                }
                break;
            case 1:
                InterfaceC۰۱۸۲d0 r11 = this.f۵۷۹۶j;
                if (!((Boolean) r11.getValue()).booleanValue()) {
                    r11.setValue(Boolean.TRUE);
                    InterfaceC۰۱۸۲d0 r15 = this.f۵۷۹۷k;
                    r15.setValue(null);
                    InterfaceC۰۱۸۲d0 r6 = (InterfaceC۰۱۸۲d0) obj;
                    r6.setValue(null);
                    AbstractC۰۸۸۳z.r(r3, null, 0, new K0((String) obj4, (String) obj3, r15, (String) obj2, r6, r11, null), 3);
                }
                break;
            case 2:
                InterfaceC۰۱۸۲d0 r12 = this.f۵۷۹۶j;
                if (!((Boolean) r12.getValue()).booleanValue()) {
                    r12.setValue(Boolean.TRUE);
                    AbstractC۰۸۸۳z.r(r3, null, 0, new C۰۳۷۴j2((Context) obj, (String) obj4, (String) obj3, (String) obj2, this.f۵۷۹۷k, r12, null), 3);
                }
                break;
            case 3:
                List list = S2.f۵۱۸۵a;
                String str = (String) this.f۵۷۹۶j.getValue();
                InterfaceC۰۱۸۲d0 r13 = this.f۵۷۹۷k;
                if (!((Boolean) r13.getValue()).booleanValue() && str != null) {
                    r13.setValue(Boolean.TRUE);
                    AbstractC۰۸۸۳z.r(r3, null, 0, new M2(str, (InterfaceC۰۱۸۲d0) obj3, (String) obj4, (InterfaceC۰۱۸۲d0) obj2, (InterfaceC۰۱۸۲d0) obj, r13, null), 3);
                }
                break;
            default:
                List list2 = S2.f۵۱۸۵a;
                InterfaceC۰۱۸۲d0 r14 = this.f۵۷۹۶j;
                if (!((Boolean) r14.getValue()).booleanValue()) {
                    r14.setValue(Boolean.TRUE);
                    Boolean bool = Boolean.FALSE;
                    InterfaceC۰۱۸۲d0 r16 = this.f۵۷۹۷k;
                    r16.setValue(bool);
                    ((InterfaceC۰۱۸۲d0) obj3).setValue(Boolean.valueOf(((I1.D) ((H.Y0) obj4).getValue()) instanceof C۰۳۲۳z));
                    AbstractC۰۸۸۳z.r(r3, null, 0, new O2((InterfaceC۰۱۸۲d0) obj2, r14, (InterfaceC۰۱۸۲d0) obj, r16, null), 3);
                }
                break;
        }
        return nVar;
    }

    public /* synthetic */ C۰۳۹۶p0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, String str, InterfaceC۰۱۸۲d0 r7, InterfaceC۰۱۸۲d0 r8) {
        this.f۵۷۹۵i = eVar;
        this.f۵۷۹۶j = r3;
        this.f۵۷۹۷k = r4;
        this.f۵۷۹۹m = r5;
        this.f۵۷۹۸l = str;
        this.f۵۸۰۰n = r7;
        this.f۵۸۰۱o = r8;
    }

    public /* synthetic */ C۰۳۹۶p0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, String str, String str2, String str3) {
        this.f۵۷۹۵i = eVar;
        this.f۵۷۹۶j = r3;
        this.f۵۷۹۷k = r4;
        this.f۵۸۰۱o = r5;
        this.f۵۷۹۸l = str;
        this.f۵۷۹۹m = str2;
        this.f۵۸۰۰n = str3;
    }

    public /* synthetic */ C۰۳۹۶p0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, Context context, String str, String str2, String str3, InterfaceC۰۱۸۲d0 r8) {
        this.f۵۷۹۵i = eVar;
        this.f۵۷۹۶j = r3;
        this.f۵۸۰۱o = context;
        this.f۵۷۹۸l = str;
        this.f۵۷۹۹m = str2;
        this.f۵۸۰۰n = str3;
        this.f۵۷۹۷k = r8;
    }

    public /* synthetic */ C۰۳۹۶p0(B2.e eVar, InterfaceC۰۱۸۲d0 r3, String str, String str2, String str3, String str4, InterfaceC۰۱۸۲d0 r8) {
        this.f۵۷۹۵i = eVar;
        this.f۵۷۹۶j = r3;
        this.f۵۷۹۸l = str;
        this.f۵۷۹۹m = str2;
        this.f۵۸۰۰n = str3;
        this.f۵۸۰۱o = str4;
        this.f۵۷۹۷k = r8;
    }
}
