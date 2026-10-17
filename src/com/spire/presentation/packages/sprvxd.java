package com.spire.presentation.packages;

import java.util.Date;

public class sprvxd {
   private sprige spr_u2031_;

   public spryyd spr_u00B6__u21AE_/* $VF was: spr¶↮ */() {
      return new spryyd(this.spr_u2031_.spr_u322E__u20DE__u21C7_/* $VF was: spr㈮⃞⇇ */());
   }

   public sprszd spr_u2530__u21AE_/* $VF was: spr┰↮ */() {
      return this.spr_u2031_.spr_u2530__u21AE_/* $VF was: spr┰↮ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 1;
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 4 << 3 ^ 5;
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

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_.spr_u201D_/* $VF was: spr” */().spr_u2540_/* $VF was: spr╀ */().intValue() + 1;
   }

   public Date spr_u2586__u21AE_/* $VF was: spr▆↮ */() {
      return sprlzd.spr_u2021__u21C7_/* $VF was: spr‡⇇ */(this.spr_u2031_.spr_u2586__u21AE_/* $VF was: spr▆↮ */());
   }

   public sprspd[] spr_u251E__u21A1_/* $VF was: spr┞↡ */() {
      sprbne sprbne;
      sprspd[] asprspd1 = new sprspd[(sprbne = this.spr_u2031_.spr_u251E__u21A1_/* $VF was: spr┞↡ */()).spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprspd[] asprspd = asprspd1;

      int i;
      for (int j = i = 0; j != asprspd.length; j = i) {
         int k = i;
         sprspd sprspd = new sprspd(sprpje.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         asprspd[k] = sprspd;
      }

      return asprspd;
   }

   public sprvxd(sprige sprige) {
      this.spr_u2031_ = sprige;
   }
}
