package com.spire.presentation.packages;

public class sprgdd implements sprff {
   public static final int spr_u203C_ = 1;
   private final int spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("qgS~");
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_;
   }

   public sprgdd(int i) {
      this.spr_u201D_ = i;
   }

   public sprgdd() {
      this(1);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u2031_ = true;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("x5Z,\u0016%X'_.S`X/B`_._4_!Z)E%R"));
      }

      if (i + this.spr_u201D_ > abyte.length) {
         throw new sprjkd(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("V|OgK2]gYtZ`\u001ffP}\u001faW}Mf"));
      }

      if (j + this.spr_u201D_ > abyte1.length) {
         throw new spreid(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y5B0C4\u0016\"C&P%D`B/Y`E(Y2B"));
      }

      int k;
      for (int l = k = 0; l < this.spr_u201D_; l = k) {
         int i1 = j + k;
         byte b0 = abyte[i + k];
         k++;
         abyte1[i1] = b0;
      }

      return this.spr_u201D_;
   }
}
