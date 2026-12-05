package K1;

import java.io.Serializable;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۲۹۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۲۹۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۲۹۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۲۹۵k;

    public /* synthetic */ h(k kVar, Socket socket, int i3) {
        this.f۴۲۹۲h = 0;
        this.f۴۲۹۴j = kVar;
        this.f۴۲۹۵k = socket;
        this.f۴۲۹۳i = i3;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15251. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instruction units count: 1525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.h.run():void");
    }

    public /* synthetic */ h(Object obj, int i3, Serializable serializable, int i4) {
        this.f۴۲۹۲h = i4;
        this.f۴۲۹۴j = obj;
        this.f۴۲۹۳i = i3;
        this.f۴۲۹۵k = serializable;
    }
}
