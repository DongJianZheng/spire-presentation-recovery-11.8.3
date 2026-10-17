package com.spire.presentation.packages;

import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.FileFormat;
import java.awt.geom.NoninvertibleTransformException;

public abstract class sprdtz {
   public FileFormat spr_u00A9_;
   public boolean spr_u2019_;
   public sprqgp spr_u00B6_;
   public sprvjja spr_u201C_;
   public sprjeka spr_u2018_ = new sprjeka(3);
   private static Object spr_u2020_ = new Object();
   public sprfrja spr_u2026_;
   public sprsuja spr_u203C_ = new sprsuja(0.0F, 0.0F);
   private boolean spr_u201D_;
   private sprqgp spr_u2031_;

   public spralq spr_u2555__u25A0_/* $VF was: spr╕■ */() {
      return null;
   }

   public void spr_u2595__u25A0_/* $VF was: spr▕■ */(float f, float f1) {
      this.spr_u2554__u25A1_/* $VF was: spr╔□ */(f, f1, 0);
   }

   public abstract float spr_u2500__u00B6_/* $VF was: spr─¶ */();

   public void spr_u2523__u250B_/* $VF was: spr┣┋ */(sprqgp sprqgp) {
      if (sprqgp == null) {
         sprqgp = new sprqgp();
      }

      this.spr_u2586__u25A0_/* $VF was: spr▆■ */(this.spr_u2031_ = sprqgp);
   }

   public void spr_u2103__u25A0_/* $VF was: spr℃■ */() {
   }

   public void spr_u21C6__u250A_/* $VF was: spr⇆┊ */(sprqgp sprqgp) {
      this.spr_u2018_.spr_u252A__u2522_/* $VF was: spr┪┢ */(this.spr_u2031_);
      this.spr_u2523__u250B_/* $VF was: spr┣┋ */(sprqgp);
   }

   public void spr_u2046__u00A7_/* $VF was: spr⁆§ */(float f, float f1, int i) {
      sprqgp sprqgp = this.spr_u203B__u2122_/* $VF was: spr※™ */();
      sprqgp.spr_u2444__u2520_/* $VF was: spr⑄┠ */(f, f1, i);
      this.spr_u2523__u250B_/* $VF was: spr┣┋ */(sprqgp);
   }

   public static float spr_u2531__u25A1_/* $VF was: spr┱□ */(sprgpaa sprgpaa) {
      float a = sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 96.0F / 72.0F;
      float ax = sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u252F__u00AC_/* $VF was: spr┯¬ */();
      float f2 = sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2542__u00AC_/* $VF was: spr╂¬ */();
      return a * ax / f2;
   }

