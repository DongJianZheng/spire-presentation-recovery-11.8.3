package com.spire.presentation.packages;

@sprtea
public class sprngp extends sprjcp {
   private sprsuja spr_u203C_;
   private sprsuja spr_u201D_;
   private float spr_u2031_;

   public static boolean spr_u253C__u2520_/* $VF was: spr┼┠ */(sprngp sprngp, sprjcp sprjcp, sprsuja[] asprsuja, boolean i) {
      return !sprjcp.spr_u201C__u2520_/* $VF was: spr“┠ */(sprngp, sprjcp, asprsuja, (boolean)i) ? false : sprngp.spr_u222F__u2520_/* $VF was: spr∯┠ */(asprsuja[0]);
   }

   public boolean spr_u222F__u2520_/* $VF was: spr∯┠ */(sprsuja sprsuja) {
      if (sprzlp.spr_u2156__u2527_/* $VF was: spr⅖┧ */(this.spr_u201D_, sprsuja) || sprzlp.spr_u2156__u2527_/* $VF was: spr⅖┧ */(this.spr_u203C_, sprsuja)) {
         return true;
      }

      if (!this.spr_u2523__u2520_/* $VF was: spr┣┠ */(sprsuja)) {
         return false;
      }

      if (sprzlp.spr_u224C__u2520_/* $VF was: spr≌┠ */(this.spr_u201D_, sprsuja) > this.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         return false;
      }

      if (this.spr_u2516__u2527_/* $VF was: spr┖┧ */()) {
         boolean flag;
         sprsuja sprsujax;
         if (this.spr_u203C_.spr_u3181_() - this.spr_u201D_.spr_u3181_() > 0.0F) {
            flag = true;
            sprsujax = sprsuja;
         } else {
            flag = false;
            sprsujax = sprsuja;
         }

         return flag == sprsujax.spr_u3181_() - this.spr_u201D_.spr_u3181_() > 0.0F;
      } else {
         boolean flag1;
         sprsuja sprsujax;
         if (this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > 0.0F) {
            flag1 = true;
            sprsujax = sprsuja;
         } else {
            flag1 = false;
            sprsujax = sprsuja;
         }

         return flag1 == sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > 0.0F;
      }
   }

      public sprngp(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      super((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1));
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = -1.0F;
      return;
   }


      public static boolean spr_u251A__u2527_(com.spire.presentation.packages.sprngp arg0, com.spire.presentation.packages.sprngp arg1, com.spire.presentation.packages.sprsuja[] arg2, boolean arg3) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprjcp.spr_u201C__u2520_((com.spire.presentation.packages.sprjcp)(arg0), (com.spire.presentation.packages.sprjcp)(arg1), (com.spire.presentation.packages.sprsuja[])(arg2), (boolean)(arg3));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprsuja recoveredValue1 = arg2[0];
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprngp)(arg0)).spr_u222F__u2520_((com.spire.presentation.packages.sprsuja)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprsuja recoveredValue3 = arg2[0];
         boolean recoveredValue4 = ((com.spire.presentation.packages.sprngp)(arg1)).spr_u222F__u2520_((com.spire.presentation.packages.sprsuja)(recoveredValue3));
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public sprsuja spr_u2557__u2520_/* $VF was: spr╗┠ */(float f) {
      if (f < 0.0F || f > this.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         return sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      }

      if (f == 0.0F) {
         return this.spr_u3004__u2509_/* $VF was: spr〄┉ */();
      }

      if (sprzlp.spr_u2013__u2520_/* $VF was: spr–┠ */(f, this.spr_u2031__u2013_/* $VF was: spr‱– */())) {
         return this.spr_u2525__u250A_/* $VF was: spr┥┊ */();
      }

      boolean flag = this.spr_u2522__u2046_/* $VF was: spr┢⁆ */() >= 0.0F
            && this.spr_u3004__u2509_/* $VF was: spr〄┉ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > this.spr_u2525__u250A_/* $VF was: spr┥┊ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
         || this.spr_u2522__u2046_/* $VF was: spr┢⁆ */() < 0.0F
            && this.spr_u3004__u2509_/* $VF was: spr〄┉ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < this.spr_u2525__u250A_/* $VF was: spr┥┊ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
         || this.spr_u2516__u2527_/* $VF was: spr┖┧ */() && this.spr_u3004__u2509_/* $VF was: spr〄┉ */().spr_u3181_() > this.spr_u2525__u250A_/* $VF was: spr┥┊ */().spr_u3181_();
      sprsuja[] asprsuja1 = new sprsuja[1];
      boolean flag1 = true;
      asprsuja1[0] = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      sprsuja[] asprsuja = asprsuja1;
      this.spr_u257E__u2527_/* $VF was: spr╾┧ */(this.spr_u3004__u2509_/* $VF was: spr〄┉ */(), f * (flag ? -1 : 1), asprsuja);
      return asprsuja[0];
   }

   public sprsuja spr_u2525__u250A_/* $VF was: spr┥┊ */() {
      return this.spr_u203C_;
   }

      public static boolean spr_u2536__u2527_(com.spire.presentation.packages.sprngp arg0, com.spire.presentation.packages.sprngp arg1, com.spire.presentation.packages.sprsuja[] arg2) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprjcp.spr_u2532__u2527_((com.spire.presentation.packages.sprjcp)(arg0), (com.spire.presentation.packages.sprjcp)(arg1), (com.spire.presentation.packages.sprsuja[])(arg2));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprsuja recoveredValue1 = arg2[0];
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprngp)(arg0)).spr_u222F__u2520_((com.spire.presentation.packages.sprsuja)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprsuja recoveredValue3 = arg2[0];
         boolean recoveredValue4 = ((com.spire.presentation.packages.sprngp)(arg1)).spr_u222F__u2520_((com.spire.presentation.packages.sprsuja)(recoveredValue3));
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


      public static boolean spr_u215D__u2527_(com.spire.presentation.packages.sprngp arg0, com.spire.presentation.packages.sprngp arg1) {
      com.spire.presentation.packages.sprsuja[] recoveredValue0 = new com.spire.presentation.packages.sprsuja[1];
      com.spire.presentation.packages.sprsuja recoveredValue1 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue1;
      boolean recoveredValue2 = com.spire.presentation.packages.sprngp.spr_u2536__u2527_((com.spire.presentation.packages.sprngp)(arg0), (com.spire.presentation.packages.sprngp)(arg1), (com.spire.presentation.packages.sprsuja[])(recoveredValue0));
      return recoveredValue2;
   }


   public float spr_u2031__u2013_/* $VF was: spr‱– */() {
      if (this.spr_u2031_ < 0.0F) {
         this.spr_u2031_ = sprzlp.spr_u224C__u2520_/* $VF was: spr≌┠ */(this.spr_u201D_, this.spr_u203C_);
      }

      return this.spr_u2031_;
   }

   public sprsuja spr_u3004__u2509_/* $VF was: spr〄┉ */() {
      return this.spr_u201D_;
   }
}
