package B0;

import B.X;
import android.text.Layout;
import java.io.Serializable;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۶m;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۸۱i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۴۸۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۸۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Serializable f۴۸۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۴۸۵m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j3, float[] fArr, p۰۴۵m2.s sVar, p۰۴۵m2.r rVar) {
        super(1);
        this.f۴۸۲j = j3;
        this.f۴۸۳k = fArr;
        this.f۴۸۴l = sVar;
        this.f۴۸۵m = rVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) throws Throwable {
        C0.G g3;
        boolean z3;
        boolean z4;
        float fA;
        float fA2;
        float f3;
        switch (this.f۴۸۱i) {
            case 0:
                q qVar = (q) obj;
                int i3 = qVar.f۵۰۳b;
                long j3 = this.f۴۸۲j;
                int iE = i3 > I.e(j3) ? qVar.f۵۰۳b : I.e(j3);
                int iD = I.d(j3);
                int iD2 = qVar.f۵۰۴c;
                if (iD2 >= iD) {
                    iD2 = I.d(j3);
                }
                long jU = p۰۳۶k0.c.u(qVar.b(iE), qVar.b(iD2));
                p۰۴۵m2.s sVar = (p۰۴۵m2.s) this.f۴۸۴l;
                int i4 = sVar.f۹۳۱۰h;
                C۰۰۲۹a r3 = qVar.f۵۰۲a;
                r3.getClass();
                int iE2 = I.e(jU);
                int iD3 = I.d(jU);
                C0.G g4 = r3.f۴۴۸d;
                Layout layout = g4.f۶۷۵f;
                int length = layout.getText().length();
                if (iE2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0".toString());
                }
                if (iE2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length".toString());
                }
                if (iD3 <= iE2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset".toString());
                }
                if (iD3 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length".toString());
                }
                int i5 = (iD3 - iE2) * 4;
                float[] fArr = (float[]) this.f۴۸۳k;
                if (fArr.length - i4 < i5) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4".toString());
                }
                int lineForOffset = layout.getLineForOffset(iE2);
                int lineForOffset2 = layout.getLineForOffset(iD3 - 1);
                C0.q qVar2 = new C0.q(g4);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int iF = g4.f(lineForOffset);
                        int iMax = Math.max(iE2, lineStart);
                        int iMin = Math.min(iD3, iF);
                        float fG = g4.g(lineForOffset);
                        float fE = g4.e(lineForOffset);
                        int i6 = i4;
                        int i7 = iE2;
                        int i8 = iD3;
                        boolean z5 = false;
                        boolean z6 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean z7 = !z6;
                        int i9 = iMax;
                        int i10 = i6;
                        while (i9 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i9);
                            if (!z6 || zIsRtlCharAt) {
                                g3 = g4;
                                if (z6 && zIsRtlCharAt) {
                                    float fA3 = qVar2.a(i9, false, false, false);
                                    z3 = z6;
                                    fA = qVar2.a(i9 + 1, true, true, false);
                                    z4 = false;
                                    fA2 = fA3;
                                } else {
                                    z3 = z6;
                                    if (z7 && zIsRtlCharAt) {
                                        float fA4 = qVar2.a(i9, false, false, true);
                                        fA = qVar2.a(i9 + 1, true, true, true);
                                        fA2 = fA4;
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                        fA = qVar2.a(i9, false, false, false);
                                        fA2 = qVar2.a(i9 + 1, true, true, false);
                                    }
                                }
                            } else {
                                g3 = g4;
                                fA = qVar2.a(i9, z5, z5, true);
                                fA2 = qVar2.a(i9 + 1, true, true, true);
                                z3 = z6;
                                z4 = false;
                            }
                            fArr[i10] = fA;
                            fArr[i10 + 1] = fG;
                            fArr[i10 + 2] = fA2;
                            fArr[i10 + 3] = fE;
                            i10 += 4;
                            i9++;
                            z5 = z4;
                            g4 = g3;
                            z6 = z3;
                        }
                        C0.G g5 = g4;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i4 = i10;
                            iE2 = i7;
                            iD3 = i8;
                            g4 = g5;
                        }
                    }
                }
                int iC = (I.c(jU) * 4) + sVar.f۹۳۱۰h;
                int i11 = sVar.f۹۳۱۰h;
                while (true) {
                    p۰۴۵m2.r rVar = (p۰۴۵m2.r) this.f۴۸۵m;
                    if (i11 >= iC) {
                        sVar.f۹۳۱۰h = iC;
                        rVar.f۹۳۰۹h = r3.b() + rVar.f۹۳۰۹h;
                        return Y1.n.f۶۷۷۲a;
                    }
                    int i12 = i11 + 1;
                    float f4 = fArr[i12];
                    float f5 = rVar.f۹۳۰۹h;
                    fArr[i12] = f4 + f5;
                    int i13 = i11 + 3;
                    fArr[i13] = fArr[i13] + f5;
                    i11 += 4;
                }
                break;
            default:
                p۰۶۲s0.G g6 = (p۰۶۲s0.G) obj;
                g6.a();
                Z.d dVar = (Z.d) this.f۴۸۳k;
                float f6 = dVar.f۶۷۹۶a;
                p۰۴۵m2.u uVar = (p۰۴۵m2.u) this.f۴۸۴l;
                long j4 = this.f۴۸۲j;
                C۰۴۵۶m r11 = (C۰۴۵۶m) this.f۴۸۵m;
                p۰۰۷c0.b bVar = g6.f۱۰۵۰۹h;
                X x3 = (X) bVar.f۷۸۸۲i.f۲۴۴۱b;
                float f7 = dVar.f۶۷۹۷b;
                x3.t(f6, f7);
                try {
                    f3 = f7;
                    try {
                        p۰۰۷c0.d.D(g6, (C۰۴۵۰g) uVar.f۹۳۱۲h, 0L, j4, 0L, 0.0f, r11, 0, 890);
                        ((X) bVar.f۷۸۸۲i.f۲۴۴۱b).t(-f6, -f3);
                        return Y1.n.f۶۷۷۲a;
                    } catch (Throwable th) {
                        th = th;
                        ((X) bVar.f۷۸۸۲i.f۲۴۴۱b).t(-f6, -f3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f3 = f7;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Z.d dVar, p۰۴۵m2.u uVar, long j3, C۰۴۵۶m r6) {
        super(1);
        this.f۴۸۳k = dVar;
        this.f۴۸۴l = uVar;
        this.f۴۸۲j = j3;
        this.f۴۸۵m = r6;
    }
}
