package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public abstract class sprnsc {
   private final spryae spr_u203C_ = new spryae();
   private final sprtxd spr_u201D_ = new sprtxd();
   public final sprvve spr_u2031_;

   public sprnsc(sprvve sprvve) {
      this.spr_u2031_ = sprvve;
   }

   public void spr_u25A0__u2031_/* $VF was: spr■‱ */(sprmee sprmee) {
      this.spr_u2031_.spr_u25A0__u2031_/* $VF was: spr■‱ */(sprmee);
   }

   public void spr_u253A__u2031_/* $VF was: spr┺‱ */(spryee spryee) {
      this.spr_u2031_.spr_u253A__u2031_/* $VF was: spr┺‱ */(spryee);
   }

   public void spr_u2524__u2022_/* $VF was: spr┤• */(BigInteger biginteger) {
      this.spr_u2031_.spr_u2524__u2022_/* $VF was: spr┤• */(biginteger);
   }

   public sprnzc spr_u258A__u2022_/* $VF was: spr▊• */(spreue spreue) throws spruxc {
      if (!this.spr_u203C_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         this.spr_u2031_.spr_u2109__u21A0_/* $VF was: spr℉↠ */(this.spr_u203C_.spr_u2023_/* $VF was: spr‣ */());
      }

      sprjme sprjme = new sprjme(this.spr_u2031_.spr_u2535__u2013_/* $VF was: spr┵– */(), spreue);
      return new sprnzc(new sprnte(sprkm.spr_u2020_, sprjme));
   }

   public void spr_u246B__u2022_/* $VF was: spr⑫• */(sprmee sprmee) {
      this.spr_u2031_.spr_u246B__u2022_/* $VF was: spr⑫• */(sprmee);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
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

   public void spr_u2505__u2022_/* $VF was: spr┅• */(spryee spryee) {
      this.spr_u2031_.spr_u2505__u2022_/* $VF was: spr┅• */(spryee);
   }

   public void spr_u2526__u2031_/* $VF was: spr┦‱ */(sprmee sprmee) {
      this.spr_u2031_.spr_u2526__u2031_/* $VF was: spr┦‱ */(sprmee);
   }

   public void spr_u258B__u201C_/* $VF was: spr▋“ */(sprtzd sprtzd, boolean i, spra spra) throws spruxc {
      try {
         this.spr_u203C_.spr_u258B__u201C_/* $VF was: spr▋“ */(sprtzd, (boolean)i, spra);
      } catch (IOException ioexception) {
         throw new spruxc(
            new StringBuilder().insert(0, sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("=r0}1g~v0p1w;3;k*v0`7|0)~")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }
   }
}
