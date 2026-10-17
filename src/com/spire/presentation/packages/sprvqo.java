package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprvqo {
   private sprdsp spr_u201C_;
   private sprdsp spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_ = 63743;
   private sprdsp spr_u203C_ = new sprdsp();
   private String spr_u201D_;
   private sprfzo spr_u2031_;

   public int spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u2020_;
   }

   public void spr_u2327__u251D_/* $VF was: spr⌧┝ */(int i, int j) {
      if (!this.spr_u201C_.spr_u252B__u2529_/* $VF was: spr┫┩ */(i)) {
         this.spr_u201C_.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, j);
      }
   }

   public void spr_u2243__u2513_/* $VF was: spr≃┓ */(int i) {
      this.spr_u2020_ = i;
   }

   public void spr_u2551__u251D_/* $VF was: spr║┝ */() {
      int i = this.spr_u2018__u2525_/* $VF was: spr‘┥ */(
         this.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u25D0__u251C_/* $VF was: spr◐├ */().spr_u2520__u2507_/* $VF was: spr┠┇ */()
      );
      this.spr_u2327__u251D_/* $VF was: spr⌧┝ */(this.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u25D0__u251C_/* $VF was: spr◐├ */().spr_u2030__u00A9_/* $VF was: spr‰© */(), i);
   }

   public abstract boolean spr_u2519__u2510_/* $VF was: spr┙┐ */();

   public abstract int spr_u2584__u2524_/* $VF was: spr▄┤ */(int i);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3;
      int k1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 1;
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

   public void spr_u233B__u251D_/* $VF was: spr⌻┝ */(sprqt sprqt, int i, String s) {
      if (sprqt != null) {
         sprqt.spr_u251A__u2013_/* $VF was: spr┚– */(i, 13, s);
      }
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public abstract sprrpp spr_u2517__u251D_/* $VF was: spr┗┝ */(sprqt sprqt);

   public abstract void spr_u2582__u2524_/* $VF was: spr▂┤ */(spreen spreen);

   public int spr_u3027__u2524_/* $VF was: spr〧┤ */(int i) {
      if (this.spr_u201C_.spr_u252B__u2529_/* $VF was: spr┫┩ */(i)) {
         return (Integer)this.spr_u201C_.spr_u2534_/* $VF was: spr┴ */(i);
      }

      int j = this.spr_u2018__u2525_/* $VF was: spr‘┥ */(
         this.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2555__u2524_/* $VF was: spr╕┤ */(i).spr_u2520__u2507_/* $VF was: spr┠┇ */()
      );
      this.spr_u2327__u251D_/* $VF was: spr⌧┝ */(i, j);
      return j;
   }

   public int spr_u2018__u2525_/* $VF was: spr‘┥ */(int i) {
      if (this.spr_u203C_.spr_u252B__u2529_/* $VF was: spr┫┩ */(i)) {
         return (Integer)this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(i);
      }

      if (this.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2444__u2524_/* $VF was: spr⑄┤ */(i) == null) {
         return (Integer)this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(0);
      }

      int j = this.spr_u2584__u2524_/* $VF was: spr▄┤ */(i);
      this.spr_u203C_.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, j);
      return j;
   }

   public sprvqo(sprfzo sprfzo) {
      this.spr_u201C_ = new sprdsp();
      this.spr_u2018_ = new sprdsp();
      this.spr_u2031_ = sprfzo;
   }

   public int spr_u215B__u2524_/* $VF was: spr⅛┤ */(int[] aint) {
      if (aint == null) {
         return 0;
      }

      if (aint.length == 1) {
         return aint[0];
      }

      int i = 0;
      int[] aint1 = aint;
      int j = aint.length;

      int k;
      for (int j1 = k = 0; j1 < j; j1 = k) {
         int l = aint1[k];
         k++;
         i += l;
      }

      if (i > 0) {
         int i1;
         if ((i1 = this.spr_u2018_.spr_u3181__u2522_/* $VF was: sprㆁ┢ */(i)) >= 0) {
            return (Integer)this.spr_u2018_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i1);
         }

         j = this.spr_u2026_;
         this.spr_u2018_.spr_u222B__u2514_/* $VF was: spr∫└ */(i, j);
         this.spr_u2026_--;
         return j;
      } else {
         return 0;
      }
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u201D_ = s;
   }

   public sprdsp spr_u2153__u251D_/* $VF was: spr⅓┝ */() {
      return this.spr_u203C_;
   }

   public sprdsp spr_u232B__u2510_/* $VF was: spr⌫┐ */() {
      return this.spr_u201C_;
   }

   public abstract void spr_u2120__u2524_/* $VF was: spr℠┤ */(spreen spreen);

   public sprfzo spr_u251E__u2510_/* $VF was: spr┞┐ */() {
      return this.spr_u2031_;
   }

   public void spr_u3028__u251D_/* $VF was: spr〨┝ */(String s) {
      Iterator iterator;
      Iterator iterator1 = iterator = new sprcop(s).iterator();

      while (iterator1.hasNext()) {
         int i = (Integer)iterator.next();
         iterator1 = iterator;
         this.spr_u3027__u2524_/* $VF was: spr〧┤ */(i);
      }
   }

   public abstract void spr_u2512__u250A_/* $VF was: spr┒┊ */(spreen spreen);
}
