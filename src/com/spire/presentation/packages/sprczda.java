package com.spire.presentation.packages;

public class sprczda extends sprusda {
   public sprczda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      byte b0 = (byte)(i >> 24 & 0xFF);
      byte b1 = (byte)(i >> 16 & 0xFF);
      byte b2 = (byte)(i >> 8 & 0xFF);
      byte b3 = (byte)(i & 0xFF);
      this.spr_u2579__u2121_/* $VF was: spr╹℡ */(sprdrda, b3);
      this.spr_u2579__u2121_/* $VF was: spr╹℡ */(sprdrda, b2);
      this.spr_u2579__u2121_/* $VF was: spr╹℡ */(sprdrda, b1);
      int j = (b0 & 255) << 5;
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(j % 255));
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(j / 255 & 0xFF));
   }

   private void spr_u2579__u2121_(sprdrda arg0, byte arg1) {
      byte[] var3;
      int var4 = (var3 = this.spr_u246B__u2121_((byte)arg1)).length;

      int var5;
      for(int var10000 = var5 = 0; var10000 < var4; var10000 = var5) {
         arg0.spr_u2154__u2122_(var3[var5++]);
      }

   }
}
