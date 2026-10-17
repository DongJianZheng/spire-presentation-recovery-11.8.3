package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprkol implements sprhd {
   private sprcyl spr_u2031_;

   

   

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   @Override
   public java.lang.Object clone() {
      com.spire.presentation.packages.sprkol recoveredValue2 = new com.spire.presentation.packages.sprkol((com.spire.presentation.packages.sprcyl)((this.spr_u2031_)));
      return (java.lang.Object)(recoveredValue2);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprkol)) {
         return false;
      }

      sprkol sprkol = (sprkol)object;
      return this.spr_u2031_.equals(sprkol.spr_u2031_);
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u00AC_/* $VF was: spr¬ */();
   }

   

   public byte[] spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2031_.spr_u2509__u21A0_/* $VF was: spr┉↠ */();
   }

   public sprnbm spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_.spr_u2022_/* $VF was: spr• */();
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return object instanceof sprrpl ? ((sprrpl)object).spr_u2546__u201D_/* $VF was: spr╆” */().equals(this) : this.spr_u2031_.spr_u2021_/* $VF was: spr‡ */(object);
   }


   public sprkol(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1) {
      this((com.spire.presentation.packages.sprnbm)(arg0), (java.math.BigInteger)(arg1), (byte[])(null));
      return;
   }

   public sprkol(byte[] arg0) {
      this((com.spire.presentation.packages.sprnbm)(null), (java.math.BigInteger)(null), (byte[])(arg0));
      return;
   }

   private sprkol(com.spire.presentation.packages.sprcyl arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public sprkol(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1, byte[] arg2) {
      com.spire.presentation.packages.sprcyl recoveredValue1 = new com.spire.presentation.packages.sprcyl((com.spire.presentation.packages.sprnbm)(arg0), (java.math.BigInteger)(arg1), (byte[])(arg2));
      this((com.spire.presentation.packages.sprcyl)(recoveredValue1));
      return;
   }
}
