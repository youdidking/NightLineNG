package I1;

import J1.AbstractC۰۳۲۵a;
import com.youdidking.nightlineng.engine.mihomo.ClashEngine;
import io.nekohasekai.libbox.CommandServer;
import io.nekohasekai.libbox.OverrideOptions;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۰۶s0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۹۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۹۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۳۲۴z0 f۳۹۰۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ K f۳۹۰۹k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۰۶s0(AbstractC۰۳۲۴z0 r3, K k2, c2.d dVar) {
        super(2, dVar);
        this.f۳۹۰۸j = r3;
        this.f۳۹۰۹k = k2;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۳۰۶s0 r3 = new C۰۳۰۶s0(this.f۳۹۰۸j, this.f۳۹۰۹k, dVar);
        r3.f۳۹۰۷i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۰۶s0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x020c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0229  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:64:0x0107  */
    /* JADX WARN: Code duplicated, block: B:65:0x0116  */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x020c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x0229, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0116, please report this as an issue */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        Throwable thA;
        Object objS2;
        String str;
        String str2;
        T1 t1H;
        String message;
        Object objS3;
        Throwable thA2;
        String str3;
        Object objReload;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۹۰۶h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                AbstractC۰۳۲۴z0 r3 = this.f۳۹۰۸j;
                C۰۲۹۰m1 r8 = r3.f۳۹۹۷v;
                if (r8 != null) {
                    try {
                        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                        Integer num = new Integer(r3.f۳۹۹۹x);
                        Integer num2 = new Integer(r3.f۴۰۰۰y);
                        String str4 = r3.f۴۰۰۱z;
                        boolean z3 = r3.f۳۹۷۹A;
                        K1.k kVar = r3.f۳۹۸۹n;
                        objS2 = E.d(r8, num, num2, str4, z3, kVar != null ? new Integer(kVar.f۴۳۲۲o) : null, r3.f۳۹۹۲q, new Integer(r3.f۳۹۹۹x), r3.f۳۹۹۸w, null, 512);
                    } catch (Throwable th) {
                        objS2 = Y0.d.s(th);
                    }
                    Object obj2 = objS2;
                    if (obj2 instanceof Y1.i) {
                        obj2 = null;
                    }
                    Y1.g gVar = (Y1.g) obj2;
                    if (gVar != null) {
                        if (gVar.f۶۷۶۱h != this.f۳۹۰۹k) {
                            gVar = null;
                        }
                        if (gVar != null) {
                            str = (String) gVar.f۶۷۶۲i;
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                int iOrdinal = this.f۳۹۰۹k.ordinal();
                if (iOrdinal == 0) {
                    AbstractC۰۳۲۴z0 r4 = this.f۳۹۰۸j;
                    C۰۲۹۰m1 r5 = r4.f۳۹۹۱p;
                    if (r5 != null) {
                        J1.w wVar = J1.w.f۴۲۱۰a;
                        str2 = null;
                        J1.w.f۴۲۱۵f = null;
                        try {
                            J1.w.m();
                        } catch (Throwable th2) {
                            Y0.d.s(th2);
                        }
                        r4.f۳۹۹۱p = null;
                    } else {
                        str2 = null;
                    }
                    if (str == null) {
                        str = r4.f۳۹۹۶u;
                    }
                    V1 v3 = V1.f۳۶۱۱a;
                    V1.f۳۶۱۹i = new C۰۲۷۷i0(r4, 2);
                    p۰۴۵m2.j.f(str, "config");
                    if (V1.d()) {
                        AtomicReference atomicReference = (AtomicReference) V1.f۳۶۱۳c.f۲۳۱h;
                        F f3 = F.f۳۴۵۸j;
                        F f4 = F.f۳۴۵۷i;
                        while (true) {
                            if (atomicReference.compareAndSet(f3, f4)) {
                                try {
                                    v3.a().stopLoop();
                                } catch (Throwable th3) {
                                    Y0.d.s(th3);
                                }
                                t1H = v3.h(str);
                                break;
                            }
                            if (atomicReference.get() != f3) {
                                t1H = new R1("Xray core is busy");
                                break;
                            }
                        }
                    } else {
                        t1H = new R1("Xray core is not running");
                    }
                    boolean z4 = t1H instanceof R1;
                    S1 s3 = S1.f۳۵۸۷a;
                    if (z4) {
                        L l3 = L.f۳۵۲۶a;
                        R1 r6 = (R1) t1H;
                        A.k.q("Network-change reload failed: ", r6.f۳۵۸۰a, l3, "VPN");
                        V1 v4 = V1.f۳۶۱۱a;
                        if (V1.d() || v4.g(r4.f۳۹۹۶u).equals(s3)) {
                            A.k.q("Previous configuration restored after the failed reload; connection kept: ", r4.f۳۹۹۵t, l3, "VPN");
                            p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
                            E.f();
                        } else {
                            message = r6.f۳۵۸۰a;
                        }
                        if (message == null && r5 != null) {
                            try {
                                p۰۴۱l2.c cVar3 = E.f۳۴۳۵a;
                                Map map = AbstractC۰۳۲۵a.f۴۱۱۴a;
                                r4.p(r5, AbstractC۰۳۲۵a.a(r5, H1.m.a().f۳۲۶۳z0), r4.f۳۹۸۸m.get());
                                objS3 = nVar;
                            } catch (Throwable th4) {
                                objS3 = Y0.d.s(th4);
                            }
                            thA2 = Y1.j.a(objS3);
                            if (thA2 != null) {
                                L.f۳۵۲۶a.b("VPN", "Aether restart after network change failed: " + thA2.getMessage());
                                message = thA2.getMessage();
                            }
                        }
                        if (message != null) {
                            AbstractC۰۳۲۴z0.s(r4, true, 4);
                            p۰۴۱l2.c cVar4 = E.f۳۴۳۵a;
                            E.m(new C("Connection lost on network change: " + ((Object) message)));
                        }
                    } else {
                        if (!t1H.equals(s3)) {
                            throw new B1.c();
                        }
                        r4.f۳۹۹۶u = str;
                        A.k.q("Core reloaded after network change: ", r4.f۳۹۹۵t, L.f۳۵۲۶a, "VPN");
                    }
                    message = str2;
                    if (message == null) {
                        p۰۴۱l2.c cVar5 = E.f۳۴۳۵a;
                        Map map2 = AbstractC۰۳۲۵a.f۴۱۱۴a;
                        r4.p(r5, AbstractC۰۳۲۵a.a(r5, H1.m.a().f۳۲۶۳z0), r4.f۳۹۸۸m.get());
                        objS3 = nVar;
                        thA2 = Y1.j.a(objS3);
                        if (thA2 != null) {
                            L.f۳۵۲۶a.b("VPN", "Aether restart after network change failed: " + thA2.getMessage());
                            message = thA2.getMessage();
                        }
                    }
                    if (message != null) {
                        AbstractC۰۳۲۴z0.s(r4, true, 4);
                        p۰۴۱l2.c cVar6 = E.f۳۴۳۵a;
                        E.m(new C("Connection lost on network change: " + ((Object) message)));
                    }
                } else {
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        throw new B1.c();
                    }
                    str3 = str == null ? this.f۳۹۰۸j.f۳۹۹۶u : str;
                    if (AbstractC۰۳۰۳r0.f۳۸۹۶a[this.f۳۹۰۹k.ordinal()] == 1) {
                        p۰۴۵m2.j.f(str3, "newConfig");
                        CommandServer commandServer = C۰۳۱۱u.f۳۹۳۷j;
                        if (commandServer == null) {
                            throw new IllegalStateException("sing-box is not running");
                        }
                        String strB = C۰۳۱۱u.b(str3);
                        commandServer.startOrReloadService(strB, new OverrideOptions());
                        C۰۳۱۱u.f۳۹۳۹l = strB;
                    } else {
                        ClashEngine clashEngine = ClashEngine.INSTANCE;
                        this.f۳۹۰۷i = str3;
                        this.f۳۹۰۶h = 1;
                        objReload = clashEngine.reload(str3, this);
                        if (objReload == aVar) {
                            return aVar;
                        }
                    }
                    objS = nVar;
                    thA = Y1.j.a(objS);
                    if (thA == null) {
                        AbstractC۰۳۲۴z0 r7 = this.f۳۹۰۸j;
                        r7.f۳۹۹۶u = str3;
                        A.k.q("Engine restarted after network change: ", r7.f۳۹۹۵t, L.f۳۵۲۶a, "VPN");
                    } else {
                        L.f۳۵۲۶a.b("VPN", "Network-change reload failed: " + thA.getMessage() + " — keeping the current connection");
                        p۰۴۱l2.c cVar7 = E.f۳۴۳۵a;
                        E.f();
                    }
                }
                return nVar;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) this.f۳۹۰۷i;
            Y0.d.T(obj);
            objReload = obj;
            if (!((Boolean) objReload).booleanValue()) {
                throw new IllegalStateException("Mihomo did not apply the reload");
            }
            objS = nVar;
        } catch (Throwable th5) {
            objS = Y0.d.s(th5);
        }
        thA = Y1.j.a(objS);
        if (thA == null) {
            AbstractC۰۳۲۴z0 r9 = this.f۳۹۰۸j;
            r9.f۳۹۹۶u = str3;
            A.k.q("Engine restarted after network change: ", r9.f۳۹۹۵t, L.f۳۵۲۶a, "VPN");
        } else {
            L.f۳۵۲۶a.b("VPN", "Network-change reload failed: " + thA.getMessage() + " — keeping the current connection");
            p۰۴۱l2.c cVar8 = E.f۳۴۳۵a;
            E.f();
        }
        return nVar;
    }
}
