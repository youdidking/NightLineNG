package I1;

import com.youdidking.nightlineng.R;
import com.youdidking.nightlineng.engine.mihomo.ClashEngine;
import java.util.AbstractList;
import java.util.concurrent.CancellationException;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۹۲n0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۴۵m2.u f۳۸۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AbstractList f۳۸۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C۰۲۹۰m1 f۳۸۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۳۸۴۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۳۲۴z0 f۳۸۴۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C۰۲۹۰m1 f۳۸۴۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ K f۳۸۴۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f۳۸۵۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f۳۸۵۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f۳۸۵۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f۳۸۵۳r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۹۲n0(AbstractC۰۳۲۴z0 r3, C۰۲۹۰m1 r4, K k2, String str, boolean z3, int i3, String str2, c2.d dVar) {
        super(2, dVar);
        this.f۳۸۴۷l = r3;
        this.f۳۸۴۸m = r4;
        this.f۳۸۴۹n = k2;
        this.f۳۸۵۰o = str;
        this.f۳۸۵۱p = z3;
        this.f۳۸۵۲q = i3;
        this.f۳۸۵۳r = str2;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۲۹۲n0(this.f۳۸۴۷l, this.f۳۸۴۸m, this.f۳۸۴۹n, this.f۳۸۵۰o, this.f۳۸۵۱p, this.f۳۸۵۲q, this.f۳۸۵۳r, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۹۲n0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x021a  */
    /* JADX WARN: Code duplicated, block: B:116:0x022b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0244  */
    /* JADX WARN: Code duplicated, block: B:130:0x0248 A[Catch: CancellationException -> 0x005b, all -> 0x0212, TRY_LEAVE, TryCatch #3 {all -> 0x0212, blocks: (B:106:0x01fc, B:114:0x021c, B:121:0x0232, B:122:0x0237, B:123:0x0238, B:130:0x0248, B:133:0x0254, B:134:0x026b, B:135:0x0291, B:136:0x0292, B:139:0x0298, B:141:0x02bc, B:143:0x02db, B:145:0x02df), top: B:180:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0254 A[Catch: CancellationException -> 0x005b, all -> 0x0212, TRY_ENTER, TryCatch #3 {all -> 0x0212, blocks: (B:106:0x01fc, B:114:0x021c, B:121:0x0232, B:122:0x0237, B:123:0x0238, B:130:0x0248, B:133:0x0254, B:134:0x026b, B:135:0x0291, B:136:0x0292, B:139:0x0298, B:141:0x02bc, B:143:0x02db, B:145:0x02df), top: B:180:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x026b A[Catch: CancellationException -> 0x005b, all -> 0x0212, TryCatch #3 {all -> 0x0212, blocks: (B:106:0x01fc, B:114:0x021c, B:121:0x0232, B:122:0x0237, B:123:0x0238, B:130:0x0248, B:133:0x0254, B:134:0x026b, B:135:0x0291, B:136:0x0292, B:139:0x0298, B:141:0x02bc, B:143:0x02db, B:145:0x02df), top: B:180:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02bc A[Catch: CancellationException -> 0x005b, all -> 0x0212, TryCatch #3 {all -> 0x0212, blocks: (B:106:0x01fc, B:114:0x021c, B:121:0x0232, B:122:0x0237, B:123:0x0238, B:130:0x0248, B:133:0x0254, B:134:0x026b, B:135:0x0291, B:136:0x0292, B:139:0x0298, B:141:0x02bc, B:143:0x02db, B:145:0x02df), top: B:180:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02db A[Catch: CancellationException -> 0x005b, all -> 0x0212, TryCatch #3 {all -> 0x0212, blocks: (B:106:0x01fc, B:114:0x021c, B:121:0x0232, B:122:0x0237, B:123:0x0238, B:130:0x0248, B:133:0x0254, B:134:0x026b, B:135:0x0291, B:136:0x0292, B:139:0x0298, B:141:0x02bc, B:143:0x02db, B:145:0x02df), top: B:180:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02df A[Catch: CancellationException -> 0x005b, all -> 0x0212, TRY_LEAVE, TryCatch #3 {all -> 0x0212, blocks: (B:106:0x01fc, B:114:0x021c, B:121:0x0232, B:122:0x0237, B:123:0x0238, B:130:0x0248, B:133:0x0254, B:134:0x026b, B:135:0x0291, B:136:0x0292, B:139:0x0298, B:141:0x02bc, B:143:0x02db, B:145:0x02df), top: B:180:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0303 A[Catch: CancellationException -> 0x005b, all -> 0x0300, TryCatch #1 {all -> 0x0300, blocks: (B:147:0x02f1, B:148:0x02ff, B:151:0x0303, B:152:0x030a, B:155:0x030f, B:156:0x0312, B:158:0x031a, B:161:0x0332), top: B:178:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x031a A[Catch: CancellationException -> 0x005b, all -> 0x0300, TRY_LEAVE, TryCatch #1 {all -> 0x0300, blocks: (B:147:0x02f1, B:148:0x02ff, B:151:0x0303, B:152:0x030a, B:155:0x030f, B:156:0x0312, B:158:0x031a, B:161:0x0332), top: B:178:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0332 A[Catch: CancellationException -> 0x005b, all -> 0x0300, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0300, blocks: (B:147:0x02f1, B:148:0x02ff, B:151:0x0303, B:152:0x030a, B:155:0x030f, B:156:0x0312, B:158:0x031a, B:161:0x0332), top: B:178:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0384 A[Catch: all -> 0x03ab, TryCatch #8 {all -> 0x03ab, blocks: (B:163:0x037c, B:165:0x0384, B:168:0x03ad, B:171:0x03d7, B:173:0x03df, B:7:0x003b, B:101:0x01ec, B:104:0x01f6, B:106:0x01fc, B:114:0x021c, B:121:0x0232, B:122:0x0237, B:123:0x0238, B:130:0x0248, B:133:0x0254, B:134:0x026b, B:135:0x0291, B:136:0x0292, B:139:0x0298, B:141:0x02bc, B:143:0x02db, B:145:0x02df, B:147:0x02f1, B:148:0x02ff, B:151:0x0303, B:152:0x030a, B:155:0x030f, B:156:0x0312, B:158:0x031a, B:161:0x0332, B:17:0x0069, B:19:0x006d, B:21:0x0073, B:23:0x0078, B:25:0x0080, B:27:0x0084, B:29:0x0092, B:31:0x0096, B:32:0x00af, B:33:0x00b0, B:34:0x00bb, B:35:0x00bc, B:38:0x00c9, B:40:0x00cf, B:42:0x00d6, B:44:0x00f5, B:46:0x00f9, B:48:0x0119, B:50:0x0121, B:69:0x0188, B:74:0x0194, B:76:0x019b, B:82:0x01a7, B:87:0x01bf, B:88:0x01c4, B:89:0x01c5, B:90:0x01cb, B:92:0x01d1, B:95:0x01d8, B:100:0x01e9, B:99:0x01e2, B:53:0x0130, B:54:0x013b, B:63:0x014e, B:64:0x0161), top: B:179:0x0030, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x03ad A[Catch: all -> 0x03ab, TryCatch #8 {all -> 0x03ab, blocks: (B:163:0x037c, B:165:0x0384, B:168:0x03ad, B:171:0x03d7, B:173:0x03df, B:7:0x003b, B:101:0x01ec, B:104:0x01f6, B:106:0x01fc, B:114:0x021c, B:121:0x0232, B:122:0x0237, B:123:0x0238, B:130:0x0248, B:133:0x0254, B:134:0x026b, B:135:0x0291, B:136:0x0292, B:139:0x0298, B:141:0x02bc, B:143:0x02db, B:145:0x02df, B:147:0x02f1, B:148:0x02ff, B:151:0x0303, B:152:0x030a, B:155:0x030f, B:156:0x0312, B:158:0x031a, B:161:0x0332, B:17:0x0069, B:19:0x006d, B:21:0x0073, B:23:0x0078, B:25:0x0080, B:27:0x0084, B:29:0x0092, B:31:0x0096, B:32:0x00af, B:33:0x00b0, B:34:0x00bb, B:35:0x00bc, B:38:0x00c9, B:40:0x00cf, B:42:0x00d6, B:44:0x00f5, B:46:0x00f9, B:48:0x0119, B:50:0x0121, B:69:0x0188, B:74:0x0194, B:76:0x019b, B:82:0x01a7, B:87:0x01bf, B:88:0x01c4, B:89:0x01c5, B:90:0x01cb, B:92:0x01d1, B:95:0x01d8, B:100:0x01e9, B:99:0x01e2, B:53:0x0130, B:54:0x013b, B:63:0x014e, B:64:0x0161), top: B:179:0x0030, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:183:0x01f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:133:0x0254, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x026b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x02bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:161:0x0332, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:165:0x0384, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:168:0x03ad, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [I1.L] */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r4v7, types: [I1.L] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8 */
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
        ?? r7;
        Y1.n nVar;
        B b3;
        int i3;
        ?? r3;
        ?? r8;
        String message;
        p۰۴۵m2.u uVar;
        K k2;
        C۰۲۹۰m1 r15;
        AbstractList abstractListA;
        p۰۴۵m2.u uVar2;
        C۰۲۹۰m1 r4;
        AbstractList abstractList;
        String str;
        String str2;
        int i4;
        int iOrdinal;
        Integer numValueOf;
        K k3;
        A1 a1J0;
        String str3;
        ?? r9;
        String str4 = this.f۳۸۵۳r;
        String str5 = this.f۳۸۵۰o;
        String str6 = "No traffic passes through the tunnel (";
        String str7 = "Tunnel verification passed: the connectivity check answered HTTP ";
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i5 = this.f۳۸۴۶k;
        Y1.n nVar2 = Y1.n.f۶۷۷۲a;
        B b4 = B.f۳۴۰۵a;
        boolean z3 = this.f۳۸۵۱p;
        int i6 = this.f۳۸۵۲q;
        C۰۲۹۰m1 r16 = this.f۳۸۴۸m;
        K k4 = this.f۳۸۴۹n;
        AbstractC۰۳۲۴z0 r5 = this.f۳۸۴۷l;
        String str8 = "VPN";
        try {
            try {
                try {
                    try {
                        try {
                            if (i5 == 0) {
                                Y0.d.T(obj);
                                if (r5.f۳۹۹۴s != null) {
                                    r5.r(false, false, false);
                                }
                                if (p۰۴۵m2.j.a(r16 != null ? r16.f۳۷۹۳c : null, "MASQUE") && k4 == K.f۳۵۱۴i && !Z.f۳۶۴۳a.e(r5, r16, H1.m.a().f۳۲۱۶b0)) {
                                    if (!Z.f۳۶۴۷e) {
                                        throw new IllegalStateException("MASQUE process failed to start".toString());
                                    }
                                    String string = H1.m.b(r5).getString(R.string.masque_invalid_saved_account);
                                    p۰۴۵m2.j.e(string, "getString(...)");
                                    throw new IllegalStateException(string.toString());
                                }
                                uVar = new p۰۴۵m2.u();
                                uVar.f۹۳۱۲h = str5;
                                K k5 = K.f۳۵۱۳h;
                                if (k4 == k5) {
                                    try {
                                        C۰۲۸۶l0 r14 = AbstractC۰۳۲۴z0.b(r5, r16);
                                        if (r14 != null) {
                                            AbstractC۰۳۲۴z0.e(r5, r14);
                                            K1.k kVar = r5.f۳۹۸۹n;
                                            if (kVar == null) {
                                                throw new IllegalStateException("Alan bridge could not start: no bound port".toString());
                                            }
                                            int i7 = kVar.f۴۳۲۲o;
                                            p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                                            p۰۴۵m2.j.c(r16);
                                            nVar = nVar2;
                                            try {
                                                b3 = b4;
                                                try {
                                                    k2 = k4;
                                                    Y1.g gVarD = E.d(r16, new Integer(r5.f۳۹۹۹x), new Integer(r5.f۴۰۰۰y), r5.f۴۰۰۱z, r5.f۳۹۷۹A, new Integer(i7), null, null, false, null, 960);
                                                    if (gVarD.f۶۷۶۱h != k5) {
                                                        throw new IllegalStateException("Alan bridge could not start: engine changed during rebuild".toString());
                                                    }
                                                    uVar.f۹۳۱۲h = gVarD.f۶۷۶۲i;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    str8 = "VPN";
                                                    r3 = ")";
                                                    r8 = str8;
                                                    i3 = i6;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                b3 = b4;
                                            }
                                            b3 = b4;
                                            r3 = ")";
                                            r8 = str8;
                                            i3 = i6;
                                            if (i3 != r5.f۳۹۸۸m.get()) {
                                                L.f۳۵۲۶a.b(r8, "Start superseded by a stop; ending disconnected (suppressed failure: " + th.getMessage() + r3);
                                                AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                                p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
                                                E.m(b3);
                                            } else {
                                                L.f۳۵۲۶a.b(r8, "Start failed: " + th.getMessage());
                                                AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                                p۰۴۱l2.c cVar3 = E.f۳۴۳۵a;
                                                message = th.getMessage();
                                                if (message == null) {
                                                    message = "Start failed";
                                                }
                                                E.m(new C(message));
                                            }
                                            r5.f۳۹۸۷l.set(false);
                                            return nVar;
                                        }
                                        nVar = nVar2;
                                        b3 = b4;
                                        k2 = k4;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        nVar = nVar2;
                                    }
                                } else {
                                    nVar = nVar2;
                                    b3 = b4;
                                    k2 = k4;
                                }
                                r15 = (r16 != 0 && k2 == k5 && r16.b()) ? r16 : null;
                                abstractListA = r15 != null ? AbstractC۰۳۲۴z0.a(r5, r15) : null;
                                int iOrdinal2 = k2.ordinal();
                                if (iOrdinal2 != 0) {
                                    r7 = 1;
                                    r9 = 1;
                                    if (iOrdinal2 == 1) {
                                        C۰۳۱۱u.f۳۹۳۶i.g(r5, str5);
                                        str = str7;
                                    } else {
                                        if (iOrdinal2 != 2) {
                                            throw new B1.c();
                                        }
                                        ClashEngine clashEngine = ClashEngine.INSTANCE;
                                        this.f۳۸۴۳h = uVar;
                                        this.f۳۸۴۴i = abstractListA;
                                        this.f۳۸۴۵j = r15;
                                        this.f۳۸۴۶k = 1;
                                        if (clashEngine.start(r5, str5, z3, this) == aVar) {
                                            return aVar;
                                        }
                                        uVar2 = uVar;
                                        r4 = r15;
                                        abstractList = abstractListA;
                                        str3 = str7;
                                    }
                                } else {
                                    String str9 = (String) uVar.f۹۳۱۲h;
                                    String str10 = r16 != 0 ? r16.f۳۷۶۴A : null;
                                    Integer num = (str10 == null || p۰۷۱u2.g.H(str10)) ? new Integer(r5.f۳۹۹۹x) : null;
                                    AbstractC۰۳۲۴z0.g(r5, str9, z3, num);
                                    r7 = num;
                                    str = str7;
                                }
                                i3 = i6;
                                if (i3 != r5.f۳۹۸۸m.get()) {
                                    try {
                                        L.f۳۵۲۶a.b(str8, "Start superseded right after core start; tearing down");
                                        AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                        p۰۴۱l2.c cVar4 = E.f۳۴۳۵a;
                                        E.m(b3);
                                        r5.f۳۹۸۷l.set(false);
                                        return nVar;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r7 = str8;
                                        r3 = ")";
                                        r8 = r7;
                                        if (i3 != r5.f۳۹۸۸m.get()) {
                                            L.f۳۵۲۶a.b(r8, "Start superseded by a stop; ending disconnected (suppressed failure: " + th.getMessage() + r3);
                                            AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                            p۰۴۱l2.c cVar5 = E.f۳۴۳۵a;
                                            E.m(b3);
                                        } else {
                                            L.f۳۵۲۶a.b(r8, "Start failed: " + th.getMessage());
                                            AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                            p۰۴۱l2.c cVar6 = E.f۳۴۳۵a;
                                            message = th.getMessage();
                                            if (message == null) {
                                                message = "Start failed";
                                            }
                                            E.m(new C(message));
                                        }
                                        r5.f۳۹۸۷l.set(false);
                                        return nVar;
                                    }
                                }
                                str2 = str8;
                                p۰۴۱l2.c cVar7 = E.f۳۴۳۵a;
                                i4 = E.f۳۴۴۴j;
                                p۰۴۵m2.j.f(k2, "engine");
                                iOrdinal = k2.ordinal();
                                if (iOrdinal == 0) {
                                    numValueOf = null;
                                } else {
                                    if (iOrdinal != 1 && iOrdinal != 2) {
                                        throw new B1.c();
                                    }
                                    numValueOf = Integer.valueOf(i4);
                                    if (1 <= i4 || i4 >= 65536) {
                                        numValueOf = null;
                                    }
                                }
                                if (numValueOf != null) {
                                    if (AbstractC۰۳۲۴z0.n(numValueOf.intValue())) {
                                        throw new IllegalStateException(("Local proxy port " + numValueOf + " is not accepting connections (the " + k2.name() + " data path did not come up)").toString());
                                    }
                                    L.f۳۵۲۶a.b(str2, "Local proxy port " + numValueOf + " is accepting connections");
                                }
                                k3 = K.f۳۵۱۴i;
                                try {
                                    if (k2 == k3 && numValueOf != null) {
                                        H1.o oVarA = H1.m.a();
                                        a1J0 = C1.J0(numValueOf.intValue(), p۰۷۱u2.g.d0(oVarA.f۳۲۲۶g0).toString(), p۰۷۱u2.g.d0(oVarA.f۳۲۲۸h0).toString());
                                        if (a1J0 instanceof z1) {
                                            if (a1J0 instanceof y1) {
                                                throw new B1.c();
                                            }
                                            String str11 = ((y1) a1J0).f۳۹۷۴a;
                                            StringBuilder sb = new StringBuilder(str6);
                                            sb.append(str11);
                                            sb.append(")");
                                            throw new IllegalStateException(sb.toString().toString());
                                        }
                                        L.f۳۵۲۶a.b(str2, str + ((z1) a1J0).f۴۰۰۲a + " through the tunnel");
                                    }
                                    if (r15 != null && abstractListA != null) {
                                        r5.p(r15, abstractListA, i3);
                                    }
                                    if (i3 != r5.f۳۹۸۸m.get()) {
                                        L.f۳۵۲۶a.b(str2, "Start superseded during setup; tearing down");
                                        AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                        E.m(b3);
                                        r5.f۳۹۸۷l.set(false);
                                        return nVar;
                                    }
                                    r5.f۳۹۹۴s = k2;
                                    String str12 = str4;
                                    r5.f۳۹۹۵t = str12;
                                    r5.f۳۹۹۶u = (String) uVar.f۹۳۱۲h;
                                    r5.f۳۹۹۷v = r16;
                                    r5.f۳۹۹۸w = z3;
                                    E.f۳۴۴۴j = r5.o(k2, r16);
                                    E.m(new C۰۳۲۳z(str12, k2));
                                    L.f۳۵۲۶a.b(str2, "Connected: " + str12 + " via " + k2.name());
                                    AbstractC۰۳۲۴z0.f(r5, k2);
                                    AbstractC۰۳۲۴z0.d(r5);
                                    r5.f۳۹۸۷l.set(false);
                                    return nVar;
                                } catch (Throwable th5) {
                                    th = th5;
                                    r3 = k3;
                                    r8 = str2;
                                    if (i3 != r5.f۳۹۸۸m.get()) {
                                        L.f۳۵۲۶a.b(r8, "Start superseded by a stop; ending disconnected (suppressed failure: " + th.getMessage() + r3);
                                        AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                        p۰۴۱l2.c cVar8 = E.f۳۴۳۵a;
                                        E.m(b3);
                                    } else {
                                        L.f۳۵۲۶a.b(r8, "Start failed: " + th.getMessage());
                                        AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                        p۰۴۱l2.c cVar9 = E.f۳۴۳۵a;
                                        message = th.getMessage();
                                        if (message == null) {
                                            message = "Start failed";
                                        }
                                        E.m(new C(message));
                                    }
                                }
                            } else {
                                if (i5 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                r4 = this.f۳۸۴۵j;
                                abstractList = this.f۳۸۴۴i;
                                uVar2 = this.f۳۸۴۳h;
                                Y0.d.T(obj);
                                str4 = str4;
                                str8 = "VPN";
                                str6 = "No traffic passes through the tunnel (";
                                str3 = "Tunnel verification passed: the connectivity check answered HTTP ";
                                nVar = nVar2;
                                b3 = b4;
                                i6 = i6;
                                k2 = k4;
                                r16 = r16;
                                r9 = str7;
                            }
                            if (i3 != r5.f۳۹۸۸m.get()) {
                                L.f۳۵۲۶a.b(str8, "Start superseded right after core start; tearing down");
                                AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                p۰۴۱l2.c cVar10 = E.f۳۴۳۵a;
                                E.m(b3);
                                r5.f۳۹۸۷l.set(false);
                                return nVar;
                            }
                            str2 = str8;
                            p۰۴۱l2.c cVar11 = E.f۳۴۳۵a;
                            i4 = E.f۳۴۴۴j;
                            p۰۴۵m2.j.f(k2, "engine");
                            iOrdinal = k2.ordinal();
                            if (iOrdinal == 0) {
                                numValueOf = null;
                            } else {
                                if (iOrdinal != 1) {
                                    throw new B1.c();
                                }
                                numValueOf = Integer.valueOf(i4);
                                if (1 <= i4) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = null;
                                }
                            }
                            if (numValueOf != null) {
                                if (AbstractC۰۳۲۴z0.n(numValueOf.intValue())) {
                                    throw new IllegalStateException(("Local proxy port " + numValueOf + " is not accepting connections (the " + k2.name() + " data path did not come up)").toString());
                                }
                                L.f۳۵۲۶a.b(str2, "Local proxy port " + numValueOf + " is accepting connections");
                            }
                            k3 = K.f۳۵۱۴i;
                            if (k2 == k3) {
                                H1.o oVarA2 = H1.m.a();
                                a1J0 = C1.J0(numValueOf.intValue(), p۰۷۱u2.g.d0(oVarA2.f۳۲۲۶g0).toString(), p۰۷۱u2.g.d0(oVarA2.f۳۲۲۸h0).toString());
                                if (a1J0 instanceof z1) {
                                    if (a1J0 instanceof y1) {
                                        throw new B1.c();
                                    }
                                    String str13 = ((y1) a1J0).f۳۹۷۴a;
                                    StringBuilder sb2 = new StringBuilder(str6);
                                    sb2.append(str13);
                                    sb2.append(")");
                                    throw new IllegalStateException(sb2.toString().toString());
                                }
                                L.f۳۵۲۶a.b(str2, str + ((z1) a1J0).f۴۰۰۲a + " through the tunnel");
                            }
                            if (r15 != null) {
                                r5.p(r15, abstractListA, i3);
                            }
                            if (i3 != r5.f۳۹۸۸m.get()) {
                                L.f۳۵۲۶a.b(str2, "Start superseded during setup; tearing down");
                                AbstractC۰۳۲۴z0.s(this.f۳۸۴۷l, true, 4);
                                E.m(b3);
                                r5.f۳۹۸۷l.set(false);
                                return nVar;
                            }
                            r5.f۳۹۹۴s = k2;
                            String str14 = str4;
                            r5.f۳۹۹۵t = str14;
                            r5.f۳۹۹۶u = (String) uVar.f۹۳۱۲h;
                            r5.f۳۹۹۷v = r16;
                            r5.f۳۹۹۸w = z3;
                            E.f۳۴۴۴j = r5.o(k2, r16);
                            E.m(new C۰۳۲۳z(str14, k2));
                            L.f۳۵۲۶a.b(str2, "Connected: " + str14 + " via " + k2.name());
                            AbstractC۰۳۲۴z0.f(r5, k2);
                            AbstractC۰۳۲۴z0.d(r5);
                            r5.f۳۹۸۷l.set(false);
                            return nVar;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        r15 = r4;
                        abstractListA = abstractList;
                        uVar = uVar2;
                        r7 = r9;
                        str = str3;
                        i3 = i6;
                    } catch (Throwable th7) {
                        r5.f۳۹۸۷l.set(false);
                        throw th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Throwable th9) {
            th = th9;
            r7 = "VPN";
            nVar = nVar2;
            b3 = b4;
            i3 = i6;
        }
    }
}
