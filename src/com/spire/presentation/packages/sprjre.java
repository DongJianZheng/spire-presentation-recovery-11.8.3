package com.spire.presentation.packages;

public class sprjre {
   private sprooe spr_u00A9_;
   private sprije spr_u2019_;
   private spruhe spr_u00B6_;
   private sprmra spr_u201C_;
   private sprooe spr_u2018_;
   private sprdce spr_u2020_;
   private sprmra spr_u2026_;
   private sprszd spr_u203C_;
   private spruhe spr_u201D_;
   private sprvne spr_u2031_;

   public sprjre spr_u25A2__u21AE_/* $VF was: spr▢↮ */(spruhe spruhe) {
      this.spr_u00B6_ = spruhe;
      return this;
   }

   public sprjre spr_u250F__u21AE_/* $VF was: spr┏↮ */(spruhe spruhe) {
      this.spr_u201D_ = spruhe;
      return this;
   }

   public sprjre spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      this.spr_u00A9_ = new sprooe(i);
      return this;
   }

   /** @deprecated */
   public sprjre spr_u25A4__u21A0_/* $VF was: spr▤↠ */(sprude sprude) {
      return this.spr_u2109__u21A0_/* $VF was: spr℉↠ */(sprszd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprude));
   }

   public sprjre spr_u2592__u222B_/* $VF was: spr▒∫ */(sprvne sprvne) {
      this.spr_u2031_ = sprvne;
      return this;
   }

   public sprjre spr_u2120__u21C6_/* $VF was: spr℠⇆ */(sprije sprije) {
      this.spr_u2019_ = sprije;
      return this;
   }

   public sprjre spr_u258C__u21C6_/* $VF was: spr▌⇆ */(sprmra sprmra) {
      this.spr_u201C_ = sprmra;
      return this;
   }

   public sprjre spr_u2109__u21A0_/* $VF was: spr℉↠ */(sprszd sprszd) {
      this.spr_u203C_ = sprszd;
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4;
      int i2 = 4 << 4 ^ 2 << 2 ^ 3;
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

   public sprjre spr_u222E__u21AE_/* $VF was: spr∮↮ */(sprdce sprdce) {
      this.spr_u2020_ = sprdce;
      return this;
   }

   public sprjre spr_u2583__u222B_/* $VF was: spr▃∫ */(sprmra sprmra) {
      this.spr_u2026_ = sprmra;
      return this;
   }

   public sprupe spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprlre sprlrex;
      sprlre sprlrex__local98_14 = sprlrex = new sprlre();
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 0, false, this.spr_u00A9_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 1, false, this.spr_u2018_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 2, false, this.spr_u2019_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 3, true, this.spr_u00B6_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 4, false, this.spr_u2031_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 5, true, this.spr_u201D_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 6, false, this.spr_u2020_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 7, false, this.spr_u2026_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 8, false, this.spr_u201C_);
      this.spr_u2580__u21C6_/* $VF was: spr▀⇆ */(sprlrex__local98_14, 9, false, this.spr_u203C_);
      return sprupe.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprpse(sprlrex__local98_14));
   }

   public sprjre spr_u2158__u21AE_/* $VF was: spr⅘↮ */(sprooe sprooe) {
      this.spr_u2018_ = sprooe;
      return this;
   }

   private void spr_u2580__u21C6_(sprlre arg0, int arg1, boolean arg2, spra arg3) {
      if (arg3 != null) {
         arg0.spr_u2557__u222B_(new sprhse((boolean)arg2, arg1, arg3));
      }

   }
}
