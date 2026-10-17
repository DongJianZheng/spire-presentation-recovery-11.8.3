package com.spire.presentation.packages;

public class sprmuc {
   private static final int spr_u2026_ = 1024;
   private byte[] spr_u203C_;
   private int spr_u201D_ = 0;
   private int spr_u2031_ = 0;

   public sprmuc() {
      this(1024);
   }

   public void spr_u2444__uFE3B_/* $VF was: spr⑄︻ */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_ + this.spr_u2031_ + j > this.spr_u203C_.length) {
         int k;
         sprmuc sprmuc;
         if ((k = spr_u252E__uFE34_/* $VF was: spr┮︴ */(this.spr_u2031_ + j)) > this.spr_u203C_.length) {
            byte[] abyte2 = new byte[k];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            sprmuc = this;
            System.arraycopy(this.spr_u203C_, this.spr_u201D_, abyte1, 0, this.spr_u2031_);
            this.spr_u203C_ = abyte2;
         } else {
            sprmuc = this;
            System.arraycopy(this.spr_u203C_, this.spr_u201D_, this.spr_u203C_, 0, this.spr_u2031_);
         }

         sprmuc.spr_u201D_ = 0;
      }

      System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u201D_ + this.spr_u2031_, j);
      this.spr_u2031_ += j;
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_;
   }

   public void spr_u252D__uFE3B_/* $VF was: spr┭︻ */(int i) {
      if (i > this.spr_u2031_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("_jres\u007f<yyfs}y+"))
               .append(i)
               .append(sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("0/i9u><m\u007f#|40*\u007f90"))
               .append(this.spr_u2031_)
               .toString()
         );
      }

      this.spr_u2031_ -= i;
      this.spr_u201D_ += i;
   }

   public void spr_u2513__uFE3B_/* $VF was: spr┓︻ */(byte[] abyte, int i, int j, int k) {
      if (abyte.length - i < j) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iimznn+obfn<dz+"))
               .append(abyte.length)
               .append(sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("my>09\u007f\"0>},|!0+\u007f?0,0?u,tm\u007f+0"))
               .append(j)
               .append(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("<ie\u007fyx"))
               .toString()
         );
      }

      if (this.spr_u2031_ - k < j) {
         throw new IllegalStateException(sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\"dmu#\u007f8w%0)q9qmd\"0?u,t"));
      }

      System.arraycopy(this.spr_u203C_, this.spr_u201D_ + k, abyte, i, j);
   }

   public sprmuc(int i) {
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   public void spr_u00B6__uFE3B_/* $VF was: spr¶︻ */(byte[] abyte, int i, int j, int k) {
      this.spr_u2513__uFE3B_/* $VF was: spr┓︻ */(abyte, i, j, k);
      this.spr_u252D__uFE3B_/* $VF was: spr┭︻ */(k + j);
   }

   public byte[] spr_u251E__uFE3B_/* $VF was: spr┞︻ */(int i, int j) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u00B6__uFE3B_/* $VF was: spr¶︻ */(abyte, 0, i, j);
      return abyte;
   }

   public static int spr_u252E__uFE34_/* $VF was: spr┮︴ */(int i) {
      int j;
      int k = j = i | i >> 1;
      return (
            k
               | k >> 2
               | (k | k >> 2) >> 4
               | (k | k >> 2 | (k | k >> 2) >> 4) >> 8
               | (k | k >> 2 | (k | k >> 2) >> 4 | (k | k >> 2 | (k | k >> 2) >> 4) >> 8) >> 16
         )
         + 1;
   }
}
