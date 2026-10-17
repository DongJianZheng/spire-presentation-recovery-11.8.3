package com.spire.presentation.packages;

public class sprkeja {
   private int spr_u2020_;
   private int spr_u2026_;
   private char spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprkeja(int i, int j, int k, int l, char i1) {
      this.spr_u201D_ = i;
      this.spr_u2020_ = j;
      this.spr_u2026_ = k;
      this.spr_u2031_ = l;
      this.spr_u203C_ = (char)i1;
   }

   public static int spr_u233C__u2326__uFEFF__u2014_(sprkeja value) { return value.spr_u2020_; }
   public static int spr_u2021__u2326__uFEFF__u2014_(sprkeja value) { return value.spr_u201D_; }
   public static int spr_u2540__u2326__uFEFF__u2014_(sprkeja value) { return value.spr_u2031_; }
   public static int spr_uFE34__u232B__uFEFF__u2014_(sprkeja value) { return value.spr_u2026_; }
   public static char spr_u322B__u20E1__u2326__uFEFF__u2014_(sprkeja value) { return value.spr_u203C_; }
}
