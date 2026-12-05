package p۰۶۶t1;

import Y0.d;
import p۰۳۸l.C۰۶۰۷l;
import p۰۳۸l.E;
import p۰۳۸l.F;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import s1.h;
import s1.u;

/* JADX INFO: loaded from: classes.dex */
public final class v extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۵۱۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i f۱۱۵۱۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f۱۱۵۱۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f۱۱۵۱۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(i iVar, c cVar, c cVar2, int i3) {
        super(1);
        this.f۱۱۵۱۱i = i3;
        this.f۱۱۵۱۲j = iVar;
        this.f۱۱۵۱۳k = cVar;
        this.f۱۱۵۱۴l = cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0141 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[LOOP:0: B:7:0x0035->B:80:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:1: B:24:0x0075->B:85:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[LOOP:2: B:43:0x00ce->B:90:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[LOOP:3: B:60:0x010e->B:95:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Object objI;
        E e3;
        E e4;
        Object objI2;
        F f3;
        F f4;
        c cVar = this.f۱۱۵۱۴l;
        c cVar2 = this.f۱۱۵۱۳k;
        Object obj2 = null;
        i iVar = this.f۱۱۵۱۲j;
        C۰۶۰۷l r7 = (C۰۶۰۷l) obj;
        switch (this.f۱۱۵۱۱i) {
            case 0:
                u uVar = ((h) r7.c()).f۱۰۷۸۶i;
                j.d(uVar, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                h hVar = (h) uVar;
                if (((Boolean) iVar.f۱۱۴۶۴c.getValue()).booleanValue()) {
                    int i3 = u.f۱۰۸۴۲p;
                    for (u uVar2 : d.C(hVar)) {
                        if (uVar2 instanceof h) {
                            c cVar3 = ((h) uVar2).f۱۱۴۶۲t;
                            e4 = cVar3 != null ? (E) cVar3.i(r7) : null;
                            if (e4 != null) {
                                obj2 = e4;
                                if (obj2 != null) {
                                    return obj2;
                                }
                                objI = cVar2.i(r7);
                            }
                        } else if (uVar2 instanceof f) {
                            ((f) uVar2).getClass();
                        }
                        if (e4 != null) {
                            obj2 = e4;
                            if (obj2 != null) {
                                return obj2;
                            }
                            objI = cVar2.i(r7);
                        }
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                    objI = cVar2.i(r7);
                } else {
                    int i4 = u.f۱۰۸۴۲p;
                    for (u uVar3 : d.C(hVar)) {
                        if (uVar3 instanceof h) {
                            c cVar4 = ((h) uVar3).f۱۱۴۶۰r;
                            e3 = cVar4 != null ? (E) cVar4.i(r7) : null;
                            if (e3 != null) {
                                obj2 = e3;
                                if (obj2 != null) {
                                    return obj2;
                                }
                                objI = cVar.i(r7);
                            }
                        } else if (uVar3 instanceof f) {
                            ((f) uVar3).getClass();
                        }
                        if (e3 != null) {
                            obj2 = e3;
                            if (obj2 != null) {
                                return obj2;
                            }
                            objI = cVar.i(r7);
                        }
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                    objI = cVar.i(r7);
                }
                return (E) objI;
            default:
                u uVar4 = ((h) r7.b()).f۱۰۷۸۶i;
                j.d(uVar4, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                h hVar2 = (h) uVar4;
                if (((Boolean) iVar.f۱۱۴۶۴c.getValue()).booleanValue()) {
                    int i5 = u.f۱۰۸۴۲p;
                    for (u uVar5 : d.C(hVar2)) {
                        if (uVar5 instanceof h) {
                            c cVar5 = ((h) uVar5).f۱۱۴۶۳u;
                            f4 = cVar5 != null ? (F) cVar5.i(r7) : null;
                            if (f4 != null) {
                                obj2 = f4;
                                if (obj2 != null) {
                                    return obj2;
                                }
                                objI2 = cVar2.i(r7);
                            }
                        } else if (uVar5 instanceof f) {
                            ((f) uVar5).getClass();
                        }
                        if (f4 != null) {
                            obj2 = f4;
                            if (obj2 != null) {
                                return obj2;
                            }
                            objI2 = cVar2.i(r7);
                        }
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                    objI2 = cVar2.i(r7);
                } else {
                    int i6 = u.f۱۰۸۴۲p;
                    for (u uVar6 : d.C(hVar2)) {
                        if (uVar6 instanceof h) {
                            c cVar6 = ((h) uVar6).f۱۱۴۶۱s;
                            f3 = cVar6 != null ? (F) cVar6.i(r7) : null;
                            if (f3 != null) {
                                obj2 = f3;
                                if (obj2 != null) {
                                    return obj2;
                                }
                                objI2 = cVar.i(r7);
                            }
                        } else if (uVar6 instanceof f) {
                            ((f) uVar6).getClass();
                        }
                        if (f3 != null) {
                            obj2 = f3;
                            if (obj2 != null) {
                                return obj2;
                            }
                            objI2 = cVar.i(r7);
                        }
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                    objI2 = cVar.i(r7);
                }
                return (F) objI2;
        }
    }
}
