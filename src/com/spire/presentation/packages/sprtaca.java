package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprtaca {
   private String spr_u201D_;
   private String spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("geoCache", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("provider", this.spr_u2031_);
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("binary", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u2517__u253B_/* $VF was: spr┗┻ */(this.spr_u201D_);
   }

   public String spr_u2513__u3020_/* $VF was: spr┓〠 */() {
      return this.spr_u201D_;
   }

   public String spr_u250F__u201C_/* $VF was: spr┏“ */() {
      return this.spr_u2031_;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("geoCache", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("provider");
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("binary", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         this.spr_u201D_ = sprhfrx.spr_u201D__u253B_/* $VF was: spr”┻ */();
      }
   }

   public void spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u2582__u3020_/* $VF was: spr▂〠 */(String s) {
      this.spr_u201D_ = s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = 4 << 4 ^ 2 ^ 5;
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
}
