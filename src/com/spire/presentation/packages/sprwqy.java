package com.spire.presentation.packages;

import com.spire.presentation.ClickHyperlink;

@sprtea
public class sprwqy {
   private static sprtyo spr_u2031_ = new sprtyo();

   static {
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(ClickHyperlink.spr_u2042_, 0);
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(ClickHyperlink.spr_u2122_, 1);
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(ClickHyperlink.spr_u201D_, 2);
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(ClickHyperlink.spr_uFE3C_, 3);
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(ClickHyperlink.spr_uFE3B_, 4);
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(ClickHyperlink.spr_u00A9_, 5);
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(ClickHyperlink.spr_uFE34_, 6);
   }

   @sprtea
   public static void spr_u3028__u258E_/* $VF was: spr〨▎ */(ClickHyperlink clickhyperlink, sprtyx sprtyx, sprjoy sprjoy) throws Exception {
      if (sprtyx != null) {
         sprscy a;
         if ((a = spr_u25D1__u258E_/* $VF was: spr◑▎ */(clickhyperlink, sprjoy)) != null) {
            sprtyx.spr_u2545__u2584_/* $VF was: spr╅▄ */(a);
         }
      }
   }

   @sprtea
   public static void spr_u2026__u258E_/* $VF was: spr…▎ */(ClickHyperlink clickhyperlink, sprqiy sprqiy, sprjoy sprjoy) {
      if (sprqiy != null) {
         sprscy a;
         if ((a = spr_u25D1__u258E_/* $VF was: spr◑▎ */(clickhyperlink, sprjoy)) != null) {
            sprqiy.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
         }
      }
   }

