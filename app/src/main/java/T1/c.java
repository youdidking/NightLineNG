package T1;

import B.X;
import E1.g;
import E1.i;
import E1.j;
import E1.k;
import android.content.Context;
import androidx.lifecycle.J;
import androidx.lifecycle.O;
import androidx.lifecycle.Q;
import java.io.Closeable;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۴۹۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۶۴۹۵b;

    public /* synthetic */ c(int i3, Object obj) {
        this.f۶۴۹۴a = i3;
        this.f۶۴۹۵b = obj;
    }

    @Override // androidx.lifecycle.Q
    public final O b(Class cls, p1.c cVar) {
        Object objI;
        switch (this.f۶۴۹۴a) {
            case 0:
                final f fVar = new f();
                j jVar = (j) this.f۶۴۹۵b;
                J.d(cVar);
                jVar.getClass();
                jVar.getClass();
                k kVar = new k();
                ((k) ((d) p۰۰۰a.a.W(kVar, d.class))).getClass();
                X1.b bVar = (X1.b) Collections.emptyMap().get(cls);
                p۰۴۱l2.c cVar2 = (p۰۴۱l2.c) cVar.f۹۹۹۳a.get(e.f۶۴۹۶d);
                ((k) ((d) p۰۰۰a.a.W(kVar, d.class))).getClass();
                Object obj = Collections.emptyMap().get(cls);
                if (obj == null) {
                    if (cVar2 != null) {
                        throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                    }
                    if (bVar == null) {
                        throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                    }
                    objI = bVar.get();
                } else {
                    if (bVar != null) {
                        throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                    }
                    if (cVar2 == null) {
                        throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
                    }
                    objI = cVar2.i(obj);
                }
                O o3 = (O) objI;
                Closeable closeable = new Closeable() { // from class: T1.b
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        fVar.a();
                    }
                };
                o3.getClass();
                r1.b bVar2 = o3.f۷۴۸۳a;
                if (bVar2 != null) {
                    if (bVar2.f۱۰۲۹۷d) {
                        r1.b.a(closeable);
                    } else {
                        synchronized (bVar2.f۱۰۲۹۴a) {
                            bVar2.f۱۰۲۹۶c.add(closeable);
                        }
                    }
                }
                return o3;
            default:
                X x3 = new X();
                x3.f۲۳۱h = cVar;
                return new U1.d(new g(((i) ((U1.c) p۰۳۶k0.c.b0((Context) this.f۶۴۹۵b, U1.c.class))).f۱۸۵۰b), x3);
        }
    }
}
