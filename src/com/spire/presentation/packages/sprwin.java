package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcop;
import com.spire.presentation.packages.sprcy;
import com.spire.presentation.packages.sprebp;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprfym;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprgmga;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.spridja;
import com.spire.presentation.packages.spriez;
import com.spire.presentation.packages.sprihja;
import com.spire.presentation.packages.sprmjp;
import com.spire.presentation.packages.sprmv;
import com.spire.presentation.packages.sprmvo;
import com.spire.presentation.packages.sprmzn;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprten;
import com.spire.presentation.packages.sprxsp;
import com.spire.presentation.packages.sprznp;
import java.util.Iterator;

@sprtea
public class sprwin implements sprmv {
   private int spr_u2020_;
   private boolean spr_u2026_;
   public sprgmga spr_u203C_;
   public StringBuilder spr_u201D_;
   private static final String spr_u2031_ = "\r\n";

   @Override
   public void spr_u2592__u00AC_/* $VF was: spr▒¬ */(String s, sprgtja sprgtja) {
      if (sprgtja.spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() > 1) {
         this.spr_u2020__u00A9_/* $VF was: spr†© */(s, sprebp.spr_u250E__u2521_/* $VF was: spr┎┡ */(sprgtja));
      }
   }

   public void spr_u2541__u2508_/* $VF was: spr╁┈ */(String s) {
      this.spr_u203C_.spr_u2541__u2508_/* $VF was: spr╁┈ */(s);
   }

