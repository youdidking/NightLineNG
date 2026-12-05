package I1;

import H.C۰۲۱۳t0;
import H0.C۰۲۲۶a;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import io.nekohasekai.libbox.Libbox;
import java.net.InetAddress;
import java.net.ServerSocket;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: renamed from: I1.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۲۷۸i1 extends p۰۴۵m2.h implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f۳۷۳۵p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۲۷۸i1(int i3, Object obj, Class cls, String str, String str2, int i4, int i5) {
        super(i3, i4, cls, obj, str, str2);
        this.f۳۷۳۵p = i5;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x0070  */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        boolean z3;
        C۰۲۲۶a r4;
        int iL;
        Integer numValueOf;
        switch (this.f۳۷۳۵p) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                ((C۰۲۸۴k1) this.f۹۲۹۳i).getClass();
                try {
                    z3 = true;
                    X.d.q(new ServerSocket(iIntValue, 1, InetAddress.getByName("127.0.0.1")), null);
                    break;
                } catch (Exception unused) {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 1:
                p۰۴۱l2.a aVar = (p۰۴۱l2.a) obj;
                J.d dVar = ((C۰۸۴۵t) this.f۹۲۹۳i).f۱۱۴۰۰w0;
                if (!dVar.i(aVar)) {
                    dVar.b(aVar);
                }
                return Y1.n.f۶۷۷۲a;
            case 2:
                int i3 = ((Y.b) obj).f۶۷۱۱a;
                C۰۸۴۵t r3 = (C۰۸۴۵t) this.f۹۲۹۳i;
                r3.getClass();
                boolean zE = false;
                if (!Y.b.a(i3, 7) && !Y.b.a(i3, 8)) {
                    Integer numJ = Y.d.J(i3);
                    if (numJ == null) {
                        throw new IllegalStateException("Invalid focus direction".toString());
                    }
                    int iIntValue2 = numJ.intValue();
                    Z.d dVarX = r3.x();
                    Rect rectA = dVarX != null ? p۰۰۱a0.K.A(dVarX) : null;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View viewFindNextFocus = rectA == null ? focusFinder.findNextFocus(r3, r3.findFocus(), iIntValue2) : focusFinder.findNextFocusFromRect(r3, rectA, iIntValue2);
                    if (viewFindNextFocus != null) {
                        zE = Y.d.E(viewFindNextFocus, Integer.valueOf(iIntValue2), rectA);
                    }
                }
                return Boolean.valueOf(zE);
            default:
                KeyEvent keyEvent = ((p۰۳۶k0.b) obj).f۸۷۱۳a;
                p۰۷۹x.b0 b0Var = (p۰۷۹x.b0) this.f۹۲۹۳i;
                b0Var.getClass();
                boolean z4 = true;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    r4 = null;
                } else {
                    p۰۷۹x.B b3 = b0Var.f۱۱۹۰۸i;
                    b3.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        b3.f۱۱۷۸۱a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        numValueOf = null;
                    } else {
                        Integer num = b3.f۱۱۷۸۱a;
                        if (num != null) {
                            b3.f۱۱۷۸۱a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            numValueOf = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf = null;
                            }
                            if (numValueOf == null) {
                                numValueOf = Integer.valueOf(unicodeChar);
                            }
                        } else {
                            numValueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf != null) {
                        r4 = new C۰۲۲۶a(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
                    } else {
                        r4 = null;
                    }
                }
                B.i0 i0Var = b0Var.f۱۱۹۰۵f;
                boolean z5 = b0Var.f۱۱۹۰۳d;
                boolean z6 = false;
                if (r4 != null) {
                    if (z5) {
                        b0Var.a(X.d.F(r4));
                        i0Var.f۳۱۳a = null;
                    } else {
                        z4 = false;
                    }
                    z6 = z4;
                } else if (X.d.w(p۰۳۶k0.c.i0(keyEvent), 2) && (iL = b0Var.f۱۱۹۰۹j.l(keyEvent)) != 0) {
                    boolean z7 = true;
                    switch (iL) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                        case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                        case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                            z7 = false;
                        case 18:
                        case 19:
                        case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                            if (!z7 || z5) {
                                p۰۴۵m2.q qVar = new p۰۴۵m2.q();
                                qVar.f۹۳۰۸h = true;
                                C۰۲۱۳t0 r5 = new C۰۲۱۳t0(iL, b0Var, qVar);
                                p۰۷۹x.n0 n0VarD = b0Var.f۱۱۹۰۰a.d();
                                H0.A a3 = b0Var.f۱۱۹۰۲c;
                                B.U u3 = new B.U(a3, b0Var.f۱۱۹۰۶g, n0VarD, i0Var);
                                r5.i(u3);
                                if (!B0.I.a(u3.f۲۲۳f, a3.f۲۹۲۰b) || !p۰۴۵m2.j.a(u3.f۲۲۴g, a3.f۲۹۱۹a)) {
                                    b0Var.f۱۱۹۱۰k.i(H0.A.a(a3, u3.f۲۲۴g, u3.f۲۲۳f, 4));
                                }
                                p۰۷۹x.o0 o0Var = b0Var.f۱۱۹۰۷h;
                                if (o0Var != null) {
                                    o0Var.f۱۲۰۵۹f = true;
                                }
                                z6 = qVar.f۹۳۰۸h;
                            }
                            break;
                        default:
                            throw null;
                    }
                }
                return Boolean.valueOf(z6);
        }
    }
}
