package Z1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class I extends p۰۱۵e2.h implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۶۸۴۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Iterator f۶۸۵۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۸۵۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۶۸۵۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f۶۸۵۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۵۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۵۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Iterator f۶۸۵۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f۶۸۵۷q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f۶۸۵۸r = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(int i3, int i4, Iterator it, c2.d dVar) {
        super(dVar);
        this.f۶۸۵۴n = i3;
        this.f۶۸۵۵o = i4;
        this.f۶۸۵۶p = it;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        I i3 = new I(this.f۶۸۵۴n, this.f۶۸۵۵o, this.f۶۸۵۶p, dVar);
        i3.f۶۸۵۳m = obj;
        return i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I) create((p۰۶۷t2.g) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    /* JADX WARN: Code duplicated, block: B:57:0x0113  */
    /* JADX WARN: Code duplicated, block: B:61:0x0126  */
    /* JADX WARN: Code duplicated, block: B:62:0x0128  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:71:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x014d  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0164  */
    /* JADX WARN: Code duplicated, block: B:78:0x016c  */
    /* JADX WARN: Code duplicated, block: B:83:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0087 A[SYNTHETIC] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i3;
        G g3;
        p۰۶۷t2.g gVar;
        Iterator it;
        ArrayList arrayList;
        p۰۶۷t2.g gVar2;
        int i4;
        Iterator it2;
        Object next;
        G g4;
        p۰۶۷t2.g gVar3;
        Object next2;
        int iB;
        int i5;
        Object[] objArr;
        Object arrayList2;
        int i6;
        Object[] array;
        Object arrayList3;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i7 = this.f۶۸۵۲l;
        boolean z3 = this.f۶۸۵۸r;
        boolean z4 = this.f۶۸۵۷q;
        int i8 = this.f۶۸۵۵o;
        int i9 = this.f۶۸۵۴n;
        if (i7 == 0) {
            Y0.d.T(obj);
            p۰۶۷t2.g gVar4 = (p۰۶۷t2.g) this.f۶۸۵۳m;
            int i10 = i9 <= 1024 ? i9 : 1024;
            i3 = i8 - i9;
            Iterator it3 = this.f۶۸۵۶p;
            if (i3 >= 0) {
                arrayList = new ArrayList(i10);
                gVar2 = gVar4;
                i4 = 0;
                it2 = it3;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i4 > 0) {
                        i4--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i9) {
                            this.f۶۸۵۳m = gVar2;
                            this.f۶۸۴۹i = arrayList;
                            this.f۶۸۵۰j = it2;
                            this.f۶۸۵۱k = i3;
                            this.f۶۸۵۲l = 1;
                            gVar2.c(this, arrayList);
                            p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
                            return aVar;
                        }
                    }
                }
                if (true ^ arrayList.isEmpty()) {
                    this.f۶۸۵۳m = null;
                    this.f۶۸۴۹i = null;
                    this.f۶۸۵۰j = null;
                    this.f۶۸۵۲l = 2;
                    gVar2.c(this, arrayList);
                    p۰۱۱d2.a aVar3 = p۰۱۱d2.a.f۸۰۵۰h;
                    return aVar;
                }
            } else {
                g3 = new G(0, new Object[i10]);
                gVar = gVar4;
                it = it3;
                while (it.hasNext()) {
                    next2 = it.next();
                    iB = g3.b();
                    i5 = g3.f۶۸۴۶i;
                    if (iB != i5) {
                        throw new IllegalStateException("ring buffer is full");
                    }
                    int i11 = g3.f۶۸۴۷j;
                    int i12 = g3.f۶۸۴۸k;
                    objArr = g3.f۶۸۴۵h;
                    objArr[(i11 + i12) % i5] = next2;
                    g3.f۶۸۴۸k = i12 + 1;
                    if (g3.b() != i5) {
                        if (g3.f۶۸۴۸k < i9) {
                            if (z4) {
                                arrayList2 = g3;
                            } else {
                                arrayList2 = new ArrayList(g3);
                            }
                            this.f۶۸۵۳m = gVar;
                            this.f۶۸۴۹i = g3;
                            this.f۶۸۵۰j = it;
                            this.f۶۸۵۲l = 3;
                            gVar.c(this, arrayList2);
                            p۰۱۱d2.a aVar4 = p۰۱۱d2.a.f۸۰۵۰h;
                            return aVar;
                        }
                        i6 = i5 + (i5 >> 1) + 1;
                        if (i6 > i9) {
                            i6 = i9;
                        }
                        if (g3.f۶۸۴۷j == 0) {
                            array = Arrays.copyOf(objArr, i6);
                            p۰۴۵m2.j.e(array, "copyOf(...)");
                        } else {
                            array = g3.toArray(new Object[i6]);
                        }
                        g3 = new G(g3.f۶۸۴۸k, array);
                    }
                }
                if (z3) {
                    g4 = g3;
                    gVar3 = gVar;
                    if (g4.f۶۸۴۸k > i8) {
                        if (z4) {
                            arrayList3 = g4;
                        } else {
                            arrayList3 = new ArrayList(g4);
                        }
                        this.f۶۸۵۳m = gVar3;
                        this.f۶۸۴۹i = g4;
                        this.f۶۸۵۰j = null;
                        this.f۶۸۵۲l = 4;
                        gVar3.c(this, arrayList3);
                        p۰۱۱d2.a aVar5 = p۰۱۱d2.a.f۸۰۵۰h;
                        return aVar;
                    }
                    if (true ^ g4.isEmpty()) {
                        this.f۶۸۵۳m = null;
                        this.f۶۸۴۹i = null;
                        this.f۶۸۵۰j = null;
                        this.f۶۸۵۲l = 5;
                        gVar3.c(this, g4);
                        p۰۱۱d2.a aVar6 = p۰۱۱d2.a.f۸۰۵۰h;
                        return aVar;
                    }
                }
            }
        } else if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    it = this.f۶۸۵۰j;
                    g3 = (G) this.f۶۸۴۹i;
                    gVar = (p۰۶۷t2.g) this.f۶۸۵۳m;
                    Y0.d.T(obj);
                    g3.c(i8);
                    while (it.hasNext()) {
                        next2 = it.next();
                        iB = g3.b();
                        i5 = g3.f۶۸۴۶i;
                        if (iB != i5) {
                            throw new IllegalStateException("ring buffer is full");
                        }
                        int i13 = g3.f۶۸۴۷j;
                        int i14 = g3.f۶۸۴۸k;
                        objArr = g3.f۶۸۴۵h;
                        objArr[(i13 + i14) % i5] = next2;
                        g3.f۶۸۴۸k = i14 + 1;
                        if (g3.b() != i5) {
                            if (g3.f۶۸۴۸k < i9) {
                                if (z4) {
                                    arrayList2 = g3;
                                } else {
                                    arrayList2 = new ArrayList(g3);
                                }
                                this.f۶۸۵۳m = gVar;
                                this.f۶۸۴۹i = g3;
                                this.f۶۸۵۰j = it;
                                this.f۶۸۵۲l = 3;
                                gVar.c(this, arrayList2);
                                p۰۱۱d2.a aVar7 = p۰۱۱d2.a.f۸۰۵۰h;
                                return aVar;
                            }
                            i6 = i5 + (i5 >> 1) + 1;
                            if (i6 > i9) {
                                i6 = i9;
                            }
                            if (g3.f۶۸۴۷j == 0) {
                                array = Arrays.copyOf(objArr, i6);
                                p۰۴۵m2.j.e(array, "copyOf(...)");
                            } else {
                                array = g3.toArray(new Object[i6]);
                            }
                            g3 = new G(g3.f۶۸۴۸k, array);
                        }
                    }
                    if (z3) {
                        g4 = g3;
                        gVar3 = gVar;
                    }
                } else if (i7 == 4) {
                    g4 = (G) this.f۶۸۴۹i;
                    gVar3 = (p۰۶۷t2.g) this.f۶۸۵۳m;
                    Y0.d.T(obj);
                    g4.c(i8);
                } else if (i7 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (g4.f۶۸۴۸k > i8) {
                    if (z4) {
                        arrayList3 = g4;
                    } else {
                        arrayList3 = new ArrayList(g4);
                    }
                    this.f۶۸۵۳m = gVar3;
                    this.f۶۸۴۹i = g4;
                    this.f۶۸۵۰j = null;
                    this.f۶۸۵۲l = 4;
                    gVar3.c(this, arrayList3);
                    p۰۱۱d2.a aVar8 = p۰۱۱d2.a.f۸۰۵۰h;
                    return aVar;
                }
                if (true ^ g4.isEmpty()) {
                    this.f۶۸۵۳m = null;
                    this.f۶۸۴۹i = null;
                    this.f۶۸۵۰j = null;
                    this.f۶۸۵۲l = 5;
                    gVar3.c(this, g4);
                    p۰۱۱d2.a aVar9 = p۰۱۱d2.a.f۸۰۵۰h;
                    return aVar;
                }
            }
            Y0.d.T(obj);
        } else {
            i4 = this.f۶۸۵۱k;
            it2 = this.f۶۸۵۰j;
            arrayList = (ArrayList) this.f۶۸۴۹i;
            gVar2 = (p۰۶۷t2.g) this.f۶۸۵۳m;
            Y0.d.T(obj);
            if (z4) {
                arrayList.clear();
            } else {
                arrayList = new ArrayList(i9);
            }
            i3 = i4;
            while (it2.hasNext()) {
                next = it2.next();
                if (i4 > 0) {
                    i4--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i9) {
                        this.f۶۸۵۳m = gVar2;
                        this.f۶۸۴۹i = arrayList;
                        this.f۶۸۵۰j = it2;
                        this.f۶۸۵۱k = i3;
                        this.f۶۸۵۲l = 1;
                        gVar2.c(this, arrayList);
                        p۰۱۱d2.a aVar10 = p۰۱۱d2.a.f۸۰۵۰h;
                        return aVar;
                    }
                }
            }
            if ((true ^ arrayList.isEmpty()) && (z3 || arrayList.size() == i9)) {
                this.f۶۸۵۳m = null;
                this.f۶۸۴۹i = null;
                this.f۶۸۵۰j = null;
                this.f۶۸۵۲l = 2;
                gVar2.c(this, arrayList);
                p۰۱۱d2.a aVar11 = p۰۱۱d2.a.f۸۰۵۰h;
                return aVar;
            }
        }
        return Y1.n.f۶۷۷۲a;
    }
}
