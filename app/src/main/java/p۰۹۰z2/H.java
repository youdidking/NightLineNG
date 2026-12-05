package p۰۹۰z2;

import A.k;
import A2.AbstractC۰۰۰۲c;
import A2.C۰۰۰۰a;
import A2.r;
import B.K;
import B2.x;
import D0.f;
import E.C۰۰۹۱k;
import Y1.n;
import c2.d;
import c2.i;
import c2.j;
import java.util.NoSuchElementException;
import p۰۱۱d2.a;
import p۰۲۲g1.C۰۵۷۶p;
import p۰۴۲m.q0;
import p۰۴۵m2.u;
import p۰۸۶y2.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f۱۲۴۹۸a = new x("NO_VALUE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f۱۲۴۹۹b = new x("NONE", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f۱۲۵۰۰c = new x("PENDING", 0);

    public static final G a(int i3, int i4, int i5) {
        if (i3 < 0) {
            throw new IllegalArgumentException(k.d(i3, "replay cannot be negative, but was ").toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(k.d(i4, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i3 <= 0 && i4 <= 0 && i5 != 1) {
            throw new IllegalArgumentException("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ".concat(p۰۳۸l.H.j(i5)).toString());
        }
        int i6 = i4 + i3;
        if (i6 < 0) {
            i6 = Integer.MAX_VALUE;
        }
        return new G(i3, i6, i5);
    }

    public static /* synthetic */ G b(int i3, int i4, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i3 = 0;
        }
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if ((i6 & 4) != 0) {
            i5 = 1;
        }
        return a(i3, i4, i5);
    }

    public static final V c(Object obj) {
        if (obj == null) {
            obj = AbstractC۰۰۰۲c.f۱۱۰b;
        }
        return new V(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(X x3, C۰۵۷۶p r6, Throwable th, d dVar) throws Throwable {
        C۰۹۲۱j r3;
        if (dVar instanceof C۰۹۲۱j) {
            r3 = (C۰۹۲۱j) dVar;
            int i3 = r3.f۱۲۵۵۶j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۱۲۵۵۶j = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۹۲۱j(dVar);
            }
        } else {
            r3 = new C۰۹۲۱j(dVar);
        }
        Object obj = r3.f۱۲۵۵۵i;
        a aVar = a.f۸۰۵۰h;
        int i4 = r3.f۱۲۵۵۶j;
        n nVar = n.f۶۷۷۲a;
        try {
            if (i4 == 0) {
                Y0.d.T(obj);
                r3.f۱۲۵۵۴h = th;
                r3.f۱۲۵۵۶j = 1;
                r6.f(x3, th, r3);
                if (nVar == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = r3.f۱۲۵۵۴h;
                Y0.d.T(obj);
            }
            return nVar;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                X.d.k(th2, th);
            }
            throw th2;
        }
    }

    public static final void e(Object[] objArr, long j3, Object obj) {
        objArr[((int) j3) & (objArr.length - 1)] = obj;
    }

    public static InterfaceC۰۹۱۶e f(InterfaceC۰۹۱۶e r4, int i3) {
        int i4;
        if (i3 < 0 && i3 != -2 && i3 != -1) {
            throw new IllegalArgumentException(k.d(i3, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i3 == -1) {
            i4 = 2;
            i3 = 0;
        } else {
            i4 = 1;
        }
        boolean z3 = r4 instanceof r;
        j jVar = j.f۷۹۱۸h;
        return z3 ? ((r) r4).h(jVar, i3, i4) : new A2.j(i3, i4, jVar, r4);
    }

    public static final f g(q0 q0Var, int i3) {
        p۰۸۶y2.f.f۱۲۲۵۰g.getClass();
        int i4 = e.f۱۲۲۴۹b;
        if (i3 >= i4) {
            i4 = i3;
        }
        return new f(i4 - i3, 1, j.f۷۹۱۸h, q0Var);
    }

    public static final InterfaceC۰۹۱۶e h(InterfaceC۰۹۱۶e r4) {
        if (r4 instanceof T) {
            return r4;
        }
        C۰۹۲۰i r3 = C۰۹۲۰i.f۱۲۵۵۳i;
        C۰۹۱۹h r5 = C۰۹۱۹h.f۱۲۵۵۲i;
        if (r4 instanceof C۰۹۱۵d) {
            C۰۹۱۵d r6 = (C۰۹۱۵d) r4;
            if (r6.f۱۲۵۴۴i == r3 && r6.f۱۲۵۴۵j == r5) {
                return r4;
            }
        }
        return new C۰۹۱۵d(r4);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0056, B:29:0x006b, B:31:0x0073, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [y2.f, y2.p] */
    /* JADX WARN: Type inference failed for: r8v1, types: [y2.p] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [y2.p] */
    /* JADX WARN: Type inference failed for: r8v3, types: [y2.p] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object i(p۰۹۰z2.InterfaceC۰۹۱۷f r7, p۰۸۶y2.f r8, boolean r9, c2.d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof p۰۹۰z2.C۰۹۱۸g
            if (r0 == 0) goto L13
            r0 = r10
            z2.g r0 = (p۰۹۰z2.C۰۹۱۸g) r0
            int r1 = r0.f۱۲۵۵۱m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f۱۲۵۵۱m = r1
            goto L18
        L13:
            z2.g r0 = new z2.g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f۱۲۵۵۰l
            d2.a r1 = p۰۱۱d2.a.f۸۰۵۰h
            int r2 = r0.f۱۲۵۵۱m
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.f۱۲۵۴۹k
            y2.a r7 = r0.f۱۲۵۴۸j
            y2.p r8 = r0.f۱۲۵۴۷i
            z2.f r2 = r0.f۱۲۵۴۶h
            Y0.d.T(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L56
        L35:
            r7 = move-exception
            goto L90
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.f۱۲۵۴۹k
            y2.a r7 = r0.f۱۲۵۴۸j
            y2.p r8 = r0.f۱۲۵۴۷i
            z2.f r2 = r0.f۱۲۵۴۶h
            Y0.d.T(r10)     // Catch: java.lang.Throwable -> L35
            goto L6b
        L4b:
            Y0.d.T(r10)
            boolean r10 = r7 instanceof p۰۹۰z2.X
            if (r10 != 0) goto Lab
            y2.a r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L56:
            r0.f۱۲۵۴۶h = r7     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۴۷i = r8     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۴۸j = r10     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۴۹k = r9     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۵۱m = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.a(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L67
            return r1
        L67:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L88
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۴۶h = r2     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۴۷i = r8     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۴۸j = r7     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۴۹k = r9     // Catch: java.lang.Throwable -> L35
            r0.f۱۲۵۵۱m = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.c(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L88:
            if (r9 == 0) goto L8d
            r8.b(r3)
        L8d:
            Y1.n r7 = Y1.n.f۶۷۷۲a
            return r7
        L90:
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r10 = move-exception
            if (r9 == 0) goto Laa
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9b
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9b:
            if (r3 != 0) goto La7
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La7:
            r8.b(r3)
        Laa:
            throw r10
        Lab:
            z2.X r7 = (p۰۹۰z2.X) r7
            java.lang.Throwable r7 = r7.f۱۲۵۳۴h
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۹۰z2.H.i(z2.f, y2.f, boolean, c2.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j(InterfaceC۰۹۱۶e r6, d dVar) throws Throwable {
        C۰۹۳۱u r3;
        u uVar;
        C۰۰۰۰a e3;
        C۰۰۹۱k r7;
        if (dVar instanceof C۰۹۳۱u) {
            r3 = (C۰۹۳۱u) dVar;
            int i3 = r3.f۱۲۶۰۰k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۱۲۶۰۰k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۹۳۱u(dVar);
            }
        } else {
            r3 = new C۰۹۳۱u(dVar);
        }
        Object obj = r3.f۱۲۵۹۹j;
        Object obj2 = a.f۸۰۵۰h;
        int i4 = r3.f۱۲۶۰۰k;
        Object obj3 = AbstractC۰۰۰۲c.f۱۱۰b;
        if (i4 == 0) {
            Y0.d.T(obj);
            u uVar2 = new u();
            uVar2.f۹۳۱۲h = obj3;
            C۰۰۹۱k r4 = new C۰۰۹۱k(8, uVar2);
            try {
                r3.f۱۲۵۹۷h = uVar2;
                r3.f۱۲۵۹۸i = r4;
                r3.f۱۲۶۰۰k = 1;
                if (r6.k(r4, r3) != obj2) {
                    uVar = uVar2;
                    obj2 = uVar.f۹۳۱۲h;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element");
                    }
                }
            } catch (C۰۰۰۰a e4) {
                uVar = uVar2;
                e3 = e4;
                r7 = r4;
                if (e3.f۱۰۴h != r7) {
                    throw e3;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r7 = r3.f۱۲۵۹۸i;
            uVar = r3.f۱۲۵۹۷h;
            try {
                Y0.d.T(obj);
            } catch (C۰۰۰۰a e5) {
                e3 = e5;
                if (e3.f۱۰۴h != r7) {
                    throw e3;
                }
            }
            obj2 = uVar.f۹۳۱۲h;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0069, please report this as an issue */
    public static final Object k(InterfaceC۰۹۱۶e r6, p۰۴۱l2.e eVar, d dVar) throws Throwable {
        C۰۹۳۲v r3;
        p۰۴۱l2.e eVar2;
        u uVar;
        C۰۰۰۰a e3;
        K k2;
        if (dVar instanceof C۰۹۳۲v) {
            r3 = (C۰۹۳۲v) dVar;
            int i3 = r3.f۱۲۶۰۵l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۱۲۶۰۵l = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۹۳۲v(dVar);
            }
        } else {
            r3 = new C۰۹۳۲v(dVar);
        }
        Object obj = r3.f۱۲۶۰۴k;
        Object obj2 = a.f۸۰۵۰h;
        int i4 = r3.f۱۲۶۰۵l;
        Object obj3 = AbstractC۰۰۰۲c.f۱۱۰b;
        if (i4 == 0) {
            Y0.d.T(obj);
            u uVar2 = new u();
            uVar2.f۹۳۱۲h = obj3;
            K k3 = new K(eVar, 6, uVar2);
            try {
                r3.f۱۲۶۰۱h = eVar;
                r3.f۱۲۶۰۲i = uVar2;
                r3.f۱۲۶۰۳j = k3;
                r3.f۱۲۶۰۵l = 1;
                if (r6.k(k3, r3) != obj2) {
                    eVar2 = eVar;
                    uVar = uVar2;
                    obj2 = uVar.f۹۳۱۲h;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar2);
                    }
                }
            } catch (C۰۰۰۰a e4) {
                eVar2 = eVar;
                uVar = uVar2;
                e3 = e4;
                k2 = k3;
                if (e3.f۱۰۴h != k2) {
                    throw e3;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2 = r3.f۱۲۶۰۳j;
            uVar = r3.f۱۲۶۰۲i;
            eVar2 = r3.f۱۲۶۰۱h;
            try {
                Y0.d.T(obj);
            } catch (C۰۰۰۰a e5) {
                e3 = e5;
                if (e3.f۱۰۴h != k2) {
                    throw e3;
                }
            }
            obj2 = uVar.f۹۳۱۲h;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar2);
            }
        }
        return obj2;
    }

    public static final InterfaceC۰۹۱۶e l(D d3, i iVar, int i3, int i4) {
        return ((i3 == 0 || i3 == -3) && i4 == 1) ? d3 : new A2.j(i3, i4, iVar, d3);
    }
}
