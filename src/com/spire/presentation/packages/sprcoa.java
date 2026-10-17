package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbwn;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.spryce;
public class sprcoa {
   private spryce spr_u2031_;

   public int spr_u2514__u201D_/* $VF was: spr└” */() {
      return this.spr_u2042__u2021_/* $VF was: spr⁂‡ */(this.spr_u2031_.spr_u2514__u201D_/* $VF was: spr└” */());
   }

   @Override
   public String toString() {
      return this.spr_u252C__u201D_/* $VF was: spr┬” */()
         + "."
         + this.spr_u224C__u2021_/* $VF was: spr≌‡ */(this.spr_u253F__u201D_/* $VF was: spr┿” */())
         + this.spr_u224C__u2021_/* $VF was: spr≌‡ */(this.spr_u2514__u201D_/* $VF was: spr└” */());
   }

   public sprcoa(spryce spryce) {
      this.spr_u2031_ = spryce;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 5 << 4 ^ 1 << 1;
      int i2 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public int spr_u252C__u201D_/* $VF was: spr┬” */() {
      return this.spr_u2042__u2021_/* $VF was: spr⁂‡ */(this.spr_u2031_.spr_u252C__u201D_/* $VF was: spr┬” */());
   }

   public int spr_u253F__u201D_/* $VF was: spr┿” */() {
      return this.spr_u2042__u2021_/* $VF was: spr⁂‡ */(this.spr_u2031_.spr_u253F__u201D_/* $VF was: spr┿” */());
   }

   private int spr_u2042__u2021_(sprooe arg0) {
      return arg0 != null ? arg0.spr_u2540_().intValue() : 0;
   }

   private /* synthetic */ String spr_u224C__u2021_(int arg0) {
        if (arg0 < 10) {
            return new StringBuilder().insert(0, sprbwn.spr_u2156__u201C_((String)"-=")).append(arg0).toString();
        }
        if (arg0 < 100) {
            return new StringBuilder().insert(0, "0").append(arg0).toString();
        }
        return Integer.toString(arg0);
    }
}
