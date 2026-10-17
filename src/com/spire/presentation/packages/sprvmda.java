package com.spire.presentation.packages;

public class sprvmda extends sprfjda {
   private static byte[] spr_u2031_;

   @Override
   public void spr_u2511__u253A_/* $VF was: spr┑┺ */() {
      super.spr_u2511__u253A_/* $VF was: spr┑┺ */();
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2532__u215D_/* $VF was: spr┲⅝ */() {
      sprbhda sprbhda = new sprbhda(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__uFE34_/* $VF was: spr⅞︴ */());
      byte[] abyte = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u222D__u215D_/* $VF was: spr∭⅝ */().spr_u2584__u222B_/* $VF was: spr▄∫ */();
      sprbhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, 0, abyte.length, abyte, 0);
      sprbhda.spr_u2555__u2019_/* $VF was: spr╕’ */(spr_u2031_, 0, spr_u2031_.length, spr_u2031_, 0);
      sprbhda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprsnda.spr_u2026_, 0, 0);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(sprbhda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */());
   }

   public sprvmda(sprmqda sprmqda) {
      super(sprmqda, (byte)20);
   }

   static {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 67;
      abyte[1] = 76;
      abyte[2] = 78;
      abyte[3] = 84;
      spr_u2031_ = abyte;
   }

   @Override
   public void spr_u2542__u215D_/* $VF was: spr╂⅝ */() {
      spryvda spryvda = new spryvda();
      byte[] abyte = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u222D__u215D_/* $VF was: spr∭⅝ */().spr_u2584__u222B_/* $VF was: spr▄∫ */();
      byte[] abyte1 = spryvda.spr_u2159__u215B_/* $VF was: spr⅙⅛ */(abyte, 0, abyte.length);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(
         this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
            .spr_u2582__u215D_/* $VF was: spr▂⅝ */()
            .spr_u2531_/* $VF was: spr┱ */()
            .spr_u2449__u215B_/* $VF was: spr⑉⅛ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__uFE34_/* $VF was: spr⅞︴ */(), "client finished", abyte1, 12)
      );
   }
}
