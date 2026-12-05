package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class A implements p۰۸۵y1.d, p۰۸۵y1.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final TreeMap f۷۵۲۶p = new TreeMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۷۵۲۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile String f۷۵۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long[] f۷۵۲۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final double[] f۷۵۳۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String[] f۷۵۳۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte[][] f۷۵۳۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int[] f۷۵۳۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۷۵۳۴o;

    public A(int i3) {
        this.f۷۵۲۷h = i3;
        int i4 = i3 + 1;
        this.f۷۵۳۳n = new int[i4];
        this.f۷۵۲۹j = new long[i4];
        this.f۷۵۳۰k = new double[i4];
        this.f۷۵۳۱l = new String[i4];
        this.f۷۵۳۲m = new byte[i4][];
    }

    public static final A a(int i3, String str) {
        TreeMap treeMap = f۷۵۲۶p;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i3));
            if (entryCeilingEntry == null) {
                A a3 = new A(i3);
                a3.f۷۵۲۸i = str;
                a3.f۷۵۳۴o = i3;
                return a3;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            A a4 = (A) entryCeilingEntry.getValue();
            a4.f۷۵۲۸i = str;
            a4.f۷۵۳۴o = i3;
            return a4;
        }
    }

    @Override // p۰۸۵y1.c
    public final void D(int i3, byte[] bArr) {
        this.f۷۵۳۳n[i3] = 5;
        this.f۷۵۳۲m[i3] = bArr;
    }

    @Override // p۰۸۵y1.c
    public final void F(int i3) {
        this.f۷۵۳۳n[i3] = 1;
    }

    public final void b() {
        TreeMap treeMap = f۷۵۲۶p;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f۷۵۲۷h), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                p۰۴۵m2.j.e(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i3 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i3;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // p۰۸۵y1.d
    public final String g() {
        String str = this.f۷۵۲۸i;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // p۰۸۵y1.c
    public final void p(int i3, String str) {
        p۰۴۵m2.j.f(str, "value");
        this.f۷۵۳۳n[i3] = 4;
        this.f۷۵۳۱l[i3] = str;
    }

    @Override // p۰۸۵y1.c
    public final void s(int i3, long j3) {
        this.f۷۵۳۳n[i3] = 2;
        this.f۷۵۲۹j[i3] = j3;
    }

    @Override // p۰۸۵y1.c
    public final void u(double d3, int i3) {
        this.f۷۵۳۳n[i3] = 3;
        this.f۷۵۳۰k[i3] = d3;
    }

    @Override // p۰۸۵y1.d
    public final void z(p۰۸۵y1.c cVar) {
        int i3 = this.f۷۵۳۴o;
        if (1 > i3) {
            return;
        }
        int i4 = 1;
        while (true) {
            int i5 = this.f۷۵۳۳n[i4];
            if (i5 == 1) {
                cVar.F(i4);
            } else if (i5 == 2) {
                cVar.s(i4, this.f۷۵۲۹j[i4]);
            } else if (i5 == 3) {
                cVar.u(this.f۷۵۳۰k[i4], i4);
            } else if (i5 == 4) {
                String str = this.f۷۵۳۱l[i4];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                cVar.p(i4, str);
            } else if (i5 == 5) {
                byte[] bArr = this.f۷۵۳۲m[i4];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                cVar.D(i4, bArr);
            }
            if (i4 == i3) {
                return;
            } else {
                i4++;
            }
        }
    }
}
