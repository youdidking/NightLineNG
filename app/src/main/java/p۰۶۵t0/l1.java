package p۰۶۵t0;

import B2.p;
import D0.f;
import H.AbstractC۰۲۱۰s;
import X.k;
import Y0.d;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import c2.e;
import com.youdidking.nightlineng.R;
import java.util.LinkedHashMap;
import p۰۴۲m.q0;
import p۰۷۸w2.AbstractC۰۸۵۹a;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.F;
import p۰۷۸w2.h0;
import p۰۷۸w2.n0;
import p۰۷۸w2.o0;
import p۰۸۶y2.b;
import p۰۸۶y2.i;
import p۰۹۰z2.C;
import p۰۹۰z2.H;
import p۰۹۰z2.InterfaceC۰۹۱۶e;
import p۰۹۰z2.K;
import p۰۹۰z2.S;
import p۰۹۰z2.T;
import p۰۹۰z2.V;
import p۰۹۰z2.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f۱۱۲۸۸a = new LinkedHashMap();

    public static final T a(Context context) {
        T t3;
        LinkedHashMap linkedHashMap = f۱۱۲۸۸a;
        synchronized (linkedHashMap) {
            try {
                Object c3 = linkedHashMap.get(context);
                if (c3 == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    b bVarA = i.a(-1, 0, 6);
                    q0 q0Var = new q0(new j1(contentResolver, uriFor, new k1(bVarA, d.r(Looper.getMainLooper())), bVarA, context, null));
                    o0 o0VarB = AbstractC۰۸۸۳z.b();
                    D2.d dVar = F.f۱۱۶۷۶a;
                    c2.i iVarI = k.I(o0VarB, p.f۶۲۸a);
                    S s3 = new S(0L, Long.MAX_VALUE);
                    Float fValueOf = Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                    f fVarG = H.g(q0Var, 1);
                    V vC = H.c(fValueOf);
                    c2.i iVar = (c2.i) fVarG.f۸۳۳e;
                    InterfaceC۰۹۱۶e r5 = (InterfaceC۰۹۱۶e) fVarG.f۸۳۲d;
                    int i3 = s3.equals(K.f۱۲۵۰۷a) ? 1 : 4;
                    y yVar = new y(s3, r5, vC, fValueOf, null);
                    c2.i iVarH = AbstractC۰۸۸۳z.h(iVarI, iVar, true);
                    D2.d dVar2 = F.f۱۱۶۷۶a;
                    if (iVarH != dVar2 && iVarH.O(e.f۷۹۱۶h) == null) {
                        iVarH = iVarH.k(dVar2);
                    }
                    if (i3 == 0) {
                        throw null;
                    }
                    AbstractC۰۸۵۹a h0Var = i3 == 2 ? new h0(iVarH, yVar) : new n0(iVarH, true);
                    h0Var.h0(i3, h0Var, yVar);
                    c3 = new C(vC);
                    linkedHashMap.put(context, c3);
                }
                t3 = (T) c3;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t3;
    }

    public static final AbstractC۰۲۱۰s b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC۰۲۱۰s) {
            return (AbstractC۰۲۱۰s) tag;
        }
        return null;
    }
}
