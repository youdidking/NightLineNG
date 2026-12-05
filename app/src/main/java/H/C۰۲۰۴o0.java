package H;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: H.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۰۴o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f۲۷۸۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۲۷۸۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۲۷۹۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f۲۷۹۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۳۱j.q f۲۷۹۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Y1.k f۲۷۹۳f;

    public C۰۲۰۴o0(ArrayList arrayList, int i3) {
        this.f۲۷۸۸a = arrayList;
        this.f۲۷۸۹b = i3;
        if (!(i3 >= 0)) {
            C۰۱۸۱d.X("Invalid start index");
            throw null;
        }
        this.f۲۷۹۱d = new ArrayList();
        p۰۳۱j.q qVar = new p۰۳۱j.q();
        int size = arrayList.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            T t3 = (T) this.f۲۷۸۸a.get(i5);
            int i6 = t3.f۲۶۹۴c;
            int i7 = t3.f۲۶۹۵d;
            qVar.i(i6, new M(i5, i4, i7));
            i4 += i7;
        }
        this.f۲۷۹۲e = qVar;
        this.f۲۷۹۳f = X.k.E(new A.h(7, this));
    }

    public final boolean a(int i3, int i4) {
        int i5;
        p۰۳۱j.q qVar = this.f۲۷۹۲e;
        M m3 = (M) qVar.f(i3);
        if (m3 == null) {
            return false;
        }
        int i6 = m3.f۲۶۶۳b;
        int i7 = i4 - m3.f۲۶۶۴c;
        m3.f۲۶۶۴c = i4;
        if (i7 == 0) {
            return true;
        }
        Object[] objArr = qVar.f۸۶۰۸c;
        long[] jArr = qVar.f۸۶۰۶a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i8 = 0;
        while (true) {
            long j3 = jArr[i8];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j3) < 128) {
                        M m4 = (M) objArr[(i8 << 3) + i10];
                        if (m4.f۲۶۶۳b >= i6 && !m4.equals(m3) && (i5 = m4.f۲۶۶۳b + i7) >= 0) {
                            m4.f۲۶۶۳b = i5;
                        }
                    }
                    j3 >>= 8;
                }
                if (i9 != 8) {
                    return true;
                }
            }
            if (i8 == length) {
                return true;
            }
            i8++;
        }
    }
}
