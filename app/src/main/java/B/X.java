package B;

import A2.AbstractC۰۰۰۲c;
import G0.C۰۱۷۲l;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.Y0;
import I1.AbstractC۰۳۲۴z0;
import I1.C۰۳۱۱u;
import I1.C۰۳۲۰x0;
import android.R;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.InterfaceC۰۴۹۷j;
import io.nekohasekai.libbox.CommandClientHandler;
import io.nekohasekai.libbox.CommandServer;
import io.nekohasekai.libbox.CommandServerHandler;
import io.nekohasekai.libbox.ConnectionEvents;
import io.nekohasekai.libbox.LogIterator;
import io.nekohasekai.libbox.OutboundGroupItemIterator;
import io.nekohasekai.libbox.OutboundGroupIterator;
import io.nekohasekai.libbox.OverrideOptions;
import io.nekohasekai.libbox.StatusMessage;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.SystemProxyStatus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p۰۲۲g1.C۰۵۶۳c;
import p۰۲۲g1.InterfaceC۰۵۶۹i;
import p۰۳۱j.AbstractC۰۵۹۴i;
import p۰۴۲m.AbstractC۰۶۳۵y;
import p۰۴۲m.InterfaceC۰۶۲۹s;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public class X implements CommandServerHandler, CommandClientHandler, InterfaceC۰۵۶۹i, InterfaceC۰۶۲۹s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۲۳۱h;

    public X(int i3) {
        switch (i3) {
            case 3:
                this.f۲۳۱h = new ArrayList();
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f۲۳۱h = new AtomicReference(I1.F.f۳۴۵۶h);
                break;
            case 10:
                this.f۲۳۱h = new SparseArray(10);
                break;
            case 11:
                long[] jArr = p۰۳۱j.E.f۸۵۵۲a;
                this.f۲۳۱h = new p۰۳۱j.y();
                break;
            case 19:
                this.f۲۳۱h = new CopyOnWriteArrayList();
                new HashMap();
                break;
            case 24:
                this.f۲۳۱h = new AtomicInteger(0);
                break;
            case 25:
                this.f۲۳۱h = p۰۹۰z2.H.c(p۰۲۲g1.d0.f۸۳۹۲b);
                break;
            case 28:
                p۰۳۱j.q qVar = AbstractC۰۵۹۴i.f۸۵۸۳a;
                this.f۲۳۱h = new p۰۳۱j.q();
                break;
            default:
                this.f۲۳۱h = Build.VERSION.SDK_INT >= 28 ? new F2.n(1) : new F2.n(2);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:400:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x014e A[LOOP:26: B:73:0x014f->B:72:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0151  */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x015f -> B:71:0x0149). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static java.util.ArrayList n(B.X r38, java.lang.String r39) {
        /*
            Method dump skipped, instruction units count: 1770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: B.X.n(B.X, java.lang.String):java.util.ArrayList");
    }

    @Override // p۰۲۲g1.InterfaceC۰۵۶۹i
    public InterfaceC۰۹۱۶e a() {
        return ((InterfaceC۰۵۶۹i) this.f۲۳۱h).a();
    }

    @Override // p۰۲۲g1.InterfaceC۰۵۶۹i
    public Object b(p۰۴۱l2.e eVar, c2.d dVar) {
        return ((InterfaceC۰۵۶۹i) this.f۲۳۱h).b(new p۰۳۷k1.c(eVar, null), dVar);
    }

    public void c(int i3) {
        List list = (List) this.f۲۳۱h;
        if ((!list.isEmpty()) && (((Number) list.get(0)).intValue() == i3 || ((Number) list.get(list.size() - 1)).intValue() == i3)) {
            return;
        }
        int size = list.size();
        list.add(Integer.valueOf(i3));
        while (size > 0) {
            int i4 = ((size + 1) >>> 1) - 1;
            int iIntValue = ((Number) list.get(i4)).intValue();
            if (i3 <= iIntValue) {
                break;
            }
            list.set(size, Integer.valueOf(iIntValue));
            size = i4;
        }
        list.set(size, Integer.valueOf(i3));
    }

    @Override // io.nekohasekai.libbox.CommandServerHandler
    public int connectSSHAgent() {
        throw new UnsupportedOperationException("SSH agent not supported");
    }

    public void d(Object obj, Object obj2) {
        p۰۳۱j.y yVar = (p۰۳۱j.y) this.f۲۳۱h;
        int iD = yVar.d(obj);
        boolean z3 = iD < 0;
        Object obj3 = z3 ? null : yVar.f۸۶۵۰c[iD];
        if (obj3 != null) {
            if (obj3 instanceof p۰۳۱j.B) {
                ((p۰۳۱j.B) obj3).a(obj2);
            } else if (obj3 != obj2) {
                p۰۳۱j.B b3 = new p۰۳۱j.B();
                b3.a(obj3);
                b3.a(obj2);
                obj2 = b3;
            }
            obj2 = obj3;
        }
        if (!z3) {
            yVar.f۸۶۵۰c[iD] = obj2;
            return;
        }
        int i3 = ~iD;
        yVar.f۸۶۴۹b[i3] = obj;
        yVar.f۸۶۵۰c[i3] = obj2;
    }

    public void e(Float f3, int i3) {
        p۰۴۲m.J j3 = new p۰۴۲m.J(f3, AbstractC۰۶۳۵y.f۹۱۹۷c);
        j3.f۸۹۶۰c = 0;
        ((p۰۳۱j.q) this.f۲۳۱h).i(i3, j3);
    }

    public androidx.lifecycle.O f(p۰۴۵m2.d dVar) {
        String str;
        Class cls = dVar.f۹۳۰۱a;
        p۰۴۵m2.j.f(cls, "jClass");
        String canonicalName = null;
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            HashMap map = p۰۴۵m2.d.f۹۲۹۹c;
            if (zIsArray) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) map.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) map.get(cls.getName());
                if (canonicalName == null) {
                    canonicalName = cls.getCanonicalName();
                }
            }
        }
        if (canonicalName != null) {
            return ((C۰۱۷۲l) this.f۲۳۱h).o(dVar, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels".toString());
    }

    public p۰۲۲g1.a0 g() {
        return (p۰۲۲g1.a0) ((p۰۹۰z2.V) this.f۲۳۱h).getValue();
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۹s
    public p۰۴۲m.A get(int i3) {
        return (p۰۴۲m.B) this.f۲۳۱h;
    }

    @Override // io.nekohasekai.libbox.CommandServerHandler
    public SystemProxyStatus getSystemProxyStatus() {
        SystemProxyStatus systemProxyStatus = new SystemProxyStatus();
        systemProxyStatus.setAvailable(false);
        systemProxyStatus.setEnabled(false);
        return systemProxyStatus;
    }

    public Y0 h() {
        p۰۴۰l1.i iVarA = p۰۴۰l1.i.a();
        if (iVarA.b() == 1) {
            return new J0.k(true);
        }
        C۰۱۹۸l0 r3 = C۰۱۸۱d.O(Boolean.FALSE, H.X.f۲۷۲۶m);
        J0.g gVar = new J0.g(r3, this);
        iVarA.f۸۸۷۷a.writeLock().lock();
        try {
            if (iVarA.f۸۸۷۹c == 1 || iVarA.f۸۸۷۹c == 2) {
                iVarA.f۸۸۸۰d.post(new Z0.a(Arrays.asList(gVar), iVarA.f۸۸۷۹c, null));
            } else {
                iVarA.f۸۸۷۸b.add(gVar);
            }
            return r3;
        } finally {
            iVarA.f۸۸۷۷a.writeLock().unlock();
        }
    }

    public void i() {
        View view = (View) this.f۲۳۱h;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void j(float f3, float f4, float f5, float f6) {
        C۰۱۷۲l r3 = (C۰۱۷۲l) this.f۲۳۱h;
        p۰۰۱a0.r rVarH = r3.h();
        long jH = X.d.h(Z.f.d(r3.n()) - (f5 + f3), Z.f.b(r3.n()) - (f6 + f4));
        if (Z.f.d(jH) < 0.0f || Z.f.b(jH) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        r3.A(jH);
        rVarH.t(f3, f4);
    }

    public boolean k(long j3, r rVar) {
        p۰۷۹x.O o3;
        Z z3 = (Z) this.f۲۳۱h;
        if (!z3.j() || z3.l().f۲۹۱۹a.f۴۶۳a.length() == 0 || (o3 = z3.f۲۳۷d) == null || o3.d() == null) {
            return false;
        }
        v(z3.l(), j3, false, rVar);
        return true;
    }

    public boolean m(long j3, r rVar) {
        p۰۷۹x.O o3;
        Z z3 = (Z) this.f۲۳۱h;
        if (!z3.j() || z3.l().f۲۹۱۹a.f۴۶۳a.length() == 0 || (o3 = z3.f۲۳۷d) == null || o3.d() == null) {
            return false;
        }
        Y.o oVar = z3.f۲۴۳j;
        if (oVar != null) {
            oVar.a(Y.h.f۶۷۲۵m);
        }
        z3.f۲۴۶m = j3;
        z3.f۲۵۱r = -1;
        z3.h(true);
        v(z3.l(), z3.f۲۴۶m, true, rVar);
        return true;
    }

    public boolean o(Object obj, Object obj2) {
        p۰۳۱j.y yVar = (p۰۳۱j.y) this.f۲۳۱h;
        Object objE = yVar.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof p۰۳۱j.B)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            yVar.g(obj);
            return true;
        }
        p۰۳۱j.B b3 = (p۰۳۱j.B) objE;
        boolean zJ = b3.j(obj2);
        if (zJ && b3.g()) {
            yVar.g(obj);
        }
        return zJ;
    }

    public void p(Object obj) {
        boolean zG;
        p۰۳۱j.y yVar = (p۰۳۱j.y) this.f۲۳۱h;
        long[] jArr = yVar.f۸۶۴۸a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        int i6 = (i3 << 3) + i5;
                        Object obj2 = yVar.f۸۶۴۹b[i6];
                        Object obj3 = yVar.f۸۶۵۰c[i6];
                        if (obj3 instanceof p۰۳۱j.B) {
                            p۰۴۵m2.j.d(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            p۰۳۱j.B b3 = (p۰۳۱j.B) obj3;
                            b3.j(obj);
                            zG = b3.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            yVar.h(i6);
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    public void q(float f3, float f4, long j3) {
        p۰۰۱a0.r rVarH = ((C۰۱۷۲l) this.f۲۳۱h).h();
        rVarH.t(Z.c.d(j3), Z.c.e(j3));
        rVarH.e(f3, f4);
        rVarH.t(-Z.c.d(j3), -Z.c.e(j3));
    }

    public void r() {
        View viewFindViewById;
        View view = (View) this.f۲۳۱h;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new D.t(8, viewFindViewById));
    }

    public int s() {
        int iIntValue;
        List list = (List) this.f۲۳۱h;
        if (!(list.size() > 0)) {
            C۰۱۸۱d.y("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) list.get(0)).intValue();
        while ((!list.isEmpty()) && ((Number) list.get(0)).intValue() == iIntValue2) {
            list.set(0, Z1.n.l0(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i3 = 0;
            while (i3 < size2) {
                int iIntValue3 = ((Number) list.get(i3)).intValue();
                int i4 = (i3 + 1) * 2;
                int i5 = i4 - 1;
                int iIntValue4 = ((Number) list.get(i5)).intValue();
                if (i4 < size && (iIntValue = ((Number) list.get(i4)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    list.set(i3, Integer.valueOf(iIntValue));
                    list.set(i4, Integer.valueOf(iIntValue3));
                    i3 = i4;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    list.set(i3, Integer.valueOf(iIntValue4));
                    list.set(i5, Integer.valueOf(iIntValue3));
                    i3 = i5;
                }
            }
        }
        return iIntValue2;
    }

    @Override // io.nekohasekai.libbox.CommandServerHandler
    public void serviceReload() {
        Object objS;
        try {
            CommandServer commandServer = C۰۳۱۱u.f۳۹۳۷j;
            if (commandServer != null) {
                commandServer.startOrReloadService(C۰۳۱۱u.f۳۹۳۹l, new OverrideOptions());
                objS = Y1.n.f۶۷۷۲a;
            } else {
                objS = null;
            }
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("Reload failed: ", thA.getMessage(), I1.L.f۳۵۲۶a, "SING-BOX");
        }
    }

    @Override // io.nekohasekai.libbox.CommandServerHandler
    public void serviceStop() {
        I1.L.f۳۵۲۶a.b("SING-BOX", "Service stop requested by core");
        AbstractC۰۳۲۴z0 r3 = (AbstractC۰۳۲۴z0) this.f۲۳۱h;
        AbstractC۰۸۸۳z.r(r3.f۳۹۸۳h, null, 0, new C۰۳۲۰x0(r3, null), 3);
    }

    public void t(float f3, float f4) {
        ((C۰۱۷۲l) this.f۲۳۱h).h().t(f3, f4);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    public void u(p۰۲۲g1.a0 a0Var) {
        p۰۹۰z2.V v3;
        Object value;
        Object obj;
        p۰۴۵m2.j.f(a0Var, "newState");
        do {
            v3 = (p۰۹۰z2.V) this.f۲۳۱h;
            value = v3.getValue();
            p۰۲۲g1.a0 a0Var2 = (p۰۲۲g1.a0) value;
            if (a0Var2 instanceof p۰۲۲g1.T ? true : p۰۴۵m2.j.a(a0Var2, p۰۲۲g1.d0.f۸۳۹۲b)) {
                obj = a0Var;
            } else if (a0Var2 instanceof C۰۵۶۳c) {
                int i3 = a0Var2.f۸۳۸۴a;
                obj = a0Var2;
                if (a0Var.f۸۳۸۴a > i3) {
                    obj = a0Var;
                }
            } else {
                boolean z3 = a0Var2 instanceof p۰۲۲g1.Q;
                obj = a0Var2;
                if (!z3) {
                    throw new B1.c();
                }
            }
            B2.x xVar = AbstractC۰۰۰۲c.f۱۱۰b;
            if (value == null) {
                value = xVar;
            }
            if (obj == null) {
                obj = xVar;
            }
        } while (!v3.l(value, obj));
    }

    public void v(H0.A a3, long j3, boolean z3, r rVar) {
        ((Z) this.f۲۳۱h).r(B0.I.b(Z.c((Z) this.f۲۳۱h, a3, j3, z3, false, rVar, false)) ? p۰۷۹x.E.f۱۱۷۸۹j : p۰۷۹x.E.f۱۱۷۸۸i);
    }

    @Override // io.nekohasekai.libbox.CommandServerHandler
    public void writeDebugMessage(String str) {
        if (str == null || p۰۷۱u2.g.H(str)) {
            return;
        }
        I1.L.f۳۵۲۶a.b("SING-BOX", str);
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void writeStatus(StatusMessage statusMessage) {
        if (statusMessage == null || !statusMessage.getTrafficAvailable()) {
            return;
        }
        ((C۰۳۱۱u) this.f۲۳۱h).getClass();
        p۰۴۱l2.e eVar = C۰۳۱۱u.f۳۹۴۲o;
        if (eVar != null) {
            eVar.invoke(Long.valueOf(statusMessage.getUplinkTotal()), Long.valueOf(statusMessage.getDownlinkTotal()));
        }
    }

    public X(N0.b bVar) {
        this.f۲۳۱h = new p۰۳۸l.J(p۰۳۸l.O.f۸۷۶۸a, bVar);
    }

    public X(androidx.lifecycle.U u3, androidx.lifecycle.Q q3, p1.b bVar) {
        p۰۴۵m2.j.f(u3, "store");
        p۰۴۵m2.j.f(bVar, "defaultCreationExtras");
        this.f۲۳۱h = new C۰۱۷۲l(u3, q3, bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(androidx.lifecycle.V v3, androidx.lifecycle.Q q3) {
        this(v3.d(), q3, v3 instanceof InterfaceC۰۴۹۷j ? ((InterfaceC۰۴۹۷j) v3).a() : p1.a.f۹۹۹۲b);
        p۰۴۵m2.j.f(v3, "owner");
    }

    public /* synthetic */ X(Object obj) {
        this.f۲۳۱h = obj;
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void clearLogs() {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void connected() {
    }

    public void l() {
    }

    @Override // io.nekohasekai.libbox.CommandServerHandler
    public void triggerNativeCrash() {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void disconnected(String str) {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void setDefaultLogLevel(int i3) {
    }

    @Override // io.nekohasekai.libbox.CommandServerHandler
    public void setSystemProxyEnabled(boolean z3) {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void updateClashMode(String str) {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void writeConnectionEvents(ConnectionEvents connectionEvents) {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void writeGroups(OutboundGroupIterator outboundGroupIterator) {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void writeLogs(LogIterator logIterator) {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void writeOutbounds(OutboundGroupItemIterator outboundGroupItemIterator) {
    }

    @Override // io.nekohasekai.libbox.CommandClientHandler
    public void initializeClashMode(StringIterator stringIterator, String str) {
    }
}
