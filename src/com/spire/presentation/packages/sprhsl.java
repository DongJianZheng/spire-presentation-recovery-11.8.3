package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sproze;
import java.math.BigInteger;

public class sprhsl implements sprhd {
   private byte[] spr_u203C_;
   private sprnbm spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprhsl)) {
         return false;
      }

      sprhsl sprhsl = (sprhsl)object;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, sprhsl.spr_u203C_)
         && this.spr_u2579__u21A0_/* $VF was: spr╹↠ */(this.spr_u2031_, sprhsl.spr_u2031_)
         && this.spr_u2579__u21A0_/* $VF was: spr╹↠ */(this.spr_u201D_, sprhsl.spr_u201D_);
   }

   public sprhsl(byte[] abyte) {
      this.spr_u25D1__u21A1_/* $VF was: spr◑↡ */(abyte);
   }

   @Override
   public Object clone() {
      return new sprhsl(this.spr_u201D_, this.spr_u2031_, this.spr_u203C_);
   }

   @Override
   public int hashCode() {
      int i = sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_);
      if (this.spr_u2031_ != null) {
         i ^= this.spr_u2031_.hashCode();
      }

      if (this.spr_u201D_ != null) {
         i ^= this.spr_u201D_.hashCode();
      }

      return i;
   }

   public sprhsl(sprnbm sprnbm, BigInteger biginteger, byte[] abyte) {
      this.spr_u251C__u246B_/* $VF was: spr├⑫ */(sprnbm, biginteger);
      this.spr_u25D1__u21A1_/* $VF was: spr◑↡ */(abyte);
   }

   public sprnbm spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }

   public sprhsl(sprnbm sprnbm, BigInteger biginteger) {
      this.spr_u251C__u246B_/* $VF was: spr├⑫ */(sprnbm, biginteger);
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return false;
   }


   private void spr_u25D1__u21A1_(byte[] arg0) {
      this.spr_u203C_ = arg0;
      return;
   }

   private void spr_u251C__u246B_(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1) {
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private boolean spr_u2579__u21A0_(java.lang.Object arg0, java.lang.Object arg1) {
      if (arg0 == null) {
         if (arg1 != null) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         boolean recoveredValue0 = ((java.lang.Object)(arg0)).equals((java.lang.Object)(arg1));
         return recoveredValue0;
      }
   }
}
