package com.spire.presentation.packages;

public class sprild implements sprt {
   private byte[] spr_u201D_;
   private int spr_u2031_;

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u201D_;
   }

   public int spr_u2021__uFE3B_/* $VF was: spr‡︻ */() {
      return this.spr_u2031_;
   }

   public sprild(byte[] abyte, int i) {
      if (abyte.length > 255) {
         throw new IllegalArgumentException(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0003 `~%l`y%{'a(5#t.5\"p`{/5'g%t4p254}!{`'u "));
      }

      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      this.spr_u2031_ = i;
      System.arraycopy(abyte, 0, this.spr_u201D_, 0, abyte.length);
   }
}
