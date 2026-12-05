package K2;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d {
    @Override // K2.d
    public final void a(S2.d dVar, Object obj) {
        if (dVar.f۶۴۰۶e) {
            throw new IllegalStateException("Not Implemented in ".concat(getClass().getName()));
        }
        throw new L2.b("Unexpected recursive structure for Node: " + dVar);
    }
}
