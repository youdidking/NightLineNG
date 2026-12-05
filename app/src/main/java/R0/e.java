package R0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p۰۵۳o2.a {
    @Override // p۰۵۳o2.a
    public final boolean F(g gVar, c cVar) {
        c cVar2 = c.f۶۳۷۴b;
        synchronized (gVar) {
            try {
                if (gVar.f۶۳۸۹b != cVar) {
                    return false;
                }
                gVar.f۶۳۸۹b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p۰۵۳o2.a
    public final boolean G(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f۶۳۸۸a != obj) {
                    return false;
                }
                gVar.f۶۳۸۸a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p۰۵۳o2.a
    public final boolean H(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f۶۳۹۰c != fVar) {
                    return false;
                }
                gVar.f۶۳۹۰c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p۰۵۳o2.a
    public final void k0(f fVar, f fVar2) {
        fVar.f۶۳۸۳b = fVar2;
    }

    @Override // p۰۵۳o2.a
    public final void l0(f fVar, Thread thread) {
        fVar.f۶۳۸۲a = thread;
    }
}
