package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameters;

public class sprjgi {
   /** @deprecated */
   public static void spr_u3027__u233C_/* $VF was: spr〧⌼ */(AlgorithmParameters algorithmparameters, sprco sprco) throws IOException {
      try {
         algorithmparameters.init(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */(), "ASN.1");
      } catch (Exception exception) {
         algorithmparameters.init(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
      }
   }

   /** @deprecated */
   public static sprco spr_u25A2__u2031_/* $VF was: spr▢‱ */(AlgorithmParameters algorithmparameters) throws IOException {
      try {
         return sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(algorithmparameters.getEncoded("ASN.1"));
      } catch (Exception exception) {
         return sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(algorithmparameters.getEncoded());
      }
   }

   /** @deprecated */
   public static String spr_u215E__u233B_/* $VF was: spr⅞⌻ */(sprlem sprlem) {
      if (sprdl.spr_u258F__uFEFF__u2014_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return "MD5";
      } else if (sprgt.spr_u2020_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return "SHA1";
      } else if (sprwr.spr_u2243_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015J\u00070t6");
      } else if (sprwr.spr_u233B_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return "SHA256";
      } else if (sprwr.spr_u00B6_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return "SHA384";
      } else if (sprwr.spr_u2013_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return "SHA512";
      } else if (spris.spr_u2018_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("*)(%5$IR@");
      } else if (spris.spr_u2013_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return "RIPEMD160";
      } else if (spris.spr_u2022_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
         return sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u000fR\u0003O\u00020s4");
      } else {
         return sprqo.spr_u00B6_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem) ? sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("'73,SLQI") : sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      }
   }
}
