package com.spire.presentation.packages;

public class sprpcha extends sprkcha {
   private boolean spr_u2020_;
   private sprzzga spr_u2026_;
   private boolean spr_u2031_;

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprpcha(this);
   }

   public sprpcha(sprnaha sprnaha) {
      super(sprnaha);
      this.spr_u2026_ = sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u2031_) {
         return false;
      }

      if (!this.spr_u2020_) {
         this.spr_u2020_ = true;
         this.spr_u203C_.spr_u252B__u06E9__uFEFF__u2014_/* $VF was: spr┫۩﻿— */();
      }

      boolean flag;
      boolean flag1 = flag = true;

      while (true) {
         if (!flag1) {
            break;
         }

         if (!this.spr_u203C_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
            while (!this.spr_u203C_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
               if (!this.spr_u203C_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */()) {
                  this.spr_u2031_ = true;
                  return false;
               }
            }
         }

         if (!this.spr_u203C_.spr_u2242__u21A1__uFEFF__u2014_/* $VF was: spr≂↡﻿— */(this.spr_u2026_)) {
            flag = false;
            break;
         }

         flag1 = flag;
      }

      if (this.spr_u203C_.spr_u322F__u20E0__uFE3B__uFEFF__u2014_/* $VF was: spr㈯⃠︻﻿— */(this.spr_u2026_) != 0) {
         this.spr_u2031_ = true;
         return false;
      } else {
         return true;
      }
   }

   @Override
   public boolean spr_u2328__u21A0__uFEFF__u2014_/* $VF was: spr⌨↠﻿— */() {
      return true;
   }
}
