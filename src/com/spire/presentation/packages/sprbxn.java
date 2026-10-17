package com.spire.presentation.packages;

@sprtea
public class sprbxn extends sprmvn {
   @sprtea
   public static sprzsp spr_u201D_ = new sprzsp();
   private static final byte spr_u2031_ = 63;

   @Override
   public void spr_u2531__u2510_/* $VF was: spr┱┐ */(spryjn spryjn) {
   }

   @Override
   public void spr_u2328__u2510_/* $VF was: spr⌨┐ */(spryjn spryjn) {
      spryjn.spr_u251D__u250B_/* $VF was: spr┝┋ */("<");
   }

   @Override
   public void spr_u2447__u2510_/* $VF was: spr⑇┐ */(spryjn spryjn) {
      spryjn.spr_u251D__u250B_/* $VF was: spr┝┋ */(">");
   }

   static {
      int i;
      for (int k = i = 32; k <= 126; k = i) {
         spr_u201D_.spr_u257D__u2020_/* $VF was: spr╽† */(i, i);
         spr_u201D_.spr_u257D__u2020_/* $VF was: spr╽† */(i + 61440, i++);
      }

      for (int j = i = 161; j <= 254; j = ++i) {
         if (i != 240) {
            spr_u201D_.spr_u257D__u2020_/* $VF was: spr╽† */(i, i);
            spr_u201D_.spr_u257D__u2020_/* $VF was: spr╽† */(i + 61440, i);
         }
      }
   }

   @Override
   public void spr_u2507__u250D_/* $VF was: spr┇┍ */(int i, int j, spryjn spryjn) {
      spryjn.spr_u251D__u250B_/* $VF was: spr┝┋ */(new String(sprznp.spr_u2546__u252A_/* $VF was: spr╆┪ */(spr_u2019__u2510_/* $VF was: spr’┐ */(j))));
   }


    private static  byte spr_u2019__u2510_(int arg0) {
        int n = spr_u201D_.spr_u2534_(arg0);
        if (sprzsp.spr_u2339__u2521_(n)) {
            return 63;
        }
        return (byte)n;
    }
}
