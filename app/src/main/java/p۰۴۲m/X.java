package p۰۴۲m;

import N0.e;
import N0.f;
import N0.h;
import N0.j;
import X.d;
import Y1.n;
import p۰۳۳j1.i;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class X extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۰۲۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final X f۹۰۱۲j = new X(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final X f۹۰۱۳k = new X(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final X f۹۰۱۴l = new X(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final X f۹۰۱۵m = new X(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final X f۹۰۱۶n = new X(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final X f۹۰۱۷o = new X(1, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final X f۹۰۱۸p = new X(1, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final X f۹۰۱۹q = new X(1, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final X f۹۰۲۰r = new X(1, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final X f۹۰۲۱s = new X(1, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final X f۹۰۲۲t = new X(1, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final X f۹۰۲۳u = new X(1, 11);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final X f۹۰۲۴v = new X(1, 12);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final X f۹۰۲۵w = new X(1, 13);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final X f۹۰۲۶x = new X(1, 14);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final X f۹۰۲۷y = new X(1, 15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final X f۹۰۲۸z = new X(1, 16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final X f۹۰۱۰A = new X(1, 17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final X f۹۰۱۱B = new X(1, 18);
    public static final X C = new X(1, 19);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(int i3, int i4) {
        super(i3);
        this.f۹۰۲۹i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۹۰۲۹i) {
            case 0:
                return n.f۶۷۷۲a;
            case 1:
                ((a) obj).invoke();
                return n.f۶۷۷۲a;
            case 2:
                long j3 = ((f) obj).f۴۵۹۸a;
                return new C۰۶۲۶o(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
            case 3:
                C۰۶۲۶o r7 = (C۰۶۲۶o) obj;
                return new f((((long) Float.floatToRawIntBits(r7.f۹۱۶۱a)) << 32) | (((long) Float.floatToRawIntBits(r7.f۹۱۶۲b)) & 4294967295L));
            case 4:
                return new C۰۶۲۵n(((e) obj).f۴۵۹۷h);
            case 5:
                return new e(((C۰۶۲۵n) obj).f۹۱۵۱a);
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C۰۶۲۵n(((Number) obj).floatValue());
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                return Float.valueOf(((C۰۶۲۵n) obj).f۹۱۵۱a);
            case i.BYTES_FIELD_NUMBER /* 8 */:
                long j4 = ((h) obj).f۴۶۰۰a;
                return new C۰۶۲۶o((int) (j4 >> 32), (int) (j4 & 4294967295L));
            case 9:
                C۰۶۲۶o r8 = (C۰۶۲۶o) obj;
                return new h(p۰۵۳o2.a.j(Math.round(r8.f۹۱۶۱a), Math.round(r8.f۹۱۶۲b)));
            case 10:
                long j5 = ((j) obj).f۴۶۰۶a;
                return new C۰۶۲۶o((int) (j5 >> 32), (int) (j5 & 4294967295L));
            case 11:
                C۰۶۲۶o r9 = (C۰۶۲۶o) obj;
                int iRound = Math.round(r9.f۹۱۶۱a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(r9.f۹۱۶۲b);
                return new j(p۰۰۰a.a.m(iRound, iRound2 >= 0 ? iRound2 : 0));
            case 12:
                return new C۰۶۲۵n(((Number) obj).intValue());
            case 13:
                return Integer.valueOf((int) ((C۰۶۲۵n) obj).f۹۱۵۱a);
            case 14:
                long j6 = ((Z.c) obj).f۶۷۹۴a;
                return new C۰۶۲۶o(Z.c.d(j6), Z.c.e(j6));
            case 15:
                C۰۶۲۶o r10 = (C۰۶۲۶o) obj;
                return new Z.c(d.g(r10.f۹۱۶۱a, r10.f۹۱۶۲b));
            case 16:
                Z.d dVar = (Z.d) obj;
                return new C۰۶۲۸q(dVar.f۶۷۹۶a, dVar.f۶۷۹۷b, dVar.f۶۷۹۸c, dVar.f۶۷۹۹d);
            case 17:
                C۰۶۲۸q r11 = (C۰۶۲۸q) obj;
                return new Z.d(r11.f۹۱۶۶a, r11.f۹۱۶۷b, r11.f۹۱۶۸c, r11.f۹۱۶۹d);
            case 18:
                long j7 = ((Z.f) obj).f۶۸۰۸a;
                return new C۰۶۲۶o(Z.f.d(j7), Z.f.b(j7));
            default:
                C۰۶۲۶o r12 = (C۰۶۲۶o) obj;
                return new Z.f(d.h(r12.f۹۱۶۱a, r12.f۹۱۶۲b));
        }
    }
}
