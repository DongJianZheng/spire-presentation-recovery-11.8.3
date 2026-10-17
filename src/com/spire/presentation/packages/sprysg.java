package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprysg {
   public sprsm spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public SecureRandom spr_u203C_;
   public sprpik spr_u201D_;
   public char[] spr_u2031_;

   public abstract byte[] spr_u232E__u2326_/* $VF was: spr⌮⌦ */(byte[] abyte, byte[] abyte1, int i, int j) throws sprtqg;

   public byte[] spr_u2580__u2326_/* $VF was: spr▀⌦ */(byte[] abyte, byte[] abyte1, byte[] abyte2, int i, int j) throws sprtqg {
      throw new sprtqg(sprldz.spr_u2156__u201C_/* $VF was: spr⅖“ */("*=,!6#;: =o<)s96= &<!s|s$66 o= 'o :#?<='*7a"));
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() throws sprtqg {
      return sprbyg.spr_u2556__u2326_/* $VF was: spr╖⌦ */(this.spr_u2018_, this.spr_u2026_, this.spr_u201D_, this.spr_u2031_);
   }

   public sprysg(int i, sprsm sprsm, int j, SecureRandom securerandom, char[] achar) {
      this.spr_u2026_ = i;
      this.spr_u2031_ = achar;
      this.spr_u203C_ = securerandom;
      this.spr_u2018_ = sprsm;
      if (j >= 0 && j <= 255) {
         this.spr_u2020_ = j;
      } else {
         throw new IllegalArgumentException(
            sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016n\u000e\u001f\n)\u000b(E*\u00040\u00109E3\u0010(\u00165\u00019E3\u0003|\u0017=\u000b;\u0000|U|\u00113EnPiK")
         );
      }
   }

   public sprysg(int i, sprsm sprsm, SecureRandom securerandom, char[] achar) {
      this(i, sprsm, 96, securerandom, achar);
   }

   public byte[] spr_u251B__u232B_/* $VF was: spr┛⌫ */(byte[] abyte, int i, int j) throws sprtqg {
      if (this.spr_u201D_ == null) {
         byte[] abyte2 = new byte[8];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u203C_.nextBytes(abyte1);
         this.spr_u201D_ = new sprpik(this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */(), abyte1, this.spr_u2020_);
      }

      return this.spr_u232E__u2326_/* $VF was: spr⌮⌦ */(this.spr_u2447_/* $VF was: spr⑇ */(), abyte, i, j);
   }

   public abstract byte[] spr_u2508__u2326_/* $VF was: spr┈⌦ */();

   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u2026_;
   }

   public int spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u2018_ != null ? this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */() : -1;
   }

   public sprpik spr_u3181__u2326_/* $VF was: sprㆁ⌦ */() {
      return this.spr_u201D_;
   }
}
