package com.spire.presentation.packages;

public class sprbwda extends sproyda {
   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      byte b0 = (byte)(i >> 16 & 0xFF);
      byte b1 = (byte)(i >> 8 & 0xFF);
      byte b2 = (byte)(i & 0xFF);
      byte[] abyte;
      int j = (abyte = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */(b2)).length;

      int k;
      for (int j1 = k = 0; j1 < j; j1 = k) {
         byte b5 = abyte[k];
         k++;
         sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b5);
      }

      j = (abyte = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */(b1)).length;

      for (int l = k = 0; l < j; l = k) {
         byte b3 = abyte[k];
         k++;
         sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b3);
      }

      j = (abyte = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */(b0)).length;

      for (int i1 = k = 0; i1 < j; i1 = k) {
         byte b4 = abyte[k];
         k++;
         sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b4);
      }
   }

   public sprbwda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      return new sprxsda(this);
   }
}
