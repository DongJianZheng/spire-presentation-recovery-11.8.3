package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcud;
import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprjrd;
import com.spire.presentation.packages.sprmn;
import com.spire.presentation.packages.sprord;
import com.spire.presentation.packages.sprrrd;
import com.spire.presentation.packages.sprtvd;
public class sprqsd {
   private final sprcyd[] spr_u2031_;

   public int spr_u2026__u21A0_/* $VF was: spr…↠ */() {
      return this.spr_u2031_.length;
   }

   public sprord spr_u2540__u21A1_/* $VF was: spr╀↡ */(sprmn[] asprmn) {
      sprcud sprcud = new sprcud(sprjrd.spr_u2046__u21A0_/* $VF was: spr⁆↠ */(this.spr_u2031_));

      int i;
      int j;
      for (int l = i = 0; l != asprmn.length; l = ++i) {
         for (int k = j = this.spr_u2031_.length - 1; k >= 0; k = --j) {
            try {
               sprcud.spr_u2542__u21A0_/* $VF was: spr╂↠ */(j == 0);
               asprmn[i].spr_u322F__u20E0_/* $VF was: spr㈯⃠ */(sprcud, this.spr_u2031_[j]);
            } catch (sprrrd sprrrd) {
               return new sprord(sprcud, j, i, sprrrd);
            }
         }
      }

      return new sprord(sprcud);
   }

   public sprcyd[] spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u2554__u21A0_/* $VF was: spr╔↠ */(this.spr_u2031_);
   }

   public sprqsd(sprcyd[] asprcyd) {
      this.spr_u2031_ = this.spr_u2554__u21A0_/* $VF was: spr╔↠ */(asprcyd);
   }

   public sprord spr_u2531__u21A0_/* $VF was: spr┱↠ */(sprmn[] asprmn) {
      sprcud sprcud = new sprcud(sprjrd.spr_u2046__u21A0_/* $VF was: spr⁆↠ */(this.spr_u2031_));
      sprtvd sprtvd = new sprtvd();

      int i;
      int j;
      for (int l = i = 0; l != asprmn.length; l = ++i) {
         for (int k = j = this.spr_u2031_.length - 1; k >= 0; k = --j) {
            try {
               sprcud.spr_u2542__u21A0_/* $VF was: spr╂↠ */(j == 0);
               asprmn[i].spr_u322F__u20E0_/* $VF was: spr㈯⃠ */(sprcud, this.spr_u2031_[j]);
            } catch (sprrrd sprrrd) {
               sprtvd.spr_u258C__u21A0_/* $VF was: spr▌↠ */(sprrrd);
            }
         }
      }

      return sprtvd.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   private /* synthetic */ sprcyd[] spr_u2554__u21A0_(sprcyd[] arg0) {
        sprcyd[] sprcydArray = new sprcyd[arg0.length];
        System.arraycopy(arg0, 0, sprcydArray, 0, sprcydArray.length);
        return sprcydArray;
    }
}
