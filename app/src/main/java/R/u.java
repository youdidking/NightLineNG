package R;

import E.C0;
import G0.C۰۱۷۲l;
import H.C۰۱۸۱d;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۴۱l2.c f۶۳۵۰a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۶۳۵۲c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E1.n f۶۳۵۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۶۳۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t f۶۳۵۸i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f۶۳۵۱b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A2.y f۶۳۵۳d = new A2.y(8, this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f۶۳۵۴e = new C0(11, this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J.d f۶۳۵۵f = new J.d(new t[16]);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f۶۳۵۹j = -1;

    public u(p۰۴۱l2.c cVar) {
        this.f۶۳۵۰a = cVar;
    }

    public static final boolean a(u uVar) {
        boolean z3;
        Set set;
        synchronized (uVar.f۶۳۵۵f) {
            z3 = uVar.f۶۳۵۲c;
        }
        if (z3) {
            return false;
        }
        boolean z4 = false;
        while (true) {
            AtomicReference atomicReference = uVar.f۶۳۵۱b;
            Object obj = atomicReference.get();
            Set set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C۰۱۸۱d.z("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                while (true) {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set2 = set;
                    } else if (atomicReference.get() != obj) {
                    }
                }
            }
            if (set2 == null) {
                return z4;
            }
            synchronized (uVar.f۶۳۵۵f) {
                J.d dVar = uVar.f۶۳۵۵f;
                int i3 = dVar.f۴۰۱۵j;
                if (i3 > 0) {
                    Object[] objArr = dVar.f۴۰۱۳h;
                    int i4 = 0;
                    do {
                        z4 = ((t) objArr[i4]).b(set2) || z4;
                        i4++;
                    } while (i4 < i3);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f۶۳۵۵f) {
            J.d dVar = this.f۶۳۵۵f;
            int i3 = dVar.f۴۰۱۵j;
            if (i3 > 0) {
                Object[] objArr = dVar.f۴۰۱۳h;
                int i4 = 0;
                do {
                    t tVar = (t) objArr[i4];
                    ((p۰۳۱j.y) tVar.f۶۳۴۲e.f۲۳۱h).a();
                    tVar.f۶۳۴۳f.a();
                    ((p۰۳۱j.y) tVar.f۶۳۴۸k.f۲۳۱h).a();
                    tVar.f۶۳۴۹l.clear();
                    i4++;
                } while (i4 < i3);
            }
        }
    }

    public final void c(Object obj, p۰۴۱l2.c cVar, p۰۴۱l2.a aVar) {
        Object obj2;
        t tVar;
        synchronized (this.f۶۳۵۵f) {
            J.d dVar = this.f۶۳۵۵f;
            int i3 = dVar.f۴۰۱۵j;
            if (i3 <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = dVar.f۴۰۱۳h;
            int i4 = 0;
            while (true) {
                obj2 = objArr[i4];
                if (((t) obj2).f۶۳۳۸a == cVar) {
                    break;
                }
                i4++;
                if (i4 >= i3) {
                    obj2 = null;
                    break;
                }
            }
            tVar = (t) obj2;
            if (tVar == null) {
                p۰۴۵m2.j.d(cVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                p۰۴۵m2.x.d(1, cVar);
                tVar = new t(cVar);
                dVar.b(tVar);
            }
        }
        boolean z3 = this.f۶۳۵۷h;
        t tVar2 = this.f۶۳۵۸i;
        long j3 = this.f۶۳۵۹j;
        if (j3 == -1 || j3 == C۰۱۸۱d.C()) {
            try {
                this.f۶۳۵۷h = false;
                this.f۶۳۵۸i = tVar;
                this.f۶۳۵۹j = Thread.currentThread().getId();
                tVar.a(obj, this.f۶۳۵۴e, aVar);
                return;
            } finally {
                this.f۶۳۵۸i = tVar2;
                this.f۶۳۵۷h = z3;
                this.f۶۳۵۹j = j3;
            }
        }
        C۰۱۸۱d.X("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j3 + "), currentThread={id=" + C۰۱۸۱d.C() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        throw null;
    }

    public final void d() {
        A2.y yVar = this.f۶۳۵۳d;
        C۰۱۷۲l r3 = n.f۶۳۱۹a;
        n.f(m.f۶۳۱۷k);
        synchronized (n.f۶۳۲۰b) {
            n.f۶۳۲۵g = Z1.n.r0(n.f۶۳۲۵g, yVar);
        }
        this.f۶۳۵۶g = new E1.n(yVar);
    }
}
