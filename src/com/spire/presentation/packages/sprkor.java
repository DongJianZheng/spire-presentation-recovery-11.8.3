package com.spire.presentation.packages;

public class sprkor {
   private sprmzo spr_u2031_;

   public int[] spr_u252D__u2526_/* $VF was: spr┭┦ */(short i, int j) {
      int[] aint1 = new int[j];
      boolean flag = true;
      int[] aint = aint1;
      byte[] abyte = this.spr_u2031_.spr_u2046__u2514_/* $VF was: spr⁆└ */(i * j);

      int a;
      int ax;
      for (int i1 = a = 0; i1 < j; i1 = ++a) {
         for (int j1 = ax = 0; j1 < i; j1 = ++ax) {
            aint[a] |= abyte[a * i + ax] & 255;
            if (i - ax - 1 > 0) {
               aint[a] <<= 8;
            }
         }
      }

      return aint;
   }

   public sprmzo spr_u2578__u2540_/* $VF was: spr╸╀ */() {
      return this.spr_u2031_;
   }

   public sprkor(sprmzo sprmzo) {
      this.spr_u2031_ = sprmzo;
   }

   public short spr_u2532__u251E_/* $VF was: spr┲┞ */() {
      return this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */();
   }

   public int spr_u215B__u251E_/* $VF was: spr⅛┞ */() {
      return this.spr_u2031_.spr_u201C__u2514_/* $VF was: spr“└ */();
   }

   public sprjir spr_u21A0__u2526_/* $VF was: spr↠┦ */() {
      return new sprjir(this);
   }

   public short spr_u2525__u2526_/* $VF was: spr┥┦ */() {
      return this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */();
   }
}
