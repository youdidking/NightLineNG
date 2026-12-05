package H;

import B.C۰۰۲۶x;
import R.C۰۴۳۴c;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends AbstractC۰۲۱۰s {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p۰۹۰z2.V f۲۵۶۰v = p۰۹۰z2.H.c(N.b.f۴۵۸۳k);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AtomicReference f۲۵۶۱w = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۱۸۹h f۲۵۶۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۲۵۶۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p۰۷۸w2.X f۲۵۶۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f۲۵۶۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f۲۵۶۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f۲۵۶۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p۰۳۱j.B f۲۵۶۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J.d f۲۵۶۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f۲۵۷۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f۲۵۷۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f۲۵۷۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f۲۵۷۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f۲۵۷۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Set f۲۵۷۵n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC۰۸۶۴f f۲۵۷۶o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public B.X f۲۵۷۷p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۲۵۷۸q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p۰۹۰z2.V f۲۵۷۹r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p۰۷۸w2.a0 f۲۵۸۰s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c2.i f۲۵۸۱t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final X f۲۵۸۲u;

    public B0(c2.i iVar) {
        C۰۱۸۹h r3 = new C۰۱۸۹h(new A.h(8, this));
        this.f۲۵۶۲a = r3;
        this.f۲۵۶۳b = new Object();
        this.f۲۵۶۶e = new ArrayList();
        this.f۲۵۶۸g = new p۰۳۱j.B();
        this.f۲۵۶۹h = new J.d(new C۰۲۱۶v[16]);
        this.f۲۵۷۰i = new ArrayList();
        this.f۲۵۷۱j = new ArrayList();
        this.f۲۵۷۲k = new LinkedHashMap();
        this.f۲۵۷۳l = new LinkedHashMap();
        this.f۲۵۷۹r = p۰۹۰z2.H.c(EnumC۰۲۱۷v0.f۲۸۸۹j);
        p۰۷۸w2.a0 a0Var = new p۰۷۸w2.a0((p۰۷۸w2.X) iVar.O(C۰۸۷۹v.f۱۱۷۶۲i));
        a0Var.Q(new E.C0(7, this));
        this.f۲۵۸۰s = a0Var;
        this.f۲۵۸۱t = iVar.k(r3).k(a0Var);
        this.f۲۵۸۲u = new X(7);
    }

    public static /* synthetic */ void C(B0 b3, Exception exc, boolean z3, int i3) throws Exception {
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        b3.B(exc, null, z3);
    }

    public static final C۰۲۱۶v q(B0 b3, C۰۲۱۶v r6, p۰۳۱j.B b4) {
        C۰۴۳۴c r5;
        b3.getClass();
        if (r6.f۲۸۸۶z.f۲۷۹۹E || r6.f۲۸۶۷A) {
            return null;
        }
        Set set = b3.f۲۵۷۵n;
        if (set != null && set.contains(r6)) {
            return null;
        }
        E.C0 c3 = new E.C0(8, r6);
        C۰۰۲۶x r3 = new C۰۰۲۶x(r6, 13, b4);
        R.g gVarK = R.n.k();
        C۰۴۳۴c r4 = gVarK instanceof C۰۴۳۴c ? (C۰۴۳۴c) gVarK : null;
        if (r4 == null || (r5 = r4.B(c3, r3)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
        }
        try {
            R.g gVarJ = r5.j();
            if (b4 != null) {
                try {
                    if (b4.h()) {
                        B.e0 e0Var = new B.e0(b4, 3, r6);
                        C۰۲۰۷q r7 = r6.f۲۸۸۶z;
                        if (!(!r7.f۲۷۹۹E)) {
                            C۰۱۸۱d.y("Preparing a composition while composing is not supported");
                            throw null;
                        }
                        r7.f۲۷۹۹E = true;
                        try {
                            e0Var.invoke();
                            r7.f۲۷۹۹E = false;
                        } catch (Throwable th) {
                            r7.f۲۷۹۹E = false;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    R.g.p(gVarJ);
                    throw th2;
                }
            }
            boolean zW = r6.w();
            R.g.p(gVarJ);
            s(r5);
            if (!zW) {
                r6 = null;
            }
            return r6;
        } catch (Throwable th3) {
            s(r5);
            throw th3;
        }
    }

    public static final boolean r(B0 b3) {
        boolean z3;
        List listX;
        synchronized (b3.f۲۵۶۳b) {
            z3 = true;
            if (!b3.f۲۵۶۸g.g()) {
                J.f fVar = new J.f(b3.f۲۵۶۸g);
                b3.f۲۵۶۸g = new p۰۳۱j.B();
                synchronized (b3.f۲۵۶۳b) {
                    listX = b3.x();
                }
                try {
                    int size = listX.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((C۰۲۱۶v) listX.get(i3)).y(fVar);
                        if (((EnumC۰۲۱۷v0) b3.f۲۵۷۹r.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۸۸i) <= 0) {
                            break;
                        }
                    }
                    synchronized (b3.f۲۵۶۳b) {
                        b3.f۲۵۶۸g = new p۰۳۱j.B();
                    }
                    synchronized (b3.f۲۵۶۳b) {
                        if (b3.u() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
                        }
                        if (!b3.f۲۵۶۹h.m() && !b3.v()) {
                            z3 = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (b3.f۲۵۶۳b) {
                        p۰۳۱j.B b4 = b3.f۲۵۶۸g;
                        b4.getClass();
                        Iterator it = fVar.iterator();
                        while (true) {
                            p۰۶۷t2.g gVar = (p۰۶۷t2.g) it;
                            if (!gVar.hasNext()) {
                                throw th;
                            }
                            Object next = gVar.next();
                            b4.f۸۵۴۶b[b4.d(next)] = next;
                        }
                    }
                }
            } else if (!b3.f۲۵۶۹h.m() && !b3.v()) {
                z3 = false;
            }
        }
        return z3;
    }

    public static void s(C۰۴۳۴c r3) {
        try {
            if (r3.v() instanceof R.h) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
            r3.c();
        } catch (Throwable th) {
            r3.c();
            throw th;
        }
    }

    public static final void z(ArrayList arrayList, B0 b3, C۰۲۱۶v r5) {
        arrayList.clear();
        synchronized (b3.f۲۵۶۳b) {
            Iterator it = b3.f۲۵۷۱j.iterator();
            while (it.hasNext()) {
                AbstractC۰۱۷۸b0 r3 = (AbstractC۰۱۷۸b0) it.next();
                r3.getClass();
                if (p۰۴۵m2.j.a(null, r5)) {
                    arrayList.add(r3);
                    it.remove();
                }
            }
        }
    }

    public final List A(List list, p۰۳۱j.B b3) {
        C۰۴۳۴c r6;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj2 = list.get(i3);
            ((AbstractC۰۱۷۸b0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            C۰۲۱۶v r5 = (C۰۲۱۶v) entry.getKey();
            List list2 = (List) entry.getValue();
            C۰۱۸۱d.T(!r5.f۲۸۸۶z.f۲۷۹۹E);
            E.C0 c3 = new E.C0(8, r5);
            C۰۰۲۶x r7 = new C۰۰۲۶x(r5, 13, b3);
            R.g gVarK = R.n.k();
            C۰۴۳۴c r8 = gVarK instanceof C۰۴۳۴c ? (C۰۴۳۴c) gVarK : null;
            if (r8 == null || (r6 = r8.B(c3, r7)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                R.g gVarJ = r6.j();
                try {
                    synchronized (this.f۲۵۶۳b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            AbstractC۰۱۷۸b0 r14 = (AbstractC۰۱۷۸b0) list2.get(i4);
                            LinkedHashMap linkedHashMap = this.f۲۵۷۲k;
                            r14.getClass();
                            List list3 = (List) linkedHashMap.get(null);
                            if (list3 != null) {
                                Object objZ = Z1.t.Z(list3);
                                if (list3.isEmpty()) {
                                    linkedHashMap.remove(null);
                                }
                                obj = objZ;
                            } else {
                                obj = null;
                            }
                            arrayList.add(new Y1.g(r14, obj));
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        if (((Y1.g) arrayList.get(i5)).f۶۷۶۲i != null) {
                            int size4 = arrayList.size();
                            for (int i6 = 0; i6 < size4; i6++) {
                                if (((Y1.g) arrayList.get(i6)).f۶۷۶۲i == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i7 = 0; i7 < size5; i7++) {
                                        Y1.g gVar = (Y1.g) arrayList.get(i7);
                                        if (gVar.f۶۷۶۲i == null) {
                                        }
                                    }
                                    synchronized (this.f۲۵۶۳b) {
                                        Z1.t.Y(this.f۲۵۷۱j, arrayList3);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i8 = 0; i8 < size6; i8++) {
                                        Object obj3 = arrayList.get(i8);
                                        if (((Y1.g) obj3).f۶۷۶۲i != null) {
                                            arrayList4.add(obj3);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    r5.p(arrayList);
                    R.g.p(gVarJ);
                    s(r6);
                } catch (Throwable th) {
                    R.g.p(gVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                s(r6);
                throw th2;
            }
        }
        return Z1.n.z0(map.keySet());
    }

    public final void B(Exception exc, C۰۲۱۶v r4, boolean z3) throws Exception {
        if (!((Boolean) f۲۵۶۱w.get()).booleanValue() || (exc instanceof C۰۱۹۷l)) {
            synchronized (this.f۲۵۶۳b) {
                B.X x3 = this.f۲۵۷۷p;
                if (x3 != null) {
                    throw ((Exception) x3.f۲۳۱h);
                }
                this.f۲۵۷۷p = new B.X(exc);
            }
            throw exc;
        }
        synchronized (this.f۲۵۶۳b) {
            try {
                int i3 = AbstractC۰۱۷۷b.f۲۷۳۷b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f۲۵۷۰i.clear();
                this.f۲۵۶۹h.h();
                this.f۲۵۶۸g = new p۰۳۱j.B();
                this.f۲۵۷۱j.clear();
                this.f۲۵۷۲k.clear();
                this.f۲۵۷۳l.clear();
                this.f۲۵۷۷p = new B.X(exc);
                if (r4 != null) {
                    D(r4);
                }
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(C۰۲۱۶v r3) {
        ArrayList arrayList = this.f۲۵۷۴m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f۲۵۷۴m = arrayList;
        }
        if (!arrayList.contains(r3)) {
            arrayList.add(r3);
        }
        this.f۲۵۶۶e.remove(r3);
        this.f۲۵۶۷f = null;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void a(C۰۲۱۶v r8, P.a aVar) throws Exception {
        C۰۴۳۴c r3;
        boolean z3 = r8.f۲۸۸۶z.f۲۷۹۹E;
        try {
            E.C0 c3 = new E.C0(8, r8);
            C۰۰۲۶x r4 = new C۰۰۲۶x(r8, 13, null);
            R.g gVarK = R.n.k();
            C۰۴۳۴c r5 = gVarK instanceof C۰۴۳۴c ? (C۰۴۳۴c) gVarK : null;
            if (r5 == null || (r3 = r5.B(c3, r4)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                R.g gVarJ = r3.j();
                try {
                    r8.k(aVar);
                    R.g.p(gVarJ);
                    s(r3);
                    if (!z3) {
                        R.n.k().m();
                    }
                    synchronized (this.f۲۵۶۳b) {
                        if (((EnumC۰۲۱۷v0) this.f۲۵۷۹r.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۸۸i) > 0 && !x().contains(r8)) {
                            this.f۲۵۶۶e.add(r8);
                            this.f۲۵۶۷f = null;
                        }
                    }
                    try {
                        y(r8);
                        try {
                            r8.f();
                            r8.h();
                            if (z3) {
                                return;
                            }
                            R.n.k().m();
                        } catch (Exception e3) {
                            C(this, e3, false, 6);
                        }
                    } catch (Exception e4) {
                        B(e4, r8, true);
                    }
                } catch (Throwable th) {
                    R.g.p(gVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                s(r3);
                throw th2;
            }
        } catch (Exception e5) {
            B(e5, r8, true);
        }
    }

    @Override // H.AbstractC۰۲۱۰s
    public final boolean c() {
        return ((Boolean) f۲۵۶۱w.get()).booleanValue();
    }

    @Override // H.AbstractC۰۲۱۰s
    public final boolean d() {
        return false;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final boolean e() {
        return false;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final int g() {
        return 1000;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final c2.i h() {
        return this.f۲۵۸۱t;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void i(C۰۲۱۶v r3) {
        InterfaceC۰۸۶۴f r4;
        synchronized (this.f۲۵۶۳b) {
            if (this.f۲۵۶۹h.i(r3)) {
                r4 = null;
            } else {
                this.f۲۵۶۹h.b(r3);
                r4 = u();
            }
        }
        if (r4 != null) {
            r4.resumeWith(Y1.n.f۶۷۷۲a);
        }
    }

    @Override // H.AbstractC۰۲۱۰s
    public final AbstractC۰۱۷۶a0 j(AbstractC۰۱۷۸b0 r3) {
        AbstractC۰۱۷۶a0 r4;
        synchronized (this.f۲۵۶۳b) {
            r4 = (AbstractC۰۱۷۶a0) this.f۲۵۷۳l.remove(r3);
        }
        return r4;
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void m(C۰۲۱۶v r3) {
        synchronized (this.f۲۵۶۳b) {
            try {
                Set linkedHashSet = this.f۲۵۷۵n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f۲۵۷۵n = linkedHashSet;
                }
                linkedHashSet.add(r3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void p(C۰۲۱۶v r3) {
        synchronized (this.f۲۵۶۳b) {
            this.f۲۵۶۶e.remove(r3);
            this.f۲۵۶۷f = null;
            this.f۲۵۶۹h.n(r3);
            this.f۲۵۷۰i.remove(r3);
        }
    }

    public final void t() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.f۲۵۶۳b) {
            if (((EnumC۰۲۱۷v0) this.f۲۵۷۹r.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۹۱l) >= 0) {
                p۰۹۰z2.V v3 = this.f۲۵۷۹r;
                EnumC۰۲۱۷v0 r3 = EnumC۰۲۱۷v0.f۲۸۸۸i;
                v3.getClass();
                v3.l(null, r3);
            }
        }
        this.f۲۵۸۰s.b(null);
    }

    public final InterfaceC۰۸۶۴f u() {
        p۰۹۰z2.V v3 = this.f۲۵۷۹r;
        int iCompareTo = ((EnumC۰۲۱۷v0) v3.getValue()).compareTo(EnumC۰۲۱۷v0.f۲۸۸۸i);
        ArrayList arrayList = this.f۲۵۷۱j;
        ArrayList arrayList2 = this.f۲۵۷۰i;
        J.d dVar = this.f۲۵۶۹h;
        if (iCompareTo <= 0) {
            this.f۲۵۶۶e.clear();
            this.f۲۵۶۷f = Z1.w.f۶۸۷۷h;
            this.f۲۵۶۸g = new p۰۳۱j.B();
            dVar.h();
            arrayList2.clear();
            arrayList.clear();
            this.f۲۵۷۴m = null;
            InterfaceC۰۸۶۴f r3 = this.f۲۵۷۶o;
            if (r3 != null) {
                r3.q(null);
            }
            this.f۲۵۷۶o = null;
            this.f۲۵۷۷p = null;
            return null;
        }
        B.X x3 = this.f۲۵۷۷p;
        EnumC۰۲۱۷v0 r6 = EnumC۰۲۱۷v0.f۲۸۹۲m;
        EnumC۰۲۱۷v0 r7 = EnumC۰۲۱۷v0.f۲۸۸۹j;
        if (x3 == null) {
            if (this.f۲۵۶۴c == null) {
                this.f۲۵۶۸g = new p۰۳۱j.B();
                dVar.h();
                if (v()) {
                    r7 = EnumC۰۲۱۷v0.f۲۸۹۰k;
                }
            } else {
                r7 = (dVar.m() || this.f۲۵۶۸g.h() || (arrayList2.isEmpty() ^ true) || (arrayList.isEmpty() ^ true) || v()) ? r6 : EnumC۰۲۱۷v0.f۲۸۹۱l;
            }
        }
        v3.getClass();
        v3.l(null, r7);
        if (r7 != r6) {
            return null;
        }
        InterfaceC۰۸۶۴f r4 = this.f۲۵۷۶o;
        this.f۲۵۷۶o = null;
        return r4;
    }

    public final boolean v() {
        return (this.f۲۵۷۸q || this.f۲۵۶۲a.f۲۷۶۰m.get() == 0) ? false : true;
    }

    public final boolean w() {
        boolean z3;
        synchronized (this.f۲۵۶۳b) {
            z3 = this.f۲۵۶۸g.h() || this.f۲۵۶۹h.m() || v();
        }
        return z3;
    }

    public final List x() {
        List arrayList = this.f۲۵۶۷f;
        if (arrayList == null) {
            ArrayList arrayList2 = this.f۲۵۶۶e;
            arrayList = arrayList2.isEmpty() ? Z1.w.f۶۸۷۷h : new ArrayList(arrayList2);
            this.f۲۵۶۷f = arrayList;
        }
        return arrayList;
    }

    public final void y(C۰۲۱۶v r7) {
        synchronized (this.f۲۵۶۳b) {
            ArrayList arrayList = this.f۲۵۷۱j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((AbstractC۰۱۷۸b0) arrayList.get(i3)).getClass();
                if (p۰۴۵m2.j.a(null, r7)) {
                    ArrayList arrayList2 = new ArrayList();
                    while (true) {
                        z(arrayList2, this, r7);
                        if (!(!arrayList2.isEmpty())) {
                            return;
                        } else {
                            A(arrayList2, null);
                        }
                    }
                }
            }
        }
    }

    @Override // H.AbstractC۰۲۱۰s
    public final void k(Set set) {
    }
}
