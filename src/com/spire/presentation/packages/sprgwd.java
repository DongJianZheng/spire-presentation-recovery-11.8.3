package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprgwd extends sprjxd {
   private sprntd spr_u2031_;

   

   @Override
   public java.lang.Object clone() {
      com.spire.presentation.packages.sprgwd recoveredValue2 = new com.spire.presentation.packages.sprgwd((com.spire.presentation.packages.sprntd)((this.spr_u2031_)));
      return (java.lang.Object)(recoveredValue2);
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u00AC_/* $VF was: spr¬ */();
   }

   public byte[] spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2031_.spr_u2509__u21A0_/* $VF was: spr┉↠ */();
   }

   

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprgwd)) {
         return false;
      }

      sprgwd sprgwd = (sprgwd)object;
      return this.spr_u2031_.equals(sprgwd.spr_u2031_);
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return object instanceof sprazd ? ((sprazd)object).spr_u258F__u21A0_/* $VF was: spr▏↠ */().equals(this) : this.spr_u2031_.spr_u2021_/* $VF was: spr‡ */(object);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   


   private sprgwd(com.spire.presentation.packages.sprntd arg0) {
      super((int)(2));
      this.spr_u2031_ = arg0;
      return;
   }

   public sprgwd(byte[] arg0) {
      this((com.spire.presentation.packages.spruhe)(null), (java.math.BigInteger)(null), (byte[])(arg0));
      return;
   }

   public sprgwd(com.spire.presentation.packages.spruhe arg0, java.math.BigInteger arg1) {
      this((com.spire.presentation.packages.spruhe)(arg0), (java.math.BigInteger)(arg1), (byte[])(null));
      return;
   }

   public sprgwd(com.spire.presentation.packages.spruhe arg0, java.math.BigInteger arg1, byte[] arg2) {
      com.spire.presentation.packages.sprntd recoveredValue1 = new com.spire.presentation.packages.sprntd((com.spire.presentation.packages.spruhe)(arg0), (java.math.BigInteger)(arg1), (byte[])(arg2));
      this((com.spire.presentation.packages.sprntd)(recoveredValue1));
      return;
   }
}
