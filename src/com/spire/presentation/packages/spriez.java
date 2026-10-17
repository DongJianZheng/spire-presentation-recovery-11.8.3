package com.spire.presentation.packages;

@sprrsa
public abstract class spriez implements sprxt {
   public static spriez spr_u2031_ = new sprjeja();

   public int spr_u251F__u258F_/* $VF was: spr┟▏ */(@sprbqa @sprkua char[] achar, int i, int j) {
      int k = 0;
      int l = 0;

      do {
         l = this.spr_u2532__u2514_/* $VF was: spr┲└ */(achar, i, j);
         i += l;
         k += l;
         j -= l;
      } while (l != 0 && j > 0);

      return k;
   }

   public int spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      return -1;
   }

   public String spr_u3004__u233A_/* $VF was: spr〄⌺ */() {
      sprghha sprghha = new sprghha();
      int i;
      while ((i = this.spr_u00A7_/* $VF was: spr§ */()) != -1) {
         if (i == 10) {
            break;
         }

         if (i == 13) {
            if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() == 10) {
               this.spr_u00A7_/* $VF was: spr§ */();
            }
            break;
         }

         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */((char)i);
      }

      return i == -1 && sprghha.spr_u2031__u2013_/* $VF was: spr‱– */() == 0 ? null : sprghha.toString();
   }

   public String spr_u232C__u2590_/* $VF was: spr⌬▐ */() {
      sprghha sprghha = new sprghha();
      spriez spriez = this;

      int i;
      while ((i = spriez.spr_u00A7_/* $VF was: spr§ */()) != -1) {
         spriez = this;
         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */((char)i);
      }

      return sprghha.toString();
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public int spr_u00A7_/* $VF was: spr§ */() {
      return -1;
   }

   public int spr_u2532__u2514_/* $VF was: spr┲└ */(@sprbqa @sprkua char[] achar, int i, int j) {
      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         int k;
         if ((k = this.spr_u00A7_/* $VF was: spr§ */()) == -1) {
            return l;
         }

         int j1 = i + l;
         char c0 = (char)k;
         l++;
         achar[j1] = c0;
      }

      return l;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (i) {
         sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
      }
   }
}
