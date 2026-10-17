package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprjkba {
   public boolean spr_u21A0_;
   public boolean spr_u233B_;
   public boolean spr_u224C_;
   public short spr_u232D_;
   public short spr_u222E_;
   public short spr_u232C_;
   public boolean spr_u224B_;
   public short spr_uFE34_;
   public boolean spr_u2042_;
   public boolean spr_u2030_;
   private sprroaa spr_uFE3C_;
   public short spr_u2023_;
   public sprwoaa spr_u2013_;
   public short spr_uFEFF__u2014_;
   public short spr_u00AC_;
   public int spr_uFE3B_;
   public short spr_u203B_;
   public short spr_u00A7_;
   public short spr_u2046_;
   private spraxaa spr_u2122_ = new spraxaa();
   public short spr_u2021_;
   public int spr_u2022_;
   public short spr_u00AE_;
   public sprmqja spr_u00A9_;
   public short spr_u2019_;
   public short spr_u00B6_;
   public int spr_u201C_;
   public short spr_u2018_;
   public short spr_u2020_;
   public short spr_u2026_;
   public int spr_u203C_;
   public short spr_u201D_;
   public short spr_u2031_;

   private void spr_u2555__u322E__u20DE_(int bit, boolean enabled) {
      int mask = 1 << bit;
      this.spr_u201C_ |= mask;
      this.spr_u2022_ |= mask;
      if (enabled) this.spr_u2019_ = (short)(this.spr_u2019_ | mask);
      else this.spr_u2019_ = (short)(this.spr_u2019_ & ~mask);
   }

   public void spr_u2556__u322E__u20DE_/* $VF was: spr╖㈮⃞ */(int i) {
      this.spr_u2553__u322E__u20DE_/* $VF was: spr╓㈮⃞ */((short)i);
   }

   public short spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */() {
      int a = this.spr_u232C_;
      if (this.spr_u232C_ == -1) {
         try {
            return this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u2013_;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return (short)a;
   }

   public void spr_u2513__u3181_/* $VF was: spr┓ㆁ */(sprmqja sprmqja) {
      this.spr_u2501__u322E__u20DE_/* $VF was: spr━㈮⃞ */(sprmqja);
   }

   public void spr_u252F__u2591_/* $VF was: spr┯░ */(short i) {
      if (this.spr_uFEFF__u2014_ != i) {
         this.spr_uFEFF__u2014_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u251F__u3181_/* $VF was: spr┟ㆁ */(sprjbba sprjbba) {
      switch (sprkkba.spr_u2031_[sprjbba.ordinal()]) {
         case 1:

            this.spr_u2504__u322E__u20DE_/* $VF was: spr┄㈮⃞ */((short)-1);
            this.spr_u253C__u322E__u20DE_/* $VF was: spr┼㈮⃞ */((short)-1);
            this.spr_u203B__u322E__u20DE_/* $VF was: spr※㈮⃞ */((short)-1);
            return;
         case 2:
            this.spr_u2504__u322E__u20DE_/* $VF was: spr┄㈮⃞ */((short)0);
            this.spr_u253C__u322E__u20DE_/* $VF was: spr┼㈮⃞ */((short)-1);
            this.spr_u203B__u322E__u20DE_/* $VF was: spr※㈮⃞ */((short)-1);
            return;
         case 3:
         default:
            this.spr_u2504__u322E__u20DE_/* $VF was: spr┄㈮⃞ */((short)-1);
            this.spr_u2579__u322E__u20DE_/* $VF was: spr╹㈮⃞ */((short)1);
      }
   }

   public int spr_u215A__u3181_/* $VF was: spr⅚ㆁ */() {
      if (!this.spr_u252E__u3181_/* $VF was: spr┮ㆁ */() && this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         return this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u253C__u251C_/* $VF was: spr┼├ */();
      }

      int a = this.spr_u2026_;
      if (this.spr_u2026_ == -1) {
         try {
            a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u2031_;
         } catch (Exception exception) {
            exception.printStackTrace();
            return a < 0 ? 0 : a;
         }

         return a < 0 ? 0 : a;
      } else {
         return a < 0 ? 0 : a;
      }
   }

   public short spr_u2158__u3181_/* $VF was: spr⅘ㆁ */() {
      if (this.spr_u00AC_ == 0) {
         return 0;
      }

      if (this.spr_u2020_ != -1) {
         return this.spr_u2020_;
      }

      if (this.spr_u00AC_ == -1) {
         try {
            if (this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_uFE34_ == 0) {
               return 0;
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      int i = 0;

      try {
         i = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u203B_;
      } catch (Exception exception1) {
         exception1.printStackTrace();
         return (short)(i < 0 ? 0 : i);
      }

      return (short)(i < 0 ? 0 : i);
   }

   public void spr_u2528__u322E__u20DE_/* $VF was: spr┨㈮⃞ */(boolean i) {
      if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */() != i) {
         this.spr_u224C_ = (boolean)i;
         this.spr_u2555__u322E__u20DE_/* $VF was: spr╕㈮⃞ */(1, (boolean)i);
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u2545__u322E__u20DE_/* $VF was: spr╅㈮⃞ */(char i) {
      this.spr_u215A__u2593_/* $VF was: spr⅚▓ */((char)i);
   }

   public short spr_u25CF__u3181_/* $VF was: spr●ㆁ */() {
      return this.spr_u00A7_;
   }

   public void spr_u2534__u322E__u20DE_/* $VF was: spr┴㈮⃞ */(spraxaa spraxaa) {
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u257E__u25A4_/* $VF was: spr╾▤ */(short i) {
      if (this.spr_u2018_ != i) {
         this.spr_u2018_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public sprkiba spr_u2020__u322E__u20DE_/* $VF was: spr†㈮⃞ */() {
      if (this.spr_u2023_ != -1) {
         return sprkiba.spr_u2585__u3181_/* $VF was: spr▅ㆁ */(this.spr_u2023_);
      }

      int i = 0;

      try {
         i = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_uFE3C_;
      } catch (Exception exception) {
         exception.printStackTrace();
         return i < 0 ? sprkiba.spr_u2030_ : sprkiba.spr_u2585__u3181_/* $VF was: spr▅ㆁ */(i);
      }

      return i < 0 ? sprkiba.spr_u2030_ : sprkiba.spr_u2585__u3181_/* $VF was: spr▅ㆁ */(i);
   }

   public short spr_u2508__u00AC_/* $VF was: spr┈¬ */() {
      int a = this.spr_uFE34_;
      if (this.spr_uFE34_ == -1) {
         try {
            return this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u201C_;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return (short)a;
   }

   public short spr_u25D1__u3181_/* $VF was: spr◑ㆁ */() {
      return this.spr_u00AC_;
   }

   public boolean spr_u2022__u322E__u20DE_/* $VF was: spr•㈮⃞ */() {
      return this.spr_u2156__u3181_/* $VF was: spr⅖ㆁ */() != -1 || this.spr_u2158__u3181_/* $VF was: spr⅘ㆁ */() != 0;
   }

   public short spr_u3180__u25A2_/* $VF was: sprㆀ▢ */() {
      if (this.spr_u00B6_ > 0) {
         return this.spr_u00B6_;
      }

      sprdga a;
      short ax;
      if ((ax = (a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */()).spr_u250C__u2122_/* $VF was: spr┌™ */().spr_u3180__u25A2_/* $VF was: sprㆀ▢ */()) <= 0) {
         try {
            ax = a.spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u201D_;
         } catch (Exception exception) {
            exception.printStackTrace();
            return ax <= 0 ? 576 : ax;
         }

         return ax <= 0 ? 576 : ax;
      } else {
         return ax <= 0 ? 576 : ax;
      }
   }

   public short spr_u2541__u322E__u20DE_/* $VF was: spr╁㈮⃞ */() {
      return this.spr_uFE34_;
   }

   public sprozy spr_u2581__u3181_/* $VF was: spr▁ㆁ */() {
      if (this.spr_u2013_ != null) {
         sprdga sprdga = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */();

         try {
            return sprdga.spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */());
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return sprrhba.spr_u203C_.spr_u203B__u00A7_/* $VF was: spr※§ */((short)0);
   }

   public char spr_u250C__u322E__u20DE_/* $VF was: spr┌㈮⃞ */() {
      return (char)this.spr_u2021_;
   }

   public void spr_u232C__u322E__u20DE_/* $VF was: spr⌬㈮⃞ */() {
      if (this.spr_u257B__u322E__u20DE_/* $VF was: spr╻㈮⃞ */() == sprroaa.spr_u2019_) {
         this.spr_u2529__u322E__u20DE_/* $VF was: spr┩㈮⃞ */(this.spr_u2526__u00AC_/* $VF was: spr┦¬ */());
      }

      if (this.spr_u2021_ == -1) {
         this.spr_u2021_ = (short)this.spr_u2580__u2545_/* $VF was: spr▀╅ */();
      }

      sprjkba sprjkba;
      label43: {
         label42:
         if (this.spr_u2042_) {
            try {
               this.spr_u2513__u3181_/* $VF was: spr┓ㆁ */(this.spr_u2532__u2586_/* $VF was: spr┲▆ */());
            } catch (sprftaa sprftaa) {
               sprftaa.printStackTrace();
               break label42;
            }

            sprjkba = this;
            break label43;
         }

         sprjkba = this;
      }

      if (sprjkba.spr_u251F__u322E__u20DE_/* $VF was: spr┟㈮⃞ */() == -1) {
         this.spr_u2556__u322E__u20DE_/* $VF was: spr╖㈮⃞ */(this.spr_u215A__u3181_/* $VF was: spr⅚ㆁ */());
      }

      if (this.spr_u252A__u3181_/* $VF was: spr┪ㆁ */() == -1) {
         this.spr_u222C__u322E__u20DE_/* $VF was: spr∬㈮⃞ */(this.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */());
      }

      if (this.spr_u2508__u322E__u20DE_/* $VF was: spr┈㈮⃞ */() == -1) {
         this.spr_u25A5__u3181_/* $VF was: spr▥ㆁ */(this.spr_u322F__u20E0__u00AC_/* $VF was: spr㈯⃠¬ */());
      }

      if (this.spr_u2541__u322E__u20DE_/* $VF was: spr╁㈮⃞ */() == -1) {
         this.spr_u2554__u3181_/* $VF was: spr╔ㆁ */(this.spr_u2508__u00AC_/* $VF was: spr┈¬ */());
      }

      if (this.spr_u2502__u322E__u20DE_/* $VF was: spr│㈮⃞ */() == -1) {
         this.spr_u2592__u3181_/* $VF was: spr▒ㆁ */(this.spr_u251A__u3181_/* $VF was: spr┚ㆁ */());
      }
   }

   public short spr_u252A__u3181_/* $VF was: spr┪ㆁ */() {
      return this.spr_u232C_;
   }

   public void spr_u2153__u2544_/* $VF was: spr⅓╄ */(boolean i) {
      this.spr_u00A7_ = (short)(i ? 1 : 0);
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
   }

   public void spr_u2103__u3181_/* $VF was: spr℃ㆁ */(short i) {
      this.spr_u257E__u25A4_/* $VF was: spr╾▤ */((short)i);
   }

   public void spr_uFE34__u322E__u20DE_/* $VF was: spr︴㈮⃞ */(short i) {
      this.spr_u25A5__u3181_/* $VF was: spr▥ㆁ */((short)i);
   }

   public void spr_u2529__u322E__u20DE_/* $VF was: spr┩㈮⃞ */(sprroaa sprroaa) {
      this.spr_u2579__u3181_/* $VF was: spr╹ㆁ */(sprroaa);
   }

   public void spr_u2102__u3181_(short i) {
      this.spr_u201C__u25A2_/* $VF was: spr“▢ */((short)i);
   }

   public void spr_u2531__u25A2_/* $VF was: spr┱▢ */(short i) {
      if (this.spr_u2046_ != i) {
         this.spr_u2046_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u2446__u322E__u20DE_/* $VF was: spr⑆㈮⃞ */(short i) {
      this.spr_u2554__u3181_/* $VF was: spr╔ㆁ */((short)i);
   }

   public void spr_u2554__u3181_/* $VF was: spr╔ㆁ */(short i) {
      if (this.spr_uFE34_ != i) {
         this.spr_uFE34_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public boolean spr_u2515__u322E__u20DE_/* $VF was: spr┕㈮⃞ */() {
      if ((this.spr_u201C_ & 65535 & 4) == 0) {
         sprjkba sprjkba;
         if ((this.spr_u2022_ & 4) == 0) {
            this.spr_u224B_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u201D_.spr_u2019_ & 65535 & 4) != 0;
            sprjkba = this;
         } else {
            this.spr_u224B_ = (this.spr_u2019_ & 4) != 0;
            sprjkba = this;
         }

         if (sprjkba.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u201C_ = 0;
            return this.spr_u224B_;
         }

         this.spr_u201C_ |= 4;
      }

      return this.spr_u224B_;
   }

   public char spr_u2580__u2545_/* $VF was: spr▀╅ */() {
      int a = this.spr_u2021_;
      if (this.spr_u2021_ == -1) {
         try {
            a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u203C_;
         } catch (Exception exception) {
            exception.printStackTrace();
            return (char)a;
         }

         return (char)a;
      } else {
         return (char)a;
      }
   }

   public short spr_u21C7__u322E__u20DE_/* $VF was: spr⇇㈮⃞ */() {
      return (short)(this.spr_u2042_ ? -1 : this.spr_u203C_);
   }

   public void spr_u2535__u3181_/* $VF was: spr┵ㆁ */(short i) {
      this.spr_u2504__u322E__u20DE_/* $VF was: spr┄㈮⃞ */((short)i);
   }

   public int spr_u251F__u322E__u20DE_/* $VF was: spr┟㈮⃞ */() {
      return this.spr_u2026_;
   }

   public void spr_u2501__u322E__u20DE_/* $VF was: spr━㈮⃞ */(sprmqja sprmqja) {
      sprjkba sprjkba;
      if (!sprmqja.spr_u2586__u233C__uFEFF__u2014_/* $VF was: spr▆⌼﻿— */(sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(sprmqja))) {
         sprjkba = this;
         this.spr_u2042_ = false;
         this.spr_u00A9_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqja);
         this.spr_u322F__u20E0__u3181_/* $VF was: spr㈯⃠ㆁ */(true);
      } else {
         sprjkba = this;
         this.spr_u2042_ = true;
      }

      if (sprjkba.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u203B__u322E__u20DE_/* $VF was: spr※㈮⃞ */(short i) {
      this.spr_u00AC_ = (short)i;
   }

   public boolean spr_u258D__u2545_/* $VF was: spr▍╅ */() {
      int a = this.spr_u2031_;
      if (this.spr_u2031_ < 0) {
         try {
            a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u00AC_;
         } catch (Exception exception) {
            exception.printStackTrace();
            return a > 0;
         }

         return a > 0;
      } else {
         return a > 0;
      }
   }

   public void spr_u2592__u3181_/* $VF was: spr▒ㆁ */(short i) {
      if (this.spr_u00AE_ != i) {
         this.spr_u00AE_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public sprmqja spr_u2509__u3181_/* $VF was: spr┉ㆁ */() {
      return this.spr_u2042_ ? sprmqja.spr_u2031_ : this.spr_u00A9_;
   }

   public void spr_u2504__u322E__u20DE_/* $VF was: spr┄㈮⃞ */(short i) {
      if (this.spr_u203B_ != i) {
         if (i >= 0) {
            this.spr_u2020_ = 0;
         }

         this.spr_u203B_ = (short)i;
         if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
            this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
         }
      }
   }

   public void spr_u2523__u3180_/* $VF was: spr┣ㆀ */(String s) throws sprftaa {
      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, sprwoaa.spr_u2020_) != -1) {
         throw new sprftaa(sprixl.spr_u2156__u201C_/* $VF was: spr⅖“ */("k.I.\\=Z?SoY=^.PoX'Z=Z,O*Io] N!_a"));
      }

      this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u222D_/* $VF was: spr∭ */();
      this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2532__u3181_/* $VF was: spr┲ㆁ */(new sprsqaa(s, 0));
   }

   public void spr_u222B__u322E__u20DE_/* $VF was: spr∫㈮⃞ */(short i) {
      this.spr_u2531__u25A2_/* $VF was: spr┱▢ */((short)i);
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) throws sprftaa {
      this.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s);
   }

   public short spr_u2511__u258F_/* $VF was: spr┑▏ */() {
      if (this.spr_u2046_ >= 0) {
         return this.spr_u2046_;
      }

      sprdga a;
      if ((a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */()) == null) {
         return 0;
      }

      short ax;
      if ((
            ax = a.spr_u250C__u2122_/* $VF was: spr┌™ */()
               .spr_u2153__u2013_/* $VF was: spr⅓– */()
               .spr_u2534_/* $VF was: spr┴ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */())
               .spr_u2511__u258F_/* $VF was: spr┑▏ */()
         )
         < 0) {
         try {
            return a.spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u2023_;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return ax;
   }

   public sprjkba spr_u2109__u3181_/* $VF was: spr℉ㆁ */() throws sprftaa {
      sprjkba a = new sprjkba(0);
      int j = 0;
      a.spr_uFEFF__u2014_ = this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
      a.spr_u2022_ = this.spr_u2022_;
      a.spr_u2019_ = this.spr_u2019_;
      a.spr_u2528__u322E__u20DE_/* $VF was: spr┨㈮⃞ */(this.spr_u252F__u2586_/* $VF was: spr┯▆ */());
      a.spr_u232B__u322E__u20DE_/* $VF was: spr⌫㈮⃞ */(this.spr_u252E__u3181_/* $VF was: spr┮ㆁ */());
      a.spr_u322F__u20E0__u3181_/* $VF was: spr㈯⃠ㆁ */(this.spr_u2515__u322E__u20DE_/* $VF was: spr┕㈮⃞ */());
      a.spr_u253D__u3181_/* $VF was: spr┽ㆁ */(this.spr_u253B__u322E__u20DE_/* $VF was: spr┻㈮⃞ */());
      a.spr_u215A__u2593_/* $VF was: spr⅚▓ */(this.spr_u2580__u2545_/* $VF was: spr▀╅ */());
      a.spr_u2553__u322E__u20DE_/* $VF was: spr╓㈮⃞ */(this.spr_u215A__u3181_/* $VF was: spr⅚ㆁ */());
      a.spr_u2538__u3181_/* $VF was: spr┸ㆁ */(this.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */());
      a.spr_u2501__u322E__u20DE_/* $VF was: spr━㈮⃞ */(this.spr_u2532__u2586_/* $VF was: spr┲▆ */());
      a.spr_u203C_ = -1;
      a.spr_u2042_ = false;
      a.spr_u21A0_ = false;
      a.spr_uFE3B_ = this.spr_uFE3B_;
      a.spr_u2504__u322E__u20DE_/* $VF was: spr┄㈮⃞ */(this.spr_u2156__u3181_/* $VF was: spr⅖ㆁ */());
      a.spr_u00AC_ = this.spr_u00AC_;
      a.spr_u2023_ = this.spr_u2023_;
      a.spr_u2020_ = this.spr_u2020_;
      a.spr_u2579__u3181_/* $VF was: spr╹ㆁ */(this.spr_u2526__u00AC_/* $VF was: spr┦¬ */());
      a.spr_u2592__u3181_/* $VF was: spr▒ㆁ */(this.spr_u251A__u3181_/* $VF was: spr┚ㆁ */());
      a.spr_u2554__u3181_/* $VF was: spr╔ㆁ */(this.spr_u2508__u00AC_/* $VF was: spr┈¬ */());
      a.spr_u25A5__u3181_/* $VF was: spr▥ㆁ */(this.spr_u2508__u322E__u20DE_/* $VF was: spr┈㈮⃞ */());
      a.spr_u2153__u2544_/* $VF was: spr⅓╄ */(this.spr_u222D__u2545_/* $VF was: spr∭╅ */());
      a.spr_u222E_ = this.spr_u222E_;
      a.spr_u2031_ = this.spr_u2031_;
      a.spr_u201D_ = this.spr_u201D_;
      a.spr_u2531__u25A2_/* $VF was: spr┱▢ */(this.spr_u2511__u258F_/* $VF was: spr┑▏ */());
      a.spr_u257E__u25A4_/* $VF was: spr╾▤ */(this.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */());
      a.spr_u201C__u25A2_/* $VF was: spr“▢ */(this.spr_u3180__u25A2_/* $VF was: sprㆀ▢ */());
      a.spr_u2122_.spr_u2031_ = a;

      for (int ax = 0; j < this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ax) {
         a.spr_u2122_.spr_u2532__u3181_/* $VF was: spr┲ㆁ */(this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(ax++).spr_u2109__u3181_/* $VF was: spr℉ㆁ */());
      }

      return a;
   }

   public boolean spr_u252E__u3181_/* $VF was: spr┮ㆁ */() {
      if ((this.spr_u201C_ & 65535 & 2) == 0) {
         sprjkba sprjkba;
         if ((this.spr_u2022_ & 2) == 0) {
            this.spr_u2030_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u201D_.spr_u2019_ & 65535 & 2) != 0;
            sprjkba = this;
         } else {
            this.spr_u2030_ = (this.spr_u2019_ & 2) != 0;
            sprjkba = this;
         }

         if (sprjkba.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u201C_ = 0;
            return this.spr_u2030_;
         }

         this.spr_u201C_ |= 2;
      }

      return this.spr_u2030_;
   }

   public short spr_u250D__u322E__u20DE_/* $VF was: spr┍㈮⃞ */() {
      return this.spr_u2020_;
   }

   public short spr_u257D__u322E__u20DE_/* $VF was: spr╽㈮⃞ */() {
      return this.spr_u203B_;
   }

   public int spr_u2543__u3181_/* $VF was: spr╃ㆁ */() {
      return this.spr_u2023_;
   }

   public sprjbba spr_u252D__u322E__u20DE_/* $VF was: spr┭㈮⃞ */() {
      if (this.spr_u2156__u3181_/* $VF was: spr⅖ㆁ */() == -1) {
         return this.spr_u2158__u3181_/* $VF was: spr⅘ㆁ */() == 0 ? sprjbba.spr_u2031_ : sprjbba.spr_u2020_;
      } else {
         return sprjbba.spr_u201D_;
      }
   }

   public short spr_u2502__u322E__u20DE_/* $VF was: spr│㈮⃞ */() {
      return this.spr_u00AE_;
   }

   public sprjkba(sprjkba sprjkba) throws sprdwaa {
      super();
      int j = 0;
      this.spr_u2122_ = new spraxaa();
      this.spr_u2013_ = null;
      this.spr_uFEFF__u2014_ = sprjkba.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
      this.spr_u2022_ = sprjkba.spr_u2022_;
      this.spr_u2019_ = sprjkba.spr_u2019_;
      this.spr_u201C_ = sprjkba.spr_u201C_;
      this.spr_u224C_ = sprjkba.spr_u224C_;
      this.spr_u2030_ = sprjkba.spr_u2030_;
      this.spr_u224B_ = sprjkba.spr_u224B_;
      this.spr_u233B_ = sprjkba.spr_u233B_;
      this.spr_u2021_ = sprjkba.spr_u2021_;
      this.spr_u2026_ = sprjkba.spr_u2026_;
      this.spr_u232C_ = sprjkba.spr_u232C_;
      this.spr_u00A9_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprjkba.spr_u00A9_);
      this.spr_u203C_ = sprjkba.spr_u203C_;
      this.spr_u2042_ = sprjkba.spr_u2042_;
      this.spr_u21A0_ = sprjkba.spr_u21A0_;
      this.spr_uFE3B_ = sprjkba.spr_uFE3B_;
      this.spr_u203B_ = sprjkba.spr_u203B_;
      this.spr_u00AC_ = sprjkba.spr_u00AC_;
      this.spr_u2023_ = sprjkba.spr_u2023_;
      this.spr_u2020_ = sprjkba.spr_u2020_;
      this.spr_uFE3C_ = sprjkba.spr_uFE3C_;
      this.spr_u00AE_ = sprjkba.spr_u00AE_;
      this.spr_uFE34_ = sprjkba.spr_uFE34_;
      this.spr_u232D_ = sprjkba.spr_u232D_;
      this.spr_u00A7_ = sprjkba.spr_u00A7_;
      this.spr_u222E_ = sprjkba.spr_u222E_;
      this.spr_u2031_ = sprjkba.spr_u2031_;
      this.spr_u201D_ = sprjkba.spr_u201D_;
      this.spr_u2046_ = sprjkba.spr_u2046_;
      this.spr_u2018_ = sprjkba.spr_u2018_;
      this.spr_u00B6_ = sprjkba.spr_u00B6_;
      this.spr_u2122_.spr_u2031_ = this;

      for (int a = 0; j < sprjkba.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         this.spr_u2122_.spr_u2532__u3181_/* $VF was: spr┲ㆁ */(new sprsqaa(sprjkba.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(a++)));
      }
   }

   public void spr_u215A__u2593_/* $VF was: spr⅚▓ */(char i) {
      this.spr_u2020_ = 0;
      this.spr_u203B_ = -1;
      this.spr_u2021_ = (short)i;
      if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u257A__u3181_/* $VF was: spr╺ㆁ */(short i) {
      this.spr_u2592__u3181_/* $VF was: spr▒ㆁ */((short)i);
   }

   public boolean spr_u222D__u2545_/* $VF was: spr∭╅ */() {
      int a = this.spr_u00A7_;
      if (this.spr_u00A7_ < 0) {
         try {
            a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u2021_;
         } catch (Exception exception) {
            return a > 0;
         }

         return a > 0;
      } else {
         return a > 0;
      }
   }

   public void spr_u2579__u3181_/* $VF was: spr╹ㆁ */(sprroaa sprroaa) {
      if (this.spr_uFE3C_ != sprroaa) {
         this.spr_uFE3C_ = sprroaa;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u322B__u20E1__u3181_/* $VF was: spr㈫⃡ㆁ */() {
      if (this.spr_u2021_ < 0) {
         this.spr_u2021_ = 8226;
      }

      if (this.spr_u2026_ < 0) {
         this.spr_u2026_ = 0;
      }

      if (this.spr_u232C_ < 0) {
         this.spr_u232C_ = 100;
      }

      if (this.spr_u00AE_ < 0) {
         this.spr_u00AE_ = 100;
      }

      if (this.spr_uFE34_ < 0) {
         this.spr_uFE34_ = 0;
      }

      if (this.spr_u232D_ < 0) {
         this.spr_u232D_ = 0;
      }

      if (this.spr_u2046_ < 0) {
         this.spr_u2046_ = 0;
      }

      if (this.spr_u2018_ < 0) {
         this.spr_u2018_ = 0;
      }

      if (this.spr_u00B6_ < 0) {
         this.spr_u00B6_ = 576;
      }

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprsqaa)a.next()).spr_u322B__u20E1__u3181_/* $VF was: spr㈫⃡ㆁ */();
      }

      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public short spr_u251C__u3181_/* $VF was: spr├ㆁ */() {
      return this.spr_u2018_;
   }

   public void spr_u322F__u20E0__u3181_/* $VF was: spr㈯⃠ㆁ */(boolean i) {
      if (this.spr_u2515__u322E__u20DE_/* $VF was: spr┕㈮⃞ */() != i) {
         this.spr_u224B_ = (boolean)i;
         this.spr_u2555__u322E__u20DE_/* $VF was: spr╕㈮⃞ */(4, (boolean)i);
         if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
            this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
         }
      }
   }

   public void spr_u201C__u25A2_/* $VF was: spr“▢ */(short i) {
      if (i < -1) {
         i = -1;
      }

      if (this.spr_u00B6_ != i) {
         this.spr_u00B6_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public short spr_u2540__u322E__u20DE_/* $VF was: spr╀㈮⃞ */() {
      return this.spr_u2031_;
   }

   public short spr_u251A__u3181_/* $VF was: spr┚ㆁ */() {
      int a = this.spr_u00AE_;
      if (this.spr_u00AE_ == -1) {
         try {
            return this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u00AE_;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return (short)a;
   }

   public boolean spr_u257D__u3181_/* $VF was: spr╽ㆁ */(sprjkba sprjkba) {
      return this.spr_uFEFF__u2014_ == sprjkba.spr_uFEFF__u2014_
         && this.spr_u252F__u2586_/* $VF was: spr┯▆ */() == sprjkba.spr_u252F__u2586_/* $VF was: spr┯▆ */()
         && this.spr_u252E__u3181_/* $VF was: spr┮ㆁ */() == sprjkba.spr_u252E__u3181_/* $VF was: spr┮ㆁ */()
         && this.spr_u2515__u322E__u20DE_/* $VF was: spr┕㈮⃞ */() == sprjkba.spr_u2515__u322E__u20DE_/* $VF was: spr┕㈮⃞ */()
         && this.spr_u253B__u322E__u20DE_/* $VF was: spr┻㈮⃞ */() == sprjkba.spr_u253B__u322E__u20DE_/* $VF was: spr┻㈮⃞ */()
         && this.spr_u2021_ == sprjkba.spr_u2021_
         && this.spr_u2026_ == sprjkba.spr_u2026_
         && this.spr_u232C_ == sprjkba.spr_u232C_
         && this.spr_u203C_ == sprjkba.spr_u203C_
         && (
            this.spr_u203C_ >= 0
               || this.spr_u00A9_.spr_u250A__u2013_/* $VF was: spr┊– */() == sprjkba.spr_u00A9_.spr_u250A__u2013_/* $VF was: spr┊– */()
                  && (this.spr_u00A9_.spr_u2447__u2528_/* $VF was: spr⑇┨ */() & 16777215) == (sprjkba.spr_u00A9_.spr_u2447__u2528_/* $VF was: spr⑇┨ */() & 16777215)
         )
         && this.spr_uFE3B_ == sprjkba.spr_uFE3B_
         && this.spr_u203B_ == sprjkba.spr_u203B_
         && this.spr_u00AC_ == sprjkba.spr_u00AC_
         && this.spr_u2023_ == sprjkba.spr_u2023_
         && this.spr_u2020_ == sprjkba.spr_u2020_
         && this.spr_uFE3C_ == sprjkba.spr_uFE3C_
         && this.spr_u00AE_ == sprjkba.spr_u00AE_
         && this.spr_uFE34_ == sprjkba.spr_uFE34_
         && this.spr_u232D_ == sprjkba.spr_u232D_
         && this.spr_u00A7_ == sprjkba.spr_u00A7_
         && this.spr_u222E_ == sprjkba.spr_u222E_
         && this.spr_u2031_ == sprjkba.spr_u2031_
         && this.spr_u201D_ == sprjkba.spr_u201D_
         && this.spr_u2046_ == sprjkba.spr_u2046_
         && this.spr_u2018_ == sprjkba.spr_u2018_
         && this.spr_u00B6_ == sprjkba.spr_u00B6_;
   }

   public void spr_u232B__u322E__u20DE_/* $VF was: spr⌫㈮⃞ */(boolean i) {
      if (this.spr_u252E__u3181_/* $VF was: spr┮ㆁ */() != i) {
         this.spr_u2030_ = (boolean)i;
         this.spr_u2555__u322E__u20DE_/* $VF was: spr╕㈮⃞ */(2, (boolean)i);
         if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
            this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
         }
      }
   }

   public void spr_uFE3B__u322E__u20DE_/* $VF was: spr︻㈮⃞ */(short i) {
      if (i >= 0) {
         this.spr_u2042_ = false;
      }

      this.spr_u203C_ = i;
   }

   public void spr_u251A__u322E__u20DE_/* $VF was: spr┚㈮⃞ */(short i) {
      this.spr_u2031_ = (short)i;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public String spr_u2531__u3180_/* $VF was: spr┱ㆀ */() {
      String s = "";

      int a;
      for (int j = a = 0; j < this.spr_u2122_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         sprsqaa sprsqaa = this.spr_u2122_.spr_u2534_/* $VF was: spr┴ */(a);
         a++;
         s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprsqaa.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
      }

      return s;
   }

   public boolean spr_u253B__u322E__u20DE_/* $VF was: spr┻㈮⃞ */() {
      if ((this.spr_u201C_ & 65535 & 8) == 0) {
         sprjkba sprjkba;
         if ((this.spr_u2022_ & 8) == 0) {
            this.spr_u233B_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u201D_.spr_u2019_ & 65535 & 8) != 0;
            sprjkba = this;
         } else {
            this.spr_u233B_ = (this.spr_u2019_ & 8) != 0;
            sprjkba = this;
         }

         if (sprjkba.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u201C_ = 0;
            return this.spr_u233B_;
         }

         this.spr_u201C_ |= 8;
      }

      return this.spr_u233B_;
   }

   public short spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      sprdga a;
      sprzraa ax;
      sprnzaa axx;
      int axxx;
      if (this.spr_uFEFF__u2014_ == 0
         && (a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */()) instanceof sprzraa
         && (axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((ax = (sprzraa)a).spr_u2026_, sprnzaa.class)) != null
         && axx.spr_u2556__u25A2_/* $VF was: spr╖▢ */()
         && ax.spr_u00A7__u00A9_/* $VF was: spr§© */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         for (int j = axxx = 0; j < ax.spr_u00A7__u00A9_/* $VF was: spr§© */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++axxx) {
            if (ax.spr_u00A7__u00A9_/* $VF was: spr§© */().spr_u2534_/* $VF was: spr┴ */(axxx) == this) {
               return (short)axxx;
            }
         }
      }

      return this.spr_uFEFF__u2014_;
   }

   public short spr_u2527__u3181_/* $VF was: spr┧ㆁ */() {
      return this.spr_u2046_;
   }

   public boolean spr_u252F__u2586_/* $VF was: spr┯▆ */() {
      if ((this.spr_u201C_ & 65535 & 1) == 0) {
         sprjkba sprjkba;
         if ((this.spr_u2022_ & 1) == 0) {
            this.spr_u224C_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u201D_.spr_u2019_ & 65535 & 1) == 1;
            sprjkba = this;
         } else {
            this.spr_u224C_ = (this.spr_u2019_ & 1) == 1;
            sprjkba = this;
         }

         if (sprjkba.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u201C_ = 0;
            return this.spr_u224C_;
         }

         this.spr_u201C_ |= 1;
      }

      return this.spr_u224C_;
   }

   public void spr_u2529__u3181_/* $VF was: spr┩ㆁ */(sprkiba sprkiba) {
      this.spr_u257E__u3181_/* $VF was: spr╾ㆁ */(sprkiba);
   }

   public sprmqja spr_u2532__u2586_/* $VF was: spr┲▆ */() throws sprftaa {
      if (!this.spr_u2515__u322E__u20DE_/* $VF was: spr┕㈮⃞ */() && this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         return this.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u2592__u00A7_/* $VF was: spr▒§ */();
      }

      if (this.spr_u25A9__u2595_/* $VF was: spr▩▕ */() instanceof spruhba) {
         if (this.spr_u2042_) {
            return ((spruhba)this.spr_u25A9__u2595_/* $VF was: spr▩▕ */()).spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(1);
         }

         if (this.spr_u203C_ != -1) {
            return ((spruhba)this.spr_u25A9__u2595_/* $VF was: spr▩▕ */()).spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(this.spr_u203C_);
         }
      } else if (this.spr_u2042_) {
         sprmqja sprmqja = null;

         sprmqja sprmqjax;
         label42: {
            try {
               sprmqja = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u2042_;
            } catch (Exception exception) {
               sprmqjax = sprmqja;
               exception.printStackTrace();
               break label42;
            }

            sprmqjax = sprmqja;
         }

         if (!sprmqja.spr_u2586__u233C__uFEFF__u2014_/* $VF was: spr▆⌼﻿— */(sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(sprmqjax))) {
            return sprmqja;
         }
      } else {
         sprvzaa sprvzaa;
         if (this.spr_u203C_ >= 0 && (sprvzaa = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u251D__u00AE_/* $VF was: spr┝® */()) != null) {
            return sprvzaa.spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(this.spr_u203C_);
         }

         if (!sprmqja.spr_u2586__u233C__uFEFF__u2014_/* $VF was: spr▆⌼﻿— */(sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(this.spr_u00A9_))) {
            return sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(this.spr_u00A9_));
         }
      }

      return sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */();
   }

   public void spr_u2579__u322E__u20DE_/* $VF was: spr╹㈮⃞ */(short i) {
      if (i < -1) {
         i = -1;
      }

      if (i > 0) {
         this.spr_u203B_ = -1;
      }

      this.spr_u2020_ = (short)i;
      this.spr_u00AC_ = 1;
      if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public short spr_u2508__u322E__u20DE_/* $VF was: spr┈㈮⃞ */() {
      return this.spr_u232D_;
   }

   public void spr_u257E__u3181_/* $VF was: spr╾ㆁ */(sprkiba sprkiba) {
      this.spr_u2023_ = (short)sprkiba.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u00AC_ = 1;
      if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public short spr_u2156__u3181_/* $VF was: spr⅖ㆁ */() {
      if (this.spr_u203B_ != -2) {
         return this.spr_u203B_;
      }

      int i = 0;

      try {
         i = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u2026_;
      } catch (Exception exception) {
         exception.printStackTrace();
         return (short)(i < -1 ? -1 : i);
      }

      return (short)(i < -1 ? -1 : i);
   }

   public void spr_u2553__u322E__u20DE_/* $VF was: spr╓㈮⃞ */(int i) {
      if (this.spr_u2026_ != i) {
         this.spr_u2026_ = (short)i;
         if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
            this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
         }
      }

      this.spr_u232B__u322E__u20DE_/* $VF was: spr⌫㈮⃞ */(i >= 0);
   }

   public sprroaa spr_u257B__u322E__u20DE_/* $VF was: spr╻㈮⃞ */() {
      return this.spr_uFE3C_;
   }

   public spraxaa spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */() {
      return this.spr_u2122_;
   }

   public short spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */() {
      if (this.spr_u2018_ >= 0) {
         return this.spr_u2018_;
      }

      sprdga a;
      short ax;
      if ((
            ax = (a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */())
               .spr_u250C__u2122_/* $VF was: spr┌™ */()
               .spr_u2153__u2013_/* $VF was: spr⅓– */()
               .spr_u2534_/* $VF was: spr┴ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */())
               .spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()
         )
         < 0) {
         try {
            return a.spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_u2020_;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return ax;
   }

   public short spr_u322F__u20E0__u00AC_/* $VF was: spr㈯⃠¬ */() {
      int a = this.spr_u232D_;
      if (this.spr_u232D_ == -1) {
         try {
            return this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_uFEFF__u2014_;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return (short)a;
   }

   public sprjkba() {
      this.spr_u2013_ = null;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2022_ = 0;
      this.spr_u2019_ = 0;
      this.spr_u201C_ = 0;
      this.spr_u224C_ = false;
      this.spr_u2030_ = false;
      this.spr_u224B_ = false;
      this.spr_u233B_ = false;
      this.spr_u2021_ = -1;
      this.spr_u2026_ = -1;
      this.spr_u232C_ = -1;
      this.spr_u00A9_ = sprmqja.spr_u2031_;
      this.spr_u203C_ = -1;
      this.spr_u2042_ = true;
      this.spr_uFE3B_ = 0;
      this.spr_u203B_ = -2;
      this.spr_u00AC_ = -1;
      this.spr_u2023_ = -1;
      this.spr_u2020_ = -1;
      this.spr_uFE3C_ = sprroaa.spr_u2019_;
      this.spr_u00AE_ = -1;
      this.spr_uFE34_ = -1;
      this.spr_u232D_ = -1;
      this.spr_u00A7_ = -1;
      this.spr_u222E_ = -1;
      this.spr_u2031_ = -1;
      this.spr_u201D_ = -1;
      this.spr_u2046_ = -1;
      this.spr_u2018_ = -1;
      this.spr_u00B6_ = -1;
      this.spr_u2122_.spr_u2031_ = this;
   }

   public void spr_u222C__u322E__u20DE_/* $VF was: spr∬㈮⃞ */(short i) {
      this.spr_u2538__u3181_/* $VF was: spr┸ㆁ */((short)i);
   }

   public sprdga spr_u25A9__u2595_/* $VF was: spr▩▕ */() {
      return this.spr_u2013_ != null && this.spr_u2013_.spr_u2019_ != null ? this.spr_u2013_.spr_u2019_ : sprrhba.spr_u203C_;
   }

   public void spr_u253D__u3181_/* $VF was: spr┽ㆁ */(boolean i) {
      if (this.spr_u253B__u322E__u20DE_/* $VF was: spr┻㈮⃞ */() != i) {
         this.spr_u233B_ = (boolean)i;
         this.spr_u2555__u322E__u20DE_/* $VF was: spr╕㈮⃞ */(8, (boolean)i);
         if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
            this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
         }
      }
   }

   public void spr_u253C__u322E__u20DE_/* $VF was: spr┼㈮⃞ */(short i) {
      this.spr_u2579__u322E__u20DE_/* $VF was: spr╹㈮⃞ */((short)i);
   }

   public sprjkba(int i) {
      this();
   }

   public void spr_u2590__u2544_/* $VF was: spr▐╄ */(boolean i) {
      this.spr_u2031_ = (short)(i ? 1 : 0);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u25A5__u3181_/* $VF was: spr▥ㆁ */(short i) {
      if (this.spr_u232D_ != i) {
         this.spr_u232D_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public short spr_u2513__u322E__u20DE_/* $VF was: spr┓㈮⃞ */() {
      return this.spr_u00B6_;
   }

   public void spr_u252A__u322E__u20DE_/* $VF was: spr┪㈮⃞ */(short i) {
      this.spr_u00A7_ = (short)i;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2538__u3181_/* $VF was: spr┸ㆁ */(short i) {
      if (this.spr_u232C_ != i) {
         this.spr_u232C_ = (short)i;
         if (this.spr_u252F__u2586_/* $VF was: spr┯▆ */()) {
            this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
         }
      }
   }

   public sprroaa spr_u2526__u00AC_/* $VF was: spr┦¬ */() {
      sprroaa a = this.spr_uFE3C_;
      if (this.spr_uFE3C_ == sprroaa.spr_u2019_) {
         try {
            return sprroaa.spr_u224C__u3181_/* $VF was: spr≌ㆁ */(this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */()).spr_u201D_.spr_uFE3B_);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return a;
   }

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      if (this.spr_u2013_ != null) {
         this.spr_u2013_.spr_u250C__u3181_/* $VF was: spr┌ㆁ */(this);
      }
   }
}
