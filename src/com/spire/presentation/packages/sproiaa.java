package com.spire.presentation.packages;

import java.util.Iterator;

public class sproiaa extends sprmbaa implements sprxka, sprwia, spruia {
   private sprkfaa spr_u224C_;
   private String spr_u232D_;
   public sprkfaa spr_u222E_;
   private int spr_u232C_;
   private sprtaaa spr_u224B_;
   @sprtea
   public boolean spr_uFE34_;
   @sprtea
   public boolean spr_u2042_;
   private static final String spr_u2030_ = "Normal";
   private float spr_uFE3C_;
   private boolean spr_u2023_;
   private boolean spr_u2013_;
   private boolean spr_uFEFF__u2014_;
   private static final int spr_u00AC_ = 179;
   private boolean spr_uFE3B_;
   @sprtea
   public float spr_u203B_;
   private boolean spr_u00A7_;
   private int spr_u2046_;
   private sprkfaa spr_u2122_;
   @sprtea
   public static final float spr_u2021_ = 12.0F;
   private StringBuilder spr_u2022_ = new StringBuilder(1);
   private int spr_u00AE_;
   private boolean spr_u00A9_;
   private static final int spr_u2019_ = 4094;
   @sprtea
   public static final float spr_u00B6_ = 14.5F;
   private sprleaa spr_u201C_;
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private boolean spr_u201D_;
   @sprtea
   public boolean spr_u2031_;

   @Override
   public sprleaa spr_u2326__u2122_/* $VF was: spr⌦™ */() {
      return this.spr_u201C_;
   }

   @sprtea
   public boolean spr_u2328__u25A9_/* $VF was: spr⌨▩ */() {
      return this.spr_u00A7_;
   }

   @sprtea
   public boolean spr_u2507__u25A9_/* $VF was: spr┇▩ */() {
      if (this.spr_u2527__u2122_/* $VF was: spr┧™ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() <= 0) {
         return false;
      }

      Iterator iterator = this.spr_u2527__u2122_/* $VF was: spr┧™ */().iterator();

      while (iterator.hasNext()) {
         sprmsz a;
         if ((a = (sprmsz)iterator.next()).spr_u00AC__u00A7_/* $VF was: spr¬§ */() != 27 && a.spr_u00AC__u00A7_/* $VF was: spr¬§ */() != 28 && a.spr_u00AC__u00A7_/* $VF was: spr¬§ */() != 39) {
            return false;
         }
      }

      return true;
   }

   @sprtea
   @Override
   public boolean spr_u258A__u25D1_/* $VF was: spr▊◑ */(sprdlaa sprdlaa) throws Exception {
      return this.spr_u215E__u25A1_/* $VF was: spr⅞□ */(sprdlaa);
   }

   @Override
   public sprkfaa spr_u2339__u00A7_/* $VF was: spr⌹§ */() {
      return this.spr_u222E_;
   }

   @sprtea
   public String spr_u25A2__u25A9_/* $VF was: spr▢▩ */() {
      String s = "";

      int a;
      for (int j = a = 0; j < this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         sprmsz ax;
         if ((ax = this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().spr_u2534_/* $VF was: spr┴ */(a)) instanceof sprtaaa && ax.spr_u00AC__u00A7_/* $VF was: spr¬§ */() == 16) {
            s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax, sprtaaa.class).spr_u2523__u00AC_/* $VF was: spr┣¬ */());
         }
      }

