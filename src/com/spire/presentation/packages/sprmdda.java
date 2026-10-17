package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmdda extends spridda {
   private byte[] spr_u2031_;

   @Override
   public int hashCode() {
      int i = sprbvca.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_) ^ sprbvca.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2509__u21A0_/* $VF was: spr┉↠ */());
      BigInteger biginteger;
      if ((biginteger = this.spr_u00AC_/* $VF was: spr¬ */()) != null) {
         i ^= biginteger.hashCode();
      }

      spruib spruib;
      if ((spruib = this.spr_u2022_/* $VF was: spr• */()) != null) {
         i ^= spruib.hashCode();
      }

      return i;
   }

   public void spr_u21A0__u2022_/* $VF was: spr↠• */(byte[] abyte) {
      this.spr_u2031_ = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(abyte);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      sprmdda sprmdda;
      return (sprmdda = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprmdda.class)) == null
         ? false
         : sprbvca.spr_u2533__u2159_/* $VF was: spr┳⅙ */(this.spr_u2031_, sprmdda.spr_u2031_)
            && sprbvca.spr_u2533__u2159_/* $VF was: spr┳⅙ */(this.spr_u2509__u21A0_/* $VF was: spr┉↠ */(), sprmdda.spr_u2509__u21A0_/* $VF was: spr┉↠ */())
            && sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u00AC_/* $VF was: spr¬ */(), sprmdda.spr_u00AC_/* $VF was: spr¬ */())
            && spr_u2019__u215A_/* $VF was: spr’⅚ */(this.spr_u2022_/* $VF was: spr• */(), sprmdda.spr_u2022_/* $VF was: spr• */());
   }

   public byte[] spr_u2589__u201C_/* $VF was: spr▉“ */() {
      return sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u2031_);
   }
}
