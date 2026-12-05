package p۰۴۲m;

import A2.v;
import B.X;
import H.X0;
import H2.e;
import X.k;
import Y1.n;
import android.util.Log;
import android.view.KeyEvent;
import androidx.profileinstaller.ProfileInstallReceiver;
import c2.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p۰۱۱d2.a;
import p۰۳۱j.l;
import p۰۳۱j.m;
import p۰۳۳j1.i;
import p۰۴۳m0.r;
import p۰۴۳m0.t;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۷۰u1.c;
import p۰۷۹x.H;
import p۰۷۹x.V;
import p۰۸۷z.s;
import p۰۹۰z2.C۰۹۱۲a;
import p۰۹۰z2.InterfaceC۰۹۱۶e;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements InterfaceC۰۶۲۹s, p0, c, H, InterfaceC۰۹۱۶e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۹۱۷۰h;

    public q0() {
        this.f۹۱۷۰h = new l(10);
    }

    @Override // p۰۴۲m.p0, p۰۴۲m.o0
    public boolean a() {
        ((e) this.f۹۱۷۰h).getClass();
        return false;
    }

    @Override // p۰۷۰u1.c
    public void c(int i3, Serializable serializable) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case i.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f۹۱۷۰h).setResultCode(i3);
    }

    @Override // p۰۴۲m.o0
    public r e(long j3, r rVar, r rVar2, r rVar3) {
        return ((e) this.f۹۱۷۰h).e(j3, rVar, rVar2, rVar3);
    }

    @Override // p۰۷۰u1.c
    public void f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p۰۴۲m.o0
    public r g(long j3, r rVar, r rVar2, r rVar3) {
        return ((e) this.f۹۱۷۰h).g(j3, rVar, rVar2, rVar3);
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۹s
    public A get(int i3) {
        return (A) this.f۹۱۷۰h;
    }

    @Override // p۰۴۲m.o0
    public long i(r rVar, r rVar2, r rVar3) {
        return ((e) this.f۹۱۷۰h).i(rVar, rVar2, rVar3);
    }

    @Override // p۰۴۲m.o0
    public r j(r rVar, r rVar2, r rVar3) {
        return ((e) this.f۹۱۷۰h).j(rVar, rVar2, rVar3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p۰۹۰z2.InterfaceC۰۹۱۶e
    public Object k(InterfaceC۰۹۱۷f r7, d dVar) throws Throwable {
        C۰۹۱۲a r3;
        Throwable th;
        v vVar;
        if (dVar instanceof C۰۹۱۲a) {
            r3 = (C۰۹۱۲a) dVar;
            int i3 = r3.f۱۲۵۳۸k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۱۲۵۳۸k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۹۱۲a(this, dVar);
            }
        } else {
            r3 = new C۰۹۱۲a(this, dVar);
        }
        Object obj = r3.f۱۲۵۳۶i;
        a aVar = a.f۸۰۵۰h;
        int i4 = r3.f۱۲۵۳۸k;
        n nVar = n.f۶۷۷۲a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vVar = r3.f۱۲۵۳۵h;
            try {
                Y0.d.T(obj);
                vVar.releaseIntercepted();
                return nVar;
            } catch (Throwable th2) {
                th = th2;
                vVar.releaseIntercepted();
                throw th;
            }
        }
        Y0.d.T(obj);
        v vVar2 = new v(r7, r3.getContext());
        try {
            r3.f۱۲۵۳۵h = vVar2;
            r3.f۱۲۵۳۸k = 1;
            Object objInvoke = ((p۰۴۱l2.e) this.f۹۱۷۰h).invoke(vVar2, r3);
            if (objInvoke != aVar) {
                objInvoke = nVar;
            }
            if (objInvoke == aVar) {
                return aVar;
            }
            vVar = vVar2;
            vVar.releaseIntercepted();
            return nVar;
        } catch (Throwable th3) {
            th = th3;
            vVar = vVar2;
            vVar.releaseIntercepted();
            throw th;
        }
    }

    @Override // p۰۷۹x.H
    public int l(KeyEvent keyEvent) {
        int i3 = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
            long jD = k.d(keyEvent.getKeyCode());
            if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۴i)) {
                i3 = 35;
            } else if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۵j)) {
                i3 = 36;
            } else if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۶k)) {
                i3 = 38;
            } else if (p۰۳۶k0.a.a(jD, V.f۱۱۸۶۷l)) {
                i3 = 37;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long jD2 = k.d(keyEvent.getKeyCode());
            if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۴i)) {
                i3 = 4;
            } else if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۵j)) {
                i3 = 3;
            } else if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۶k)) {
                i3 = 6;
            } else if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۷l)) {
                i3 = 5;
            } else if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۵۸c)) {
                i3 = 20;
            } else if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۵t)) {
                i3 = 23;
            } else if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۷۴s)) {
                i3 = 22;
            } else if (p۰۳۶k0.a.a(jD2, V.f۱۱۸۶۳h)) {
                i3 = 43;
            }
        } else if (keyEvent.isShiftPressed()) {
            long jD3 = k.d(keyEvent.getKeyCode());
            if (p۰۳۶k0.a.a(jD3, V.f۱۱۸۷۰o)) {
                i3 = 41;
            } else if (p۰۳۶k0.a.a(jD3, V.f۱۱۸۷۱p)) {
                i3 = 42;
            }
        } else if (keyEvent.isAltPressed()) {
            long jD4 = k.d(keyEvent.getKeyCode());
            if (p۰۳۶k0.a.a(jD4, V.f۱۱۸۷۴s)) {
                i3 = 24;
            } else if (p۰۳۶k0.a.a(jD4, V.f۱۱۸۷۵t)) {
                i3 = 25;
            }
        }
        return i3 == 0 ? ((H) this.f۹۱۷۰h).l(keyEvent) : i3;
    }

    public s m(s sVar, p۰۴۳m0.v vVar) {
        Object obj;
        boolean z3;
        long j3;
        long j4;
        int i3;
        List list = (List) sVar.f۱۲۳۰۵i;
        l lVar = new l(list.size());
        int size = list.size();
        int i4 = 0;
        while (i4 < size) {
            t tVar = (t) list.get(i4);
            long j5 = tVar.f۹۲۶۷a;
            l lVar2 = (l) this.f۹۱۷۰h;
            int iB = p۰۳۵k.a.b(lVar2.f۸۵۸۷i, lVar2.f۸۵۸۹k, j5);
            Object obj2 = m.f۸۵۹۰a;
            if (iB < 0 || (obj = lVar2.f۸۵۸۸j[iB]) == obj2) {
                obj = null;
            }
            p۰۴۳m0.s sVar2 = (p۰۴۳m0.s) obj;
            if (sVar2 == null) {
                j3 = tVar.f۹۲۶۸b;
                j4 = tVar.f۹۲۷۰d;
                z3 = false;
            } else {
                long jF = ((C۰۸۴۵t) vVar).F(sVar2.f۹۲۶۵b);
                long j6 = sVar2.f۹۲۶۴a;
                z3 = sVar2.f۹۲۶۶c;
                j3 = j6;
                j4 = jF;
            }
            long j7 = tVar.f۹۲۷۷k;
            ArrayList arrayList = (ArrayList) tVar.f۹۲۷۵i;
            long j8 = tVar.f۹۲۶۷a;
            lVar.b(j8, new r(j8, tVar.f۹۲۶۸b, tVar.f۹۲۷۰d, tVar.f۹۲۷۱e, tVar.f۹۲۷۲f, j3, j4, z3, tVar.f۹۲۷۳g, arrayList, tVar.f۹۲۷۶j, j7));
            long j9 = tVar.f۹۲۶۷a;
            boolean z4 = tVar.f۹۲۷۱e;
            if (z4) {
                i3 = i4;
                lVar2.b(j9, new p۰۴۳m0.s(tVar.f۹۲۶۸b, tVar.f۹۲۶۹c, z4));
            } else {
                i3 = i4;
                int iB2 = p۰۳۵k.a.b(lVar2.f۸۵۸۷i, lVar2.f۸۵۸۹k, j9);
                if (iB2 >= 0) {
                    Object[] objArr = lVar2.f۸۵۸۸j;
                    if (objArr[iB2] != obj2) {
                        objArr[iB2] = obj2;
                        lVar2.f۸۵۸۶h = true;
                    }
                }
            }
            i4 = i3 + 1;
        }
        return new s(lVar, 19, sVar);
    }

    public q0(float f3, float f4, r rVar) {
        InterfaceC۰۶۲۹s x3;
        if (rVar != null) {
            x3 = new X0(f3, f4, rVar);
        } else {
            X x4 = new X();
            x4.f۲۳۱h = new B(f3, f4, 0.01f);
            x3 = x4;
        }
        this.f۹۱۷۰h = new e(x3);
    }

    public /* synthetic */ q0(Object obj) {
        this.f۹۱۷۰h = obj;
    }
}
