package com.spire.presentation.packages;

@sprtea
public class sprsjp {
   private sprruo spr_u2031_;

   public void spr_u2585__u251E_/* $VF was: spr▅┞ */(short i) {
      this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }

   public sprsjp(sprruo sprruo) {
      this.spr_u2031_ = sprruo;
   }

   public void spr_u2513__u2526_/* $VF was: spr┓┦ */(int[] aint, short i) {
      int[] aint1 = aint;
      int j = aint.length;

      int k;
      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         int l = aint1[k];
         switch (i) {
            case 1:

               this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)l);
               break;
            case 2:
               this.spr_u2031_.spr_u251B__u2517_/* $VF was: spr┛┗ */(l);
               break;
            case 3:
               this.spr_u2031_.spr_u2527__u2517_/* $VF was: spr┧┗ */(l);
               break;
            case 4:
               this.spr_u2031_.spr_u2121__u251A_/* $VF was: spr℡┚ */(l);
               break;
            default:
               throw new IllegalStateException(sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y3I%\\8O)I9\f2J;_8X}_4V8\u0002"));
         }
      }
   }

   public void spr_u2551__u2444_/* $VF was: spr║⑄ */(byte[] abyte) {
      this.spr_u2031_.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
   }

   public void spr_u2019__u2526_/* $VF was: spr’┦ */(short i) {
      if (i >= 0 && i <= 4) {
         this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
      } else {
         throw new IllegalStateException(sprnip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0001.\u000e4\u0006<O7\t>\u001c=\u001bv"));
      }
   }

   public void spr_u252E__u2526_/* $VF was: spr┮┦ */(int i) {
      this.spr_u2031_.spr_u251B__u2517_/* $VF was: spr┛┗ */(i & 65535);
   }
}
