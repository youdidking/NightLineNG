package M1;

import H1.y;
import I1.A;
import I1.AbstractC۰۳۲۴z0;
import I1.C1;
import I1.C۰۳۲۳z;
import I1.D;
import I1.E;
import I1.K;
import I1.L;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.G;
import p۰۹۰z2.V;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f۴۵۲۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۴۵۳۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۴۵۳۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, Context context, String str2, c2.d dVar) {
        super(2, dVar);
        this.f۴۵۲۹h = str;
        this.f۴۵۳۰i = context;
        this.f۴۵۳۱j = str2;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new j(this.f۴۵۲۹h, this.f۴۵۳۰i, this.f۴۵۳۱j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        j jVar = (j) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        jVar.invokeSuspend(nVar);
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0099 A[PHI: r2
  0x0099: PHI (r2v6 ??) = (r2v5 ??), (r2v11 ??), (r2v13 ??) binds: [B:18:0x004a, B:26:0x0060, B:49:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [I1.K] */
    /* JADX WARN: Type inference failed for: r2v6, types: [I1.K] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Intent intent;
        Object objS;
        Object objS2;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        if (p۰۴۵m2.j.a(this.f۴۵۲۹h, "home") && y.f۳۳۰۲a.compareAndSet(true, false)) {
            p۰۴۱l2.c cVar = E.f۳۴۳۵a;
            V v3 = E.f۳۴۴۱g;
            D d3 = (D) v3.getValue();
            if ((d3 instanceof C۰۳۲۳z) || (d3 instanceof A)) {
                Context context = this.f۴۵۳۰i;
                p۰۴۵m2.j.f(context, "context");
                D d4 = (D) v3.getValue();
                if (((d4 instanceof C۰۳۲۳z) || (d4 instanceof A)) && E.l() != null) {
                    ?? r3 = E.f۳۴۴۸n;
                    if (r3 == 0) {
                        Object value = v3.getValue();
                        Object obj2 = null;
                        C۰۳۲۳z r5 = value instanceof C۰۳۲۳z ? (C۰۳۲۳z) value : null;
                        r3 = r5 != null ? r5.f۳۹۷۶b : 0;
                        if (r3 != 0) {
                            L.f۳۵۲۶a.b("VPN", "Settings changed — restarting the connection to apply them");
                            AbstractC۰۳۲۴z0 r4 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
                            intent = new Intent(context, (Class<?>) C1.l(r3));
                            intent.setAction("com.youdidking.nightlineng.action.RESTART");
                            intent.putExtra("settings_json", H1.t.i(H1.m.a()).toString());
                            if (Build.VERSION.SDK_INT >= 26) {
                                U0.a.b(context, intent);
                            } else {
                                context.startService(intent);
                            }
                        } else {
                            K k2 = e.f۴۵۱۸c;
                            if (k2 != null) {
                                r3 = k2;
                            } else {
                                try {
                                    objS = context.getSharedPreferences("vpn_control", 0).getString("last_engine", null);
                                } catch (Throwable th) {
                                    objS = Y0.d.s(th);
                                }
                                if (objS instanceof Y1.i) {
                                    objS = null;
                                }
                                String str = (String) objS;
                                if (str != null) {
                                    try {
                                        objS2 = K.valueOf(str);
                                    } catch (Throwable th2) {
                                        objS2 = Y0.d.s(th2);
                                    }
                                    obj2 = (K) (objS2 instanceof Y1.i ? null : objS2);
                                }
                                r3 = obj2;
                            }
                            if (r3 != 0) {
                                L.f۳۵۲۶a.b("VPN", "Settings changed — restarting the connection to apply them");
                                AbstractC۰۳۲۴z0 r6 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
                                intent = new Intent(context, (Class<?>) C1.l(r3));
                                intent.setAction("com.youdidking.nightlineng.action.RESTART");
                                intent.putExtra("settings_json", H1.t.i(H1.m.a()).toString());
                                if (Build.VERSION.SDK_INT >= 26) {
                                    U0.a.b(context, intent);
                                } else {
                                    context.startService(intent);
                                }
                            }
                        }
                    } else {
                        L.f۳۵۲۶a.b("VPN", "Settings changed — restarting the connection to apply them");
                        AbstractC۰۳۲۴z0 r7 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
                        intent = new Intent(context, (Class<?>) C1.l(r3));
                        intent.setAction("com.youdidking.nightlineng.action.RESTART");
                        intent.putExtra("settings_json", H1.t.i(H1.m.a()).toString());
                        if (Build.VERSION.SDK_INT >= 26) {
                            U0.a.b(context, intent);
                        } else {
                            context.startService(intent);
                        }
                    }
                }
                G g3 = w.f۴۵۶۲a;
                w.b(this.f۴۵۳۱j);
            }
        }
        return Y1.n.f۶۷۷۲a;
    }
}
