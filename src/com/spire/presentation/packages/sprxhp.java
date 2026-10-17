/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbko;
import com.spire.presentation.packages.sprcop;
import com.spire.presentation.packages.spremn;
import com.spire.presentation.packages.sprfdp;
import com.spire.presentation.packages.sprfzo;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprhhp;
import com.spire.presentation.packages.sprhsp;
import com.spire.presentation.packages.sprjzo;
import com.spire.presentation.packages.sprpon;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprqjn;
import com.spire.presentation.packages.sprrpp;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtvp;
import com.spire.presentation.packages.sprvqo;
import com.spire.presentation.packages.sprxln;
import com.spire.presentation.packages.sprxsp;
import com.spire.presentation.packages.sprxxy;
import java.util.Iterator;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@sprtea
public final class sprxhp {
    private boolean spr_u2020_;
    private boolean spr_u2026_;
    private sprtvp spr_u203C_;
    private sprhhp spr_u201D_;
    private sprrpp spr_u2031_;

    public sprxln spr_u2243__u251F_(int arg0) {
        sprxhp sprxhp2 = this;
        return sprxhp2.spr_u2532__u251F_(sprxhp.spr_u2547__u251F_(sprxhp2.spr_u201D_.spr_u251E__u2510_(), arg0));
    }

    private static /* synthetic */ sprhhp spr_u25A1__u251F_(sprfzo arg0, float arg1) {
        return new sprhhp(arg1, arg0.spr_u2156__u00AE_(), arg0);
    }

    public sprxhp(sprhhp arg0, sprpon[] arg1, boolean arg2, boolean arg3) {
        this(arg0, sprxhp.spr_u2518__u251F_(arg1), arg2, arg3);
    }

    private /* synthetic */ sprrpp spr_u2516__u251F_() {
        sprrpp sprrpp2 = null;
        sprxhp sprxhp2 = this;
        if (!sprxhp2.spr_u3004__u251F_(sprxhp2.spr_u201D_.spr_u251E__u2510_())) {
            sprxhp sprxhp3 = this;
            sprrpp2 = sprxhp3.spr_u2584__u251F_(sprfdp.spr_u253D__u2527_((sprhhp)this.spr_u201D_, (String)sprxhp3.spr_u2523__u00AC_()));
        }
        if (sprrpp2 == null) {
            sprrpp2 = this.spr_u224B__u251F_();
        }
        return sprrpp2;
    }

    public sprxhp(sprfzo arg0, float arg1, sprtvp arg2, boolean arg3, boolean arg4) {
        this(sprxhp.spr_u25A1__u251F_(arg0, arg1), arg2, arg3, arg4);
    }

    private static /* synthetic */ sprtvp spr_u21C6__u251F_(sprvqo arg0) {
        int n;
        sprtvp sprtvp2 = new sprtvp(arg0.spr_u2153__u251D_().spr_u2593__u00AC_());
        int n2 = n = 0;
        while (n2 < arg0.spr_u2153__u251D_().spr_u2593__u00AC_()) {
            sprtvp2.spr_u2554__u00B6_(arg0.spr_u2153__u251D_().spr_u2153__u2326_(n++));
            n2 = n;
        }
        return sprtvp2;
    }

    private /* synthetic */ sprrpp spr_u2584__u251F_(sprrpp arg0) {
        sprhsp sprhsp2;
        if (arg0 == null) {
            return null;
        }
        sprrpp sprrpp2 = new sprrpp(arg0.spr_u2593__u00AC_());
        sprhsp sprhsp3 = sprhsp2 = arg0.spr_u222D__u00AC_();
        while (sprhsp3.spr_u258A__u00AC_()) {
            sprxln sprxln2 = (sprxln)sprhsp2.spr_u2327__u2521_();
            int n = sprhsp2.spr_u2594__u2521_();
            int n2 = sprxhp.spr_u2547__u251F_(this.spr_u201D_.spr_u251E__u2510_(), n);
            if (this.spr_u2020_) {
                sprxln2 = spremn.spr_u215F__u250A_((sprxln)sprxln2, (boolean)false);
            }
            if (this.spr_u2026_) {
                sprxln2 = sprbko.spr_u2503__u2519_((sprxln)sprxln2);
            }
            sprrpp2.spr_u222F__u2506_(n2, (Object)sprxln2);
            sprhsp3 = sprhsp2;
        }
        return sprrpp2;
    }

    private /* synthetic */ sprxhp(sprhhp arg0, sprtvp arg1, boolean arg2, boolean arg3) {
        sprxhp sprxhp2 = this;
        sprxhp sprxhp3 = this;
        sprxhp3.spr_u201D_ = arg0;
        sprxhp3.spr_u2020_ = arg2;
        this.spr_u2026_ = arg3;
        sprxhp2.spr_u203C_ = arg1;
        sprxhp2.spr_u2031_ = this.spr_u2516__u251F_();
    }

