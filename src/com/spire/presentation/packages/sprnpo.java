package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcop;
import com.spire.presentation.packages.sprfzo;
import com.spire.presentation.packages.sprluo;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprxsp;
@sprtea
public abstract class sprnpo {
   private sprfzo spr_u201C_;
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   private int spr_u2026_;
   private sprcop spr_u203C_ = new sprcop("");
   private String spr_u201D_;
   private int spr_u2031_;

   public sprfzo spr_u2157__u2515_/* $VF was: spr⅗┕ */() {
      return this.spr_u201C_;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u2031_ = this.spr_u2031_ + this.spr_u2026_;
      if (this.spr_u2031_ >= this.spr_u201D_.length()) {
         return false;
      }

      sprnpo sprnpo = this;
      int i = this.spr_u2031_;
      String s = this.spr_u201D_.substring(i);
      this.spr_u203C_.spr_u2511__u00A7_/* $VF was: spr┑§ */(s);

      while (sprnpo.spr_u203C_.hasNext()) {
         int j;
         int k = sprxsp.spr_u2512__u252A_/* $VF was: spr┒┪ */(j = this.spr_u203C_.spr_u233B__u2523_/* $VF was: spr⌻┣ */());
         this.spr_u201C_ = this.spr_u2440__u2519_/* $VF was: spr⑀┙ */(j);
         if (sprluo.spr_u2155__u2519_/* $VF was: spr⅕┙ */(j, this.spr_u201C_)) {
            if (i != this.spr_u2031_) {
               this.spr_u2026_ = i - this.spr_u2031_;
               this.spr_u2018_ = false;
               return true;
            }

            this.spr_u2026_ = k;
            this.spr_u2018_ = true;
            this.spr_u2020_ = sprluo.spr_u2103__u2515_/* $VF was: spr℃┕ */(j, this.spr_u201C_);
            return true;
         }

         i += k;
         sprnpo = this;
      }

      this.spr_u2026_ = this.spr_u201D_.length() - this.spr_u2031_;
      this.spr_u2018_ = false;
      this.spr_u2020_ = false;
      return true;
   }

   public sprnpo(String s) {
      this.spr_u201D_ = s;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u201D_.substring(this.spr_u2031_, this.spr_u2031_ + this.spr_u2026_);
   }

   public void spr_u3027__u2515_/* $VF was: spr〧┕ */(String s) {
      this.spr_u201D_ = s;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public abstract sprfzo spr_u2440__u2519_/* $VF was: spr⑀┙ */(int i);

   public boolean spr_u2516__u2519_/* $VF was: spr┖┙ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u215E__u2515_/* $VF was: spr⅞┕ */() {
      return this.spr_u2018_;
   }

   private /* synthetic */ void spr_u2504_() {
        sprnpo sprnpo2 = this;
        sprnpo sprnpo3 = this;
        this.spr_u2031_ = 0;
        sprnpo3.spr_u2026_ = 0;
        sprnpo3.spr_u201C_ = null;
        sprnpo2.spr_u2018_ = false;
        sprnpo2.spr_u2020_ = false;
    }
}
