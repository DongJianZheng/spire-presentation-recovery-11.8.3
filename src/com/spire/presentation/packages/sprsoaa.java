package com.spire.presentation.packages;

public class sprsoaa extends sprtqaa {
   public long spr_u2543__u25A4_/* $VF was: spr╃▤ */(int i) {
      if (i >= 0 && i < this.spr_u2528__u25A2_/* $VF was: spr┨▢ */()) {
         switch (this.spr_u244A__u25A2_/* $VF was: spr⑊▢ */()) {
            case 1:

               return this.spr_u2540_/* $VF was: spr╀ */()[6 + i] & 0xFF;
            case 2:
               return sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 2);
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            default:
               return sprtxaa.spr_u2154__u25A5_/* $VF was: spr⅔▥ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 8);
            case 4:
               return sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 4);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int spr_u257A__u25A4_/* $VF was: spr╺▤ */() {
      return this.spr_u258D__u25A2_/* $VF was: spr▍▢ */() == 0 ? 0 : sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 2);
   }

   public long spr_u2545__u25A2_/* $VF was: spr╅▢ */(int i) {
      if (i >= 0 && i < this.spr_u2528__u25A2_/* $VF was: spr┨▢ */()) {
         switch (this.spr_u244A__u25A2_/* $VF was: spr⑊▢ */()) {
            case 1:

               return this.spr_u2540_/* $VF was: spr╀ */()[6 + i] & 0xFF;
            case 2:
               return sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 2);
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            default:
               return sprtxaa.spr_u2154__u25A5_/* $VF was: spr⅔▥ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 4);
            case 4:
               return sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 4);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void spr_u00AC__u224C_/* $VF was: spr¬≌ */(int i, long j) {
      if (i >= 0 && i < this.spr_u2528__u25A2_/* $VF was: spr┨▢ */()) {
         switch (this.spr_u244A__u25A2_/* $VF was: spr⑊▢ */()) {
            case 1:

               this.spr_u2540_/* $VF was: spr╀ */()[6 + i] = (byte)(j & 4294967295L);
               return;
            case 2:
               sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 2, (int)(j & 4294967295L));
               return;
            case 3:
            case 4:
            default:
               sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 4, j & 4294967295L);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public sprsoaa(int i, boolean j, int k) {
      super(i, (boolean)j, k);
   }

   @Override
   public void spr_u00A9__u258B_/* $VF was: spr©▋ */(sprujo sprujo) throws Exception {
      if (this.spr_u258D__u25A2_/* $VF was: spr▍▢ */() == 0) {
         byte[] abyte = new byte[0];
         boolean flag = true;
         this.spr_u25A5__u232D_/* $VF was: spr▥⌭ */(abyte);
      } else {
         int a = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         int ax = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         short axx;
         if ((axx = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */()) < 0) {
            axx = (short)(-axx >> 2);
         }

         int axxx = axx * (a & '\uffff');
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - 6L);
         if (this.spr_u258D__u25A2_/* $VF was: spr▍▢ */() == 0) {
            this.spr_u25A5__u232D_/* $VF was: spr▥⌭ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(6));
         } else if (this.spr_u258D__u25A2_/* $VF was: spr▍▢ */() == axxx) {
            this.spr_u25A5__u232D_/* $VF was: spr▥⌭ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(axxx + 6));
         } else {
            this.spr_u25A5__u232D_/* $VF was: spr▥⌭ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u258D__u25A2_/* $VF was: spr▍▢ */()));
         }
      }
   }

   public int spr_u2528__u25A2_/* $VF was: spr┨▢ */() {
      return this.spr_u258D__u25A2_/* $VF was: spr▍▢ */() == 0 ? 0 : sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 0);
   }

   public short spr_u244A__u25A2_/* $VF was: spr⑊▢ */() {
      int i = this.spr_u258D__u25A2_/* $VF was: spr▍▢ */() == 0 ? 0 : sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(this.spr_u2540_/* $VF was: spr╀ */(), 4);
      return (short)(i < 0 ? (short)(-i >> 2) : i);
   }

   public sprsoaa(int i, int j, int k) {
      super(i, true, 6 + j * k);
      this.spr_u2103__u25A2_/* $VF was: spr℃▢ */(6 + j * k);
      byte[] abyte = new byte[this.spr_u258D__u25A2_/* $VF was: spr▍▢ */()];
      boolean flag = true;
      this.spr_u25A5__u232D_/* $VF was: spr▥⌭ */(abyte);
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 0, j);
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 2, j + 3 & -4);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(this.spr_u2540_/* $VF was: spr╀ */(), 4, (short)k);
   }

   public long spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i >= 0 && i < this.spr_u2528__u25A2_/* $VF was: spr┨▢ */()) {
         switch (this.spr_u244A__u25A2_/* $VF was: spr⑊▢ */()) {
            case 1:

               return this.spr_u2540_/* $VF was: spr╀ */()[6 + i] & 0xFF;
            case 2:
               return sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 2);
            case 3:
            case 4:
            default:
               return sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(this.spr_u2540_/* $VF was: spr╀ */(), 6 + i * 4);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }
}
