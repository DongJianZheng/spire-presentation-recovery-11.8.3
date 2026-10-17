/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprclja;
import com.spire.presentation.packages.sprctja;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprero;
import com.spire.presentation.packages.sprfkja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprgjy;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprixo;
import com.spire.presentation.packages.sprjso;
import com.spire.presentation.packages.sprjuja;
import com.spire.presentation.packages.sprnsp;
import com.spire.presentation.packages.sprpnja;
import com.spire.presentation.packages.sprrso;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprvyo;
import com.spire.presentation.packages.sprwmaa;
import com.spire.presentation.packages.sprzro;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@sprtea
public class sprcyo {
    private boolean spr_u2020_;
    private int spr_u2026_;
    private sprctja spr_u203C_;
    private sprgmja spr_u201D_;
    private int spr_u2031_;

    private static /* synthetic */ sprvkja spr_u2587__u2517_(sprvkja arg0) {
        arg0 = sprcyo.spr_u258F__u251A_(arg0);
        arg0 = sprzro.spr_u250E__u251B_().spr_u00AC__u251C_(arg0);
        arg0 = new sprixo().spr_u00AC__u251C_(arg0);
        return arg0;
    }

    private static /* synthetic */ sprctja spr_u2556__u2517_(int arg0, boolean arg1) {
        sprjuja sprjuja2 = new sprjuja(sprfkja.spr_u00A9_, sprcyo.spr_u2538__u2517_(arg0));
        if (arg1) {
            sprctja sprctja2 = new sprctja(2);
            sprctja2.spr_u2544__u2022_()[0] = new sprjuja(sprfkja.spr_u201C_, 18);
            sprctja2.spr_u2544__u2022_()[1] = sprjuja2;
            return sprctja2;
        }
        sprctja sprctja3 = new sprctja();
        sprctja3.spr_u2544__u2022_()[0] = sprjuja2;
        return sprctja3;
    }

    private static /* synthetic */ sprvkja spr_u257B__u2517_(int arg0, sprvkja arg1) {
        switch (arg0) {
            case 0: {
                boolean bl = sprnsp.spr_u253B__u252A_();
                if (bl || arg1.spr_u2582__u2517_() == 196865) break;
                arg1 = new sprjso().spr_u2247__u251C_(arg1);
                return arg1;
            }
            case 1: {
                arg1 = sprcyo.spr_u2587__u2517_(arg1);
                return arg1;
            }
            default: {
                throw new IllegalArgumentException(sprgjy.spr_u2156__u201C_((String)"\u0015{7{(\u007f1\u007f7:+{(\u007f\u007f:'s+{7s?{1s*t\b\u007f1r*~"));
            }
        }
        return arg1;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static /* synthetic */ sprvkja spr_u233A__u2517_(sprvkja arg0, int arg1, int arg2) {
        switch (arg1) {
            case 3: 
            case 4: {
                return sprcyo.spr_u257B__u2517_(arg2, arg0);
            }
        }
        return arg0;
    }

    public void spr_u215D__u2122_() {
        if (this.spr_u2020_ && this.spr_u201D_ != null) {
            this.spr_u201D_.dispose();
            this.spr_u201D_ = null;
        }
    }

    public void spr_u2242__u2517_(sprvyo arg0) {
        sprcyo sprcyo2 = this;
        sprvkja sprvkja2 = sprcyo.spr_u233A__u2517_(arg0.spr_u25D0__u251A_(), sprcyo2.spr_u2026_, sprcyo2.spr_u2031_);
        sprcyo sprcyo3 = this;
        sprcyo3.spr_u203C_.spr_u2544__u2022_()[0] = new sprjuja(this.spr_u203C_.spr_u2544__u2022_()[0].spr_u25A1__u215B_(), 23);
        sprcyo3.spr_u201D_.spr_u2551__u2339__uFEFF__u2014_((sprgmja)sprvkja2, this.spr_u203C_);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static /* synthetic */ int spr_u2538__u2517_(int arg0) {
        switch (arg0) {
            case 1: {
                return 6;
            }
            case 2: {
                return 5;
            }
            case 5: {
                return 2;
            }
            case 3: {
                return 3;
            }
            case 4: {
                return 4;
            }
        }
        throw new IllegalArgumentException(sprwmaa.spr_u2156__u201C_((String)"$|\u0006|\u0019x\u0000x\u0006=\u001a|\u0019xN=\u0017r\u0019m\u0006x\u0007n\u001dr\u001a"));
    }

    public void spr_u2546__u2517_(sprvkja arg0, spreen arg1, int arg2, int arg3, boolean arg4) {
        sprcyo sprcyo2 = this;
        sprcyo sprcyo3 = this;
        this.spr_u2026_ = arg2;
        sprcyo3.spr_u2031_ = arg3;
        sprcyo3.spr_u201D_ = sprcyo.spr_u233A__u2517_(arg0, arg2, arg3);
        sprpnja sprpnja2 = sprrso.spr_u258C__u251B_((sprclja)sprclja.spr_u2594__u2339__uFEFF__u2014_());
        sprcyo2.spr_u203C_ = sprcyo.spr_u2556__u2517_(arg2, arg4);
        sprcyo2.spr_u201D_.spr_u2553__u233A__uFEFF__u2014_(arg1, sprpnja2, this.spr_u203C_);
        sprcyo2.spr_u2020_ = sprcyo2.spr_u201D_ != arg0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ sprvkja spr_u258F__u251A_(sprvkja arg0) {
        sprvkja sprvkja2;
        block4: {
            if (arg0.spr_u2582__u2517_() == 137224 || arg0.spr_u2582__u2517_() == 2498570 || arg0.spr_u2582__u2517_() == 2498570) {
                return arg0;
            }
            sprvkja2 = new sprvkja(arg0.spr_u222B__u00AC_(), arg0.spr_u2525__uFEFF__u2014_(), 2498570);
            sprvkja2.spr_u215F__u2517_(arg0.spr_u2026__u2513_(), arg0.spr_u2544__u250F_());
            sprfrja sprfrja2 = sprero.spr_u2592__u251A_((sprgmja)sprvkja2);
            try {
                sprfrja2.spr_u2504__u2339__uFEFF__u2014_((sprgmja)arg0, 0, 0);
                if (sprfrja2 == null) break block4;
            }
            catch (Throwable throwable) {
                if (sprfrja2 != null) {
                    sprfrja2.dispose();
                }
                throw throwable;
            }
            sprfrja2.dispose();
            return sprvkja2;
        }
        return sprvkja2;
    }

    public void spr_u250E__u2517_() {
        sprcyo sprcyo2 = this;
        sprcyo2.spr_u203C_.spr_u2544__u2022_()[0] = new sprjuja(this.spr_u203C_.spr_u2544__u2022_()[0].spr_u25A1__u215B_(), 20);
        sprcyo2.spr_u201D_.spr_u233E__u2517_(this.spr_u203C_);
    }
}

