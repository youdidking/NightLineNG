package R;

import H.C۰۱۸۱d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p۰۳۱j.G;

/* JADX INFO: renamed from: R.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۴۳۴c extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f۶۲۷۹n = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۴۱l2.c f۶۲۸۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p۰۴۱l2.c f۶۲۸۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۶۲۸۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۳۱j.B f۶۲۸۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f۶۲۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l f۶۲۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f۶۲۸۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۶۲۸۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۶۲۸۸m;

    public C۰۴۳۴c(int i3, l lVar, p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2) {
        super(i3, lVar);
        this.f۶۲۸۰e = cVar;
        this.f۶۲۸۱f = cVar2;
        this.f۶۲۸۵j = l.f۶۳۱۱l;
        this.f۶۲۸۶k = f۶۲۷۹n;
        this.f۶۲۸۷l = 1;
    }

    public void A(p۰۳۱j.B b3) {
        this.f۶۲۸۳h = b3;
    }

    public C۰۴۳۴c B(p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2) {
        d dVar;
        if (!(!this.f۶۲۹۷c)) {
            C۰۱۸۱d.X("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f۶۲۸۸m && this.f۶۲۹۸d < 0) {
            C۰۱۸۱d.Y("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = n.f۶۳۲۰b;
        synchronized (obj) {
            int i3 = n.f۶۳۲۲d;
            n.f۶۳۲۲d = i3 + 1;
            n.f۶۳۲۱c = n.f۶۳۲۱c.j(i3);
            l lVarE = e();
            r(lVarE.j(i3));
            dVar = new d(i3, n.e(lVarE, d() + 1, i3), n.l(cVar, f(), true), n.b(cVar2, i()), this);
        }
        if (!this.f۶۲۸۸m && !this.f۶۲۹۷c) {
            int iD = d();
            synchronized (obj) {
                int i4 = n.f۶۳۲۲d;
                n.f۶۳۲۲d = i4 + 1;
                q(i4);
                n.f۶۳۲۱c = n.f۶۳۲۱c.j(d());
            }
            r(n.e(e(), iD + 1, d()));
        }
        return dVar;
    }

    @Override // R.g
    public final void b() {
        n.f۶۳۲۱c = n.f۶۳۲۱c.c(d()).b(this.f۶۲۸۵j);
    }

    @Override // R.g
    public void c() {
        if (this.f۶۲۹۷c) {
            return;
        }
        this.f۶۲۹۷c = true;
        synchronized (n.f۶۳۲۰b) {
            int i3 = this.f۶۲۹۸d;
            if (i3 >= 0) {
                n.u(i3);
                this.f۶۲۹۸d = -1;
            }
        }
        l();
    }

    @Override // R.g
    public boolean g() {
        return false;
    }

    @Override // R.g
    public int h() {
        return this.f۶۲۸۲g;
    }

    @Override // R.g
    public p۰۴۱l2.c i() {
        return this.f۶۲۸۱f;
    }

    @Override // R.g
    public void k() {
        this.f۶۲۸۷l++;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0081 A[LOOP:0: B:19:0x0032->B:36:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008a A[EDGE_INSN: B:44:0x008a->B:39:0x008a BREAK  A[LOOP:0: B:19:0x0032->B:36:0x0081], SYNTHETIC] */
    @Override // R.g
    public void l() {
        int i3 = this.f۶۲۸۷l;
        if (!(i3 > 0)) {
            C۰۱۸۱d.X("no pending nested snapshots");
            throw null;
        }
        int i4 = i3 - 1;
        this.f۶۲۸۷l = i4;
        if (i4 != 0 || this.f۶۲۸۸m) {
            return;
        }
        p۰۳۱j.B bW = w();
        if (bW != null) {
            if (!(true ^ this.f۶۲۸۸m)) {
                C۰۱۸۱d.Y("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int iD = d();
            Object[] objArr = bW.f۸۵۴۶b;
            long[] jArr = bW.f۸۵۴۵a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j3 = jArr[i5];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i5 != length) {
                            break;
                            break;
                        }
                        i5++;
                    } else {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((255 & j3) < 128) {
                                for (y yVarB = ((w) objArr[(i5 << 3) + i7]).b(); yVarB != null; yVarB = yVarB.f۶۳۶۷b) {
                                    int i8 = yVarB.f۶۳۶۶a;
                                    if (i8 == iD || Z1.n.b0(this.f۶۲۸۵j, Integer.valueOf(i8))) {
                                        yVarB.f۶۳۶۶a = 0;
                                    }
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i6 != 8) {
                            break;
                        } else if (i5 != length) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // R.g
    public void m() {
        if (this.f۶۲۸۸m || this.f۶۲۹۷c) {
            return;
        }
        u();
    }

    @Override // R.g
    public void n(w wVar) {
        p۰۳۱j.B bW = w();
        if (bW == null) {
            int i3 = G.f۸۵۵۴a;
            bW = new p۰۳۱j.B();
            A(bW);
        }
        bW.a(wVar);
    }

    @Override // R.g
    public final void o() {
        int length = this.f۶۲۸۶k.length;
        for (int i3 = 0; i3 < length; i3++) {
            n.u(this.f۶۲۸۶k[i3]);
        }
        int i4 = this.f۶۲۹۸d;
        if (i4 >= 0) {
            n.u(i4);
            this.f۶۲۹۸d = -1;
        }
    }

    @Override // R.g
    public void s(int i3) {
        this.f۶۲۸۲g = i3;
    }

    @Override // R.g
    public g t(p۰۴۱l2.c cVar) {
        e eVar;
        if (!(!this.f۶۲۹۷c)) {
            C۰۱۸۱d.X("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f۶۲۸۸m && this.f۶۲۹۸d < 0) {
            C۰۱۸۱d.Y("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iD = d();
        z(d());
        Object obj = n.f۶۳۲۰b;
        synchronized (obj) {
            int i3 = n.f۶۳۲۲d;
            n.f۶۳۲۲d = i3 + 1;
            n.f۶۳۲۱c = n.f۶۳۲۱c.j(i3);
            eVar = new e(i3, n.e(e(), iD + 1, i3), n.l(cVar, f(), true), this);
        }
        if (!this.f۶۲۸۸m && !this.f۶۲۹۷c) {
            int iD2 = d();
            synchronized (obj) {
                int i4 = n.f۶۳۲۲d;
                n.f۶۳۲۲d = i4 + 1;
                q(i4);
                n.f۶۳۲۱c = n.f۶۳۲۱c.j(d());
            }
            r(n.e(e(), iD2 + 1, d()));
        }
        return eVar;
    }

    public final void u() {
        z(d());
        if (this.f۶۲۸۸m || this.f۶۲۹۷c) {
            return;
        }
        int iD = d();
        synchronized (n.f۶۳۲۰b) {
            int i3 = n.f۶۳۲۲d;
            n.f۶۳۲۲d = i3 + 1;
            q(i3);
            n.f۶۳۲۱c = n.f۶۳۲۱c.j(d());
        }
        r(n.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0167 A[EDGE_INSN: B:103:0x0167->B:79:0x0167 BREAK  A[LOOP:4: B:65:0x0130->B:78:0x0164], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0167 A[EDGE_INSN: B:104:0x0167->B:79:0x0167 BREAK  A[LOOP:4: B:65:0x0130->B:78:0x0164], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e A[LOOP:0: B:33:0x009c->B:34:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00be A[LOOP:1: B:39:0x00bc->B:40:0x00be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x00df A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0107 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:59:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011e A[Catch: all -> 0x0113, LOOP:2: B:48:0x00e9->B:60:0x011e, LOOP_END, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0126 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:64:0x012f  */
    /* JADX WARN: Code duplicated, block: B:67:0x013a A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0144 A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:71:0x014c A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0160  */
    /* JADX WARN: Code duplicated, block: B:78:0x0164 A[Catch: all -> 0x0113, LOOP:4: B:65:0x0130->B:78:0x0164, LOOP_END, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:81:0x016b A[Catch: all -> 0x0113, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0172 A[Catch: all -> 0x0113, LOOP:6: B:82:0x0170->B:83:0x0172, LOOP_END, TryCatch #0 {all -> 0x0113, blocks: (B:43:0x00cd, B:45:0x00df, B:48:0x00e9, B:50:0x00f5, B:52:0x00ff, B:54:0x0107, B:57:0x0116, B:60:0x011e, B:62:0x0126, B:65:0x0130, B:67:0x013a, B:69:0x0144, B:71:0x014c, B:72:0x0157, B:78:0x0164, B:79:0x0167, B:81:0x016b, B:83:0x0172, B:84:0x017e), top: B:92:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:92:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0124 A[EDGE_INSN: B:98:0x0124->B:61:0x0124 BREAK  A[LOOP:2: B:48:0x00e9->B:60:0x011e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0124 A[EDGE_INSN: B:99:0x0124->B:61:0x0124 BREAK  A[LOOP:2: B:48:0x00e9->B:60:0x011e], SYNTHETIC] */
    public s v() {
        HashMap mapC;
        p۰۳۱j.B b3;
        ArrayList arrayList;
        int size;
        int i3;
        Object[] objArr;
        long[] jArr;
        int length;
        int i4;
        long j3;
        int i5;
        int i6;
        Object[] objArr2;
        long[] jArr2;
        int length2;
        int i7;
        long j4;
        long[] jArr3;
        int i8;
        int i9;
        J.f fVar;
        int size2;
        int i10;
        J.f fVar2;
        int size3;
        int i11;
        p۰۳۱j.B bW = w();
        if (bW != null) {
            AtomicReference atomicReference = n.f۶۳۲۷i;
            mapC = n.c((C۰۴۳۴c) atomicReference.get(), this, n.f۶۳۲۱c.c(((C۰۴۳۳b) atomicReference.get()).f۶۲۹۶b));
        } else {
            mapC = null;
        }
        List list = Z1.w.f۶۸۷۷h;
        synchronized (n.f۶۳۲۰b) {
            try {
                n.d(this);
                if (bW == null || bW.f۸۵۴۸d == 0) {
                    b();
                    C۰۴۳۳b r3 = (C۰۴۳۳b) n.f۶۳۲۷i.get();
                    n.v(r3, m.f۶۳۱۷k);
                    b3 = r3.f۶۲۸۳h;
                    if (b3 == null || !b3.h()) {
                        b3 = null;
                    }
                    this.f۶۲۸۸m = true;
                    if (b3 != null) {
                        fVar2 = new J.f(b3);
                        if (true ^ b3.g()) {
                            size3 = list.size();
                            for (i11 = 0; i11 < size3; i11++) {
                                ((p۰۴۱l2.e) list.get(i11)).invoke(fVar2, this);
                            }
                        }
                    }
                    if (bW != null && bW.h()) {
                        fVar = new J.f(bW);
                        size2 = list.size();
                        for (i10 = 0; i10 < size2; i10++) {
                            ((p۰۴۱l2.e) list.get(i10)).invoke(fVar, this);
                        }
                    }
                    synchronized (n.f۶۳۲۰b) {
                        try {
                            o();
                            n.g();
                            if (b3 != null) {
                                objArr2 = b3.f۸۵۴۶b;
                                jArr2 = b3.f۸۵۴۵a;
                                length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    i7 = 0;
                                    while (true) {
                                        j4 = jArr2[i7];
                                        jArr3 = jArr2;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            if (i7 != length2) {
                                                break;
                                                break;
                                            }
                                            i7++;
                                            jArr2 = jArr3;
                                        } else {
                                            i8 = 8 - ((~(i7 - length2)) >>> 31);
                                            for (i9 = 0; i9 < i8; i9++) {
                                                if ((j4 & 255) < 128) {
                                                    n.q((w) objArr2[(i7 << 3) + i9]);
                                                }
                                                j4 >>= 8;
                                            }
                                            if (i8 == 8) {
                                                break;
                                            }
                                            if (i7 != length2) {
                                                break;
                                            }
                                            i7++;
                                            jArr2 = jArr3;
                                        }
                                    }
                                }
                            }
                            if (bW != null) {
                                objArr = bW.f۸۵۴۶b;
                                jArr = bW.f۸۵۴۵a;
                                length = jArr.length - 2;
                                if (length >= 0) {
                                    i4 = 0;
                                    while (true) {
                                        j3 = jArr[i4];
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            i5 = 8 - ((~(i4 - length)) >>> 31);
                                            for (i6 = 0; i6 < i5; i6++) {
                                                if ((j3 & 255) < 128) {
                                                    n.q((w) objArr[(i4 << 3) + i6]);
                                                }
                                                j3 >>= 8;
                                            }
                                            if (i5 == 8) {
                                                break;
                                            }
                                        }
                                        if (i4 != length) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            }
                            arrayList = this.f۶۲۸۴i;
                            if (arrayList != null) {
                                size = arrayList.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    n.q((w) arrayList.get(i3));
                                }
                            }
                            this.f۶۲۸۴i = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return i.f۶۲۹۹b;
                }
                C۰۴۳۳b r4 = (C۰۴۳۳b) n.f۶۳۲۷i.get();
                s sVarY = y(n.f۶۳۲۲d, mapC, n.f۶۳۲۱c.c(r4.f۶۲۹۶b));
                if (!sVarY.equals(i.f۶۲۹۹b)) {
                    return sVarY;
                }
                b();
                n.v(r4, m.f۶۳۱۷k);
                b3 = r4.f۶۲۸۳h;
                A(null);
                r4.f۶۲۸۳h = null;
                list = n.f۶۳۲۵g;
                this.f۶۲۸۸m = true;
                if (b3 != null) {
                    fVar2 = new J.f(b3);
                    if (true ^ b3.g()) {
                        size3 = list.size();
                        while (i11 < size3) {
                            ((p۰۴۱l2.e) list.get(i11)).invoke(fVar2, this);
                        }
                    }
                }
                if (bW != null) {
                    fVar = new J.f(bW);
                    size2 = list.size();
                    while (i10 < size2) {
                        ((p۰۴۱l2.e) list.get(i10)).invoke(fVar, this);
                    }
                }
                synchronized (n.f۶۳۲۰b) {
                    o();
                    n.g();
                    if (b3 != null) {
                        objArr2 = b3.f۸۵۴۶b;
                        jArr2 = b3.f۸۵۴۵a;
                        length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            i7 = 0;
                            while (true) {
                                j4 = jArr2[i7];
                                jArr3 = jArr2;
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    if (i7 != length2) {
                                        break;
                                        break;
                                    }
                                    i7++;
                                    jArr2 = jArr3;
                                } else {
                                    i8 = 8 - ((~(i7 - length2)) >>> 31);
                                    while (i9 < i8) {
                                        if ((j4 & 255) < 128) {
                                            n.q((w) objArr2[(i7 << 3) + i9]);
                                        }
                                        j4 >>= 8;
                                    }
                                    if (i8 == 8) {
                                        break;
                                        break;
                                    }
                                    if (i7 != length2) {
                                        break;
                                        break;
                                    }
                                    i7++;
                                    jArr2 = jArr3;
                                }
                            }
                        }
                    }
                    if (bW != null) {
                        objArr = bW.f۸۵۴۶b;
                        jArr = bW.f۸۵۴۵a;
                        length = jArr.length - 2;
                        if (length >= 0) {
                            i4 = 0;
                            while (true) {
                                j3 = jArr[i4];
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i5 = 8 - ((~(i4 - length)) >>> 31);
                                    while (i6 < i5) {
                                        if ((j3 & 255) < 128) {
                                            n.q((w) objArr[(i4 << 3) + i6]);
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i5 == 8) {
                                        break;
                                        break;
                                    }
                                }
                                if (i4 != length) {
                                    break;
                                    break;
                                }
                                i4++;
                            }
                        }
                    }
                    arrayList = this.f۶۲۸۴i;
                    if (arrayList != null) {
                        size = arrayList.size();
                        while (i3 < size) {
                            n.q((w) arrayList.get(i3));
                        }
                    }
                    this.f۶۲۸۴i = null;
                    return i.f۶۲۹۹b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public p۰۳۱j.B w() {
        return this.f۶۲۸۳h;
    }

    @Override // R.g
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public p۰۴۱l2.c f() {
        return this.f۶۲۸۰e;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x017c A[LOOP:3: B:75:0x017a->B:76:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0196  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final s y(int i3, HashMap map, l lVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListQ0;
        ArrayList arrayList3;
        int size;
        int i4;
        ArrayList arrayList4;
        int size2;
        int i5;
        w wVar;
        y yVar;
        l lVar2;
        Object[] objArr;
        long[] jArr;
        l lVar3;
        int i6;
        y yVarS;
        y yVarC;
        l lVarI = e().j(d()).i(this.f۶۲۸۵j);
        p۰۳۱j.B bW = w();
        p۰۴۵m2.j.c(bW);
        Object[] objArr2 = bW.f۸۵۴۶b;
        long[] jArr2 = bW.f۸۵۴۵a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i7 = 0;
            arrayList3 = null;
            arrayListQ0 = null;
            while (true) {
                long j3 = jArr2[i7];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8;
                    int i9 = 8 - ((~(i7 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j3 & 255) < 128) {
                            w wVar2 = (w) objArr2[(i7 << 3) + i10];
                            y yVarB = wVar2.b();
                            y yVarS2 = n.s(yVarB, i3, lVar);
                            if (yVarS2 == null || (yVarS = n.s(yVarB, d(), lVarI)) == null) {
                                lVar3 = lVarI;
                            } else {
                                lVar3 = lVarI;
                                if (yVarS.f۶۳۶۶a != 1 && !yVarS2.equals(yVarS)) {
                                    y yVarS3 = n.s(yVarB, d(), e());
                                    if (yVarS3 == null) {
                                        n.r();
                                        throw null;
                                    }
                                    if (map == null || (yVarC = (y) map.get(yVarS2)) == null) {
                                        yVarC = wVar2.c(yVarS, yVarS2, yVarS3);
                                    }
                                    if (yVarC == null) {
                                        return new h();
                                    }
                                    if (!yVarC.equals(yVarS3)) {
                                        if (yVarC.equals(yVarS2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new Y1.g(wVar2, yVarS2.b()));
                                            if (arrayListQ0 == null) {
                                                arrayListQ0 = new ArrayList();
                                            }
                                            arrayListQ0.add(wVar2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!yVarC.equals(yVarS) ? new Y1.g(wVar2, yVarC) : new Y1.g(wVar2, yVarS.b()));
                                        }
                                    }
                                }
                            }
                            i6 = 8;
                        } else {
                            lVar3 = lVarI;
                            i6 = i8;
                        }
                        j3 >>= i6;
                        i10++;
                        i8 = i6;
                        objArr2 = objArr2;
                        jArr2 = jArr2;
                        lVarI = lVar3;
                    }
                    lVar2 = lVarI;
                    objArr = objArr2;
                    jArr = jArr2;
                    if (i9 != i8) {
                        break;
                    }
                } else {
                    lVar2 = lVarI;
                    objArr = objArr2;
                    jArr = jArr2;
                }
                if (i7 != length) {
                    i7++;
                    objArr2 = objArr;
                    jArr2 = jArr;
                    lVarI = lVar2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListQ0;
                }
            }
            if (arrayList3 != null) {
                u();
                size2 = arrayList3.size();
                for (i5 = 0; i5 < size2; i5++) {
                    Y1.g gVar = (Y1.g) arrayList3.get(i5);
                    wVar = (w) gVar.f۶۷۶۱h;
                    yVar = (y) gVar.f۶۷۶۲i;
                    yVar.f۶۳۶۶a = d();
                    synchronized (n.f۶۳۲۰b) {
                        yVar.f۶۳۶۷b = wVar.b();
                        wVar.g(yVar);
                    }
                }
            }
            if (arrayListQ0 != null) {
                size = arrayListQ0.size();
                for (i4 = 0; i4 < size; i4++) {
                    bW.j((w) arrayListQ0.get(i4));
                }
                arrayList4 = this.f۶۲۸۴i;
                if (arrayList4 != null) {
                    arrayListQ0 = Z1.n.q0(arrayList4, arrayListQ0);
                }
                this.f۶۲۸۴i = arrayListQ0;
            }
            return i.f۶۲۹۹b;
        }
        arrayList = null;
        arrayList2 = null;
        arrayListQ0 = arrayList;
        arrayList3 = arrayList2;
        if (arrayList3 != null) {
            u();
            size2 = arrayList3.size();
            while (i5 < size2) {
                Y1.g gVar2 = (Y1.g) arrayList3.get(i5);
                wVar = (w) gVar2.f۶۷۶۱h;
                yVar = (y) gVar2.f۶۷۶۲i;
                yVar.f۶۳۶۶a = d();
                synchronized (n.f۶۳۲۰b) {
                    yVar.f۶۳۶۷b = wVar.b();
                    wVar.g(yVar);
                }
            }
        }
        if (arrayListQ0 != null) {
            size = arrayListQ0.size();
            while (i4 < size) {
                bW.j((w) arrayListQ0.get(i4));
            }
            arrayList4 = this.f۶۲۸۴i;
            if (arrayList4 != null) {
                arrayListQ0 = Z1.n.q0(arrayList4, arrayListQ0);
            }
            this.f۶۲۸۴i = arrayListQ0;
        }
        return i.f۶۲۹۹b;
    }

    public final void z(int i3) {
        synchronized (n.f۶۳۲۰b) {
            this.f۶۲۸۵j = this.f۶۲۸۵j.j(i3);
        }
    }
}
