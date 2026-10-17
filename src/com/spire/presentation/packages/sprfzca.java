package com.spire.presentation.packages;

public class sprfzca {
   private spreen spr_u2031_;

   public sprww spr_u252B__u2159_/* $VF was: spr┫⅙ */(byte[] abyte) {
      return this.spr_u2013__u2159_/* $VF was: spr–⅙ */(new sprpdja(abyte, false));
   }

   public sprww spr_u2013__u2159_/* $VF was: spr–⅙ */(spreen spreen) {
      sprvz sprvz = sprkeda.spr_u2587__u2158_/* $VF was: spr▇⅘ */();
      sprfzca sprfzca = this;

      sprkyca sprkyca;
      while ((sprkyca = sprfzca.spr_u2546__u2158_/* $VF was: spr╆⅘ */(spreen)) != null) {
         sprfzca = this;
         sprvz.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprkyca);
      }

      return sprvz;
   }

   public sprkyca spr_u2546__u2158_/* $VF was: spr╆⅘ */(spreen spreen) {
      if (spreen == null) {
         throw new sprkyja(sprytf.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\bY\u0012x\u0003k\u000b"));
      }

      if (!spreen.spr_u251D__u2502_/* $VF was: spr┝│ */()) {
         throw new sprquha(
            sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011b+x\ni\u0019aXa\r\u007f\f,\u001aiX~\u001dm\u001c!\u0019n\u0014i"),
            sprytf.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\bY\u0012x\u0003k\u000b")
         );
      }

      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = spreen;
      } else if (this.spr_u2031_ != spreen) {
         this.spr_u2031_ = spreen;
      }

      try {
         sprtcda sprtcda;
         int i;
         if ((i = (sprtcda = new sprtcda(spreen)).spr_u2501__u00A9_/* $VF was: spr━© */()) < 0) {
            return null;
         }

         sprtcda.spr_u257E__u2158_/* $VF was: spr╾⅘ */(i);
         return this.spr_u2585__u2159_/* $VF was: spr▅⅙ */(sprtcda);
      } catch (RuntimeException runtimeexception) {
         throw new spriwca(runtimeexception.toString());
      }
   }

   public sprkyca spr_u258E__u2159_/* $VF was: spr▎⅙ */(byte[] abyte) {
      return this.spr_u2546__u2158_/* $VF was: spr╆⅘ */(new sprpdja(abyte, false));
   }

   private com.spire.presentation.packages.sprkyca spr_u2585__u2159_(com.spire.presentation.packages.spreen arg0) {
      try {
         com.spire.presentation.packages.sprgle recoveredValue2 = new com.spire.presentation.packages.sprgle((java.io.InputStream)((((com.spire.presentation.packages.spreen)(arg0)).spr_u2541__u2502_())));
         com.spire.presentation.packages.sprgle recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprvva recoveredValue4 = ((com.spire.presentation.packages.sprgle)(recoveredValue2)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprbne recoveredValue5 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue4));
         com.spire.presentation.packages.sprrae recoveredValue6 = com.spire.presentation.packages.sprrae.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprrae recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprkyca recoveredValue9 = new com.spire.presentation.packages.sprkyca((com.spire.presentation.packages.sprrae)(recoveredValue7));
         return (com.spire.presentation.packages.sprkyca)(recoveredValue9);
      } catch (java.io.IOException recoveredValue10) {
         com.spire.presentation.packages.sprlcia recoveredValue13 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((java.io.IOException)(recoveredValue10)).getMessage())));
         throw recoveredValue13;
      }
   }
}
