package com.spire.presentation.drawing;

public class GradientStop {
   private float spr_u201D_;
   private ColorFormat spr_u2031_;

   public void spr_u2542__u253A_/* $VF was: spr╂┺ */(GradientStopData gradientstopdata) {
      this.spr_u201D_ = gradientstopdata.getPosition();
      this.spr_u2031_.spr_u224C__u2557_/* $VF was: spr≌╗ */(gradientstopdata.spr_u2121__u2539_/* $VF was: spr℡┹ */());
   }

   public ColorFormat getColor() {
      return this.spr_u2031_;
   }

   public GradientStop(float f, ColorFormat colorformat) {
      this.setPosition(f);
      this.spr_u2031_ = colorformat;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 5 << 3 ^ 2 ^ 5;
      int i2 = (2 ^ 5) << 3 ^ 5;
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

   public float getPosition() {
      return this.spr_u201D_;
   }

   public void setPosition(float f) {
      if (f < 0.0F) {
         f = 0.0F;
      }

      if (f > 1.0F) {
         f = 1.0F;
      }

      this.spr_u201D_ = f;
   }
}
