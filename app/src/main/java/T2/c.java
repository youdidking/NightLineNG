package T2;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۵۰۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f۶۵۰۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f۶۵۰۵c;

    public c(f fVar) {
        this.f۶۵۰۳a = 0;
        this.f۶۵۰۴b = fVar;
        this.f۶۵۰۵c = new LinkedList();
    }

    @Override // T2.g
    public final M2.e a() {
        switch (this.f۶۵۰۳a) {
            case 0:
                f fVar = this.f۶۵۰۴b;
                boolean zC = ((X2.c) fVar.f۶۵۱۳a).c(22);
                LinkedList linkedList = (LinkedList) this.f۶۵۰۵c;
                X2.b bVar = fVar.f۶۵۱۳a;
                if (zC) {
                    linkedList.add((Y2.e) ((X2.c) bVar).j());
                    return a();
                }
                if (((X2.c) bVar).c(15, 20, 3)) {
                    fVar.f۶۵۱۷e = new c(fVar, linkedList);
                    return f.a(fVar, ((X2.c) bVar).l().f۶۷۸۶a);
                }
                if (!linkedList.isEmpty()) {
                    return f.b(fVar, (Y2.e) linkedList.remove(0));
                }
                fVar.f۶۵۱۵c.c(new b(fVar, 1));
                return fVar.e(true, true);
            default:
                List list = this.f۶۵۰۵c;
                boolean zIsEmpty = list.isEmpty();
                f fVar2 = this.f۶۵۰۴b;
                return !zIsEmpty ? f.b(fVar2, (Y2.e) list.remove(0)) : new b(fVar2, 1).a();
        }
    }

    public c(f fVar, List list) {
        this.f۶۵۰۳a = 1;
        this.f۶۵۰۴b = fVar;
        this.f۶۵۰۵c = list;
    }
}
