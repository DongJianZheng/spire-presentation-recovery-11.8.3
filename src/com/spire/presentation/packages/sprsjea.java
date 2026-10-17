package com.spire.presentation.packages;

@Deprecated
public class sprsjea extends sprkfea {
   @Override
   public int spr_u2500__u2121_/* $VF was: spr─℡ */(int i) {
      int j = i >> 24 & 0xFF;
      int k = i >> 16 & 0xFF;
      int l = i >> 8 & 0xFF;
      int i1 = i & 0xFF;
      int j1 = Math.round((k + l + i1) / 3.0F);
      return sprcmja.spr_u00AE_[j1];
   }

   public sprsjea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }
}
