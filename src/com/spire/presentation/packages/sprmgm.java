package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprfzl;
import com.spire.presentation.packages.sprgen;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprjfn;
import com.spire.presentation.packages.sprjii;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprmbm;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprpnn;
import com.spire.presentation.packages.sprpzz;
import com.spire.presentation.packages.sprrcm;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtfm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprycn;
import java.io.IOException;

public class sprmgm {
   private sprrcm spr_u00B6_;
   private sprrvm spr_u201C_;
   private sprddm spr_u2018_;
   private static final sprszm[] spr_u2020_;
   private sprnbm spr_u2026_;
   private sprktm spr_u203C_ = new sprktm(1L);
   private sprrcm spr_u201D_ = null;
   private sprhgm spr_u2031_ = null;

   public void spr_u254B__u2501_/* $VF was: spr╋━ */(sprktm sprktm, sprrcm sprrcm, sprhgm sprhgm) {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprktm);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprrcm);
      if (sprhgm != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprhgm);
      }

      this.spr_u252E__u2500_/* $VF was: spr┮─ */(new sprcen(sprrvm));
   }

   public void spr_u222C__u2501_/* $VF was: spr∬━ */(sprgen sprgen) {
      this.spr_u00B6_ = new sprrcm(sprgen);
   }

   public sprszm spr_u3180__u2500_/* $VF was: sprㆀ─ */() {
      if (this.spr_u2018_ != null) {
         throw new IllegalStateException(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("flrktq`wp%fmzpya5kzq5gp%f`a%|k5Ug`AGFFpwaI|va%r`{`gdajg"));
      } else if (this.spr_u2026_ != null && this.spr_u00B6_ != null) {
         return this.spr_u232C__u2501_/* $VF was: spr⌬━ */();
      } else {
         throw new IllegalStateException(
            sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z2@}U1X}Y<Z9U)[/M}R4Q1P.\u0014.Q)\u00144Z}bo\u0014\rF8`\u001fg\u001eQ/@\u0011].@}S8Z8F<@2F")
         );
      }
   }

   public void spr_u257E__u2500_/* $VF was: spr╾─ */(sprddm sprddm) {
      this.spr_u2018_ = sprddm;
   }

   public void spr_u252F__u2500_/* $VF was: spr┯─ */(sprktm sprktm, sprgen sprgen, int i) {
      this.spr_u2553__u2500_/* $VF was: spr╓─ */(sprktm, new sprrcm(sprgen), i);
   }

   public sprmgm() {
      this.spr_u201C_ = new sprrvm();
   }

   public void spr_u2120__u2476_/* $VF was: spr℠⑶ */(sprnbm sprnbm) {
      this.spr_u2026_ = sprnbm;
   }

   public sprtfm spr_u2102__u21A0_/* $VF was: sprℂ↠ */() {
      if (this.spr_u2018_ != null && this.spr_u2026_ != null && this.spr_u00B6_ != null) {
         return new sprtfm(this.spr_u232C__u2501_/* $VF was: spr⌬━ */());
      } else {
         throw new IllegalStateException(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("kzq5dyi5htkqdajg|5c|`yaf%f`a%|k5S'%AGFFpwaI|va%r`{`gdajg"));
      }
   }

   public void spr_u252E__u2500_/* $VF was: spr┮─ */(sprszm sprszm) {
      this.spr_u201C_.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprszm);
   }

   public void spr_u322C__u20DD__u2500_/* $VF was: spr㈬⃝─ */(sprktm sprktm, sprrcm sprrcm, int i, sprjfn sprjfn) {
      if (i != 0) {
         sprrvm sprrvm = new sprrvm(2);
         sprjfn sprjfnx;
         if (i < spr_u2020_.length) {
            if (i < 0) {
               throw new IllegalArgumentException(
                  new StringBuilder().insert(0, sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("4Z+U1]9\u0014/Q<G2Z}B<X(Qg\u0014")).append(i).toString()
               );
            }

            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(spr_u2020_[i]);
            sprjfnx = sprjfn;
         } else {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(spr_u2022__u21AE_/* $VF was: spr•↮ */(i));
            sprjfnx = sprjfn;
         }

         if (sprjfnx != null) {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(spr_u2595__u2500_/* $VF was: spr▕─ */(sprjfn));
         }

         this.spr_u3020__u2500_/* $VF was: spr〠─ */(sprktm, sprrcm, new sprcen(sprrvm));
      } else if (sprjfn != null) {
         this.spr_u3020__u2500_/* $VF was: spr〠─ */(sprktm, sprrcm, new sprcen(spr_u2595__u2500_/* $VF was: spr▕─ */(sprjfn)));
      } else {
         this.spr_u254B__u2501_/* $VF was: spr╋━ */(sprktm, sprrcm, null);
      }
   }

   static {
      sprszm[] asprszm = new sprszm[11];
      boolean flag = true;
      spr_u2020_ = asprszm;
      spr_u2020_[0] = spr_u2022__u21AE_/* $VF was: spr•↮ */(0);
      spr_u2020_[1] = spr_u2022__u21AE_/* $VF was: spr•↮ */(1);
      spr_u2020_[2] = spr_u2022__u21AE_/* $VF was: spr•↮ */(2);
      spr_u2020_[3] = spr_u2022__u21AE_/* $VF was: spr•↮ */(3);
      spr_u2020_[4] = spr_u2022__u21AE_/* $VF was: spr•↮ */(4);
      spr_u2020_[5] = spr_u2022__u21AE_/* $VF was: spr•↮ */(5);
      spr_u2020_[6] = spr_u2022__u21AE_/* $VF was: spr•↮ */(6);
      spr_u2020_[7] = spr_u2022__u21AE_/* $VF was: spr•↮ */(7);
      spr_u2020_[8] = spr_u2022__u21AE_/* $VF was: spr•↮ */(8);
      spr_u2020_[9] = spr_u2022__u21AE_/* $VF was: spr•↮ */(9);
      spr_u2020_[10] = spr_u2022__u21AE_/* $VF was: spr•↮ */(10);
   }

   public void spr_u253D__u2501_/* $VF was: spr┽━ */(sprhgm sprhgm) {
      this.spr_u2031_ = sprhgm;
   }

   public void spr_u2541__u2501_/* $VF was: spr╁━ */(sprmbm sprmbm) {
      this.spr_u253D__u2501_/* $VF was: spr┽━ */(sprhgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmbm));
   }

   public void spr_u203B__u2501_/* $VF was: spr※━ */(sprgen sprgen) {
      this.spr_u201D_ = new sprrcm(sprgen);
   }

   public void spr_u250D__u2501_/* $VF was: spr┍━ */(sprrcm sprrcm) {
      this.spr_u00B6_ = sprrcm;
   }

   public void spr_u2553__u2500_/* $VF was: spr╓─ */(sprktm sprktm, sprrcm sprrcm, int i) {
      this.spr_u322C__u20DD__u2500_/* $VF was: spr㈬⃝─ */(sprktm, sprrcm, i, null);
   }

   /** @deprecated */
   public void spr_u250E__u2500_/* $VF was: spr┎─ */(sprjii sprjii) {
      this.spr_u2026_ = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprjii.spr_u201C_/* $VF was: spr“ */());
   }

   public void spr_u201D__u2476_/* $VF was: spr”⑶ */(sprrcm sprrcm) {
      this.spr_u201D_ = sprrcm;
   }

   private static sprszm spr_u2022__u21AE_(int arg0) {
      sprrvm var1 = new sprrvm(2);
      sprfzl var2 = sprfzl.spr_u2501__u2013_(arg0);

      try {
         var1.spr_u2153__u2502_(sprrdm.spr_u222E_);
         var1.spr_u2153__u2502_(new sprfvg(var2.spr_u2018_()));
      } catch (IOException var4) {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprpnn.spr_u2156__u201C_("pwgjg%pkvjql{b5wpdfj{?5")).append(var4).toString());
      }

      return new sprcen(var1);
   }

   private /* synthetic */ sprszm spr_u232C__u2501_() {
        sprrvm sprrvm2 = new sprrvm(7);
        sprmgm sprmgm2 = this;
        sprrvm2.spr_u2153__u2502_((sprco)sprmgm2.spr_u203C_);
        if (sprmgm2.spr_u2018_ != null) {
            sprrvm2.spr_u2153__u2502_((sprco)this.spr_u2018_);
        }
        sprrvm sprrvm3 = sprrvm2;
        sprmgm sprmgm3 = this;
        sprrvm3.spr_u2153__u2502_((sprco)sprmgm3.spr_u2026_);
        sprrvm3.spr_u2153__u2502_((sprco)sprmgm3.spr_u00B6_);
        if (this.spr_u201D_ != null) {
            sprrvm2.spr_u2153__u2502_((sprco)this.spr_u201D_);
        }
        if (this.spr_u201C_.spr_u2339_() != 0) {
            sprrvm2.spr_u2153__u2502_((sprco)new sprcen(this.spr_u201C_));
        }
        if (this.spr_u2031_ != null) {
            sprrvm2.spr_u2153__u2502_((sprco)new sprycn(0, (sprco)this.spr_u2031_));
        }
        return new sprcen(sprrvm2);
    }

   private /* synthetic */ void spr_u3020__u2500_(sprktm arg0, sprrcm arg1, sprszm arg2) {
        sprrvm sprrvm2;
        sprrvm sprrvm3 = sprrvm2 = new sprrvm(3);
        sprrvm3.spr_u2153__u2502_((sprco)arg0);
        sprrvm3.spr_u2153__u2502_((sprco)arg1);
        if (arg2 != null) {
            sprrvm2.spr_u2153__u2502_((sprco)arg2);
        }
        this.spr_u252E__u2500_((sprszm)new sprcen(sprrvm2));
    }

   private static /* synthetic */ sprszm spr_u2595__u2500_(sprjfn arg0) {
        sprrvm sprrvm2 = new sprrvm(2);
        try {
            sprrvm sprrvm3 = sprrvm2;
            sprrvm3.spr_u2153__u2502_((sprco)sprrdm.spr_u232B_);
            sprrvm sprrvm4 = sprrvm2;
            sprrvm3.spr_u2153__u2502_((sprco)new sprfvg(arg0.spr_u2018_()));
            return new sprcen(sprrvm2);
        }
        catch (IOException iOException) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprpzz.spr_u2156__u201C_((String)"Q/F2F}Q3W2P4Z:\u0014/Q<G2Zg\u0014")).append(iOException).toString());
        }
    }
}
