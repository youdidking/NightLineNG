package p۰۲۲g1;

import Y1.n;
import c2.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۳۸l.H;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: g1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۶۷g extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Iterator f۸۴۰۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۸۴۰۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۸۴۰۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f۸۴۰۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ List f۸۴۰۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f۸۴۰۶m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۶۷g(List list, ArrayList arrayList, d dVar) {
        super(2, dVar);
        this.f۸۴۰۵l = list;
        this.f۸۴۰۶m = arrayList;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۵۶۷g r3 = new C۰۵۶۷g(this.f۸۴۰۵l, (ArrayList) this.f۸۴۰۶m, dVar);
        r3.f۸۴۰۴k = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۵۶۷g) create(obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Iterator it;
        List list;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۴۰۳j;
        if (i3 == 0) {
            Y0.d.T(obj);
            obj = this.f۸۴۰۴k;
            it = this.f۸۴۰۵l.iterator();
            list = this.f۸۴۰۶m;
        } else if (i3 == 1) {
            Object obj2 = this.f۸۴۰۲i;
            Iterator it2 = this.f۸۴۰۱h;
            List list2 = (List) this.f۸۴۰۴k;
            Y0.d.T(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C۰۵۶۶f(1, null));
                this.f۸۴۰۴k = list2;
                this.f۸۴۰۱h = it2;
                this.f۸۴۰۲i = null;
                this.f۸۴۰۳j = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f۸۴۰۱h;
            list = (List) this.f۸۴۰۴k;
            Y0.d.T(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        H.h(it.next());
        this.f۸۴۰۴k = list;
        this.f۸۴۰۱h = it;
        this.f۸۴۰۲i = obj;
        this.f۸۴۰۳j = 1;
        throw null;
    }
}
