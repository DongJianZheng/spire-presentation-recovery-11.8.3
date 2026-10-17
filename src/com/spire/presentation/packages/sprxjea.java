package com.spire.presentation.packages;

public class sprxjea extends sprjyda {
   @Override
   public int spr_u2500__u2121_/* $VF was: spr─℡ */(int i) {
      int j = i >> 16 & 0xFF;
      int k = i >> 8 & 0xFF;
      int l = i & 0xFF;
      int i1 = Math.round((j + k + l) / 3.0F);
      return sprcmja.spr_u00AE_[i1];
   }

   public sprxjea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }
}
