package com.spire.presentation.packages;

public class sprxvda extends sprgrda {
   @Override
   public int spr_u2533__u2121_/* $VF was: spr┳℡ */(sprdrda sprdrda) {
      int i = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int j = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int k = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int l = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      if (this.spr_u215E__u2121_/* $VF was: spr⅞℡ */() == 139273) {
         l = 255;
      }

      return l << 24 | k << 16 | j << 8 | i;
   }

   public sprxvda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      return new sprzqda(this);
   }
}
