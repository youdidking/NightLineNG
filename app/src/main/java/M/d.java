package M;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o[] f۴۴۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۴۴۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۴۴۴۹j = true;

    public d(n nVar, o[] oVarArr) {
        this.f۴۴۴۷h = oVarArr;
        oVarArr[0].a(nVar.f۴۴۷۰d, Integer.bitCount(nVar.f۴۴۶۷a) * 2, 0);
        this.f۴۴۴۸i = 0;
        a();
    }

    public final void a() {
        int i3 = this.f۴۴۴۸i;
        o[] oVarArr = this.f۴۴۴۷h;
        o oVar = oVarArr[i3];
        if (oVar.f۴۴۷۳j < oVar.f۴۴۷۲i) {
            return;
        }
        while (-1 < i3) {
            int iB = b(i3);
            if (iB == -1) {
                o oVar2 = oVarArr[i3];
                int i4 = oVar2.f۴۴۷۳j;
                Object[] objArr = oVar2.f۴۴۷۱h;
                if (i4 < objArr.length) {
                    int length = objArr.length;
                    oVar2.f۴۴۷۳j = i4 + 1;
                    iB = b(i3);
                }
            }
            if (iB != -1) {
                this.f۴۴۴۸i = iB;
                return;
            }
            if (i3 > 0) {
                o oVar3 = oVarArr[i3 - 1];
                int i5 = oVar3.f۴۴۷۳j;
                int length2 = oVar3.f۴۴۷۱h.length;
                oVar3.f۴۴۷۳j = i5 + 1;
            }
            oVarArr[i3].a(n.f۴۴۶۶e.f۴۴۷۰d, 0, 0);
            i3--;
        }
        this.f۴۴۴۹j = false;
    }

    public final int b(int i3) {
        o[] oVarArr = this.f۴۴۴۷h;
        o oVar = oVarArr[i3];
        int i4 = oVar.f۴۴۷۳j;
        if (i4 < oVar.f۴۴۷۲i) {
            return i3;
        }
        Object[] objArr = oVar.f۴۴۷۱h;
        if (i4 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i4];
        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        n nVar = (n) obj;
        if (i3 == 6) {
            o oVar2 = oVarArr[i3 + 1];
            Object[] objArr2 = nVar.f۴۴۷۰d;
            oVar2.a(objArr2, objArr2.length, 0);
        } else {
            oVarArr[i3 + 1].a(nVar.f۴۴۷۰d, Integer.bitCount(nVar.f۴۴۶۷a) * 2, 0);
        }
        return b(i3 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۴۴۴۹j;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f۴۴۴۹j) {
            throw new NoSuchElementException();
        }
        Object next = this.f۴۴۴۷h[this.f۴۴۴۸i].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
