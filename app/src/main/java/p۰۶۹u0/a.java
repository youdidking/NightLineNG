package p۰۶۹u0;

import I1.C۰۲۷۴h0;
import J.d;
import T.p;
import Z.c;
import Z1.o;
import Z1.w;
import android.os.Build;
import android.view.View;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import p۰۴۵m2.j;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.E;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.o0;
import p۰۶۷t2.h;
import p۰۷۱u2.g;
import p۰۷۶w0.e;
import p۰۸۱x1.f;
import p۰۸۸z0.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final n a(E e3, boolean z3) {
        p pVar = (p) e3.C.f۲۸۵۶f;
        InterfaceC۰۷۷۸m r3 = null;
        if ((pVar.f۶۴۷۳k & 8) != 0) {
            loop0: while (pVar != null) {
                if ((pVar.f۶۴۷۲j & 8) == 0) {
                    if ((pVar.f۶۴۷۳k & 8) != 0) {
                        break;
                        break;
                    }
                    pVar = pVar.f۶۴۷۵m;
                } else {
                    p pVarF = pVar;
                    d dVar = null;
                    while (pVarF != null) {
                        if (pVarF instanceof o0) {
                            r3 = pVarF;
                            break loop0;
                        }
                        if ((pVarF.f۶۴۷۲j & 8) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                            int i3 = 0;
                            for (p pVar2 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
                                if ((pVar2.f۶۴۷۲j & 8) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        pVarF = pVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new d(new p[16]);
                                        }
                                        if (pVarF != null) {
                                            dVar.b(pVarF);
                                            pVarF = null;
                                        }
                                        dVar.b(pVar2);
                                    }
                                }
                            }
                            if (i3 == 1) {
                            }
                        }
                        pVarF = AbstractC۰۷۷۲g.f(dVar);
                    }
                    if ((pVar.f۶۴۷۳k & 8) != 0) {
                        break;
                    }
                    pVar = pVar.f۶۴۷۵m;
                }
            }
        }
        j.c(r3);
        p pVar3 = ((p) ((o0) r3)).f۶۴۷۰h;
        p۰۸۸z0.j jVarO = e3.o();
        j.c(jVarO);
        return new n(pVar3, z3, e3, jVarO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [Z1.w] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean b(ArrayList arrayList) {
        ?? arrayList2;
        Object objE0;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            arrayList2 = w.f۶۸۷۷h;
        } else {
            arrayList2 = new ArrayList();
            Object obj = arrayList.get(0);
            int iR = o.R(arrayList);
            int i3 = 0;
            while (i3 < iR) {
                i3++;
                Object obj2 = arrayList.get(i3);
                n nVar = (n) obj2;
                n nVar2 = (n) obj;
                arrayList2.add(new c(X.d.g(Math.abs(c.d(nVar2.e().b()) - c.d(nVar.e().b())), Math.abs(c.e(nVar2.e().b()) - c.e(nVar.e().b())))));
                obj = obj2;
            }
        }
        if (arrayList2.size() == 1) {
            objE0 = Z1.n.e0(arrayList2);
        } else if (!arrayList2.isEmpty()) {
            objE0 = Z1.n.e0(arrayList2);
            int iR2 = o.R(arrayList2);
            if (1 <= iR2) {
                int i4 = 1;
                while (true) {
                    objE0 = new c(c.h(((c) objE0).f۶۷۹۴a, ((c) arrayList2.get(i4)).f۶۷۹۴a));
                    if (i4 == iR2) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        long j3 = ((c) objE0).f۶۷۹۴a;
        return c.e(j3) < c.d(j3);
    }

    public static final boolean c(Z.d dVar, float f3, float f4) {
        return f3 <= dVar.f۶۷۹۸c && dVar.f۶۷۹۶a <= f3 && f4 <= dVar.f۶۷۹۹d && dVar.f۶۷۹۷b <= f4;
    }

    public static boolean d(String str, String str2) {
        j.f(str, "current");
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < str.length()) {
                char cCharAt = str.charAt(i3);
                int i6 = i5 + 1;
                if (i5 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i4++;
                    } else if (cCharAt != ')' || (i4 = i4 - 1) != 0 || i5 == str.length() - 1) {
                    }
                    i3++;
                    i5 = i6;
                }
            }
            if (i4 == 0) {
                String strSubstring = str.substring(1, str.length() - 1);
                j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return j.a(g.d0(strSubstring).toString(), str2);
            }
        }
        return false;
    }

    public static final f e(View view) {
        j.f(view, "<this>");
        return (f) h.m(h.o(h.n(view, p۰۸۱x1.g.f۱۲۱۵۰j), p۰۸۱x1.g.f۱۲۱۵۱k));
    }

    public static C۰۲۷۴h0 f(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new C۰۲۷۴h0(e.a(view));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    public static final o0 g(E e3) {
        p pVar = (p) e3.C.f۲۸۵۶f;
        Object obj = null;
        if ((pVar.f۶۴۷۳k & 8) != 0) {
            loop0: while (pVar != null) {
                if ((pVar.f۶۴۷۲j & 8) == 0) {
                    if ((pVar.f۶۴۷۳k & 8) != 0) {
                        break;
                        break;
                    }
                    pVar = pVar.f۶۴۷۵m;
                } else {
                    p pVarF = pVar;
                    d dVar = null;
                    while (pVarF != null) {
                        if (pVarF instanceof o0) {
                            if (((o0) pVarF).Z()) {
                                obj = pVarF;
                                break loop0;
                            }
                        } else if ((pVarF.f۶۴۷۲j & 8) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                            int i3 = 0;
                            for (p pVar2 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
                                if ((pVar2.f۶۴۷۲j & 8) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        pVarF = pVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new d(new p[16]);
                                        }
                                        if (pVarF != null) {
                                            dVar.b(pVarF);
                                            pVarF = null;
                                        }
                                        dVar.b(pVar2);
                                    }
                                }
                            }
                            if (i3 == 1) {
                            }
                        }
                        pVarF = AbstractC۰۷۷۲g.f(dVar);
                    }
                    if ((pVar.f۶۴۷۳k & 8) != 0) {
                        break;
                    }
                    pVar = pVar.f۶۴۷۵m;
                }
            }
        }
        return (o0) obj;
    }

    public static final void h(View view, f fVar) {
        j.f(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, fVar);
    }
}
