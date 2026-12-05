package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    private final u database;
    private final AtomicBoolean lock;
    private final Y1.d stmt$delegate;

    public C(u uVar) {
        p۰۴۵m2.j.f(uVar, "database");
        this.database = uVar;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = X.k.E(new A.h(18, this));
    }

    public p۰۸۵y1.e acquire() {
        assertNotMainThread();
        if (this.lock.compareAndSet(false, true)) {
            return (p۰۸۵y1.e) this.stmt$delegate.getValue();
        }
        return this.database.compileStatement(createQuery());
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(p۰۸۵y1.e eVar) {
        p۰۴۵m2.j.f(eVar, "statement");
        if (eVar == ((p۰۸۵y1.e) this.stmt$delegate.getValue())) {
            this.lock.set(false);
        }
    }
}