   @Override
   public void spr_u253C__u00AC_/* $VF was: spr┼¬ */(String s, String s1, String s2) {
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, s2)) {
         this.spr_u253B__u00A9_/* $VF was: spr┻© */(s, s1);
      }
   }

   @Override
   public void spr_u2546__u00A9_/* $VF was: spr╆© */(String s) {
      this.spr_u2339__u2508_/* $VF was: spr⌹┈ */(s, true);
   }

   public sprwin(spreen spreen, boolean i) {
      this(spreen, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */(), (boolean)i);
   }

   @Override
   public void spr_u2539__u00AC_/* $VF was: spr┹¬ */(String s) {
      this.spr_u2020__u00A9_/* $VF was: spr†© */(s, null);
   }

   @Override
   public void spr_u2584__u00AC_/* $VF was: spr▄¬ */(String s, int i) {
      this.spr_u2020__u00A9_/* $VF was: spr†© */(s, sprebp.spr_u258E__u2521_/* $VF was: spr▎┡ */(i));
   }

   public void spr_u2327__u2508_/* $VF was: spr⌧┈ */(String s) {
   }

   public void spr_u2512__u2508_/* $VF was: spr┒┈ */(boolean i) {
      this.spr_u203C_.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(i ? 1 : 0);
   }

   @Override
   public void spr_u2522__u00AC_/* $VF was: spr┢¬ */(String s, boolean i) {
      if (i && this.spr_u203C_.spr_u2584__u00B6_/* $VF was: spr▄¶ */() == 1) {
         this.spr_u2585__u2507_/* $VF was: spr▅┇ */(new sprihja(s), true);
      } else {
         this.spr_u203C_.spr_u21C6__u00A9_/* $VF was: spr⇆© */(s);
      }
   }

   @Override
   public void spr_u2582__u00AC_/* $VF was: spr▂¬ */() {
      this.spr_u2339__u2508_/* $VF was: spr⌹┈ */(null, true);
   }

   public static boolean spr_u21C7__u2508_/* $VF was: spr⇇┈ */(String s) {
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         return false;
      }

      Iterator iterator = new sprcop(s).iterator();

      while (iterator.hasNext()) {
         if (!spr_u232E__u2508_/* $VF was: spr⌮┈ */((Integer)iterator.next())) {
            return true;
         }
      }

      return false;
   }

   public void spr_u250D__u2507_/* $VF was: spr┍┇ */(String s, String s1, boolean i) {
      if (i) {
         this.spr_u203C_.spr_u253B__u00A9_/* $VF was: spr┻© */(s, this.spr_u2527__u2508_/* $VF was: spr┧┈ */(s1));
      } else {
         this.spr_u203C_.spr_u253B__u00A9_/* $VF was: spr┻© */(s, s1);
      }
   }

   @Override
   public void spr_u21C6__u00A9_/* $VF was: spr⇆© */(String s) {
      this.spr_u2522__u00AC_/* $VF was: spr┢¬ */(s, false);
   }

   @Override
   public void spr_u2541__u00A9_/* $VF was: spr╁© */(String s) {
      this.spr_u253A__u2507_/* $VF was: spr┺┇ */();
      this.spr_u2120__u2507_/* $VF was: spr℠┇ */(s);
      this.spr_u203C_.spr_u251D__u25A7_/* $VF was: spr┝▧ */(s);
      this.spr_u2327__u2508_/* $VF was: spr⌧┈ */(s);
      this.spr_u2020_++;
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u203C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public void spr_u2120__u2507_/* $VF was: spr℠┇ */(String s) {
   }

   public void spr_u2023__u2508_/* $VF was: spr‣┈ */(String s, String s1) {
      this.spr_u203C_.spr_u2023__u2508_/* $VF was: spr‣┈ */(s, s1);
   }

   public void spr_u251C__u2507_/* $VF was: spr├┇ */(spreen spreen, boolean i) {
      this.spr_u2585__u2507_/* $VF was: spr▅┇ */(new spridja(spreen, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */()), (boolean)i);
   }

   public void spr_u2157__u2507_/* $VF was: spr⅗┇ */() {
   }

   public static sprmjp spr_u2543__u2508_/* $VF was: spr╃┈ */(sprcy sprcy) {
      sprmjp sprmjp = null;
      StringBuilder stringbuilder = new StringBuilder(1024);
      Iterator iterator = sprcy.iterator();

      while (iterator.hasNext()) {
         String s;
         if (!spr_u2507__u2508_/* $VF was: spr┇┈ */(s = (String)iterator.next())) {
            if (sprmjp == null) {
               sprmjp = new sprmjp(false);
            }

            spr_u2536__u2507_/* $VF was: spr┶┇ */(s, stringbuilder);
            String s1;
            String s2 = s1 = stringbuilder.toString();

            int i;
            for (int j = i = 1; j < 1000; j = i) {
               if (!sprcy.spr_u2444__u00A9_/* $VF was: spr⑄© */(s2) && !sprmjp.spr_u252E__u233A_/* $VF was: spr┮⌺ */(s2)) {
                  sprmjp.spr_u258F__u2521_/* $VF was: spr▏┡ */(s, s2);
                  break;
               }

               Object[] aobject = new Object[2];
               boolean flag = true;
               aobject[0] = s1;
               Integer integer = i;
               i++;
               aobject[1] = integer;
               s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("{0}_{1}", aobject);
            }
         }
      }

      return sprmjp;
   }

   @Override
   public void spr_u2539__u00A9_/* $VF was: spr┹© */(String s, String s1) {
      if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s1)) {
         this.spr_u2020__u00A9_/* $VF was: spr†© */(s, s1);
      }
   }

   public void spr_u215A__u2507_/* $VF was: spr⅚┇ */() {
      this.spr_u203C_.spr_u2155__u25A8_/* $VF was: spr⅕▨ */();
   }

   @Override
   public void spr_u2020__u00A9_/* $VF was: spr†© */(String s, String s1) {
      this.spr_u2541__u00A9_/* $VF was: spr╁© */(s);
      this.spr_u2525__u00AC_/* $VF was: spr┥¬ */(s1);
      this.spr_u2109__u00AC_/* $VF was: spr℉¬ */();
   }

   @Override
   public void spr_u253B__u00A9_/* $VF was: spr┻© */(String s, String s1) {
      this.spr_u203C_.spr_u253B__u00A9_/* $VF was: spr┻© */(s, this.spr_u2527__u2508_/* $VF was: spr┧┈ */(s1));
   }

   public sprwin(spreen spreen, sprszca sprszca, boolean i) {
      char c0 = '\ufde8';
      byte[] abyte2 = new byte[5];
      boolean flag = true;
      abyte2[0] = 43;
      abyte2[1] = 47;
      abyte2[2] = 118;
      abyte2[3] = 56;
      abyte2[4] = 45;
      byte[] abyte = abyte2;
      if (sprszca.spr_u2533__u2506_/* $VF was: spr┳┆ */() == c0 && sprszca.spr_u2529__u215B_/* $VF was: spr┩⅛ */().length == 0) {
         byte[] abyte1 = abyte;
         spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, abyte1.length);
      }

      this.spr_u203C_ = sprten.spr_u2582__u2505_/* $VF was: spr▂┅ */(spreen, sprszca);
      this.spr_u201D_ = new StringBuilder(2048);
      this.spr_u203C_.spr_u2022__u2030__uFEFF__u2014_/* $VF was: spr•‰﻿— */(false);
      if (i) {
         this.spr_u203C_.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(1);
         this.spr_u203C_.spr_u2520__u2030__uFEFF__u2014_/* $VF was: spr┠‰﻿— */(1);
         this.spr_u203C_.spr_u25D1__u2030__uFEFF__u2014_/* $VF was: spr◑‰﻿— */('\t');
      }
   }

   public String spr_u2527__u2508_/* $VF was: spr┧┈ */(String s) {
      if (!spr_u21C7__u2508_/* $VF was: spr⇇┈ */(s)) {
         return s;
      }

      this.spr_u201D_.setLength(0);
      Iterator iterator = new sprcop(s).iterator();

      while (iterator.hasNext()) {
         int i;
         if (spr_u232E__u2508_/* $VF was: spr⌮┈ */(i = (Integer)iterator.next())) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u201D_, sprxsp.spr_u253A__u252A_/* $VF was: spr┺┪ */(i));
         }
      }

      return this.spr_u201D_.toString();
   }

   @Override
   public void spr_u251C__u00AC_/* $VF was: spr├¬ */(byte[] abyte, int i, int j) {
      sprfym sprfymx;
      sprfym sprfymx__local233_14 = sprfymx = new sprfym(abyte, i, j);

      while (!sprfymx__local233_14.spr_u21A0__u2507_/* $VF was: spr↠┇ */()) {
         sprfymx__local233_14 = sprfymx__local233_14;
         this.spr_u2525__u00AC_/* $VF was: spr┥¬ */(sprfymx__local233_14.spr_u215A__u2506_/* $VF was: spr⅚┆ */());
         this.spr_u203C_.spr_u25CF__u25A8_/* $VF was: spr●▨ */("\r\n");
      }
   }

   public sprwin() {
   }

   public void spr_u2530__u2507_/* $VF was: spr┰┇ */(String s) {
      this.spr_u2525__u00AC_/* $VF was: spr┥¬ */(s.replace("\r\n", "\n").replace("\r", sprmzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0015<]<)S")).replace("\n", "\r\n"));
   }

   @Override
   public void spr_u2109__u00AC_/* $VF was: spr℉¬ */() {
      this.spr_u2339__u2508_/* $VF was: spr⌹┈ */(null, false);
   }

   public void spr_u2523__u2508_/* $VF was: spr┣┈ */(boolean i) {
      this.spr_u203C_.spr_u233E__u25A7_/* $VF was: spr⌾▧ */((boolean)i);
   }

   @Override
   public void spr_u2591__u00AC_/* $VF was: spr░¬ */(spreen spreen) {
      if (spreen instanceof sprpdja) {
         this.spr_u251C__u00AC_/* $VF was: spr├¬ */(((sprpdja)spreen).spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, (int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */());
      } else {
         this.spr_u251C__u00AC_/* $VF was: spr├¬ */(sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(spreen), 0, (int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */());
      }
   }

   @Override
   public void spr_u322E__u20DE__u00AC_/* $VF was: spr㈮⃞¬ */() {
      sprwin sprwin = this;

      while (sprwin.spr_u2020_ > 0) {
         sprwin = this;
         this.spr_u2109__u00AC_/* $VF was: spr℉¬ */();
      }

      this.spr_u203C_.spr_u2120__u25A8_/* $VF was: spr℠▨ */();
      this.spr_u203C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public void spr_u2578__u2507_/* $VF was: spr╸┇ */(String s) {
      this.spr_u203C_.spr_u2578__u2507_/* $VF was: spr╸┇ */(s);
   }

   @Override
   public void spr_u2585__u00AC_/* $VF was: spr▅¬ */(String s) {
      this.spr_u2339__u2508_/* $VF was: spr⌹┈ */(s, false);
   }

   public boolean spr_u215C__u2507_/* $VF was: spr⅜┇ */() {
      return this.spr_u203C_.spr_u2584__u00B6_/* $VF was: spr▄¶ */() == 1;
   }

   @Override
   public void spr_u2525__u00AC_/* $VF was: spr┥¬ */(String s) {
      this.spr_u203C_.spr_u2525__u00AC_/* $VF was: spr┥¬ */(this.spr_u2527__u2508_/* $VF was: spr┧┈ */(s));
   }

   @Override
   public void spr_u2594__u00AC_/* $VF was: spr▔¬ */(String s) {
      this.spr_u203C_.spr_u233E__u25A7_/* $VF was: spr⌾▧ */(true);
      this.spr_u2541__u00A9_/* $VF was: spr╁© */(s);
   }

   public void spr_u233C__u2508_/* $VF was: spr⌼┈ */() {
   }

   public void spr_u2543__u2507_/* $VF was: spr╃┇ */(String s, String s1, String s2, String s3) {
      this.spr_u203C_.spr_u2543__u2507_/* $VF was: spr╃┇ */(s, s1, s2, s3);
   }

   private void spr_u2339__u2508_(String arg0, boolean arg1) {
      this.spr_u2020_ = sprrgga.spr_u2042__u2022_(this.spr_u2020_ - 1, 0);
      this.spr_u253A__u2507_();
      this.spr_u2157__u2507_();
      sprwin var10000;
      if (arg1) {
         var10000 = this;
         this.spr_u203C_.spr_u2551__u25A8_();
      } else {
         var10000 = this;
         this.spr_u203C_.spr_u2546__u25A8_();
      }

      var10000.spr_u233C__u2508_();
   }

   private /* synthetic */ void spr_u2585__u2507_(spriez arg0, boolean arg1) {
        if (arg0.spr_u2579__u2506_() == -1) {
            return;
        }
        if (arg1 && this.spr_u203C_.spr_u2584__u00B6_() == 1) {
            String string;
            String string2 = sprraia.spr_u203C__u222B__uFEFF__u2014_((char)this.spr_u203C_.spr_u2546__u2031__uFEFF__u2014_(), (int)(this.spr_u203C_.spr_u2509__u2030__uFEFF__u2014_() * this.spr_u2020_));
            spriez spriez2 = arg0;
            while ((string = spriez2.spr_u3004__u233A_()) != null) {
                spriez2 = arg0;
                sprwin sprwin2 = this;
                sprwin2.spr_u203C_.spr_u21C6__u00A9_(spr_u2031_);
                sprwin2.spr_u203C_.spr_u21C6__u00A9_(string2);
                sprwin2.spr_u203C_.spr_u21C6__u00A9_(string);
            }
            this.spr_u2026_ = true;
            return;
        }
        this.spr_u203C_.spr_u21C6__u00A9_(arg0.spr_u232C__u2590_());
    }

   private /* synthetic */ void spr_u253A__u2507_() {
        if (this.spr_u2026_) {
            sprwin sprwin2 = this;
            sprwin2.spr_u203C_.spr_u21C6__u00A9_(spr_u2031_);
            sprwin sprwin3 = this;
            String string = sprraia.spr_u203C__u222B__uFEFF__u2014_((char)sprwin2.spr_u203C_.spr_u2546__u2031__uFEFF__u2014_(), (int)(this.spr_u203C_.spr_u2509__u2030__uFEFF__u2014_() * sprwin3.spr_u2020_));
            sprwin3.spr_u203C_.spr_u21C6__u00A9_(string);
            sprwin2.spr_u2026_ = false;
        }
    }

   private static /* synthetic */ boolean spr_u232E__u2508_(int arg0) {
        return arg0 == 9 || arg0 == 10 || arg0 == 13 || arg0 >= 32 && arg0 <= 55295 || arg0 >= 57344 && arg0 <= 65533 || arg0 >= 65536 && arg0 <= 0x10FFFF;
    }

   private static void spr_u2536__u2507_(java.lang.String arg0, java.lang.StringBuilder arg1) {
      ((java.lang.StringBuilder)(arg1)).setLength((int)(0));
      boolean recoveredValue0 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprraia.spr_u203C__u222B__uFEFF__u2014_((char)((char)(95)), (int)(1));
         java.lang.String recoveredValue2 = recoveredValue1;
         int recoveredValue3 = 1;
         com.spire.presentation.packages.sprcop recoveredValue5 = new com.spire.presentation.packages.sprcop((java.lang.String)(arg0));
         java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
         java.util.Iterator recoveredValue7 = recoveredValue6;
         int recoveredValue8 = (int)(recoveredValue3);
         java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue6);
         looprecoveredValue10: while (true) {
            boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
            if ((recoveredValue11 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue7)).next();
               java.lang.Integer recoveredValue13 = (java.lang.Integer)(recoveredValue12);
               int recoveredValue14 = ((java.lang.Integer)(recoveredValue13)).intValue();
               int recoveredValue15 = recoveredValue14;
               boolean recoveredValue16 = com.spire.presentation.packages.sprwin.spr_u25A7__u2507_((int)(recoveredValue15), (boolean)(((recoveredValue8 & 1) != 0)));
               if ((recoveredValue16 ? 1 : 0) == 0) {
                  java.lang.StringBuilder recoveredValue17 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue2));
                  int recoveredValue18 = 0;
                  int recoveredValue19 = (int)(recoveredValue18);
                  java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue19;
                  recoveredValue9 = recoveredValue20;
                  continue looprecoveredValue10;
               } else {
                  java.lang.String recoveredValue21 = com.spire.presentation.packages.sprxsp.spr_u253A__u252A_((int)(recoveredValue15));
                  java.lang.StringBuilder recoveredValue22 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue21));
                  int recoveredValue23 = 0;
                  int recoveredValue24 = (int)(recoveredValue23);
                  java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue24;
                  recoveredValue9 = recoveredValue25;
                  continue looprecoveredValue10;
               }
            }
         }
      } else {
         return;
      }
   }

   private static boolean spr_u2507__u2508_(java.lang.String arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = 1;
         com.spire.presentation.packages.sprcop recoveredValue3 = new com.spire.presentation.packages.sprcop((java.lang.String)(arg0));
         java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
         java.util.Iterator recoveredValue5 = recoveredValue4;
         int recoveredValue6 = (int)(recoveredValue1);
         java.util.Iterator recoveredValue7 = (java.util.Iterator)(recoveredValue4);
         looprecoveredValue8: while (true) {
            boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
            if ((recoveredValue9 ? 1 : 0) == 0) {
               return ((1 & 1) != 0);
            } else {
               java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue5)).next();
               java.lang.Integer recoveredValue11 = (java.lang.Integer)(recoveredValue10);
               int recoveredValue12 = ((java.lang.Integer)(recoveredValue11)).intValue();
               boolean recoveredValue13 = com.spire.presentation.packages.sprwin.spr_u25A7__u2507_((int)(recoveredValue12), (boolean)(((recoveredValue6 & 1) != 0)));
               if ((recoveredValue13 ? 1 : 0) != 0) {
                  int recoveredValue14 = 0;
                  int recoveredValue15 = (int)(recoveredValue14);
                  java.util.Iterator recoveredValue16 = (java.util.Iterator)(recoveredValue5);
                  recoveredValue6 = recoveredValue15;
                  recoveredValue7 = recoveredValue16;
                  continue looprecoveredValue8;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private static boolean spr_u25A7__u2507_(int arg0, boolean arg1) {
      if ((arg1 ? 1 : 0) == 0) {
         boolean recoveredValue0 = com.spire.presentation.packages.sprwin.spr_u253B__u2507_((int)(arg0));
         return recoveredValue0;
      } else {
         boolean recoveredValue1 = com.spire.presentation.packages.sprwin.spr_uFE3C__u2508_((int)(arg0));
         return recoveredValue1;
      }
   }

   private static boolean spr_u253B__u2507_(int arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprwin.spr_uFE3C__u2508_((int)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == 45) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 == 46) {
               return ((1 & 1) != 0);
            } else {
               if (arg0 < 48) {
                  if (arg0 == 183) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 < 768) {
                        if (arg0 < 8255) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(arg0 > 8256)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        if (arg0 <= 879) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 < 8255) {
                              return ((0 & 1) != 0);
                           } else {
                              if (!(arg0 > 8256)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        }
                     }
                  }
               } else {
                  if (arg0 <= 57) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 183) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 < 768) {
                           if (arg0 < 8255) {
                              return ((0 & 1) != 0);
                           } else {
                              if (!(arg0 > 8256)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        } else {
                           if (arg0 <= 879) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 < 8255) {
                                 return ((0 & 1) != 0);
                              } else {
                                 if (!(arg0 > 8256)) {
                                    return ((1 & 1) != 0);
                                 }
                                 return ((0 & 1) != 0);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_uFE3C__u2508_(int arg0) {
      joinrecoveredValue0: {
if (arg0 < 65) {
         
         break joinrecoveredValue0;
      } else {
         if (arg0 <= 90) {
            return ((1 & 1) != 0);
         } else {
            
            break joinrecoveredValue0;
         }
      }
      }
      joinrecoveredValue3: {
if (arg0 == 95) {
         
         break joinrecoveredValue3;
      } else {
         joinrecoveredValue5: {
   if (arg0 < 97) {
            
            break joinrecoveredValue5;
         } else {
            if (arg0 <= 122) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue5;
            }
         }
         }
         joinrecoveredValue9: {
   if (arg0 < 192) {
            
            break joinrecoveredValue9;
         } else {
            if (arg0 <= 214) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue9;
            }
         }
         }
         joinrecoveredValue13: {
   if (arg0 < 216) {
            
            break joinrecoveredValue13;
         } else {
            if (arg0 <= 246) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue13;
            }
         }
         }
         joinrecoveredValue17: {
   if (arg0 < 248) {
            
            break joinrecoveredValue17;
         } else {
            if (arg0 <= 767) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue17;
            }
         }
         }
         joinrecoveredValue21: {
   if (arg0 < 880) {
            
            break joinrecoveredValue21;
         } else {
            if (arg0 <= 893) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue21;
            }
         }
         }
         joinrecoveredValue25: {
   if (arg0 < 895) {
            
            break joinrecoveredValue25;
         } else {
            if (arg0 <= 8191) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue25;
            }
         }
         }
         joinrecoveredValue29: {
   if (arg0 < 8204) {
            
            break joinrecoveredValue29;
         } else {
            if (arg0 <= 8205) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue29;
            }
         }
         }
         joinrecoveredValue33: {
   if (arg0 < 8304) {
            
            break joinrecoveredValue33;
         } else {
            if (arg0 <= 8591) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue33;
            }
         }
         }
         joinrecoveredValue37: {
   if (arg0 < 11264) {
            
            break joinrecoveredValue37;
         } else {
            if (arg0 <= 12271) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue37;
            }
         }
         }
         joinrecoveredValue41: {
   if (arg0 < 12289) {
            
            break joinrecoveredValue41;
         } else {
            if (arg0 <= 55295) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue41;
            }
         }
         }
         joinrecoveredValue45: {
   if (arg0 < 63744) {
            
            break joinrecoveredValue45;
         } else {
            if (arg0 <= 64975) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue45;
            }
         }
         }
         joinrecoveredValue49: {
   if (arg0 < 65008) {
            
            break joinrecoveredValue49;
         } else {
            if (arg0 <= 65533) {
               
               break joinrecoveredValue3;
            } else {
               
               break joinrecoveredValue49;
            }
         }
         }
         joinrecoveredValue53: {
   if (arg0 < 65536) {
            
            break joinrecoveredValue53;
         } else {
            if (!(arg0 > 983039)) {
               
               break joinrecoveredValue3;
            }
            
            break joinrecoveredValue53;
         }
         }
         return ((0 & 1) != 0);
      }
      }
      return ((1 & 1) != 0);
   }
}
