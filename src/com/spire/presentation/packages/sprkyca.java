package com.spire.presentation.packages;

import java.io.IOException;

public class sprkyca {
   private sprfxca spr_u201D_;
   private sprfxca spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int k1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = 1 << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

      public sprkyca(com.spire.presentation.packages.sprfxca arg0, com.spire.presentation.packages.sprfxca arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }


   @Override
   public int hashCode() {
      int i = -1;
      if (this.spr_u201D_ != null) {
         i ^= this.spr_u201D_.hashCode();
      }

      if (this.spr_u2031_ != null) {
         int j;
         i = (j = i * 17) ^ this.spr_u2031_.hashCode();
      }

      return i;
   }

   public sprfxca spr_u322C__u20DD__u2019_/* $VF was: spr㈬⃝’ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      sprkyca sprkyca;
      return (sprkyca = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprkyca.class)) == null
         ? false
         : sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u201D_, sprkyca.spr_u201D_) && sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u2031_, sprkyca.spr_u2031_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         sprcge sprcgex = null;
         sprcge sprcgex__local79_17 = null;
         if (this.spr_u201D_ != null) {
            sprcgex__local79_17 = sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */()));
         }

         if (this.spr_u2031_ != null) {
            sprcgex__local79_17 = sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */()));
         }

         return new sprrae(sprcgex__local79_17, sprcgex__local79_17).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (Exception exception) {
         throw new sprnada(exception.getMessage(), exception);
      }
   }

      public sprkyca(com.spire.presentation.packages.sprrae arg0) {
      super();
      try {
         com.spire.presentation.packages.sprcge recoveredValue0 = ((com.spire.presentation.packages.sprrae)(arg0)).spr_u2594__u00A7_();
         joinrecoveredValue1: {
   if (recoveredValue0 == null) {
            
            break joinrecoveredValue1;
         } else {
            com.spire.presentation.packages.sprfxca recoveredValue6 = new com.spire.presentation.packages.sprfxca((byte[])((((com.spire.presentation.packages.sprcge)((((com.spire.presentation.packages.sprrae)(arg0)).spr_u2594__u00A7_()))).spr_u2018_())));
            this.spr_u201D_ = recoveredValue6;
            
            break joinrecoveredValue1;
         }
         }
         com.spire.presentation.packages.sprcge recoveredValue8 = ((com.spire.presentation.packages.sprrae)(arg0)).spr_u322C__u20DD__u2019_();
         if (!(recoveredValue8 == null)) {
            com.spire.presentation.packages.sprfxca recoveredValue12 = new com.spire.presentation.packages.sprfxca((byte[])((((com.spire.presentation.packages.sprcge)((((com.spire.presentation.packages.sprrae)(arg0)).spr_u322C__u20DD__u2019_()))).spr_u2018_())));
            this.spr_u2031_ = recoveredValue12;
            return;
         }
         return;
      } catch (java.io.IOException recoveredValue13) {
         com.spire.presentation.packages.sprlcia recoveredValue16 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((java.io.IOException)(recoveredValue13)).getMessage())));
         throw recoveredValue16;
      }
   }


   public sprfxca spr_u2594__u00A7_/* $VF was: spr▔§ */() {
      return this.spr_u201D_;
   }
}
