package R;

import H.C۰۱۸۱d;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class A implements List, p۰۴۹n2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f۶۲۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۶۲۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۲۶۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۲۶۴k;

    public A(r rVar, int i3, int i4) {
        this.f۶۲۶۱h = rVar;
        this.f۶۲۶۲i = i3;
        this.f۶۲۶۳j = rVar.j();
        this.f۶۲۶۴k = i4 - i3;
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        b();
        int i4 = this.f۶۲۶۲i + i3;
        r rVar = this.f۶۲۶۱h;
        rVar.add(i4, obj);
        this.f۶۲۶۴k++;
        this.f۶۲۶۳j = rVar.j();
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        b();
        int i4 = i3 + this.f۶۲۶۲i;
        r rVar = this.f۶۲۶۱h;
        boolean zAddAll = rVar.addAll(i4, collection);
        if (zAddAll) {
            this.f۶۲۶۴k = collection.size() + this.f۶۲۶۴k;
            this.f۶۲۶۳j = rVar.j();
        }
        return zAddAll;
    }

    public final void b() {
        if (this.f۶۲۶۱h.j() != this.f۶۲۶۳j) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0070 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void clear() {
        /*
            r11 = this;
            int r0 = r11.f۶۲۶۴k
            if (r0 <= 0) goto L84
            r11.b()
            R.r r0 = r11.f۶۲۶۱h
            int r1 = r11.f۶۲۶۲i
            int r2 = r11.f۶۲۶۴k
            int r2 = r2 + r1
            r0.getClass()
        L11:
            java.lang.Object r3 = R.s.f۶۳۳۷a
            monitor-enter(r3)
            R.p r4 = r0.f۶۳۳۶h     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r4, r5)     // Catch: java.lang.Throwable -> L81
            R.y r4 = R.n.i(r4)     // Catch: java.lang.Throwable -> L81
            R.p r4 = (R.p) r4     // Catch: java.lang.Throwable -> L81
            int r5 = r4.f۶۳۳۱d     // Catch: java.lang.Throwable -> L81
            L.c r4 = r4.f۶۳۳۰c     // Catch: java.lang.Throwable -> L81
            monitor-exit(r3)
            p۰۴۵m2.j.c(r4)
            L.f r6 = r4.j()
            java.util.List r7 = r6.subList(r1, r2)
            r7.clear()
            L.c r6 = r6.g()
            boolean r4 = p۰۴۵m2.j.a(r6, r4)
            r7 = 0
            if (r4 != 0) goto L76
            R.p r4 = r0.f۶۳۳۶h
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r4, r8)
            java.lang.Object r8 = R.n.f۶۳۲۰b
            monitor-enter(r8)
            R.g r9 = R.n.k()     // Catch: java.lang.Throwable -> L70
            R.y r4 = R.n.w(r4, r0, r9)     // Catch: java.lang.Throwable -> L70
            R.p r4 = (R.p) r4     // Catch: java.lang.Throwable -> L70
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L70
            int r10 = r4.f۶۳۳۱d     // Catch: java.lang.Throwable -> L65
            if (r10 != r5) goto L67
            r4.f۶۳۳۰c = r6     // Catch: java.lang.Throwable -> L65
            int r10 = r10 + 1
            r4.f۶۳۳۱d = r10     // Catch: java.lang.Throwable -> L65
            int r5 = r4.f۶۳۳۲e     // Catch: java.lang.Throwable -> L65
            r6 = 1
            int r5 = r5 + r6
            r4.f۶۳۳۲e = r5     // Catch: java.lang.Throwable -> L65
            goto L68
        L65:
            r0 = move-exception
            goto L72
        L67:
            r6 = r7
        L68:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r8)
            R.n.n(r9, r0)
            if (r6 == 0) goto L11
            goto L76
        L70:
            r0 = move-exception
            goto L74
        L72:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            throw r0     // Catch: java.lang.Throwable -> L70
        L74:
            monitor-exit(r8)
            throw r0
        L76:
            r11.f۶۲۶۴k = r7
            R.r r0 = r11.f۶۲۶۱h
            int r0 = r0.j()
            r11.f۶۲۶۳j = r0
            goto L84
        L81:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R.A.clear():void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        b();
        s.a(i3, this.f۶۲۶۴k);
        return this.f۶۲۶۱h.get(this.f۶۲۶۲i + i3);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        int i3 = this.f۶۲۶۴k;
        int i4 = this.f۶۲۶۲i;
        Iterator it = X.k.P(i4, i3 + i4).iterator();
        while (it.hasNext()) {
            int iA = ((Z1.C) it).a();
            if (p۰۴۵m2.j.a(obj, this.f۶۲۶۱h.get(iA))) {
                return iA - i4;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f۶۲۶۴k == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        int i3 = this.f۶۲۶۴k;
        int i4 = this.f۶۲۶۲i;
        for (int i5 = (i3 + i4) - 1; i5 >= i4; i5--) {
            if (p۰۴۵m2.j.a(obj, this.f۶۲۶۱h.get(i5))) {
                return i5 - i4;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        b();
        int i4 = this.f۶۲۶۲i + i3;
        r rVar = this.f۶۲۶۱h;
        Object objRemove = rVar.remove(i4);
        this.f۶۲۶۴k--;
        this.f۶۲۶۳j = rVar.j();
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z3 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z3) {
                    z3 = true;
                }
            }
            return z3;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x006e */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean retainAll(java.util.Collection r14) {
        /*
            r13 = this;
            r13.b()
            R.r r0 = r13.f۶۲۶۱h
            int r1 = r13.f۶۲۶۲i
            int r2 = r13.f۶۲۶۴k
            int r2 = r2 + r1
            int r3 = r0.size()
        Le:
            java.lang.Object r4 = R.s.f۶۳۳۷a
            monitor-enter(r4)
            R.p r5 = r0.f۶۳۳۶h     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r5, r6)     // Catch: java.lang.Throwable -> L8d
            R.y r5 = R.n.i(r5)     // Catch: java.lang.Throwable -> L8d
            R.p r5 = (R.p) r5     // Catch: java.lang.Throwable -> L8d
            int r6 = r5.f۶۳۳۱d     // Catch: java.lang.Throwable -> L8d
            L.c r5 = r5.f۶۳۳۰c     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)
            p۰۴۵m2.j.c(r5)
            L.f r7 = r5.j()
            java.util.List r8 = r7.subList(r1, r2)
            r8.retainAll(r14)
            L.c r7 = r7.g()
            boolean r5 = p۰۴۵m2.j.a(r7, r5)
            r8 = 1
            r9 = 0
            if (r5 != 0) goto L74
            R.p r5 = r0.f۶۳۳۶h
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            p۰۴۵m2.j.d(r5, r10)
            java.lang.Object r10 = R.n.f۶۳۲۰b
            monitor-enter(r10)
            R.g r11 = R.n.k()     // Catch: java.lang.Throwable -> L6e
            R.y r5 = R.n.w(r5, r0, r11)     // Catch: java.lang.Throwable -> L6e
            R.p r5 = (R.p) r5     // Catch: java.lang.Throwable -> L6e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L6e
            int r12 = r5.f۶۳۳۱d     // Catch: java.lang.Throwable -> L63
            if (r12 != r6) goto L65
            r5.f۶۳۳۰c = r7     // Catch: java.lang.Throwable -> L63
            int r12 = r12 + 1
            r5.f۶۳۳۱d = r12     // Catch: java.lang.Throwable -> L63
            int r6 = r5.f۶۳۳۲e     // Catch: java.lang.Throwable -> L63
            int r6 = r6 + r8
            r5.f۶۳۳۲e = r6     // Catch: java.lang.Throwable -> L63
            r5 = r8
            goto L66
        L63:
            r14 = move-exception
            goto L70
        L65:
            r5 = r9
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r10)
            R.n.n(r11, r0)
            if (r5 == 0) goto Le
            goto L74
        L6e:
            r14 = move-exception
            goto L72
        L70:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r14     // Catch: java.lang.Throwable -> L6e
        L72:
            monitor-exit(r10)
            throw r14
        L74:
            int r14 = r0.size()
            int r3 = r3 - r14
            if (r3 <= 0) goto L88
            R.r r14 = r13.f۶۲۶۱h
            int r14 = r14.j()
            r13.f۶۲۶۳j = r14
            int r14 = r13.f۶۲۶۴k
            int r14 = r14 - r3
            r13.f۶۲۶۴k = r14
        L88:
            if (r3 <= 0) goto L8b
            goto L8c
        L8b:
            r8 = r9
        L8c:
            return r8
        L8d:
            r14 = move-exception
            monitor-exit(r4)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: R.A.retainAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        s.a(i3, this.f۶۲۶۴k);
        b();
        int i4 = i3 + this.f۶۲۶۲i;
        r rVar = this.f۶۲۶۱h;
        Object obj2 = rVar.set(i4, obj);
        this.f۶۲۶۳j = rVar.j();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f۶۲۶۴k;
    }

    @Override // java.util.List
    public final List subList(int i3, int i4) {
        if (!(i3 >= 0 && i3 <= i4 && i4 <= this.f۶۲۶۴k)) {
            C۰۱۸۱d.X("fromIndex or toIndex are out of bounds");
            throw null;
        }
        b();
        int i5 = this.f۶۲۶۲i;
        return new A(this.f۶۲۶۱h, i3 + i5, i4 + i5);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return p۰۴۵m2.i.a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        b();
        p۰۴۵m2.s sVar = new p۰۴۵m2.s();
        sVar.f۹۳۱۰h = i3 - 1;
        return new z(sVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return p۰۴۵m2.i.b(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        b();
        int i3 = this.f۶۲۶۲i + this.f۶۲۶۴k;
        r rVar = this.f۶۲۶۱h;
        rVar.add(i3, obj);
        this.f۶۲۶۴k++;
        this.f۶۲۶۳j = rVar.j();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f۶۲۶۴k, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }
}
