package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۰۸v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۷۵۱۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p۰۲۷i.a f۷۵۱۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC۰۵۰۲o f۷۵۱۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f۷۵۱۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۷۵۱۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۷۵۲۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۷۵۲۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f۷۵۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p۰۹۰z2.V f۷۵۲۳i;

    public C۰۵۰۸v(InterfaceC۰۵۰۶t r3) {
        p۰۴۵m2.j.f(r3, "provider");
        new AtomicReference(null);
        this.f۷۵۱۵a = true;
        this.f۷۵۱۶b = new p۰۲۷i.a();
        EnumC۰۵۰۲o r4 = EnumC۰۵۰۲o.f۷۵۰۷i;
        this.f۷۵۱۷c = r4;
        this.f۷۵۲۲h = new ArrayList();
        this.f۷۵۱۸d = new WeakReference(r3);
        this.f۷۵۲۳i = p۰۹۰z2.H.c(r4);
    }

    public final void a(InterfaceC۰۵۰۵s r10) {
        r bVar;
        InterfaceC۰۵۰۶t r3;
        ArrayList arrayList = this.f۷۵۲۲h;
        int i3 = 1;
        p۰۴۵m2.j.f(r10, "observer");
        c("addObserver");
        EnumC۰۵۰۲o r4 = this.f۷۵۱۷c;
        EnumC۰۵۰۲o r5 = EnumC۰۵۰۲o.f۷۵۰۶h;
        if (r4 != r5) {
            r5 = EnumC۰۵۰۲o.f۷۵۰۷i;
        }
        C۰۵۰۷u r6 = new C۰۵۰۷u();
        HashMap map = AbstractC۰۵۰۹w.f۷۵۲۴a;
        boolean z3 = r10 instanceof r;
        boolean z4 = r10 instanceof InterfaceC۰۴۹۲e;
        if (z3 && z4) {
            bVar = new C۰۴۹۴g((InterfaceC۰۴۹۲e) r10, (r) r10);
        } else if (z4) {
            bVar = new C۰۴۹۴g((InterfaceC۰۴۹۲e) r10, (r) null);
        } else if (z3) {
            bVar = (r) r10;
        } else {
            Class<?> cls = r10.getClass();
            if (AbstractC۰۵۰۹w.b(cls) == 2) {
                Object obj = AbstractC۰۵۰۹w.f۷۵۲۵b.get(cls);
                p۰۴۵m2.j.c(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    AbstractC۰۵۰۹w.a((Constructor) list.get(0), r10);
                    throw null;
                }
                int size = list.size();
                InterfaceC۰۴۹۶i[] r8 = new InterfaceC۰۴۹۶i[size];
                if (size > 0) {
                    AbstractC۰۵۰۹w.a((Constructor) list.get(0), r10);
                    throw null;
                }
                bVar = new p۰۸۱x1.b(i3, r8);
            } else {
                bVar = new C۰۴۹۴g(r10);
            }
        }
        r6.f۷۵۱۴b = bVar;
        r6.f۷۵۱۳a = r5;
        if (((C۰۵۰۷u) this.f۷۵۱۶b.g(r10, r6)) == null && (r3 = (InterfaceC۰۵۰۶t) this.f۷۵۱۸d.get()) != null) {
            boolean z5 = this.f۷۵۱۹e != 0 || this.f۷۵۲۰f;
            EnumC۰۵۰۲o r7 = b(r10);
            this.f۷۵۱۹e++;
            while (r6.f۷۵۱۳a.compareTo(r7) < 0 && this.f۷۵۱۶b.f۸۴۸۲l.containsKey(r10)) {
                arrayList.add(r6.f۷۵۱۳a);
                C۰۴۹۹l r9 = EnumC۰۵۰۱n.Companion;
                EnumC۰۵۰۲o r11 = r6.f۷۵۱۳a;
                r9.getClass();
                EnumC۰۵۰۱n r12 = C۰۴۹۹l.a(r11);
                if (r12 == null) {
                    throw new IllegalStateException("no event up from " + r6.f۷۵۱۳a);
                }
                r6.a(r3, r12);
                arrayList.remove(arrayList.size() - 1);
                r7 = b(r10);
            }
            if (!z5) {
                h();
            }
            this.f۷۵۱۹e--;
        }
    }

    public final EnumC۰۵۰۲o b(InterfaceC۰۵۰۵s r4) {
        C۰۵۰۷u r5;
        HashMap map = this.f۷۵۱۶b.f۸۴۸۲l;
        p۰۲۷i.c cVar = map.containsKey(r4) ? ((p۰۲۷i.c) map.get(r4)).f۸۴۸۹k : null;
        EnumC۰۵۰۲o r6 = (cVar == null || (r5 = (C۰۵۰۷u) cVar.f۸۴۸۷i) == null) ? null : r5.f۷۵۱۳a;
        ArrayList arrayList = this.f۷۵۲۲h;
        EnumC۰۵۰۲o r3 = arrayList.isEmpty() ^ true ? (EnumC۰۵۰۲o) arrayList.get(arrayList.size() - 1) : null;
        EnumC۰۵۰۲o r7 = this.f۷۵۱۷c;
        p۰۴۵m2.j.f(r7, "state1");
        if (r6 == null || r6.compareTo(r7) >= 0) {
            r6 = r7;
        }
        return (r3 == null || r3.compareTo(r6) >= 0) ? r6 : r3;
    }

    public final void c(String str) {
        if (this.f۷۵۱۵a) {
            p۰۲۴h.b.Q().f۸۴۷۰a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(A.k.g("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(EnumC۰۵۰۱n r3) {
        p۰۴۵m2.j.f(r3, "event");
        c("handleLifecycleEvent");
        e(r3.a());
    }

    public final void e(EnumC۰۵۰۲o r4) {
        EnumC۰۵۰۲o r3 = this.f۷۵۱۷c;
        if (r3 == r4) {
            return;
        }
        EnumC۰۵۰۲o r5 = EnumC۰۵۰۲o.f۷۵۰۷i;
        EnumC۰۵۰۲o r6 = EnumC۰۵۰۲o.f۷۵۰۶h;
        if (r3 == r5 && r4 == r6) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + r4 + ", but was " + this.f۷۵۱۷c + " in component " + this.f۷۵۱۸d.get()).toString());
        }
        this.f۷۵۱۷c = r4;
        if (this.f۷۵۲۰f || this.f۷۵۱۹e != 0) {
            this.f۷۵۲۱g = true;
            return;
        }
        this.f۷۵۲۰f = true;
        h();
        this.f۷۵۲۰f = false;
        if (this.f۷۵۱۷c == r6) {
            this.f۷۵۱۶b = new p۰۲۷i.a();
        }
    }

    public final void f(InterfaceC۰۵۰۵s r3) {
        p۰۴۵m2.j.f(r3, "observer");
        c("removeObserver");
        this.f۷۵۱۶b.c(r3);
    }

    public final void g(EnumC۰۵۰۲o r3) {
        p۰۴۵m2.j.f(r3, "state");
        c("setCurrentState");
        e(r3);
    }

    public final void h() {
        EnumC۰۵۰۱n r4;
        InterfaceC۰۵۰۶t r3 = (InterfaceC۰۵۰۶t) this.f۷۵۱۸d.get();
        if (r3 == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p۰۲۷i.a aVar = this.f۷۵۱۶b;
            if (aVar.f۸۴۹۶k != 0) {
                p۰۲۷i.c cVar = aVar.f۸۴۹۳h;
                p۰۴۵m2.j.c(cVar);
                EnumC۰۵۰۲o r5 = ((C۰۵۰۷u) cVar.f۸۴۸۷i).f۷۵۱۳a;
                p۰۲۷i.c cVar2 = this.f۷۵۱۶b.f۸۴۹۴i;
                p۰۴۵m2.j.c(cVar2);
                EnumC۰۵۰۲o r6 = ((C۰۵۰۷u) cVar2.f۸۴۸۷i).f۷۵۱۳a;
                if (r5 == r6 && this.f۷۵۱۷c == r6) {
                    break;
                }
                this.f۷۵۲۱g = false;
                EnumC۰۵۰۲o r7 = this.f۷۵۱۷c;
                p۰۲۷i.c cVar3 = this.f۷۵۱۶b.f۸۴۹۳h;
                p۰۴۵m2.j.c(cVar3);
                if (r7.compareTo(((C۰۵۰۷u) cVar3.f۸۴۸۷i).f۷۵۱۳a) < 0) {
                    p۰۲۷i.a aVar2 = this.f۷۵۱۶b;
                    p۰۲۷i.b bVar = new p۰۲۷i.b(aVar2.f۸۴۹۴i, aVar2.f۸۴۹۳h, 1);
                    aVar2.f۸۴۹۵j.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f۷۵۲۱g) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        p۰۴۵m2.j.e(entry, "next()");
                        InterfaceC۰۵۰۵s r8 = (InterfaceC۰۵۰۵s) entry.getKey();
                        C۰۵۰۷u r9 = (C۰۵۰۷u) entry.getValue();
                        while (r9.f۷۵۱۳a.compareTo(this.f۷۵۱۷c) > 0 && !this.f۷۵۲۱g && this.f۷۵۱۶b.f۸۴۸۲l.containsKey(r8)) {
                            C۰۴۹۹l r10 = EnumC۰۵۰۱n.Companion;
                            EnumC۰۵۰۲o r11 = r9.f۷۵۱۳a;
                            r10.getClass();
                            p۰۴۵m2.j.f(r11, "state");
                            int iOrdinal = r11.ordinal();
                            if (iOrdinal == 2) {
                                r4 = EnumC۰۵۰۱n.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                r4 = iOrdinal != 4 ? null : EnumC۰۵۰۱n.ON_PAUSE;
                            } else {
                                r4 = EnumC۰۵۰۱n.ON_STOP;
                            }
                            if (r4 == null) {
                                throw new IllegalStateException("no event down from " + r9.f۷۵۱۳a);
                            }
                            this.f۷۵۲۲h.add(r4.a());
                            r9.a(r3, r4);
                            ArrayList arrayList = this.f۷۵۲۲h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                p۰۲۷i.c cVar4 = this.f۷۵۱۶b.f۸۴۹۴i;
                if (!this.f۷۵۲۱g && cVar4 != null && this.f۷۵۱۷c.compareTo(((C۰۵۰۷u) cVar4.f۸۴۸۷i).f۷۵۱۳a) > 0) {
                    p۰۲۷i.a aVar3 = this.f۷۵۱۶b;
                    aVar3.getClass();
                    p۰۲۷i.d dVar = new p۰۲۷i.d(aVar3);
                    aVar3.f۸۴۹۵j.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f۷۵۲۱g) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        InterfaceC۰۵۰۵s r12 = (InterfaceC۰۵۰۵s) entry2.getKey();
                        C۰۵۰۷u r13 = (C۰۵۰۷u) entry2.getValue();
                        while (r13.f۷۵۱۳a.compareTo(this.f۷۵۱۷c) < 0 && !this.f۷۵۲۱g && this.f۷۵۱۶b.f۸۴۸۲l.containsKey(r12)) {
                            this.f۷۵۲۲h.add(r13.f۷۵۱۳a);
                            C۰۴۹۹l r14 = EnumC۰۵۰۱n.Companion;
                            EnumC۰۵۰۲o r15 = r13.f۷۵۱۳a;
                            r14.getClass();
                            EnumC۰۵۰۱n r16 = C۰۴۹۹l.a(r15);
                            if (r16 == null) {
                                throw new IllegalStateException("no event up from " + r13.f۷۵۱۳a);
                            }
                            r13.a(r3, r16);
                            ArrayList arrayList2 = this.f۷۵۲۲h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f۷۵۲۱g = false;
        this.f۷۵۲۳i.j(this.f۷۵۱۷c);
    }
}
