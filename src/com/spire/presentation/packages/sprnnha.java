package com.spire.presentation.packages;

public class sprnnha extends sprkcha {
   private boolean spr_u2031_ = false;

   public sprnnha(sprnaha sprnaha) {
      super(sprnaha);
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u2031_) {
         return false;
      }

      boolean flag1;
      label51: {
         boolean flag = true;
         if (this.spr_u257A__u2518_/* $VF was: spr╺┘ */() == 0) {
            flag = false;
            switch (this.spr_u203C_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
               case 2:
               case 3:

                  this.spr_u203C_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
                  flag = true;
                  flag1 = flag;
                  break label51;
               default:
                  if (this.spr_u203C_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
                     return true;
                  }
            }

            while (this.spr_u203C_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */()) {
               if (this.spr_u203C_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
                  return true;
               }
            }
         }

         flag1 = flag;
      }

      if (flag1) {
         if (this.spr_u203C_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
            return true;
         }

         do {
            if (this.spr_u203C_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
               return true;
            }
         } while (this.spr_u203C_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */());
      }

      this.spr_u2031_ = true;
      return false;
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprnnha(this);
   }
}
