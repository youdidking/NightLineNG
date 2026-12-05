package Z0;

import B0.p;
import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f۶۸۱۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f۶۸۱۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f۶۸۱۷c;

    public d(String str, Context context, p pVar) {
        this.f۶۸۱۵a = str;
        this.f۶۸۱۶b = context;
        this.f۶۸۱۷c = pVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            return f.a(this.f۶۸۱۵a, this.f۶۸۱۶b, this.f۶۸۱۷c);
        } catch (Throwable unused) {
            return new e(-3);
        }
    }
}
