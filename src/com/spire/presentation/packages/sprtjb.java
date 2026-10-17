package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprtjb extends sprhsb {
   public BigInteger spr_u2018_;
   public BigInteger spr_u2020_;
   public sprxnb spr_u203C_;
   private static final int spr_u201D_ = 4;

   @Override
   public boolean spr_u244A__u203C_/* $VF was: spr⑊‼ */(int i) {
      switch (i) {
         case 0:
         case 1:
         case 2:
         case 4:

            return true;
         case 3:
         default:
            return false;
      }
   }

   @Override
   public sprrlb spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u203C_;
   }

   

   

   @Override
   public sprrlb spr_u2528__u203C_/* $VF was: spr┨‼ */(sprrlb sprrlb) {
      if (this != sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */() && this.spr_u257C__u203C_/* $VF was: spr╼‼ */() == 2 && !sprrlb.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         switch (sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u257C__u203C_/* $VF was: spr╼‼ */()) {
            case 2:
            case 3:
            case 4:
               sprwtb sprwtbx = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprrlb.spr_u203C_.spr_u2158__u203C_/* $VF was: spr⅘‼ */());
               sprwtb sprwtbx__local47_23 = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprrlb.spr_u2031_.spr_u2158__u203C_/* $VF was: spr⅘‼ */());
               sprwtb[] asprwtb = new sprwtb[1];
               boolean flag = true;
               asprwtb[0] = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprrlb.spr_u2020_[0].spr_u2158__u203C_/* $VF was: spr⅘‼ */());
               return new sprxnb(this, sprwtbx__local47_23, sprwtbx__local47_23, asprwtb, sprrlb.spr_u2018_);
         }
      }

      return super.spr_u2528__u203C_/* $VF was: spr┨‼ */(sprrlb);
   }

   @Override
   public sprwtb spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return new sprwkb(this.spr_u2020_, this.spr_u2018_, biginteger);
   }

   

   @Override
   public com.spire.presentation.packages.sprpib spr_u232C__u203C_() {
      com.spire.presentation.packages.sprtjb recoveredValue7 = new com.spire.presentation.packages.sprtjb((java.math.BigInteger)((((com.spire.presentation.packages.sprtjb)(this)).spr_u2020_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprtjb)(this)).spr_u2018_)), (com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprpib)(this)).spr_u00B6_)), (com.spire.presentation.packages.sprwtb)((((com.spire.presentation.packages.sprpib)(this)).spr_u2020_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprpib)(this)).spr_u2026_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprpib)(this)).spr_u203C_)));
      return (com.spire.presentation.packages.sprpib)(recoveredValue7);
   }

      public com.spire.presentation.packages.sprrlb spr_u2046__u203C_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1, com.spire.presentation.packages.sprwtb[] arg2, boolean arg3) {
      com.spire.presentation.packages.sprxnb recoveredValue1 = new com.spire.presentation.packages.sprxnb((com.spire.presentation.packages.sprpib)(this), (com.spire.presentation.packages.sprwtb)(arg0), (com.spire.presentation.packages.sprwtb)(arg1), (com.spire.presentation.packages.sprwtb[])(arg2), (boolean)(arg3));
      return (com.spire.presentation.packages.sprrlb)(recoveredValue1);
   }


   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2020_;
   }

      public com.spire.presentation.packages.sprrlb spr_u2547__u203C_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1, boolean arg2) {
      com.spire.presentation.packages.sprxnb recoveredValue1 = new com.spire.presentation.packages.sprxnb((com.spire.presentation.packages.sprpib)(this), (com.spire.presentation.packages.sprwtb)(arg0), (com.spire.presentation.packages.sprwtb)(arg1), (boolean)(arg2));
      return (com.spire.presentation.packages.sprrlb)(recoveredValue1);
   }


   

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return this.spr_u2020_.bitLength();
   }


   public sprtjb(java.math.BigInteger arg0, java.math.BigInteger arg1, com.spire.presentation.packages.sprwtb arg2, com.spire.presentation.packages.sprwtb arg3) {
      this((java.math.BigInteger)(arg0), (java.math.BigInteger)(arg1), (com.spire.presentation.packages.sprwtb)(arg2), (com.spire.presentation.packages.sprwtb)(arg3), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
      return;
   }

   public sprtjb(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      this((java.math.BigInteger)(arg0), (java.math.BigInteger)(arg1), (java.math.BigInteger)(arg2), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
      return;
   }

   public sprtjb(java.math.BigInteger arg0, java.math.BigInteger arg1, com.spire.presentation.packages.sprwtb arg2, com.spire.presentation.packages.sprwtb arg3, java.math.BigInteger arg4, java.math.BigInteger arg5) {
      super((java.math.BigInteger)(arg0));
      this.spr_u2020_ = arg0;
      this.spr_u2018_ = arg1;
      com.spire.presentation.packages.sprxnb recoveredValue1 = new com.spire.presentation.packages.sprxnb((com.spire.presentation.packages.sprpib)(this), (com.spire.presentation.packages.sprwtb)(null), (com.spire.presentation.packages.sprwtb)(null));
      this.spr_u203C_ = recoveredValue1;
      ((com.spire.presentation.packages.sprpib)(this)).spr_u00B6_ = arg2;
      ((com.spire.presentation.packages.sprpib)(this)).spr_u2020_ = arg3;
      ((com.spire.presentation.packages.sprpib)(this)).spr_u2026_ = arg4;
      ((com.spire.presentation.packages.sprpib)(this)).spr_u203C_ = arg5;
      ((com.spire.presentation.packages.sprpib)(this)).spr_u00A7_ = 4;
      return;
   }

   public sprtjb(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, java.math.BigInteger arg3, java.math.BigInteger arg4) {
      super((java.math.BigInteger)(arg0));
      this.spr_u2020_ = arg0;
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprwkb.spr_u2591__u2030_((java.math.BigInteger)(arg0));
      this.spr_u2018_ = recoveredValue0;
      com.spire.presentation.packages.sprxnb recoveredValue2 = new com.spire.presentation.packages.sprxnb((com.spire.presentation.packages.sprpib)(this), (com.spire.presentation.packages.sprwtb)(null), (com.spire.presentation.packages.sprwtb)(null));
      this.spr_u203C_ = recoveredValue2;
      com.spire.presentation.packages.sprwtb recoveredValue3 = ((com.spire.presentation.packages.sprtjb)(this)).spr_u2158__u2042_((java.math.BigInteger)(arg1));
      ((com.spire.presentation.packages.sprpib)(this)).spr_u00B6_ = recoveredValue3;
      com.spire.presentation.packages.sprwtb recoveredValue4 = ((com.spire.presentation.packages.sprtjb)(this)).spr_u2158__u2042_((java.math.BigInteger)(arg2));
      ((com.spire.presentation.packages.sprpib)(this)).spr_u2020_ = recoveredValue4;
      ((com.spire.presentation.packages.sprpib)(this)).spr_u2026_ = arg3;
      ((com.spire.presentation.packages.sprpib)(this)).spr_u203C_ = arg4;
      ((com.spire.presentation.packages.sprpib)(this)).spr_u00A7_ = 4;
      return;
   }
}
