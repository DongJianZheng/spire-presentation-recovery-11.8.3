package com.spire.presentation.packages;

public class sprkaea extends sprnwda {
   @Override
   public int spr_u2500__u2121_/* $VF was: spr─℡ */(int i) {
      return i;
   }

   public sprkaea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      return new sprhvda(this);
   }

   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      byte b0 = (byte)(i >> 24 & 0xFF);
      byte b1 = (byte)(i >> 16 & 0xFF);
      byte b2 = (byte)(i >> 8 & 0xFF);
      byte b3 = (byte)(i & 0xFF);
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b3);
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b2);
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b1);
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b0);
   }
}
