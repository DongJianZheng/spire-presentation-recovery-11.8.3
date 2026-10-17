package com.spire.presentation.packages;

public class sprnhea extends sprckea {
   private int spr_u203C_;
   private int spr_u2031_;

   @Override
   public void spr_u2555__u00A9__uFEFF__u2014_/* $VF was: spr╕©﻿— */(sprywea sprywea) {
      this.spr_u201D_ = (int)(sprywea.spr_u2519__u00AE__uFEFF__u2014_/* $VF was: spr┙®﻿— */() & 4294967295L);
      this.spr_u322F__u20E0__u00A9__uFEFF__u2014_/* $VF was: spr㈯⃠©﻿— */();
      ((sprtcea)this).spr_u2031_ = sprywea.spr_u2519__u00AE__uFEFF__u2014_/* $VF was: spr┙®﻿— */();
      this.spr_u2031_ = sprywea.spr_u3180__u00A9__uFEFF__u2014_/* $VF was: sprㆀ©﻿— */();
      this.spr_u203C_ = sprywea.spr_u3180__u00A9__uFEFF__u2014_/* $VF was: sprㆀ©﻿— */();
      byte b0;
      byte b1;
      switch (this.spr_u2031_) {
         case 0:
            b1 = 1;


            b0 = 1;
            break;
         case 1:
            b1 = b0 = 3;
            break;
         case 2:
            b1 = b0 = 4;
            break;
         case 3:
            b1 = b0 = 5;
            break;
         case 4:
            b1 = b0 = 7;
            break;
         default:
            b1 = b0 = 0;
      }

      if ((b1 & '\uffff') != 0) {
         super.spr_u2031_ = sprywea.spr_u253E__u00AE__uFEFF__u2014_/* $VF was: spr┾®﻿— */(b0 & 65535);
      }
   }

   @Override
   public boolean spr_u2555__u2527_/* $VF was: spr╕┧ */() {
      switch (this.spr_u2031_) {
         case 0:

            return sprzeea.spr_u2031__u00AE__uFEFF__u2014_/* $VF was: spr‱®﻿— */(super.spr_u2031_[0]);
         case 1:
         case 2:
         case 3:
         case 4:
            return false;
         default:
            return true;
      }
   }

   @Override
   public float spr_u25D0__u00A9__uFEFF__u2014_/* $VF was: spr◐©﻿— */(float f) {
      if (f < 0.0) {
         f = 0.0F;
      }

      if (f > 1.0) {
         f = 1.0F;
      }

      float f1 = 0.0F;
      float f2;
      switch (this.spr_u2031_) {
         case 0:

            return (float)sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */(f, super.spr_u2031_[0]);
         case 1:
            if (!(f >= -super.spr_u2031_[2] / super.spr_u2031_[1])) {
               return 0.0F;
            }

            f2 = f1 = (float)sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */(super.spr_u2031_[1] * f + super.spr_u2031_[2], super.spr_u2031_[0]);
            break;
         case 2:
            f2 = f >= -super.spr_u2031_[2] / super.spr_u2031_[1]
               ? (f1 = (float)sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */((double)super.spr_u2031_[1] * f + super.spr_u2031_[2], super.spr_u2031_[0]) + super.spr_u2031_[3])
               : (f1 = super.spr_u2031_[3]);
            break;
         case 3:
            f2 = f >= super.spr_u2031_[4]
               ? (f1 = (float)sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */((double)super.spr_u2031_[1] * f + super.spr_u2031_[2], super.spr_u2031_[0]))
               : (f1 = super.spr_u2031_[3] * f);
            break;
         case 4:
            f2 = f >= super.spr_u2031_[4]
               ? (f1 = (float)sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */((double)super.spr_u2031_[1] * f + super.spr_u2031_[2], super.spr_u2031_[0]) + super.spr_u2031_[5])
               : (f1 = super.spr_u2031_[3] * f + super.spr_u2031_[6]);
            break;
         default:
            return f;
      }

      if (f2 > 1.0F) {
         f1 = 1.0F;
      }

      return f1;
   }

   @Override
   public void spr_u322F__u20E0__u00A9__uFEFF__u2014_/* $VF was: spr㈯⃠©﻿— */() {
      if (this.spr_u201D_ != 1885434465) {
         throw new sprjwea();
      }
   }
}
