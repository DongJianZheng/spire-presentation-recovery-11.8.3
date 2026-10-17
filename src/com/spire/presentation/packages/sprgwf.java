package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprgwf extends sprgye {
   private final sprztf[] spr_u2031_;

   public sprztf[] spr_u257C__u2243_/* $VF was: spr╼≃ */() {
      return this.spr_u2031_;
   }

   public int spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      return this.spr_u2031_.length;
   }

   public sprgwf(sprztf[] asprztf, SecureRandom securerandom) {
      super(securerandom, sprpag.spr_u21AE__u224B_/* $VF was: spr↮≋ */(asprztf[0]));
      if (asprztf.length != 0 && asprztf.length <= 8) {
         this.spr_u2031_ = asprztf;
      } else {
         throw new IllegalArgumentException(
            sprqyo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u00065\u0019\b\u000b*\u000b5\u000f,\u000f*\u0019x\u0006=\u0004?\u001e0J+\u00027\u001f4\u000ex\b=J:\u000f,\u001d=\u000f6JiJ9\u0004<J`J1\u0004;\u0006-\u00191\u001c="
            )
         );
      }
   }
}
