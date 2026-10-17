package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprimk {
   private sprhsm spr_u201C_;
   private sprckm spr_u2018_;
   private sprqum spr_u2020_;
   private sprfnm spr_u2026_;
   private static final byte[] spr_u203C_;
   private sprrnm spr_u201D_;
   private sprrnm spr_u2031_;

      public sprimk(com.spire.presentation.packages.sprhsm arg0, com.spire.presentation.packages.sprfnm arg1, com.spire.presentation.packages.sprqum arg2, com.spire.presentation.packages.sprckm arg3, com.spire.presentation.packages.sprrnm arg4, com.spire.presentation.packages.sprrnm arg5) {
      super();
      this.spr_u201C_ = arg0;
      this.spr_u2026_ = arg1;
      this.spr_u2020_ = arg2;
      this.spr_u2018_ = arg3;
      this.spr_u201D_ = arg4;
      this.spr_u2031_ = arg5;
      return;
   }


   static {
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = 0;
      spr_u203C_ = abyte;
   }

   public sprzik spr_u2531__u2446_/* $VF was: spr┱⑆ */(sprqz sprqz) throws sprbjk {
      try {
         sprkom sprkom = this.spr_u2030__u2022_/* $VF was: spr‰• */();
         OutputStream outputstream = sprqz.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(sprkom.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return new sprzik(new sprzkm(sprkom, sprqz.spr_u2046_/* $VF was: spr⁆ */()));
      } catch (Exception exception) {
         throw new sprbjk(
            new StringBuilder().insert(0, sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("f#r/\u007f(39|mc?|.v>`m`$t#r9f?vw3")).append(exception.getMessage()).toString(),
            exception
         );
      }
   }

   private com.spire.presentation.packages.sprkom spr_u2030__u2022_() {
      com.spire.presentation.packages.sprycn recoveredValue4 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(64), (int)(41), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((com.spire.presentation.packages.sprimk.spr_u203C_))))));
      com.spire.presentation.packages.sprycn recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkom recoveredValue13 = new com.spire.presentation.packages.sprkom((com.spire.presentation.packages.sprnvm)(recoveredValue5), (com.spire.presentation.packages.sprhsm)((((com.spire.presentation.packages.sprimk)(this)).spr_u201C_)), (com.spire.presentation.packages.sprfnm)((((com.spire.presentation.packages.sprimk)(this)).spr_u2026_)), (com.spire.presentation.packages.sprqum)((((com.spire.presentation.packages.sprimk)(this)).spr_u2020_)), (com.spire.presentation.packages.sprckm)((((com.spire.presentation.packages.sprimk)(this)).spr_u2018_)), (com.spire.presentation.packages.sprrnm)((((com.spire.presentation.packages.sprimk)(this)).spr_u201D_)), (com.spire.presentation.packages.sprrnm)((((com.spire.presentation.packages.sprimk)(this)).spr_u2031_)));
      return (com.spire.presentation.packages.sprkom)(recoveredValue13);
   }
}
