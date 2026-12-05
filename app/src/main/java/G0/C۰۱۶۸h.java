package G0;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import H.Y0;
import java.util.List;
import java.util.concurrent.CancellationException;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۸۰w;

/* JADX INFO: renamed from: G0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۶۸h implements Y0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f۲۴۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K f۲۴۲۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۱۷۲l f۲۴۲۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p۰۴۱l2.c f۲۴۲۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C۰۱۶۲b f۲۴۲۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۴۳۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۲۴۳۱n = true;

    public C۰۱۶۸h(List list, Object obj, K k2, C۰۱۷۲l r4, p۰۴۱l2.c cVar, C۰۱۶۲b r6) {
        this.f۲۴۲۵h = list;
        this.f۲۴۲۶i = k2;
        this.f۲۴۲۷j = r4;
        this.f۲۴۲۸k = cVar;
        this.f۲۴۲۹l = r6;
        this.f۲۴۳۰m = C۰۱۸۱d.O(obj, X.f۲۷۲۶m);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0036, B:28:0x006a, B:30:0x0078), top: B:56:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0036, B:28:0x006a, B:30:0x0078), top: B:56:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d A[Catch: all -> 0x0059, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:35:0x009d, B:37:0x00ab, B:40:0x00c7, B:20:0x0050), top: B:54:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7 A[Catch: all -> 0x0059, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:35:0x009d, B:37:0x00ab, B:40:0x00c7, B:20:0x0050), top: B:54:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0076 -> B:45:0x00dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00da -> B:44:0x00db). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(c2.d r18) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: G0.C۰۱۶۸h.b(c2.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(F f3, c2.d dVar) {
        C۰۱۶۶f r3;
        if (dVar instanceof C۰۱۶۶f) {
            r3 = (C۰۱۶۶f) dVar;
            int i3 = r3.f۲۴۲۱k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۲۴۲۱k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۱۶۶f(this, dVar);
            }
        } else {
            r3 = new C۰۱۶۶f(this, dVar);
        }
        Object objA = r3.f۲۴۱۹i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۲۴۲۱k;
        Object obj = null;
        try {
            if (i4 == 0) {
                Y0.d.T(objA);
                C۰۱۶۷g r8 = new C۰۱۶۷g(this, f3, null);
                r3.f۲۴۱۸h = f3;
                r3.f۲۴۲۱k = 1;
                objA = AbstractC۰۸۸۳z.A(15000L, r8, r3);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f3 = r3.f۲۴۱۸h;
                Y0.d.T(objA);
            }
            obj = objA;
            return obj;
        } catch (CancellationException e3) {
            if (AbstractC۰۸۸۳z.o(r3.getContext())) {
                return obj;
            }
            throw e3;
        } catch (Exception e4) {
            InterfaceC۰۸۸۰w r4 = (InterfaceC۰۸۸۰w) r3.getContext().O(C۰۸۷۹v.f۱۱۷۶۱h);
            if (r4 == null) {
                return obj;
            }
            r4.z(r3.getContext(), new IllegalStateException("Unable to load font " + f3, e4));
            return obj;
        }
    }

    @Override // H.Y0
    public final Object getValue() {
        return this.f۲۴۳۰m.getValue();
    }
}
