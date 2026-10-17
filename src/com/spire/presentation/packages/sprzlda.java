package com.spire.presentation.packages;

import java.util.Iterator;

public class sprzlda extends sprkpda {
   public final sprxfda spr_u2031_;

   public sprzlda(sprxfda sprxfda) {
      this.spr_u2031_ = sprxfda;
   }

   @Override
   public boolean spr_u2544__u215B_/* $VF was: spr╄⅛ */(sprezha sprezha, int[] aint) {
      boolean flag = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(spresca.spr_u00A9__u2158_/* $VF was: spr©⅘ */(boolean.class), boolean.class);

      Iterator iterator;
      for (Iterator iterator1 = iterator = sprxfda.spr_u2512__u215D_/* $VF was: spr┒⅝ */(this.spr_u2031_).iterator(); iterator1.hasNext(); iterator1 = iterator) {
         flag = ((sprkpda)iterator.next()).spr_u2544__u215B_/* $VF was: spr╄⅛ */(sprezha, aint);
      }

      return flag;
   }
}
