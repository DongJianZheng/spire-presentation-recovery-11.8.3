package com.spire.presentation.packages;

import java.util.Iterator;

public class sprcsia {
   private int spr_uFEFF__u2014_;
   private sprezha spr_u00AC_;
   private boolean spr_uFE3B_;
   private int spr_u203B_;
   private boolean spr_u00A7_;
   private sprcmha spr_u2046_;
   private sprgtja spr_u2122_ = new sprgtja();
   private boolean spr_u2021_;
   private sprttia spr_u2022_;
   private int spr_u00AE_;
   private sprezha spr_u00A9_;
   private Object spr_u2019_;
   private boolean spr_u00B6_;
   private int spr_u201C_;
   private sprtyo<String, spriiia> spr_u2018_;
   private boolean spr_u2020_;
   private sprspga spr_u2026_;
   private sprvgha spr_u203C_;
   private sprhtia spr_u201D_;
   private int spr_u2031_;

   public void spr_u2590__u2242__uFEFF__u2014_/* $VF was: spr▐≂﻿— */(sprcmha sprcmha) {
      this.spr_u2046_ = sprcmha;
   }

   public sprezha spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u00AC_;
   }

   public boolean spr_u2534__u224C__uFEFF__u2014_/* $VF was: spr┴≌﻿— */(spriwia spriwia, sprwxia sprwxia) {
      if (this.spr_u2022_ == null) {
         return true;
      }

      int i = 0;

      while (true) {
         spryqia spryqia = null;

         try {
            spryqia = this.spr_u2022_.spr_u2544__u2326__uFEFF__u2014_/* $VF was: spr╄⌦﻿— */(this, sprwxia, i);
         } catch (RuntimeException runtimeexception) {
            return false;
         }

         if (spryqia == null) {
            return true;
         }

         try {
            spriwia.spr_u252F__u224B__uFEFF__u2014_/* $VF was: spr┯≋﻿— */(spryqia);
            return true;
         } catch (sprtria sprtria) {
            i++;
         }
      }
   }

   public static void spr_u2583__u224C__uFEFF__u2014_/* $VF was: spr▃≌﻿— */(byte[] abyte, long i, int j) {
      abyte[j] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) & spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(255, 9), 10), 10
      );
      abyte[j + 1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
            spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) & spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(65280, 9), 10) >> 8, 10
         ),
         10
      );
      abyte[j + 2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
            spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) & spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(16711680, 9), 10) >> 16, 10
         ),
         10
      );
      abyte[j + 3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
            spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) & spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(4278190080L, 10), 10) >> 24, 10
         ),
         10
      );
   }

   public sprcmha spr_u2541__u2339_/* $VF was: spr╁⌹ */() {
      return this.spr_u2046_;
   }

   public String spr_u2326__u224C__uFEFF__u2014_/* $VF was: spr⌦≌﻿— */() {
      return this.spr_u2026_.spr_u222C__u2533_/* $VF was: spr∬┳ */();
   }

   public boolean spr_u2120__u224B__uFEFF__u2014_/* $VF was: spr℠≋﻿— */() {
      return this.spr_u215D__u224B__uFEFF__u2014_/* $VF was: spr⅝≋﻿— */();
   }

   public sprhtia spr_u250E__u2122_/* $VF was: spr┎™ */() {
      synchronized (this.spr_u2019_) {
         if (this.spr_u201D_ != null) {
            return this.spr_u201D_;
         }

         String s = this.spr_u2026_.spr_u250E__u215D_/* $VF was: spr┎⅝ */();
         if (this.spr_u2026_.spr_u00AC__u2023__uFEFF__u2014_/* $VF was: spr¬‣﻿— */() == 4 || this.spr_u2026_.spr_u00AC__u2023__uFEFF__u2014_/* $VF was: spr¬‣﻿— */() == 3) {
            if (this.spr_u2026_.spr_u00AC__u2023__uFEFF__u2014_/* $VF was: spr¬‣﻿— */() == 4) {
               s = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 1, s.length() - 2);
            }

            this.spr_u201D_ = new sprhtia();
            sprhtia sprhtia = this.spr_u201D_;
            sprdyia[] asprdyia = new sprdyia[1];
            boolean flag = true;
            asprdyia[0] = sprdyia.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
            sprhtia.spr_u2521__u2328__uFEFF__u2014_/* $VF was: spr┡⌨﻿— */(asprdyia);
            return this.spr_u201D_;
         }

         try {
            this.spr_u201D_ = spryvia.spr_u2522__u2327__uFEFF__u2014_/* $VF was: spr┢⌧﻿— */(s);
         } catch (RuntimeException runtimeexception) {
            return null;
         }
      }

      return this.spr_u201D_;
   }

   public boolean spr_u258D__u224C__uFEFF__u2014_/* $VF was: spr▍≌﻿— */() {
      return this.spr_u00B6_;
   }

      public void spr_u06E9__u224C__uFEFF__u2014_(com.spire.presentation.packages.sprezha arg0, com.spire.presentation.packages.sprezha arg1) {
      ((com.spire.presentation.packages.sprcsia)(this)).spr_u00AC_ = arg1;
      ((com.spire.presentation.packages.sprcsia)(this)).spr_u00A9_ = arg0;
      return;
   }


   public void spr_u2159__u224B__uFEFF__u2014_/* $VF was: spr⅙≋﻿— */(int i) {
      if (i >= sprunha.spr_u2031_ && i <= Integer.MAX_VALUE) {
         synchronized (this) {
            this.spr_u2031_ = i;
            if (this.spr_u203C_ != null) {
               this.spr_u203C_.spr_u2500__u21C6__uFEFF__u2014_/* $VF was: spr─⇆﻿— */(this.spr_u2031_, this.spr_u2031_);
            }
         }
      } else {
         throw new sprawja();
      }
   }

   public void spr_u25CD__u224C__uFEFF__u2014_/* $VF was: spr◍≌﻿— */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public void spr_u2526__u224C__uFEFF__u2014_/* $VF was: spr┦≌﻿— */(spriwia spriwia) {
      if (this.spr_u2020_) {
         byte[] abyte1 = new byte[12];
         boolean flag = true;
         byte[] abyte = abyte1;
         spr_u2583__u224C__uFEFF__u2014_/* $VF was: spr▃≌﻿— */(abyte1, spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2020_ ? 1 : 0, 9), 0);
         spr_u2583__u224C__uFEFF__u2014_/* $VF was: spr▃≌﻿— */(abyte, spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u00AE_, 9), 4);
         spr_u2583__u224C__uFEFF__u2014_/* $VF was: spr▃≌﻿— */(abyte, spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u201C_, 9), 8);
         spriwia.spr_u2528__u224C__uFEFF__u2014_/* $VF was: spr┨≌﻿— */(sproxia.spr_u224C_, abyte, null);
      }
   }

   public sprspga spr_u233E__u2534_/* $VF was: spr⌾┴ */() {
      return this.spr_u2026_;
   }

   public sprgtja spr_u2533__u201C_/* $VF was: spr┳“ */() {
      return this.spr_u2122_.spr_u3181__u233E__uFEFF__u2014_/* $VF was: sprㆁ⌾﻿— */();
   }

   public void spr_u2544__u224C__uFEFF__u2014_/* $VF was: spr╄≌﻿— */(int i) {
      throw spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */();
   }

   public void spr_u2020__u2247__uFEFF__u2014_/* $VF was: spr†≇﻿— */(boolean i) {
      this.spr_u233A__u224C__uFEFF__u2014_/* $VF was: spr⌺≌﻿— */((boolean)i);
   }

   public int spr_u2156__u224B__uFEFF__u2014_/* $VF was: spr⅖≋﻿— */() {
      return this.spr_u2031_;
   }

   public int spr_u2247__u224B__uFEFF__u2014_/* $VF was: spr≇≋﻿— */() {
      throw spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */();
   }

   public int spr_u2159__u224C__uFEFF__u2014_/* $VF was: spr⅙≌﻿— */() {
      throw spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */();
   }

   public boolean spr_u222D__u224C__uFEFF__u2014_/* $VF was: spr∭≌﻿— */() {
      return this.spr_u00A7_;
   }

   public sprttia spr_u2524__u224C__uFEFF__u2014_/* $VF was: spr┤≌﻿— */() {
      return this.spr_u2022_;
   }

   public void spr_u251B__u224C__uFEFF__u2014_/* $VF was: spr┛≌﻿— */(boolean i) {
      this.spr_u2021_ = (boolean)i;
   }

   public boolean spr_u215D__u224B__uFEFF__u2014_/* $VF was: spr⅝≋﻿— */() {
      if (this.spr_uFE3B_) {
         if (this.spr_u2046_ != null) {
         }

         return true;
      } else {
         return false;
      }
   }

   public void spr_u00B6__u224B__uFEFF__u2014_/* $VF was: spr¶≋﻿— */(int i) {
      throw spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */();
   }

   public boolean spr_u25D0__u224B__uFEFF__u2014_/* $VF was: spr◐≋﻿— */() {
      return this.spr_u2021_;
   }

   public static sprcqq spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */() {
      return new sprrdia();
   }

   public sprezha spr_u2501__u215C_/* $VF was: spr━⅜ */() {
      return this.spr_u00A9_;
   }

   public void spr_u3004__u224B__uFEFF__u2014_/* $VF was: spr〄≋﻿— */(sprttia sprttia) {
      this.spr_u2022_ = sprttia;
   }

   public void spr_u2023__u224C__uFEFF__u2014_/* $VF was: spr‣≌﻿— */(int i) {
      if (i <= 0) {
         throw new sprawja();
      }

      this.spr_u203B_ = i;
   }

   public void spr_u233A__u224C__uFEFF__u2014_/* $VF was: spr⌺≌﻿— */(boolean i) {
      this.spr_uFE3B_ = (boolean)i;
   }

   public sprcsia(sprspga sprspga, int i, int j) {
      this.spr_uFE3B_ = true;
      this.spr_u2019_ = new Object();
      this.spr_u2022_ = null;
      this.spr_u2026_ = sprspga;
      this.spr_u203B_ = i;
      this.spr_u2031_ = j;
      this.spr_uFEFF__u2014_ = 0;
      sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */().spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2122_);
   }

   public spryqda spr_u2515__u224C__uFEFF__u2014_/* $VF was: spr┕≌﻿— */(sprsria sprsria, String s) {
      sprcfia sprcfia;
      synchronized (this) {
         boolean flag = false;
         boolean[] aboolean1 = new boolean[1];
         boolean flag1 = true;
         aboolean1[0] = flag;
         boolean[] aboolean = aboolean1;
         sprcfia = this.spr_u21AE__u224C__uFEFF__u2014_/* $VF was: spr↮≌﻿— */(s).spr_u250E__u224B__uFEFF__u2014_/* $VF was: spr┎≋﻿— */(sprsria, aboolean);
         if (flag = aboolean[0]) {
            this.spr_uFEFF__u2014_++;
            if (this.spr_u203C_ == null) {
               this.spr_u203C_ = new sprvgha(new spriqia(this), null, this.spr_u2031_, this.spr_u2031_);
            }
         }
      }

      return sprcfia.spr_u2527__u224B__uFEFF__u2014_/* $VF was: spr┧≋﻿— */(sprsria);
   }

   public int spr_u00A7__u2247__uFEFF__u2014_/* $VF was: spr§≇﻿— */() {
      return this.spr_uFEFF__u2014_;
   }

   public void spr_u2595__u224B__uFEFF__u2014_/* $VF was: spr▕≋﻿— */(boolean i, int j, int k) {
      if (i) {
         if (j <= 0) {
            throw new sprawja(
               sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 5. \n<\"&.\u0004\"=."), sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("AU\u007fT,Bi\u0000kRiAxE~\u0000xHmN,\u0010")
            );
         }

         if (k <= 0) {
            throw new sprawja(
               sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 5. \n<\"&.\u0019%$.\"=1'"), sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("AU\u007fT,Bi\u0000kRiAxE~\u0000xHmN,\u0010")
            );
         }
      }

      this.spr_u2020_ = (boolean)i;
      this.spr_u00AE_ = j;
      this.spr_u201C_ = k;
   }

   public boolean spr_u2519__u224C__uFEFF__u2014_/* $VF was: spr┙≌﻿— */(sprgtja[] asprgtja) {
      sprgtja.spr_u2042_.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(asprgtja[0]);
      sprfoha sprfoha = new sprfoha();
      sprvrx sprvrxx = null;
      sprvrx sprvrxx__local311_14 = null;
      synchronized (this) {
         if (this.spr_u2018_ == null || this.spr_u2018_.size() == 0) {
            sprgtja.spr_u2042_.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2122_);
            return true;
         }

         sprfoha.spr_u252F__u21C7__uFEFF__u2014_/* $VF was: spr┯⇇﻿— */(spresca.spr_u224B__u2157_/* $VF was: spr≋⅗ */(this.spr_u2031_, 9)).spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(sprfoha);
         sprvrxx__local311_14 = new sprvrx<>(this.spr_u2018_.spr_u2551__u00AC_/* $VF was: spr║¬ */());
      }

      Iterator iterator;
      Iterator iterator2 = iterator = sprvrxx__local311_14.iterator();

      while (iterator2.hasNext()) {
         spriiia spriiiax;
         if (!(spriiiax = (spriiia)iterator.next()).spr_u251A__u2243__uFEFF__u2014_/* $VF was: spr┚≃﻿— */(sprfoha.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), asprgtja)) {
            iterator2 = iterator;
         } else {
            if (sprvrxx__local311_14 == null) {
               sprvrxx__local311_14 = new sprvrx();
            }

            sprvrxx__local311_14.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spriiiax);
            iterator2 = iterator;
         }
      }

      synchronized (this) {
         asprgtja[0].spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u2122_);
         if (sprvrxx__local311_14 != null) {
            Iterator iterator1;
            iterator2 = iterator1 = sprvrxx__local311_14.iterator();

            while (iterator2.hasNext()) {
               spriiia spriiia = (spriiia)iterator1.next();
               iterator2 = iterator1;
               this.spr_u2593__u224C__uFEFF__u2014_/* $VF was: spr▓≌﻿— */(spriiia);
            }
         }

         if (this.spr_u2018_ != null && this.spr_u2018_.size() == 0) {
            this.spr_u2018_ = null;
         }

         if (this.spr_u2018_ == null) {
            if (this.spr_u203C_ != null) {
               this.spr_u203C_.dispose();
               this.spr_u203C_ = null;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public int spr_u25A5__u224C__uFEFF__u2014_/* $VF was: spr▥≌﻿— */() {
      return this.spr_u203B_;
   }

   public void spr_u222C__u224C__uFEFF__u2014_/* $VF was: spr∬≌﻿— */(boolean i) {
      this.spr_u00A7_ = (boolean)i;
   }

   public static void spr_u2589__u224C__uFEFF__u2014_(com.spire.presentation.packages.sprcsia arg0, java.lang.Object arg1) {
      arg0.spr_u232E__u224C__uFEFF__u2014_((java.lang.Object)(arg1));
      return;
   }

   public static int spr_u2122__u224B__uFEFF__u2014_(com.spire.presentation.packages.sprcsia arg0) {
      int recoveredValue0 = arg0.spr_uFEFF__u2014_;
      int recoveredValue1 = (recoveredValue0 - 1);
      arg0.spr_uFEFF__u2014_ = recoveredValue1;
      return (int)(recoveredValue0);
   }

   private void spr_u232E__u224C__uFEFF__u2014_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprgtja recoveredValue1 = new com.spire.presentation.packages.sprgtja();
      com.spire.presentation.packages.sprgtja recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgtja[] recoveredValue3 = new com.spire.presentation.packages.sprgtja[1];
      ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue2;
      com.spire.presentation.packages.sprgtja[] recoveredValue4 = recoveredValue3;
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2519__u224C__uFEFF__u2014_((com.spire.presentation.packages.sprgtja[])(recoveredValue4));
      com.spire.presentation.packages.sprgtja recoveredValue6 = recoveredValue4[0];
      ((com.spire.presentation.packages.sprgtja)(recoveredValue6)).spr_u2328__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue2));
      return;
   }

   private void spr_u2593__u224C__uFEFF__u2014_(com.spire.presentation.packages.spriiia arg0) {
      com.spire.presentation.packages.sprtyo recoveredValue0 = this.spr_u2018_;
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.spreica recoveredValue2 = new com.spire.presentation.packages.spreica();
         throw recoveredValue2;
      } else {
         com.spire.presentation.packages.sprtyo recoveredValue3 = this.spr_u2018_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprtyo)(recoveredValue3)).size();
         if (recoveredValue4 != 0) {
            com.spire.presentation.packages.sprtyo recoveredValue5 = this.spr_u2018_;
            java.lang.String recoveredValue6 = ((com.spire.presentation.packages.spriiia)(arg0)).spr_u232D__uFEFF__u2014_();
            boolean recoveredValue7 = ((com.spire.presentation.packages.sprtyo)(recoveredValue5)).spr_u250F__u00A9_((java.lang.Object)(recoveredValue6));
            return;
         } else {
            com.spire.presentation.packages.spreica recoveredValue9 = new com.spire.presentation.packages.spreica();
            throw recoveredValue9;
         }
      }
   }

   private com.spire.presentation.packages.spriiia spr_u21AE__u224C__uFEFF__u2014_(java.lang.String arg0) {
      if (arg0 != null) {
         java.lang.Object recoveredValue0 = null;
         com.spire.presentation.packages.spriiia[] recoveredValue1 = new com.spire.presentation.packages.spriiia[1];
         ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue0;
         com.spire.presentation.packages.spriiia[] recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprtyo recoveredValue3 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
         if (recoveredValue3 == null) {
            int recoveredValue4 = 0;
            com.spire.presentation.packages.spriiia recoveredValue5 = recoveredValue2[0];
            com.spire.presentation.packages.spriiia recoveredValue6 = recoveredValue5;
            if (!(recoveredValue4 == 0)) {
               return (com.spire.presentation.packages.spriiia)(recoveredValue6);
            }
            com.spire.presentation.packages.spriiia recoveredValue8 = new com.spire.presentation.packages.spriiia((com.spire.presentation.packages.sprcsia)(this), (java.lang.String)(arg0));
            com.spire.presentation.packages.spriiia recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprlyq recoveredValue10 = ((com.spire.presentation.packages.spriiia)(recoveredValue9)).spr_u2018_;
            com.spire.presentation.packages.sprrria recoveredValue12 = new com.spire.presentation.packages.sprrria((com.spire.presentation.packages.sprcsia)(this));
            ((com.spire.presentation.packages.sprlyq)(recoveredValue10)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue12));
            com.spire.presentation.packages.sprtyo recoveredValue13 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
            if (recoveredValue13 != null) {
               com.spire.presentation.packages.sprtyo recoveredValue14 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprtyo)(recoveredValue14)).spr_u2545__u00AC_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue9));
               return (com.spire.presentation.packages.spriiia)(recoveredValue9);
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue16 = new com.spire.presentation.packages.sprtyo();
               ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_ = recoveredValue16;
               com.spire.presentation.packages.sprtyo recoveredValue17 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprtyo)(recoveredValue17)).spr_u2545__u00AC_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue9));
               return (com.spire.presentation.packages.spriiia)(recoveredValue9);
            }
         } else {
            com.spire.presentation.packages.sprtyo recoveredValue18 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
            boolean recoveredValue19 = ((com.spire.presentation.packages.sprtyo)(recoveredValue18)).spr_u257B__u00AC_((java.lang.Object)(arg0), (java.lang.Object[])(recoveredValue2));
            if ((recoveredValue19 ? 1 : 0) == 0) {
               int recoveredValue20 = 0;
               com.spire.presentation.packages.spriiia recoveredValue21 = recoveredValue2[0];
               com.spire.presentation.packages.spriiia recoveredValue22 = recoveredValue21;
               if (!(recoveredValue20 == 0)) {
                  return (com.spire.presentation.packages.spriiia)(recoveredValue22);
               }
               com.spire.presentation.packages.spriiia recoveredValue24 = new com.spire.presentation.packages.spriiia((com.spire.presentation.packages.sprcsia)(this), (java.lang.String)(arg0));
               com.spire.presentation.packages.spriiia recoveredValue25 = recoveredValue24;
               com.spire.presentation.packages.sprlyq recoveredValue26 = ((com.spire.presentation.packages.spriiia)(recoveredValue25)).spr_u2018_;
               com.spire.presentation.packages.sprrria recoveredValue28 = new com.spire.presentation.packages.sprrria((com.spire.presentation.packages.sprcsia)(this));
               ((com.spire.presentation.packages.sprlyq)(recoveredValue26)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue28));
               com.spire.presentation.packages.sprtyo recoveredValue29 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
               if (recoveredValue29 != null) {
                  com.spire.presentation.packages.sprtyo recoveredValue30 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue30)).spr_u2545__u00AC_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue25));
                  return (com.spire.presentation.packages.spriiia)(recoveredValue25);
               } else {
                  com.spire.presentation.packages.sprtyo recoveredValue32 = new com.spire.presentation.packages.sprtyo();
                  ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_ = recoveredValue32;
                  com.spire.presentation.packages.sprtyo recoveredValue33 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue33)).spr_u2545__u00AC_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue25));
                  return (com.spire.presentation.packages.spriiia)(recoveredValue25);
               }
            } else {
               int recoveredValue34 = 1;
               com.spire.presentation.packages.spriiia recoveredValue35 = recoveredValue2[0];
               com.spire.presentation.packages.spriiia recoveredValue36 = recoveredValue35;
               if (!(recoveredValue34 == 0)) {
                  return (com.spire.presentation.packages.spriiia)(recoveredValue36);
               }
               com.spire.presentation.packages.spriiia recoveredValue38 = new com.spire.presentation.packages.spriiia((com.spire.presentation.packages.sprcsia)(this), (java.lang.String)(arg0));
               com.spire.presentation.packages.spriiia recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprlyq recoveredValue40 = ((com.spire.presentation.packages.spriiia)(recoveredValue39)).spr_u2018_;
               com.spire.presentation.packages.sprrria recoveredValue42 = new com.spire.presentation.packages.sprrria((com.spire.presentation.packages.sprcsia)(this));
               ((com.spire.presentation.packages.sprlyq)(recoveredValue40)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue42));
               com.spire.presentation.packages.sprtyo recoveredValue43 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
               if (recoveredValue43 != null) {
                  com.spire.presentation.packages.sprtyo recoveredValue44 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue44)).spr_u2545__u00AC_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue39));
                  return (com.spire.presentation.packages.spriiia)(recoveredValue39);
               } else {
                  com.spire.presentation.packages.sprtyo recoveredValue46 = new com.spire.presentation.packages.sprtyo();
                  ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_ = recoveredValue46;
                  com.spire.presentation.packages.sprtyo recoveredValue47 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue47)).spr_u2545__u00AC_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue39));
                  return (com.spire.presentation.packages.spriiia)(recoveredValue39);
               }
            }
         }
      } else {
         java.lang.String recoveredValue48 = "";
         java.lang.String recoveredValue49 = recoveredValue48;
         java.lang.Object recoveredValue50 = null;
         com.spire.presentation.packages.spriiia[] recoveredValue51 = new com.spire.presentation.packages.spriiia[1];
         ((java.lang.Object[])(recoveredValue51))[0] = recoveredValue50;
         com.spire.presentation.packages.spriiia[] recoveredValue52 = recoveredValue51;
         com.spire.presentation.packages.sprtyo recoveredValue53 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
         if (recoveredValue53 == null) {
            int recoveredValue54 = 0;
            com.spire.presentation.packages.spriiia recoveredValue55 = recoveredValue52[0];
            com.spire.presentation.packages.spriiia recoveredValue56 = recoveredValue55;
            if (!(recoveredValue54 == 0)) {
               return (com.spire.presentation.packages.spriiia)(recoveredValue56);
            }
            com.spire.presentation.packages.spriiia recoveredValue58 = new com.spire.presentation.packages.spriiia((com.spire.presentation.packages.sprcsia)(this), (java.lang.String)(recoveredValue49));
            com.spire.presentation.packages.spriiia recoveredValue59 = recoveredValue58;
            com.spire.presentation.packages.sprlyq recoveredValue60 = ((com.spire.presentation.packages.spriiia)(recoveredValue59)).spr_u2018_;
            com.spire.presentation.packages.sprrria recoveredValue62 = new com.spire.presentation.packages.sprrria((com.spire.presentation.packages.sprcsia)(this));
            ((com.spire.presentation.packages.sprlyq)(recoveredValue60)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue62));
            com.spire.presentation.packages.sprtyo recoveredValue63 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
            if (recoveredValue63 != null) {
               com.spire.presentation.packages.sprtyo recoveredValue64 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprtyo)(recoveredValue64)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue59));
               return (com.spire.presentation.packages.spriiia)(recoveredValue59);
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue66 = new com.spire.presentation.packages.sprtyo();
               ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_ = recoveredValue66;
               com.spire.presentation.packages.sprtyo recoveredValue67 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sprtyo)(recoveredValue67)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue59));
               return (com.spire.presentation.packages.spriiia)(recoveredValue59);
            }
         } else {
            com.spire.presentation.packages.sprtyo recoveredValue68 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
            boolean recoveredValue69 = ((com.spire.presentation.packages.sprtyo)(recoveredValue68)).spr_u257B__u00AC_((java.lang.Object)(recoveredValue49), (java.lang.Object[])(recoveredValue52));
            if ((recoveredValue69 ? 1 : 0) == 0) {
               int recoveredValue70 = 0;
               com.spire.presentation.packages.spriiia recoveredValue71 = recoveredValue52[0];
               com.spire.presentation.packages.spriiia recoveredValue72 = recoveredValue71;
               if (!(recoveredValue70 == 0)) {
                  return (com.spire.presentation.packages.spriiia)(recoveredValue72);
               }
               com.spire.presentation.packages.spriiia recoveredValue74 = new com.spire.presentation.packages.spriiia((com.spire.presentation.packages.sprcsia)(this), (java.lang.String)(recoveredValue49));
               com.spire.presentation.packages.spriiia recoveredValue75 = recoveredValue74;
               com.spire.presentation.packages.sprlyq recoveredValue76 = ((com.spire.presentation.packages.spriiia)(recoveredValue75)).spr_u2018_;
               com.spire.presentation.packages.sprrria recoveredValue78 = new com.spire.presentation.packages.sprrria((com.spire.presentation.packages.sprcsia)(this));
               ((com.spire.presentation.packages.sprlyq)(recoveredValue76)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue78));
               com.spire.presentation.packages.sprtyo recoveredValue79 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
               if (recoveredValue79 != null) {
                  com.spire.presentation.packages.sprtyo recoveredValue80 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue80)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue75));
                  return (com.spire.presentation.packages.spriiia)(recoveredValue75);
               } else {
                  com.spire.presentation.packages.sprtyo recoveredValue82 = new com.spire.presentation.packages.sprtyo();
                  ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_ = recoveredValue82;
                  com.spire.presentation.packages.sprtyo recoveredValue83 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue83)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue75));
                  return (com.spire.presentation.packages.spriiia)(recoveredValue75);
               }
            } else {
               int recoveredValue84 = 1;
               com.spire.presentation.packages.spriiia recoveredValue85 = recoveredValue52[0];
               com.spire.presentation.packages.spriiia recoveredValue86 = recoveredValue85;
               if (!(recoveredValue84 == 0)) {
                  return (com.spire.presentation.packages.spriiia)(recoveredValue86);
               }
               com.spire.presentation.packages.spriiia recoveredValue88 = new com.spire.presentation.packages.spriiia((com.spire.presentation.packages.sprcsia)(this), (java.lang.String)(recoveredValue49));
               com.spire.presentation.packages.spriiia recoveredValue89 = recoveredValue88;
               com.spire.presentation.packages.sprlyq recoveredValue90 = ((com.spire.presentation.packages.spriiia)(recoveredValue89)).spr_u2018_;
               com.spire.presentation.packages.sprrria recoveredValue92 = new com.spire.presentation.packages.sprrria((com.spire.presentation.packages.sprcsia)(this));
               ((com.spire.presentation.packages.sprlyq)(recoveredValue90)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue92));
               com.spire.presentation.packages.sprtyo recoveredValue93 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
               if (recoveredValue93 != null) {
                  com.spire.presentation.packages.sprtyo recoveredValue94 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue94)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue89));
                  return (com.spire.presentation.packages.spriiia)(recoveredValue89);
               } else {
                  com.spire.presentation.packages.sprtyo recoveredValue96 = new com.spire.presentation.packages.sprtyo();
                  ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_ = recoveredValue96;
                  com.spire.presentation.packages.sprtyo recoveredValue97 = ((com.spire.presentation.packages.sprcsia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue97)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue89));
                  return (com.spire.presentation.packages.spriiia)(recoveredValue89);
               }
            }
         }
      }
   }
}
