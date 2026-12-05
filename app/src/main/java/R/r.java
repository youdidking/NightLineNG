package R;

import H.C۰۱۸۱d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class r implements w, List, RandomAccess, p۰۴۹n2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f۶۳۳۶h;

    public r() {
        L.i iVar = L.i.f۴۳۹۶i;
        p pVar = new p(iVar);
        if (n.f۶۳۱۹a.g() != null) {
            p pVar2 = new p(iVar);
            pVar2.f۶۳۶۶a = 1;
            pVar.f۶۳۶۷b = pVar2;
        }
        this.f۶۳۳۶h = pVar;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = R.s.f۶۳۳۷a
            monitor-enter(r0)
            R.p r1 = r7.f۶۳۳۶h     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r2)     // Catch: java.lang.Throwable -> L5a
            R.y r1 = R.n.i(r1)     // Catch: java.lang.Throwable -> L5a
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L5a
            L.c r1 = r1.f۶۳۳۰c     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            p۰۴۵m2.j.c(r1)
            L.c r3 = r1.c(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L53
        L23:
            R.p r1 = r7.f۶۳۳۶h
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r4)
            java.lang.Object r4 = R.n.f۶۳۲۰b
            monitor-enter(r4)
            R.g r5 = R.n.k()     // Catch: java.lang.Throwable -> L54
            R.y r1 = R.n.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L54
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L54
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L54
            int r6 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L49
            if (r6 != r2) goto L4b
            r1.f۶۳۳۰c = r3     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f۶۳۳۲e     // Catch: java.lang.Throwable -> L49
            r3 = 1
            int r2 = r2 + r3
            r1.f۶۳۳۲e = r2     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            r1.f۶۳۳۱d = r6     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r8 = move-exception
            goto L56
        L4b:
            r3 = 0
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)
            R.n.n(r5, r7)
            if (r3 == 0) goto L0
        L53:
            return
        L54:
            r8 = move-exception
            goto L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r8     // Catch: java.lang.Throwable -> L54
        L58:
            monitor-exit(r4)
            throw r8
        L5a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: R.r.add(int, java.lang.Object):void");
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        return k(new q(i3, collection));
    }

    @Override // R.w
    public final y b() {
        return this.f۶۳۳۶h;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        g gVarK;
        p pVar = this.f۶۳۳۶h;
        p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (n.f۶۳۲۰b) {
            gVarK = n.k();
            p pVar2 = (p) n.w(pVar, this, gVarK);
            synchronized (s.f۶۳۳۷a) {
                pVar2.f۶۳۳۰c = L.i.f۴۳۹۶i;
                pVar2.f۶۳۳۱d++;
                pVar2.f۶۳۳۲e++;
            }
        }
        n.n(gVarK, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return i().f۶۳۳۰c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return i().f۶۳۳۰c.containsAll(collection);
    }

    @Override // R.w
    public final void g(y yVar) {
        yVar.f۶۳۶۷b = this.f۶۳۳۶h;
        this.f۶۳۳۶h = (p) yVar;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        return i().f۶۳۳۰c.get(i3);
    }

    public final p i() {
        p pVar = this.f۶۳۳۶h;
        p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (p) n.t(pVar, this);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return i().f۶۳۳۰c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return i().f۶۳۳۰c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    public final int j() {
        p pVar = this.f۶۳۳۶h;
        p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((p) n.i(pVar)).f۶۳۳۲e;
    }

    public final boolean k(p۰۴۱l2.c cVar) {
        int i3;
        L.c cVar2;
        Object objI;
        g gVarK;
        boolean z3;
        do {
            Object obj = s.f۶۳۳۷a;
            synchronized (obj) {
                p pVar = this.f۶۳۳۶h;
                p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) n.i(pVar);
                i3 = pVar2.f۶۳۳۱d;
                cVar2 = pVar2.f۶۳۳۰c;
            }
            p۰۴۵m2.j.c(cVar2);
            L.f fVarJ = cVar2.j();
            objI = cVar.i(fVarJ);
            L.c cVarG = fVarJ.g();
            if (p۰۴۵m2.j.a(cVarG, cVar2)) {
                break;
            }
            p pVar3 = this.f۶۳۳۶h;
            p۰۴۵m2.j.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f۶۳۲۰b) {
                gVarK = n.k();
                p pVar4 = (p) n.w(pVar3, this, gVarK);
                synchronized (obj) {
                    int i4 = pVar4.f۶۳۳۱d;
                    if (i4 == i3) {
                        pVar4.f۶۳۳۰c = cVarG;
                        pVar4.f۶۳۳۱d = i4 + 1;
                        z3 = true;
                        pVar4.f۶۳۳۲e++;
                    } else {
                        z3 = false;
                    }
                }
            }
            n.n(gVarK, this);
        } while (!z3);
        return ((Boolean) objI).booleanValue();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return i().f۶۳۳۰c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new v(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        int i4;
        L.c cVar;
        g gVarK;
        boolean z3;
        Object obj = get(i3);
        do {
            Object obj2 = s.f۶۳۳۷a;
            synchronized (obj2) {
                p pVar = this.f۶۳۳۶h;
                p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) n.i(pVar);
                i4 = pVar2.f۶۳۳۱d;
                cVar = pVar2.f۶۳۳۰c;
            }
            p۰۴۵m2.j.c(cVar);
            L.c cVarL = cVar.l(i3);
            if (p۰۴۵m2.j.a(cVarL, cVar)) {
                break;
            }
            p pVar3 = this.f۶۳۳۶h;
            p۰۴۵m2.j.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f۶۳۲۰b) {
                gVarK = n.k();
                p pVar4 = (p) n.w(pVar3, this, gVarK);
                synchronized (obj2) {
                    int i5 = pVar4.f۶۳۳۱d;
                    if (i5 == i4) {
                        pVar4.f۶۳۳۰c = cVarL;
                        z3 = true;
                        pVar4.f۶۳۳۲e++;
                        pVar4.f۶۳۳۱d = i5 + 1;
                    } else {
                        z3 = false;
                    }
                }
            }
            n.n(gVarK, this);
        } while (!z3);
        return obj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005c */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean removeAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = R.s.f۶۳۳۷a
            monitor-enter(r0)
            R.p r1 = r9.f۶۳۳۶h     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r2)     // Catch: java.lang.Throwable -> L62
            R.y r1 = R.n.i(r1)     // Catch: java.lang.Throwable -> L62
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L62
            int r2 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L62
            L.c r1 = r1.f۶۳۳۰c     // Catch: java.lang.Throwable -> L62
            monitor-exit(r0)
            p۰۴۵m2.j.c(r1)
            L.b r3 = new L.b
            r4 = 0
            r3.<init>(r4, r10)
            L.c r3 = r1.k(r3)
            boolean r1 = p۰۴۵m2.j.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2a
            goto L5b
        L2a:
            R.p r1 = r9.f۶۳۳۶h
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r5)
            java.lang.Object r5 = R.n.f۶۳۲۰b
            monitor-enter(r5)
            R.g r6 = R.n.k()     // Catch: java.lang.Throwable -> L5c
            R.y r1 = R.n.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5c
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5c
            int r7 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L51
            r8 = 1
            if (r7 != r2) goto L53
            r1.f۶۳۳۰c = r3     // Catch: java.lang.Throwable -> L51
            int r2 = r1.f۶۳۳۲e     // Catch: java.lang.Throwable -> L51
            int r2 = r2 + r8
            r1.f۶۳۳۲e = r2     // Catch: java.lang.Throwable -> L51
            int r7 = r7 + 1
            r1.f۶۳۳۱d = r7     // Catch: java.lang.Throwable -> L51
            r4 = r8
            goto L53
        L51:
            r10 = move-exception
            goto L5e
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)
            R.n.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5b:
            return r4
        L5c:
            r10 = move-exception
            goto L60
        L5e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r10     // Catch: java.lang.Throwable -> L5c
        L60:
            monitor-exit(r5)
            throw r10
        L62:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: R.r.removeAll(java.util.Collection):boolean");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return k(new L.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        int i4;
        L.c cVar;
        g gVarK;
        boolean z3;
        Object obj2 = get(i3);
        do {
            Object obj3 = s.f۶۳۳۷a;
            synchronized (obj3) {
                p pVar = this.f۶۳۳۶h;
                p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) n.i(pVar);
                i4 = pVar2.f۶۳۳۱d;
                cVar = pVar2.f۶۳۳۰c;
            }
            p۰۴۵m2.j.c(cVar);
            L.c cVarM = cVar.m(i3, obj);
            if (cVarM.equals(cVar)) {
                break;
            }
            p pVar3 = this.f۶۳۳۶h;
            p۰۴۵m2.j.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f۶۳۲۰b) {
                gVarK = n.k();
                p pVar4 = (p) n.w(pVar3, this, gVarK);
                synchronized (obj3) {
                    int i5 = pVar4.f۶۳۳۱d;
                    if (i5 == i4) {
                        pVar4.f۶۳۳۰c = cVarM;
                        pVar4.f۶۳۳۱d = i5 + 1;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
            }
            n.n(gVarK, this);
        } while (!z3);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return i().f۶۳۳۰c.b();
    }

    @Override // java.util.List
    public final List subList(int i3, int i4) {
        if (i3 >= 0 && i3 <= i4 && i4 <= size()) {
            return new A(this, i3, i4);
        }
        C۰۱۸۱d.X("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return p۰۴۵m2.i.a(this);
    }

    public final String toString() {
        p pVar = this.f۶۳۳۶h;
        p۰۴۵m2.j.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((p) n.i(pVar)).f۶۳۳۰c + ")@" + hashCode();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean addAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = R.s.f۶۳۳۷a
            monitor-enter(r0)
            R.p r1 = r9.f۶۳۳۶h     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r2)     // Catch: java.lang.Throwable -> L5c
            R.y r1 = R.n.i(r1)     // Catch: java.lang.Throwable -> L5c
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L5c
            L.c r1 = r1.f۶۳۳۰c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            p۰۴۵m2.j.c(r1)
            L.c r3 = r1.i(r10)
            boolean r1 = p۰۴۵m2.j.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            R.p r1 = r9.f۶۳۳۶h
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r5)
            java.lang.Object r5 = R.n.f۶۳۲۰b
            monitor-enter(r5)
            R.g r6 = R.n.k()     // Catch: java.lang.Throwable -> L56
            R.y r1 = R.n.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f۶۳۳۰c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f۶۳۳۲e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f۶۳۳۲e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f۶۳۳۱d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r10 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            R.n.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r10 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r10     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r10
        L5c:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: R.r.addAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        return new v(this, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return p۰۴۵m2.i.b(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean add(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = R.s.f۶۳۳۷a
            monitor-enter(r0)
            R.p r1 = r9.f۶۳۳۶h     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r2)     // Catch: java.lang.Throwable -> L5c
            R.y r1 = R.n.i(r1)     // Catch: java.lang.Throwable -> L5c
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L5c
            L.c r1 = r1.f۶۳۳۰c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            p۰۴۵m2.j.c(r1)
            L.c r3 = r1.g(r10)
            boolean r1 = r3.equals(r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            R.p r1 = r9.f۶۳۳۶h
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r5)
            java.lang.Object r5 = R.n.f۶۳۲۰b
            monitor-enter(r5)
            R.g r6 = R.n.k()     // Catch: java.lang.Throwable -> L56
            R.y r1 = R.n.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f۶۳۳۰c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f۶۳۳۲e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f۶۳۳۲e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f۶۳۳۱d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r10 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            R.n.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r10 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r10     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r10
        L5c:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: R.r.add(java.lang.Object):boolean");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005f */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean remove(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = R.s.f۶۳۳۷a
            monitor-enter(r0)
            R.p r1 = r9.f۶۳۳۶h     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r2)     // Catch: java.lang.Throwable -> L65
            R.y r1 = R.n.i(r1)     // Catch: java.lang.Throwable -> L65
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L65
            int r2 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L65
            L.c r1 = r1.f۶۳۳۰c     // Catch: java.lang.Throwable -> L65
            monitor-exit(r0)
            p۰۴۵m2.j.c(r1)
            int r3 = r1.indexOf(r10)
            r4 = -1
            if (r3 == r4) goto L24
            L.c r3 = r1.l(r3)
            goto L25
        L24:
            r3 = r1
        L25:
            boolean r1 = p۰۴۵m2.j.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2d
            goto L5e
        L2d:
            R.p r1 = r9.f۶۳۳۶h
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r1, r5)
            java.lang.Object r5 = R.n.f۶۳۲۰b
            monitor-enter(r5)
            R.g r6 = R.n.k()     // Catch: java.lang.Throwable -> L5f
            R.y r1 = R.n.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5f
            R.p r1 = (R.p) r1     // Catch: java.lang.Throwable -> L5f
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5f
            int r7 = r1.f۶۳۳۱d     // Catch: java.lang.Throwable -> L54
            r8 = 1
            if (r7 != r2) goto L56
            r1.f۶۳۳۰c = r3     // Catch: java.lang.Throwable -> L54
            int r2 = r1.f۶۳۳۲e     // Catch: java.lang.Throwable -> L54
            int r2 = r2 + r8
            r1.f۶۳۳۲e = r2     // Catch: java.lang.Throwable -> L54
            int r7 = r7 + 1
            r1.f۶۳۳۱d = r7     // Catch: java.lang.Throwable -> L54
            r4 = r8
            goto L56
        L54:
            r10 = move-exception
            goto L61
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r5)
            R.n.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5e:
            return r4
        L5f:
            r10 = move-exception
            goto L63
        L61:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            throw r10     // Catch: java.lang.Throwable -> L5f
        L63:
            monitor-exit(r5)
            throw r10
        L65:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: R.r.remove(java.lang.Object):boolean");
    }
}
