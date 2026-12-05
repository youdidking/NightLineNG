package p۰۶۲s0;

import Q.j;
import Y1.n;
import Z1.x;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import p۰۳۳j1.i;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۵۴p.X;
import p۰۶۴t.G;
import p۰۶۵t0.T;
import p۰۶۵t0.U;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۹x.O;
import p۰۷۹x.l0;
import p۰۸۷z.s;
import p۰۸۷z.y;
import p۰۸۹z1.f;
import p۰۸۹z1.g;

/* JADX INFO: loaded from: classes.dex */
public final class M extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۵۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۵۶۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(int i3, Object obj) {
        super(0);
        this.f۱۰۵۶۴i = i3;
        this.f۱۰۵۶۵j = obj;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۱۰۵۶۴i) {
            case 0:
                N n3 = (N) this.f۱۰۵۶۵j;
                n3.a().a(n3.f۱۰۵۸۵t);
                return n.f۶۷۷۲a;
            case 1:
                b0 b0Var = ((b0) this.f۱۰۵۶۵j).f۱۰۶۵۷v;
                if (b0Var != null) {
                    b0Var.W0();
                }
                return n.f۶۷۷۲a;
            case 2:
                p۰۰۱a0.M m3 = b0.f۱۰۶۳۷N;
                ((c) this.f۱۰۵۶۵j).i(m3);
                m3.f۶۹۰۲B = m3.f۶۹۱۷v.b(m3.f۶۹۲۰y, m3.f۶۹۰۱A, m3.f۶۹۲۱z);
                return n.f۶۷۷۲a;
            case 3:
                return new G((j) this.f۱۰۵۶۵j, x.f۶۸۷۸h);
            case 4:
                AbstractC۰۸۸۳z.c(((T) this.f۱۰۵۶۵j).f۱۱۱۵۲j, null);
                return n.f۶۷۷۲a;
            case 5:
                ((U) this.f۱۰۵۶۵j).f۱۱۱۵۵b = null;
                return n.f۶۷۷۲a;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                return X.k.i((Context) this.f۱۰۵۶۵j);
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                return this.f۱۰۵۶۵j;
            case i.BYTES_FIELD_NUMBER /* 8 */:
                ((p۰۵۰o.n) this.f۱۰۵۶۵j).f۹۵۹۴a.setValue(p۰۵۰o.k.f۹۵۹۲a);
                return n.f۶۷۷۲a;
            case 9:
                return ((O) this.f۱۰۵۶۵j).d();
            case 10:
                return new l0((X) this.f۱۰۵۶۵j, 0.0f);
            case 11:
                Object systemService = ((View) ((s) this.f۱۰۵۶۵j).f۱۲۳۰۵i).getContext().getSystemService("input_method");
                p۰۴۵m2.j.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 12:
                return new BaseInputConnection(((y) this.f۱۰۵۶۵j).f۱۲۳۳۳a, false);
            default:
                g gVar = (g) this.f۱۰۵۶۵j;
                String str = gVar.f۱۲۴۷۱i;
                p۰۸۹z1.c cVar = new p۰۸۹z1.c();
                cVar.f۱۲۴۵۷a = null;
                f fVar = new f(gVar.f۱۲۴۷۰h, gVar.f۱۲۴۷۱i, cVar, gVar.f۱۲۴۷۲j);
                fVar.setWriteAheadLoggingEnabled(gVar.f۱۲۴۷۴l);
                return fVar;
        }
    }
}
