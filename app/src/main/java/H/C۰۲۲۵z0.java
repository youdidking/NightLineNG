package H;

import R.C۰۴۳۳b;
import android.os.Trace;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: H.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۲۵z0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B0 f۲۹۱۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۳۱j.B f۲۹۱۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۳۱j.B f۲۹۱۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ List f۲۹۱۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f۲۹۱۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p۰۳۱j.B f۲۹۱۵n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f۲۹۱۶o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p۰۳۱j.B f۲۹۱۷p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Set f۲۹۱۸q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۲۵z0(B0 b3, p۰۳۱j.B b4, p۰۳۱j.B b5, List list, List list2, p۰۳۱j.B b6, List list3, p۰۳۱j.B b7, Set set) {
        super(1);
        this.f۲۹۱۰i = b3;
        this.f۲۹۱۱j = b4;
        this.f۲۹۱۲k = b5;
        this.f۲۹۱۳l = list;
        this.f۲۹۱۴m = list2;
        this.f۲۹۱۵n = b6;
        this.f۲۹۱۶o = list3;
        this.f۲۹۱۷p = b7;
        this.f۲۹۱۸q = set;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0177  */
    /* JADX WARN: Code duplicated, block: B:108:0x0188  */
    /* JADX WARN: Code duplicated, block: B:111:0x0197 A[Catch: all -> 0x01bd, Exception -> 0x01bf, TryCatch #8 {Exception -> 0x01bf, blocks: (B:106:0x017f, B:109:0x0189, B:111:0x0197, B:113:0x01a5, B:115:0x01ad), top: B:236:0x017f, outer: #15 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01a5 A[Catch: all -> 0x01bd, Exception -> 0x01bf, TryCatch #8 {Exception -> 0x01bf, blocks: (B:106:0x017f, B:109:0x0189, B:111:0x0197, B:113:0x01a5, B:115:0x01ad), top: B:236:0x017f, outer: #15 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01ad A[Catch: all -> 0x01bd, Exception -> 0x01bf, TRY_LEAVE, TryCatch #8 {Exception -> 0x01bf, blocks: (B:106:0x017f, B:109:0x0189, B:111:0x0197, B:113:0x01a5, B:115:0x01ad), top: B:236:0x017f, outer: #15 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d3 A[LOOP:2: B:109:0x0189->B:128:0x01d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x01ef A[Catch: all -> 0x00dd, TryCatch #17 {all -> 0x00dd, blocks: (B:29:0x0066, B:30:0x006b, B:40:0x008b, B:41:0x008c, B:42:0x0092, B:44:0x009a, B:47:0x00a6, B:61:0x00d9, B:70:0x00f6, B:100:0x016e, B:95:0x015a, B:104:0x0179, B:129:0x01d6, B:135:0x01ef, B:136:0x01f1, B:138:0x01f5, B:139:0x01f6, B:142:0x020a, B:143:0x020b, B:133:0x01eb, B:134:0x01ee, B:132:0x01e6, B:101:0x0173, B:102:0x0176, B:68:0x00f2, B:69:0x00f5, B:66:0x00ea, B:210:0x0307, B:162:0x023b, B:164:0x0244, B:190:0x02b1, B:199:0x02de, B:193:0x02b8, B:195:0x02c0, B:196:0x02cb, B:198:0x02d1, B:204:0x02e9, B:166:0x024c, B:167:0x024e, B:189:0x02b0, B:205:0x02f5, B:206:0x02f6, B:214:0x030f, B:215:0x0312, B:216:0x0313, B:217:0x0314, B:50:0x00ae, B:52:0x00b5, B:57:0x00c6, B:59:0x00cd, B:65:0x00e0, B:31:0x006c, B:33:0x0072, B:34:0x0075, B:39:0x0086, B:73:0x0104, B:77:0x0112, B:79:0x011f, B:81:0x012b, B:83:0x0133, B:99:0x0162, B:144:0x020c, B:147:0x0213, B:149:0x021b, B:151:0x0221, B:157:0x022d, B:209:0x02fd, B:137:0x01f2, B:168:0x024f, B:170:0x025a, B:172:0x0268, B:174:0x026e, B:177:0x0275, B:178:0x0279, B:180:0x0281, B:182:0x028d, B:184:0x0293, B:187:0x02a3, B:186:0x029b, B:188:0x02a7, B:106:0x017f, B:109:0x0189, B:111:0x0197, B:113:0x01a5, B:115:0x01ad, B:131:0x01da), top: B:253:0x0066, inners: #0, #1, #2, #3, #4, #9, #15, #18 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x01d6 A[EDGE_INSN: B:261:0x01d6->B:129:0x01d6 BREAK  A[LOOP:2: B:109:0x0189->B:128:0x01d3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x01d6 A[EDGE_INSN: B:262:0x01d6->B:129:0x01d6 BREAK  A[LOOP:2: B:109:0x0189->B:128:0x01d3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x015a A[EDGE_INSN: B:264:0x015a->B:95:0x015a BREAK  A[LOOP:4: B:246:0x0112->B:94:0x0153], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x015a A[EDGE_INSN: B:265:0x015a->B:95:0x015a BREAK  A[LOOP:4: B:246:0x0112->B:94:0x0153], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0111  */
    /* JADX WARN: Code duplicated, block: B:79:0x011f A[Catch: all -> 0x0144, Exception -> 0x0146, TryCatch #2 {all -> 0x0144, blocks: (B:73:0x0104, B:77:0x0112, B:79:0x011f, B:81:0x012b, B:83:0x0133, B:99:0x0162), top: B:227:0x0102, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x012b A[Catch: all -> 0x0144, Exception -> 0x0146, TryCatch #2 {all -> 0x0144, blocks: (B:73:0x0104, B:77:0x0112, B:79:0x011f, B:81:0x012b, B:83:0x0133, B:99:0x0162), top: B:227:0x0102, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0133 A[Catch: all -> 0x0144, Exception -> 0x0146, TRY_LEAVE, TryCatch #2 {all -> 0x0144, blocks: (B:73:0x0104, B:77:0x0112, B:79:0x011f, B:81:0x012b, B:83:0x0133, B:99:0x0162), top: B:227:0x0102, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0153 A[LOOP:4: B:246:0x0112->B:94:0x0153, LOOP_END] */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        boolean zV;
        p۰۳۱j.B b3;
        boolean z3;
        char c3;
        p۰۳۱j.B b4;
        Object[] objArr;
        long[] jArr;
        int length;
        int i3;
        long j3;
        long[] jArr2;
        int i4;
        int i5;
        Object[] objArr2;
        long[] jArr3;
        int length2;
        int i6;
        long j4;
        int i7;
        long j5;
        int i8;
        boolean z4;
        long jLongValue = ((Number) obj).longValue();
        B0 b5 = this.f۲۹۱۰i;
        synchronized (b5.f۲۵۶۳b) {
            zV = b5.v();
        }
        boolean z5 = true;
        if (zV) {
            B0 b6 = this.f۲۹۱۰i;
            Trace.beginSection("Recomposer:animation");
            try {
                b6.f۲۵۶۲a.c(jLongValue);
                synchronized (R.n.f۶۳۲۰b) {
                    p۰۳۱j.B b7 = ((C۰۴۳۳b) R.n.f۶۳۲۷i.get()).f۶۲۸۳h;
                    z4 = b7 != null && b7.h();
                }
                if (z4) {
                    R.n.a();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        B0 b8 = this.f۲۹۱۰i;
        p۰۳۱j.B b9 = this.f۲۹۱۱j;
        p۰۳۱j.B b10 = this.f۲۹۱۲k;
        List list = this.f۲۹۱۳l;
        List list2 = this.f۲۹۱۴m;
        p۰۳۱j.B b11 = this.f۲۹۱۵n;
        List list3 = this.f۲۹۱۶o;
        p۰۳۱j.B b12 = this.f۲۹۱۷p;
        Set set = this.f۲۹۱۸q;
        Trace.beginSection("Recomposer:recompose");
        try {
            B0.r(b8);
            synchronized (b8.f۲۵۶۳b) {
                try {
                    J.d dVar = b8.f۲۵۶۹h;
                    int i9 = dVar.f۴۰۱۵j;
                    if (i9 > 0) {
                        Object[] objArr3 = dVar.f۴۰۱۳h;
                        int i10 = 0;
                        do {
                            list.add((C۰۲۱۶v) objArr3[i10]);
                            i10++;
                        } while (i10 < i9);
                    }
                    b8.f۲۵۶۹h.h();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            b9.b();
            b10.b();
            try {
                while (true) {
                    if (!(list.isEmpty() ^ z5) && !(list2.isEmpty() ^ z5)) {
                        break;
                    }
                    p۰۳۱j.B b13 = b9;
                    try {
                        try {
                            int size = list.size();
                            int i11 = 0;
                            while (i11 < size) {
                                try {
                                    C۰۲۱۶v r10 = (C۰۲۱۶v) list.get(i11);
                                    b3 = b13;
                                    try {
                                        C۰۲۱۶v r11 = B0.q(b8, r10, b3);
                                        if (r11 != null) {
                                            list3.add(r11);
                                        }
                                        b10.a(r10);
                                        i11++;
                                        b13 = b3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        z3 = z5;
                                        B0.C(b8, e, z3, 2);
                                        A0.j(b8, list, list2, list3, b11, b12, b3, b10);
                                        list.clear();
                                        Trace.endSection();
                                        return Y1.n.f۶۷۷۲a;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    b3 = b13;
                                }
                            }
                            b9 = b13;
                            list.clear();
                            if (b9.h() || b8.f۲۵۶۹h.m()) {
                                synchronized (b8.f۲۵۶۳b) {
                                    try {
                                        List listX = b8.x();
                                        int size2 = listX.size();
                                        for (int i12 = 0; i12 < size2; i12++) {
                                            C۰۲۱۶v r4 = (C۰۲۱۶v) listX.get(i12);
                                            if (!b10.c(r4) && r4.v(set)) {
                                                list.add(r4);
                                            }
                                        }
                                        J.d dVar2 = b8.f۲۵۶۹h;
                                        int i13 = dVar2.f۴۰۱۵j;
                                        int i14 = 0;
                                        for (int i15 = 0; i15 < i13; i15++) {
                                            C۰۲۱۶v r5 = (C۰۲۱۶v) dVar2.f۴۰۱۳h[i15];
                                            if (!b10.c(r5) && !list.contains(r5)) {
                                                list.add(r5);
                                                i14++;
                                            } else if (i14 > 0) {
                                                Object[] objArr4 = dVar2.f۴۰۱۳h;
                                                objArr4[i15 - i14] = objArr4[i15];
                                            }
                                        }
                                        int i16 = i13 - i14;
                                        Z1.m.f0(dVar2.f۴۰۱۳h, i16, i13);
                                        dVar2.f۴۰۱۵j = i16;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            if (list.isEmpty()) {
                                while (true) {
                                    try {
                                        A0.k(list2, b8);
                                        if (!list2.isEmpty()) {
                                            List listA = b8.A(list2, b9);
                                            b11.getClass();
                                            for (Object obj2 : listA) {
                                                b11.f۸۵۴۶b[b11.d(obj2)] = obj2;
                                            }
                                        }
                                    } catch (Exception e5) {
                                        B0.C(b8, e5, true, 2);
                                        A0.j(b8, list, list2, list3, b11, b12, b9, b10);
                                    }
                                }
                            }
                            z5 = true;
                        } catch (Exception e6) {
                            e = e6;
                            b3 = b13;
                            z3 = true;
                        }
                    } catch (Throwable th4) {
                        list.clear();
                        throw th4;
                    }
                    Trace.endSection();
                    return Y1.n.f۶۷۷۲a;
                }
                if (list3.isEmpty() ^ z5) {
                    try {
                        int size3 = list3.size();
                        for (int i17 = 0; i17 < size3; i17++) {
                            b12.a((C۰۲۱۶v) list3.get(i17));
                        }
                        int size4 = list3.size();
                        for (int i18 = 0; i18 < size4; i18++) {
                            ((C۰۲۱۶v) list3.get(i18)).f();
                        }
                        list3.clear();
                        c3 = 7;
                        try {
                            if (b11.h()) {
                                try {
                                    b12.i(b11);
                                    objArr = b11.f۸۵۴۶b;
                                    jArr = b11.f۸۵۴۵a;
                                    length = jArr.length - 2;
                                    b4 = b9;
                                    if (length >= 0) {
                                        i3 = 0;
                                        while (true) {
                                            try {
                                                j3 = jArr[i3];
                                                jArr2 = jArr;
                                                if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    if (i3 != length) {
                                                        break;
                                                        break;
                                                    }
                                                    i3++;
                                                    jArr = jArr2;
                                                    c3 = 7;
                                                } else {
                                                    i4 = 8 - ((~(i3 - length)) >>> 31);
                                                    for (i5 = 0; i5 < i4; i5++) {
                                                        if ((j3 & 255) < 128) {
                                                            ((C۰۲۱۶v) objArr[(i3 << 3) + i5]).h();
                                                        }
                                                        j3 >>= 8;
                                                    }
                                                    if (i4 == 8) {
                                                        break;
                                                    }
                                                    if (i3 != length) {
                                                        break;
                                                    }
                                                    i3++;
                                                    jArr = jArr2;
                                                    c3 = 7;
                                                }
                                            } catch (Exception e7) {
                                                e = e7;
                                                B0.C(b8, e, false, 6);
                                                A0.j(b8, list, list2, list3, b11, b12, b4, b10);
                                                b11.b();
                                            }
                                        }
                                    }
                                    b11.b();
                                } catch (Exception e8) {
                                    e = e8;
                                    b4 = b9;
                                }
                            } else {
                                b4 = b9;
                            }
                            if (b12.h()) {
                                try {
                                    try {
                                        objArr2 = b12.f۸۵۴۶b;
                                        jArr3 = b12.f۸۵۴۵a;
                                        length2 = jArr3.length - 2;
                                        if (length2 >= 0) {
                                            i6 = 0;
                                            while (true) {
                                                j4 = jArr3[i6];
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    i7 = 8 - ((~(i6 - length2)) >>> 31);
                                                    j5 = j4;
                                                    for (i8 = 0; i8 < i7; i8++) {
                                                        if ((j5 & 255) < 128) {
                                                            ((C۰۲۱۶v) objArr2[(i6 << 3) + i8]).i();
                                                        }
                                                        j5 >>= 8;
                                                    }
                                                    if (i7 == 8) {
                                                        break;
                                                    }
                                                }
                                                if (i6 != length2) {
                                                    break;
                                                }
                                                i6++;
                                            }
                                        }
                                        b12.b();
                                        synchronized (b8.f۲۵۶۳b) {
                                            b8.u();
                                        }
                                        R.n.k().m();
                                        b10.b();
                                        b4.b();
                                        b8.f۲۵۷۵n = null;
                                    } catch (Throwable th5) {
                                        b12.b();
                                        throw th5;
                                    }
                                } catch (Exception e9) {
                                    B0.C(b8, e9, false, 6);
                                    A0.j(b8, list, list2, list3, b11, b12, b4, b10);
                                    b12.b();
                                }
                            } else {
                                synchronized (b8.f۲۵۶۳b) {
                                    b8.u();
                                    R.n.k().m();
                                    b10.b();
                                    b4.b();
                                    b8.f۲۵۷۵n = null;
                                }
                            }
                        } catch (Throwable th6) {
                            b11.b();
                            throw th6;
                        }
                    } catch (Exception e10) {
                        B0.C(b8, e10, false, 6);
                        A0.j(b8, list, list2, list3, b11, b12, b9, b10);
                        list3.clear();
                    }
                } else {
                    c3 = 7;
                    if (b11.h()) {
                        b12.i(b11);
                        objArr = b11.f۸۵۴۶b;
                        jArr = b11.f۸۵۴۵a;
                        length = jArr.length - 2;
                        b4 = b9;
                        if (length >= 0) {
                            i3 = 0;
                            while (true) {
                                j3 = jArr[i3];
                                jArr2 = jArr;
                                if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    if (i3 != length) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                    jArr = jArr2;
                                    c3 = 7;
                                } else {
                                    i4 = 8 - ((~(i3 - length)) >>> 31);
                                    while (i5 < i4) {
                                        if ((j3 & 255) < 128) {
                                            ((C۰۲۱۶v) objArr[(i3 << 3) + i5]).h();
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i4 == 8) {
                                        break;
                                        break;
                                    }
                                    if (i3 != length) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                    jArr = jArr2;
                                    c3 = 7;
                                }
                            }
                        }
                        b11.b();
                    } else {
                        b4 = b9;
                    }
                    if (b12.h()) {
                        objArr2 = b12.f۸۵۴۶b;
                        jArr3 = b12.f۸۵۴۵a;
                        length2 = jArr3.length - 2;
                        if (length2 >= 0) {
                            i6 = 0;
                            while (true) {
                                j4 = jArr3[i6];
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i7 = 8 - ((~(i6 - length2)) >>> 31);
                                    j5 = j4;
                                    while (i8 < i7) {
                                        if ((j5 & 255) < 128) {
                                            ((C۰۲۱۶v) objArr2[(i6 << 3) + i8]).i();
                                        }
                                        j5 >>= 8;
                                    }
                                    if (i7 == 8) {
                                        break;
                                        break;
                                    }
                                }
                                if (i6 != length2) {
                                    break;
                                    break;
                                }
                                i6++;
                            }
                        }
                        b12.b();
                        synchronized (b8.f۲۵۶۳b) {
                            b8.u();
                            R.n.k().m();
                            b10.b();
                            b4.b();
                            b8.f۲۵۷۵n = null;
                        }
                    } else {
                        synchronized (b8.f۲۵۶۳b) {
                            b8.u();
                            R.n.k().m();
                            b10.b();
                            b4.b();
                            b8.f۲۵۷۵n = null;
                        }
                    }
                }
                Trace.endSection();
                return Y1.n.f۶۷۷۲a;
            } catch (Throwable th7) {
                list3.clear();
                throw th7;
            }
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }
}
