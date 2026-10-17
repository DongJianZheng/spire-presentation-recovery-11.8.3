package com.spire.presentation.packages;

public class sprzyga extends sprkcha {
   private sprzzga spr_u2026_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u2031_) {
         return false;
      }

      if (!this.spr_u201D_) {
         this.spr_u201D_ = true;
         switch (this.spr_u203C_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            case 2:
            case 3:

               this.spr_u2031_ = true;
               return false;
            default:
               this.spr_u203C_.spr_u201D__u21A1__uFEFF__u2014_/* $VF was: spr”↡﻿— */();
               if (!this.spr_u203C_.spr_u2523__u06E9__uFEFF__u2014_/* $VF was: spr┣۩﻿— */(this.spr_u2026_)) {
                  return true;
               }
         }
      } else if (!this.spr_u203C_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
         this.spr_u2031_ = true;
         return false;
      }

      if (this.spr_u203C_.spr_u322F__u20E0__uFE3B__uFEFF__u2014_/* $VF was: spr㈯⃠︻﻿— */(this.spr_u2026_) != 0) {
         this.spr_u2031_ = true;
         return false;
      } else {
         return true;
      }
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprzyga(this);
   }

   @Override
   public boolean spr_u2328__u21A0__uFEFF__u2014_/* $VF was: spr⌨↠﻿— */() {
      return true;
   }

   public sprzyga(sprnaha sprnaha) {
      super(sprnaha);
      this.spr_u2026_ = sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }
}
