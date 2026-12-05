package Z1;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC۰۴۴۰f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۴۰h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۶۸۴۱i;

    public E(List list) {
        this.f۶۸۴۱i = list;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        switch (this.f۶۸۴۰h) {
            case 0:
                return ((List) this.f۶۸۴۱i).size();
            default:
                return ((p۰۷۱u2.d) this.f۶۸۴۱i).f۱۱۶۱۳a.groupCount() + 1;
        }
    }

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f۶۸۴۰h) {
            case 1:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i3) {
        switch (this.f۶۸۴۰h) {
            case 0:
                if (i3 >= 0 && i3 <= o.R(this)) {
                    return ((List) this.f۶۸۴۱i).get(o.R(this) - i3);
                }
                StringBuilder sbL = A.k.l(i3, "Element index ", " must be in range [");
                sbL.append(new p۰۶۰r2.d(0, o.R(this), 1));
                sbL.append("].");
                throw new IndexOutOfBoundsException(sbL.toString());
            default:
                String strGroup = ((p۰۷۱u2.d) this.f۶۸۴۱i).f۱۱۶۱۳a.group(i3);
                return strGroup == null ? "" : strGroup;
        }
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f۶۸۴۰h) {
            case 1:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f۶۸۴۰h) {
            case 0:
                return new R.z(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f۶۸۴۰h) {
            case 1:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public ListIterator listIterator() {
        switch (this.f۶۸۴۰h) {
            case 0:
                return new R.z(this, 0);
            default:
                return super.listIterator();
        }
    }

    public E(p۰۷۱u2.d dVar) {
        this.f۶۸۴۱i = dVar;
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public ListIterator listIterator(int i3) {
        switch (this.f۶۸۴۰h) {
            case 0:
                return new R.z(this, i3);
            default:
                return super.listIterator(i3);
        }
    }
}