      return s;
   }

   @sprtea
   @Deprecated
   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2328__u25A8_/* $VF was: spr⌨▨ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   @Override
   public sprbhaa spr_u2527__u2122_/* $VF was: spr┧™ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u222E_, sprbhaa.class);
   }

   @sprtea
   public sprmsz spr_u2594__u2529_/* $VF was: spr▔┩ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u222E_.spr_u2594__u2529_/* $VF was: spr▔┩ */(), sprmsz.class);
   }

   @sprtea
   public void spr_u322B__u20E1__u25A9_/* $VF was: spr㈫⃡▩ */(float f) {
      this.spr_uFE3C_ = Math.max(this.spr_uFE3C_, f);
   }

   @sprtea
   public sprtaaa spr_u232E__u25A9_/* $VF was: spr⌮▩ */(boolean i) {
      sprtaaa sprtaaa = null;
      Iterator iterator = this.spr_u2328__u25A8_/* $VF was: spr⌨▨ */().iterator();

      while (iterator.hasNext()) {
         sprmsz a;
         if ((a = (sprmsz)iterator.next()) instanceof sprtaaa && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprtaaa.class).spr_u00AC__u00A7_/* $VF was: spr¬§ */() == 16) {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprtaaa.class);
         }

         if (i && a instanceof sprtaaa && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprtaaa.class).spr_u00AC__u00A7_/* $VF was: spr¬§ */() == 18) {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprtaaa.class);
         }
      }

      return sprtaaa;
   }

   @sprtea
   public void spr_u00AE__u25A8_/* $VF was: spr®▨ */(int i, int j, String s) {
      int a = s.length() - j;
      this.spr_u2022_.delete(i, i + j);
      this.spr_u2022_.insert(i, s);
   }

   @Override
   public boolean spr_u2524__u2122_/* $VF was: spr┤™ */(sprqja sprqja) {
      return false;
   }

   @Override
   public int spr_u00AC__u00A7_/* $VF was: spr¬§ */() {
      return 4;
   }

   @sprtea
   public void spr_u244A__u25A8_/* $VF was: spr⑊▨ */(boolean i) {
      this.spr_u00A7_ = (boolean)i;
   }

   @sprtea
   public String spr_u251E__u25A9_/* $VF was: spr┞▩ */() {
      String s = this.spr_u21A0__u25A8_/* $VF was: spr↠▨ */(0, this.spr_u222E_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1);
      return new StringBuilder().insert(0, s).append(sprbkaa.spr_u222F_).toString();
   }

   @sprtea
   public boolean spr_u252B__u25A9_/* $VF was: spr┫▩ */() {
      Iterator iterator = this.spr_u2527__u2122_/* $VF was: spr┧™ */().iterator();

      while (iterator.hasNext()) {
         sprmsz a;
         if ((a = (sprmsz)iterator.next()).spr_u00AC__u00A7_/* $VF was: spr¬§ */() != 27 && a.spr_u00AC__u00A7_/* $VF was: spr¬§ */() != 28 && a.spr_u00AC__u00A7_/* $VF was: spr¬§ */() != 39) {
            return false;
         }
      }

      return true;
   }

   @sprtea
   public boolean spr_u25A1__u25A9_/* $VF was: spr□▩ */() {
      int i = 1;
      int j = 0;
      Iterator iterator = this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().iterator();

      while (iterator.hasNext()) {
         if ((sprmsz)iterator.next() instanceof sprtaaa) {
            j++;
         }

         if (j > 1) {
            boolean flag = false;
            return false;
         }
      }

      return i != 0;
   }

   @sprtea
   public float spr_u25D0__u25A9_/* $VF was: spr◐▩ */() {
      return this.spr_uFE3C_;
   }

   @sprtea
   public boolean spr_u2505__u25A9_/* $VF was: spr┅▩ */() {
      Iterator iterator = this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().iterator();

      while (iterator.hasNext()) {
         if (!((sprmsz)iterator.next() instanceof sprtaaa)) {
            return false;
         }
      }

      return true;
   }

   @sprtea
   public void spr_u252A__u25A9_/* $VF was: spr┪▩ */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   @sprtea
   public void spr_u258E__u25A9_/* $VF was: spr▎▩ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @sprtea
   public sprdba spr_u257A__u25A9_/* $VF was: spr╺▩ */(int i) {
      sprdba a = this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u222F__u25A9_/* $VF was: spr∯▩ */(i);
      this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().spr_u2440__u25A5_/* $VF was: spr⑀▥ */(a);
      return a;
   }

   @sprtea
   public boolean spr_u25A5__u25A1_/* $VF was: spr▥□ */() {
      return this.spr_u2023_;
   }

   @sprtea
   public boolean spr_u2500__u25A9_/* $VF was: spr─▩ */() {
      if (this.spr_u222E_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() <= 0) {
         return false;
      }

      int i = 1;
      Iterator iterator = this.spr_u222E_.iterator();

      while (iterator.hasNext()) {
         if (((sprdzz)iterator.next()).spr_u00AC__u00A7_/* $VF was: spr¬§ */() != 28) {
            boolean flag = false;
            return false;
         }
      }

      return i != 0;
   }

   @Override
   public void spr_u2546__u2122_/* $VF was: spr╆™ */(sprzja sprzja) {
   }

   @sprtea
   public void spr_u253A__u25A9_/* $VF was: spr┺▩ */(sprtaaa sprtaaa, String s) {
      this.spr_u322E__u20DE__u25A9_/* $VF was: spr㈮⃞▩ */(sprtaaa, sprtaaa.spr_u2120__u25A1_/* $VF was: spr℠□ */(), s);
   }

   @sprtea
   public boolean spr_u201C__u25A9_/* $VF was: spr“▩ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u215D__u25A1_/* $VF was: spr⅝□ */() {
      this.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u2593__u25D1_/* $VF was: spr▓◑ */("character-format", this.spr_u201C_);
      this.spr_u2506__u2122_/* $VF was: spr┆™ */().spr_u2593__u25D1_/* $VF was: spr▓◑ */("items", this.spr_u222E_);
   }

   @sprtea
   public sprtaaa spr_u21A0__u25A9_/* $VF was: spr↠▩ */() {
      return this.spr_u232E__u25A9_/* $VF was: spr⌮▩ */(false);
   }

   @sprtea
   public boolean spr_u215B__u25A9_/* $VF was: spr⅛▩ */() {
      int i = 1;
      Iterator iterator = this.spr_u222E_.iterator();

      while (iterator.hasNext()) {
         sprmsz a;
         if ((a = (sprmsz)iterator.next()).spr_u00AC__u00A7_/* $VF was: spr¬§ */() != 16
            || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprtaaa.class).spr_u2523__u00AC_/* $VF was: spr┣¬ */(), Character.toString(' '))
            || !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(
               sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprtaaa.class).spr_u2523__u00AC_/* $VF was: spr┣¬ */())
            )) {
            boolean flag = false;
            return false;
         }
      }

      return i != 0;
   }

   @sprtea
   @Override
   public int spr_u2521__u25D1_/* $VF was: spr┡◑ */(sprdlaa sprdlaa) {
      return sprdlaa.spr_u2536__u25A8_/* $VF was: spr┶▨ */(this);
   }

   @sprtea
   public sproia spr_u2328__u25A8_/* $VF was: spr⌨▨ */() {
      if (this.spr_u222E_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
         return this.spr_u224C_;
      }

      if (this.spr_u2122_ == null || this.spr_u2042_) {
         this.spr_u2042_ = false;
      }

      return this.spr_u2122_;
   }

   @sprtea
   public com.spire.presentation.packages.sprtaaa spr_u2018__u25A9_() {
      com.spire.presentation.packages.sprtaaa recoveredValue0 = this.spr_u224B_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprtaaa recoveredValue1 = this.spr_u224B_;
         return (com.spire.presentation.packages.sprtaaa)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprtaaa recoveredValue2 = this.spr_u2519__u25A9_();
         this.spr_u224B_ = recoveredValue2;
         com.spire.presentation.packages.sprtaaa recoveredValue3 = this.spr_u224B_;
         return (com.spire.presentation.packages.sprtaaa)(recoveredValue3);
      }
   }

   public sproiaa(sprhga sprhga) {
      super((sprbmaa)sprhga, null);
      this.spr_u222E_ = null;
      this.spr_u224C_ = null;
      this.spr_u2122_ = null;
      this.spr_u2042_ = false;
      this.spr_u203B_ = 0.0F;
      this.spr_u224B_ = null;
      this.spr_uFE3C_ = 0.0F;
      this.spr_u232C_ = Integer.MIN_VALUE;
      this.spr_u00AE_ = Integer.MIN_VALUE;
      this.spr_u2046_ = Integer.MIN_VALUE;
      this.spr_u2020_ = false;
      this.spr_u00A7_ = true;
      this.spr_u232D_ = "";
      this.spr_u2026_ = "";
      this.spr_uFE34_ = false;
      this.spr_u2013_ = false;
      this.spr_u203C_ = null;
      this.spr_u222E_ = new sprkfaa(this);
      this.spr_u201C_ = new sprleaa(this.spr_u232B__u2122_/* $VF was: spr⌫™ */());
      this.spr_u201C_.spr_u25A0__u25A1_/* $VF was: spr■□ */(this);
      this.spr_u2593__u25A9_/* $VF was: spr▓▩ */();
   }

   @Override
   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().spr_u222D_/* $VF was: spr∭ */();
      this.spr_u2022__u00A7_/* $VF was: spr•§ */(s).spr_u2508__u2122_/* $VF was: spr┈™ */().spr_u215B__u25D1_/* $VF was: spr⅛◑ */(this.spr_u2326__u2122_/* $VF was: spr⌦™ */());
   }

   @Override
   public void spr_u251B__u2122_/* $VF was: spr┛™ */(String s, int i) {
   }

   @sprtea
   @Deprecated
   public sprwia spr_u2533__u203B_/* $VF was: spr┳※ */(int i) {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2328__u25A8_/* $VF was: spr⌨▨ */().spr_u2534_/* $VF was: spr┴ */(i), sprwia.class);
   }

   @Override
   public void spr_u2505__u00A7_/* $VF was: spr┅§ */(sprjda sprjda) {
      super.spr_u2505__u00A7_/* $VF was: spr┅§ */(sprjda);
      sprjda.spr_u2512__u2122_/* $VF was: spr┒™ */("type", "Paragraph");
   }

   @sprtea
   public String spr_u21A0__u25A8_/* $VF was: spr↠▨ */(int i, int j) {
      String s = "";

      int a;
      for (int l = a = i; l <= j; l = ++a) {
         sprmsz ax;
         if ((ax = this.spr_u222E_.spr_u2534_/* $VF was: spr┴ */(a)) instanceof sprtaaa) {
            s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax, sprtaaa.class).spr_u2523__u00AC_/* $VF was: spr┣¬ */());
         }
      }

      return s;
   }

   @sprtea
   public boolean spr_uFE34__u25A9_/* $VF was: spr︴▩ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public sprtaaa spr_u2247__u25A9_/* $VF was: spr≇▩ */() {
      sprtaaa sprtaaa = null;
      Iterator iterator = this.spr_u222E_.iterator();

      while (iterator.hasNext()) {
         sprmsz a;
         if ((a = (sprmsz)iterator.next()) instanceof sprtaaa && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprtaaa.class).spr_u00AC__u00A7_/* $VF was: spr¬§ */() == 16) {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprtaaa.class);
         }
      }

      return sprtaaa;
   }

   @Override
   public sprbmaa spr_u232B__u2122_/* $VF was: spr⌫™ */() {
      return null;
   }

   @Override
   public sprmsz spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u222E_.spr_u2534_/* $VF was: spr┴ */(i);
   }

   @Override
   public void spr_u2121__u2122_/* $VF was: spr℡™ */(sprpka sprpka) {
   }

   @sprtea
   public boolean spr_u2531__u25D1_/* $VF was: spr┱◑ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (this.spr_u222E_ != null && this.spr_u222E_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         sprmsz sprmsz = null;

         int a;
         for (int j = a = 0; j < this.spr_u222E_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
            sprmsz = this.spr_u222E_.spr_u2534_/* $VF was: spr┴ */(a);
            a++;
            sprmsz.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            sprmsz = null;
         }

         this.spr_u222E_.spr_u222D_/* $VF was: spr∭ */();
         this.spr_u222E_ = null;
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         this.spr_u201C_ = null;
      }
   }

   @Override
   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2022_.toString();
   }

   @Override
   public sprtaaa spr_u2022__u00A7_/* $VF was: spr•§ */(String s) {
      sprtaaa sprtaaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u257A__u25A9_/* $VF was: spr╺▩ */(0), sprtaaa.class);
      sprtaaa.spr_u2511__u00A7_/* $VF was: spr┑§ */(s);
      return sprtaaa;
   }

   @sprtea
   public boolean spr_u25D1__u25A9_/* $VF was: spr◑▩ */() {
      return this.spr_u00A9_;
   }

   @sprtea
   public void spr_u232E__u25A8_/* $VF was: spr⌮▨ */() {
      this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().spr_u2546__u2506_/* $VF was: spr╆┆ */().clear();
      this.spr_u2022_ = new StringBuilder(1);
   }

   @sprtea
   @Override
   public int spr_u2538__u25D1_/* $VF was: spr┸◑ */(sprdlaa sprdlaa) {
      return sprdlaa.spr_u2587__u25A8_/* $VF was: spr▇▨ */(this);
   }

   @sprtea
   public void spr_u201D__u25A8_/* $VF was: spr”▨ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   @sprtea
   public void spr_u2500__u25A8_/* $VF was: spr─▨ */(boolean i) {
      this.spr_uFEFF__u2014_ = (boolean)i;
   }

   @sprtea
   public void spr_u322E__u20DE__u25A9_/* $VF was: spr㈮⃞▩ */(sprmsz sprmsz, int i, String s) {
      this.spr_u2042_ = true;
      this.spr_u2022_.delete(sprmsz.spr_u258E__u25A1_/* $VF was: spr▎□ */(), sprmsz.spr_u258E__u25A1_/* $VF was: spr▎□ */() + i);
      this.spr_u2022_.insert(sprmsz.spr_u258E__u25A1_/* $VF was: spr▎□ */(), s);
      int a = s.length() - i;
      int ax = this.spr_u222E_.spr_u2509__u25A4_/* $VF was: spr┉▤ */(sprmsz);
      if (ax < 0) {
         throw new IllegalStateException(
            sprmqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fO\bc\u0011&\u0014g\nc\u0012!\b&\u001ai\th\u0018&\u0015h\\v\u001dt\u001da\u000eg\fn\\o\bc\u0011u")
         );
      }

      int l = ax + 1;
      int i1 = this.spr_u222E_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();

      for (int j1 = l; j1 < i1; j1 = ++l) {
         sprmsz axx;
         if ((axx = this.spr_u222E_.spr_u2534_/* $VF was: spr┴ */(l)) != null) {
            if (axx instanceof sprtaaa) {
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx, sprtaaa.class).spr_u25CD__u25D1_/* $VF was: spr◍◑ */(axx.spr_u258E__u25A1_/* $VF was: spr▎□ */(), a);
            }

            axx.spr_u2579__u25D1_/* $VF was: spr╹◑ */(axx.spr_u258E__u25A1_/* $VF was: spr▎□ */() + a);
         }
      }
   }

   @sprtea
   public sprtaaa spr_u2513__u25A9_/* $VF was: spr┓▩ */() {
      return this.spr_u21A0__u25A9_/* $VF was: spr↠▩ */() != null
         ? this.spr_u21A0__u25A9_/* $VF was: spr↠▩ */()
         : spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u224C_.spr_u2534_/* $VF was: spr┴ */(0), sprtaaa.class);
   }

   @sprtea
   public boolean spr_u2515__u25A9_/* $VF was: spr┕▩ */() {
      return this.spr_u201D_;
   }

   public void spr_u2326__u25A9_/* $VF was: spr⌦▩ */(sprleaa sprleaa) {
      this.spr_u201C_ = sprleaa;
      this.spr_u201C_.spr_u25A0__u25A1_/* $VF was: spr■□ */(this);
   }

   @sprtea
   public sprkfaa spr_u2550__u25A9_/* $VF was: spr═▩ */() {
      sprkfaa sprkfaa = new sprkfaa(this.spr_u232B__u2122_/* $VF was: spr⌫™ */());
      int i = 0;
      int j = 0;
      int k = 0;

      int a;
      for (int i1 = a = 0; i1 < this.spr_u222E_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = ++a) {
         if (this.spr_u222E_.spr_u2534_/* $VF was: spr┴ */(a) instanceof sprtaaa
            && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u222E_.spr_u2534_/* $VF was: spr┴ */(a), sprtaaa.class).spr_u00AC__u00A7_/* $VF was: spr¬§ */() == 16) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u222E_.spr_u2534_/* $VF was: spr┴ */(a), sprtaaa.class).spr_u21A1__u25D0_/* $VF was: spr↡◐ */(sprkfaa);
         }
      }

      if (j == this.spr_u222E_.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
         sprkfaa.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2103__u2506_/* $VF was: spr℃┆ */(0, this.spr_u224C_.spr_u2534_/* $VF was: spr┴ */(0));
      }

      return sprkfaa;
   }

   @sprtea
   public boolean spr_u3027__u25A9_/* $VF was: spr〧▩ */() {
      return this.spr_uFEFF__u2014_;
   }

   @sprtea
   public void spr_u215D__u25A9_/* $VF was: spr⅝▩ */(int i, boolean j) {
      if (j) {
         int l = i;

         while (l < this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
            sprkfaa sprkfaa = this.spr_u2339__u00A7_/* $VF was: spr⌹§ */();
            l = i;
            sprkfaa.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         }
      } else {
         for (int k = i; k > -1; k = i) {
            this.spr_u2339__u00A7_/* $VF was: spr⌹§ */().spr_u233B__u00A9_/* $VF was: spr⌻© */(i--);
         }
      }
   }

   @sprtea
   public void spr_u232C__u25D1_/* $VF was: spr⌬◑ */(boolean i) {
      this.spr_u2023_ = (boolean)i;
   }

   @sprtea
   public void spr_u25D0__u25D1_/* $VF was: spr◐◑ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   @sprtea
   public void spr_u2555__u25A9_/* $VF was: spr╕▩ */(boolean i) {
      this.spr_uFE3B_ = (boolean)i;
   }

   @sprtea
   public boolean spr_u21C6__u25A9_/* $VF was: spr⇆▩ */() {
      return this.spr_uFE3B_;
   }

   private com.spire.presentation.packages.sprtaaa spr_u2519__u25A9_() {
      com.spire.presentation.packages.sprkfaa recoveredValue0 = ((com.spire.presentation.packages.sproiaa)(this)).spr_u222E_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprkfaa)(recoveredValue0)).spr_u2593__u00AC_();
      if (!(recoveredValue1 > 0)) {
         return (com.spire.presentation.packages.sprtaaa)(null);
      }
      int recoveredValue2 = 0;
      com.spire.presentation.packages.sprkfaa recoveredValue3 = ((com.spire.presentation.packages.sproiaa)(this)).spr_u222E_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprkfaa)(recoveredValue3)).spr_u2593__u00AC_();
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (int)(recoveredValue2);
      int recoveredValue7 = (int)(recoveredValue2);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue5) {
            return (com.spire.presentation.packages.sprtaaa)(null);
         } else {
            com.spire.presentation.packages.sprkfaa recoveredValue9 = ((com.spire.presentation.packages.sproiaa)(this)).spr_u222E_;
            com.spire.presentation.packages.sprmsz recoveredValue10 = ((com.spire.presentation.packages.sprkfaa)(recoveredValue9)).spr_u2534_((int)(recoveredValue6));
            com.spire.presentation.packages.sprmsz recoveredValue11 = recoveredValue10;
            boolean recoveredValue12 = ((java.lang.Object)(recoveredValue10) instanceof com.spire.presentation.packages.sprtaaa);
            if ((recoveredValue12 ? 1 : 0) == 0) {
               int recoveredValue13 = recoveredValue6 + (1);
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue13);
               recoveredValue6 = recoveredValue14;
               recoveredValue7 = recoveredValue15;
               continue looprecoveredValue8;
            } else {
               int recoveredValue16 = ((com.spire.presentation.packages.sprdzz)(recoveredValue11)).spr_u00AC__u00A7_();
               if (!(recoveredValue16 != 16)) {
                  java.lang.Class recoveredValue17 = com.spire.presentation.packages.sprtaaa.class;
                  java.lang.Object recoveredValue18 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue11), (java.lang.Class)(recoveredValue17));
                  com.spire.presentation.packages.sprtaaa recoveredValue19 = (com.spire.presentation.packages.sprtaaa)((java.lang.Object)(recoveredValue18));
                  return (com.spire.presentation.packages.sprtaaa)(recoveredValue19);
               }
               int recoveredValue20 = recoveredValue6 + (1);
               int recoveredValue21 = (int)(recoveredValue20);
               int recoveredValue22 = (int)(recoveredValue20);
               recoveredValue6 = recoveredValue21;
               recoveredValue7 = recoveredValue22;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private void spr_u2593__u25A9_() {
      com.spire.presentation.packages.sprkfaa recoveredValue1 = new com.spire.presentation.packages.sprkfaa((com.spire.presentation.packages.sproiaa)(this));
      ((com.spire.presentation.packages.sproiaa)(this)).spr_u224C_ = recoveredValue1;
      com.spire.presentation.packages.sprbmaa recoveredValue2 = ((com.spire.presentation.packages.sproiaa)(this)).spr_u232B__u2122_();
      com.spire.presentation.packages.sprmsz recoveredValue3 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue2)).spr_u222F__u25A9_((int)(0));
      com.spire.presentation.packages.sprtaaa recoveredValue4 = (com.spire.presentation.packages.sprtaaa)((java.lang.Object)(recoveredValue3));
      com.spire.presentation.packages.sprtaaa recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = " ";
      ((com.spire.presentation.packages.sprtaaa)(recoveredValue4)).spr_u2511__u00A7_((java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprleaa recoveredValue7 = ((com.spire.presentation.packages.sprtaaa)(recoveredValue4)).spr_u2508__u2122_();
      com.spire.presentation.packages.sprleaa recoveredValue8 = ((com.spire.presentation.packages.sproiaa)(this)).spr_u201C_;
      ((com.spire.presentation.packages.sprleaa)(recoveredValue7)).spr_u2243__u25CF_((com.spire.presentation.packages.sprauz)(recoveredValue8));
      com.spire.presentation.packages.sprkfaa recoveredValue9 = ((com.spire.presentation.packages.sproiaa)(this)).spr_u224C_;
      java.lang.Class recoveredValue10 = com.spire.presentation.packages.sprkfaa.class;
      java.lang.Object recoveredValue11 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue9), (java.lang.Class)(recoveredValue10));
      com.spire.presentation.packages.sprkfaa recoveredValue12 = (com.spire.presentation.packages.sprkfaa)((java.lang.Object)(recoveredValue11));
      ((com.spire.presentation.packages.sprkfaa)(recoveredValue12)).spr_u25A8__u25A5_((com.spire.presentation.packages.sprmsz)(recoveredValue5));
      ((com.spire.presentation.packages.sprtaaa)(recoveredValue5)).spr_u2516__u25D1_((com.spire.presentation.packages.sproiaa)(this));
      return;
   }
}
