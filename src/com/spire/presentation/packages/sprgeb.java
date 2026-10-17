package com.spire.presentation.packages;

public class sprgeb extends sprfbb {
   private int spr_u2026_;
   private String spr_u203C_;
   private sprjta spr_u201D_;
   private int spr_u2031_;

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u203C_;
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2031_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2026_;
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u201D_.spr_u2546__u2046_/* $VF was: spr╆⁆ */();
   }

   public sprgeb(String s, int i, int j, sprjta sprjta, sprdcb sprdcb) {
      super(false, sprdcb);
      this.spr_u203C_ = s;
      this.spr_u2026_ = i;
      this.spr_u2031_ = j;
      this.spr_u201D_ = new sprjta(sprjta);
   }

   public sprjta spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u201D_;
   }

   public sprgeb(String s, int i, int j, byte[] abyte, sprdcb sprdcb) {
      super(false, sprdcb);
      this.spr_u203C_ = s;
      this.spr_u2026_ = j;
      this.spr_u2031_ = i;
      this.spr_u201D_ = new sprjta(abyte);
   }
}
