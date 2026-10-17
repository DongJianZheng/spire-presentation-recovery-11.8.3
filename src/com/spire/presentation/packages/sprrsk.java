package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprrsk {
   private final int spr_u201C_;
   private final SecureRandom spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u203C_;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public sprrsk(int i, int j, int k, SecureRandom securerandom, int l) {
      this.spr_u201C_ = i;
      this.spr_u203C_ = j;
      this.spr_u2020_ = k;
      this.spr_u2026_ = l;
      this.spr_u2018_ = securerandom;
   }

   public SecureRandom spr_u257D__u2046_/* $VF was: spr╽⁆ */() {
      return this.spr_u2018_;
   }

   public int spr_u2328__uFE3B_/* $VF was: spr⌨︻ */() {
      return this.spr_u2020_;
   }

   public sprrsk(int i, int j, int k, SecureRandom securerandom) {
      this(i, j, k, securerandom, -1);
   }

   public int spr_u257D__uFE3C_/* $VF was: spr╽︼ */() {
      return this.spr_u2026_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u203C_;
   }

   public int spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u201C_;
   }
}
