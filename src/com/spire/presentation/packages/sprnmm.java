package com.spire.presentation.packages;

public class sprnmm {
   private static final int spr_u2046_ = 2;
   private sprdim spr_u2122_;
   private static final int spr_u2021_ = 1;
   private int spr_u2022_ = 1;
   private static final int spr_u00AE_ = 1;
   private sprhgm spr_u00A9_;
   private sprszm spr_u2019_;
   private sprktm spr_u00B6_;
   private sprnom spr_u201C_;
   private sprdcm spr_u2018_;
   private spravm spr_u2020_;
   private static final int spr_u2026_ = 0;
   private sprhmm spr_u203C_;
   private spridn spr_u201D_;
   private static final int spr_u2031_ = 3;

   public sprclm spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprrvm sprrvm = new sprrvm(10);
      if (this.spr_u2022_ != 1) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2022_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2020_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2122_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u00B6_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201C_);
      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u203C_));
      }

      if (this.spr_u2018_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, this.spr_u2018_));
      }

      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 2, this.spr_u201D_));
      }

      if (this.spr_u2019_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 3, this.spr_u2019_));
      }

      if (this.spr_u00A9_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u00A9_);
      }

      return sprclm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvm));
   }

   public void spr_u253D__u2501_/* $VF was: spr┽━ */(sprhgm sprhgm) {
      this.spr_u00A9_ = sprhgm;
   }

   public sprnmm(spravm spravm, sprdim sprdim, sprktm sprktm, sprnom sprnom) {
      this.spr_u2020_ = spravm;
      this.spr_u2122_ = sprdim;
      this.spr_u00B6_ = sprktm;
      this.spr_u201C_ = sprnom;
   }

   public void spr_u222D__u2501_/* $VF was: spr∭━ */(sprdim sprdim) {
      this.spr_u2122_ = sprdim;
   }

   public void spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      this.spr_u2022_ = i;
   }

   public void spr_u25A8__u2500_/* $VF was: spr▨─ */(spravm spravm) {
      this.spr_u2020_ = spravm;
   }

   public void spr_u258F__u2500_/* $VF was: spr▏─ */(sprdcm sprdcm) {
      this.spr_u2018_ = sprdcm;
   }

   public void spr_u2444__u2501_/* $VF was: spr⑄━ */(spridn spridn) {
      this.spr_u201D_ = spridn;
   }

   public void spr_u2546__u2501_/* $VF was: spr╆━ */(sprktm sprktm) {
      this.spr_u00B6_ = sprktm;
   }

   public void spr_u2530__u2500_/* $VF was: spr┰─ */(sprhmm sprhmm) {
      this.spr_u203C_ = sprhmm;
   }

   public void spr_u2517__u2500_/* $VF was: spr┗─ */(sprnom sprnom) {
      this.spr_u201C_ = sprnom;
   }

   public void spr_u2534__u2500_/* $VF was: spr┴─ */(sprfqm[] asprfqm) {
      this.spr_u2019_ = new sprcen(asprfqm);
   }
}
