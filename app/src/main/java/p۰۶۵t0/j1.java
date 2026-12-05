package p۰۶۵t0;

import Y1.n;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import c2.d;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۸۶y2.a;
import p۰۸۶y2.b;
import p۰۸۶y2.f;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f۱۱۲۷۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۱۲۷۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۲۷۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f۱۱۲۷۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Uri f۱۱۲۷۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k1 f۱۱۲۷۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ f f۱۱۲۸۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f۱۱۲۸۱o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(ContentResolver contentResolver, Uri uri, k1 k1Var, b bVar, Context context, d dVar) {
        super(2, dVar);
        this.f۱۱۲۷۷k = contentResolver;
        this.f۱۱۲۷۸l = uri;
        this.f۱۱۲۷۹m = k1Var;
        this.f۱۱۲۸۰n = bVar;
        this.f۱۱۲۸۱o = context;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        j1 j1Var = new j1(this.f۱۱۲۷۷k, this.f۱۱۲۷۸l, this.f۱۱۲۷۹m, (b) this.f۱۱۲۸۰n, this.f۱۱۲۸۱o, dVar);
        j1Var.f۱۱۲۷۶j = obj;
        return j1Var;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j1) create((InterfaceC۰۹۱۷f) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0042, B:22:0x0052, B:24:0x005a, B:14:0x002b, B:17:0x003c), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007a -> B:8:0x0019). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p۰۱۵e2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            d2.a r0 = p۰۱۱d2.a.f۸۰۵۰h
            int r1 = r10.f۱۱۲۷۵i
            r2 = 2
            r3 = 1
            t0.k1 r4 = r10.f۱۱۲۷۹m
            android.content.ContentResolver r5 = r10.f۱۱۲۷۷k
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            y2.a r1 = r10.f۱۱۲۷۴h
            java.lang.Object r6 = r10.f۱۱۲۷۶j
            z2.f r6 = (p۰۹۰z2.InterfaceC۰۹۱۷f) r6
            Y0.d.T(r11)     // Catch: java.lang.Throwable -> L1b
        L19:
            r11 = r6
            goto L42
        L1b:
            r11 = move-exception
            goto L83
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            y2.a r1 = r10.f۱۱۲۷۴h
            java.lang.Object r6 = r10.f۱۱۲۷۶j
            z2.f r6 = (p۰۹۰z2.InterfaceC۰۹۱۷f) r6
            Y0.d.T(r11)     // Catch: java.lang.Throwable -> L1b
            goto L52
        L2f:
            Y0.d.T(r11)
            java.lang.Object r11 = r10.f۱۱۲۷۶j
            z2.f r11 = (p۰۹۰z2.InterfaceC۰۹۱۷f) r11
            android.net.Uri r1 = r10.f۱۱۲۷۸l
            r6 = 0
            r5.registerContentObserver(r1, r6, r4)
            y2.f r1 = r10.f۱۱۲۸۰n     // Catch: java.lang.Throwable -> L1b
            y2.a r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
        L42:
            r10.f۱۱۲۷۶j = r11     // Catch: java.lang.Throwable -> L1b
            r10.f۱۱۲۷۴h = r1     // Catch: java.lang.Throwable -> L1b
            r10.f۱۱۲۷۵i = r3     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r6 = r1.a(r10)     // Catch: java.lang.Throwable -> L1b
            if (r6 != r0) goto L4f
            return r0
        L4f:
            r9 = r6
            r6 = r11
            r11 = r9
        L52:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1b
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1b
            if (r11 == 0) goto L7d
            r1.c()     // Catch: java.lang.Throwable -> L1b
            android.content.Context r11 = r10.f۱۱۲۸۱o     // Catch: java.lang.Throwable -> L1b
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1b
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1b
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1b
            r10.f۱۱۲۷۶j = r6     // Catch: java.lang.Throwable -> L1b
            r10.f۱۱۲۷۴h = r1     // Catch: java.lang.Throwable -> L1b
            r10.f۱۱۲۷۵i = r2     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r11 = r6.c(r7, r10)     // Catch: java.lang.Throwable -> L1b
            if (r11 != r0) goto L19
            return r0
        L7d:
            r5.unregisterContentObserver(r4)
            Y1.n r11 = Y1.n.f۶۷۷۲a
            return r11
        L83:
            r5.unregisterContentObserver(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۶۵t0.j1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
