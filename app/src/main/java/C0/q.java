package C0;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۷۰۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f۷۰۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۷۰۲c;

    public q(int i3, p۰۸۴y0.e eVar) {
        this.f۷۰۰a = i3;
        this.f۷۰۲c = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i3, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        int i4 = 1;
        G g3 = (G) this.f۷۰۲c;
        if (z3) {
            int iC = B.c(g3.f۶۷۵f, i3, z3);
            int lineStart = g3.f۶۷۵f.getLineStart(iC);
            int iF = g3.f(iC);
            if (i3 == lineStart || i3 == iF) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        int i5 = i3 * 4;
        if (!z5) {
            i4 = z6 ? 2 : 3;
        } else if (z6) {
            i4 = 0;
        }
        int i6 = i5 + i4;
        if (this.f۷۰۰a == i6) {
            return this.f۷۰۱b;
        }
        float fH = z5 ? g3.h(i3, z3) : g3.i(i3, z3);
        if (z4) {
            this.f۷۰۰a = i6;
            this.f۷۰۱b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f3, c2.d dVar) throws Throwable {
        p۰۸۴y0.i iVar;
        q qVar;
        if (dVar instanceof p۰۸۴y0.i) {
            iVar = (p۰۸۴y0.i) dVar;
            int i3 = iVar.f۱۲۲۰۷k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iVar.f۱۲۲۰۷k = i3 - Integer.MIN_VALUE;
            } else {
                iVar = new p۰۸۴y0.i(this, dVar);
            }
        } else {
            iVar = new p۰۸۴y0.i(this, dVar);
        }
        Object objInvoke = iVar.f۱۲۲۰۵i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = iVar.f۱۲۲۰۷k;
        if (i4 == 0) {
            Y0.d.T(objInvoke);
            Float f4 = new Float(f3);
            iVar.f۱۲۲۰۴h = this;
            iVar.f۱۲۲۰۷k = 1;
            objInvoke = ((p۰۴۱l2.e) this.f۷۰۲c).invoke(f4, iVar);
            if (objInvoke == aVar) {
                return aVar;
            }
            qVar = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = iVar.f۱۲۲۰۴h;
            Y0.d.T(objInvoke);
        }
        qVar.f۷۰۱b += ((Number) objInvoke).floatValue();
        return Y1.n.f۶۷۷۲a;
    }

    public q(G g3) {
        this.f۷۰۲c = g3;
        this.f۷۰۰a = -1;
    }
}