   @sprtea
   public static sprscy spr_u25D1__u258E_/* $VF was: spr◑▎ */(ClickHyperlink clickhyperlink, sprjoy sprjoy) {
      if (clickhyperlink == null) {
         return null;
      }

      sprafy a;
      spriey spriey = (a = sprjoy.spr_u2449__u258E_/* $VF was: spr⑉▎ */().spr_u2516__u258E_/* $VF was: spr┖▎ */().spr_u215B__u2587_/* $VF was: spr⅛▇ */()).spr_u258A__u2588_/* $VF was: spr▊█ */();
      sprsay sprsay = spriey.spr_u3027__u2588_/* $VF was: spr〧█ */();
      long ax = sprsay.spr_u257F__u2589_/* $VF was: spr╿▉ */();
      sprsay.spr_u2581__u2589_/* $VF was: spr▁▉ */(sprsay.spr_u257F__u2589_/* $VF was: spr╿▉ */() + 1L);
      sprefy axx = new sprefy();
      spriey.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(axx);
      spryfy spryfy = new spryfy();
      axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(spryfy);
      spryfy.spr_uFE3C__u2589_/* $VF was: spr︼▉ */(ax);
      sprscy sprscy = new sprscy(null);
      sprlcy axxx = new sprlcy();
      axxx.spr_u2507__u2587_/* $VF was: spr┇▇ */(ax);
      sprscy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(axxx);
      if (ClickHyperlink.op_Equality(clickhyperlink, ClickHyperlink.spr_u2042_)) {
         axxx.spr_u253D__u2587_/* $VF was: spr┽▇ */((byte)0);
         return sprscy;
      }

      if (clickhyperlink.getAddress() != null) {
         String axxxx;
         String s1 = axxxx = clickhyperlink.getAddress();
         axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(axxxx, (short)0));
         sprlcy sprlcyx;
         if (s1.contains("#")) {
            axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(axxxx.substring(0, 0 + axxxx.lastIndexOf(35)), (short)1));
            axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(axxxx, 0, axxxx.lastIndexOf(35) + 1), (short)3));
            sprlcyx = axxx;
         } else {
            axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(axxxx, (short)1));
            sprlcyx = axxx;
         }

         sprlcyx.spr_u253D__u2587_/* $VF was: spr┽▇ */((byte)4);
         axxx.spr_u2532__u2587_/* $VF was: spr┲▇ */((byte)8);
         spr_u2522__u258E_/* $VF was: spr┢▎ */(a, axxx, "");
         return sprscy;
      } else if (clickhyperlink.getTargetSlide() != null) {
         if (clickhyperlink.getTargetSlide().getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */() != sprjoy.spr_u2339__u258E_/* $VF was: spr⌹▎ */()) {
            axxx.spr_u253D__u2587_/* $VF was: spr┽▇ */((byte)0);
            return sprscy;
         } else {
            sprjoy.spr_u2512__u258E_/* $VF was: spr┒▎ */().spr_u2545__u00AC_/* $VF was: spr╅¬ */(axx, clickhyperlink.getTargetSlide());
            axxx.spr_u253D__u2587_/* $VF was: spr┽▇ */((byte)4);
            axxx.spr_u2532__u2587_/* $VF was: spr┲▇ */((byte)7);
            spr_u2522__u258E_/* $VF was: spr┢▎ */(a, axxx, "");
            return sprscy;
         }
      } else if (!ClickHyperlink.op_Equality(clickhyperlink, ClickHyperlink.spr_u2122_)
         && !ClickHyperlink.op_Equality(clickhyperlink, ClickHyperlink.spr_u201D_)
         && !ClickHyperlink.op_Equality(clickhyperlink, ClickHyperlink.spr_uFE3C_)
         && !ClickHyperlink.op_Equality(clickhyperlink, ClickHyperlink.spr_uFE3B_)
         && !ClickHyperlink.op_Equality(clickhyperlink, ClickHyperlink.spr_u00A9_)
         && !ClickHyperlink.op_Equality(clickhyperlink, ClickHyperlink.spr_uFE34_)) {
         if (ClickHyperlink.op_Equality(clickhyperlink, ClickHyperlink.spr_u2021_)) {
            axxx.spr_u253D__u2587_/* $VF was: spr┽▇ */((byte)6);
         }

         return sprscy;
      } else {
         axxx.spr_u253D__u2587_/* $VF was: spr┽▇ */((byte)3);
         axxx.spr_u2153__u2587_/* $VF was: spr⅓▇ */((Integer)spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(clickhyperlink));
         axxx.spr_u2532__u2587_/* $VF was: spr┲▇ */((byte)1);
         sprafy sprafyx;
         switch ((Integer)spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(clickhyperlink)) {
            case 1:

               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\f~\u001d"), (short)0));
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001r\u0000n\u001dob\u0006t\u0017"), (short)3));
               axxx.spr_u2532__u2587_/* $VF was: spr┲▇ */((byte)0);
               sprafyx = a;
               break;
            case 2:
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001bc\u001f"), (short)0));
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001r\u0000n\u001do|\u0011i\u0015"), (short)3));
               axxx.spr_u2532__u2587_/* $VF was: spr┲▇ */((byte)1);
               sprafyx = a;
               break;
            case 3:
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fo\u001bu\u001d"), (short)0));
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001do\u0001r\u0000\u0005e\u0011\u007f\u0017"), (short)3));
               axxx.spr_u2532__u2587_/* $VF was: spr┲▇ */((byte)2);
               sprafyx = a;
               break;
            case 4:
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\bu\u001d"), (short)0));
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001r\u0000n\u001do`\u0002\u007f\u0017"), (short)3));
               axxx.spr_u2532__u2587_/* $VF was: spr┲▇ */((byte)3);
               sprafyx = a;
               break;
            case 5:
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0000c\u001ec\r"), (short)0));
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001r\u0000n\u001doz\ni\u0014i\u0007"), (short)3));
               sprafyx = a;
               break;
            case 6:
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new sprcby(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fh\ru\u0001i\u001e"), (short)0));
               axx.spr_u251F__u2556_/* $VF was: spr┟╖ */()
                  .add(new sprcby(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001do\u0001r\u0000\u0006b\u0007\u007f\u000bc\u0014"), (short)3));
               sprafyx = a;
               break;
            default:
               sprafyx = a;
         }

         spr_u2522__u258E_/* $VF was: spr┢▎ */(sprafyx, axxx, "");
         return sprscy;
      }
   }

   private static com.spire.presentation.packages.sprgxx spr_u2522__u258E_(com.spire.presentation.packages.sprafy arg0, com.spire.presentation.packages.sprlcy arg1, java.lang.String arg2) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprlcy)(arg1)).spr_u2544__u2587_();
      long recoveredValue1 = (recoveredValue0 & 4294967295L);
      int recoveredValue2 = (recoveredValue1 > 0L ? 1 : recoveredValue1 == 0L ? 0 : -1);
      if (recoveredValue2 != 0) {
         com.spire.presentation.packages.sprndy recoveredValue3 = ((com.spire.presentation.packages.sprafy)(arg0)).spr_u2440__u2589_();
         com.spire.presentation.packages.sprqcy recoveredValue4 = ((com.spire.presentation.packages.sprndy)(recoveredValue3)).spr_u250F__u2584_();
         com.spire.presentation.packages.sprehy recoveredValue5 = ((com.spire.presentation.packages.sprqcy)(recoveredValue4)).spr_u2542__u2588_();
         com.spire.presentation.packages.sprehy recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprgxx[] recoveredValue7 = ((com.spire.presentation.packages.sprehy)(recoveredValue5)).spr_u222B__u2587_();
         com.spire.presentation.packages.sprgxx[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = recoveredValue7.length;
         int recoveredValue10 = recoveredValue9;
         int recoveredValue11 = 0;
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = (int)(0);
         looprecoveredValue14: while (true) {
            if (recoveredValue13 >= recoveredValue10) {
               com.spire.presentation.packages.sprgxx recoveredValue16 = new com.spire.presentation.packages.sprgxx();
               com.spire.presentation.packages.sprgxx recoveredValue17 = recoveredValue16;
               com.spire.presentation.packages.sprvrx recoveredValue18 = ((com.spire.presentation.packages.sprehy)(recoveredValue6)).spr_u251F__u2556_();
               boolean recoveredValue19 = ((com.spire.presentation.packages.sprvrx)(recoveredValue18)).add((java.lang.Object)(recoveredValue17));
               com.spire.presentation.packages.spryfy recoveredValue21 = new com.spire.presentation.packages.spryfy();
               com.spire.presentation.packages.spryfy recoveredValue22 = recoveredValue21;
               com.spire.presentation.packages.sprvrx recoveredValue23 = ((com.spire.presentation.packages.sprgxx)(recoveredValue17)).spr_u251F__u2556_();
               boolean recoveredValue24 = ((com.spire.presentation.packages.sprvrx)(recoveredValue23)).add((java.lang.Object)(recoveredValue22));
               long recoveredValue25 = ((com.spire.presentation.packages.sprlcy)(arg1)).spr_u2544__u2587_();
               ((com.spire.presentation.packages.spryfy)(recoveredValue22)).spr_uFE3C__u2589_((long)(recoveredValue25));
               com.spire.presentation.packages.sprcby recoveredValue27 = new com.spire.presentation.packages.sprcby((java.lang.String)(arg2), (short)((short)(0)));
               ((com.spire.presentation.packages.sprgxx)(recoveredValue17)).spr_u215B__u2584_((com.spire.presentation.packages.sprppx)(recoveredValue27));
               com.spire.presentation.packages.sprrxx recoveredValue29 = new com.spire.presentation.packages.sprrxx();
               com.spire.presentation.packages.sprrxx recoveredValue30 = recoveredValue29;
               com.spire.presentation.packages.sprvrx recoveredValue31 = ((com.spire.presentation.packages.sprgxx)(recoveredValue17)).spr_u251F__u2556_();
               boolean recoveredValue32 = ((com.spire.presentation.packages.sprvrx)(recoveredValue31)).add((java.lang.Object)(recoveredValue30));
               ((com.spire.presentation.packages.sprrxx)(recoveredValue30)).spr_u2539__u2588_((long)(1L));
               return (com.spire.presentation.packages.sprgxx)(recoveredValue17);
            } else {
               com.spire.presentation.packages.sprgxx recoveredValue33 = recoveredValue8[recoveredValue12];
               com.spire.presentation.packages.sprgxx recoveredValue34 = recoveredValue33;
               com.spire.presentation.packages.spryfy recoveredValue35 = ((com.spire.presentation.packages.sprgxx)(recoveredValue33)).spr_u251F__u2588_();
               long recoveredValue36 = ((com.spire.presentation.packages.spryfy)(recoveredValue35)).spr_u233E__u2589_();
               long recoveredValue37 = ((com.spire.presentation.packages.sprlcy)(arg1)).spr_u2544__u2587_();
               int recoveredValue38 = (recoveredValue36 > recoveredValue37 ? 1 : recoveredValue36 == recoveredValue37 ? 0 : -1);
               if (recoveredValue38 != 0) {
                  int recoveredValue39 = recoveredValue12 + (1);
                  int recoveredValue40 = (int)(recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue39);
                  recoveredValue12 = recoveredValue40;
                  recoveredValue13 = recoveredValue41;
                  continue looprecoveredValue14;
               } else {
                  return (com.spire.presentation.packages.sprgxx)(recoveredValue34);
               }
            }
         }
      } else {
         return (com.spire.presentation.packages.sprgxx)(null);
      }
   }
}
