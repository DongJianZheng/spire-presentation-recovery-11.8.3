package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtsca extends sprirca {
   public void spr_u2526__u2158_/* $VF was: spr┦⅘ */(sprhdn sprhdn) {
      sprpdja sprpdja = new sprpdja();
      sprcoca sprcoca = new sprcoca(sprpdja);
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprirca a;
         if ((a = (sprirca)iterator.next()) instanceof sprhtca) {
            ((sprhtca)a).spr_u2103__u2157_/* $VF was: spr℃⅗ */(sprcoca, sprhdn);
         } else if (a instanceof sprtsca) {
            ((sprtsca)a).spr_u2526__u2158_/* $VF was: spr┦⅘ */(sprhdn);
         } else {
            a.spr_u2504__u2158_/* $VF was: spr┄⅘ */(sprcoca);
         }
      }
   }

   @Override
   public void spr_uFE3B__u2158_/* $VF was: spr︻⅘ */(String[] astring) {
   }

   @Override
   public void spr_u2504__u2158_/* $VF was: spr┄⅘ */(sprcoca sprcoca) {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprirca)a.next()).spr_u2504__u2158_/* $VF was: spr┄⅘ */(sprcoca);
      }
   }

   public sprtsca(String s) {
      this.spr_u2031_ = s;
   }
}
