package V0;

import java.util.function.IntConsumer;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۵۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۵۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۶۵۹۷j;

    public /* synthetic */ j(int i3, int i4, Object obj) {
        this.f۶۵۹۵h = i4;
        this.f۶۵۹۷j = obj;
        this.f۶۵۹۶i = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f۶۵۹۵h) {
            case 0:
                ((s) this.f۶۵۹۷j).G(this.f۶۵۹۶i);
                break;
            default:
                ((IntConsumer) this.f۶۵۹۷j).accept(this.f۶۵۹۶i);
                break;
        }
    }
}
