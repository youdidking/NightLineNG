package B2;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p۰۷۸w2.M;
import p۰۷۸w2.N;

/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۵۸۲b = AtomicIntegerFieldUpdater.newUpdater(C.class, "_size");
    private volatile int _size;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public M[] f۵۸۳a;

    public final void a(M m3) {
        m3.e((N) this);
        M[] mArr = this.f۵۸۳a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f۵۸۲b;
        if (mArr == null) {
            mArr = new M[4];
            this.f۵۸۳a = mArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= mArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(mArr, atomicIntegerFieldUpdater.get(this) * 2);
            p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
            mArr = (M[]) objArrCopyOf;
            this.f۵۸۳a = mArr;
        }
        int i3 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i3 + 1);
        mArr[i3] = m3;
        m3.f۱۱۶۸۶i = i3;
        c(i3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final M b(int i3) {
        int i4;
        int i5;
        Object[] objArr;
        int i6;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f۵۸۳a;
        p۰۴۵m2.j.c(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f۵۸۲b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i3 < atomicIntegerFieldUpdater.get(this)) {
            d(i3, atomicIntegerFieldUpdater.get(this));
            int i7 = (i3 - 1) / 2;
            if (i3 > 0) {
                M m3 = objArr2[i3];
                p۰۴۵m2.j.c(m3);
                Object obj2 = objArr2[i7];
                p۰۴۵m2.j.c(obj2);
                if (m3.compareTo(obj2) < 0) {
                    d(i3, i7);
                    c(i7);
                } else {
                    while (true) {
                        i4 = i3 * 2;
                        i5 = i4 + 1;
                        if (i5 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f۵۸۳a;
                        p۰۴۵m2.j.c(objArr);
                        i6 = i4 + 2;
                        if (i6 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i6];
                            p۰۴۵m2.j.c(comparable3);
                            obj = objArr[i5];
                            p۰۴۵m2.j.c(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i6 = i5;
                            }
                        } else {
                            i6 = i5;
                        }
                        comparable = objArr[i3];
                        p۰۴۵m2.j.c(comparable);
                        comparable2 = objArr[i6];
                        p۰۴۵m2.j.c(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i3, i6);
                        i3 = i6;
                    }
                }
            } else {
                while (true) {
                    i4 = i3 * 2;
                    i5 = i4 + 1;
                    if (i5 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f۵۸۳a;
                    p۰۴۵m2.j.c(objArr);
                    i6 = i4 + 2;
                    if (i6 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i6];
                        p۰۴۵m2.j.c(comparable3);
                        obj = objArr[i5];
                        p۰۴۵m2.j.c(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i6 = i5;
                        }
                    } else {
                        i6 = i5;
                    }
                    comparable = objArr[i3];
                    p۰۴۵m2.j.c(comparable);
                    comparable2 = objArr[i6];
                    p۰۴۵m2.j.c(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i3, i6);
                    i3 = i6;
                }
            }
        }
        M m4 = objArr2[atomicIntegerFieldUpdater.get(this)];
        p۰۴۵m2.j.c(m4);
        m4.e(null);
        m4.f۱۱۶۸۶i = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return m4;
    }

    public final void c(int i3) {
        while (i3 > 0) {
            M[] mArr = this.f۵۸۳a;
            p۰۴۵m2.j.c(mArr);
            int i4 = (i3 - 1) / 2;
            M m3 = mArr[i4];
            p۰۴۵m2.j.c(m3);
            M m4 = mArr[i3];
            p۰۴۵m2.j.c(m4);
            if (m3.compareTo(m4) <= 0) {
                return;
            }
            d(i3, i4);
            i3 = i4;
        }
    }

    public final void d(int i3, int i4) {
        M[] mArr = this.f۵۸۳a;
        p۰۴۵m2.j.c(mArr);
        M m3 = mArr[i4];
        p۰۴۵m2.j.c(m3);
        M m4 = mArr[i3];
        p۰۴۵m2.j.c(m4);
        mArr[i3] = m3;
        mArr[i4] = m4;
        m3.f۱۱۶۸۶i = i3;
        m4.f۱۱۶۸۶i = i4;
    }
}
