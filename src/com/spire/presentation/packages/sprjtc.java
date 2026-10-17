package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprjtc {
   private sprobe spr_u201C_;
   private sprkfe spr_u2018_;
   private sprkfe spr_u2020_;
   private sprtee spr_u2026_;
   private sprghe spr_u203C_;
   private sprvae spr_u201D_;
   private static final byte[] spr_u2031_;

   static {
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = 0;
      spr_u2031_ = abyte;
   }

      public sprjtc(com.spire.presentation.packages.sprtee arg0, com.spire.presentation.packages.sprvae arg1, com.spire.presentation.packages.sprobe arg2, com.spire.presentation.packages.sprghe arg3, com.spire.presentation.packages.sprkfe arg4, com.spire.presentation.packages.sprkfe arg5) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u201C_ = arg2;
      this.spr_u203C_ = arg3;
      this.spr_u2018_ = arg4;
      this.spr_u2020_ = arg5;
      return;
   }


   public spracd spr_u2593__u2031_/* $VF was: spr▓‱ */(sprrc sprrc) throws spriad {
      try {
         sprtpe sprtpe = this.spr_u2030__u2022_/* $VF was: spr‰• */();
         OutputStream outputstream = sprrc.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(sprtpe.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return new spracd(new sprgue(sprtpe, sprrc.spr_u2046_/* $VF was: spr⁆ */()));
      } catch (Exception exception) {
         throw new spriad(
            new StringBuilder()
               .insert(
                  0,
                  sprgpx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0013\u0015\u0007\u0019\n\u001eF\u000f\t[\u0016\t\t\u0018\u0003\b\u0015[\u0015\u0012\u0001\u0015\u0007\u000f\u0013\t\u0003AF"
                  )
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   private com.spire.presentation.packages.sprtpe spr_u2030__u2022_() {
      com.spire.presentation.packages.sprgwe recoveredValue2 = new com.spire.presentation.packages.sprgwe((int)(41), (byte[])((com.spire.presentation.packages.sprjtc.spr_u2031_)));
      com.spire.presentation.packages.sprgwe recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprtpe recoveredValue11 = new com.spire.presentation.packages.sprtpe((com.spire.presentation.packages.sprgwe)(recoveredValue3), (com.spire.presentation.packages.sprtee)((((com.spire.presentation.packages.sprjtc)(this)).spr_u2026_)), (com.spire.presentation.packages.sprvae)((((com.spire.presentation.packages.sprjtc)(this)).spr_u201D_)), (com.spire.presentation.packages.sprobe)((((com.spire.presentation.packages.sprjtc)(this)).spr_u201C_)), (com.spire.presentation.packages.sprghe)((((com.spire.presentation.packages.sprjtc)(this)).spr_u203C_)), (com.spire.presentation.packages.sprkfe)((((com.spire.presentation.packages.sprjtc)(this)).spr_u2018_)), (com.spire.presentation.packages.sprkfe)((((com.spire.presentation.packages.sprjtc)(this)).spr_u2020_)));
      return (com.spire.presentation.packages.sprtpe)(recoveredValue11);
   }
}
