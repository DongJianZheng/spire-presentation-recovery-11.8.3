package com.spire.presentation.packages;

public class spripe {
   private sprkme spr_u2046_;
   private static final int spr_u2122_ = 1;
   private int spr_u2021_ = 1;
   private sprome spr_u2022_;
   private sprnje spr_u00AE_;
   private spriae spr_u00A9_;
   private static final int spr_u2019_ = 0;
   private static final int spr_u00B6_ = 1;
   private sprbne spr_u201C_;
   private static final int spr_u2018_ = 2;
   private sprxse spr_u2020_;
   private sprooe spr_u2026_;
   private sprszd spr_u203C_;
   private static final int spr_u201D_ = 3;
   private sprere spr_u2031_;

   public void spr_u203C__u21C6_/* $VF was: spr‼⇆ */(sprxse sprxse) {
      this.spr_u2020_ = sprxse;
   }

   public void spr_u2158__u21AE_/* $VF was: spr⅘↮ */(sprooe sprooe) {
      this.spr_u2026_ = sprooe;
   }

   public void spr_u2543__u21C7_/* $VF was: spr╃⇇ */(sprnje sprnje) {
      this.spr_u00AE_ = sprnje;
   }

   public sprtqe spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2021_ != 1) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2021_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2022_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u00AE_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2020_);
      if (this.spr_u2046_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u2046_));
      }

      if (this.spr_u00A9_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u00A9_));
      }

      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 2, this.spr_u2031_));
      }

      if (this.spr_u201C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 3, this.spr_u201C_));
      }

      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      }

      return sprtqe.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprpse(sprlre));
   }

   public void spr_u2542__u21C7_/* $VF was: spr╂⇇ */(sprkme sprkme) {
      this.spr_u2046_ = sprkme;
   }

   public void spr_u244A__u21C6_/* $VF was: spr⑊⇆ */(spriae spriae) {
      this.spr_u00A9_ = spriae;
   }

   public void spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      this.spr_u2021_ = i;
   }

   public void spr_u2520__u21C6_/* $VF was: spr┠⇆ */(sprmpe[] asprmpe) {
      this.spr_u201C_ = new sprpse(asprmpe);
   }

   public void spr_u2109__u21C7_/* $VF was: spr℉⇇ */(sprome sprome) {
      this.spr_u2022_ = sprome;
   }

   public void spr_u233C__u21C7_/* $VF was: spr⌼⇇ */(sprere sprere) {
      this.spr_u2031_ = sprere;
   }

   public void spr_u2109__u21A0_/* $VF was: spr℉↠ */(sprszd sprszd) {
      this.spr_u203C_ = sprszd;
   }

   public spripe(sprome sprome, sprnje sprnje, sprooe sprooe, sprxse sprxse) {
      this.spr_u2022_ = sprome;
      this.spr_u00AE_ = sprnje;
      this.spr_u2026_ = sprooe;
      this.spr_u2020_ = sprxse;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 3;
      int l1 = 5 << 4 ^ 1;
      int i2 = (2 ^ 5) << 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
