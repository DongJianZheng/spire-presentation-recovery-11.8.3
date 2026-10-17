package com.spire.presentation.packages;

import java.awt.Toolkit;

public abstract class sprhsaa {
   public float spr_u2020_;
   public spripaa spr_u2026_;
   public sprrraa spr_u203C_;
   public float spr_u201D_;
   private sprmqja spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 5;
      int k1 = (2 ^ 5) << 3 ^ 2;
      int l1 = 2 << 3 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprhsaa(sprrraa sprrraa, String s) throws Exception {
      this(sprrraa, new sprgfja(s, 3, 1), true);
   }

   public abstract String spr_u2539__u2018_/* $VF was: spr┹‘ */() throws Exception;

   public sprhsaa(sprrraa sprrraa, sprvkja sprvkja) throws Exception {
      this(sprrraa, new spretaa(sprvkja));
   }

   public sprhsaa(sprrraa sprrraa, sprznja sprznja) throws Exception {
      this(sprrraa, new sprwsaa(sprznja));
   }

   public sprmqja spr_u2554__u00A9_/* $VF was: spr╔© */() {
      return this.spr_u2031_;
   }

   public sprgmja spr_u2046__u322E__u20DE_/* $VF was: spr⁆㈮⃞ */(sprphja sprphja) throws Exception {
      if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */() == sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */()) {
         return ((sprwsaa)this.spr_u2026_).spr_u2542__u258A_/* $VF was: spr╂▊ */();
      } else {
         return this.spr_u2525__u2506_/* $VF was: spr┥┆ */() == sprclja.spr_u2158__u233A__uFEFF__u2014_/* $VF was: spr⅘⌺﻿— */() ? null : this.spr_u2026_.spr_u322E__u20DE__u258A_/* $VF was: spr㈮⃞▊ */(sprphja);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprhsaa(sprrraa sprrraa, sprhsaa sprhsaa) throws Exception {
      this.spr_u2031_ = sprmqja.spr_u2031_;
      spr_u2509__u322E__u20DE_/* $VF was: spr┉㈮⃞ */(sprrraa);
      this.spr_u203C_ = sprrraa;
      sprhsaa sprhsaax;
      switch (sprygba.spr_u2031_[sprhsaa.spr_u2026_.spr_u2501__u258A_/* $VF was: spr━▊ */().ordinal()]) {
         case 1: {

            byte[] abyte2 = new byte[sprhsaa.spr_u2026_.spr_u222B__u2518_/* $VF was: spr∫┘ */()];
            boolean flag = true;
            byte[] abyte = abyte2;
            sprpdja sprpdja = new sprpdja(abyte);
            sprfgja a = new sprfgja(sprpdja);
            sprhsaa.spr_u2026_.spr_u00A9__u251B_/* $VF was: spr©┛ */(a);
            spretaa spretaa = new spretaa();
            sprpdja.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
            sprujo ax = new sprujo(sprpdja);
            spretaa.spr_u2440__u2590_/* $VF was: spr⑀▐ */(sprrraa, ax);
            this.spr_u2026_ = spretaa;
            sprhsaax = this;
            break;
         }
         case 2:
         case 3:
            this.spr_u2026_ = new sprwsaa((sprwsaa)sprhsaa.spr_u2026_);
            sprhsaax = this;
            break;
         case 4:
            this.spr_u2026_ = new spreqaa((spreqaa)sprhsaa.spr_u2026_);
            sprhsaax = this;
            break;
         default: {
            byte[] abyte1 = sprhsaa.spr_u2026_.spr_u2013__u2508_/* $VF was: spr–┈ */();
            sprpdja sprpdja;
            sprpdja sprpdjax = sprpdja = new sprpdja(abyte1, false);
            sprhsaax = this;
            this.spr_u2026_ = new spretaa(sprpdja, sprhsaa.spr_u2026_.spr_u2501__u258A_/* $VF was: spr━▊ */());
            sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }

      sprhsaax.spr_u2026_.spr_u2520__u25A2_/* $VF was: spr┠▢ */(new sprlzia(sprhsaa.spr_u2026_.spr_u2591__u25A4_/* $VF was: spr░▤ */().spr_u21C7_/* $VF was: spr⇇ */()));
      this.spr_u201D_ = sprhsaa.spr_u201D_;
      this.spr_u2020_ = sprhsaa.spr_u2020_;
   }

   public byte[] spr_u2013__u2508_/* $VF was: spr–┈ */() throws Exception {
      return this.spr_u2026_.spr_u2013__u2508_/* $VF was: spr–┈ */();
   }

   public sprclja spr_u2525__u2506_/* $VF was: spr┥┆ */() throws Exception {
      return this.spr_u2026_.spr_u2525__u2506_/* $VF was: spr┥┆ */();
   }

   public sprrraa spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u203C_;
   }

   public sprgmja spr_u2523__u00A7_/* $VF was: spr┣§ */() throws Exception {
      if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */() == sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */()) {
         return ((sprwsaa)this.spr_u2026_).spr_u2542__u258A_/* $VF was: spr╂▊ */();
      } else {
         return this.spr_u2525__u2506_/* $VF was: spr┥┆ */() == sprclja.spr_u2158__u233A__uFEFF__u2014_/* $VF was: spr⅘⌺﻿— */()
            ? null
            : this.spr_u2026_.spr_u322E__u20DE__u258A_/* $VF was: spr㈮⃞▊ */(new sprphja(0.0F, 0.0F));
      }
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() throws Exception {
      return this.spr_u2525__u2506_/* $VF was: spr┥┆ */() == sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */() ? Toolkit.getDefaultToolkit().getScreenSize().width : this.spr_u201D_;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() throws Exception {
      return this.spr_u2525__u2506_/* $VF was: spr┥┆ */() == sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */() ? Toolkit.getDefaultToolkit().getScreenSize().height : this.spr_u2020_;
   }

   public sprhsaa(sprrraa sprrraa, spreen spreen, boolean i) throws Exception {
      this.spr_u2031_ = sprmqja.spr_u2031_;
      spr_u2509__u322E__u20DE_/* $VF was: spr┉㈮⃞ */(sprrraa);
      this.spr_u203C_ = sprrraa;
      this.spr_u201D_ = 1.0F;
      this.spr_u2020_ = 1.0F;
      byte[] abyte1 = new byte[4096];
      boolean flag1 = true;
      byte[] abyte = abyte1;
      sprpdja sprpdja = new sprpdja((int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */());

      int a;
      for (spreen spreenx = spreen; (a = spreenx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) > 0; spreenx = spreen) {
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, a);
      }

      sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      spruoaa spruoaa;
      boolean flag;
      if ((spruoaa = new spruoaa(sprpdja)).spr_u2449__u25A5_/* $VF was: spr⑉▥ */()) {
         flag = (boolean)i;
         this.spr_u201D_ = spruoaa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         this.spr_u2020_ = spruoaa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         this.spr_u2026_ = new spretaa(sprpdja);
      } else {
         sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         sprgmja sprgmja = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(sprpdja);
         this.spr_u201D_ = sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         this.spr_u2020_ = sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         if (sprgmja != null) {
            sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
            sprgmja sprgmjax;
            if (!sprgmja.spr_u2518__u2517_/* $VF was: spr┘┗ */().equals(sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */())
               && !sprgmja.spr_u2518__u2517_/* $VF was: spr┘┗ */().equals(sprclja.spr_u25D1__u233A__uFEFF__u2014_/* $VF was: spr◑⌺﻿— */())) {
               this.spr_u2026_ = new spretaa(sprpdja);
               sprgmjax = sprgmja;
            } else {
               this.spr_u2026_ = new sprwsaa((sprznja)sprgmja, sprpdja);
               sprgmjax = sprgmja;
            }

            sprgmjax.dispose();
         }

         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         flag = (boolean)i;
      }

      if (flag) {
         spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public void spr_u258F__u25A4_/* $VF was: spr▏▤ */(sprmqja sprmqja) {
      this.spr_u2031_ = sprmqja;
   }

   public sprhsaa(sprrraa sprrraa, spreen spreen) throws Exception {
      this(sprrraa, spreen, false);
   }

   public void spr_u201D__u2019_/* $VF was: spr”’ */(spreen spreen) throws Exception {
      if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */() == sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */()) {
         byte[] abyte = ((sprwsaa)this.spr_u2026_).spr_u246B__u258A_/* $VF was: spr⑫▊ */();
         spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      } else {
         this.spr_u2026_.spr_u257A__u258A_/* $VF was: spr╺▊ */(spreen);
      }
   }

   public sprhsaa(sprrraa sprrraa, spripaa spripaa) throws Exception {
      this.spr_u2031_ = sprmqja.spr_u2031_;
      spr_u2509__u322E__u20DE_/* $VF was: spr┉㈮⃞ */(sprrraa);
      this.spr_u203C_ = sprrraa;
      this.spr_u2026_ = spripaa;
      this.spr_u201D_ = 1.0F;
      this.spr_u2020_ = 1.0F;
      byte[] abyte = this.spr_u2013__u2508_/* $VF was: spr–┈ */();
      if (spripaa instanceof spretaa) {
         sprpdja sprpdja = new sprpdja(abyte, false);
         spruoaa a;
         if ((a = new spruoaa(sprpdja)).spr_u2449__u25A5_/* $VF was: spr⑉▥ */()) {
            this.spr_u201D_ = a.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            this.spr_u2020_ = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         }

         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      if (spripaa instanceof sprwsaa) {
         sprpdja sprpdja = new sprpdja(abyte, false);
         sprgmja sprgmja = null;

         sprgmja sprgmjax;
         label27: {
            try {
               sprgmja = sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(sprpdja);
            } catch (Exception exception) {
               sprgmjax = sprgmja;
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
               break label27;
            }

            sprgmjax = sprgmja;
         }

         if (sprgmjax != null) {
            this.spr_u201D_ = sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            this.spr_u2020_ = sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            sprgmja.dispose();
         }

         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      this.spr_u2026_.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u215B__u2505_/* $VF was: spr⅛┅ */(this.spr_u2026_.spr_u222B__u2518_/* $VF was: spr∫┘ */() - 8);
   }

   private static void spr_u2509__u322E__u20DE_(sprrraa parent) throws sprftaa {
      if (parent == null) {
         throw new sprftaa(sprugb.spr_u2156__u201C_("H1g<k4.$apm\"k1z5. g3z%|5 "));
      }
   }
}
