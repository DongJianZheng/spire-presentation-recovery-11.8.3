package com.spire.presentation.packages;

import java.io.IOException;
import java.security.SecureRandom;

public class spraag extends spruwf {
   private sprxk spr_u2031_;

   public spruwf spr_u2476__u222F_/* $VF was: spr⑶∯ */(byte[] abyte) {
      this.spr_u203C_.spr_u2476__u222F_/* $VF was: spr⑶∯ */(abyte);
      return this;
   }

   public byte[] spr_u2022__u2242_/* $VF was: spr•≂ */(byte[] abyte) {
      this.spr_u201D_ = false;

      try {
         sprki sprki = this.spr_u2031_.spr_u2247__u00AC_/* $VF was: spr≇¬ */(spruwf.spr_u215B__u222E_/* $VF was: spr⅛∮ */(abyte));
         this.spr_u203C_.spr_u2579__u2446_/* $VF was: spr╹⑆ */(sprki.spr_u2519__u2013_/* $VF was: spr┙– */());
         return sprki.spr_u2525__u2013_/* $VF was: spr┥– */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00072\n=\u000b'D7\u00010\u000b7\u0001s\u0014&\u0006?\r0D8\u0001*"));
      }
   }

   public spramk spr_u2023_/* $VF was: spr‣ */() {
      if (this.spr_u201D_) {
         throw new IllegalStateException(sprvdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";B0[=R+\u00178[+R8S \u0017,D<S"));
      }

      this.spr_u201D_ = true;
      return this.spr_u203C_.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public spraag(sprih sprih, sprddm sprddm, byte[] abyte, byte[] abyte1, SecureRandom securerandom) {
      super(sprddm, abyte, abyte1, securerandom);
      if (sprih instanceof sprwuf) {
         this.spr_u2031_ = new sprsmg(securerandom);
      } else if (sprih instanceof sprvuf) {
         this.spr_u2031_ = new sprmxf(securerandom);
      } else {
         throw new IllegalArgumentException(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\n8\n<\u0013=D\u0018!\u001e42\u00162\t6\u00106\u0016 "));
      }
   }
}
