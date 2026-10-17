package com.spire.presentation.packages;

import java.math.BigInteger;

public class spromk {
   private int spr_u201D_ = 0;
   private final byte[] spr_u2031_;

   public boolean spr_u215E__u2440_/* $VF was: spr⅞⑀ */() {
      return this.spr_u201D_ < this.spr_u2031_.length;
   }

   public byte[] spr_u2587__u2326_/* $VF was: spr▇⌦ */() {
      int i;
      if ((i = this.spr_u233C__u2446_/* $VF was: spr⌼⑆ */()) == 0) {
         byte[] abyte = new byte[0];
         boolean flag = true;
         return abyte;
      }

      if (this.spr_u201D_ > this.spr_u2031_.length - i) {
         throw new IllegalArgumentException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004&\u001ei\u000f'\u0005<\r!J-\u000b=\u000bi\f&\u0018i\b%\u0005*\u0001"));
      }

      int j = this.spr_u201D_;
      this.spr_u201D_ += i;
      return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u2031_, j, this.spr_u201D_);
   }

   public byte[] spr_u2157__uFE3B_/* $VF was: spr⅗︻ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public spromk(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public int spr_u233C__u2446_/* $VF was: spr⌼⑆ */() {
      if (this.spr_u201D_ > this.spr_u2031_.length - 4) {
         throw new IllegalArgumentException(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gC1\u001a'\u0006 C5\f!C\u0006PaC6\u001b0\u00066\u0007 C1\u00165\u00056\u0011}"));
      } else {
         return (this.spr_u2031_[this.spr_u201D_++] & 0xFF) << 24
            | (this.spr_u2031_[this.spr_u201D_++] & 0xFF) << 16
            | (this.spr_u2031_[this.spr_u201D_++] & 0xFF) << 8
            | this.spr_u2031_[this.spr_u201D_++] & 0xFF;
      }
   }

   public String spr_u251F__u2446_/* $VF was: spr┟⑆ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2587__u2326_/* $VF was: spr▇⌦ */());
   }

   public void spr_u203B__u2446_/* $VF was: spr※⑆ */() {
      int i = this.spr_u233C__u2446_/* $VF was: spr⌼⑆ */();
      if (this.spr_u201D_ > this.spr_u2031_.length - i) {
         throw new IllegalArgumentException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004&\u001ei\u000f'\u0005<\r!J-\u000b=\u000bi\f&\u0018i\b%\u0005*\u0001"));
      }

      this.spr_u201D_ += i;
   }

   public byte[] spr_u2539__u2444_/* $VF was: spr┹⑄ */(int i) {
      int j;
      if ((j = this.spr_u233C__u2446_/* $VF was: spr⌼⑆ */()) == 0) {
         byte[] abyte = new byte[0];
         boolean flag = true;
         return abyte;
      }

      if (this.spr_u201D_ > this.spr_u2031_.length - j) {
         throw new IllegalArgumentException(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\f'C6\r<\u00164\u000bs\u00072\u00172C5\f!C1\u000f<\u00008"));
      }

      int k = j % i;
      if (0 != k) {
         throw new IllegalArgumentException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007 \u0019:\u0003'\ri\u001a(\u000e-\u0003'\r"));
      }

      int l = this.spr_u201D_;
      this.spr_u201D_ += j;
      int i1 = this.spr_u201D_;
      if (j > 0) {
         int j1 = this.spr_u2031_[this.spr_u201D_ - 1] & 255;
         if (0 < j1 && j1 < i) {
            int k1 = j1;
            i1 -= k1;
            int l1 = 1;
            int i2 = i1;

            for (int j2 = l1; j2 <= k1; i2++) {
               if (l1 != (this.spr_u2031_[i2] & 255)) {
                  throw new IllegalArgumentException(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\r0\f!\u00116\u0000'C#\u00027\u0007:\r4"));
               }

               j2 = ++l1;
            }
         }
      }

      return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u2031_, l, i1);
   }

   public byte[] spr_u2590__u2444_/* $VF was: spr▐⑄ */() {
      return this.spr_u2539__u2444_/* $VF was: spr┹⑄ */(8);
   }

   public BigInteger spr_u258F__u2444_/* $VF was: spr▏⑄ */() {
      int i = this.spr_u233C__u2446_/* $VF was: spr⌼⑆ */();
      if (this.spr_u201D_ + i > this.spr_u2031_.length) {
         throw new IllegalArgumentException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004&\u001ei\u000f'\u0005<\r!J-\u000b=\u000bi\f&\u0018i\b \ri\u0004<\u0007"));
      }

      int j = this.spr_u201D_;
      this.spr_u201D_ += i;
      byte[] abyte = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u2031_, j, this.spr_u201D_);
      return new BigInteger(1, abyte);
   }

   public spromk(byte[] abyte, byte[] abyte1) {
      super();
      int j = 0;
      this.spr_u201D_ = 0;
      this.spr_u2031_ = abyte1;

      for (int i = 0; j != abyte.length; j = ++i) {
         if (abyte[i] != abyte1[i]) {
            throw new IllegalArgumentException(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e2\u0004:\u0000~\r&\u000e1\u0006!C:\r0\f!\u00116\u0000'"));
         }
      }

      this.spr_u201D_ += abyte.length;
   }
}
