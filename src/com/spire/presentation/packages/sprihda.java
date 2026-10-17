package com.spire.presentation.packages;

public class sprihda extends sprfjda {
   private static byte[] spr_u2031_;

   static {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 83;
      abyte[1] = 82;
      abyte[2] = 86;
      abyte[3] = 82;
      spr_u2031_ = abyte;
   }

   @Override
   public void spr_u2511__u253A_/* $VF was: spr┑┺ */() {
      super.spr_u2511__u253A_/* $VF was: spr┑┺ */();
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u25A5__u215C_/* $VF was: spr▥⅜ */(2);
   }

   @Override
   public void spr_u2532__u215D_/* $VF was: spr┲⅝ */() {
      sprbhda sprbhda = new sprbhda(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__uFE34_/* $VF was: spr⅞︴ */());
      byte[] abyte = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u222D__u215D_/* $VF was: spr∭⅝ */().spr_u2584__u222B_/* $VF was: spr▄∫ */();
      sprbhda.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, 0, abyte.length, abyte, 0);
      sprbhda.spr_u2555__u2019_/* $VF was: spr╕’ */(spr_u2031_, 0, spr_u2031_.length, spr_u2031_, 0);
      sprbhda.spr_u222D__u2019_/* $VF was: spr∭’ */(sprsnda.spr_u2026_, 0, 0);
      byte[] abyte1 = this.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031__u2013_/* $VF was: spr‱– */(), 11));
      if (!spr_u25A0__u215C_/* $VF was: spr■⅜ */(sprbhda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */(), abyte1)) {
         throw new sprjmda((byte)71, sprwwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cc#l9d1-\u0006h'{0\u007f\u0013d;d&e0iu`0~&l2hu\u007f0n0d#h1#"));
      }
   }

   public sprihda(sprmqda sprmqda, byte[] abyte) {
      super(sprmqda, (byte)20, abyte);
   }

   @Override
   public void spr_u2542__u215D_/* $VF was: spr╂⅝ */() {
      byte[] abyte = this.spr_u2046__u2514_/* $VF was: spr⁆└ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031__u2013_/* $VF was: spr‱– */(), 11));
      spryvda spryvda = new spryvda();
      byte[] abyte1 = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u222D__u215D_/* $VF was: spr∭⅝ */().spr_u2584__u222B_/* $VF was: spr▄∫ */();
      byte[] abyte2 = spryvda.spr_u2159__u215B_/* $VF was: spr⅙⅛ */(abyte1, 0, abyte1.length);
      if (!spr_u25A0__u215C_/* $VF was: spr■⅜ */(
         this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
            .spr_u2102__u2511_/* $VF was: sprℂ┑ */()
            .spr_u2531_/* $VF was: spr┱ */()
            .spr_u2449__u215B_/* $VF was: spr⑉⅛ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u215E__uFE34_/* $VF was: spr⅞︴ */(), "server finished", abyte2, 12),
         abyte
      )) {
         throw new sprjmda(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cp#\u007f9w1>\u0006{'h0l\u0013w;w&v0zus0m&\u007f2{ul0}0w#{10"));
      }
   }
}
