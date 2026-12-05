package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۶۴e;
import I1.C۰۲۹۱n;
import android.content.Context;
import android.net.Uri;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۸۴m0 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۶۳۸h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۴e f۵۶۳۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۶۴۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۶۴۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f۵۶۴۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f۵۶۴۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f۵۶۴۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۶۴۵o;

    public /* synthetic */ C۰۳۸۴m0(C۰۲۶۴e r3, B2.e eVar, InterfaceC۰۱۸۲d0 r4, Context context, String str, String str2, InterfaceC۰۱۸۲d0 r8) {
        this.f۵۶۳۹i = r3;
        this.f۵۶۴۱k = eVar;
        this.f۵۶۴۰j = r4;
        this.f۵۶۴۲l = context;
        this.f۵۶۴۳m = str;
        this.f۵۶۴۴n = str2;
        this.f۵۶۴۵o = r8;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۵۶۳۸h) {
            case 0:
                InterfaceC۰۱۸۲d0 r6 = this.f۵۶۴۰j;
                if (((String) r6.getValue()) == null) {
                    C۰۲۶۴e r3 = this.f۵۶۳۹i;
                    r6.setValue(r3.f۳۶۹۰a);
                    AbstractC۰۸۸۳z.r(this.f۵۶۴۱k, null, 0, new C۰۴۲۰w0(this.f۵۶۴۲l, r3, this.f۵۶۴۳m, this.f۵۶۴۴n, r6, this.f۵۶۴۵o, null), 3);
                }
                break;
            default:
                final InterfaceC۰۱۸۲d0 r4 = this.f۵۶۴۰j;
                if (((String) r4.getValue()) == null) {
                    final InterfaceC۰۱۸۲d0 r8 = this.f۵۶۴۵o;
                    final B2.e eVar = (B2.e) this.f۵۶۴۱k;
                    final C۰۲۶۴e r5 = this.f۵۶۳۹i;
                    final Context context = this.f۵۶۴۲l;
                    final String str = this.f۵۶۴۳m;
                    final String str2 = this.f۵۶۴۴n;
                    p۰۴۱l2.c cVar = new p۰۴۱l2.c() { // from class: O1.h0
                        @Override // p۰۴۱l2.c
                        public final Object i(Object obj) {
                            Uri uri = (Uri) obj;
                            if (uri != null) {
                                C۰۲۶۴e r7 = r5;
                                String str3 = r7.f۳۶۹۰a;
                                InterfaceC۰۱۸۲d0 r9 = r4;
                                r9.setValue(str3);
                                AbstractC۰۸۸۳z.r(eVar, null, 0, new C۰۴۱۱t0(context, r7, uri, str, str2, r9, r8, null), 3);
                            }
                            return Y1.n.f۶۷۷۲a;
                        }
                    };
                    C۰۲۹۱n.f۳۸۴۲e = cVar;
                    p۰۴۱l2.a aVar = C۰۲۹۱n.f۳۸۴۱d;
                    if (aVar == null) {
                        C۰۲۹۱n.f۳۸۴۲e = null;
                        cVar.i(null);
                    } else {
                        aVar.invoke();
                    }
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ C۰۳۸۴m0(C۰۲۶۴e r3, InterfaceC۰۱۸۲d0 r4, B2.e eVar, Context context, String str, String str2, InterfaceC۰۱۸۲d0 r8) {
        this.f۵۶۳۹i = r3;
        this.f۵۶۴۰j = r4;
        this.f۵۶۴۱k = eVar;
        this.f۵۶۴۲l = context;
        this.f۵۶۴۳m = str;
        this.f۵۶۴۴n = str2;
        this.f۵۶۴۵o = r8;
    }
}
