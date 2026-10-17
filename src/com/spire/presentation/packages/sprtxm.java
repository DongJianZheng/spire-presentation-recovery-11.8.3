package com.spire.presentation.packages;

@sprtea
public class sprtxm extends spreen {
   private sprygn spr_u203C_;
   private int spr_u201D_;
   private spreen spr_u2031_;

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      throw new UnsupportedOperationException();
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_ == 0) {
         throw new UnsupportedOperationException();
      }

      byte[] abyte3 = new byte[j];
      byte b0 = 1;
      byte[] abyte1 = abyte3;
      int k = this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, j);
      abyte3 = new byte[0];
      b0 = 1;
      byte[] abyte2 = abyte3;

      try {
         abyte2 = this.spr_u203C_.spr_u2585__u2504_/* $VF was: spr▅┄ */(abyte1, k);
      } catch (sprrdn sprrdn) {
         sprrdn.printStackTrace();
      }

      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = i + l;
         b0 = abyte2[l];
         l++;
         abyte[j1] = b0;
      }

      return k;
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u201D_ == 1;
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new UnsupportedOperationException();
   }

   public sprtxm(spreen spreen, sprygn sprygn, int i) {
      this.spr_u203C_ = sprygn;
      this.spr_u2031_ = spreen;
      this.spr_u201D_ = i;
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u201D_ == 0;
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_ == 1) {
         throw new UnsupportedOperationException();
      }

      if (j != 0) {
         byte[] abyte1;
         if (i != 0) {
            byte[] abyte4 = new byte[j];
            byte b0 = 1;
            abyte1 = abyte4;

            int k;
            for (int l = k = 0; l < j; l = k) {
               int i1 = k;
               b0 = abyte[i + k];
               k++;
               abyte1[i1] = b0;
            }
         } else {
            abyte1 = abyte;
         }

         byte[] abyte3 = new byte[0];
         boolean flag = true;
         byte[] abyte2 = abyte3;

         label25: {
            try {
               abyte2 = this.spr_u203C_.spr_u258C__u2504_/* $VF was: spr▌┄ */(abyte1, j);
            } catch (sprrdn sprrdn) {
               sprrdn.printStackTrace();
               break label25;
            }

         }

         this.spr_u2031_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte2, 0, abyte2.length);
      }
   }
}
