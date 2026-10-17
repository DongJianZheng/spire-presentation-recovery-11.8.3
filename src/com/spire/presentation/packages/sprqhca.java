package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;

public class sprqhca {
   private boolean spr_u203C_;
   public sprffca spr_u201D_ = new sprffca();
   public sprhfca spr_u2031_ = new sprhfca();

   public void spr_u2505__u253B_/* $VF was: spr┅┻ */(sprkyq sprkyq) throws Exception {
      if (this.spr_u203C_) {
         this.spr_u2031_.spr_u2505__u253B_/* $VF was: spr┅┻ */(sprkyq);
      } else {
         this.spr_u201D_.spr_u2505__u253B_/* $VF was: spr┅┻ */(sprkyq);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 3 << 3 ^ 2;
      int i1 = 4 << 4 ^ 5;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 4;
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

   public sprqhca() {
      this.spr_u203C_ = false;
   }

   public void spr_u2154__u2109_/* $VF was: spr⅔℉ */(sprkyq sprkyq) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      try {
         if (sprkyq.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u25A0__u250E_/* $VF was: spr■┎ */().equals("http://schemas.microsoft.com/office/drawing/2014/chartex")) {
            this.spr_u203C_ = true;
            this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprkyq.spr_u252F__u253B_/* $VF was: spr┯┻ */());
         } else {
            this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprkyq.spr_u252F__u253B_/* $VF was: spr┯┻ */());
         }
      } catch (sprftaa sprftaa) {
         sprftaa.printStackTrace();
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
      }
   }
}
