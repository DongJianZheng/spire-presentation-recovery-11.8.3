package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmhl extends spryil {
   private sprcyl spr_u2031_;

   @Override
   public java.lang.Object clone() {
      com.spire.presentation.packages.sprmhl recoveredValue2 = new com.spire.presentation.packages.sprmhl((com.spire.presentation.packages.sprcyl)((this.spr_u2031_)));
      return (java.lang.Object)(recoveredValue2);
   }

   public byte[] spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2031_.spr_u2509__u21A0_/* $VF was: spr┉↠ */();
   }

   

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprmhl)) {
         return false;
      }

      sprmhl sprmhl = (sprmhl)object;
      return this.spr_u2031_.equals(sprmhl.spr_u2031_);
   }

   

   

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return object instanceof sprgtl ? ((sprgtl)object).spr_u258F__u21A0_/* $VF was: spr▏↠ */().equals(this) : this.spr_u2031_.spr_u2021_/* $VF was: spr‡ */(object);
   }

   public sprnbm spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_.spr_u2022_/* $VF was: spr• */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u00AC_/* $VF was: spr¬ */();
   }


   public sprmhl(byte[] arg0) {
      this((com.spire.presentation.packages.sprnbm)(null), (java.math.BigInteger)(null), (byte[])(arg0));
      return;
   }

   private sprmhl(com.spire.presentation.packages.sprcyl arg0) {
      super((int)(2));
      this.spr_u2031_ = arg0;
      return;
   }

   public sprmhl(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1) {
      this((com.spire.presentation.packages.sprnbm)(arg0), (java.math.BigInteger)(arg1), (byte[])(null));
      return;
   }

   public sprmhl(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1, byte[] arg2) {
      com.spire.presentation.packages.sprcyl recoveredValue1 = new com.spire.presentation.packages.sprcyl((com.spire.presentation.packages.sprnbm)(arg0), (java.math.BigInteger)(arg1), (byte[])(arg2));
      this((com.spire.presentation.packages.sprcyl)(recoveredValue1));
      return;
   }
}
