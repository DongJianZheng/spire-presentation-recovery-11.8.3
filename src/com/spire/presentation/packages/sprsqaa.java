package com.spire.presentation.packages;

import java.awt.Color;

public final class sprsqaa {
   public short spr_u2023_;
   public short spr_u2013_;
   public short spr_uFEFF__u2014_;
   public int spr_u00AC_;
   public short spr_uFE3B_;
   public boolean spr_u203B_;
   public short spr_u00A7_;
   public short spr_u2046_;
   public boolean spr_u2122_;
   private String spr_u2021_ = "";
   public sprjkba spr_u2022_ = null;
   public int spr_u00AE_;
   public boolean spr_u00A9_;
   public sprmqja spr_u2019_;
   public boolean spr_u00B6_;
   public int spr_u201C_;
   public short spr_u2018_;
   public boolean spr_u2020_;
   public short spr_u2026_;
   public boolean spr_u203C_;
   public sprsfba spr_u201D_ = null;
   public int spr_u2031_;

   public void spr_u250A__u322E__u20DE_/* $VF was: spr┊㈮⃞ */(int i) {
      if (this.spr_uFE3B_ != i) {
         this.spr_uFE3B_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public sprozy spr_u2581__u3181_/* $VF was: spr▁ㆁ */() {
      if (this.spr_u2022_ != null) {
         sprdga sprdga = this.spr_u2022_.spr_u25A9__u2595_/* $VF was: spr▩▕ */();

         try {
            return sprdga.spr_u203B__u00A7_/* $VF was: spr※§ */(this.spr_u2022_.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */());
         } catch (Exception exception) {
            exception.printStackTrace();
            return null;
         }
      } else {
         return sprrhba.spr_u203C_.spr_u203B__u00A7_/* $VF was: spr※§ */((short)0);
      }
   }

   public void spr_u2042__u25A2_/* $VF was: spr⁂▢ */(short i) {
      if (this.spr_u2023_ != i) {
         this.spr_u2023_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public sprsqaa() {
      this.spr_u201C_ = 0;
      this.spr_u00AE_ = 0;
      this.spr_u00AC_ = 0;
      this.spr_uFE3B_ = -1;
      this.spr_u2026_ = -1;
      this.spr_u2046_ = -1;
      this.spr_u00A7_ = -1;
      this.spr_u2013_ = -1;
      this.spr_uFEFF__u2014_ = -1;
      this.spr_u2018_ = -1;
      this.spr_u2019_ = sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.BLACK);
      this.spr_u2031_ = 3;
      this.spr_u203C_ = true;
      this.spr_u2023_ = -101;
   }

   public boolean spr_u258A__u25A2_/* $VF was: spr▊▢ */() {
      if ((this.spr_u00AC_ & 65535 & 16) == 0) {
         sprsqaa sprsqaa;
         if ((this.spr_u201C_ & 16) != 0) {
            this.spr_u203B_ = (this.spr_u00AE_ & 65535 & 16) != 0;
            sprsqaa = this;
         } else {
            this.spr_u203B_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u2020_ & 65535 & 16) != 0;
            sprsqaa = this;
         }

         if (sprsqaa.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u00AC_ = 0;
            return this.spr_u203B_;
         }

         this.spr_u00AC_ |= 16;
      }

      return this.spr_u203B_;
   }

   public sprmqja spr_u2592__u00A7_/* $VF was: spr▒§ */() throws sprftaa {
      if (this.spr_u25A9__u2595_/* $VF was: spr▩▕ */() instanceof spruhba) {
         if (this.spr_u203C_) {
            return ((spruhba)this.spr_u25A9__u2595_/* $VF was: spr▩▕ */()).spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(1);
         }

         if (this.spr_u2031_ != -1) {
            return ((spruhba)this.spr_u25A9__u2595_/* $VF was: spr▩▕ */()).spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(this.spr_u2031_);
         }
      } else {
         if (this.spr_u203C_) {
            return this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u00A9_;
         }

         sprvzaa a;
         if (this.spr_u2031_ != -1 && (a = this.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u251D__u00AE_/* $VF was: spr┝® */()) != null) {
            return a.spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(this.spr_u2031_);
         }
      }

      return this.spr_u2019_;
   }

   public int spr_u2511__u3181_/* $VF was: spr┑ㆁ */() {
      return this.spr_uFE3B_;
   }

   public short spr_u2522__u3181_/* $VF was: spr┢ㆁ */() {
      return this.spr_u2013_;
   }

   public int spr_u2533__u3181_/* $VF was: spr┳ㆁ */() {
      return this.spr_u2046_ != -1 ? this.spr_u2046_ : this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u201D_;
   }

   public void spr_u232C__u322E__u20DE_/* $VF was: spr⌬㈮⃞ */() {
      sprszaa sprszaa = com.spire.presentation.packages.sprszaa.spr_u203C_;
      if (this.spr_u2022_ != null) {
         sprszaa = this.spr_u2022_.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u2589__u2122_/* $VF was: spr▉™ */();
      }

      if (this.spr_u2578__u3181_/* $VF was: spr╸ㆁ */() == -1) {
         this.spr_u251E__u3181_/* $VF was: spr┞ㆁ */(this.spr_u2533__u3181_/* $VF was: spr┳ㆁ */());
      }

      if (this.spr_u25A2__u3181_/* $VF was: spr▢ㆁ */() == -101) {
         this.spr_u2042__u25A2_/* $VF was: spr⁂▢ */(this.spr_u258D__u2513_/* $VF was: spr▍┓ */());
      }

      if (this.spr_u25D0__u3181_/* $VF was: spr◐ㆁ */() == -1) {
         this.spr_u2120__u25A4_/* $VF was: spr℠▤ */(this.spr_u3028__u3180_());
      }

      if (this.spr_u2584__u3181_/* $VF was: spr▄ㆁ */() == -1) {
         this.spr_u25A5__u251C_/* $VF was: spr▥├ */(this.spr_u253C__u251C_/* $VF was: spr┼├ */());
      }

      if (this.spr_u2511__u3181_/* $VF was: spr┑ㆁ */() == -1) {
         this.spr_u2516__u322E__u20DE_/* $VF was: spr┖㈮⃞ */(this.spr_u2503__u322E__u20DE_/* $VF was: spr┃㈮⃞ */());
      }

      if (this.spr_u2519__u3181_/* $VF was: spr┙ㆁ */() == -1) {
         this.spr_u203C__u322E__u20DE_/* $VF was: spr‼㈮⃞ */(this.spr_u3181__u3181_());
      }

      if (this.spr_u203C_ || this.spr_u2550__u3181_/* $VF was: spr═ㆁ */() >= 0) {
         try {
            this.spr_u2528__u3181_/* $VF was: spr┨ㆁ */(this.spr_u2592__u00A7_/* $VF was: spr▒§ */());
            return;
         } catch (sprftaa sprftaa) {
            sprftaa.printStackTrace();
         }
      }
   }

   public void spr_u2523__u3180_/* $VF was: spr┣ㆀ */(String s) throws sprftaa {
      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, sprwoaa.spr_u2020_) != -1) {
         throw new sprftaa(
            sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4b\u0016b\u0003q\u0005s\f#\u0006q\u0001b\u000f#\u0007k\u0005q\u0005`\u0010f\u0016#\u0002l\u0011m\u0000")
         );
      }

      this.spr_u2021_ = s;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u250B__u3180_/* $VF was: spr┋ㆀ */(boolean i) {
      if (this.spr_u258A__u25A2_/* $VF was: spr▊▢ */() != i) {
         this.spr_u203B_ = (boolean)i;
         this.spr_u201C_ |= 16;
         if (i) {
            this.spr_u2122_ = false;
         }

         sprsqaa sprsqaa;
         if (this.spr_u203B_) {
            sprsqaa = this;
            this.spr_u00AE_ |= 16;
            this.spr_u00AE_ &= -513;
         } else {
            sprsqaa = this;
            this.spr_u00AE_ &= -17;
         }

         sprsqaa.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u246B__u25A2_/* $VF was: spr⑫▢ */(boolean i) {
      if (this.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */() != i) {
         this.spr_u00A9_ = (boolean)i;
         this.spr_u201C_ |= 1;
         sprsqaa sprsqaa;
         if (this.spr_u00A9_) {
            sprsqaa = this;
            this.spr_u00AE_ |= 1;
         } else {
            sprsqaa = this;
            this.spr_u00AE_ &= -2;
         }

         sprsqaa.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u253F__u3181_/* $VF was: spr┿ㆁ */(int i) {
      if (this.spr_u2046_ != i) {
         this.spr_u2046_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u2528__u3181_/* $VF was: spr┨ㆁ */(sprmqja sprmqja) {
      if (sprmqja.spr_u2586__u233C__uFEFF__u2014_/* $VF was: spr▆⌼﻿— */(sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(sprmqja))) {
         this.spr_u203C_ = true;
      } else {
         this.spr_u203C_ = false;
         this.spr_u2019_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqja);
         this.spr_u2031_ = -1;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public sprsfba spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u201D_;
   }

   public sprsqaa(String s, int i) {
      this(i);
      this.spr_u2021_ = s;
   }

   public void spr_u257C__u322E__u20DE_/* $VF was: spr╼㈮⃞ */(int i) {
      if (this.spr_u00A7_ != i) {
         this.spr_u00A7_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u2120__u25A4_/* $VF was: spr℠▤ */(short i) {
      if (this.spr_u2018_ != i) {
         this.spr_u2018_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u251E__u3181_/* $VF was: spr┞ㆁ */(int i) {
      if (this.spr_u2046_ != i) {
         this.spr_u2046_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u25A5__u251C_/* $VF was: spr▥├ */(int i) {
      if (this.spr_u2026_ != i) {
         this.spr_u2026_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public sprsqaa(sprsqaa sprsqaa, int i) {
      this(i);
      this.spr_u2021_ = sprsqaa.spr_u2021_;
      this.spr_u201C_ = sprsqaa.spr_u201C_;
      this.spr_u00AE_ = sprsqaa.spr_u00AE_;
      this.spr_u00AC_ = 0;
      this.spr_uFE3B_ = sprsqaa.spr_uFE3B_;
      this.spr_u2026_ = sprsqaa.spr_u2026_;
      this.spr_u2046_ = sprsqaa.spr_u2046_;
      this.spr_u00A7_ = sprsqaa.spr_u00A7_;
      this.spr_u2013_ = sprsqaa.spr_u2013_;
      this.spr_uFEFF__u2014_ = sprsqaa.spr_uFEFF__u2014_;
      this.spr_u2018_ = sprsqaa.spr_u2018_;
      this.spr_u2019_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprsqaa.spr_u2019_);
      this.spr_u2031_ = sprsqaa.spr_u2031_;
      this.spr_u203C_ = sprsqaa.spr_u203C_;
      this.spr_u2023_ = sprsqaa.spr_u2023_;
      this.spr_u201D_ = sprsqaa.spr_u201D_;
   }

   public int spr_u2584__u3181_/* $VF was: spr▄ㆁ */() {
      return this.spr_u2026_;
   }

   public sprsqaa(sprsqaa sprsqaa) {
      this();
      this.spr_u2021_ = sprsqaa.spr_u2021_;
      this.spr_u201C_ = sprsqaa.spr_u201C_;
      this.spr_u00AE_ = sprsqaa.spr_u00AE_;
      this.spr_u00AC_ = 0;
      this.spr_u00A9_ = sprsqaa.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */();
      this.spr_u00B6_ = sprsqaa.spr_u2550__u25A2_/* $VF was: spr═▢ */();
      this.spr_u2020_ = sprsqaa.spr_u2517__u25A2_/* $VF was: spr┗▢ */();
      this.spr_u203B_ = sprsqaa.spr_u258A__u25A2_/* $VF was: spr▊▢ */();
      this.spr_u2122_ = sprsqaa.spr_u2542__u3180_/* $VF was: spr╂ㆀ */();
      this.spr_uFE3B_ = sprsqaa.spr_uFE3B_;
      this.spr_u2026_ = sprsqaa.spr_u2026_;
      this.spr_u2046_ = sprsqaa.spr_u2046_;
      this.spr_u00A7_ = sprsqaa.spr_u00A7_;
      this.spr_u2013_ = sprsqaa.spr_u2013_;
      this.spr_uFEFF__u2014_ = sprsqaa.spr_uFEFF__u2014_;
      this.spr_u2018_ = sprsqaa.spr_u2018_;
      this.spr_u2019_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprsqaa.spr_u2019_);
      this.spr_u2031_ = sprsqaa.spr_u2031_;
      this.spr_u203C_ = sprsqaa.spr_u203C_;
      this.spr_u2023_ = sprsqaa.spr_u2023_;
      this.spr_u201D_ = sprsqaa.spr_u201D_;
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
   }

   public short spr_u250F__u3181_/* $VF was: spr┏ㆁ */() {
      return this.spr_uFEFF__u2014_;
   }

   public void spr_u2516__u322E__u20DE_/* $VF was: spr┖㈮⃞ */(int i) {
      if (this.spr_uFE3B_ != i) {
         this.spr_uFE3B_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u00AC__u322E__u20DE_/* $VF was: spr¬㈮⃞ */(short i) {
      this.spr_uFEFF__u2014_ = (short)i;
   }

   public short spr_u25A2__u3181_/* $VF was: spr▢ㆁ */() {
      return this.spr_u2023_;
   }

   public sprmqja spr_u201D__u322E__u20DE_/* $VF was: spr”㈮⃞ */() {
      return this.spr_u203C_ ? sprmqja.spr_u2031_ : this.spr_u2019_;
   }

   public int spr_u2503__u322E__u20DE_/* $VF was: spr┃㈮⃞ */() {
      if (this.spr_uFE3B_ != -1) {
         return this.spr_uFE3B_;
      }

      int a = this.spr_u253C__u251C_/* $VF was: spr┼├ */();
      return this.spr_u2022_
               .spr_u2013_
               .spr_u2019_
               .spr_u251D__u00AE_/* $VF was: spr┝® */()
               .spr_u250B__u322E__u20DE_/* $VF was: spr┋㈮⃞ */()
               .spr_u251C__u250D_/* $VF was: spr├┍ */()
               .spr_u253C__u250D_/* $VF was: spr┼┍ */(a)
               .spr_u258F__u2513_/* $VF was: spr▏┓ */()
            == sprwhba.spr_u2122_
         ? a
         : this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u2026_;
   }

   public void spr_u322B__u20E1__u3181_/* $VF was: spr㈫⃡ㆁ */() {
      if (this.spr_u2026_ < 0) {
         this.spr_u2026_ = 0;
      }

      if (this.spr_u2018_ < 0) {
         this.spr_u2018_ = 18;
      }

      if (this.spr_u2023_ < -100) {
         this.spr_u2023_ = 0;
      }
   }

   public boolean spr_u2444__u3181_/* $VF was: spr⑄ㆁ */() {
      if ((this.spr_u00AC_ & 65535 & 1) == 0) {
         sprsqaa sprsqaa;
         if ((this.spr_u201C_ & 1) != 0) {
            this.spr_u00A9_ = (this.spr_u00AE_ & 65535 & 1) != 0;
            sprsqaa = this;
         } else {
            this.spr_u00A9_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u2020_ & 65535 & 1) != 0;
            sprsqaa = this;
         }

         if (sprsqaa.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u00AC_ = 0;
            return this.spr_u00A9_;
         }

         this.spr_u00AC_ |= 1;
      }

      return this.spr_u00A9_;
   }

   public void spr_u2557__u3181_/* $VF was: spr╗ㆁ */(short i) {
      this.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)i);
   }

   public void spr_u203C__u322E__u20DE_/* $VF was: spr‼㈮⃞ */(int i) {
      if (this.spr_u00A7_ != i) {
         this.spr_u00A7_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja sprmqja) {
      sprsqaa sprsqaa;
      if (sprmqja.spr_u2586__u233C__uFEFF__u2014_/* $VF was: spr▆⌼﻿— */(sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(sprmqja))) {
         sprsqaa = this;
         this.spr_u203C_ = true;
      } else {
         sprsqaa = this;
         this.spr_u203C_ = false;
         this.spr_u2019_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqja);
         this.spr_u2031_ = -1;
      }

      sprsqaa.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2581__u25A2_/* $VF was: spr▁▢ */(boolean i) {
      if (this.spr_u2550__u25A2_/* $VF was: spr═▢ */() != i) {
         this.spr_u00B6_ = (boolean)i;
         this.spr_u201C_ |= 2;
         sprsqaa sprsqaa;
         if (this.spr_u00B6_) {
            sprsqaa = this;
            this.spr_u00AE_ |= 2;
         } else {
            sprsqaa = this;
            this.spr_u00AE_ &= -3;
         }

         sprsqaa.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u2590__u3181_/* $VF was: spr▐ㆁ */(short i) {
      if (this.spr_u2023_ != i) {
         this.spr_u2023_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public String spr_u2531__u3180_/* $VF was: spr┱ㆀ */() {
      return this.spr_u2021_;
   }

   public void spr_u2527__u322E__u20DE_/* $VF was: spr┧㈮⃞ */(sprsfba sprsfba) {
      this.spr_u201D_ = sprsfba;
   }

   public void spr_u222F__u322E__u20DE_/* $VF was: spr∯㈮⃞ */(short i) {
      this.spr_u2013_ = (short)i;
   }

   public short spr_u3028__u3180_() {
      return this.spr_u2018_ != -1 ? this.spr_u2018_ : this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u203C_;
   }

   public int spr_u253C__u251C_/* $VF was: spr┼├ */() {
      return this.spr_u2026_ != -1 ? this.spr_u2026_ : this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u2022_;
   }

   public short spr_u25D0__u3181_/* $VF was: spr◐ㆁ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u2542__u3180_/* $VF was: spr╂ㆀ */() {
      sprsqaa sprsqaa;
      label57: {
         if ((this.spr_u00AC_ & 65535 & 512) == 0) {
            if ((this.spr_u201C_ & 512) != 0) {
               this.spr_u2122_ = (this.spr_u00AE_ & 65535 & 512) != 0;
               sprsqaa = this;
            } else {
               this.spr_u2122_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u2020_ & 65535 & 512) != 0;
               sprsqaa = this;
            }

            if (sprsqaa.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
               sprsqaa = this;
               this.spr_u00AC_ = 0;
               break label57;
            }

            this.spr_u00AC_ |= 512;
         }

         sprsqaa = this;
      }

      if ((sprsqaa.spr_u00AC_ & 65535 & 512) == 0) {
         if ((this.spr_u201C_ & 65535) == 0) {
            this.spr_u2122_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u2020_ & 65535 & 512) != 0;
            sprsqaa = this;
         } else {
            this.spr_u2122_ = (this.spr_u00AE_ & 65535 & 512) != 0;
            sprsqaa = this;
         }

         if (sprsqaa.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u00AC_ = 0;
            return this.spr_u2122_;
         }

         this.spr_u00AC_ |= 512;
      }

      return this.spr_u2122_;
   }

   public void spr_u2518__u322E__u20DE_/* $VF was: spr┘㈮⃞ */(short i) {
      if (i >= 0) {
         this.spr_u203C_ = false;
      }

      this.spr_u2031_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = (2 ^ 5) << 4;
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

   public boolean spr_u2550__u25A2_/* $VF was: spr═▢ */() {
      if ((this.spr_u00AC_ & 65535 & 2) == 0) {
         sprsqaa sprsqaa;
         if ((this.spr_u201C_ & 2) != 0) {
            this.spr_u00B6_ = (this.spr_u00AE_ & 65535 & 2) != 0;
            sprsqaa = this;
         } else {
            this.spr_u00B6_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u2020_ & 65535 & 2) != 0;
            sprsqaa = this;
         }

         if (sprsqaa.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u00AC_ = 0;
            return this.spr_u00B6_;
         }

         this.spr_u00AC_ |= 2;
      }

      return this.spr_u00B6_;
   }

   public sprsqaa spr_u2109__u3181_/* $VF was: spr℉ㆁ */() {
      sprsqaa a = new sprsqaa(0);
      a.spr_u2021_ = this.spr_u2021_;
      a.spr_u201C_ = this.spr_u201C_;
      a.spr_u2581__u25A2_/* $VF was: spr▁▢ */(this.spr_u2550__u25A2_/* $VF was: spr═▢ */());
      a.spr_u246B__u25A2_/* $VF was: spr⑫▢ */(this.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */());
      a.spr_u250B__u3180_/* $VF was: spr┋ㆀ */(this.spr_u258A__u25A2_/* $VF was: spr▊▢ */());
      a.spr_u2449__u3180_/* $VF was: spr⑉ㆀ */(this.spr_u2542__u3180_/* $VF was: spr╂ㆀ */());
      a.spr_u2509__u3180_/* $VF was: spr┉ㆀ */(this.spr_u2517__u25A2_/* $VF was: spr┗▢ */());
      a.spr_u2516__u322E__u20DE_/* $VF was: spr┖㈮⃞ */(this.spr_u2503__u322E__u20DE_/* $VF was: spr┃㈮⃞ */());
      a.spr_u25A5__u251C_/* $VF was: spr▥├ */(this.spr_u253C__u251C_/* $VF was: spr┼├ */());
      a.spr_u251E__u3181_/* $VF was: spr┞ㆁ */(this.spr_u2533__u3181_/* $VF was: spr┳ㆁ */());
      a.spr_u203C__u322E__u20DE_/* $VF was: spr‼㈮⃞ */(this.spr_u3181__u3181_());
      a.spr_u222F__u322E__u20DE_/* $VF was: spr∯㈮⃞ */(this.spr_u2522__u3181_/* $VF was: spr┢ㆁ */());
      a.spr_u00AC__u322E__u20DE_/* $VF was: spr¬㈮⃞ */(this.spr_u250F__u3181_/* $VF was: spr┏ㆁ */());
      a.spr_u2120__u25A4_/* $VF was: spr℠▤ */(this.spr_u3028__u3180_());

      sprsqaa sprsqaax;
      label14: {
         try {
            a.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u2592__u00A7_/* $VF was: spr▒§ */()));
         } catch (sprftaa sprftaa) {
            sprsqaax = a;
            sprftaa.printStackTrace();
            break label14;
         }

         sprsqaax = a;
      }

      sprsqaax.spr_u2042__u25A2_/* $VF was: spr⁂▢ */(this.spr_u258D__u2513_/* $VF was: spr▍┓ */());
      a.spr_u2527__u322E__u20DE_/* $VF was: spr┧㈮⃞ */(this.spr_u2580__u2020_/* $VF was: spr▀† */());
      return a;
   }

   public sprdga spr_u25A9__u2595_/* $VF was: spr▩▕ */() {
      return this.spr_u2022_ != null ? this.spr_u2022_.spr_u25A9__u2595_/* $VF was: spr▩▕ */() : sprrhba.spr_u203C_;
   }

   public int spr_u2519__u3181_/* $VF was: spr┙ㆁ */() {
      return this.spr_u00A7_;
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) throws sprftaa {
      this.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s);
   }

   public void spr_u2509__u3180_/* $VF was: spr┉ㆀ */(boolean i) {
      if (this.spr_u2517__u25A2_/* $VF was: spr┗▢ */() != i) {
         this.spr_u201C_ |= 4;
         this.spr_u2020_ = (boolean)i;
         sprsqaa sprsqaa;
         if (this.spr_u2020_) {
            sprsqaa = this;
            this.spr_u00AE_ |= 4;
         } else {
            sprsqaa = this;
            this.spr_u00AE_ &= -5;
         }

         sprsqaa.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public int spr_u3181__u3181_() {
      return this.spr_u00A7_ != -1 ? this.spr_u00A7_ : this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u201C_;
   }

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public int spr_u2578__u3181_/* $VF was: spr╸ㆁ */() {
      return this.spr_u2046_;
   }

   public void spr_u2449__u3180_/* $VF was: spr⑉ㆀ */(boolean i) {
      if (this.spr_u2542__u3180_/* $VF was: spr╂ㆀ */() != i) {
         this.spr_u2122_ = (boolean)i;
         this.spr_u201C_ |= 512;
         if (i) {
            this.spr_u203B_ = false;
         }

         sprsqaa sprsqaa;
         if (this.spr_u203B_) {
            sprsqaa = this;
            this.spr_u00AE_ |= 512;
            this.spr_u00AE_ &= -17;
         } else {
            sprsqaa = this;
            this.spr_u00AE_ &= -513;
         }

         sprsqaa.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public short spr_u2550__u3181_/* $VF was: spr═ㆁ */() {
      return (short)(this.spr_u203C_ ? -1 : this.spr_u2031_);
   }

   public sprsqaa(int i) {
      this();
   }

   public void spr_u2546__u322E__u20DE_/* $VF was: spr╆㈮⃞ */(int i) {
      if (this.spr_u2026_ != i) {
         this.spr_u2026_ = (short)i;
         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public sprsqaa(String s) {
      this();
      this.spr_u2021_ = s;
   }

   public boolean spr_u2517__u25A2_/* $VF was: spr┗▢ */() {
      if ((this.spr_u00AC_ & 65535 & 4) == 0) {
         sprsqaa sprsqaa;
         if ((this.spr_u201C_ & 4) != 0) {
            this.spr_u2020_ = (this.spr_u00AE_ & 65535 & 4) != 0;
            sprsqaa = this;
         } else {
            this.spr_u2020_ = (this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u2020_ & 65535 & 4) != 0;
            sprsqaa = this;
         }

         if (sprsqaa.spr_u25A9__u2595_/* $VF was: spr▩▕ */() == sprrhba.spr_u203C_) {
            this.spr_u00AC_ = 0;
            return this.spr_u2020_;
         }

         this.spr_u00AC_ |= 4;
      }

      return this.spr_u2020_;
   }

   public short spr_u258D__u2513_/* $VF was: spr▍┓ */() {
      return this.spr_u2023_ == -101 ? this.spr_u2581__u3181_/* $VF was: spr▁ㆁ */().spr_u2031_.spr_u00AE_ : this.spr_u2023_;
   }
}
