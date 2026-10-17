package com.spire.presentation.packages;

public class sprppea implements sprcca {
   private final sprsqea spr_u201D_;
   private final sprhba spr_u2031_;

   @Override
   public void spr_u2591__u2018_/* $VF was: spr░‘ */(sprcrfa sprcrfa) {
      int i = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (sprqsea.spr_u2326__u2122__uFEFF__u2014_/* $VF was: spr⌦™﻿— */() > 0 && i > sprqsea.spr_u2326__u2122__uFEFF__u2014_/* $VF was: spr⌦™﻿— */()) {
         throw new sprxlia();
      }

      int[] aint = this.spr_u201D_.spr_u2512__u2122__uFEFF__u2014_/* $VF was: spr┒™﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      sprdqea sprdqea = new sprdqea(aint, this.spr_u2031_, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      sprztfa.spr_u2528__u2019__uFEFF__u2014_/* $VF was: spr┨’﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprdqea);
   }

   public sprppea(sprqsea sprqsea, sprbsea sprbsea, sprhba sprhba, sprcrfa sprcrfa) {
      this.spr_u2031_ = sprhba;
      long[] along = sprqsea.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u201C__u00AE__uFEFF__u2014_/* $VF was: spr“®﻿— */();
      int i = sprqsea.spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */();
      spryyea spryyea;
      int j = (spryyea = new spryyea(
            sprbsea.spr_u25D1__u250D_/* $VF was: spr◑┍ */(), sprqsea.spr_u253E__u2508_/* $VF was: spr┾┈ */(), sprqsea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), along.length, i
         ))
         .spr_u2579__u2122__uFEFF__u2014_/* $VF was: spr╹™﻿— */(sprcrfa.spr_u3181_());
      sprnnea sprnnea = new sprnnea(
         sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprqsea.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), j, sprqsea.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u25A2__u00A9__uFEFF__u2014_/* $VF was: spr▢©﻿— */() == 0
      );
      sprofea sprofea = sprqsea.spr_u201C__u2122__uFEFF__u2014_/* $VF was: spr“™﻿— */(sprqsea);
      switch (sprqsea.spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */()) {
         case 2:

            this.spr_u201D_ = new sprtsea(sprqsea.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), spryyea, sprnnea, sprofea, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
            return;
         case 3:
            long k;
            if (((k = sprqsea.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2547__u00A9__uFEFF__u2014_/* $VF was: spr╇©﻿— */()) & 2L) == 2L) {
               throw new sprkcfa(sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("FLpM~RaG`QvF3O|Fv\u0002zQ3L|V3QfRcMaVvF3D|P3apKgVUCk\u0011="));
            } else {
               if ((k & 1L) == 1L) {
                  this.spr_u201D_ = new sprixea(sprqsea.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), spryyea, sprnnea, sprofea, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
                  return;
               }

               this.spr_u201D_ = new sprptea(sprqsea.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), spryyea, sprnnea, sprofea, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
               return;
            }
         case 4:
            this.spr_u201D_ = new spruwea(sprqsea.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), spryyea, sprnnea, sprofea, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
            return;
         default:
            String[] astring = new String[3];
            boolean flag = true;
            astring[0] = sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011r :&u(j7\u007f6i,u+:");
            astring[1] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(spryuea.class, sprqsea.spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */());
            astring[2] = sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("3K`\u0002}Mg\u0002`WcR|PgGw");
            throw new sprkcfa(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }
   }
}
