package com.spire.presentation.packages;

public class sprtada {
   public spreen spr_u201D_;
   public sprgre spr_u2031_;

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public sprtada(spreen spreen) {
      if (spreen == null) {
         throw new sprkyja("data");
      }

      this.spr_u201D_ = spreen;

      try {
         sprkwe sprkwe = new sprkwe(spreen.spr_u2541__u2502_/* $VF was: spr╁│ */());
         this.spr_u2031_ = new sprgre((sprao)sprkwe.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
      } catch (ClassCastException classcastexception) {
         throw new sprybda(
            sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0004C\u0012V\u000fE\u001eC\u000e\u0006\u0005D\u0000C\tRJT\u000fG\u000eO\u0004AJE\u0005H\u001eC\u0004RD"),
            classcastexception
         );
      } catch (Exception exception) {
         throw new sprybda(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("JaFV`KsZjAm\u000eqKbJj@d\u000e`AmZf@w\u0000"), exception);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 3;
      int k1 = 4 << 4;
      int l1 = (3 ^ 5) << 3 ^ 4;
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
}
