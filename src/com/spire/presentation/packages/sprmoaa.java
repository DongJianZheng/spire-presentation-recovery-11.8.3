package com.spire.presentation.packages;

public class sprmoaa {
   private float[][] spr_u2031_;

   public static sprmoaa spr_u21C7__u25A2_/* $VF was: spr⇇▢ */(float f, float f1, float f2) {
      return new sprmoaa(1.0F, 0.0F, 0.0F, f, 0.0F, 1.0F, 0.0F, f1, 0.0F, 0.0F, 1.0F, f2, 0.0F, 0.0F, 0.0F, 1.0F);
   }

   public sprmoaa() {
      float[][] afloat4 = new float[4][];
      boolean flag = true;
      float[] afloat = new float[4];
      boolean flag1 = true;
      afloat[0] = 1.0F;
      afloat[1] = 0.0F;
      afloat[2] = 0.0F;
      afloat[3] = 0.0F;
      afloat4[0] = afloat;
      float[] afloat1 = new float[4];
      flag1 = true;
      afloat1[0] = 0.0F;
      afloat1[1] = 1.0F;
      afloat1[2] = 0.0F;
      afloat1[3] = 0.0F;
      afloat4[1] = afloat1;
      float[] afloat2 = new float[4];
      flag1 = true;
      afloat2[0] = 0.0F;
      afloat2[1] = 0.0F;
      afloat2[2] = 1.0F;
      afloat2[3] = 0.0F;
      afloat4[2] = afloat2;
      float[] afloat3 = new float[4];
      flag1 = true;
      afloat3[0] = 0.0F;
      afloat3[1] = 0.0F;
      afloat3[2] = 0.0F;
      afloat3[3] = 1.0F;
      afloat4[3] = afloat3;
      this.spr_u2031_ = afloat4;
   }

   public sprmoaa(
      float f,
      float f1,
      float f2,
      float f3,
      float f4,
      float f5,
      float f6,
      float f7,
      float f8,
      float f9,
      float f10,
      float f11,
      float f12,
      float f13,
      float f14,
      float f15
   ) {
      float[][] afloat4 = new float[4][];
      boolean flag = true;
      float[] afloat = new float[4];
      boolean flag1 = true;
      afloat[0] = f;
      afloat[1] = f1;
      afloat[2] = f2;
      afloat[3] = f3;
      afloat4[0] = afloat;
      float[] afloat1 = new float[4];
      flag1 = true;
      afloat1[0] = f4;
      afloat1[1] = f5;
      afloat1[2] = f6;
      afloat1[3] = f7;
      afloat4[1] = afloat1;
      float[] afloat2 = new float[4];
      flag1 = true;
      afloat2[0] = f8;
      afloat2[1] = f9;
      afloat2[2] = f10;
      afloat2[3] = f11;
      afloat4[2] = afloat2;
      float[] afloat3 = new float[4];
      flag1 = true;
      afloat3[0] = f12;
      afloat3[1] = f13;
      afloat3[2] = f14;
      afloat3[3] = f15;
      afloat4[3] = afloat3;
      this.spr_u2031_ = afloat4;
   }

   public sprmoaa(sprmoaa sprmoaa) {
      this.spr_u2031_ = new float[4][4];
      int a;
      if (sprmoaa != null) {
         int ax;
         for (int l = a = 0; l < 4; l = ++a) {
            for (int k = ax = 0; k < 4; k = ax) {
               float[] afloat = this.spr_u2031_[a];
               float[] afloat1 = sprmoaa.spr_u2031_[a];
               int i1 = ax;
               float f = afloat1[ax];
               ax++;
               afloat[i1] = f;
            }
         }
      }
   }

