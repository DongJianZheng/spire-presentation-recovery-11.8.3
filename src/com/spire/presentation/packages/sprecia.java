package com.spire.presentation.packages;

public final class sprecia {
   private sprfhia spr_u201D_;
   private spravha spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = 5 << 4 ^ 2 ^ 5;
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

   public sprfhia spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u201D_;
   }

   public sprecia(spravha spravha, sprfhia sprfhia) {
      if (spravha == null) {
         throw new sprkyja(sprzgg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f]\u0004"));
      }

      this.spr_u2031_ = new spravha(spravha);
      if (sprfhia == null) {
         this.spr_u201D_ = new sprfhia();
      } else {
         this.spr_u201D_ = sprfhia;
      }
   }

   public spravha spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u2031_;
   }

   public sprecia(spravha spravha) {
      if (spravha == null) {
         throw new sprkyja(sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("<!7"));
      }

      this.spr_u2031_ = new spravha(spravha);
      this.spr_u201D_ = new sprfhia();
   }
}
