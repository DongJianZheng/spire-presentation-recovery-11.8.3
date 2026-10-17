package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;

public class sprugg {
   public static boolean spr_u2327__u2327_/* $VF was: spr⌧⌧ */(sprmqg sprmqg, sprhk sprhk) throws sprhng {
      sprurm[] asprurm = sprmqg.spr_u215C__u2328_/* $VF was: spr⅜⌨ */(new sprlem(sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("a#b;}5g=}<}<b9c?d#k=};}?")));
      spring spring = new spring(asprurm[0]);
      asprurm = sprmqg.spr_u215C__u2328_/* $VF was: spr⅜⌨ */(
         new sprlem(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004K\u0007S\u0018]\u0002U\u0018T\u0018T\u0007Q\u0006W\u0001K\u000eU\u0018S\u0018V"))
      );
      sprlqm sprlqm = sprmqg.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u2153__u2031_/* $VF was: spr⅓‱ */();
      sprrvm sprrvmxx = new sprrvm();
      sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprlqm.spr_u201D_/* $VF was: spr” */());
      sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprlqm.spr_u2019__u203B_/* $VF was: spr’※ */());
      sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprlqm.spr_u2503__u203B_/* $VF was: spr┃※ */());
      sprrvm sprrvmx = new sprrvm();
      Enumeration enumeration = sprlqm.spr_u2042_/* $VF was: spr⁂ */().spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration.hasMoreElements()) {
         sprurm sprurm;
         if (!(sprurm = com.spire.presentation.packages.sprurm.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement()))
            .spr_u2509__u21C6_/* $VF was: spr┉⇆ */()
            .spr_u2327__u222E_/* $VF was: spr⌧∮ */(new sprlem(sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("a#b;}5g=}<}<b9c?d#k=};}>")))) {
            sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprurm);
         }
      }

      sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, new sprocn(sprrvmx)));
      sprrvm sprrvmxx__local31_14 = new sprrvm();
      sprrvmxx__local31_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvmxx__local31_14));
      sprrvmxx__local31_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(spring.spr_u2518__u203B_/* $VF was: spr┘※ */());
      sprrvmxx__local31_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(asprurm[0].spr_u2500__u21C7_/* $VF was: spr─⇇ */()[0]);
      return new sprmqg(sprmzh.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvmxx__local31_14))).spr_u233C__u2327_/* $VF was: spr⌼⌧ */(sprhk);
   }

   public static sprrdm spr_u2584__u2327_/* $VF was: spr▄⌧ */(spring spring) throws IOException {
      return null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (3 ^ 5) << 3 ^ 5;
      int i1 = 3 << 3 ^ 4;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }
}
