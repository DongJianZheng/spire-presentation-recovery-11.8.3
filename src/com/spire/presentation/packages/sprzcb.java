package com.spire.presentation.packages;

public class sprzcb extends sprcza {
   private sprjta spr_u2026_;
   private int spr_u203C_;
   private String spr_u201D_;
   private int spr_u2031_;

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u203C_;
   }

   public sprzcb(String s, int i, int j, byte[] abyte, sprfcb sprfcb) {
      super(false, sprfcb);
      this.spr_u201D_ = s;
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
      this.spr_u2026_ = new sprjta(abyte);
   }

   public sprzcb(String s, int i, int j, sprjta sprjta, sprfcb sprfcb) {
      super(false, sprfcb);
      this.spr_u201D_ = s;
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
      this.spr_u2026_ = new sprjta(sprjta);
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2031_;
   }

   public sprjta spr_uFE3C__u2042_/* $VF was: spr︼⁂ */() {
      return this.spr_u2026_;
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u201D_;
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2026_.spr_u2546__u2046_/* $VF was: spr╆⁆ */();
   }
}
