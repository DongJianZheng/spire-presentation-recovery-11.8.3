package com.spire.presentation.packages;

@sprtea
public class sprmcp {
   private sprgrp spr_u2031_ = new sprgrp();

   @sprtea
   public void spr_u2327__u251F_/* $VF was: spr⌧┟ */(long i, long j) {
      this.spr_u2031_.spr_u00AC__u224C_/* $VF was: spr¬≌ */((int)(i & 4294967295L), j);
   }

   @sprtea
   public sprpdja spr_u2523__u2524_/* $VF was: spr┣┤ */() {
      sprpdja sprpdja = new sprpdja();
      sprfgja sprfgja = new sprfgja(sprpdja, sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */());

      long i;
      for (long j = i = 0L; (j & 4294967295L) < this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++i) {
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u251D__u251E_/* $VF was: spr┝┞ */(i));
      }

      return sprpdja;
   }

   @sprtea
   public void spr_u322B__u20E1__u251F_/* $VF was: spr㈫⃡┟ */(long i) {
      this.spr_u2031_.spr_u322B__u20E1__u251F_/* $VF was: spr㈫⃡┟ */(i & 4294967295L);
   }

   @sprtea
   public void spr_u21C7__u2527_/* $VF was: spr⇇┧ */(spreen spreen, int i) {
      sprujo sprujo = new sprujo(spreen, sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */());
      int j = this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() + i;
      if (this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */() < j) {
         this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(j);
      }

      int k;
      for (int l = k = 0; l < i; l = k) {
         sprgrp sprgrp = this.spr_u2031_;
         long i1 = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         k++;
         sprgrp.spr_u322B__u20E1__u251F_/* $VF was: spr㈫⃡┟ */(i1 & 4294967295L);
      }
   }

   @sprtea
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   @sprtea
   public sprmcp() {
   }

   @sprtea
   public sprmcp(spreen spreen) {
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      this.spr_u21C7__u2527_/* $VF was: spr⇇┧ */(spreen, (int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */() / 4);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2;
      int k1 = 2 << 3 ^ 2;
      int l1 = 2 << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @sprtea
   public long spr_u251D__u251E_/* $VF was: spr┝┞ */(long i) {
      return this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */((int)(i & 4294967295L));
   }
}
