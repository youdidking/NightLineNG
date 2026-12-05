package E;

import H.C۰۲۰۷q;

/* JADX INFO: renamed from: E.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۷۸f1 extends p۰۴۵m2.k implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۱۳۸۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۳۹۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۳۹۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H0.J f۱۳۹۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۵۵q.l f۱۳۹۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۳۹۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۳۹۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۳۹۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۳۹۷q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۳۹۸r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۳۹۹s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۴۰۰t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۴۰۱u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c2 f۱۴۰۲v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ p۰۰۱a0.O f۱۴۰۳w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۷۸f1(String str, boolean z3, boolean z4, H0.J j3, p۰۵۵q.l lVar, boolean z5, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, p۰۴۱l2.e eVar3, p۰۴۱l2.e eVar4, p۰۴۱l2.e eVar5, p۰۴۱l2.e eVar6, p۰۴۱l2.e eVar7, c2 c2Var, p۰۰۱a0.O o3) {
        super(3);
        this.f۱۳۸۹i = str;
        this.f۱۳۹۰j = z3;
        this.f۱۳۹۱k = z4;
        this.f۱۳۹۲l = j3;
        this.f۱۳۹۳m = lVar;
        this.f۱۳۹۴n = z5;
        this.f۱۳۹۵o = eVar;
        this.f۱۳۹۶p = eVar2;
        this.f۱۳۹۷q = eVar3;
        this.f۱۳۹۸r = eVar4;
        this.f۱۳۹۹s = eVar5;
        this.f۱۴۰۰t = eVar6;
        this.f۱۴۰۱u = eVar7;
        this.f۱۴۰۲v = c2Var;
        this.f۱۴۰۳w = o3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        p۰۴۱l2.e eVar = (p۰۴۱l2.e) obj;
        C۰۲۰۷q r5 = (C۰۲۰۷q) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= r5.i(eVar) ? 4 : 2;
        }
        int i3 = iIntValue;
        if ((i3 & 19) == 18 && r5.F()) {
            r5.U();
        } else {
            C۰۰۷۲d1 r3 = C۰۰۷۲d1.f۱۳۷۲a;
            p۰۰۱a0.O o3 = this.f۱۴۰۳w;
            boolean z3 = this.f۱۳۹۰j;
            boolean z4 = this.f۱۳۹۴n;
            p۰۵۵q.l lVar = this.f۱۳۹۳m;
            c2 c2Var = this.f۱۴۰۲v;
            P.a aVarC = P.b.c(2108828640, new C۰۰۷۵e1(z3, z4, lVar, c2Var, o3), r5);
            r3.b((i3 << 3) & 112, 14155776, c2Var, r5, this.f۱۳۹۲l, this.f۱۳۸۹i, eVar, this.f۱۳۹۵o, this.f۱۳۹۶p, this.f۱۳۹۷q, this.f۱۳۹۸r, this.f۱۳۹۹s, this.f۱۴۰۰t, this.f۱۴۰۱u, aVarC, lVar, null, z3, this.f۱۳۹۱k, z4);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
