package p۰۹۰z2;

import A2.AbstractC۰۰۰۱b;
import A2.AbstractC۰۰۰۲c;
import A2.AbstractC۰۰۰۳d;
import A2.r;
import B2.x;
import Y1.n;
import c2.d;
import c2.i;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۴۵m2.j;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public final class V extends AbstractC۰۰۰۱b implements A, InterfaceC۰۹۱۶e, r {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۲۵۳۱m = AtomicReferenceFieldUpdater.newUpdater(V.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۱۲۵۳۲l;

    public V(Object obj) {
        this._state = obj;
    }

    @Override // p۰۹۰z2.z
    public final void b() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // p۰۹۰z2.InterfaceC۰۹۱۷f
    public final Object c(Object obj, d dVar) {
        j(obj);
        return n.f۶۷۷۲a;
    }

    @Override // p۰۹۰z2.z
    public final boolean d(Object obj) {
        l(null, obj);
        return true;
    }

    @Override // A2.AbstractC۰۰۰۱b
    public final AbstractC۰۰۰۳d e() {
        return new W();
    }

    @Override // A2.AbstractC۰۰۰۱b
    public final AbstractC۰۰۰۳d[] f() {
        return new W[2];
    }

    @Override // p۰۹۰z2.T
    public final Object getValue() {
        x xVar = AbstractC۰۰۰۲c.f۱۱۰b;
        Object obj = f۱۲۵۳۱m.get(this);
        if (obj == xVar) {
            return null;
        }
        return obj;
    }

    @Override // A2.r
    public final InterfaceC۰۹۱۶e h(i iVar, int i3, int i4) {
        return (((i3 < 0 || i3 >= 2) && i3 != -2) || i4 != 2) ? H.l(this, iVar, i3, i4) : this;
    }

    public final void j(Object obj) {
        if (obj == null) {
            obj = AbstractC۰۰۰۲c.f۱۱۰b;
        }
        l(null, obj);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ea A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007d, B:30:0x0085, B:33:0x008c, B:34:0x0090, B:36:0x0093, B:46:0x00b4, B:49:0x00c7, B:50:0x00df, B:56:0x00f3, B:53:0x00ea, B:55:0x00f0, B:38:0x0099, B:42:0x00a0, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:50:0x00df->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00c6 -> B:28:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۹۰z2.InterfaceC۰۹۱۶e
    public final java.lang.Object k(p۰۹۰z2.InterfaceC۰۹۱۷f r17, c2.d r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۹۰z2.V.k(z2.f, c2.d):java.lang.Object");
    }

    public final boolean l(Object obj, Object obj2) {
        int i3;
        AbstractC۰۰۰۳d[] r11;
        x xVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۵۳۱m;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !j.a(obj3, obj)) {
                return false;
            }
            if (j.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i4 = this.f۱۲۵۳۲l;
            if ((i4 & 1) != 0) {
                this.f۱۲۵۳۲l = i4 + 2;
                return true;
            }
            int i5 = i4 + 1;
            this.f۱۲۵۳۲l = i5;
            AbstractC۰۰۰۳d[] r12 = this.f۱۰۵h;
            while (true) {
                W[] wArr = (W[]) r12;
                if (wArr != null) {
                    for (W w3 : wArr) {
                        if (w3 != null) {
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = W.f۱۲۵۳۳a;
                                Object obj4 = atomicReferenceFieldUpdater2.get(w3);
                                if (obj4 == null || obj4 == (xVar = H.f۱۲۵۰۰c)) {
                                    break;
                                }
                                x xVar2 = H.f۱۲۴۹۹b;
                                if (obj4 != xVar2) {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(w3, obj4, xVar2)) {
                                            ((C۰۸۶۵g) obj4).resumeWith(n.f۶۷۷۲a);
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(w3) == obj4);
                                } else {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(w3, obj4, xVar)) {
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(w3) == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i3 = this.f۱۲۵۳۲l;
                    if (i3 == i5) {
                        this.f۱۲۵۳۲l = i5 + 1;
                        return true;
                    }
                    r11 = this.f۱۰۵h;
                }
                r12 = r11;
                i5 = i3;
            }
        }
    }
}
