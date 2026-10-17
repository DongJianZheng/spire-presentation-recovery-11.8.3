package com.spire.presentation.packages;

public class spraxea implements sprcca {
   private sprxpa spr_u2022_;
   private final int[][] spr_u00AE_;
   private final sprgqea spr_u00A9_;
   private final sprcrfa spr_u2019_ = new sprcrfa();
   private int spr_u00B6_;
   private int spr_u201C_;
   private final sprhba spr_u2018_;
   private final sprofea spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final spryyea spr_u201D_;
   private boolean spr_u2031_;

   public spraxea(sprgqea sprgqea, sprbsea sprbsea, sprhba sprhba, sprcrfa sprcrfa) {
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2019_);
      this.spr_u2018_ = sprhba;
      this.spr_u00A9_ = sprgqea;
      long[] along = sprgqea.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u201C__u00AE__uFEFF__u2014_/* $VF was: spr“®﻿— */();
      this.spr_u2026_ = sprgqea.spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */();
      int i = this.spr_u00A9_.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u258F__u25A5_/* $VF was: spr▏▥ */();
      this.spr_u203C_ = (this.spr_u00A9_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * i + 7) / 8;
      this.spr_u201D_ = new spryyea(
         sprbsea.spr_u25D1__u250D_/* $VF was: spr◑┍ */(), sprgqea.spr_u253E__u2508_/* $VF was: spr┾┈ */(), sprgqea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), along.length, this.spr_u2026_
      );
      this.spr_u00AE_ = sprrtea.spr_uFEFF__u2014__u2122__uFEFF__u2014_/* $VF was: spr﻿—™﻿— */(sprgqea.spr_u253E__u2508_/* $VF was: spr┾┈ */());
      this.spr_u2020_ = sprgqea.spr_u2594__u2122__uFEFF__u2014_/* $VF was: spr▔™﻿— */(sprgqea);
   }

   @Override
   public void spr_u2591__u2018_/* $VF was: spr░‘ */(sprcrfa sprcrfa) {
      int i = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (sprgqea.spr_u2587__uFE3B_/* $VF was: spr▇︻ */() > 0 && i > sprgqea.spr_u2587__uFE3B_/* $VF was: spr▇︻ */()) {
         throw new sprxlia();
      }

      int[] aint = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(i);
      int j = 0;
      byte[] abyte = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(this.spr_u203C_ * this.spr_u2026_);

      try {
         label83:
         while (true) {
            int j3 = j;

            while (j3 < i) {
               int k = 0;
               int l;
               if ((l = j / sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */()) >= this.spr_u201C_) {
                  boolean flag = false;
                  if (this.spr_u2022_ != null) {
                     k = this.spr_u2022_.spr_u2440__u2019_/* $VF was: spr⑀’ */();
                     flag = this.spr_u2022_.spr_u25A6__u2018_/* $VF was: spr▦‘ */();
                  }

                  if (this.spr_u2031_ || k == this.spr_u00B6_ && !flag) {
                     int i1 = this.spr_u201D_.spr_u2579__u2122__uFEFF__u2014_/* $VF was: spr╹™﻿— */(l);
                     this.spr_u00A9_.spr_u2514__u2122__uFEFF__u2014_/* $VF was: spr└™﻿— */(this.spr_u201D_);
                     this.spr_u2022_ = this.spr_u00A9_
                        .spr_u2023__u2122__uFEFF__u2014_/* $VF was: spr‣™﻿— */(this.spr_u00A9_.spr_u253E__u2508_/* $VF was: spr┾┈ */(), this.spr_u00AE_, this.spr_u2019_.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
                     this.spr_u00B6_ = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u00A9_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - i1, this.spr_u2026_) * this.spr_u203C_;
                     this.spr_u2022_.spr_u2507__u2019_/* $VF was: spr┇’ */(i1);
                     this.spr_u2031_ = false;
                  }

                  int[] aint4 = new int[1];
                  boolean flag1 = true;
                  aint4[0] = j;
                  int[] aint2 = aint4;
                  this.spr_u2022_.spr_u25CF__u2018_/* $VF was: spr●‘ */(aint, aint2);
                  if ((j = aint4[0]) < i) {
                     int k2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2022_.spr_u2440__u2019_/* $VF was: spr⑀’ */() + abyte.length, this.spr_u00B6_)
                        - this.spr_u2022_.spr_u2440__u2019_/* $VF was: spr⑀’ */();
                     sprgmfa sprgmfa = this.spr_u00A9_.spr_u232B__u00A7__uFEFF__u2014_/* $VF was: spr⌫§﻿— */(abyte, k2).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
                     int l2 = sprgmfa.spr_u201D_;
                     aint2[0] = j;
                     this.spr_u2022_.spr_u232E__u2019_/* $VF was: spr⌮’ */(abyte, l2, aint, aint2);
                     j = aint2[0];
                     if (!sprgmfa.spr_u203C_) {
                        if (this.spr_u2020_ == null || this.spr_u2020_.spr_u2534__u00AE__uFEFF__u2014_/* $VF was: spr┴®﻿— */() == 0) {
                           String[] astring = new String[4];
                           boolean flag3 = true;
                           astring[0] = sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007d5k\u001a`2j6H+n6}'d<ci-\u0007e6- y!d#-");
                           astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(this.spr_u201D_.spr_u201C__u00A7__uFEFF__u2014_/* $VF was: spr“§﻿— */());
                           astring[2] = sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f#>8\u007f(09->/?\u007f/>?>k>%;k<*1%0?\u007f):k;.<$;.;e\u007f\u000e-909ek");
                           astring[3] = sprgmfa.spr_u2026_;
                           throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
                        }

                        this.spr_u201C_ = this.spr_u201D_.spr_u2557__u2122__uFEFF__u2014_/* $VF was: spr╗™﻿— */(l);
                        this.spr_u2031_ = true;
                     }
                  }
                  continue label83;
               }

               if (this.spr_u2022_ != null) {
                  int[] aint3 = new int[1];
                  boolean flag2 = true;
                  aint3[0] = j;
                  int[] aint1 = aint3;
                  this.spr_u2022_.spr_u25CF__u2018_/* $VF was: spr●‘ */(aint, aint1);
                  if ((j = aint3[0]) == i) {
                     j3 = j;
                     continue;
                  }
               }

               int j2 = this.spr_u2020_.spr_u2587__u00A9__uFEFF__u2014_/* $VF was: spr▇©﻿— */();
               int j1 = (this.spr_u201D_.spr_u2557__u2122__uFEFF__u2014_/* $VF was: spr╗™﻿— */(l) - sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */()) * sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               int k1 = i - j;
               int l1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j1 - j, k1);

               int i2;
               for (int i3 = i2 = 0; i3 < l1; i3 = i2) {
                  int k3 = j++;
                  i2++;
                  aint[k3] = j2;
               }

               this.spr_u2031_ = true;
               j3 = j;
            }

            this.spr_u2018_
               .spr_u25A0__u2018_/* $VF was: spr■‘ */(
                  sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
                  aint,
                  sprcrfa.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
                  new sprkrfa(sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */())
               );
            return;
         }
      } catch (OutOfMemoryError outofmemoryerror) {
         throw new sprxlia(sprkep.spr_u2156__u201C_/* $VF was: spr⅖“ */("K!l>h$b!f\u0016u0h#y:b=7sK2y2ash!\u007f<\u007f"), outofmemoryerror);
      }
   }
}
