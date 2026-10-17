package com.spire.presentation.packages;

public class sprpxi implements spriz {
   public final int spr_u203C_;
   public final spryaj spr_u201D_;

   private final int spr_u2031_;

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u203C_;
   }

   public sprpxi(spryaj spryaj, int i) {
      this.spr_u201D_ = spryaj;
      this.spr_u203C_ = i;
      this.spr_u2031_ = (this.spr_u203C_ + 7) / 8;
   }

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      try {
         return this.spr_u2530__u2013_/* $VF was: spr┰– */(0L);
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
         throw new IllegalStateException(
            spruzf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001e`\u001ez\u001eo\u001b.\u0012`\u0003|\u0018~\u000e.\u0011k\u0003m\u001f.\u001e`\u0003k\u0005|\u0002~\u0003k\u0013"
            )
         );
      }
   }

   @Override
   public byte[] spr_u2530__u2013_/* $VF was: spr┰– */(long i) throws InterruptedException {
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;

      int j;
      int k;
      for (int l = j = 0; l != abyte.length && (k = spryaj.spr_u25A0__u233E_/* $VF was: spr■⌾ */(this.spr_u201D_, abyte, j, abyte.length - j)) > -1; l = j) {
         j += k;
         sprvcj.spr_u2023__u233E_/* $VF was: spr‣⌾ */(i);
      }

      if (j != abyte.length) {
         throw new InternalError(
            sprseea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019\u001d\r\u0011\u0000\u0016L\u0007\u0003S\n\u0006\u0000\u001f\u0015S\u001e\u0016\r\u0017L\u0001\r\u001d\b\u001c\u0001S\u001f\u001c\u0019\u0001\u000f\u0016"
            )
         );
      } else {
         return abyte;
      }
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return true;
   }
}
