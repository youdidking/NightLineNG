package androidx.compose.foundation;

import H.C۰۲۰۷q;
import T.q;
import p۰۴۱l2.f;
import p۰۴۵m2.k;
import p۰۴۶n.s0;
import p۰۵۴p.C۰۶۸۹m;
import p۰۵۴p.X;

/* JADX INFO: loaded from: classes.dex */
public final class e extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s0 f۷۰۶۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۷۰۷۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۶۸۹m f۷۰۷۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f۷۰۷۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f۷۰۷۳m = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(s0 s0Var, boolean z3, C۰۶۸۹m r3, boolean z4) {
        super(3);
        this.f۷۰۶۹i = s0Var;
        this.f۷۰۷۰j = z3;
        this.f۷۰۷۱k = r3;
        this.f۷۰۷۲l = z4;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C۰۲۰۷q r10 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r10.Z(1478351300);
        s0 s0Var = this.f۷۰۶۹i;
        boolean z3 = this.f۷۰۷۰j;
        C۰۶۸۹m r5 = this.f۷۰۷۱k;
        boolean z4 = this.f۷۰۷۲l;
        q qVarJ = X.k.N(new ScrollSemanticsElement(s0Var, z3, r5, z4), s0Var, this.f۷۰۷۳m ? X.f۹۷۹۵h : X.f۹۷۹۶i, z4, z3, r5, s0Var.f۹۵۰۱c, r10).j(new ScrollingLayoutElement(s0Var, this.f۷۰۷۰j));
        r10.r(false);
        return qVarJ;
    }
}
