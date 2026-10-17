package com.spire.presentation.packages;

public class sprfbl implements sprts {
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private sprgf spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprwjl(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">i%l$hq~$z7y#<%s><\"q0p="));
      }

      long k = j;
      int l = this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      if (k > 8589934591L) {
         throw new IllegalArgumentException(sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u001b-\u001e,\u001ay\u0002<\u0000>\u001a1N-\u00016N5\u000f+\t<"));
      }

      int i1 = (int)((k + l - 1L) / l);
      byte[] abyte4 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[4];
      flag = true;
      byte[] abyte2 = abyte4;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201D_, abyte2, 0);
      int j1 = this.spr_u201D_ & -256;

      int k1;
      for (int l1 = k1 = 0; l1 < i1; l1 = ++k1) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         if (this.spr_u2026_ != null) {
            this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
         }

         this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         byte[] abyte3;
         if (j > l) {
            abyte3 = abyte2;
            System.arraycopy(abyte1, 0, abyte, i, l);
            i += l;
            j -= l;
         } else {
            System.arraycopy(abyte1, 0, abyte, i, j);
            abyte3 = abyte2;
         }

         if (++abyte3[3] == 0) {
            j1 += 256;
            sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(j1, abyte2, 0);
         }
      }

      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      return (int)k;
   }

   public sprfbl(int i, sprgf sprgf) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = sprgf;
   }

   @Override
   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (sprut instanceof sprook) {
         sprook sprookx;
         sprook sprookx__local75_17 = sprookx = (sprook)sprut;
         this.spr_u203C_ = sprookx__local75_17.spr_u2339__uFE3B_/* $VF was: spr⌹︻ */();
         this.spr_u2026_ = sprookx__local75_17.spr_u252A_/* $VF was: spr┪ */();
      } else if (sprut instanceof sprczk) {
         sprczk sprczk = (sprczk)sprut;
         this.spr_u203C_ = sprczk.spr_u222E__u2031_/* $VF was: spr∮‱ */();
         this.spr_u2026_ = null;
      } else {
         throw new IllegalArgumentException(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aX\u0017<!}#}<y%y#oqn4m$u#y5<7s#<6y?y#}%s#"));
      }
   }
}
