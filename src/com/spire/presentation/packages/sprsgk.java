package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprsgk extends sprgye {
   private int spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_ = false;

   public int spr_u25A9__uFE34_/* $VF was: spr▩︴ */() {
      return this.spr_u201D_;
   }

   public int spr_u2328__uFE3B_/* $VF was: spr⌨︻ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2531__uFE3B_/* $VF was: spr┱︻ */() {
      return this.spr_u2031_;
   }

   public sprsgk(SecureRandom securerandom, int i, int j, int k) {
      this(securerandom, i, j, k, false);
   }

   public sprsgk(SecureRandom securerandom, int i, int j, int k, boolean l) {
      super(securerandom, i);
      this.spr_u203C_ = j;
      if (k % 2 == 1) {
         throw new IllegalArgumentException(sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("<m+P2b3o\u000fq6n:p\u007fn*p+#=f\u007fb\u007fn*o+j/o:#0e\u007f1"));
      }

      if (k < 30) {
         throw new IllegalArgumentException(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("N<Y\u0001@3A>} D?H!\r?X!YrO7\rl\u0010r\u001eb\r4B \r!H1X D&Tr_7L!B<^"));
      }

      this.spr_u201D_ = k;
      this.spr_u2031_ = (boolean)l;
   }
}
