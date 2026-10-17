package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfzo;
import com.spire.presentation.packages.sprivo;
import com.spire.presentation.packages.sprpzz;
import com.spire.presentation.packages.sprsbaa;
import com.spire.presentation.packages.sprtea;
@sprtea
public abstract class sprqwz {
   private int spr_u2020_;
   private int spr_u2026_;
   private String spr_u203C_;
   private boolean spr_u201D_;
   private sprsbaa spr_u2031_ = new sprsbaa("");

   @sprtea
   public abstract sprfzo spr_u2440__u2519_/* $VF was: spr⑀┙ */(int i);

   public sprqwz(String s) {
      this.spr_u203C_ = s;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u2020_ = this.spr_u2020_ + this.spr_u2026_;
      if (this.spr_u2020_ >= this.spr_u203C_.length()) {
         return false;
      }

      sprqwz sprqwz = this;
      int a = this.spr_u2020_;
      String ax = this.spr_u203C_.substring(a);
      this.spr_u2031_.spr_u2511__u00A7_/* $VF was: spr┑§ */(ax);

      while (sprqwz.spr_u2031_.hasNext()) {
         int axx;
         int axxx = sprpzz.spr_u2512__u252A_/* $VF was: spr┒┪ */(axx = this.spr_u2031_.spr_u233B__u2523_/* $VF was: spr⌻┣ */());
         if (this.spr_u252F__u25D1_/* $VF was: spr┯◑ */(axx)) {
            if (a != this.spr_u2020_) {
               this.spr_u2026_ = a - this.spr_u2020_;
               this.spr_u201D_ = false;
               return true;
            }

            this.spr_u2026_ = axxx;
            this.spr_u201D_ = true;
            return true;
         }

         a += axxx;
         sprqwz = this;
      }

      this.spr_u2026_ = this.spr_u203C_.length() - this.spr_u2020_;
      this.spr_u201D_ = false;
      return true;
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u203C_.substring(this.spr_u2020_, this.spr_u2020_ + this.spr_u2026_);
   }

   public boolean spr_u215E__u2515_/* $VF was: spr⅞┕ */() {
      return this.spr_u201D_;
   }

   public void spr_u3027__u2515_/* $VF was: spr〧┕ */(String s) {
      this.spr_u203C_ = s;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   private /* synthetic */ void spr_u2504_() {
        sprqwz sprqwz2 = this;
        sprqwz2.spr_u2020_ = 0;
        sprqwz2.spr_u2026_ = 0;
    }

   private boolean spr_u252F__u25D1_(int arg0) {
      com.spire.presentation.packages.sprfzo recoveredValue0 = ((com.spire.presentation.packages.sprqwz)(this)).spr_u2440__u2519_((int)(arg0));
      com.spire.presentation.packages.sprfzo recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprzwo recoveredValue2 = ((com.spire.presentation.packages.sprfzo)(recoveredValue1)).spr_u2440__u2506_();
         com.spire.presentation.packages.sprivo recoveredValue3 = ((com.spire.presentation.packages.sprzwo)(recoveredValue2)).spr_u2534_((int)(arg0));
         com.spire.presentation.packages.sprivo recoveredValue4 = recoveredValue3;
         if (recoveredValue3 != null) {
            com.spire.presentation.packages.sprzwo recoveredValue5 = ((com.spire.presentation.packages.sprfzo)(recoveredValue1)).spr_u2440__u2506_();
            com.spire.presentation.packages.sprivo recoveredValue6 = ((com.spire.presentation.packages.sprzwo)(recoveredValue5)).spr_u25D0__u251C_();
            if (recoveredValue6 != null) {
               int recoveredValue7 = ((com.spire.presentation.packages.sprivo)(recoveredValue4)).spr_u2520__u2507_();
               com.spire.presentation.packages.sprzwo recoveredValue8 = ((com.spire.presentation.packages.sprfzo)(recoveredValue1)).spr_u2440__u2506_();
               com.spire.presentation.packages.sprivo recoveredValue9 = ((com.spire.presentation.packages.sprzwo)(recoveredValue8)).spr_u25D0__u251C_();
               int recoveredValue10 = ((com.spire.presentation.packages.sprivo)(recoveredValue9)).spr_u2520__u2507_();
               if (recoveredValue7 != recoveredValue10) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
