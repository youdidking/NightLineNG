package p۰۴۰l1;

import H2.e;
import X.d;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class k extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f۸۸۸۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f۸۸۸۹b;

    public k(d dVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f۸۸۸۸a = dVar;
        this.f۸۸۸۹b = threadPoolExecutor;
    }

    @Override // X.d
    public final void G(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f۸۸۸۹b;
        try {
            this.f۸۸۸۸a.G(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // X.d
    public final void H(e eVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f۸۸۸۹b;
        try {
            this.f۸۸۸۸a.H(eVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
