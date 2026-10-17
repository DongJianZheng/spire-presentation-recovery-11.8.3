package com.spire.presentation.packages;

public abstract class sprjyda extends sprnwda {
   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(i >> 0 & 0xFF));
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(i >> 8 & 0xFF));
   }

   public sprjyda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      return new sprflea(this);
   }

   @Override
   public abstract int spr_u2500__u2121_/* $VF was: spr─℡ */(int i);
}
