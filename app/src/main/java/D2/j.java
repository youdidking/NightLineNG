package D2;

import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f۸۷۴j;

    public j(Runnable runnable, long j3, i iVar) {
        super(j3, iVar);
        this.f۸۷۴j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f۸۷۴j.run();
        } finally {
            this.f۸۷۲i.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f۸۷۴j;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC۰۸۸۳z.j(runnable));
        sb.append(", ");
        sb.append(this.f۸۷۱h);
        sb.append(", ");
        sb.append(this.f۸۷۲i);
        sb.append(']');
        return sb.toString();
    }
}
