package com.spire.presentation.packages;


import com.spire.presentation.packages.sprato;
import com.spire.presentation.packages.sprbyo;
import com.spire.presentation.packages.sprfap;
import com.spire.presentation.packages.sprfqn;
import com.spire.presentation.packages.sprlsn;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvjn;
import com.spire.presentation.packages.sprxln;
import com.spire.presentation.packages.sprxnn;
import com.spire.presentation.packages.spryxp;
@sprtea
public class sprexo {
   private sprfap spr_u2026_;
   private static final int spr_u203C_ = 1024;
   private sprbyo spr_u201D_;
   private sprato spr_u2031_;

   public sprexo(int i) {
      this.spr_u2031_ = new sprato(1024.0F / i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprato spr_u2593__u00A7_/* $VF was: spr▓§ */() {
      return this.spr_u2031_;
   }

   public sprxln spr_u2534__u2509_/* $VF was: spr┴┉ */(boolean i) {
      int j = i ? -1 : 1;
      sprxln sprxln = new sprxln();
      sprlsn sprlsn = new sprlsn();
      this.spr_u201D_ = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(0);
      this.spr_u201D_.spr_u2503__u251C_/* $VF was: spr┃├ */(true);
      sprbyo sprbyoxxxx = this.spr_u201D_;
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      afloat[1] = j * this.spr_u201D_.spr_u3181_();
      sprlsn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(new sprfqn(afloat));
      int k = 1;

      for (int j1 = k; j1 <= this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j1 = k) {
         sprbyo sprbyox = k < this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() && !sprbyoxxxx.spr_u2536__u2524_/* $VF was: spr┶┤ */()
            ? this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(k)
            : this.spr_u215E__u2508_/* $VF was: spr⅞┈ */(this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(k));
         sprbyo sprbyoxx;
         if (!sprbyox.spr_u233C__u2524_/* $VF was: spr⌼┤ */() && !sprbyox.spr_u2545__u2524_/* $VF was: spr╅┤ */()) {
            sprbyo sprbyoxxx = k + 1 < this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() && !sprbyox.spr_u2536__u2524_/* $VF was: spr┶┤ */()
               ? this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(k + 1)
               : this.spr_u215E__u2508_/* $VF was: spr⅞┈ */(this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(k + 1));
            if (sprbyoxxx.spr_u233C__u2524_/* $VF was: spr⌼┤ */()) {
               sprlsn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(
                  new sprxnn(
                     new sprsuja(sprbyoxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), j * sprbyoxxxx.spr_u3181_()),
                     new sprsuja(sprbyox.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), j * sprbyox.spr_u3181_()),
                     new sprsuja(sprbyoxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), j * sprbyoxxx.spr_u3181_())
                  )
               );
               k++;
               sprbyoxxxx = sprbyox;
               sprbyox = sprbyoxxx;
               sprbyoxx = sprbyoxxxx;
            } else {
               int l = spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */((sprbyoxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprbyox.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2.0F);
               int i1 = spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */((sprbyoxxx.spr_u3181_() - sprbyox.spr_u3181_()) / 2.0F);
               sprbyo sprbyoxxxx__local87_23 = new sprbyo(l, i1, sprbyox.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + l, sprbyox.spr_u3181_() + i1, true, false);
               sprlsn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(
                  new sprxnn(
                     new sprsuja(sprbyoxxxx__local87_23.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), j * sprbyoxxxx__local87_23.spr_u3181_()),
                     new sprsuja(sprbyox.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), j * sprbyox.spr_u3181_()),
                     new sprsuja(sprbyoxxxx__local87_23.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), j * sprbyoxxxx__local87_23.spr_u3181_())
                  )
               );
               sprbyoxxxx__local87_23 = sprbyox;
               sprbyox = sprbyoxxxx__local87_23;
               sprbyoxx = sprbyoxxxx__local87_23;
            }
         } else {
            afloat = new float[2];
            flag = true;
            afloat[0] = sprbyox.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            afloat[1] = j * sprbyox.spr_u3181_();
            sprlsn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(new sprfqn(afloat));
            sprbyoxx = sprbyoxxxx;
         }

         if (sprbyoxx.spr_u2536__u2524_/* $VF was: spr┶┤ */()) {
            sprlsn = spr_u2509__u251C_/* $VF was: spr┉├ */(sprlsn, sprxln);
            if (k < this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
               sprbyox = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(k);
            }
         }

         k++;
         sprbyoxxxx = sprbyox;
      }

      if (this.spr_u201D_ != null) {
         afloat = new float[2];
         flag = true;
         afloat[0] = this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         afloat[1] = j * this.spr_u201D_.spr_u3181_();
         sprlsn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(new sprfqn(afloat));
      }

      spr_u2509__u251C_/* $VF was: spr┉├ */(sprlsn, sprxln);
      return sprxln;
   }

   public sprxln spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      return this.spr_u2534__u2509_/* $VF was: spr┴┉ */(true);
   }

   @sprtea
   public sprfap spr_u215B__u2508_/* $VF was: spr⅛┈ */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprfap();
      }

      return this.spr_u2026_;
   }

   private sprbyo spr_u215E__u2508_(sprbyo arg0) {
      sprbyo var2 = this.spr_u201D_;
      if (arg0 != null) {
         this.spr_u201D_ = arg0;
         this.spr_u201D_.spr_u2503__u251C_(true);
      }

      return var2;
   }

   private static com.spire.presentation.packages.sprlsn spr_u2509__u251C_(com.spire.presentation.packages.sprlsn arg0, com.spire.presentation.packages.sprxln arg1) {
      ((com.spire.presentation.packages.sprlsn)(arg0)).spr_u2476__u2509_((boolean)(((1 & 1) != 0)));
      int recoveredValue0 = ((com.spire.presentation.packages.sprxln)(arg1)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(arg0));
      com.spire.presentation.packages.sprlsn recoveredValue2 = new com.spire.presentation.packages.sprlsn();
      return (com.spire.presentation.packages.sprlsn)(recoveredValue2);
   }
}