    private /* synthetic */ String spr_u2523__u00AC_() {
        StringBuilder stringBuilder = new StringBuilder(this.spr_u203C_.spr_u2593__u00AC_());
        int n = 0;
        int n2 = this.spr_u203C_.spr_u2593__u00AC_();
        int n3 = n;
        while (n3 < n2) {
            int n4 = this.spr_u203C_.spr_u2534_(n);
            sprxhp sprxhp2 = this;
            sprghha.spr_u2018__u21C6__uFEFF__u2014_((StringBuilder)stringBuilder, (String)sprxsp.spr_u253A__u252A_((int)sprxhp2.spr_u250A__u251F_(sprxhp2.spr_u201D_.spr_u251E__u2510_(), n4)));
            n3 = ++n;
        }
        return stringBuilder.toString();
    }

    private /* synthetic */ int spr_u250A__u251F_(sprfzo arg0, int arg1) {
        return arg0.spr_u2440__u2506_().spr_u251A__u251C_(arg1).spr_u2030__u00A9_();
    }

    public sprxhp(sprfzo arg0, float arg1, String arg2, boolean arg3, boolean arg4) {
        this(sprxhp.spr_u25A1__u251F_(arg0, arg1), sprxhp.spr_u21A0__u251F_(arg0, arg2), arg3, arg4);
    }

    private static /* synthetic */ sprtvp spr_u21A0__u251F_(sprfzo arg0, String arg1) {
        sprtvp sprtvp2 = new sprtvp(arg1.length());
        Iterator iterator = new sprcop(arg1).iterator();
        while (iterator.hasNext()) {
            int n = (Integer)iterator.next();
            int n2 = sprxhp.spr_u2547__u251F_(arg0, n);
            if (sprtvp2.spr_u2534__u2522_(n2)) continue;
            sprtvp2.spr_u2554__u00B6_(n2);
        }
        return sprtvp2;
    }

    private static /* synthetic */ int spr_u2547__u251F_(sprfzo arg0, int arg1) {
        return arg0.spr_u2440__u2506_().spr_u2555__u2524_(arg1).spr_u2520__u2507_();
    }

    private /* synthetic */ void spr_u222D__u251F_(sprxln arg0, float arg1) {
        float f = 20480.0f;
        sprqgp sprqgp2 = new sprqgp();
        float f2 = arg1 / f;
        sprqgp sprqgp3 = sprqgp2;
        float f3 = f2;
        sprqgp3.spr_u2539__u2520_(f3, f3);
        arg0.spr_u250C__u00AC_(sprqgp3);
    }

    private /* synthetic */ boolean spr_u3004__u251F_(sprfzo arg0) {
        return !sprxxy.spr_u2156__u201C_((String)"X\u0010W7u{O\u0014").equals(arg0.spr_u2543__u250E_());
    }

    private static /* synthetic */ sprtvp spr_u2518__u251F_(sprpon[] arg0) {
        int n;
        sprtvp sprtvp2 = new sprtvp(arg0.length);
        int n2 = n = 0;
        while (n2 < arg0.length) {
            int n3;
            sprqjn[] sprqjnArray = arg0[n].spr_u2440__u2506_();
            int n4 = sprqjnArray.length;
            int n5 = n3 = 0;
            while (n5 < n4) {
                sprqjn sprqjn2 = sprqjnArray[n3];
                if (!sprtvp2.spr_u2534__u2522_(sprqjn2.spr_u257C__u2507_())) {
                    sprtvp2.spr_u2554__u00B6_(sprqjn2.spr_u257C__u2507_());
                }
                n5 = ++n3;
            }
            n2 = ++n;
        }
        return sprtvp2;
    }

    private /* synthetic */ sprrpp spr_u224B__u251F_() {
        sprrpp sprrpp2 = new sprjzo().spr_u250D__u251C_(this.spr_u201D_.spr_u251E__u2510_(), this.spr_u203C_);
        int n = 0;
        int n2 = this.spr_u203C_.spr_u2593__u00AC_();
        int n3 = n;
        while (n3 < n2) {
            int n4 = this.spr_u203C_.spr_u2534_(n);
            if (sprrpp2.spr_u252B__u2529_(n4)) {
                sprxln sprxln2 = (sprxln)sprrpp2.spr_u2534_(n4);
                if (this.spr_u2020_) {
                    sprxln2 = spremn.spr_u215F__u250A_((sprxln)sprxln2, (boolean)false);
                }
                if (this.spr_u2026_) {
                    sprxln2 = sprbko.spr_u2503__u2519_((sprxln)sprxln2);
                }
                this.spr_u222D__u251F_(sprxln2, this.spr_u201D_.spr_u00AC__u2519_());
                sprrpp2.spr_u222F__u2506_(n4, (Object)sprxln2);
            }
            n3 = ++n;
        }
        return sprrpp2;
    }

    public sprxhp(sprhhp arg0, String arg1, boolean arg2, boolean arg3) {
        this(arg0, sprxhp.spr_u21A0__u251F_(arg0.spr_u251E__u2510_(), arg1), arg2, arg3);
    }

    public sprxln spr_u2532__u251F_(int arg0) {
        sprxln sprxln2 = (sprxln)this.spr_u2031_.spr_u2534_(arg0);
        if (sprxln2 == null) {
            return null;
        }
        return sprxln2.spr_u322E__u20DE__u2013_();
    }

    public sprxhp(sprvqo arg0, float arg1, boolean arg2, boolean arg3) {
        this(sprxhp.spr_u25A1__u251F_(arg0.spr_u251E__u2510_(), arg1), sprxhp.spr_u21C6__u251F_(arg0), arg2, arg3);
    }
}

