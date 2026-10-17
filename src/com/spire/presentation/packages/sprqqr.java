package com.spire.presentation.packages;

import com.spire.presentation.ISlide;
import java.io.IOException;

public class sprqqr implements Runnable {
   private ISlide spr_u2026_;
   private spralq spr_u203C_;
   private int[] spr_u201D_;
   private sprmrz spr_u2031_;

   @Override
   public void run() {
      try {
         this.spr_u2026_.spr_u2102__u00B6_/* $VF was: sprℂ¶ */(this.spr_u2031_, this.spr_u203C_, this.spr_u201D_);
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   public sprqqr(ISlide islide, spralq spralq, sprmrz sprmrz, int[] aint) {
      this.spr_u2026_ = islide;
      this.spr_u2031_ = sprmrz;
      this.spr_u203C_ = spralq;
      this.spr_u201D_ = aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int k1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = 5 << 4 ^ 2 << 1;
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
