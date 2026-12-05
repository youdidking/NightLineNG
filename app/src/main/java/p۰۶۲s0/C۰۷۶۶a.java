package p۰۶۲s0;

import B.E;
import B.InterfaceC۰۰۱۷n;
import E.N0;
import H.A;
import H.C۰۱۹۰h0;
import H.InterfaceC۰۱۸۲d0;
import H0.InterfaceC۰۲۳۴i;
import J.d;
import T.o;
import Y1.n;
import Z1.C۰۴۳۷c;
import Z1.l;
import Z1.t;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Parcelable;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p۰۰۱a0.r;
import p۰۰۹d0.b;
import p۰۳۳j1.i;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۶q0.V;
import p۰۶۵t0.AbstractC۰۸۴۴s0;
import p۰۶۵t0.C۰۸۳۵n0;
import p۰۶۵t0.C۰۸۴۶t0;
import p۰۶۵t0.C۰۸۵۰v0;
import p۰۷۱u2.g;
import p۰۷۹x.D;
import p۰۷۹x.l0;
import p۰۸۶y2.f;
import s1.C;
import s1.F;
import s1.h;
import s1.p;
import s1.s;
import s1.u;
import s1.z;

/* JADX INFO: renamed from: s0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۶a extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۲۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۶۲۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۷۶۶a(int i3, Object obj) {
        super(1);
        this.f۱۰۶۲۶i = i3;
        this.f۱۰۶۲۷j = obj;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Object[] objArr;
        int i3 = 0;
        n nVar = n.f۶۷۷۲a;
        Object obj2 = this.f۱۰۶۲۷j;
        switch (this.f۱۰۶۲۶i) {
            case 0:
                InterfaceC۰۷۶۷b r12 = (InterfaceC۰۷۶۷b) obj;
                if (r12.h()) {
                    if (r12.i().f۱۰۵۰۰b) {
                        r12.g();
                    }
                    Iterator it = r12.i().f۱۰۵۰۷i.entrySet().iterator();
                    while (true) {
                        F f3 = (F) obj2;
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            F.a(f3, (C۰۷۲۹n) entry.getKey(), ((Number) entry.getValue()).intValue(), r12.G());
                        } else {
                            b0 b0Var = r12.G().f۱۰۶۵۷v;
                            while (true) {
                                j.c(b0Var);
                                if (!b0Var.equals(f3.f۱۰۴۹۹a.G())) {
                                    for (C۰۷۲۹n r3 : f3.c(b0Var).keySet()) {
                                        F.a(f3, r3, f3.d(b0Var, r3), b0Var);
                                    }
                                    b0Var = b0Var.f۱۰۶۵۷v;
                                }
                            }
                        }
                    }
                }
                return nVar;
            case 1:
                ((d) obj2).b((o) obj);
                return Boolean.TRUE;
            case 2:
                String str = (String) obj;
                j.f(str, "key");
                s sVar = (s) obj2;
                ArrayList arrayList = sVar.f۱۰۸۲۶b;
                Collection collectionValues = ((Map) sVar.f۱۰۸۳۰f.getValue()).values();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    t.Y(arrayList2, ((p) it2.next()).f۱۰۸۱۸b);
                }
                return Boolean.valueOf(!Z1.n.q0(Z1.n.q0(arrayList, arrayList2), (List) sVar.f۱۰۸۳۳i.getValue()).contains(str));
            case 3:
                h hVar = (h) obj;
                j.f(hVar, "backStackEntry");
                u uVar = hVar.f۱۰۷۸۶i;
                if (!(uVar instanceof u)) {
                    uVar = null;
                }
                if (uVar == null) {
                    return null;
                }
                hVar.g();
                F f4 = (F) obj2;
                u uVarC = f4.c(uVar);
                if (uVarC == null) {
                    return null;
                }
                if (uVarC.equals(uVar)) {
                    return hVar;
                }
                s1.k kVarB = f4.b();
                Bundle bundleC = uVarC.c(hVar.g());
                z zVar = kVarB.f۱۰۸۱۰h;
                return V2.d.a(zVar.f۱۰۸۷۲a, uVarC, bundleC, zVar.g(), zVar.f۱۰۸۸۷p);
            case 4:
                return new N0(4, (p۰۶۴t.p) obj2);
            case 5:
                return new N0(6, (p۰۶۴t.u) obj2);
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                Configuration configuration = new Configuration((Configuration) obj);
                A a3 = AndroidCompositionLocals_androidKt.f۷۲۴۶a;
                ((InterfaceC۰۱۸۲d0) obj2).setValue(configuration);
                return nVar;
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                return new N0(7, (C۰۸۳۵n0) obj2);
            case i.BYTES_FIELD_NUMBER /* 8 */:
                if (AbstractC۰۸۴۴s0.f۱۱۳۳۳b.compareAndSet(false, true)) {
                    ((f) obj2).j(nVar);
                }
                return nVar;
            case 9:
                p۰۰۷c0.d dVar = (p۰۰۷c0.d) obj;
                r rVarH = dVar.a0().h();
                e eVar = ((C۰۸۴۶t0) obj2).f۱۱۴۱۱k;
                if (eVar != null) {
                    eVar.invoke(rVarH, (b) dVar.a0().f۲۴۴۲c);
                }
                return nVar;
            case 10:
                H0.p pVar = (H0.p) obj;
                InputConnection inputConnection = pVar.f۲۹۹۸b;
                if (inputConnection != null) {
                    pVar.a(inputConnection);
                    pVar.f۲۹۹۸b = null;
                }
                C۰۸۵۰v0 r4 = (C۰۸۵۰v0) obj2;
                d dVar2 = r4.f۱۱۴۳۴d;
                int i4 = dVar2.f۴۰۱۵j;
                if (i4 > 0) {
                    Object[] objArr2 = dVar2.f۴۰۱۳h;
                    while (!j.a((WeakReference) objArr2[i3], pVar)) {
                        i3++;
                        if (i3 >= i4) {
                            i3 = -1;
                        }
                    }
                } else {
                    i3 = -1;
                }
                d dVar3 = r4.f۱۱۴۳۴d;
                if (i3 >= 0) {
                    dVar3.o(i3);
                }
                if (dVar3.l()) {
                    r4.f۱۱۴۳۲b.invoke();
                }
                return nVar;
            case 11:
                Bundle bundle = (Bundle) obj;
                z zVarI = X.k.i((Context) obj2);
                if (bundle != null) {
                    bundle.setClassLoader(zVarI.f۱۰۸۷۲a.getClassLoader());
                    zVarI.f۱۰۸۷۵d = bundle.getBundle("android-support-nav:controller:navigatorState");
                    zVarI.f۱۰۸۷۶e = bundle.getParcelableArray("android-support-nav:controller:backStack");
                    LinkedHashMap linkedHashMap = zVarI.f۱۰۸۸۵n;
                    linkedHashMap.clear();
                    int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
                    if (intArray != null && stringArrayList != null) {
                        int length = intArray.length;
                        int i5 = 0;
                        while (i3 < length) {
                            zVarI.f۱۰۸۸۴m.put(Integer.valueOf(intArray[i3]), stringArrayList.get(i5));
                            i3++;
                            i5++;
                        }
                    }
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
                    if (stringArrayList2 != null) {
                        for (String str2 : stringArrayList2) {
                            Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + str2);
                            if (parcelableArray != null) {
                                j.e(str2, "id");
                                int length2 = parcelableArray.length;
                                l lVar = new l();
                                if (length2 == 0) {
                                    objArr = l.f۶۸۷۰k;
                                } else {
                                    if (length2 <= 0) {
                                        throw new IllegalArgumentException(A.k.d(length2, "Illegal Capacity: "));
                                    }
                                    objArr = new Object[length2];
                                }
                                lVar.f۶۸۷۲i = objArr;
                                C۰۴۳۷c r5 = j.h(parcelableArray);
                                while (r5.hasNext()) {
                                    Parcelable parcelable = (Parcelable) r5.next();
                                    j.d(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                                    lVar.i((s1.i) parcelable);
                                }
                                linkedHashMap.put(str2, lVar);
                            }
                        }
                    }
                    zVarI.f۱۰۸۷۷f = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
                }
                return zVarI;
            case 12:
                p۰۶۰r2.d dVar4 = (p۰۶۰r2.d) obj;
                j.f(dVar4, "it");
                return g.W((CharSequence) obj2, dVar4);
            case 13:
                ((p۰۸۸z0.j) obj).c(B.F.f۱۷۹c, new E(D.f۱۱۷۸۳h, ((InterfaceC۰۰۱۷n) obj2).a(), 2, true));
                return nVar;
            case 14:
                float[] fArr = ((p۰۰۱a0.E) obj).f۶۸۹۲a;
                p۰۵۶q0.r rVar = (p۰۵۶q0.r) obj2;
                if (rVar.p()) {
                    V.g(rVar).T(rVar, fArr);
                }
                return nVar;
            case 15:
                float fFloatValue = ((Number) obj).floatValue();
                l0 l0Var = (l0) obj2;
                float fH = l0Var.f۱۲۰۰۷a.h() + fFloatValue;
                C۰۱۹۰h0 r6 = l0Var.f۱۲۰۰۸b;
                float fH2 = r6.h();
                C۰۱۹۰h0 r7 = l0Var.f۱۲۰۰۷a;
                if (fH > fH2) {
                    fFloatValue = r6.h() - r7.h();
                } else if (fH < 0.0f) {
                    fFloatValue = -r7.h();
                }
                r7.i(r7.h() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 16:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) obj2).cancel();
                }
                return nVar;
            case 17:
                ((p۰۸۷z.A) obj2).a((InterfaceC۰۲۳۴i) obj);
                return nVar;
            default:
                p۰۸۸z0.s.e((p۰۸۸z0.j) obj, ((p۰۸۸z0.g) obj2).f۱۲۳۵۸a);
                return nVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۶۶a(F f3, C c3) {
        super(1);
        this.f۱۰۶۲۶i = 3;
        this.f۱۰۶۲۷j = f3;
    }
}
