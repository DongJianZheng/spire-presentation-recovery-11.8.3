package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzud extends sprjxd {
   private sprntd spr_u2031_;

   

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u00AC_/* $VF was: spr¬ */();
   }

   

   @Override
   public java.lang.Object clone() {
      com.spire.presentation.packages.sprzud recoveredValue2 = new com.spire.presentation.packages.sprzud((com.spire.presentation.packages.sprntd)((this.spr_u2031_)));
      return (java.lang.Object)(recoveredValue2);
   }

   public byte[] spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2031_.spr_u2509__u21A0_/* $VF was: spr┉↠ */();
   }

   

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return object instanceof spryud ? ((spryud)object).spr_u258F__u21A0_/* $VF was: spr▏↠ */().equals(this) : this.spr_u2031_.spr_u2021_/* $VF was: spr‡ */(object);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprzud)) {
         return false;
      }

      sprzud sprzud = (sprzud)object;
      return this.spr_u2031_.equals(sprzud.spr_u2031_);
   }

   public spruhe spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_.spr_u2022_/* $VF was: spr• */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }


   public sprzud(byte[] arg0) {
      this((com.spire.presentation.packages.spruhe)(null), (java.math.BigInteger)(null), (byte[])(arg0));
      return;
   }

   public sprzud(com.spire.presentation.packages.spruhe arg0, java.math.BigInteger arg1) {
      this((com.spire.presentation.packages.spruhe)(arg0), (java.math.BigInteger)(arg1), (byte[])(null));
      return;
   }

   public sprzud(com.spire.presentation.packages.spruhe arg0, java.math.BigInteger arg1, byte[] arg2) {
      com.spire.presentation.packages.sprntd recoveredValue1 = new com.spire.presentation.packages.sprntd((com.spire.presentation.packages.spruhe)(arg0), (java.math.BigInteger)(arg1), (byte[])(arg2));
      this((com.spire.presentation.packages.sprntd)(recoveredValue1));
      return;
   }

   private sprzud(com.spire.presentation.packages.sprntd arg0) {
      super((int)(0));
      this.spr_u2031_ = arg0;
      return;
   }
}
