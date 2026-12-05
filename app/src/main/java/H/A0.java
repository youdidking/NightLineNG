package H;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class A0 extends p۰۱۵e2.i implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f۲۵۴۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f۲۵۴۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f۲۵۵۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p۰۳۱j.B f۲۵۵۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p۰۳۱j.B f۲۵۵۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p۰۳۱j.B f۲۵۵۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Set f۲۵۵۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p۰۳۱j.B f۲۵۵۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f۲۵۵۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Y f۲۵۵۷q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B0 f۲۵۵۸r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(B0 b3, c2.d dVar) {
        super(3, dVar);
        this.f۲۵۵۸r = b3;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0081 A[Catch: all -> 0x0029, LOOP:1: B:13:0x003f->B:24:0x0081, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:7:0x001a, B:10:0x002c, B:13:0x003f, B:15:0x004a, B:17:0x0056, B:19:0x0060, B:20:0x0070, B:24:0x0081, B:25:0x008a, B:28:0x0097, B:30:0x00a6, B:32:0x00b2, B:34:0x00bc, B:35:0x00c6, B:39:0x00d2, B:40:0x00d5, B:43:0x00e5, B:45:0x00f4, B:47:0x0100, B:49:0x010a, B:50:0x011a, B:56:0x0136, B:57:0x0139), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2 A[Catch: all -> 0x0029, LOOP:3: B:28:0x0097->B:39:0x00d2, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:7:0x001a, B:10:0x002c, B:13:0x003f, B:15:0x004a, B:17:0x0056, B:19:0x0060, B:20:0x0070, B:24:0x0081, B:25:0x008a, B:28:0x0097, B:30:0x00a6, B:32:0x00b2, B:34:0x00bc, B:35:0x00c6, B:39:0x00d2, B:40:0x00d5, B:43:0x00e5, B:45:0x00f4, B:47:0x0100, B:49:0x010a, B:50:0x011a, B:56:0x0136, B:57:0x0139), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:66:0x008a A[EDGE_INSN: B:66:0x008a->B:25:0x008a BREAK  A[LOOP:1: B:13:0x003f->B:24:0x0081], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5 A[EDGE_INSN: B:71:0x00d5->B:40:0x00d5 BREAK  A[LOOP:3: B:28:0x0097->B:39:0x00d2], SYNTHETIC] */
    public static final void j(B0 b3, List list, List list2, List list3, p۰۳۱j.B b4, p۰۳۱j.B b5, p۰۳۱j.B b6, p۰۳۱j.B b7) {
        synchronized (b3.f۲۵۶۳b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C۰۲۱۶v r9 = (C۰۲۱۶v) list3.get(i3);
                    r9.b();
                    b3.D(r9);
                }
                list3.clear();
                Object[] objArr = b4.f۸۵۴۶b;
                long[] jArr = b4.f۸۵۴۵a;
                int length = jArr.length - 2;
                long j3 = -9187201950435737472L;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j4 = jArr[i4];
                        long[] jArr2 = jArr;
                        if ((((~j4) << 7) & j4 & j3) != j3) {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((j4 & 255) < 128) {
                                    C۰۲۱۶v r14 = (C۰۲۱۶v) objArr[(i4 << 3) + i6];
                                    r14.b();
                                    b3.D(r14);
                                }
                                j4 >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            }
                            if (i4 != length) {
                                break;
                            }
                            i4++;
                            jArr = jArr2;
                            j3 = -9187201950435737472L;
                        } else if (i4 != length) {
                            break;
                            break;
                        } else {
                            i4++;
                            jArr = jArr2;
                            j3 = -9187201950435737472L;
                        }
                    }
                }
                b4.b();
                Object[] objArr2 = b5.f۸۵۴۶b;
                long[] jArr3 = b5.f۸۵۴۵a;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j5 = jArr3[i7];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i7 != length2) {
                                break;
                                break;
                            }
                            i7++;
                        } else {
                            int i8 = 8 - ((~(i7 - length2)) >>> 31);
                            for (int i9 = 0; i9 < i8; i9++) {
                                if ((j5 & 255) < 128) {
                                    ((C۰۲۱۶v) objArr2[(i7 << 3) + i9]).i();
                                }
                                j5 >>= 8;
                            }
                            if (i8 != 8) {
                                break;
                            } else if (i7 != length2) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                b5.b();
                b6.b();
                Object[] objArr3 = b7.f۸۵۴۶b;
                long[] jArr4 = b7.f۸۵۴۵a;
                int length3 = jArr4.length - 2;
                if (length3 >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j6 = jArr4[i10];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length3)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((j6 & 255) < 128) {
                                    C۰۲۱۶v r11 = (C۰۲۱۶v) objArr3[(i10 << 3) + i12];
                                    r11.b();
                                    b3.D(r11);
                                }
                                j6 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            }
                        }
                        if (i10 == length3) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
                b7.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void k(List list, B0 b3) {
        list.clear();
        synchronized (b3.f۲۵۶۳b) {
            try {
                ArrayList arrayList = b3.f۲۵۷۱j;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    list.add((AbstractC۰۱۷۸b0) arrayList.get(i3));
                }
                b3.f۲۵۷۱j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) throws Throwable {
        A0 a1 = new A0(this.f۲۵۵۸r, (c2.d) obj3);
        a1.f۲۵۵۷q = (Y) obj2;
        a1.invokeSuspend(Y1.n.f۶۷۷۲a);
        return p۰۱۱d2.a.f۸۰۵۰h;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0099 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d0 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #1 {, blocks: (B:19:0x00c8, B:22:0x00d0), top: B:68:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:41:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x014a  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x014a -> B:43:0x0151). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01fb -> B:12:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: H.A0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
