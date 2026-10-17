package com.spire.presentation.packages;

import java.util.Iterator;

public class sprveda {
   private final sprvz spr_u201D_;
   private final sprmy spr_u2031_ = sprkeda.spr_u2587__u2159_/* $VF was: spr▇⅙ */();

   public sprveda(sprww sprww) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = sprww.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprfvca sprfvca;
         sprmdda sprmdda = (sprfvca = (sprfvca)iterator.next()).spr_u2326__u215B_/* $VF was: spr⌦⅛ */();
         sprvz sprvzx;
         if ((sprvzx = (sprvz)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmdda)) == null) {
            sprvz sprvzx__local16_19;
            sprvzx__local16_19 = sprvzx__local16_19 = sprkeda.spr_u222C__u2159_/* $VF was: spr∬⅙ */(1);
            this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprmdda, sprvzx__local16_19);
         }

         sprvzx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprfvca);
      }

      this.spr_u201D_ = sprkeda.spr_u233E__u2159_/* $VF was: spr⌾⅙ */(sprww);
   }

   public sprww spr_u222B__u215B_/* $VF was: spr∫⅛ */(sprmdda sprmdda) {
      sprvz sprvz;
      return (sprvz = (sprvz)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmdda)) == null
         ? sprkeda.spr_u2587__u2158_/* $VF was: spr▇⅘ */()
         : sprkeda.spr_u233E__u2159_/* $VF was: spr⌾⅙ */(sprvz);
   }

   public sprfvca spr_u00B6__u215A_/* $VF was: spr¶⅚ */(sprmdda sprmdda) {
      sprvz sprvz;
      return (sprvz = (sprvz)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmdda)) == null ? null : (sprfvca)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   public sprww spr_u222D__u21A0_/* $VF was: spr∭↠ */() {
      return sprkeda.spr_u233E__u2159_/* $VF was: spr⌾⅙ */(this.spr_u201D_);
   }

   public sprfvca spr_u244A__u215A_/* $VF was: spr⑊⅚ */(sprmdda sprmdda) {
      return this.spr_u00B6__u215A_/* $VF was: spr¶⅚ */(sprmdda);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 3;
      int k1 = (3 ^ 5) << 4;
      int l1 = 4 << 3 ^ 2 ^ 5;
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