   public sprsuja spr_u2551__u25A1_/* $VF was: spr║□ */() {
      if (Math.abs(this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) + Math.abs(this.spr_u203C_.spr_u3181_()) < 1.0E-5) {
         sprqgp sprqgp = this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

         try {
            sprqgp = sprcsaa.spr_u252A__u25A4_/* $VF was: spr┪▤ */(sprqgp);
         } catch (NoninvertibleTransformException noninvertibletransformexception) {
            noninvertibletransformexception.printStackTrace();
         }

         sprsuja[] asprsuja1 = new sprsuja[1];
         boolean flag = true;
         boolean flag1 = false;
         asprsuja1[0] = new sprsuja(1.0F, 1.0F);
         sprsuja[] a = asprsuja1;
         sprcsaa.spr_u258E__u25A5_/* $VF was: spr▎▥ */(sprqgp, a);
         double ax = Math.sqrt(a[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * a[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + a[0].spr_u3181_() * a[0].spr_u3181_());
         this.spr_u203C_ = new sprsuja((float)(a[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / ax), (float)(a[0].spr_u3181_() / ax));
      }

      return this.spr_u203C_;
   }

   public abstract void spr_u2510__u25A0_/* $VF was: spr┐■ */(sprhsaa sprhsaa, sprgeja sprgeja, sprgeja sprgeja2, sprqjba sprqjba) throws Exception;

   public void spr_u253F__u25A1_/* $VF was: spr┿□ */() {
   }

   public void spr_u2535__u00B6_/* $VF was: spr┵¶ */(float f, float f1) {
      this.spr_u2046__u00A7_/* $VF was: spr⁆§ */(f, f1, 0);
   }

   public void spr_u2585__u25A0_/* $VF was: spr▅■ */(sprzcba sprzcba) {
   }

   public abstract int spr_u222B__u00AC_/* $VF was: spr∫¬ */();

   public void spr_u2516__u25A0_/* $VF was: spr┖■ */(ClickHyperlink clickhyperlink) {
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public sprqgp spr_u2154__u2508_/* $VF was: spr⅔┈ */() {
      sprqgp sprqgp = (sprqgp)this.spr_u2018_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
      this.spr_u2523__u250B_/* $VF was: spr┣┋ */(sprqgp);
      return sprqgp;
   }

   public void spr_u2591__u00A7_/* $VF was: spr░§ */(float f, float f1) {
      this.spr_u00A9__u00B6_/* $VF was: spr©¶ */(f, f1, 0);
   }

   public void spr_u2503__u25A1_/* $VF was: spr┃□ */(sprzcba sprzcba) {
   }

   public void spr_u2019__u25A1_/* $VF was: spr’□ */(sprrar sprrar, sprgeja sprgeja, sprqjba sprqjba) throws Exception {
      this.spr_u25A9__u25A0_/* $VF was: spr▩■ */(sprrar, sprgeja, new sprgeja(sprrar.getX(), sprrar.getY(), sprrar.getWidth(), sprrar.getHeight()), sprqjba);
   }

   public void spr_u2546__u00AC_/* $VF was: spr╆¬ */() {
      this.spr_u203C_.spr_u2514__u253F_/* $VF was: spr└┿ */(0.0F);
      this.spr_u203C_.spr_u25A0__u253F_/* $VF was: spr■┿ */(0.0F);
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u201D_) {
         if (i && this.spr_u2019_) {
            this.spr_u2026_.dispose();
         }

         this.spr_u201D_ = true;
      }
   }

   public void spr_u00A9__u00B6_/* $VF was: spr©¶ */(float f, float f1, int i) {
      sprqgp sprqgp = this.spr_u203B__u2122_/* $VF was: spr※™ */();
      sprqgp.spr_u2545__u2527_/* $VF was: spr╅┧ */(f, f1, i);
      this.spr_u2523__u250B_/* $VF was: spr┣┋ */(sprqgp);
   }

   public sprqgp spr_u203B__u2122_/* $VF was: spr※™ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() : null;
   }

   public void spr_u251E__u25A1_/* $VF was: spr┞□ */() {
   }

   public void spr_u257E__u25A0_/* $VF was: spr╾■ */() {
   }

   public abstract void spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja sprdrja, sprmgba sprmgba, sprybba sprybba) throws Exception;

   public void spr_u215F__u00A7_/* $VF was: spr⅟§ */(float f) {
      this.spr_u2023__u00A7_/* $VF was: spr‣§ */(f, 0);
   }

   public void spr_u224C__u25A1_/* $VF was: spr≌□ */(sprgeja sprgeja, sprmgba sprmgba, sprybba sprybba) throws Exception {
      sprdrja sprdrja = new sprdrja();

      try {
         sprdrja.spr_u258B__u2515_/* $VF was: spr▋┕ */(sprgeja);
         this.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, sprybba);
      } finally {
         if (sprdrja != null) {
            sprdrja.spr_u232D__u2519_/* $VF was: spr⌭┙ */();
         }
      }
   }

   public sprdtz(sprgmja sprgmja) {
      this.spr_u201C_ = new sprvjja(sprvjja.spr_u252C__u232D__uFEFF__u2014_/* $VF was: spr┬⌭﻿— */());
      this.spr_u201C_.spr_u25CF__u232D__uFEFF__u2014_/* $VF was: spr●⌭﻿— */(this.spr_u201C_.spr_u25D0__u2514_/* $VF was: spr◐└ */() | 2048);
      if (sprgmja == null) {
         sprgmja = new sprvkja(32, 32);
      }

      sprphja sprphja = new sprphja();
      if (sprgmja instanceof sprgmja) {
         sprphja = new sprphja(sprgmja.spr_u2026__u2513_/* $VF was: spr…┓ */(), sprgmja.spr_u2544__u250F_/* $VF was: spr╄┏ */());
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgmja, sprvkja.class).spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
      }

      this.spr_u2026_ = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprgmja);
      if (sprgmja instanceof sprvkja) {
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgmja, sprvkja.class)
            .spr_u215F__u2517_/* $VF was: spr⅟┗ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      }

      this.spr_u2019_ = true;
      this.spr_u2026_.spr_u2122__u00A7_/* $VF was: spr™§ */(4);
      this.spr_u2026_.spr_u251D__u00A7_/* $VF was: spr┝§ */(4);
      this.spr_u2026_.spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
   }

   public void spr_u2520__u25A0_/* $VF was: spr┠■ */(sprpeja sprpeja, sprmgba sprmgba, sprybba sprybba) throws Exception {
      sprdrja sprdrja = new sprdrja();

      try {
         sprdrja.spr_u2585__u233C__uFEFF__u2014_/* $VF was: spr▅⌼﻿— */(sprpeja);
         this.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, sprybba);
      } finally {
         if (sprdrja != null) {
            sprdrja.spr_u232D__u2519_/* $VF was: spr⌭┙ */();
         }
      }
   }

   public abstract void spr_u25A9__u25A0_/* $VF was: spr▩■ */(sprrar sprrar, sprgeja sprgeja, sprgeja sprgeja2, sprqjba sprqjba) throws Exception;

   public void spr_u2554__u25A0_/* $VF was: spr╔■ */(sprpeja sprpeja, sprmgba sprmgba, sprybba sprybba) throws Exception {
      sprdrja sprdrja = new sprdrja();

      try {
         sprdrja.spr_u322C__u20DD__u233C__uFEFF__u2014_/* $VF was: spr㈬⃝⌼﻿— */(sprpeja);
         this.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, sprybba);
      } finally {
         if (sprdrja != null) {
            sprdrja.spr_u2512__u2515_/* $VF was: spr┒┕ */();
         }
      }
   }

   public abstract sprqgp spr_u21A1__u25A1_/* $VF was: spr↡□ */();

   public void spr_u2023__u00A7_/* $VF was: spr‣§ */(float f, int i) {
      sprqgp sprqgp = this.spr_u203B__u2122_/* $VF was: spr※™ */();
      sprqgp.spr_u2327__u2520_/* $VF was: spr⌧┠ */(f, i);
      this.spr_u2523__u250B_/* $VF was: spr┣┋ */(sprqgp);
   }

   public abstract void spr_u2541__u25A0_/* $VF was: spr╁■ */(sprvkja sprvkja, int i, int j);

   public sprphja spr_u2120__u25A0_/* $VF was: spr℠■ */(String s, sprsuja sprsuja, spreoaa spreoaa) {
      if (s.length() > 2 && s.charAt(0) == 8237 && s.charAt(s.length() - 1) == 8236) {
         s = s.substring(1, 1 + (s.length() - 2));
      }

      sprphja sprphja = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(spreoaa.spr_u2517__u3180_/* $VF was: spr┗ㆀ */().spr_u201C__u25A4_/* $VF was: spr“▤ */(), s);
      if (s.length() > 0 && (Math.abs(spreoaa.spr_u215B__u00AC_/* $VF was: spr⅛¬ */()) > 0.005 || !Float.isNaN(spreoaa.spr_u2527__u25A2_/* $VF was: spr┧▢ */()))) {
         int i = 0;

         int a;
         for (int k = a = 0; k < s.length(); k = ++a) {
            if (!sprtyaa.spr_u2515__u25A4_/* $VF was: spr┕▤ */(s.charAt(a))) {
               i++;
            }
         }

         if (!Float.isNaN(spreoaa.spr_u2527__u25A2_/* $VF was: spr┧▢ */())) {
            sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(spreoaa.spr_u2527__u25A2_/* $VF was: spr┧▢ */() * i);
         }

         sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + i * spreoaa.spr_u215B__u00AC_/* $VF was: spr⅛¬ */());
      }

      return sprphja;
   }

   public void spr_u2534__u25A0_/* $VF was: spr┴■ */(sprmgba sprmgba, sprgvja... asprgvja) throws Exception {
      sprdrja sprdrja = new sprdrja();

      try {
         sprdrja.spr_u251D__u2519_/* $VF was: spr┝┙ */(asprgvja);
         this.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, null);
      } finally {
         if (sprdrja != null) {
            sprdrja.spr_u232D__u2519_/* $VF was: spr⌭┙ */();
         }
      }
   }

   public void spr_u3028__u25A0_/* $VF was: spr〨■ */(sprmgba sprmgba, sprsuja... asprsuja) throws Exception {
      sprdrja sprdrja = new sprdrja();

      try {
         sprdrja.spr_u257D__u2519_/* $VF was: spr╽┙ */(asprsuja);
         this.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, null);
      } finally {
         if (sprdrja != null) {
            sprdrja.spr_u232D__u2519_/* $VF was: spr⌭┙ */();
         }
      }
   }

   public abstract float spr_u233A__u00B6_/* $VF was: spr⌺¶ */();

   public void spr_u2554__u25A1_/* $VF was: spr╔□ */(float f, float f1, int i) {
      this.spr_u2523__u250B_/* $VF was: spr┣┋ */(sprcsaa.spr_u233B__u25A5_/* $VF was: spr⌻▥ */(this.spr_u203B__u2122_/* $VF was: spr※™ */(), f, f1, i));
   }

   public void spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja sprgeja, sprmgba sprmgba, sprybba sprybba) throws Exception {
      sprdrja sprdrja = new sprdrja();

      try {
         sprdrja.spr_u2023__u250A_/* $VF was: spr‣┊ */(sprgeja);
         this.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, sprybba);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         if (sprdrja != null) {
            sprdrja.spr_u2512__u2515_/* $VF was: spr┒┕ */();
         }
      }
   }

   public abstract void spr_u2507__u25A1_/* $VF was: spr┇□ */(String s, sprgeja sprgeja, spreoaa spreoaa) throws Exception;

   public abstract void spr_u2586__u25A0_/* $VF was: spr▆■ */(sprqgp sprqgp);

   public abstract int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();

   public void spr_u2584__u25A0_/* $VF was: spr▄■ */(ClickHyperlink clickhyperlink) {
   }

   public void spr_u224B__u25A1_/* $VF was: spr≋□ */(sprhsaa sprhsaa, sprgeja sprgeja, sprqjba sprqjba) throws Exception {
      this.spr_u2510__u25A0_/* $VF was: spr┐■ */(
         sprhsaa, sprgeja, new sprgeja(0.0F, 0.0F, sprhsaa.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprhsaa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), sprqjba
      );
   }
}
