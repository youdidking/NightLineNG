package p۰۶۴t;

import G0.C۰۱۷۲l;
import N0.a;
import R.j;
import Z1.w;
import android.os.Trace;
import java.util.List;
import p۰۳۱j.x;
import p۰۴۱l2.c;
import p۰۴۳m0.k;
import p۰۴۵m2.u;
import p۰۵۶q0.W;
import p۰۵۶q0.Y;
import p۰۶۱s.i;

/* JADX INFO: loaded from: classes.dex */
public final class H implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۰۹۱۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۱۰۹۲۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f۱۰۹۲۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public W f۱۰۹۲۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۱۰۹۲۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۰۹۲۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۱۰۹۲۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f۱۰۹۲۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۱۰۹۲۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۱۷۲l f۱۰۹۲۸j;

    public H(C۰۱۷۲l r3, int i3, long j3, I i4) {
        this.f۱۰۹۲۸j = r3;
        this.f۱۰۹۱۹a = i3;
        this.f۱۰۹۲۰b = j3;
        this.f۱۰۹۲۱c = i4;
    }

    @Override // p۰۶۴t.x
    public final void a() {
        this.f۱۰۹۲۷i = true;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x011b A[Catch: all -> 0x010a, TryCatch #2 {all -> 0x010a, blocks: (B:57:0x00d4, B:59:0x00dc, B:61:0x00e2, B:65:0x00ee, B:67:0x00fa, B:69:0x0107, B:68:0x00fd, B:72:0x010c, B:73:0x0113, B:75:0x011b, B:79:0x012b, B:80:0x0131), top: B:124:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x012b A[Catch: all -> 0x010a, LOOP:1: B:73:0x0113->B:79:0x012b, LOOP_END, TryCatch #2 {all -> 0x010a, blocks: (B:57:0x00d4, B:59:0x00dc, B:61:0x00e2, B:65:0x00ee, B:67:0x00fa, B:69:0x0107, B:68:0x00fd, B:72:0x010c, B:73:0x0113, B:75:0x011b, B:79:0x012b, B:80:0x0131), top: B:124:0x00d4 }] */
    public final boolean b(C۰۷۹۸a r14) {
        List list;
        List list2;
        if (!c()) {
            return false;
        }
        Object objB = ((i) ((q) this.f۱۰۹۲۸j.f۲۴۴۱b).f۱۰۹۷۴b.invoke()).b(this.f۱۰۹۱۹a);
        boolean z3 = this.f۱۰۹۲۲d != null;
        I i3 = this.f۱۰۹۲۱c;
        if (!z3) {
            long jC = (objB == null || i3.f۱۰۹۲۹a.b(objB) < 0) ? i3.f۱۰۹۳۱c : i3.f۱۰۹۲۹a.c(objB);
            long jA = r14.a();
            if ((!this.f۱۰۹۲۷i || jA <= 0) && jC >= jA) {
                return true;
            }
            long jNanoTime = System.nanoTime();
            Trace.beginSection("compose:lazy:prefetch:compose");
            try {
                d();
                Trace.endSection();
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                if (objB != null) {
                    x xVar = i3.f۱۰۹۲۹a;
                    int iB = xVar.b(objB);
                    i3.f۱۰۹۲۹a.f(I.a(i3, jNanoTime2, iB >= 0 ? xVar.f۸۶۴۴c[iB] : 0L), objB);
                }
                i3.f۱۰۹۳۱c = I.a(i3, jNanoTime2, i3.f۱۰۹۳۱c);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!this.f۱۰۹۲۷i) {
            if (!this.f۱۰۹۲۵g) {
                if (r14.a() <= 0) {
                    return true;
                }
                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                try {
                    this.f۱۰۹۲۶h = f();
                    this.f۱۰۹۲۵g = true;
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            j jVar = this.f۱۰۹۲۶h;
            if (jVar != null) {
                List[] listArr = (List[]) jVar.f۶۳۰۳d;
                int i4 = jVar.f۶۳۰۰a;
                List list3 = (List) jVar.f۶۳۰۲c;
                if (i4 < list3.size()) {
                    if (!(!((H) jVar.f۶۳۰۴e).f۱۰۹۲۴f)) {
                        throw new IllegalStateException("Should not execute nested prefetch on canceled request".toString());
                    }
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (jVar.f۶۳۰۰a < list3.size()) {
                        try {
                            if (listArr[jVar.f۶۳۰۰a] != null) {
                                list = listArr[jVar.f۶۳۰۰a];
                                p۰۴۵m2.j.c(list);
                                while (jVar.f۶۳۰۱b < list.size()) {
                                    if (((H) list.get(jVar.f۶۳۰۱b)).b(r14)) {
                                        jVar.f۶۳۰۱b++;
                                    }
                                }
                                jVar.f۶۳۰۱b = 0;
                                jVar.f۶۳۰۰a++;
                            } else if (r14.a() > 0) {
                                int i5 = jVar.f۶۳۰۰a;
                                y yVar = (y) list3.get(i5);
                                c cVar = yVar.f۱۰۹۹۱a;
                                if (cVar == null) {
                                    list2 = w.f۶۸۷۷h;
                                } else {
                                    w wVar = new w(yVar);
                                    cVar.i(wVar);
                                    list2 = wVar.f۱۰۹۸۹a;
                                }
                                listArr[i5] = list2;
                                list = listArr[jVar.f۶۳۰۰a];
                                p۰۴۵m2.j.c(list);
                                while (jVar.f۶۳۰۱b < list.size()) {
                                    if (((H) list.get(jVar.f۶۳۰۱b)).b(r14)) {
                                        jVar.f۶۳۰۱b++;
                                    }
                                }
                                jVar.f۶۳۰۱b = 0;
                                jVar.f۶۳۰۰a++;
                            }
                            Trace.endSection();
                            return true;
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                    Trace.endSection();
                }
            }
        }
        if (!this.f۱۰۹۲۳e) {
            long j3 = this.f۱۰۹۲۰b;
            int i6 = (int) (3 & j3);
            int i7 = (((i6 & 2) >> 1) * 3) + ((i6 & 1) << 1);
            if ((((int) (j3 >> 33)) & ((1 << (i7 + 13)) - 1)) - 1 != 0) {
                if ((((1 << (18 - i7)) - 1) & ((int) (j3 >> (i7 + 46)))) - 1 != 0) {
                    long jC2 = (objB == null || i3.f۱۰۹۳۰b.b(objB) < 0) ? i3.f۱۰۹۳۲d : i3.f۱۰۹۳۰b.c(objB);
                    long jA2 = r14.a();
                    if ((!this.f۱۰۹۲۷i || jA2 <= 0) && jC2 >= jA2) {
                        return true;
                    }
                    long jNanoTime3 = System.nanoTime();
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        e(j3);
                        Trace.endSection();
                        long jNanoTime4 = System.nanoTime() - jNanoTime3;
                        if (objB != null) {
                            x xVar2 = i3.f۱۰۹۳۰b;
                            int iB2 = xVar2.b(objB);
                            i3.f۱۰۹۳۰b.f(I.a(i3, jNanoTime4, iB2 >= 0 ? xVar2.f۸۶۴۴c[iB2] : 0L), objB);
                        }
                        i3.f۱۰۹۳۲d = I.a(i3, jNanoTime4, i3.f۱۰۹۳۲d);
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
            }
        }
        return false;
    }

    public final boolean c() {
        if (!this.f۱۰۹۲۴f) {
            int iC = ((i) ((q) this.f۱۰۹۲۸j.f۲۴۴۱b).f۱۰۹۷۴b.invoke()).c();
            int i3 = this.f۱۰۹۱۹a;
            if (i3 >= 0 && i3 < iC) {
                return true;
            }
        }
        return false;
    }

    @Override // p۰۶۴t.x
    public final void cancel() {
        if (this.f۱۰۹۲۴f) {
            return;
        }
        this.f۱۰۹۲۴f = true;
        W w3 = this.f۱۰۹۲۲d;
        if (w3 != null) {
            w3.a();
        }
        this.f۱۰۹۲۲d = null;
    }

    public final void d() {
        if (!c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()".toString());
        }
        if (this.f۱۰۹۲۲d != null) {
            throw new IllegalArgumentException("Request was already composed!".toString());
        }
        C۰۱۷۲l r3 = this.f۱۰۹۲۸j;
        i iVar = (i) ((q) r3.f۲۴۴۱b).f۱۰۹۷۴b.invoke();
        int i3 = this.f۱۰۹۱۹a;
        Object objD = iVar.d(i3);
        this.f۱۰۹۲۲d = ((Y) r3.f۲۴۴۲c).a().g(objD, ((q) r3.f۲۴۴۱b).a(objD, i3, iVar.b(i3)));
    }

    public final void e(long j3) {
        if (!(!this.f۱۰۹۲۴f)) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()".toString());
        }
        if (!(!this.f۱۰۹۲۳e)) {
            throw new IllegalArgumentException("Request was already measured!".toString());
        }
        this.f۱۰۹۲۳e = true;
        W w3 = this.f۱۰۹۲۲d;
        if (w3 == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()".toString());
        }
        int iD = w3.d();
        for (int i3 = 0; i3 < iD; i3++) {
            w3.b(i3, j3);
        }
    }

    public final j f() {
        W w3 = this.f۱۰۹۲۲d;
        if (w3 == null) {
            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states".toString());
        }
        u uVar = new u();
        w3.c(new k(uVar, 3));
        List list = (List) uVar.f۹۳۱۲h;
        if (list == null) {
            return null;
        }
        j jVar = new j();
        jVar.f۶۳۰۴e = this;
        jVar.f۶۳۰۲c = list;
        jVar.f۶۳۰۳d = new List[list.size()];
        if (!list.isEmpty()) {
            return jVar;
        }
        throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.f۱۰۹۱۹a);
        sb.append(", constraints = ");
        sb.append((Object) a.k(this.f۱۰۹۲۰b));
        sb.append(", isComposed = ");
        sb.append(this.f۱۰۹۲۲d != null);
        sb.append(", isMeasured = ");
        sb.append(this.f۱۰۹۲۳e);
        sb.append(", isCanceled = ");
        sb.append(this.f۱۰۹۲۴f);
        sb.append(" }");
        return sb.toString();
    }
}
