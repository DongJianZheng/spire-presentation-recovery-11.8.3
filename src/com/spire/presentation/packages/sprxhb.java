package com.spire.presentation.packages;

public class sprxhb implements sprsa {
   public final java.lang.String spr_u201D_;
   public final sprcfb spr_u2031_;

   public sprxhb(sprcfb sprcfb, String s) {
      this.spr_u2031_ = sprcfb;
      this.spr_u201D_ = s;
   }

   @Override
   public byte[] spr_u2521_/* $VF was: spr┡ */(byte[] abyte, byte[] abyte1) throws sprkza {
      if (this.spr_u2031_.spr_u201D_ == null) {
         throw new sprzdb(
            sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")\u0005\n\u0017\u000e\u000b\u000b\u0000Y\r\nD\u0017\u0011\u0015\bUD\u001b\u0011\rD\u0018D\t\u0005\n\u0017\u000e\u000b\u000b\u0000Y\r\nD\u000b\u0001\b\u0011\u0010\u0016\u001c\u0000"
            )
         );
      } else {
         return sprgza.spr_u2157__u2042_/* $VF was: spr⅗⁂ */(false, sprbfb.spr_u00A7__u203B_/* $VF was: spr§※ */(this.spr_u2031_.spr_u2031_), abyte, this.spr_u2031_.spr_u201D_, this.spr_u201D_, abyte1);
      }
   }
}