   public static sprmoaa spr_u2046__u25A2_/* $VF was: spr⁆▢ */(float f, float f1, float f2) {
      return new sprmoaa(f, 0.0F, 0.0F, 0.0F, 0.0F, f1, 0.0F, 0.0F, 0.0F, 0.0F, f2, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
   }

   public static sprmoaa spr_u215B__u25A4_/* $VF was: spr⅛▤ */(float f) {
      float f1 = (float)Math.sin(f / 180.0F * Math.PI);
      float f2 = (float)Math.cos(f / 180.0F * Math.PI);
      return new sprmoaa(f2, 0.0F, -f1, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, f1, 0.0F, f2, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
   }

   public void spr_u2157__u25A4_/* $VF was: spr⅗▤ */(sprdzaa[] asprdzaa) {
      int a;
      for (int j = a = 0; j < asprdzaa.length; j = a) {
         sprdzaa ax;
         sprdzaa sprdzaax = ax = asprdzaa[a];
         float axx = sprdzaax.spr_u201D_ * this.spr_u2031_[0][0] + ax.spr_u203C_ * this.spr_u2031_[1][0] + ax.spr_u2031_ * this.spr_u2031_[2][0] + this.spr_u2031_[3][0];
         float axxx = sprdzaax.spr_u201D_ * this.spr_u2031_[0][1] + ax.spr_u203C_ * this.spr_u2031_[1][1] + ax.spr_u2031_ * this.spr_u2031_[2][1] + this.spr_u2031_[3][1];
         float axxxx = ax.spr_u201D_ * this.spr_u2031_[0][2] + ax.spr_u203C_ * this.spr_u2031_[1][2] + ax.spr_u2031_ * this.spr_u2031_[2][2] + this.spr_u2031_[3][2];
         float axxxxx = sprdzaax.spr_u201D_ * this.spr_u2031_[0][3] + ax.spr_u203C_ * this.spr_u2031_[1][3] + ax.spr_u2031_ * this.spr_u2031_[2][3] + this.spr_u2031_[3][3];
         asprdzaa[a].spr_u201D_ = axx / axxxxx;
         asprdzaa[a].spr_u203C_ = axxx / axxxxx;
         sprdzaa sprdzaaxx = asprdzaa[a];
         a++;
         sprdzaaxx.spr_u2031_ = axxxx / axxxxx;
      }
   }

   public void spr_u3004__u25A2_/* $VF was: spr〄▢ */(sprmoaa sprmoaa) {
      this.spr_u25CD__u25A2_/* $VF was: spr◍▢ */(sprmoaa, 0);
   }

   public static sprmoaa spr_u258E__u25A2_/* $VF was: spr▎▢ */(float f, float f1, float f2) {
      return new sprmoaa(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, f, f1, f2, 1.0F);
   }

   public void spr_u257F__u25A4_/* $VF was: spr╿▤ */(sprdzaa[] asprdzaa) {
      int a;
      for (int j = a = 0; j < asprdzaa.length; j = a) {
         sprdzaa ax;
         sprdzaa sprdzaax = ax = asprdzaa[a];
         float axx = sprdzaax.spr_u201D_ * this.spr_u2031_[0][0] + ax.spr_u203C_ * this.spr_u2031_[1][0] + ax.spr_u2031_ * this.spr_u2031_[2][0];
         float axxx = sprdzaax.spr_u201D_ * this.spr_u2031_[0][1] + ax.spr_u203C_ * this.spr_u2031_[1][1] + ax.spr_u2031_ * this.spr_u2031_[2][1];
         float axxxx = ax.spr_u201D_ * this.spr_u2031_[0][2] + ax.spr_u203C_ * this.spr_u2031_[1][2] + ax.spr_u2031_ * this.spr_u2031_[2][2];
         float axxxxx = sprdzaax.spr_u201D_ * this.spr_u2031_[0][3] + ax.spr_u203C_ * this.spr_u2031_[1][3] + ax.spr_u2031_ * this.spr_u2031_[2][3] + this.spr_u2031_[3][3];
         asprdzaa[a].spr_u201D_ = axx / axxxxx;
         asprdzaa[a].spr_u203C_ = axxx / axxxxx;
         sprdzaa sprdzaaxx = asprdzaa[a];
         a++;
         sprdzaaxx.spr_u2031_ = axxxx / axxxxx;
      }
   }

   public sprmoaa(sprqgp sprqgp) {
      this();
      this.spr_u2031_[0][0] = sprqgp.spr_u254B__u2527_/* $VF was: spr╋┧ */();
      this.spr_u2031_[0][1] = sprqgp.spr_u2534__u2520_/* $VF was: spr┴┠ */();
      this.spr_u2031_[1][0] = sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */();
      this.spr_u2031_[1][1] = sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */();
      this.spr_u2031_[3][0] = sprqgp.spr_u251F__u2520_/* $VF was: spr┟┠ */();
      this.spr_u2031_[3][1] = sprqgp.spr_u2505__u2527_/* $VF was: spr┅┧ */();
   }

   public static sprmoaa spr_u250F__u25A2_/* $VF was: spr┏▢ */(float f) {
      float f1 = (float)Math.sin(f / 180.0F * Math.PI);
      float f2 = (float)Math.cos(f / 180.0F * Math.PI);
      return new sprmoaa(f2, f1, 0.0F, 0.0F, -f1, f2, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
   }

   public static sprmoaa spr_u25A2__u25A2_/* $VF was: spr▢▢ */(float f) {
      return new sprmoaa(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, f, 0.0F, 0.0F, 0.0F, 1.0F);
   }

   public void spr_u25CD__u25A2_/* $VF was: spr◍▢ */(sprmoaa sprmoaa, int i) {
      float[][] afloat = new float[4][4];
      float[][] afloat1;
      float[][] afloat2;
      if (i == 1) {
         afloat1 = this.spr_u2031_;
         afloat2 = sprmoaa.spr_u2031_;
      } else {
         afloat1 = sprmoaa.spr_u2031_;
         afloat2 = this.spr_u2031_;
      }

      int a;
      int ax;
      for (int j1 = a = 0; j1 < 4; j1 = ++a) {
         for (int l = ax = 0; l < 4; l = ax) {
            float[] afloat3 = afloat[a];
            float f1 = afloat1[a][0];
            float[] afloat4 = afloat2[0];
            int i1 = ax;
            float f = f1 * afloat4[ax] + afloat1[a][1] * afloat2[1][ax] + afloat1[a][2] * afloat2[2][ax] + afloat1[a][3] * afloat2[3][ax];
            ax++;
            afloat3[i1] = f;
         }
      }

      this.spr_u2031_ = afloat;
   }

   public static sprmoaa spr_u25A0__u25A2_/* $VF was: spr■▢ */(float f) {
      float f1 = (float)Math.sin(f / 180.0F * Math.PI);
      float f2 = (float)Math.cos(f / 180.0F * Math.PI);
      return new sprmoaa(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, f2, f1, 0.0F, 0.0F, -f1, f2, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
   }
}
