/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.spreb;
import com.spire.presentation.packages.spreed;
import com.spire.presentation.packages.sprelb;
import com.spire.presentation.packages.sprfld;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprqid;
import com.spire.presentation.packages.sprrlb;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruj;
import com.spire.presentation.packages.sprunb;
import com.spire.presentation.packages.sprwmd;
import com.spire.presentation.packages.sprwtb;
import com.spire.presentation.packages.sprzra;
import java.math.BigInteger;
import java.security.SecureRandom;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprkrc
implements spruj {
    private SecureRandom spr_u203C_;
    private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
    private sprfld spr_u2031_;

    public void spr_u2510_(boolean arg0, sprt arg1) {
        if (arg0) {
            sprkrc sprkrc2;
            if (arg1 instanceof spraed) {
                spraed spraed2 = (spraed)arg1;
                sprkrc2 = this;
                this.spr_u203C_ = spraed2.spr_u257D__u2046_();
                arg1 = spraed2.spr_u25D1_();
            } else {
                sprkrc2 = this;
                this.spr_u203C_ = new SecureRandom();
            }
            sprkrc2.spr_u2031_ = (spreed)arg1;
            return;
        }
        this.spr_u2031_ = (sprwmd)arg1;
    }

    private static /* synthetic */ BigInteger spr_u2555__uFE34_(BigInteger arg0, SecureRandom arg1) {
        return new BigInteger(arg0.bitLength() - 1, arg1);
    }

    public BigInteger[] spr_u2476_(byte[] arg0) {
        BigInteger bigInteger;
        sprwtb sprwtb2;
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        sprwtb sprwtb3;
        sprqid sprqid2 = this.spr_u2031_.spr_u25D1_();
        sprpib sprpib2 = sprqid2.spr_u00AC__u203C_();
        sprwtb sprwtb4 = sprkrc.spr_u215C__uFE34_(sprpib2, arg0);
        if (sprwtb4.spr_u21AE_()) {
            sprwtb4 = sprpib2.spr_u2158__u2042_(spr_u201D_);
        }
        BigInteger bigInteger4 = sprqid2.spr_u2444__u00AC_();
        BigInteger bigInteger5 = ((spreed)this.spr_u2031_).spr_u2026__uFEFF__u2014_();
        spreb spreb2 = this.spr_u257D__uFE34_();
        do {
            bigInteger3 = sprkrc.spr_u2555__uFE34_(bigInteger4, this.spr_u203C_);
        } while ((sprwtb3 = spreb2.spr_u253C_(sprqid2.spr_u2584__u2020_(), bigInteger3).spr_u253D__u203C_().spr_u25A8__u203B_()).spr_u21AE_() || (bigInteger2 = sprkrc.spr_u2501__uFE34_((sprwtb2 = sprwtb4.spr_u258D__u203B_(sprwtb3)).spr_u2158__u203C_(), bigInteger4.bitLength() - 1)).signum() == 0 || (bigInteger = bigInteger2.multiply(bigInteger5).add(bigInteger3).mod(bigInteger4)).signum() == 0);
        BigInteger[] bigIntegerArray = new BigInteger[2];
        bigIntegerArray[0] = bigInteger2;
        bigIntegerArray[1] = bigInteger;
        return bigIntegerArray;
    }

    public boolean spr_u252E_(byte[] arg0, BigInteger arg1, BigInteger arg2) {
        sprrlb sprrlb2;
        if (arg1.signum() <= 0 || arg2.signum() <= 0) {
            return false;
        }
        sprqid sprqid2 = this.spr_u2031_.spr_u25D1_();
        BigInteger bigInteger = sprqid2.spr_u2444__u00AC_();
        if (arg1.compareTo(bigInteger) >= 0 || arg2.compareTo(bigInteger) >= 0) {
            return false;
        }
        sprpib sprpib2 = sprqid2.spr_u00AC__u203C_();
        sprwtb sprwtb2 = sprkrc.spr_u215C__uFE34_(sprpib2, arg0);
        if (sprwtb2.spr_u21AE_()) {
            sprwtb2 = sprpib2.spr_u2158__u2042_(spr_u201D_);
        }
        if ((sprrlb2 = sprunb.spr_u2021__u2030_((sprrlb)sprqid2.spr_u2584__u2020_(), (BigInteger)arg2, (sprrlb)((sprwmd)this.spr_u2031_).spr_u322C__u20DD_(), (BigInteger)arg1).spr_u253D__u203C_()).spr_uFE3C__u203C_()) {
            return false;
        }
        sprwtb sprwtb3 = sprwtb2.spr_u258D__u203B_(sprrlb2.spr_u25A8__u203B_());
        return sprkrc.spr_u2501__uFE34_(sprwtb3.spr_u2158__u203C_(), bigInteger.bitLength() - 1).compareTo(arg1) == 0;
    }

    private static /* synthetic */ BigInteger spr_u2501__uFE34_(BigInteger arg0, int arg1) {
        if (arg0.bitLength() > arg1) {
            arg0 = arg0.mod(spr_u201D_.shiftLeft(arg1));
        }
        return arg0;
    }

    public spreb spr_u257D__uFE34_() {
        return new sprelb();
    }

    private static /* synthetic */ sprwtb spr_u215C__uFE34_(sprpib arg0, byte[] arg1) {
        byte[] byArray = sprzra.spr_u222D__u201D_((byte[])arg1);
        sprpib sprpib2 = arg0;
        sprpib sprpib3 = arg0;
        return sprpib3.spr_u2158__u2042_(sprkrc.spr_u2501__uFE34_(new BigInteger(1, byArray), sprpib3.spr_u2588_()));
    }
}

