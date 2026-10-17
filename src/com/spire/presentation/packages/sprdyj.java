package com.spire.presentation.packages;

import java.security.interfaces.ECPublicKey;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class sprdyj implements sprxp {
   private final byte[] spr_u203C_;
   private final sprrr spr_u201D_;
   private final ECPublicKey spr_u2031_;

   @Override
   public sprjeh spr_u2589__u2013_/* $VF was: spr▉– */(byte[] abyte) {
      try {
         Cipher cipher;
         (cipher = this.spr_u201D_.spr_u2121_/* $VF was: spr℡ */(sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w$a9y5\u007f\u0007[\u0004Z#z1\u0000E\u0004")))
            .init(3, this.spr_u2031_, new sprzgi(this.spr_u203C_, true));
         byte[] abyte1 = cipher.wrap(new SecretKeySpec(abyte, sprhmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u001aj")));
         int i = (this.spr_u2031_.getParams().getCurve().getField().getFieldSize() + 7) / 8;
         sprdyj sprdyj;
         if (abyte1[0] == 4) {
            i = 2 * i + 1;
            sprdyj = this;
         } else {
            i++;
            sprdyj = this;
         }

         sprlem sprlem = com.spire.presentation.packages.sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(
            sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdyj.spr_u2031_.getEncoded()).spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */()
         );
         spruih spruih = com.spire.presentation.packages.spruih.spr_u244A__u232C_/* $VF was: spr⑊⌬ */()
            .spr_u00AE__u232D_/* $VF was: spr®⌭ */(sprgfh.spr_u2021__u232D_/* $VF was: spr‡⌭ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte1, 0, i)))
            .spr_u215F__u232D_/* $VF was: spr⅟⌭ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte1, i, i + abyte.length))
            .spr_u2510__u232E_/* $VF was: spr┐⌮ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte1, i + abyte.length, abyte1.length))
            .spr_u257B__u232D_/* $VF was: spr╻⌭ */();
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprhr.spr_u2026_)) {
            return sprjeh.spr_u2557__u232E_/* $VF was: spr╗⌮ */(spruih);
         } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spris.spr_uFE3B_)) {
            return sprjeh.spr_u232B__u2339_/* $VF was: spr⌫⌹ */(spruih);
         } else {
            throw new IllegalStateException(
               sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0002W\u0013[\u0000[\u0015\\\u0004\u0012\u001bW\t\u0012\u0013G\u0002D\u0015\u0012\u0019AP\\\u001fFPb]\u0000E\u0004P]\u0002\u00122@\u0011[\u001eB\u001f]\u001c\u0012 \u0000E\u0004\u0002\u0003"
               )
            );
         }
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   private sprdyj(java.security.interfaces.ECPublicKey arg0, byte[] arg1, com.spire.presentation.packages.sprrr arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg2;
   }

   public sprdyj(java.security.interfaces.ECPublicKey arg0, byte[] arg1, com.spire.presentation.packages.sprrr arg2, com.spire.presentation.packages.sprjwj arg3) {
      this((java.security.interfaces.ECPublicKey)(arg0), (byte[])(arg1), (com.spire.presentation.packages.sprrr)(arg2));
   }
}
