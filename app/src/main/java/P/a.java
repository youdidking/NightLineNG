package P;

import B.C۰۰۰۴a;
import E.f2;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.C۰۲۱۶v;
import java.util.ArrayList;
import p۰۴۱l2.g;
import p۰۴۵m2.j;
import p۰۴۵m2.x;

/* JADX INFO: loaded from: classes.dex */
public final class a implements p۰۴۱l2.e, p۰۴۱l2.f, g, Y1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۶۱۱۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f۶۱۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f۶۱۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C۰۲۱۵u0 f۶۱۱۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f۶۱۱۵l;

    public a(int i3, Object obj, boolean z3) {
        this.f۶۱۱۱h = i3;
        this.f۶۱۱۲i = z3;
        this.f۶۱۱۳j = obj;
    }

    public final Object a(Object obj, C۰۲۰۷q r5, int i3) {
        r5.b0(this.f۶۱۱۱h);
        c(r5);
        int iA = r5.g(this) ? b.a(2, 1) : b.a(1, 1);
        Object obj2 = this.f۶۱۱۳j;
        j.d(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        x.d(3, obj2);
        Object objF = ((p۰۴۱l2.f) obj2).f(obj, r5, Integer.valueOf(iA | i3));
        C۰۲۱۵u0 r6 = r5.v();
        if (r6 != null) {
            r6.f۲۸۶۳d = new f2(i3, 3, this, obj);
        }
        return objF;
    }

    public final Object b(Object obj, Object obj2, C۰۲۰۷q r11, int i3) {
        r11.b0(this.f۶۱۱۱h);
        c(r11);
        int iA = r11.g(this) ? b.a(2, 2) : b.a(1, 2);
        Object obj3 = this.f۶۱۱۳j;
        j.d(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        x.d(4, obj3);
        Object objE = ((g) obj3).e(obj, obj2, r11, Integer.valueOf(iA | i3));
        C۰۲۱۵u0 r12 = r11.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new C۰۰۰۴a(this, obj, obj2, i3, 3);
        }
        return objE;
    }

    public final void c(C۰۲۰۷q r5) {
        C۰۲۱۵u0 r3;
        if (!this.f۶۱۱۲i || (r3 = r5.C()) == null) {
            return;
        }
        r5.getClass();
        r3.f۲۸۶۰a |= 1;
        if (b.d(this.f۶۱۱۴k, r3)) {
            this.f۶۱۱۴k = r3;
            return;
        }
        ArrayList arrayList = this.f۶۱۱۵l;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f۶۱۱۵l = arrayList;
        } else {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (b.d((C۰۲۱۵u0) arrayList.get(i3), r3)) {
                    arrayList.set(i3, r3);
                    return;
                }
            }
        }
        arrayList.add(r3);
    }

    public final void d(Y1.c cVar) {
        if (j.a(this.f۶۱۱۳j, cVar)) {
            return;
        }
        boolean z3 = this.f۶۱۱۳j == null;
        this.f۶۱۱۳j = cVar;
        if (z3 || !this.f۶۱۱۲i) {
            return;
        }
        C۰۲۱۵u0 r6 = this.f۶۱۱۴k;
        if (r6 != null) {
            C۰۲۱۶v r3 = r6.f۲۸۶۱b;
            if (r3 != null) {
                r3.q(r6, null);
            }
            this.f۶۱۱۴k = null;
        }
        ArrayList arrayList = this.f۶۱۱۵l;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                C۰۲۱۵u0 r4 = (C۰۲۱۵u0) arrayList.get(i3);
                C۰۲۱۶v r5 = r4.f۲۸۶۱b;
                if (r5 != null) {
                    r5.q(r4, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // p۰۴۱l2.g
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        return b(obj, obj2, (C۰۲۰۷q) obj3, ((Number) obj4).intValue());
    }

    @Override // p۰۴۱l2.f
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3) {
        return a(obj, (C۰۲۰۷q) obj2, ((Number) obj3).intValue());
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        int iIntValue = ((Number) obj2).intValue();
        r4.b0(this.f۶۱۱۱h);
        c(r4);
        int iA = iIntValue | (r4.g(this) ? b.a(2, 0) : b.a(1, 0));
        Object obj3 = this.f۶۱۱۳j;
        j.d(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        x.d(2, obj3);
        Object objInvoke = ((p۰۴۱l2.e) obj3).invoke(r4, Integer.valueOf(iA));
        C۰۲۱۵u0 r5 = r4.v();
        if (r5 != null) {
            x.d(2, this);
            r5.f۲۸۶۳d = this;
        }
        return objInvoke;
    }
}
