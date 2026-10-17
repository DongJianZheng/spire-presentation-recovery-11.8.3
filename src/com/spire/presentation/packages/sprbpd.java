package com.spire.presentation.packages;


import com.spire.presentation.packages.sprb;
import com.spire.presentation.packages.spruhe;
import com.spire.presentation.packages.sprzra;
import java.math.BigInteger;

public class sprbpd implements sprb {
   private BigInteger spr_u203C_;
   private spruhe spr_u201D_;
   private byte[] spr_u2031_;

   public sprbpd(spruhe spruhe, BigInteger biginteger, byte[] abyte) {
      this.spr_u2584__u21A0_/* $VF was: spr▄↠ */(spruhe, biginteger);
      this.spr_u25D1__u21A1_/* $VF was: spr◑↡ */(abyte);
   }

   public sprbpd(byte[] abyte) {
      this.spr_u25D1__u21A1_/* $VF was: spr◑↡ */(abyte);
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return false;
   }

   @Override
   public int hashCode() {
      int i = sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
      if (this.spr_u203C_ != null) {
         i ^= this.spr_u203C_.hashCode();
      }

      if (this.spr_u201D_ != null) {
         i ^= this.spr_u201D_.hashCode();
      }

      return i;
   }

   @Override
   public Object clone() {
      return new sprbpd(this.spr_u201D_, this.spr_u203C_, this.spr_u2031_);
   }

   public spruhe spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprbpd)) {
         return false;
      }

      sprbpd sprbpd = (sprbpd)object;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprbpd.spr_u2031_)
         && this.spr_u2579__u21A0_/* $VF was: spr╹↠ */(this.spr_u203C_, sprbpd.spr_u203C_)
         && this.spr_u2579__u21A0_/* $VF was: spr╹↠ */(this.spr_u201D_, sprbpd.spr_u201D_);
   }

   public sprbpd(spruhe spruhe, BigInteger biginteger) {
      this.spr_u2584__u21A0_/* $VF was: spr▄↠ */(spruhe, biginteger);
   }


   private void spr_u25D1__u21A1_(byte[] arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   private void spr_u2584__u21A0_(com.spire.presentation.packages.spruhe arg0, java.math.BigInteger arg1) {
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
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
