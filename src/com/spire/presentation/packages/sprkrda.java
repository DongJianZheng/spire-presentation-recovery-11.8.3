package com.spire.presentation.packages;

public class sprkrda extends sprusda {
   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      int j = i >> 24 & 0xFF;
      int k = i >> 16 & 0xFF;
      int l = i >> 8 & 0xFF;
      int i1 = i & 0xFF;
      this.spr_u21C6__u2121_/* $VF was: spr⇆℡ */(sprdrda, i1, j);
      this.spr_u21C6__u2121_/* $VF was: spr⇆℡ */(sprdrda, l, j);
      this.spr_u21C6__u2121_/* $VF was: spr⇆℡ */(sprdrda, k, j);
      int j1 = (j & 0xFF) << 5;
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(j1 % 255));
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(j1 / 255 & 0xFF));
   }

   public sprkrda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   private void spr_u21C6__u2121_(sprdrda arg0, int arg1, int arg2) {
      int var4 = (arg1 << 8 | arg2) & '\uffff';
      int var5;
      int var10001 = var5 = sprpdga.spr_u2555__u2046__uFEFF__u2014_()[var4];
      arg0.spr_u2154__u2122_((byte)(var5 >> 8 & 255));
      arg0.spr_u2154__u2122_((byte)(var10001 & 255));
   }
}
