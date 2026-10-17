package com.spire.presentation.packages;

public class sprjvea implements sprcca {
   private final sprbsea spr_u2020_;
   private final sprhba spr_u2026_;
   private final long[] spr_u203C_;
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   public sprjvea(sprlvea sprlvea, sprbsea sprbsea, sprhba sprhba, byte[] abyte) {
      this.spr_u2020_ = sprbsea;
      this.spr_u2026_ = sprhba;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = sprlvea.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u201C__u00AE__uFEFF__u2014_/* $VF was: spr“®﻿— */();
      this.spr_u201D_ = sprlvea.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u25A2__u00A9__uFEFF__u2014_/* $VF was: spr▢©﻿— */();
   }

   @Override
   public void spr_u2591__u2018_/* $VF was: spr░‘ */(sprcrfa sprcrfa) {
      long i = this.spr_u2020_.spr_u25A6_/* $VF was: spr▦ */();
      int j = 0;

      int k;
      for (int l = k = 0; l < this.spr_u203C_.length; l = ++k) {
         this.spr_u2020_.spr_u25CF__u2501_/* $VF was: spr●━ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(this.spr_u203C_[k], 10));
         sprwmea sprwmea;
         (sprwmea = new sprwmea()).spr_u2516__u00AE__uFEFF__u2014_/* $VF was: spr┖®﻿— */(sprrnfa.spr_u258B__u2019__uFEFF__u2014_/* $VF was: spr▋’﻿— */(this.spr_u201D_));
         if (this.spr_u2031_ != null) {
            spridfa[] aspridfa = spriifa.spr_u203B__u00B6__uFEFF__u2014_/* $VF was: spr※¶﻿— */(new sprvffa(new sprpdja(this.spr_u2031_)));
            sprkzea[] asprkzea = spriifa.spr_u215A__u00A7__uFEFF__u2014_/* $VF was: spr⅚§﻿— */(new sprvffa(new sprpdja(this.spr_u2031_)));
            sprwmea.spr_u00AC__u00AE__uFEFF__u2014_/* $VF was: spr¬®﻿— */(aspridfa);
            sprwmea.spr_u251A__u00AE__uFEFF__u2014_/* $VF was: spr┚®﻿— */(asprkzea);
         }

         sprvsea sprvsea = new sprvsea(this.spr_u2020_.spr_u25D1__u250D_/* $VF was: spr◑┍ */());

         try {
            sprzjea sprzjea = sprwcea.spr_u253C__u00AE__uFEFF__u2014_/* $VF was: spr┼®﻿— */(sprvsea, sprwmea);
            sprcrfa sprcrfax = new sprcrfa(0, j, sprzjea.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprzjea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            spruoea spruoea = new spruoea(new sprkrfa(0, j), this.spr_u2026_);
            if (sprcrfax.spr_u2557__u201C__uFEFF__u2014_/* $VF was: spr╗“﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
               sprcrfa sprcrfaxx = sprcrfa.spr_u2591__u201C__uFEFF__u2014_/* $VF was: spr░“﻿— */(sprcrfax.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                  .spr_u215C__u2530_/* $VF was: spr⅜┰ */();
               sprcrfa sprcrfaxxx = new sprcrfa(
                  sprcrfaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                  sprcrfaxx.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u3181_() - j,
                  sprcrfaxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                  sprcrfaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               );
               sprzjea.spr_u215C__u00A9__uFEFF__u2014_/* $VF was: spr⅜©﻿— */().spr_u2550__u2019_/* $VF was: spr═’ */(sprcrfaxxx.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), spruoea);
            }

            j += sprzjea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         } finally {
            if (sprvsea != null) {
               sprvsea.dispose();
            }
         }
      }

      this.spr_u2020_.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
   }
}
