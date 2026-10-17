package com.spire.presentation.packages;

import java.util.Iterator;

public class sprzhda extends sprimda {
   public final sprvpda spr_u2031_;

   public sprzhda(sprvpda sprvpda) {
      this.spr_u2031_ = sprvpda;
   }

   @Override
   public sprcxda spr_u250E__u215B_/* $VF was: spr┎⅛ */(sprezha sprezha, String s) {
      sprcxda sprcxda = null;

      Iterator iterator;
      for (Iterator iterator1 = iterator = sprvpda.spr_u2501__u215B_/* $VF was: spr━⅛ */(this.spr_u2031_).iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprcxda = ((sprimda)iterator.next()).spr_u250E__u215B_/* $VF was: spr┎⅛ */(sprezha, s);
      }

      return sprcxda;
   }
}
