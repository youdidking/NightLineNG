package p۰۶۵t0;

import B0.G;
import H.X;
import N0.k;
import R.o;
import T.p;
import Y1.c;
import Z.b;
import Z.d;
import Z.e;
import Z.f;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.F;
import p۰۰۱a0.H;
import p۰۰۱a0.I;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۳۱j.AbstractC۰۵۹۴i;
import p۰۵۶q0.V;
import p۰۵۶q0.r;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.E;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.b0;
import p۰۶۹u0.a;
import p۰۸۸z0.g;
import p۰۸۸z0.i;
import p۰۸۸z0.j;
import p۰۸۸z0.n;
import p۰۸۸z0.q;
import p۰۸۸z0.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class M implements S0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f۱۱۰۹۷b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class[] f۱۱۰۹۸c = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f۱۱۰۹۹d = new d(0.0f, 0.0f, 10.0f, 10.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f۱۱۱۰۰e = 0;

    public static final String A(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final String B(int i3) {
        if (g.a(i3, 0)) {
            return "android.widget.Button";
        }
        if (g.a(i3, 1)) {
            return "android.widget.CheckBox";
        }
        if (g.a(i3, 3)) {
            return "android.widget.RadioButton";
        }
        if (g.a(i3, 5)) {
            return "android.widget.ImageView";
        }
        if (g.a(i3, 6)) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static void C(View view) {
        Field declaredField;
        try {
            if (!V0.f۱۱۱۶۲z) {
                V0.f۱۱۱۶۲z = true;
                if (Build.VERSION.SDK_INT < 28) {
                    V0.f۱۱۱۶۰x = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    declaredField = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    V0.f۱۱۱۶۰x = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    declaredField = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                V0.f۱۱۱۶۱y = declaredField;
                Method method = V0.f۱۱۱۶۰x;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = V0.f۱۱۱۶۱y;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = V0.f۱۱۱۶۱y;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = V0.f۱۱۱۶۰x;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            V0.f۱۱۱۵۸A = true;
        }
    }

    public static final boolean l(n nVar) {
        return !nVar.i().f۱۲۳۸۹h.containsKey(q.f۱۲۴۳۰i);
    }

    public static final boolean m(n nVar) {
        return nVar.f۱۲۳۹۶c.f۱۰۴۹۷y == k.f۴۶۰۸i;
    }

    public static final boolean n(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (oVar.d() != X.f۲۷۲۳j && oVar.d() != X.f۲۷۲۶m && oVar.d() != X.f۲۷۲۴k) {
                return false;
            }
            Object value = oVar.getValue();
            if (value == null) {
                return true;
            }
            return n(value);
        }
        if ((obj instanceof c) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = f۱۱۰۹۸c;
        for (int i3 = 0; i3 < 7; i3++) {
            if (clsArr[i3].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final float o(float[] fArr, int i3, float[] fArr2, int i4) {
        int i5 = i3 * 4;
        return (fArr[i5 + 3] * fArr2[12 + i4]) + (fArr[i5 + 2] * fArr2[8 + i4]) + (fArr[i5 + 1] * fArr2[4 + i4]) + (fArr[i5] * fArr2[i4]);
    }

    public static final p۰۳۱j.q p(p۰۸۸z0.o oVar) {
        n nVarA = oVar.a();
        p۰۳۱j.q qVar = AbstractC۰۵۹۴i.f۸۵۸۳a;
        p۰۳۱j.q qVar2 = new p۰۳۱j.q();
        E e3 = nVarA.f۱۲۳۹۶c;
        if (e3.E() && e3.D()) {
            d dVarE = nVarA.e();
            q(new Region(Math.round(dVarE.f۶۷۹۶a), Math.round(dVarE.f۶۷۹۷b), Math.round(dVarE.f۶۷۹۸c), Math.round(dVarE.f۶۷۹۹d)), nVarA, qVar2, nVarA, new Region());
        }
        return qVar2;
    }

    public static final void q(Region region, n nVar, p۰۳۱j.q qVar, n nVar2, Region region2) {
        E e3;
        InterfaceC۰۷۷۸m r8;
        boolean zE = nVar2.f۱۲۳۹۶c.E();
        E e4 = nVar2.f۱۲۳۹۶c;
        boolean z3 = (zE && e4.D()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i3 = nVar.f۱۲۴۰۰g;
        int i4 = nVar2.f۱۲۴۰۰g;
        if (!zIsEmpty || i4 == i3) {
            if (!z3 || nVar2.f۱۲۳۹۸e) {
                j jVar = nVar2.f۱۲۳۹۷d;
                boolean z4 = jVar.f۱۲۳۹۰i;
                InterfaceC۰۷۷۸m r12 = nVar2.f۱۲۳۹۴a;
                if (z4 && (r8 = a.g(e4)) != null) {
                    r12 = r8;
                }
                p pVar = ((p) r12).f۶۴۷۰h;
                Object obj = jVar.f۱۲۳۸۹h.get(i.f۱۲۳۶۴b);
                if (obj == null) {
                    obj = null;
                }
                boolean z5 = obj != null;
                boolean z6 = pVar.f۶۴۷۰h.f۶۴۸۲t;
                d dVar = d.f۶۷۹۵e;
                if (z6) {
                    if (z5) {
                        b0 b0VarR = AbstractC۰۷۷۲g.r(pVar, 8);
                        if (b0VarR.Q0().f۶۴۸۲t) {
                            r rVarG = V.g(b0VarR);
                            b bVar = b0VarR.f۱۰۶۴۷G;
                            if (bVar == null) {
                                bVar = new b();
                                bVar.f۶۷۹۰a = 0.0f;
                                bVar.f۶۷۹۱b = 0.0f;
                                bVar.f۶۷۹۲c = 0.0f;
                                bVar.f۶۷۹۳d = 0.0f;
                                b0VarR.f۱۰۶۴۷G = bVar;
                            }
                            long jG0 = b0VarR.G0(b0VarR.P0());
                            bVar.f۶۷۹۰a = -f.d(jG0);
                            bVar.f۶۷۹۱b = -f.b(jG0);
                            bVar.f۶۷۹۲c = f.d(jG0) + b0VarR.c0();
                            bVar.f۶۷۹۳d = f.b(jG0) + ((int) (b0VarR.f۱۰۰۴۶j & 4294967295L));
                            while (true) {
                                if (b0VarR == rVarG) {
                                    dVar = new d(bVar.f۶۷۹۰a, bVar.f۶۷۹۱b, bVar.f۶۷۹۲c, bVar.f۶۷۹۳d);
                                    break;
                                }
                                b0VarR.f1(bVar, false, true);
                                if (bVar.b()) {
                                    break;
                                }
                                b0VarR = b0VarR.f۱۰۶۵۷v;
                                p۰۴۵m2.j.c(b0VarR);
                            }
                        }
                    } else {
                        b0 b0VarR2 = AbstractC۰۷۷۲g.r(pVar, 8);
                        dVar = V.g(b0VarR2).Y(b0VarR2, true);
                    }
                }
                int iRound = Math.round(dVar.f۶۷۹۶a);
                int iRound2 = Math.round(dVar.f۶۷۹۷b);
                int iRound3 = Math.round(dVar.f۶۷۹۸c);
                int iRound4 = Math.round(dVar.f۶۷۹۹d);
                region2.set(iRound, iRound2, iRound3, iRound4);
                if (i4 == i3) {
                    i4 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (nVar2.f۱۲۳۹۸e) {
                        n nVarJ = nVar2.j();
                        d dVarE = (nVarJ == null || (e3 = nVarJ.f۱۲۳۹۶c) == null || !e3.E()) ? f۱۱۰۹۹d : nVarJ.e();
                        qVar.i(i4, new O0(nVar2, new Rect(Math.round(dVarE.f۶۷۹۶a), Math.round(dVarE.f۶۷۹۷b), Math.round(dVarE.f۶۷۹۸c), Math.round(dVarE.f۶۷۹۹d))));
                        return;
                    } else {
                        if (i4 == -1) {
                            qVar.i(i4, new O0(nVar2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                qVar.i(i4, new O0(nVar2, region2.getBounds()));
                List listH = n.h(nVar2, true, 4);
                for (int size = listH.size() - 1; -1 < size; size--) {
                    q(region, nVar, qVar, (n) listH.get(size), region2);
                }
                if (u(nVar2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final G r(j jVar) {
        p۰۴۱l2.c cVar;
        ArrayList arrayList = new ArrayList();
        t tVar = i.f۱۲۳۶۳a;
        p۰۸۸z0.a aVar = (p۰۸۸z0.a) p۰۶۸u.k.e(jVar, i.f۱۲۳۶۳a);
        if (aVar == null || (cVar = (p۰۴۱l2.c) aVar.f۱۲۳۴۸b) == null || !((Boolean) cVar.i(arrayList)).booleanValue()) {
            return null;
        }
        return (G) arrayList.get(0);
    }

    public static final boolean s(float[] fArr, float[] fArr2) {
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[6];
        float f10 = fArr[7];
        float f11 = fArr[8];
        float f12 = fArr[9];
        float f13 = fArr[10];
        float f14 = fArr[11];
        float f15 = fArr[12];
        float f16 = fArr[13];
        float f17 = fArr[14];
        float f18 = fArr[15];
        float f19 = (f3 * f8) - (f4 * f7);
        float f20 = (f3 * f9) - (f5 * f7);
        float f21 = (f3 * f10) - (f6 * f7);
        float f22 = (f4 * f9) - (f5 * f8);
        float f23 = (f4 * f10) - (f6 * f8);
        float f24 = (f5 * f10) - (f6 * f9);
        float f25 = (f11 * f16) - (f12 * f15);
        float f26 = (f11 * f17) - (f13 * f15);
        float f27 = (f11 * f18) - (f14 * f15);
        float f28 = (f12 * f17) - (f13 * f16);
        float f29 = (f12 * f18) - (f14 * f16);
        float f30 = (f13 * f18) - (f14 * f17);
        float f31 = (f24 * f25) + (((f22 * f27) + ((f21 * f28) + ((f19 * f30) - (f20 * f29)))) - (f23 * f26));
        if (f31 == 0.0f) {
            return false;
        }
        float f32 = 1.0f / f31;
        fArr2[0] = ((f10 * f28) + ((f8 * f30) - (f9 * f29))) * f32;
        fArr2[1] = (((f5 * f29) + ((-f4) * f30)) - (f6 * f28)) * f32;
        fArr2[2] = ((f18 * f22) + ((f16 * f24) - (f17 * f23))) * f32;
        fArr2[3] = (((f13 * f23) + ((-f12) * f24)) - (f14 * f22)) * f32;
        float f33 = -f7;
        fArr2[4] = (((f9 * f27) + (f33 * f30)) - (f10 * f26)) * f32;
        fArr2[5] = ((f6 * f26) + ((f30 * f3) - (f5 * f27))) * f32;
        float f34 = -f15;
        fArr2[6] = (((f17 * f21) + (f34 * f24)) - (f18 * f20)) * f32;
        fArr2[7] = ((f14 * f20) + ((f24 * f11) - (f13 * f21))) * f32;
        fArr2[8] = ((f10 * f25) + ((f7 * f29) - (f8 * f27))) * f32;
        fArr2[9] = (((f27 * f4) + ((-f3) * f29)) - (f6 * f25)) * f32;
        fArr2[10] = ((f18 * f19) + ((f15 * f23) - (f16 * f21))) * f32;
        fArr2[11] = (((f21 * f12) + ((-f11) * f23)) - (f14 * f19)) * f32;
        fArr2[12] = (((f8 * f26) + (f33 * f28)) - (f9 * f25)) * f32;
        fArr2[13] = ((f5 * f25) + ((f3 * f28) - (f4 * f26))) * f32;
        fArr2[14] = (((f16 * f20) + (f34 * f22)) - (f17 * f19)) * f32;
        fArr2[15] = ((f13 * f19) + ((f11 * f22) - (f12 * f20))) * f32;
        return true;
    }

    public static final boolean t(E e3, E e4) {
        E eS = e4.s();
        if (eS == null) {
            return false;
        }
        return eS.equals(e3) || t(e3, eS);
    }

    public static final boolean u(n nVar) {
        j jVar = nVar.f۱۲۳۹۷d;
        if (!jVar.f۱۲۳۹۰i) {
            Set setKeySet = jVar.f۱۲۳۸۹h.keySet();
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (((t) it.next()).f۱۲۴۵۲c) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean v(I i3, float f3, float f4, J j3, J j4) {
        long j5;
        float f5;
        if (!(i3 instanceof p۰۰۱a0.G)) {
            if (!(i3 instanceof H)) {
                if (i3 instanceof F) {
                    return w(((F) i3).f۶۸۹۳a, f3, f4, j3, j4);
                }
                throw new B1.c();
            }
            e eVar = ((H) i3).f۶۸۹۵a;
            if (f3 < eVar.f۶۸۰۰a) {
                return false;
            }
            float f6 = eVar.f۶۸۰۲c;
            if (f3 >= f6) {
                return false;
            }
            float f7 = eVar.f۶۸۰۱b;
            if (f4 < f7) {
                return false;
            }
            float f8 = eVar.f۶۸۰۳d;
            if (f4 >= f8) {
                return false;
            }
            long j6 = eVar.f۶۸۰۴e;
            float fB = Z.a.b(j6);
            long j7 = eVar.f۶۸۰۵f;
            if (Z.a.b(j7) + fB <= eVar.b()) {
                long j8 = eVar.f۶۸۰۷h;
                float fB2 = Z.a.b(j8);
                long j9 = eVar.f۶۸۰۶g;
                if (Z.a.b(j9) + fB2 <= eVar.b()) {
                    if (Z.a.c(j8) + Z.a.c(j6) <= eVar.a()) {
                        if (Z.a.c(j9) + Z.a.c(j7) <= eVar.a()) {
                            float fB3 = Z.a.b(j6);
                            float f9 = eVar.f۶۸۰۰a;
                            float f10 = fB3 + f9;
                            float fC = Z.a.c(j6) + f7;
                            float fB4 = f6 - Z.a.b(j7);
                            float fC2 = Z.a.c(j7) + f7;
                            float fB5 = f6 - Z.a.b(j9);
                            float fC3 = f8 - Z.a.c(j9);
                            float fC4 = f8 - Z.a.c(j8);
                            float fB6 = f9 + Z.a.b(j8);
                            if (f3 < f10 && f4 < fC) {
                                j5 = eVar.f۶۸۰۴e;
                                fB6 = f10;
                                f5 = fC;
                            } else if (f3 < fB6 && f4 > fC4) {
                                j5 = eVar.f۶۸۰۷h;
                                f5 = fC4;
                            } else if (f3 > fB4 && f4 < fC2) {
                                j5 = eVar.f۶۸۰۵f;
                                fB6 = fB4;
                                f5 = fC2;
                            } else if (f3 > fB5 && f4 > fC3) {
                                j5 = eVar.f۶۸۰۶g;
                                fB6 = fB5;
                                f5 = fC3;
                            }
                            return x(f3, f4, j5, fB6, f5);
                        }
                    }
                }
            }
            J jH = j4 == null ? K.h() : j4;
            J.b(jH, eVar);
            return w(jH, f3, f4, j3, j4);
        }
        d dVar = ((p۰۰۱a0.G) i3).f۶۸۹۴a;
        if (dVar.f۶۷۹۶a > f3 || f3 >= dVar.f۶۷۹۸c || dVar.f۶۷۹۷b > f4 || f4 >= dVar.f۶۷۹۹d) {
            return false;
        }
        return true;
    }

    public static final boolean w(J j3, float f3, float f4, J j4, J j5) {
        d dVar = new d(f3 - 0.005f, f4 - 0.005f, f3 + 0.005f, f4 + 0.005f);
        if (j4 == null) {
            j4 = K.h();
        }
        J.a(j4, dVar);
        if (j5 == null) {
            j5 = K.h();
        }
        C۰۴۵۳j r8 = (C۰۴۵۳j) j5;
        r8.e(j3, j4, 1);
        boolean zIsEmpty = r8.f۶۹۶۳a.isEmpty();
        r8.f();
        ((C۰۴۵۳j) j4).f();
        return !zIsEmpty;
    }

    public static final boolean x(float f3, float f4, long j3, float f5, float f6) {
        float f7 = f3 - f5;
        float f8 = f4 - f6;
        float fB = Z.a.b(j3);
        float fC = Z.a.c(j3);
        return ((f8 * f8) / (fC * fC)) + ((f7 * f7) / (fB * fB)) <= 1.0f;
    }

    public static final void y(float[] fArr, float[] fArr2) {
        float fO = o(fArr2, 0, fArr, 0);
        float fO2 = o(fArr2, 0, fArr, 1);
        float fO3 = o(fArr2, 0, fArr, 2);
        float fO4 = o(fArr2, 0, fArr, 3);
        float fO5 = o(fArr2, 1, fArr, 0);
        float fO6 = o(fArr2, 1, fArr, 1);
        float fO7 = o(fArr2, 1, fArr, 2);
        float fO8 = o(fArr2, 1, fArr, 3);
        float fO9 = o(fArr2, 2, fArr, 0);
        float fO10 = o(fArr2, 2, fArr, 1);
        float fO11 = o(fArr2, 2, fArr, 2);
        float fO12 = o(fArr2, 2, fArr, 3);
        float fO13 = o(fArr2, 3, fArr, 0);
        float fO14 = o(fArr2, 3, fArr, 1);
        float fO15 = o(fArr2, 3, fArr, 2);
        float fO16 = o(fArr2, 3, fArr, 3);
        fArr[0] = fO;
        fArr[1] = fO2;
        fArr[2] = fO3;
        fArr[3] = fO4;
        fArr[4] = fO5;
        fArr[5] = fO6;
        fArr[6] = fO7;
        fArr[7] = fO8;
        fArr[8] = fO9;
        fArr[9] = fO10;
        fArr[10] = fO11;
        fArr[11] = fO12;
        fArr[12] = fO13;
        fArr[13] = fO14;
        fArr[14] = fO15;
        fArr[15] = fO16;
    }

    public static final void z(C۰۸۱۱b0 r3, int i3) {
        Object next;
        Iterator<T> it = r3.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((E) ((Map.Entry) next).getKey()).f۱۰۴۸۱i != i3);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            p۰۳۸l.H.h(entry.getValue());
        }
    }
}
