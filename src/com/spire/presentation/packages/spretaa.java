package com.spire.presentation.packages;

public class spretaa extends spripaa {
   @Override
   public void spr_u257A__u258A_/* $VF was: spr╺▊ */(spreen spreen) throws Exception {
      byte[] abyte = this.spr_u2013__u2508_/* $VF was: spr–┈ */();
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   @Override
   public sprgmja spr_u322E__u20DE__u258A_/* $VF was: spr㈮⃞▊ */(sprphja sprphja) throws Exception {
      try {
         byte[] abyte;
         if (this.spr_u2501__u258A_/* $VF was: spr━▊ */() == sproraa.spr_u00A9_) {
            abyte = sprwxaa.spr_u2021__u258D_/* $VF was: spr‡▍ */(this.spr_u2523__u00A7_/* $VF was: spr┣§ */());
         } else {
            abyte = this.spr_u2523__u00A7_/* $VF was: spr┣§ */();
         }

         sprpdja sprpdja = new sprpdja(abyte, false);
         sprvkja sprvkja = new sprvkja(sprpdja);
         if (sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0.0F || sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == 0.0F) {
            sprphja = new sprphja(0.0F, 0.0F);
         }

         sprvkja sprvkjax = sprphja.spr_u250A__u2013_/* $VF was: spr┊– */() ? new sprvkja(sprvkja) : new sprvkja(sprvkja, sprphja.spr_u222C__u201C__uFEFF__u2014_/* $VF was: spr∬“﻿— */());
         sprvkja.dispose();
         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         return sprvkjax;
      } catch (Exception exception) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
         return null;
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8 + this.spr_u2591__u25A4_/* $VF was: spr░▤ */().spr_u21C7_/* $VF was: spr⇇ */().length + 1 + this.spr_u2523__u00A7_/* $VF was: spr┣§ */().length;
   }

   

   

   @Override
   public byte[] spr_u2013__u2508_/* $VF was: spr–┈ */() {
      return this.spr_u2501__u258A_/* $VF was: spr━▊ */() == sproraa.spr_u00A9_
         ? sprwxaa.spr_u2021__u258D_/* $VF was: spr‡▍ */(this.spr_u2523__u00A7_/* $VF was: spr┣§ */())
         : this.spr_u2523__u00A7_/* $VF was: spr┣§ */();
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2520__u25A2_/* $VF was: spr┠▢ */(spr_u2026__u258A_/* $VF was: spr…▊ */(sprujo));
      sprujo.spr_u2501__u00A9_/* $VF was: spr━© */();
      int a = 1;
      if ((this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() & 1) > 0) {
         a += 16;
         sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(16);
         this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2515__u2590_/* $VF was: spr┕▐ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() & -2);
      }

      this.spr_u2594__u2540_/* $VF was: spr▔╀ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() - 16 - a));
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2591__u25A4_/* $VF was: spr░▤ */().spr_u21C7_/* $VF was: spr⇇ */());
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-1);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2523__u00A7_/* $VF was: spr┣§ */());
   }

   

   


   public spretaa(com.spire.presentation.packages.sprpdja arg0, com.spire.presentation.packages.sproraa arg1) throws java.lang.Exception {
      this((com.spire.presentation.packages.sprpdja)(arg0), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sproraa)(arg1));
      return;
   }

   public spretaa(com.spire.presentation.packages.sprpdja arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sproraa recoveredValue0 = com.spire.presentation.packages.sproraa.spr_u203C_;
      this((com.spire.presentation.packages.sprpdja)(arg0), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sproraa)(recoveredValue0));
      return;
   }

   public spretaa() {
      super();
      return;
   }

   public spretaa(com.spire.presentation.packages.sprvkja arg0) throws java.lang.Exception {
      super();
      com.spire.presentation.packages.sprclja recoveredValue0 = ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2518__u2517_();
      com.spire.presentation.packages.sprclja recoveredValue1 = com.spire.presentation.packages.sprclja.spr_u06E9__u233A__uFEFF__u2014_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprclja)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprxky recoveredValue3 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
         com.spire.presentation.packages.sprcyaa recoveredValue4 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
         int recoveredValue5 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue4)).spr_u2540_();
         com.spire.presentation.packages.sproraa recoveredValue6 = com.spire.presentation.packages.sproraa.spr_u2026_;
         int recoveredValue7 = ((com.spire.presentation.packages.sproraa)(recoveredValue6)).spr_u2540_();
         int recoveredValue8 = (recoveredValue5 + recoveredValue7);
         ((com.spire.presentation.packages.sprxky)(recoveredValue3)).spr_u2585__u06E9_((int)(recoveredValue8));
         com.spire.presentation.packages.sprxky recoveredValue9 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
         com.spire.presentation.packages.sprhqaa recoveredValue10 = com.spire.presentation.packages.sprhqaa.spr_u2019_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue10)).spr_u2540_();
         ((com.spire.presentation.packages.sprxky)(recoveredValue9)).spr_u2515__u2590_((int)(recoveredValue11));
         com.spire.presentation.packages.sprclja recoveredValue12 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
         com.spire.presentation.packages.sprclja recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprpdja recoveredValue15 = new com.spire.presentation.packages.sprpdja();
         com.spire.presentation.packages.sprpdja recoveredValue16 = recoveredValue15;
         ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue16), (com.spire.presentation.packages.sprclja)(recoveredValue13));
         ((com.spire.presentation.packages.sprpdja)(recoveredValue16)).spr_u222C__uFEFF__u2014_();
         byte[] recoveredValue17 = ((com.spire.presentation.packages.sprpdja)(recoveredValue16)).spr_u2584__u222B_();
         ((com.spire.presentation.packages.spretaa)(this)).spr_u2594__u2540_((byte[])(recoveredValue17));
         byte[] recoveredValue18 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2523__u00A7_();
         ((com.spire.presentation.packages.spretaa)(this)).spr_u25D0__u2589_((byte[])(recoveredValue18));
         com.spire.presentation.packages.sprxky recoveredValue19 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
         com.spire.presentation.packages.sprlzia recoveredValue20 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2591__u25A4_();
         byte[] recoveredValue21 = ((com.spire.presentation.packages.sprlzia)(recoveredValue20)).spr_u21C7_();
         int recoveredValue22 = recoveredValue21.length;
         int recoveredValue23 = (recoveredValue22 + 1);
         ((com.spire.presentation.packages.sprxky)(recoveredValue19)).spr_u215B__u2505_((int)(recoveredValue23));
         return;
      } else {
         com.spire.presentation.packages.sprxky recoveredValue24 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
         com.spire.presentation.packages.sprcyaa recoveredValue25 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
         int recoveredValue26 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue25)).spr_u2540_();
         com.spire.presentation.packages.sproraa recoveredValue27 = com.spire.presentation.packages.sproraa.spr_u201C_;
         int recoveredValue28 = ((com.spire.presentation.packages.sproraa)(recoveredValue27)).spr_u2540_();
         int recoveredValue29 = (recoveredValue26 + recoveredValue28);
         ((com.spire.presentation.packages.sprxky)(recoveredValue24)).spr_u2585__u06E9_((int)(recoveredValue29));
         com.spire.presentation.packages.sprxky recoveredValue30 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
         com.spire.presentation.packages.sprhqaa recoveredValue31 = com.spire.presentation.packages.sprhqaa.spr_u2020_;
         int recoveredValue32 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue31)).spr_u2540_();
         ((com.spire.presentation.packages.sprxky)(recoveredValue30)).spr_u2515__u2590_((int)(recoveredValue32));
         com.spire.presentation.packages.sprclja recoveredValue33 = com.spire.presentation.packages.sprclja.spr_u06E9__u233A__uFEFF__u2014_();
         com.spire.presentation.packages.sprclja recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprpdja recoveredValue36 = new com.spire.presentation.packages.sprpdja();
         com.spire.presentation.packages.sprpdja recoveredValue37 = recoveredValue36;
         ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue37), (com.spire.presentation.packages.sprclja)(recoveredValue34));
         ((com.spire.presentation.packages.sprpdja)(recoveredValue37)).spr_u222C__uFEFF__u2014_();
         byte[] recoveredValue38 = ((com.spire.presentation.packages.sprpdja)(recoveredValue37)).spr_u2584__u222B_();
         ((com.spire.presentation.packages.spretaa)(this)).spr_u2594__u2540_((byte[])(recoveredValue38));
         byte[] recoveredValue39 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2523__u00A7_();
         ((com.spire.presentation.packages.spretaa)(this)).spr_u25D0__u2589_((byte[])(recoveredValue39));
         com.spire.presentation.packages.sprxky recoveredValue40 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
         com.spire.presentation.packages.sprlzia recoveredValue41 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2591__u25A4_();
         byte[] recoveredValue42 = ((com.spire.presentation.packages.sprlzia)(recoveredValue41)).spr_u21C7_();
         int recoveredValue43 = recoveredValue42.length;
         int recoveredValue44 = (recoveredValue43 + 1);
         ((com.spire.presentation.packages.sprxky)(recoveredValue40)).spr_u215B__u2505_((int)(recoveredValue44));
         return;
      }
   }

   private spretaa(com.spire.presentation.packages.sprpdja arg0, boolean arg1, com.spire.presentation.packages.sproraa arg2) throws java.lang.Exception {
      super();
      com.spire.presentation.packages.spruoaa recoveredValue1 = new com.spire.presentation.packages.spruoaa((com.spire.presentation.packages.spreen)(arg0));
      com.spire.presentation.packages.spruoaa recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 1;
      boolean recoveredValue4 = ((com.spire.presentation.packages.spruoaa)(recoveredValue2)).spr_u2449__u25A5_();
      int recoveredValue151;
      joinrecoveredValue5: {
if ((recoveredValue4 ? 1 : 0) == 0) {
         recoveredValue151 = (int)(recoveredValue3);
         break joinrecoveredValue5;
      } else {
         int recoveredValue7 = ((com.spire.presentation.packages.spruoaa)(recoveredValue2)).spr_u2440__u00AC_();
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = com.spire.presentation.packages.spruoaa.spr_u2030_;
         if (recoveredValue7 == recoveredValue9) {
            int recoveredValue10 = com.spire.presentation.packages.spruoaa.spr_u2030_;
            joinrecoveredValue11: {
      if (recoveredValue8 != recoveredValue10) {
               int recoveredValue12 = com.spire.presentation.packages.spruoaa.spr_u2013_;
               joinrecoveredValue13: {
         if (recoveredValue8 == recoveredValue12) {
                  com.spire.presentation.packages.sprxky recoveredValue14 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                  com.spire.presentation.packages.sprcyaa recoveredValue15 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
                  int recoveredValue16 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue15)).spr_u2540_();
                  com.spire.presentation.packages.sproraa recoveredValue17 = com.spire.presentation.packages.sproraa.spr_u2026_;
                  int recoveredValue18 = ((com.spire.presentation.packages.sproraa)(recoveredValue17)).spr_u2540_();
                  int recoveredValue19 = (recoveredValue16 + recoveredValue18);
                  ((com.spire.presentation.packages.sprxky)(recoveredValue14)).spr_u2585__u06E9_((int)(recoveredValue19));
                  com.spire.presentation.packages.sprxky recoveredValue20 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                  com.spire.presentation.packages.sprhqaa recoveredValue21 = com.spire.presentation.packages.sprhqaa.spr_u2019_;
                  int recoveredValue22 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue21)).spr_u2540_();
                  ((com.spire.presentation.packages.sprxky)(recoveredValue20)).spr_u2515__u2590_((int)(recoveredValue22));
                  
                  break joinrecoveredValue13;
               } else {
                  int recoveredValue24 = com.spire.presentation.packages.spruoaa.spr_u203C_;
                  if (recoveredValue8 != recoveredValue24) {
                     
                     break joinrecoveredValue13;
                  } else {
                     com.spire.presentation.packages.sprxky recoveredValue26 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                     com.spire.presentation.packages.sprcyaa recoveredValue27 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
                     int recoveredValue28 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue27)).spr_u2540_();
                     com.spire.presentation.packages.sproraa recoveredValue29 = com.spire.presentation.packages.sproraa.spr_u2026_;
                     int recoveredValue30 = ((com.spire.presentation.packages.sproraa)(recoveredValue29)).spr_u2540_();
                     int recoveredValue31 = (recoveredValue28 + recoveredValue30);
                     ((com.spire.presentation.packages.sprxky)(recoveredValue26)).spr_u2585__u06E9_((int)(recoveredValue31));
                     com.spire.presentation.packages.sprxky recoveredValue32 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                     com.spire.presentation.packages.sprhqaa recoveredValue33 = com.spire.presentation.packages.sprhqaa.spr_u2019_;
                     int recoveredValue34 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue33)).spr_u2540_();
                     ((com.spire.presentation.packages.sprxky)(recoveredValue32)).spr_u2515__u2590_((int)(recoveredValue34));
                     
                     break joinrecoveredValue13;
                  }
               }
               }
               
               break joinrecoveredValue11;
            } else {
               com.spire.presentation.packages.sprxky recoveredValue37 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
               com.spire.presentation.packages.sprcyaa recoveredValue38 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
               int recoveredValue39 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue38)).spr_u2540_();
               com.spire.presentation.packages.sproraa recoveredValue40 = com.spire.presentation.packages.sproraa.spr_u201C_;
               int recoveredValue41 = ((com.spire.presentation.packages.sproraa)(recoveredValue40)).spr_u2540_();
               int recoveredValue42 = (recoveredValue39 + recoveredValue41);
               ((com.spire.presentation.packages.sprxky)(recoveredValue37)).spr_u2585__u06E9_((int)(recoveredValue42));
               com.spire.presentation.packages.sprxky recoveredValue43 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
               com.spire.presentation.packages.sprhqaa recoveredValue44 = com.spire.presentation.packages.sprhqaa.spr_u2020_;
               int recoveredValue45 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue44)).spr_u2540_();
               ((com.spire.presentation.packages.sprxky)(recoveredValue43)).spr_u2515__u2590_((int)(recoveredValue45));
               
               break joinrecoveredValue11;
            }
            }
            byte[] recoveredValue47 = ((com.spire.presentation.packages.sprpdja)(arg0)).spr_u2584__u222B_();
            ((com.spire.presentation.packages.spretaa)(this)).spr_u2594__u2540_((byte[])(recoveredValue47));
            byte[] recoveredValue48 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2523__u00A7_();
            ((com.spire.presentation.packages.spretaa)(this)).spr_u25D0__u2589_((byte[])(recoveredValue48));
            com.spire.presentation.packages.sprxky recoveredValue49 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
            com.spire.presentation.packages.sprlzia recoveredValue50 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2591__u25A4_();
            byte[] recoveredValue51 = ((com.spire.presentation.packages.sprlzia)(recoveredValue50)).spr_u21C7_();
            int recoveredValue52 = recoveredValue51.length;
            int recoveredValue53 = (recoveredValue52 + 1);
            ((com.spire.presentation.packages.sprxky)(recoveredValue49)).spr_u215B__u2505_((int)(recoveredValue53));
            int recoveredValue54 = 0;
            recoveredValue151 = (int)(recoveredValue54);
            break joinrecoveredValue5;
         } else {
            int recoveredValue56 = com.spire.presentation.packages.spruoaa.spr_u203C_;
            if (recoveredValue8 == recoveredValue56) {
               int recoveredValue57 = com.spire.presentation.packages.spruoaa.spr_u2030_;
               joinrecoveredValue58: {
         if (recoveredValue8 != recoveredValue57) {
                  int recoveredValue59 = com.spire.presentation.packages.spruoaa.spr_u2013_;
                  joinrecoveredValue60: {
            if (recoveredValue8 == recoveredValue59) {
                     com.spire.presentation.packages.sprxky recoveredValue61 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                     com.spire.presentation.packages.sprcyaa recoveredValue62 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
                     int recoveredValue63 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue62)).spr_u2540_();
                     com.spire.presentation.packages.sproraa recoveredValue64 = com.spire.presentation.packages.sproraa.spr_u2026_;
                     int recoveredValue65 = ((com.spire.presentation.packages.sproraa)(recoveredValue64)).spr_u2540_();
                     int recoveredValue66 = (recoveredValue63 + recoveredValue65);
                     ((com.spire.presentation.packages.sprxky)(recoveredValue61)).spr_u2585__u06E9_((int)(recoveredValue66));
                     com.spire.presentation.packages.sprxky recoveredValue67 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                     com.spire.presentation.packages.sprhqaa recoveredValue68 = com.spire.presentation.packages.sprhqaa.spr_u2019_;
                     int recoveredValue69 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue68)).spr_u2540_();
                     ((com.spire.presentation.packages.sprxky)(recoveredValue67)).spr_u2515__u2590_((int)(recoveredValue69));
                     
                     break joinrecoveredValue60;
                  } else {
                     int recoveredValue71 = com.spire.presentation.packages.spruoaa.spr_u203C_;
                     if (recoveredValue8 != recoveredValue71) {
                        
                        break joinrecoveredValue60;
                     } else {
                        com.spire.presentation.packages.sprxky recoveredValue73 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                        com.spire.presentation.packages.sprcyaa recoveredValue74 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
                        int recoveredValue75 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue74)).spr_u2540_();
                        com.spire.presentation.packages.sproraa recoveredValue76 = com.spire.presentation.packages.sproraa.spr_u2026_;
                        int recoveredValue77 = ((com.spire.presentation.packages.sproraa)(recoveredValue76)).spr_u2540_();
                        int recoveredValue78 = (recoveredValue75 + recoveredValue77);
                        ((com.spire.presentation.packages.sprxky)(recoveredValue73)).spr_u2585__u06E9_((int)(recoveredValue78));
                        com.spire.presentation.packages.sprxky recoveredValue79 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                        com.spire.presentation.packages.sprhqaa recoveredValue80 = com.spire.presentation.packages.sprhqaa.spr_u2019_;
                        int recoveredValue81 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue80)).spr_u2540_();
                        ((com.spire.presentation.packages.sprxky)(recoveredValue79)).spr_u2515__u2590_((int)(recoveredValue81));
                        
                        break joinrecoveredValue60;
                     }
                  }
                  }
                  
                  break joinrecoveredValue58;
               } else {
                  com.spire.presentation.packages.sprxky recoveredValue84 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                  com.spire.presentation.packages.sprcyaa recoveredValue85 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
                  int recoveredValue86 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue85)).spr_u2540_();
                  com.spire.presentation.packages.sproraa recoveredValue87 = com.spire.presentation.packages.sproraa.spr_u201C_;
                  int recoveredValue88 = ((com.spire.presentation.packages.sproraa)(recoveredValue87)).spr_u2540_();
                  int recoveredValue89 = (recoveredValue86 + recoveredValue88);
                  ((com.spire.presentation.packages.sprxky)(recoveredValue84)).spr_u2585__u06E9_((int)(recoveredValue89));
                  com.spire.presentation.packages.sprxky recoveredValue90 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                  com.spire.presentation.packages.sprhqaa recoveredValue91 = com.spire.presentation.packages.sprhqaa.spr_u2020_;
                  int recoveredValue92 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue91)).spr_u2540_();
                  ((com.spire.presentation.packages.sprxky)(recoveredValue90)).spr_u2515__u2590_((int)(recoveredValue92));
                  
                  break joinrecoveredValue58;
               }
               }
               byte[] recoveredValue94 = ((com.spire.presentation.packages.sprpdja)(arg0)).spr_u2584__u222B_();
               ((com.spire.presentation.packages.spretaa)(this)).spr_u2594__u2540_((byte[])(recoveredValue94));
               byte[] recoveredValue95 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2523__u00A7_();
               ((com.spire.presentation.packages.spretaa)(this)).spr_u25D0__u2589_((byte[])(recoveredValue95));
               com.spire.presentation.packages.sprxky recoveredValue96 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
               com.spire.presentation.packages.sprlzia recoveredValue97 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2591__u25A4_();
               byte[] recoveredValue98 = ((com.spire.presentation.packages.sprlzia)(recoveredValue97)).spr_u21C7_();
               int recoveredValue99 = recoveredValue98.length;
               int recoveredValue100 = (recoveredValue99 + 1);
               ((com.spire.presentation.packages.sprxky)(recoveredValue96)).spr_u215B__u2505_((int)(recoveredValue100));
               int recoveredValue101 = 0;
               recoveredValue151 = (int)(recoveredValue101);
               break joinrecoveredValue5;
            } else {
               int recoveredValue103 = com.spire.presentation.packages.spruoaa.spr_u2013_;
               if (recoveredValue8 != recoveredValue103) {
                  recoveredValue151 = (int)(recoveredValue3);
                  break joinrecoveredValue5;
               } else {
                  int recoveredValue105 = com.spire.presentation.packages.spruoaa.spr_u2030_;
                  joinrecoveredValue106: {
            if (recoveredValue8 != recoveredValue105) {
                     int recoveredValue107 = com.spire.presentation.packages.spruoaa.spr_u2013_;
                     joinrecoveredValue108: {
               if (recoveredValue8 == recoveredValue107) {
                        com.spire.presentation.packages.sprxky recoveredValue109 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                        com.spire.presentation.packages.sprcyaa recoveredValue110 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
                        int recoveredValue111 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue110)).spr_u2540_();
                        com.spire.presentation.packages.sproraa recoveredValue112 = com.spire.presentation.packages.sproraa.spr_u2026_;
                        int recoveredValue113 = ((com.spire.presentation.packages.sproraa)(recoveredValue112)).spr_u2540_();
                        int recoveredValue114 = (recoveredValue111 + recoveredValue113);
                        ((com.spire.presentation.packages.sprxky)(recoveredValue109)).spr_u2585__u06E9_((int)(recoveredValue114));
                        com.spire.presentation.packages.sprxky recoveredValue115 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                        com.spire.presentation.packages.sprhqaa recoveredValue116 = com.spire.presentation.packages.sprhqaa.spr_u2019_;
                        int recoveredValue117 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue116)).spr_u2540_();
                        ((com.spire.presentation.packages.sprxky)(recoveredValue115)).spr_u2515__u2590_((int)(recoveredValue117));
                        
                        break joinrecoveredValue108;
                     } else {
                        int recoveredValue119 = com.spire.presentation.packages.spruoaa.spr_u203C_;
                        if (recoveredValue8 != recoveredValue119) {
                           
                           break joinrecoveredValue108;
                        } else {
                           com.spire.presentation.packages.sprxky recoveredValue121 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                           com.spire.presentation.packages.sprcyaa recoveredValue122 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
                           int recoveredValue123 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue122)).spr_u2540_();
                           com.spire.presentation.packages.sproraa recoveredValue124 = com.spire.presentation.packages.sproraa.spr_u2026_;
                           int recoveredValue125 = ((com.spire.presentation.packages.sproraa)(recoveredValue124)).spr_u2540_();
                           int recoveredValue126 = (recoveredValue123 + recoveredValue125);
                           ((com.spire.presentation.packages.sprxky)(recoveredValue121)).spr_u2585__u06E9_((int)(recoveredValue126));
                           com.spire.presentation.packages.sprxky recoveredValue127 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                           com.spire.presentation.packages.sprhqaa recoveredValue128 = com.spire.presentation.packages.sprhqaa.spr_u2019_;
                           int recoveredValue129 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue128)).spr_u2540_();
                           ((com.spire.presentation.packages.sprxky)(recoveredValue127)).spr_u2515__u2590_((int)(recoveredValue129));
                           
                           break joinrecoveredValue108;
                        }
                     }
                     }
                     
                     break joinrecoveredValue106;
                  } else {
                     com.spire.presentation.packages.sprxky recoveredValue132 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                     com.spire.presentation.packages.sprcyaa recoveredValue133 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
                     int recoveredValue134 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue133)).spr_u2540_();
                     com.spire.presentation.packages.sproraa recoveredValue135 = com.spire.presentation.packages.sproraa.spr_u201C_;
                     int recoveredValue136 = ((com.spire.presentation.packages.sproraa)(recoveredValue135)).spr_u2540_();
                     int recoveredValue137 = (recoveredValue134 + recoveredValue136);
                     ((com.spire.presentation.packages.sprxky)(recoveredValue132)).spr_u2585__u06E9_((int)(recoveredValue137));
                     com.spire.presentation.packages.sprxky recoveredValue138 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                     com.spire.presentation.packages.sprhqaa recoveredValue139 = com.spire.presentation.packages.sprhqaa.spr_u2020_;
                     int recoveredValue140 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue139)).spr_u2540_();
                     ((com.spire.presentation.packages.sprxky)(recoveredValue138)).spr_u2515__u2590_((int)(recoveredValue140));
                     
                     break joinrecoveredValue106;
                  }
                  }
                  byte[] recoveredValue142 = ((com.spire.presentation.packages.sprpdja)(arg0)).spr_u2584__u222B_();
                  ((com.spire.presentation.packages.spretaa)(this)).spr_u2594__u2540_((byte[])(recoveredValue142));
                  byte[] recoveredValue143 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2523__u00A7_();
                  ((com.spire.presentation.packages.spretaa)(this)).spr_u25D0__u2589_((byte[])(recoveredValue143));
                  com.spire.presentation.packages.sprxky recoveredValue144 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
                  com.spire.presentation.packages.sprlzia recoveredValue145 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2591__u25A4_();
                  byte[] recoveredValue146 = ((com.spire.presentation.packages.sprlzia)(recoveredValue145)).spr_u21C7_();
                  int recoveredValue147 = recoveredValue146.length;
                  int recoveredValue148 = (recoveredValue147 + 1);
                  ((com.spire.presentation.packages.sprxky)(recoveredValue144)).spr_u215B__u2505_((int)(recoveredValue148));
                  int recoveredValue149 = 0;
                  recoveredValue151 = (int)(recoveredValue149);
                  break joinrecoveredValue5;
               }
            }
         }
      }
      }
      if (!(recoveredValue151 == 0)) {
         com.spire.presentation.packages.sprxky recoveredValue152 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
         com.spire.presentation.packages.sprcyaa recoveredValue153 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
         int recoveredValue154 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue153)).spr_u2540_();
         com.spire.presentation.packages.sproraa recoveredValue155 = com.spire.presentation.packages.sproraa.spr_u2026_;
         int recoveredValue156 = ((com.spire.presentation.packages.sproraa)(recoveredValue155)).spr_u2540_();
         int recoveredValue157 = (recoveredValue154 + recoveredValue156);
         ((com.spire.presentation.packages.sprxky)(recoveredValue152)).spr_u2585__u06E9_((int)(recoveredValue157));
         com.spire.presentation.packages.sprxky recoveredValue158 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
         com.spire.presentation.packages.sprhqaa recoveredValue159 = com.spire.presentation.packages.sprhqaa.spr_u2019_;
         int recoveredValue160 = ((com.spire.presentation.packages.sprhqaa)(recoveredValue159)).spr_u2540_();
         ((com.spire.presentation.packages.sprxky)(recoveredValue158)).spr_u2515__u2590_((int)(recoveredValue160));
         try {
            ((com.spire.presentation.packages.sprpdja)(arg0)).spr_u25CF__u2501_((long)(0L));
            com.spire.presentation.packages.sprvkja recoveredValue162 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.spreen)(arg0));
            com.spire.presentation.packages.sprvkja recoveredValue163 = recoveredValue162;
            com.spire.presentation.packages.sprpdja recoveredValue165 = new com.spire.presentation.packages.sprpdja();
            com.spire.presentation.packages.sprpdja recoveredValue166 = recoveredValue165;
            com.spire.presentation.packages.sprclja recoveredValue167 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprvkja)(recoveredValue163)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue166), (com.spire.presentation.packages.sprclja)(recoveredValue167));
            ((com.spire.presentation.packages.sprpdja)(recoveredValue166)).spr_u222C__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprvkja)(recoveredValue163)).dispose();
            byte[] recoveredValue168 = ((com.spire.presentation.packages.sprpdja)(recoveredValue166)).spr_u2584__u222B_();
            ((com.spire.presentation.packages.spretaa)(this)).spr_u2594__u2540_((byte[])(recoveredValue168));
            byte[] recoveredValue169 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2523__u00A7_();
            ((com.spire.presentation.packages.spretaa)(this)).spr_u25D0__u2589_((byte[])(recoveredValue169));
            com.spire.presentation.packages.sprxky recoveredValue170 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
            com.spire.presentation.packages.sprlzia recoveredValue171 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2591__u25A4_();
            byte[] recoveredValue172 = ((com.spire.presentation.packages.sprlzia)(recoveredValue171)).spr_u21C7_();
            int recoveredValue173 = recoveredValue172.length;
            int recoveredValue174 = (recoveredValue173 + 1);
            ((com.spire.presentation.packages.sprxky)(recoveredValue170)).spr_u215B__u2505_((int)(recoveredValue174));
            return;
         } catch (java.lang.IllegalArgumentException recoveredValue175) {
            if (!((arg1 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue175));
               com.spire.presentation.packages.sprxky recoveredValue176 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
               com.spire.presentation.packages.sprcyaa recoveredValue177 = com.spire.presentation.packages.sprcyaa.spr_u2026_;
               int recoveredValue178 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue177)).spr_u2540_();
               int recoveredValue179 = ((com.spire.presentation.packages.sproraa)(arg2)).spr_u2540_();
               int recoveredValue180 = (recoveredValue178 + recoveredValue179);
               ((com.spire.presentation.packages.sprxky)(recoveredValue176)).spr_u2585__u06E9_((int)(recoveredValue180));
               com.spire.presentation.packages.sprxky recoveredValue181 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
               int recoveredValue182 = ((com.spire.presentation.packages.sproraa)(arg2)).spr_u2540_();
               ((com.spire.presentation.packages.sprxky)(recoveredValue181)).spr_u2515__u2590_((int)(recoveredValue182));
               byte[] recoveredValue183 = ((com.spire.presentation.packages.sprpdja)(arg0)).spr_u2584__u222B_();
               ((com.spire.presentation.packages.spretaa)(this)).spr_u2594__u2540_((byte[])(recoveredValue183));
               byte[] recoveredValue184 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2523__u00A7_();
               ((com.spire.presentation.packages.spretaa)(this)).spr_u25D0__u2589_((byte[])(recoveredValue184));
               com.spire.presentation.packages.sprxky recoveredValue185 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2530__u2122_();
               com.spire.presentation.packages.sprlzia recoveredValue186 = ((com.spire.presentation.packages.spretaa)(this)).spr_u2591__u25A4_();
               byte[] recoveredValue187 = ((com.spire.presentation.packages.sprlzia)(recoveredValue186)).spr_u21C7_();
               int recoveredValue188 = recoveredValue187.length;
               int recoveredValue189 = (recoveredValue188 + 1);
               ((com.spire.presentation.packages.sprxky)(recoveredValue185)).spr_u215B__u2505_((int)(recoveredValue189));
               return;
            }
            throw recoveredValue175;
         }
      }
      return;
   }
}
