package com.spire.presentation.packages;

import java.util.Iterator;

public class sprxnca extends sprirca {
   public String spr_u201D_ = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";

   @Override
   public void spr_u2504__u2158_/* $VF was: spr┄⅘ */(sprcoca sprcoca) {
      sprcoca.spr_u201D_ = this.spr_u201D_;
      Iterator iterator = super.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         Object a;
         if ((a = iterator.next()) instanceof sprirca) {
            ((sprirca)a).spr_u2504__u2158_/* $VF was: spr┄⅘ */(sprcoca);
         }
      }
   }

   @Override
   public void spr_uFE3B__u2158_/* $VF was: spr︻⅘ */(String[] astring) {
      astring[0] = astring[0] + this.spr_u201D_;
      Iterator iterator = super.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         Object a;
         if ((a = iterator.next()) instanceof sprirca) {
            ((sprirca)a).spr_uFE3B__u2158_/* $VF was: spr︻⅘ */(astring);
         }
      }
   }

   public sprxnca() {
   }

   public sprxnca(String s) {
      this.spr_u201D_ = s;
   }
}
