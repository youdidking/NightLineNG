package p۰۸۴y0;

import Y1.n;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import c2.d;
import java.util.function.Consumer;
import p۰۰۱a0.K;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۱۷۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f۱۲۱۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ScrollCaptureSession f۱۲۱۷۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Rect f۱۲۱۷۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Consumer f۱۲۱۷۹l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, d dVar) {
        super(2, dVar);
        this.f۱۲۱۷۶i = fVar;
        this.f۱۲۱۷۷j = scrollCaptureSession;
        this.f۱۲۱۷۸k = rect;
        this.f۱۲۱۷۹l = consumer;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new b(this.f۱۲۱۷۶i, this.f۱۲۱۷۷j, this.f۱۲۱۷۸k, this.f۱۲۱۷۹l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۱۷۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            ScrollCaptureSession scrollCaptureSession = this.f۱۲۱۷۷j;
            Rect rect = this.f۱۲۱۷۸k;
            N0.i iVar = new N0.i(rect.left, rect.top, rect.right, rect.bottom);
            this.f۱۲۱۷۵h = 1;
            obj = f.a(this.f۱۲۱۷۶i, scrollCaptureSession, iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        this.f۱۲۱۷۹l.accept(K.z((N0.i) obj));
        return n.f۶۷۷۲a;
    }
}
