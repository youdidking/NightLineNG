package B;

import android.os.Bundle;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۲o;
import java.util.Map;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.s0;

/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۲۱۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۲۱۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۲۱۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f۲۱۷d;

    public T(int i3) {
        this.f۲۱۴a = i3;
        switch (i3) {
            case 2:
                this.f۲۱۵b = false;
                Y1.e[] eVarArr = Y1.e.f۶۷۶۰h;
                this.f۲۱۶c = X.k.D(C۰۷۸۰o.f۱۰۷۱۳j);
                this.f۲۱۷d = new s0(new p۰۶۲s0.f0(1));
                break;
            default:
                long[] jArr = p۰۳۱j.E.f۸۵۵۲a;
                this.f۲۱۶c = new p۰۳۱j.y();
                this.f۲۱۷d = new J.d(new p۰۴۱l2.a[16]);
                break;
        }
    }

    public static final void a(T t3) {
        ((p۰۳۱j.y) t3.f۲۱۶c).a();
        int i3 = 0;
        t3.f۲۱۵b = false;
        J.d dVar = (J.d) t3.f۲۱۷d;
        int i4 = dVar.f۴۰۱۵j;
        if (i4 > 0) {
            Object[] objArr = dVar.f۴۰۱۳h;
            do {
                ((p۰۴۱l2.a) objArr[i3]).invoke();
                i3++;
            } while (i3 < i4);
        }
        dVar.h();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[LOOP:0: B:5:0x000f->B:19:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[SYNTHETIC] */
    public static final void b(T t3) {
        p۰۳۱j.y yVar = (p۰۳۱j.y) t3.f۲۱۶c;
        Object[] objArr = yVar.f۸۶۴۹b;
        long[] jArr = yVar.f۸۶۴۸a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            Y.s sVar = (Y.s) objArr[(i3 << 3) + i5];
                            sVar.getClass();
                            Y.r rVar = (Y.r) ((p۰۳۱j.y) Y.d.F(sVar).f۲۱۶c).e(sVar);
                            if (rVar == null) {
                                Y0.d.S("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            sVar.f۶۷۵۳w = rVar;
                        }
                        j3 >>= 8;
                    }
                    if (i4 == 8) {
                        if (i3 != length) {
                            i3++;
                        }
                    }
                } else if (i3 != length) {
                    i3++;
                }
            }
        }
        yVar.a();
        t3.f۲۱۵b = false;
        ((J.d) t3.f۲۱۷d).h();
    }

    public void c(p۰۶۲s0.E e3) {
        if (!e3.D()) {
            Y0.d.R("DepthSortedSet.add called on an unattached node");
            throw null;
        }
        if (this.f۲۱۵b) {
            Y1.d dVar = (Y1.d) this.f۲۱۶c;
            Integer num = (Integer) ((Map) dVar.getValue()).get(e3);
            if (num == null) {
                ((Map) dVar.getValue()).put(e3, Integer.valueOf(e3.f۱۰۴۸۹q));
            } else {
                if (num.intValue() != e3.f۱۰۴۸۹q) {
                    Y0.d.R("invalid node depth");
                    throw null;
                }
            }
        }
        ((s0) this.f۲۱۷d).add(e3);
    }

    public boolean d(p۰۶۲s0.E e3) {
        boolean zContains = ((s0) this.f۲۱۷d).contains(e3);
        if (!this.f۲۱۵b || zContains == ((Map) ((Y1.d) this.f۲۱۶c).getValue()).containsKey(e3)) {
            return zContains;
        }
        Y0.d.R("inconsistency in TreeSet");
        throw null;
    }

    public int e() {
        C۰۰۱۸o r3 = (C۰۰۱۸o) this.f۲۱۷d;
        int i3 = r3.f۳۲۷b;
        int i4 = r3.f۳۲۸c;
        if (i3 < i4) {
            return 2;
        }
        return i3 > i4 ? 1 : 3;
    }

    public void f() {
        p۰۸۱x1.f fVar = (p۰۸۱x1.f) this.f۲۱۶c;
        C۰۵۰۸v r3 = fVar.e();
        if (r3.f۷۵۱۷c != EnumC۰۵۰۲o.f۷۵۰۷i) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        r3.a(new p۰۸۱x1.b(fVar));
        ((p۰۸۱x1.e) this.f۲۱۷d).c(r3);
        this.f۲۱۵b = true;
    }

    public void g(Bundle bundle) {
        if (!this.f۲۱۵b) {
            f();
        }
        C۰۵۰۸v r3 = ((p۰۸۱x1.f) this.f۲۱۶c).e();
        if (!(!(r3.f۷۵۱۷c.compareTo(EnumC۰۵۰۲o.f۷۵۰۹k) >= 0))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + r3.f۷۵۱۷c).toString());
        }
        p۰۸۱x1.e eVar = (p۰۸۱x1.e) this.f۲۱۷d;
        if (!eVar.f۱۲۱۴۵b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!eVar.f۱۲۱۴۷d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        eVar.f۱۲۱۴۶c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f۱۲۱۴۷d = true;
    }

    public void h(Bundle bundle) {
        p۰۴۵m2.j.f(bundle, "outBundle");
        p۰۸۱x1.e eVar = (p۰۸۱x1.e) this.f۲۱۷d;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f۱۲۱۴۶c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        p۰۲۷i.f fVar = eVar.f۱۲۱۴۴a;
        fVar.getClass();
        p۰۲۷i.d dVar = new p۰۲۷i.d(fVar);
        fVar.f۸۴۹۵j.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((p۰۸۱x1.d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public boolean i(p۰۶۲s0.E e3) {
        if (!e3.D()) {
            Y0.d.R("DepthSortedSet.remove called on an unattached node");
            throw null;
        }
        boolean zRemove = ((s0) this.f۲۱۷d).remove(e3);
        if (this.f۲۱۵b) {
            if (!p۰۴۵m2.j.a((Integer) ((Map) ((Y1.d) this.f۲۱۶c).getValue()).remove(e3), zRemove ? Integer.valueOf(e3.f۱۰۴۸۹q) : null)) {
                Y0.d.R("invalid node depth");
                throw null;
            }
        }
        return zRemove;
    }

    public String toString() {
        String str;
        switch (this.f۲۱۴a) {
            case 0:
                StringBuilder sb = new StringBuilder("SingleSelectionLayout(isStartHandle=");
                sb.append(this.f۲۱۵b);
                sb.append(", crossed=");
                int iE = e();
                if (iE == 1) {
                    str = "CROSSED";
                } else if (iE != 2) {
                    str = iE != 3 ? "null" : "COLLAPSED";
                } else {
                    str = "NOT_CROSSED";
                }
                sb.append(str);
                sb.append(", info=\n\t");
                sb.append((C۰۰۱۸o) this.f۲۱۷d);
                sb.append(')');
                return sb.toString();
            case 1:
            default:
                return super.toString();
            case 2:
                return ((s0) this.f۲۱۷d).toString();
        }
    }

    public T(p۰۸۱x1.f fVar) {
        this.f۲۱۴a = 3;
        this.f۲۱۶c = fVar;
        this.f۲۱۷d = new p۰۸۱x1.e();
    }

    public T(boolean z3, C۰۰۲۰q r3, C۰۰۱۸o r4) {
        this.f۲۱۴a = 0;
        this.f۲۱۵b = z3;
        this.f۲۱۶c = r3;
        this.f۲۱۷d = r4;
    }
}
