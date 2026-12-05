package p۰۹۰z2;

import A2.AbstractC۰۰۰۱b;
import A2.B;
import A2.o;
import A2.t;
import Y1.n;
import c2.d;
import c2.j;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class y extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۶۱۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ L f۱۲۶۱۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۶e f۱۲۶۱۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z f۱۲۶۱۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۲۶۱۶l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(S s3, InterfaceC۰۹۱۶e r3, z zVar, Object obj, d dVar) {
        super(2, dVar);
        this.f۱۲۶۱۳i = s3;
        this.f۱۲۶۱۴j = r3;
        this.f۱۲۶۱۵k = zVar;
        this.f۱۲۶۱۶l = obj;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new y((S) this.f۱۲۶۱۳i, this.f۱۲۶۱۴j, this.f۱۲۶۱۵k, this.f۱۲۶۱۶l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = a.f۸۰۵۰h;
        int i3 = this.f۱۲۶۱۲h;
        Object obj3 = n.f۶۷۷۲a;
        InterfaceC۰۹۱۶e r7 = this.f۱۲۶۱۴j;
        z zVar = this.f۱۲۶۱۵k;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    Y0.d.T(obj);
                    this.f۱۲۶۱۲h = 3;
                    if (r7.k(zVar, this) == obj2) {
                        return obj2;
                    }
                } else if (i3 != 3 && i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            Y0.d.T(obj);
        } else {
            Y0.d.T(obj);
            M m3 = K.f۱۲۵۰۷a;
            L l3 = this.f۱۲۶۱۳i;
            if (l3 == m3) {
                this.f۱۲۶۱۲h = 1;
                if (r7.k(zVar, this) == obj2) {
                    return obj2;
                }
            } else if (l3 == K.f۱۲۵۰۸b) {
                B bI = ((AbstractC۰۰۰۱b) zVar).i();
                C۰۹۳۳w r4 = new C۰۹۳۳w(2, null);
                this.f۱۲۶۱۲h = 2;
                if (H.k(bI, r4, this) == obj2) {
                    return obj2;
                }
                this.f۱۲۶۱۲h = 3;
                if (r7.k(zVar, this) == obj2) {
                    return obj2;
                }
            } else {
                InterfaceC۰۹۱۶e r12 = H.h(l3.a(((AbstractC۰۰۰۱b) zVar).i()));
                C۰۹۳۴x r3 = new C۰۹۳۴x(r7, zVar, this.f۱۲۶۱۶l, null);
                this.f۱۲۶۱۲h = 4;
                int i4 = AbstractC۰۹۲۹s.f۱۲۵۹۱a;
                Object objK = H.f(new o(new r(r3, null), r12, j.f۷۹۱۸h, -2, 1), 0).k(t.f۱۴۸h, this);
                if (objK != obj2) {
                    objK = obj3;
                }
                if (objK != obj2) {
                    objK = obj3;
                }
                if (objK == obj2) {
                    return obj2;
                }
            }
        }
        return obj3;
    }
}
