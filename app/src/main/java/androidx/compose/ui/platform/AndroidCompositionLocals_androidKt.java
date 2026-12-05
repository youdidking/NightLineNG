package androidx.compose.ui.platform;

import E.V;
import E.f2;
import H.A;
import H.AbstractC۰۲۰۹r0;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import H.X;
import H.Z0;
import Q.k;
import Q.l;
import Y1.n;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.F;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۴۶n.G;
import p۰۵۲o1.b;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.C۰۸۳۰l;
import p۰۶۵t0.C۰۸۳۲m;
import p۰۶۵t0.C۰۸۳۵n0;
import p۰۶۵t0.C۰۸۳۷o0;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۶۵t0.N;
import p۰۶۵t0.O;
import p۰۶۵t0.P;
import p۰۶۵t0.Y;
import p۰۸۰x0.d;
import p۰۸۱x1.f;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f۷۲۴۶a = new A(X.f۲۷۲۶m, N.f۱۱۱۱۸j);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z0 f۷۲۴۷b = new Z0(N.f۱۱۱۱۹k);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z0 f۷۲۴۸c = new Z0(N.f۱۱۱۲۰l);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Z0 f۷۲۴۹d = new Z0(N.f۱۱۱۲۱m);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Z0 f۷۲۵۰e = new Z0(N.f۱۱۱۲۲n);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Z0 f۷۲۵۱f = new Z0(N.f۱۱۱۲۳o);

    public static final void a(C۰۸۴۵t r27, e eVar, C۰۲۰۷q r29, int i3) {
        boolean z3;
        r29.b0(1396852028);
        int i4 = 6;
        int i5 = (i3 & 6) == 0 ? (r29.i(r27) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i5 |= r29.i(eVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && r29.F()) {
            r29.U();
        } else {
            Context context = r27.getContext();
            Object objP = r29.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == obj) {
                objP = C۰۱۸۱d.O(new Configuration(context.getResources().getConfiguration()), X.f۲۷۲۶m);
                r29.j0(objP);
            }
            InterfaceC۰۱۸۲d0 r8 = (InterfaceC۰۱۸۲d0) objP;
            Object objP2 = r29.P();
            if (objP2 == obj) {
                objP2 = new C۰۷۶۶a(i4, r8);
                r29.j0(objP2);
            }
            r27.setConfigurationChangeObserver((c) objP2);
            Object objP3 = r29.P();
            if (objP3 == obj) {
                objP3 = new Y();
                r29.j0(objP3);
            }
            Y y3 = (Y) objP3;
            C۰۸۳۰l viewTreeOwners = r27.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objP4 = r29.P();
            f fVar = viewTreeOwners.f۱۱۲۸۶b;
            if (objP4 == obj) {
                Object parent = r27.getParent();
                j.d(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                LinkedHashMap linkedHashMap = null;
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = Q.j.class.getSimpleName() + ':' + strValueOf;
                p۰۸۱x1.e eVarC = fVar.c();
                Bundle bundleA = eVarC.a(str);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                        j.d(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str2, parcelableArrayList);
                        bundleA = bundleA;
                    }
                }
                C۰۸۳۲m r4 = C۰۸۳۲m.f۱۱۲۹۲m;
                Z0 z4 = l.f۶۱۶۵a;
                k kVar = new k(linkedHashMap, r4);
                try {
                    eVarC.d(str, new F(2, kVar));
                    z3 = true;
                } catch (IllegalArgumentException unused) {
                    z3 = false;
                }
                Object obj2 = new C۰۸۳۵n0(kVar, new C۰۸۳۷o0(z3, eVarC, str));
                r29.j0(obj2);
                objP4 = obj2;
            }
            Object obj3 = (C۰۸۳۵n0) objP4;
            n nVar = n.f۶۷۷۲a;
            boolean zI = r29.i(obj3);
            Object objP5 = r29.P();
            if (zI || objP5 == obj) {
                objP5 = new C۰۷۶۶a(7, obj3);
                r29.j0(objP5);
            }
            C۰۱۸۱d.d(nVar, (c) objP5, r29);
            Configuration configuration = (Configuration) r8.getValue();
            Object objP6 = r29.P();
            if (objP6 == obj) {
                objP6 = new p۰۸۰x0.c();
                r29.j0(objP6);
            }
            p۰۸۰x0.c cVar = (p۰۸۰x0.c) objP6;
            Object objP7 = r29.P();
            Object obj4 = objP7;
            if (objP7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                r29.j0(configuration2);
                obj4 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj4;
            Object objP8 = r29.P();
            if (objP8 == obj) {
                objP8 = new O(configuration3, cVar);
                r29.j0(objP8);
            }
            O o3 = (O) objP8;
            boolean zI2 = r29.i(context);
            Object objP9 = r29.P();
            if (zI2 || objP9 == obj) {
                objP9 = new G(context, 9, o3);
                r29.j0(objP9);
            }
            C۰۱۸۱d.d(cVar, (c) objP9, r29);
            Object objP10 = r29.P();
            if (objP10 == obj) {
                objP10 = new d();
                r29.j0(objP10);
            }
            d dVar = (d) objP10;
            Object objP11 = r29.P();
            if (objP11 == obj) {
                objP11 = new P(dVar);
                r29.j0(objP11);
            }
            P p3 = (P) objP11;
            boolean zI3 = r29.i(context);
            Object objP12 = r29.P();
            if (zI3 || objP12 == obj) {
                objP12 = new G(context, 10, p3);
                r29.j0(objP12);
            }
            C۰۱۸۱d.d(dVar, (c) objP12, r29);
            AbstractC۰۲۰۹r0 r9 = AbstractC۰۸۲۷j0.f۱۱۲۷۳t;
            C۰۱۸۱d.b(new C۰۲۱۱s0[]{f۷۲۴۶a.a((Configuration) r8.getValue()), f۷۲۴۷b.a(context), b.f۹۶۱۰a.a(viewTreeOwners.f۱۱۲۸۵a), f۷۲۵۰e.a(fVar), l.f۶۱۶۵a.a(obj3), f۷۲۵۱f.a(r27.getView()), f۷۲۴۸c.a(cVar), f۷۲۴۹d.a(dVar), r9.a(Boolean.valueOf(((Boolean) r29.l(r9)).booleanValue() | r27.getScrollCaptureInProgress$ui_release()))}, P.b.c(1471621628, new V(r27, y3, eVar, 4), r29), r29, 56);
        }
        C۰۲۱۵u0 r3 = r29.v();
        if (r3 != null) {
            r3.f۲۸۶۳d = new f2(i3, 8, r27, eVar);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final AbstractC۰۲۰۹r0 getLocalLifecycleOwner() {
        return b.f۹۶۱۰a;
    }
}
