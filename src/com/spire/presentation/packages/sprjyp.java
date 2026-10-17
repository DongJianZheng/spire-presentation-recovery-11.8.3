package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Locale;
import java.util.StringTokenizer;

public final class sprjyp extends sprhfq {
   public Locale spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      String s = sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */();
      StringTokenizer stringtokenizer = new StringTokenizer(s, "_");
      String s1 = null;
      String s2 = null;
      String s3 = null;
      if (stringtokenizer.hasMoreElements()) {
         s1 = stringtokenizer.nextToken();
      }

      if (stringtokenizer.hasMoreElements()) {
         s2 = stringtokenizer.nextToken();
      }

      if (stringtokenizer.hasMoreElements()) {
         s3 = stringtokenizer.nextToken();
      }

      if (s2 == null && s3 == null) {
         return new Locale(s1);
      } else {
         return s3 == null ? new Locale(s1, s2) : new Locale(s1, s2, s3);
      }
   }

   public void spr_u3020__u2533_/* $VF was: spr〠┳ */(sprwzp sprwzp, Locale locale) throws IOException {
      sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(locale == null ? null : locale.toString());
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.Locale recoveredValue0 = (java.util.Locale)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprjyp)(this)).spr_u3020__u2533_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.Locale)(recoveredValue0));
      return;
   }

}
