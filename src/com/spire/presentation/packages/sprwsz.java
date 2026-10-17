package com.spire.presentation.packages;

import com.spire.presentation.HyperlinkActionType;
import com.spire.presentation.ISlide;

import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.FileFormat;
import com.spire.presentation.TextStrikethroughType;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.PictureFillFormat;
import java.util.HashMap;

public class sprwsz extends sprdtz {
   public boolean spr_u00AC_;
   private sprtbp spr_uFE3B_;
   private boolean spr_u203B_;
   public boolean spr_u00A7_;
   private sprpln spr_u2046_;
   private static final int spr_u2122_ = 2097152;
   private sprmrn spr_u2021_ = new sprmrn();
   private sprzjp spr_u2022_;
   private sprqgp spr_u00AE_;
   public sprafba spr_u00A9_;
   public static String spr_u2019_ = "STXihei";
   private float spr_u00B6_;
   private sprgeja spr_u201C_;
   private ClickHyperlink spr_u2018_;
   public sprafba spr_u2020_;
   private float spr_u2026_;
   public boolean spr_u203C_;
   private sprphja spr_u201D_;
   private ClickHyperlink spr_u2031_ = null;

   @Override
   public void spr_u2019__u25A1_/* $VF was: spr’□ */(sprrar sprrar, sprgeja sprgeja, sprqjba sprqjba) throws sprdqs {
      this.spr_u215C__u25A0_/* $VF was: spr⅜■ */(sprrar, sprgeja, sprqjba, sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */(), false);
   }

   public static boolean spr_u2545__u25A0_/* $VF was: spr╅■ */(String s) {
      if (s != null && s.length() != 0) {
         int a;
         for (int j = a = 0; j < s.length(); j = ++a) {
            if (spr_u2550__u25A0_/* $VF was: spr═■ */(s.charAt(a))) {
               return true;
            }

            if (Character.isHighSurrogate(s.charAt(a)) && a + 1 < s.length() && Character.isLowSurrogate(s.charAt(a + 1))) {
               if (spr_u2553__u25A1_/* $VF was: spr╓□ */(Character.toCodePoint(s.charAt(a), s.charAt(a + 1)))) {
                  return true;
               }

               a++;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public float spr_u233A__u00B6_/* $VF was: spr⌺¶ */() {
      return this.spr_u00B6_;
   }

   @Override
   public sprphja spr_u2120__u25A0_/* $VF was: spr℠■ */(String s, sprsuja sprsuja, spreoaa spreoaa) {
      if (s.length() > 2 && s.charAt(0) == 8237 && s.charAt(s.length() - 1) == 8236) {
         s = s.substring(1, 1 + (s.length() - 2));
      }

      sprgpaa sprgpaa = spreoaa.spr_u2517__u3180_/* $VF was: spr┗ㆀ */();
      boolean i = System.getProperty(sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\d@d\u0018wCkBl[`\u0018kWhS"))
         .startsWith(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0002 \u001c\u000f6\u000e"));
      sprphja sprphja = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */(), s);
      if (s.length() > 0 && (Math.abs(spreoaa.spr_u215B__u00AC_/* $VF was: spr⅛¬ */()) > 0.005 || !Float.isNaN(spreoaa.spr_u2527__u25A2_/* $VF was: spr┧▢ */()))) {
         int j = 0;

         int a;
         for (int l = a = 0; l < s.length(); l = ++a) {
            if (!sprtyaa.spr_u2515__u25A4_/* $VF was: spr┕▤ */(s.charAt(a))) {
               j++;
            }
         }

         if (!Float.isNaN(spreoaa.spr_u2527__u25A2_/* $VF was: spr┧▢ */())) {
            sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(spreoaa.spr_u2527__u25A2_/* $VF was: spr┧▢ */() * j);
         }

         sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + j * spreoaa.spr_u215B__u00AC_/* $VF was: spr⅛¬ */());
      }

      return sprphja;
   }

   @Override
   public void spr_u2516__u25A0_/* $VF was: spr┖■ */(ClickHyperlink clickhyperlink) {
      this.spr_u2018_ = clickhyperlink;
   }

   public sprwsz(int i, int j, float f, float f1, boolean k) {
      super(null);
      this.spr_u2018_ = null;
      this.spr_u203B_ = false;
      this.spr_u2022_ = new sprzjp();
      this.spr_u2026_ = f;
      this.spr_u00B6_ = f1;
      this.spr_u203B_ = (boolean)k;
      sprphja a = new sprphja((float)sprnmp.spr_u2522__u2523_/* $VF was: spr┢┣ */(i, 72.0), (float)sprnmp.spr_u2522__u2523_/* $VF was: spr┢┣ */(j, 72.0));
      this.spr_u201D_ = new sprphja(i, j);
      this.spr_u00AE_ = new sprqgp();
      this.spr_u201C_ = new sprgeja(0.0F, 0.0F, 0.0F, 0.0F);
      this.spr_u251B__u25A1_/* $VF was: spr┛□ */(a);
   }

   public void spr_u258D__u25A0_/* $VF was: spr▍■ */(sprafba sprafba) {
      this.spr_u00A9_ = this.spr_u2020_;
   }

      public void spr_u253B__u25A1_(com.spire.presentation.packages.sprtbp arg0, com.spire.presentation.packages.sprtbp arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtbp)(arg1)).spr_u252E__u00A7_();
      if (recoveredValue0 == 0) {
         return;
      } else {
         float[] recoveredValue1 = ((com.spire.presentation.packages.sprtbp)(arg1)).spr_u2500__u250F_();
         int recoveredValue2 = recoveredValue1.length;
         float[] recoveredValue3 = new float[recoveredValue2];
         float[] recoveredValue4 = recoveredValue3;
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = (int)(0);
         looprecoveredValue8: while (true) {
            float[] recoveredValue9 = ((com.spire.presentation.packages.sprtbp)(arg1)).spr_u2500__u250F_();
            int recoveredValue10 = recoveredValue9.length;
            if (recoveredValue7 >= recoveredValue10) {
               ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u232D__u2520_((float[])(recoveredValue4));
               return;
            } else {
               float[] recoveredValue11 = ((com.spire.presentation.packages.sprtbp)(arg1)).spr_u2500__u250F_();
               float recoveredValue12 = recoveredValue11[recoveredValue6];
               float recoveredValue13 = ((com.spire.presentation.packages.sprtbp)(arg1)).spr_u222B__u00AC_();
               float recoveredValue14 = (recoveredValue12 * recoveredValue13);
               float recoveredValue15 = ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u222B__u00AC_();
               float recoveredValue16 = (recoveredValue14 / recoveredValue15);
               recoveredValue4[recoveredValue6] = recoveredValue16;
               boolean recoveredValue17 = ((com.spire.presentation.packages.sprwsz)(this)).spr_u00A7_;
               joinrecoveredValue18: {
         if ((recoveredValue17 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue18;
               } else {
                  float recoveredValue20 = ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u222B__u00AC_();
                  int recoveredValue21 = (recoveredValue20 < 1.5F ? -1 : recoveredValue20 == 1.5F ? 0 : 1);
                  if (recoveredValue21 >= 0) {
                     
                     break joinrecoveredValue18;
                  } else {
                     float recoveredValue23 = recoveredValue4[recoveredValue6];
                     double recoveredValue24 = (double)(recoveredValue23);
                     float recoveredValue25 = ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u222B__u00AC_();
                     double recoveredValue26 = (double)(recoveredValue25);
                     double recoveredValue27 = (recoveredValue26 * 1.0001D);
                     double recoveredValue28 = (recoveredValue24 * recoveredValue27);
                     float recoveredValue29 = (float)(recoveredValue28);
                     recoveredValue4[recoveredValue6] = recoveredValue29;
                     
                     break joinrecoveredValue18;
                  }
               }
               }
               int recoveredValue31 = recoveredValue6 + (1);
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue6 = recoveredValue32;
               recoveredValue7 = recoveredValue33;
               continue looprecoveredValue8;
            }
         }
      }
   }


   @Override
   public void spr_u25A9__u25A0_/* $VF was: spr▩■ */(sprrar sprrar, sprgeja sprgeja, sprgeja sprgeja2, sprqjba sprqjba) throws sprdqs {
   }

   public void spr_u2591__u25A0_/* $VF was: spr░■ */(sprtbp sprtbp, sprxln sprxln, sprmgba sprmgba) {
      sprxln.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u203B__u2122_/* $VF was: spr※™ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      sprtbp = sprtbp.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      sprtbp.spr_u2022__u2520_/* $VF was: spr•┠ */(0);
      if (sprmgba.spr_u2524__u2539_/* $VF was: spr┤┹ */().spr_u2540_/* $VF was: spr╀ */() > 0 || sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */().spr_u2540_/* $VF was: spr╀ */() > 0) {
         sprsuja[] asprsuja;
         sprpln sprpln;
         sprpln sprplnx;
         sprsuja[] asprsuja9;
         label115: {
            asprsuja = sprozq.spr_u2544__u2538_/* $VF was: spr╄┸ */(sprxln);
            sprpln = new sprghp(sprtbp.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
            sprplnx = new sprghp(sprtbp.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
            if (sprtbp.spr_u2120__u2013_/* $VF was: spr℠– */() != null) {
               sprpln = sprtbp.spr_u2120__u2013_/* $VF was: spr℠– */();
               sprplnx = sprtbp.spr_u2120__u2013_/* $VF was: spr℠– */();
               if (sprtbp.spr_u2120__u2013_/* $VF was: spr℠– */() instanceof sprgdp) {
                  sprgdp a;
                  float ax;
                  if ((ax = spr_u2594__u25A0_/* $VF was: spr▔■ */((a = (sprgdp)sprtbp.spr_u2120__u2013_/* $VF was: spr℠– */()).spr_u203B__u2122_/* $VF was: spr※™ */())) == 90.0F || ax == 270.0F) {
                     sprpln = sprtbp.spr_u2120__u2013_/* $VF was: spr℠– */();
                     sprplnx = sprtbp.spr_u2120__u2013_/* $VF was: spr℠– */();
                     asprsuja9 = asprsuja;
                     break label115;
                  }

                  if (ax >= 160.0F && ax <= 200.0F && a.spr_u2026__u250B_/* $VF was: spr…┋ */() != null) {
                     sprplnx = new sprghp(a.spr_u2026__u250B_/* $VF was: spr…┋ */()[0].spr_u224C__u00B6_/* $VF was: spr≌¶ */());
                     sprpln = new sprghp(a.spr_u2026__u250B_/* $VF was: spr…┋ */()[a.spr_u2026__u250B_/* $VF was: spr…┋ */().length - 1].spr_u224C__u00B6_/* $VF was: spr≌¶ */());
                     asprsuja9 = asprsuja;
                     break label115;
                  }

                  if (a.spr_u2026__u250B_/* $VF was: spr…┋ */() != null) {
                     sprpln = new sprghp(a.spr_u2026__u250B_/* $VF was: spr…┋ */()[0].spr_u224C__u00B6_/* $VF was: spr≌¶ */());
                     sprplnx = new sprghp(a.spr_u2026__u250B_/* $VF was: spr…┋ */()[a.spr_u2026__u250B_/* $VF was: spr…┋ */().length - 1].spr_u224C__u00B6_/* $VF was: spr≌¶ */());
                  }
               }
            }

            asprsuja9 = asprsuja;
         }

         sprsuja sprsuja = asprsuja9[0];
         sprsuja sprsujax = asprsuja[asprsuja.length - 1];
         float[] afloat1 = new float[3];
         boolean flag = true;
         afloat1[0] = 2.0F;
         afloat1[1] = 3.0F;
         afloat1[2] = 5.0F;
         float[] a = afloat1;
         float ax = a[sprmgba.spr_u215C__u3180_/* $VF was: spr⅜ㆀ */().spr_u2540_/* $VF was: spr╀ */()];
         float axx = a[sprmgba.spr_u25D0__u3180_/* $VF was: spr◐ㆀ */().spr_u2540_/* $VF was: spr╀ */()];
         float axxx = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         if (sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 2.0F) {
            sprtbp.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(2.0F);
         }

         float axxxx = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * ax;
         float f5 = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * axx;
         float axxxxx = (float)Math.sqrt(axxxx * axxxx + f5 * f5 / 4.0F);
         float axxxxxx = asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         double d0 = Math.atan2(asprsuja[1].spr_u3181_() - asprsuja[0].spr_u3181_(), axxxxxx) * 180.0 / Math.PI;
         double axxxxxxx = Math.atan2(f5 / 2.0F, axxxx) * 180.0 / Math.PI;
         if (sprmgba.spr_u2524__u2539_/* $VF was: spr┤┹ */() != spreiba.spr_u00B6_) {
            if (sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */() == spreiba.spr_u2019_) {
               axxxx = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 2.0F;
            }

            sprsuja sprsujaxx = new sprsuja(
               (float)(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + Math.cos(d0 / 180.0 * Math.PI) * axxxx / 2.0),
               (float)(asprsuja[0].spr_u3181_() + Math.sin(d0 / 180.0 * Math.PI) * axxxx / 2.0)
            );
            spr_u2153__u25A0_/* $VF was: spr⅓■ */((sprlsn)sprxln.spr_u2534_/* $VF was: spr┴ */(0), sprsujaxx, true);
         }

         sprtbp.spr_u2504__u2527_/* $VF was: spr┄┧ */(16);
         sprtbp.spr_u257C__u2520_/* $VF was: spr╼┠ */(16);
         float[] afloat2;
         switch (sprmgba.spr_u2524__u2539_/* $VF was: spr┤┹ */().spr_u2540_/* $VF was: spr╀ */()) {
            case 1:

               asprsuja9 = new sprsuja[3];
               flag = true;
               sprsuja[] asprsuja4 = asprsuja9;
               afloat2 = a;
               asprsuja4[0] = new sprsuja(
                  axxxxx * (float)Math.cos((d0 + axxxxxxx) * Math.PI / 180.0), axxxxx * (float)Math.sin((d0 + axxxxxxx) * Math.PI / 180.0)
               );
               asprsuja4[1] = new sprsuja(0.0F, 0.0F);
               asprsuja4[2] = new sprsuja(
                  axxxxx * (float)Math.cos((axxxxxxx - d0) * Math.PI / 180.0), -axxxxx * (float)Math.sin((axxxxxxx - d0) * Math.PI / 180.0)
               );
               this.spr_u2158__u25A0_/* $VF was: spr⅘■ */(null, sprpln, asprsuja4, sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), true, sprxln);
               break;
            case 2:
               asprsuja9 = new sprsuja[4];
               flag = true;
               sprsuja[] asprsuja3 = asprsuja9;
               asprsuja3[0] = new sprsuja(0.0F, 0.0F);
               asprsuja3[1] = new sprsuja(
                  (float)(axxxxx * Math.cos((axxxxxxx - d0) * Math.PI / 180.0)), (float)(-axxxxx * Math.sin((axxxxxxx - d0) * Math.PI / 180.0))
               );
               asprsuja3[2] = new sprsuja(
                  (float)(axxxxx * 2.0F / 3.0F * Math.cos(axxxxxxx * Math.PI / 180.0) * Math.cos(d0 * Math.PI / 180.0)),
                  (float)(axxxxx * 2.0F / 3.0F * Math.cos(axxxxxxx * Math.PI / 180.0) * Math.sin(d0 * Math.PI / 180.0))
               );
               asprsuja3[3] = new sprsuja(
                  (float)(axxxxx * Math.cos((d0 + axxxxxxx) * Math.PI / 180.0)), (float)(axxxxx * Math.sin((d0 + axxxxxxx) * Math.PI / 180.0))
               );
               this.spr_u2158__u25A0_/* $VF was: spr⅘■ */(null, sprpln, asprsuja3, sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), true, sprxln);
            default:
               afloat2 = a;
               break;
            case 3:
               asprsuja9 = new sprsuja[4];
               flag = true;
               sprsuja[] asprsuja2 = asprsuja9;
               afloat2 = a;
               asprsuja2[0] = new sprsuja(
                  -(axxxxx / 2.0F) * (float)Math.cos((d0 + 90.0) * Math.PI / 180.0), -(axxxxx / 2.0F) * (float)Math.sin((d0 + 90.0) * Math.PI / 180.0)
               );
               asprsuja2[1] = new sprsuja(
                  -(axxxxx / 2.0F) * (float)Math.cos((d0 + 180.0) * Math.PI / 180.0), -(axxxxx / 2.0F) * (float)Math.sin((d0 + 180.0) * Math.PI / 180.0)
               );
               asprsuja2[2] = new sprsuja(
                  -(axxxxx / 2.0F) * (float)Math.cos((d0 + 270.0) * Math.PI / 180.0), -(axxxxx / 2.0F) * (float)Math.sin((d0 + 270.0) * Math.PI / 180.0)
               );
               asprsuja2[3] = new sprsuja(-(axxxxx / 2.0F) * (float)Math.cos(d0 * Math.PI / 180.0), -(axxxxx / 2.0F) * (float)Math.sin(d0 * Math.PI / 180.0));
               this.spr_u2158__u25A0_/* $VF was: spr⅘■ */(null, sprpln, asprsuja2, sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), true, sprxln);
               break;
            case 4:
               this.spr_u2528__u25A1_/* $VF was: spr┨□ */(
                  null, sprpln, new sprgeja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxxx / 2.0F, sprsuja.spr_u3181_() - f5 / 2.0F, axxxx, f5), sprxln
               );
               afloat2 = a;
               break;
            case 5:
               sprtbp.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxx);
               axxxxx += sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F;
               asprsuja9 = new sprsuja[3];
               flag = true;
               sprsuja[] axxxxxxxx = asprsuja9;
               afloat2 = a;
               boolean flag1 = false;
               axxxxxxxx[0] = new sprsuja(
                  (float)(axxxxx * Math.cos((d0 + axxxxxxx) * Math.PI / 180.0)), (float)(axxxxx * Math.sin((d0 + axxxxxxx) * Math.PI / 180.0))
               );
               axxxxxxxx[1] = new sprsuja(0.0F, 0.0F);
               axxxxxxxx[2] = new sprsuja((float)(axxxxx * Math.cos((25.0 - d0) * Math.PI / 180.0)), (float)(-axxxxx * Math.sin((25.0 - d0) * Math.PI / 180.0)));
               this.spr_u2158__u25A0_/* $VF was: spr⅘■ */(sprtbp, null, axxxxxxxx, asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[0].spr_u3181_(), false, sprxln);
         }

         ax = afloat2[sprmgba.spr_u250A__u3180_/* $VF was: spr┊ㆀ */().spr_u2540_/* $VF was: spr╀ */()];
         axx = a[sprmgba.spr_u2444__u3180_/* $VF was: spr⑄ㆀ */().spr_u2540_/* $VF was: spr╀ */()];
         if (sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 2.0F) {
            sprtbp.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(2.0F);
         }

         axxxx = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * ax;
         f5 = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * axx;
         axxxxx = (float)Math.sqrt(axxxx * axxxx + f5 * f5 / 4.0F);
         axxxxxx = asprsuja[asprsuja.length - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[asprsuja.length - 2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float axxxxxxxx = asprsuja[asprsuja.length - 1].spr_u3181_() - asprsuja[asprsuja.length - 2].spr_u3181_();
         if (Math.abs(axxxxxx) < 1.0F && Math.abs(axxxxxxxx) < 1.0F && asprsuja.length > 2) {
            axxxxxx = asprsuja[asprsuja.length - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[asprsuja.length - 3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            axxxxxxxx = asprsuja[asprsuja.length - 1].spr_u3181_() - asprsuja[asprsuja.length - 3].spr_u3181_();
         }

         int i = asprsuja.length - 2;
         float f9 = (float)Math.sqrt(axxxxxx * axxxxxx + axxxxxxxx * axxxxxxxx);

         for (int j = i; j >= 0 && f9 < axxxxx && asprsuja.length > 4; j = i) {
            int k = asprsuja.length;
            i--;
            axxxxxx = asprsuja[k - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            axxxxxxxx = asprsuja[asprsuja.length - 1].spr_u3181_() - asprsuja[i].spr_u3181_();
            f9 = (float)Math.sqrt(axxxxxx * axxxxxx + axxxxxxxx * axxxxxxxx);
         }

         double d2 = Math.atan2(axxxxxxxx, axxxxxx) * 180.0 / Math.PI;
         axxxxxxx = Math.atan2(f5 / 2.0F, axxxx) * 180.0 / Math.PI;
         if (sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */() != spreiba.spr_u00B6_) {
            if (sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */() == spreiba.spr_u2019_) {
               axxxx = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 2.0F;
            }

            sprsuja sprsujaxx = new sprsuja(
               (float)(asprsuja[asprsuja.length - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - Math.cos(d2 / 180.0 * Math.PI) * axxxx / 2.0),
               (float)(asprsuja[asprsuja.length - 1].spr_u3181_() - Math.sin(d2 / 180.0 * Math.PI) * axxxx / 2.0)
            );
            spr_u2153__u25A0_/* $VF was: spr⅓■ */((sprlsn)sprxln.spr_u2534_/* $VF was: spr┴ */(sprxln.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1), sprsujaxx, false);
         }

         switch (sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */().spr_u2540_/* $VF was: spr╀ */()) {
            case 1:

               asprsuja9 = new sprsuja[3];
               flag = true;
               sprsuja[] asprsuja8 = asprsuja9;
               asprsuja8[0] = new sprsuja(
                  -axxxxx * (float)Math.cos((axxxxxxx - d2) * Math.PI / 180.0), axxxxx * (float)Math.sin((axxxxxxx - d2) * Math.PI / 180.0)
               );
               asprsuja8[1] = new sprsuja(0.0F, 0.0F);
               asprsuja8[2] = new sprsuja(
                  -axxxxx * (float)Math.cos((d2 + axxxxxxx) * Math.PI / 180.0), -axxxxx * (float)Math.sin((d2 + axxxxxxx) * Math.PI / 180.0)
               );
               this.spr_u2158__u25A0_/* $VF was: spr⅘■ */(null, sprplnx, asprsuja8, sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsujax.spr_u3181_(), true, sprxln);
               return;
            case 2:
               asprsuja9 = new sprsuja[4];
               flag = true;
               sprsuja[] asprsuja7 = asprsuja9;
               asprsuja7[0] = new sprsuja(0.0F, 0.0F);
               asprsuja7[1] = new sprsuja(
                  (float)(-axxxxx * Math.cos((axxxxxxx - d2) * Math.PI / 180.0)), (float)(axxxxx * Math.sin((axxxxxxx - d2) * Math.PI / 180.0))
               );
               asprsuja7[2] = new sprsuja(
                  (float)(-axxxxx * 2.0F / 3.0F * Math.cos(axxxxxxx * Math.PI / 180.0) * Math.cos(d2 * Math.PI / 180.0)),
                  (float)(-axxxxx * 2.0F / 3.0F * Math.cos(axxxxxxx * Math.PI / 180.0) * Math.sin(d2 * Math.PI / 180.0))
               );
               asprsuja7[3] = new sprsuja(
                  (float)(-axxxxx * Math.cos((d2 + axxxxxxx) * Math.PI / 180.0)), (float)(-axxxxx * Math.sin((d2 + axxxxxxx) * Math.PI / 180.0))
               );
               this.spr_u2158__u25A0_/* $VF was: spr⅘■ */(null, sprplnx, asprsuja7, sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsujax.spr_u3181_(), true, sprxln);
               break;
            case 3:
               asprsuja9 = new sprsuja[4];
               flag = true;
               sprsuja[] asprsuja6 = asprsuja9;
               asprsuja6[0] = new sprsuja(
                  -(axxxxx / 2.0F) * (float)Math.cos((d2 + 90.0) * Math.PI / 180.0), -(axxxxx / 2.0F) * (float)Math.sin((d2 + 90.0) * Math.PI / 180.0)
               );
               asprsuja6[1] = new sprsuja(
                  -(axxxxx / 2.0F) * (float)Math.cos((d2 + 180.0) * Math.PI / 180.0), -(axxxxx / 2.0F) * (float)Math.sin((d2 + 180.0) * Math.PI / 180.0)
               );
               asprsuja6[2] = new sprsuja(
                  -(axxxxx / 2.0F) * (float)Math.cos((d2 + 270.0) * Math.PI / 180.0), -(axxxxx / 2.0F) * (float)Math.sin((d2 + 270.0) * Math.PI / 180.0)
               );
               asprsuja6[3] = new sprsuja(-(axxxxx / 2.0F) * (float)Math.cos(d2 * Math.PI / 180.0), -(axxxxx / 2.0F) * (float)Math.sin(d2 * Math.PI / 180.0));
               this.spr_u2158__u25A0_/* $VF was: spr⅘■ */(null, sprplnx, asprsuja6, sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsujax.spr_u3181_(), true, sprxln);
               return;
            case 4:
               this.spr_u2528__u25A1_/* $VF was: spr┨□ */(
                  null, sprplnx, new sprgeja(sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxxx / 2.0F, sprsujax.spr_u3181_() - f5 / 2.0F, axxxx, f5), sprxln
               );
               return;
            case 5:
               sprtbp.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxx);
               axxxxx += sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F;
               asprsuja9 = new sprsuja[3];
               flag = true;
               sprsuja[] asprsuja5 = asprsuja9;
               asprsuja5[0] = new sprsuja(
                  (float)(-axxxxx * Math.cos((d2 - axxxxxxx) * Math.PI / 180.0)), (float)(-axxxxx * Math.sin((d2 - axxxxxxx) * Math.PI / 180.0))
               );
               asprsuja5[1] = new sprsuja(0.0F, 0.0F);
               asprsuja5[2] = new sprsuja(
                  (float)(-axxxxx * Math.cos((d2 + axxxxxxx) * Math.PI / 180.0)), (float)(-axxxxx * Math.sin((d2 + axxxxxxx) * Math.PI / 180.0))
               );
               this.spr_u2158__u25A0_/* $VF was: spr⅘■ */(
                  sprtbp, null, asprsuja5, asprsuja[asprsuja.length - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[asprsuja.length - 1].spr_u3181_(), false, sprxln
               );
               return;
         }
      }
   }

   @Override
   public void spr_u2584__u25A0_/* $VF was: spr▄■ */(ClickHyperlink clickhyperlink) {
      this.spr_u2031_ = clickhyperlink;
   }

   public void spr_u257B__u25A1_/* $VF was: spr╻□ */() {
   }

   public byte[] spr_u2579__u25A0_/* $VF was: spr╹■ */(sprgmja sprgmja, double d0, double d1, double d2, double d3) {
      if (!(d0 > 0.0) && !(d1 > 0.0) && !(d2 > 0.0) && !(d3 > 0.0)) {
         return null;
      }

      float a = (float)(sprgmja.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() * d0);
      float ax = (float)(sprgmja.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * d2);
      float axx = (float)(sprgmja.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (1.0 - d0 - d1));
      float f3 = (float)(sprgmja.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * (1.0 - d2 - d3));
      int i = 0;
      int j = 0;
      if (d0 > 0.0) {
         i = (int)(sprgmja.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() * d0);
      }

      if (d2 > 0.0) {
         j = (int)(sprgmja.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * d2);
      }

      sprgeja sprgeja = new sprgeja(a - 0.5F, ax - 0.5F, axx + 1.0F, f3 + 1.0F);
      sprvkja sprvkja;
      int k;
      float f4;
      if ((int)axx > 0) {
         k = (int)axx;
         f4 = f3;
      } else {
         k = 1;
         f4 = f3;
      }

      sprvkja = new sprvkja(k, (int)f4 > 0 ? (int)f3 : 1);
      sprfrja axxx = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkja);
      axxx.spr_u2535__u00B6_/* $VF was: spr┵¶ */(-a, -ax);
      axxx.spr_u25A8__u00A7_/* $VF was: spr▨§ */(sprgmja, sprgeja, new sprgeja(i, j, (int)(axx + 1.0F), (int)(f3 + 1.0F)), 2);
      axxx.dispose();
      sprpdja axxxx;
      sprvkja.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(axxxx = new sprpdja(), sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
      byte[] axxxxx = axxxx.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      axxxx.dispose();
      return axxxxx;
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return (int)this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return (int)this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   @Override
   public void spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja sprdrja, sprmgba sprmgba, sprybba sprybba) throws Exception {
      boolean i = false;
      boolean a = false;
      this.spr_u201C_ = sprgeja.spr_u2122__u2339__uFEFF__u2014_/* $VF was: spr™⌹﻿— */(sprpeja.spr_u2581__u232E__uFEFF__u2014_/* $VF was: spr▁⌮﻿— */(sprdrja.getBounds()));
      int ax = 0;
      sprsuja[] axx = sprdrja.spr_u258D__u2515_/* $VF was: spr▍┕ */();
      byte[] axxx;
      int[] aint1 = new int[(axxx = sprdrja.spr_u203B__u2516_/* $VF was: spr※┖ */()).length];
      int i2 = 1;
      int[] aint = aint1;

      int axxxx;
      for (int i1 = axxxx = 0; i1 < axxx.length; i1 = axxxx) {
         int l1 = axxxx;
         i2 = axxx[axxxx];
         axxxx++;
         aint[l1] = i2;
      }

      sprwvn sprwvn = new sprwvn();
      sprvkba sprvkba = null;

      int axxxxx;
      for (int j1 = axxxxx = 0; j1 < aint.length; j1 = ++axxxxx) {
         if (aint[axxxxx] == 0) {
            sprvkba = new sprvkba();
            sprwvn.add(sprvkba);
         }

         if (sprvkba != null) {
            if ((aint[axxxxx] & 128) == 128) {
               sprvkba.spr_u232E__u322D__u20DF_/* $VF was: spr⌮㈭⃟ */(true);
            }

            sprvkba.spr_u2339__u322D__u20DF_/* $VF was: spr⌹㈭⃟ */(axx[axxxxx], aint[axxxxx] & 0xFF);
         }
      }

      sprxln sprxln = new sprxln();

      for (Object object : sprwvn) {
         sprxln[] asprxln1 = new sprxln[1];
         boolean flag1 = true;
         asprxln1[0] = sprxln;
         sprxln[] asprxln = asprxln1;

         try {
            sprieba.spr_u25CD__u322D__u20DF_/* $VF was: spr◍㈭⃟ */(
               asprxln,
               ((sprvkba)object).spr_u2593__u00A7_/* $VF was: spr▓§ */(),
               ((sprvkba)object).spr_u215F__u253A_/* $VF was: spr⅟┺ */(),
               ((sprvkba)object).spr_u257D__u322D__u20DF_/* $VF was: spr╽㈭⃟ */()
            );
         } catch (Exception exception3) {
            exception3.printStackTrace();
         }
      }

      label232: {
         if (sprybba != null && sprybba.spr_u2583_/* $VF was: spr▃ */() != sprbhba.spr_u00B6_) {
            if (sprybba != null && sprybba.spr_u2583_/* $VF was: spr▃ */() == sprbhba.spr_u203C_ && (((sprdtz)this).spr_u00A9_ == FileFormat.PDF || ((sprdtz)this).spr_u00A9_ == FileFormat.XPS)) {
               if (sprybba.spr_u2544__u322D__u20DF_/* $VF was: spr╄㈭⃟ */() % 180 != 0) {
                  sprvkja sprvkjaxx;
                  (sprvkjaxx = new sprvkja((int)this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()))
                     .spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
                  sprocba sprocba;
                  (sprocba = new sprocba(sprvkjaxx, this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()))
                     .spr_u2523__u250B_/* $VF was: spr┣┋ */(this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());

                  try {
                     sprocba.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, sprybba);
                  } catch (Exception exception2) {
                     exception2.printStackTrace();
                  }

                  sprpdja sprpdja = new sprpdja();
                  sprvkjaxx.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(sprpdja, sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
                  sprson sprson = new sprson(new sprsuja(0.0F, 0.0F), this.spr_u201D_, sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */());
                  sprmrn axxxxxx = new sprmrn();
                  sprmgba = sprmgba;
                  axxxxxx.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprson);
                  this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(axxxxxx);
                  sprpdja.dispose();
                  sprocba.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                  sprvkjaxx.dispose();
               } else {
                  sprvkja sprvkjaxxx;
                  (sprvkjaxxx = new sprvkja((int)this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()))
                     .spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
                  sprocba sprocba = new sprocba(sprvkjaxxx, this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

                  try {
                     sprocba.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, sprmgba, sprybba);
                  } catch (Exception exception1) {
                     exception1.printStackTrace();
                  }

                  sprvkja sprvkjax;
                  sprybba sprybbax;
                  if ((int)sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() > 0) {
                     i2 = (int)sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     sprybbax = sprybba;
                  } else {
                     i2 = 1;
                     sprybbax = sprybba;
                  }

                  sprvkjax = new sprvkja(
                     i2,
                     (int)sprybbax.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0
                        ? (int)sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                        : 1
                  );
                  sprvkja sprvkjaxx = sprvkjax;
                  sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkjax).spr_u2557__u232E__uFEFF__u2014_/* $VF was: spr╗⌮﻿— */(sprvkjaxxx, 0.0F, 0.0F, sprybba.spr_u2534__u2026_/* $VF was: spr┴… */(), 2);
                  sprpdja sprpdjaxx;
                  sprvkjax.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(sprpdjaxx = new sprpdja(), sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
                  sprson sprson = new sprson(
                     sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2528__u2502_/* $VF was: spr┨│ */(),
                     sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u252F__u2013_/* $VF was: spr┯– */(),
                     sprpdjaxx.spr_u2584__u222B_/* $VF was: spr▄∫ */()
                  );
                  sprmrn axxxxxx = new sprmrn();
                  sprmgba = sprmgba;
                  axxxxxx.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprson);
                  axxxxxx.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
                  this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(axxxxxx);
                  sprpdjaxx.dispose();
                  sprvkjaxx.dispose();
                  sprocba.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                  sprvkjaxxx.dispose();
               }
               break label232;
            }

            if (((sprdtz)this).spr_u00A9_ == FileFormat.OFD
               && sprybba != null
               && sprybba.spr_u2583_/* $VF was: spr▃ */() == sprbhba.spr_u201C_
               && sprxln.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size() < 2) {
               if (sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0.0F
                  || sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == 0.0F) {
                  return;
               }

               PictureFillFormat picturefillformat = null;
               int l;
               int k1 = l = 0;

               while (true) {
                  if (k1 >= sprybba.spr_u2156__u322E__u20DE_/* $VF was: spr⅖㈮⃞ */().length) {
                     break;
                  }

                  if (sprybba.spr_u2156__u322E__u20DE_/* $VF was: spr⅖㈮⃞ */()[l] instanceof PictureFillFormat) {
                     picturefillformat = (PictureFillFormat)sprybba.spr_u2156__u322E__u20DE_/* $VF was: spr⅖㈮⃞ */()[l];
                     break;
                  }

                  if (sprybba.spr_u2156__u322E__u20DE_/* $VF was: spr⅖㈮⃞ */()[l] instanceof FillFormat
                     && ((FillFormat)sprybba.spr_u2156__u322E__u20DE_/* $VF was: spr⅖㈮⃞ */()[l]).getFillType() == FillFormatType.PICTURE) {
                     picturefillformat = ((FillFormat)sprybba.spr_u2156__u322E__u20DE_/* $VF was: spr⅖㈮⃞ */()[l]).getPictureFill();
                     break;
                  }

                  k1 = ++l;
               }

               if (picturefillformat != null) {
                  double d3 = picturefillformat.spr_u201C__u253A_/* $VF was: spr“┺ */() / 100.0F;
                  double axxxxxx = picturefillformat.spr_u251A__u2539_/* $VF was: spr┚┹ */() / 100.0F;
                  double axxxxxxx = picturefillformat.spr_u2013__u253A_/* $VF was: spr–┺ */() / 100.0F;
                  double axxxxxxxx = picturefillformat.spr_u2557__u253A_/* $VF was: spr╗┺ */() / 100.0F;
                  byte[] axxxxxxxxx;
                  double d4;
                  if ((axxxxxxxxx = sprybba.spr_u2013__u2508_/* $VF was: spr–┈ */()) != null && !spruzaa.spr_u2026_.contains(sprjvaa.spr_u25CF__u2528_/* $VF was: spr●┨ */(axxxxxxxxx))) {
                     if (sprybba.spr_u2523__u00A7_/* $VF was: spr┣§ */() instanceof sprznja) {
                        axxxxxxxxx = sprzyaa.spr_u25D0__u25A5_/* $VF was: spr◐▥ */(
                           (sprznja)sprybba.spr_u2523__u00A7_/* $VF was: spr┣§ */(),
                           new sprphja(
                              sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                              sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                           ),
                           true
                        );
                     }

                     d4 = d3;
                  } else {
                     sprpdja sprpdja = new sprpdja();
                     sprybba.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(sprpdja, sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
                     axxxxxxxxx = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
                     sprpdja.dispose();
                     d4 = d3;
                  }

                  if (d4 > 0.0 || axxxxxx > 0.0 || axxxxxxx > 0.0 || axxxxxxxx > 0.0) {
                     if (sprybba.spr_u2523__u00A7_/* $VF was: spr┣§ */() != null) {
                        axxxxxxxxx = this.spr_u2579__u25A0_/* $VF was: spr╹■ */(sprybba.spr_u2523__u00A7_/* $VF was: spr┣§ */(), d3, axxxxxx, axxxxxxx, axxxxxxxx);
                     } else if (axxxxxxxxx != null) {
                        axxxxxxxxx = this.spr_u2579__u25A0_/* $VF was: spr╹■ */(sprgmja.spr_u2524__u2328_/* $VF was: spr┤⌨ */(axxxxxxxxx), d3, axxxxxx, axxxxxxx, axxxxxxxx);
                     }
                  }

                  sprson sprson = new sprson(
                     sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2528__u2502_/* $VF was: spr┨│ */(),
                     sprybba.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u252F__u2013_/* $VF was: spr┯– */(),
                     axxxxxxxxx
                  );
                  sprmrn axxxxxxxxxx = new sprmrn();
                  axxxxxxxxxx.spr_u258B__u2508_/* $VF was: spr▋┈ */(sprxln);
                  axxxxxxxxxx.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
                  axxxxxxxxxx.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprson);
                  this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(axxxxxxxxxx);
               }
            } else {
               this.spr_u2046_ = sprybba.spr_u2026__u322D__u20DF_/* $VF was: spr…㈭⃟ */();
               a = true;
            }
         }

         sprmgba = sprmgba;
      }

      if (sprmgba != null && sprmgba.spr_u215E__u322E__u20DE_/* $VF was: spr⅞㈮⃞ */()) {
         try {
            this.spr_uFE3B_ = sprmgba.spr_u2588__u322E__u20DE_/* $VF was: spr█㈮⃞ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         i = true;
      }

      if (i
         && (
            sprmgba.spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u2540_/* $VF was: spr╀ */() > 0
               || sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */() != spreiba.spr_u00B6_
               || sprmgba.spr_u2524__u2539_/* $VF was: spr┤┹ */() != spreiba.spr_u00B6_
         )) {
         sprwsz sprwsz;
         if (sprmgba.spr_u2524__u2539_/* $VF was: spr┤┹ */().spr_u2540_/* $VF was: spr╀ */() <= 0 && sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */().spr_u2540_/* $VF was: spr╀ */() <= 0) {
            sprxln.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
            sprwsz = this;
         } else {
            sprwsz = this;
            this.spr_u2591__u25A0_/* $VF was: spr░■ */(this.spr_uFE3B_, sprxln, sprmgba);
            this.spr_uFE3B_.spr_u2504__u2527_/* $VF was: spr┄┧ */(16);
            this.spr_uFE3B_.spr_u257C__u2520_/* $VF was: spr╼┠ */(16);
         }

         sprwsz.spr_u2593__u25A0_/* $VF was: spr▓■ */(sprxln, this.spr_uFE3B_, sprmgba.spr_u253F__u00A7_/* $VF was: spr┿§ */());
      } else {
         this.spr_u251D__u25A0_/* $VF was: spr┝■ */(sprxln, i, a, ax);
      }
   }

   @Override
   public void spr_u2586__u25A0_/* $VF was: spr▆■ */(sprqgp sprqgp) {
      this.spr_u00AE_ = sprqgp.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      this.spr_u257B__u25A1_/* $VF was: spr╻□ */();
   }

   public sprafba spr_u252B__u25A0_/* $VF was: spr┫■ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2507__u25A1_/* $VF was: spr┇□ */(String s, sprgeja sprgeja, spreoaa spreoaa) throws sprdqs {
      sprgpaa sprgpaa;
      String s2;
      label158: {
         sprgpaa = spreoaa.spr_u2517__u3180_/* $VF was: spr┗ㆀ */();
         int a;
         if (!this.spr_u00A7_ || sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u222E__u2510_/* $VF was: spr∮┐ */()) {
            for (int k3 = a = 0; k3 < s.length(); k3 = ++a) {
               if (s.charAt(a) == 8205 || s.charAt(a) == 8237 || s.charAt(a) == 8238 || s.charAt(a) == 8236) {
                  StringBuilder stringbuilder = new StringBuilder();

                  int ax;
                  for (int k2 = ax = 0; k2 < s.length(); k2 = ++ax) {
                     if (s.charAt(ax) != 8205 && s.charAt(ax) != 8237 && s.charAt(ax) != 8238 && s.charAt(ax) != 8236) {
                        stringbuilder.append(s.charAt(ax));
                     }
                  }

                  s2 = s = stringbuilder.toString();
                  break label158;
               }
            }
         }

         s2 = s;
      }

      if (s2.length() > 0
         && s.equals(" ")
         && spreoaa.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */()
         && spreoaa.spr_u2550__u25A2_/* $VF was: spr═▢ */()
         && sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ww_dZ%ck_fYaS").equals(spreoaa.spr_u215A__u00A9_/* $VF was: spr⅚© */())) {
         spreoaa.spr_u2553__u250E_/* $VF was: spr╓┎ */("Arial Unicode MS");
      }

      sprmqja sprmqjaxx = spreoaa.spr_u2518__u25A2_/* $VF was: spr┘▢ */();
      if (spreoaa.spr_u3181__u25A4_/* $VF was: sprㆁ▤ */() != null) {
         spricja spricja = null;

         label119: {
            try {
               spricja = spreoaa.spr_u3181__u25A4_/* $VF was: sprㆁ▤ */().spr_u2122__u322D__u20DF_/* $VF was: spr™㈭⃟ */();
            } catch (Exception exception) {
               spricja = spricja;
               exception.printStackTrace();
               break label119;
            }

            spricja = spricja;
         }

         if (spricja instanceof sprpgja) {
            sprmqjaxx = ((sprpgja)spricja).spr_u224C__u00B6_/* $VF was: spr≌¶ */();
         }

         if (spricja instanceof sprwuja) {
            sprwuja sprwuja = (sprwuja)spricja;
            int k = 0;
            int l = 0;
            int i1 = 0;
            int j1 = 0;
            if (sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */() == null) {
               int a;
               for (int l2 = a = 0; l2 < sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */().length; l2 = a) {
                  k += sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */()[a].spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */();
                  l += sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */()[a].spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
                  i1 += sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */()[a].spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
                  sprmqja sprmqjax = sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */()[a];
                  a++;
                  j1 += sprmqjax.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
               }

               if (sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */().length > 0) {
                  k /= sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */().length;
                  l /= sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */().length;
                  i1 /= sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */().length;
                  j1 /= sprwuja.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */().length;
               }

               sprmqjaxx = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(k, l, i1, j1);
            } else {
               int j2;
               for (int i3 = j2 = 0; i3 < sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */().length; i3 = j2) {
                  k += sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */()[j2].spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */();
                  l += sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */()[j2].spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
                  i1 += sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */()[j2].spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
                  sprmqja sprmqjax = sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */()[j2];
                  j2++;
                  j1 += sprmqjax.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
               }

               if (sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */().length > 0) {
                  k /= sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */().length;
                  l /= sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */().length;
                  i1 /= sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */().length;
                  j1 /= sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */().length;
               }

               sprmqjaxx = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(k, l, i1, j1);
            }
         }
      } else {
         sprgpja.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u001c*\u001c "));
      }

      float f = spreoaa.spr_u258D__u2513_/* $VF was: spr▍┓ */() / 100.0F;
      sprsuja sprsujax;
      sprsuja sprsujax__local846_15 = sprsujax = sprgeja.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      sprsujax__local846_15.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsujax__local846_15.spr_u3181_() - spreoaa.spr_u3028__u3180_() * f);
      if (spreoaa.spr_u258A__u25A2_/* $VF was: spr▊▢ */() && this.spr_u203C_) {
         this.spr_u2021__u25A1_/* $VF was: spr‡□ */(spreoaa, sprgpaa, s, sprsujax__local846_15.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      } else if (spreoaa.spr_u2542__u3180_/* $VF was: spr╂ㆀ */()) {
      }

      int l1 = 0;
      if (spreoaa.spr_u2517__u25A2_/* $VF was: spr┗▢ */()) {
         l1 = 8;
      }

      if (spreoaa.spr_u21C7__u3181_/* $VF was: spr⇇ㆁ */().spr_u2540_/* $VF was: spr╀ */() > TextStrikethroughType.NONE.getValue()) {
         l1 |= 16;
      }

      if (spreoaa.spr_u215B__u00AC_/* $VF was: spr⅛¬ */() != 0.0F) {
         char[] achar = s.toCharArray();

         int i2;
         for (int j3 = i2 = 0; j3 < achar.length; j3 = i2) {
            String s1 = String.valueOf(achar[i2]);
            this.spr_u2587__u25A0_/* $VF was: spr▇■ */(
               sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */(),
               spreoaa.spr_u3181__u25A4_/* $VF was: sprㆁ▤ */(),
               spreoaa.spr_u2544__u3180_/* $VF was: spr╄ㆀ */(),
               l1,
               sprmqjaxx,
               sprsujax__local846_15.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               s1,
               0.0F
            );
            sprphja sprphja = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */(), s1);
            float f1 = sprsujax__local846_15.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            i2++;
            sprsujax__local846_15.spr_u25A0__u253F_/* $VF was: spr■┿ */(f1 + spreoaa.spr_u215B__u00AC_/* $VF was: spr⅛¬ */());
         }
      } else {
         this.spr_u2587__u25A0_/* $VF was: spr▇■ */(
            sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */(),
            spreoaa.spr_u3181__u25A4_/* $VF was: sprㆁ▤ */(),
            spreoaa.spr_u2544__u3180_/* $VF was: spr╄ㆀ */(),
            l1,
            sprmqjaxx,
            sprsujax__local846_15,
            s,
            spreoaa.spr_u215B__u00AC_/* $VF was: spr⅛¬ */()
         );
      }
   }

   @Override
   public void spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja sprgeja, sprmgba sprmgba, sprybba sprybba) {
      this.spr_u201C_ = sprgeja;
      boolean i = false;
      boolean a = false;
      if (sprybba != null && sprybba.spr_u2583_/* $VF was: spr▃ */() != sprbhba.spr_u00B6_) {
         try {
            this.spr_u2046_ = sprybba.spr_u2026__u322D__u20DF_/* $VF was: spr…㈭⃟ */();
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }

         a = true;
      }

      if (sprmgba != null && sprmgba.spr_u215E__u322E__u20DE_/* $VF was: spr⅞㈮⃞ */()) {
         try {
            this.spr_uFE3B_ = sprmgba.spr_u2588__u322E__u20DE_/* $VF was: spr█㈮⃞ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         i = true;
      }

      sprxln sprxln = com.spire.presentation.packages.sprxln.spr_u21A1__u250A_/* $VF was: spr↡┊ */(sprgeja);
      this.spr_u251C__u2515_/* $VF was: spr├┕ */(sprxln, i, a);
   }

   public void spr_u2593__u25A0_/* $VF was: spr▓■ */(sprxln sprxln, sprtbp sprtbp, sprqkba sprqkba) {
      sprsuja[] asprsuja = sprozq.spr_u2544__u2538_/* $VF was: spr╄┸ */(sprxln);
      sprsuja a = asprsuja[0];
      sprsuja ax = asprsuja[asprsuja.length - 1];
      float axx = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      float axxx;
      float f2 = (float)Math.sin(axxx = (float)Math.atan2(ax.spr_u3181_() - a.spr_u3181_(), axx));
      float axxxx = (float)Math.cos(axxx);
      if (sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0.0F) {
         sprtbp.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(1.0F);
      }

      if (sprqkba == sprqkba.spr_u2020_) {
         float f7 = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 3.0F;
         sprtbp sprtbpx;
         (sprtbpx = sprtbp.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */()).spr_u2339__u00AC_/* $VF was: spr⌹¬ */(f7);
         sprqgp sprqgpxxxxx = new sprqgp();
         sprqgpxxxxx.spr_u252F__u00A9_/* $VF was: spr┯© */(f7 * f2, -f7 * axxxx);
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(sprqgpxxxxx);
         this.spr_u253B__u25A1_/* $VF was: spr┻□ */(sprtbpx, sprtbp);
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
         sprqgp sprqgpx = new sprqgp();
         sprqgpx.spr_u252F__u00A9_/* $VF was: spr┯© */(2.0F * f7 * f2, 2.0F * f7 * axxxx);
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(sprqgpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      } else if (sprqkba == sprqkba.spr_u2026_) {
         float f6 = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 5.0F;
         sprtbp sprtbpx;
         (sprtbpx = sprtbp.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */()).spr_u2339__u00AC_/* $VF was: spr⌹¬ */(f6);
         sprqgp sprqgpxx = new sprqgp();
         sprqgpxx.spr_u252F__u00A9_/* $VF was: spr┯© */(-2.0F * f6 * f2, -2.0F * f6 * axxxx);
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(sprqgpxx);
         this.spr_u253B__u25A1_/* $VF was: spr┻□ */(sprtbpx, sprtbp);
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
         sprqgp sprqgpx = new sprqgp();
         sprqgpx.spr_u252F__u00A9_/* $VF was: spr┯© */(3.0F * f6 * f2, 3.0F * f6 * axxxx);
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(sprqgpx);
         sprtbpx.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(f6 * 3.0F);
         this.spr_u253B__u25A1_/* $VF was: spr┻□ */(sprtbpx, sprtbp);
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      } else if (sprqkba == sprqkba.spr_u201C_) {
         float f5 = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 5.0F;
         sprtbp sprtbpx;
         (sprtbpx = sprtbp.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */()).spr_u2339__u00AC_/* $VF was: spr⌹¬ */(f5 * 3.0F);
         sprqgp sprqgpxxxxxx = new sprqgp();
         sprqgpxxxxxx.spr_u252F__u00A9_/* $VF was: spr┯© */(-f5 * f2, -1.0F * f5 * axxxx);
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(sprqgpxxxxxx);
         this.spr_u253B__u25A1_/* $VF was: spr┻□ */(sprtbpx, sprtbp);
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
         sprqgp sprqgpx = new sprqgp();
         sprqgpx.spr_u252F__u00A9_/* $VF was: spr┯© */(3.0F * f5 * f2, 3.0F * f5 * axxxx);
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(sprqgpx);
         sprtbpx.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(f5);
         this.spr_u253B__u25A1_/* $VF was: spr┻□ */(sprtbpx, sprtbp);
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      } else if (sprqkba == sprqkba.spr_u00B6_) {
         float axxxxx = sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 6.0F;
         sprtbp sprtbpx = sprtbp.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         sprqgp axxxxxx = new sprqgp();
         axxxxxx.spr_u252F__u00A9_/* $VF was: spr┯© */(-2.5F * axxxxx * f2, -2.5F * axxxxx * axxxx);
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(axxxxxx);
         sprtbpx.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxxxx);
         this.spr_u253B__u25A1_/* $VF was: spr┻□ */(sprtbpx, sprtbp);
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
         sprqgp axxxxxxx = new sprqgp();
         axxxxxxx.spr_u252F__u00A9_/* $VF was: spr┯© */(2.5F * axxxxx * f2, 2.5F * axxxxx * axxxx);
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(axxxxxxx);
         sprtbpx.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxxxx * 2.0F);
         this.spr_u253B__u25A1_/* $VF was: spr┻□ */(sprtbpx, sprtbp);
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
         sprxln.spr_u250C__u00AC_/* $VF was: spr┌¬ */(axxxxxxx);
         sprtbpx.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxxxx);
         this.spr_u253B__u25A1_/* $VF was: spr┻□ */(sprtbpx, sprtbp);
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbpx);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      } else {
         sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtbp);
         this.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      }
   }

   @Override
   public void spr_u2510__u25A0_/* $VF was: spr┐■ */(sprhsaa sprhsaa, sprgeja sprgeja, sprgeja sprgeja2, sprqjba sprqjba) throws sprdqs {
      sprphja sprphja = new sprphja(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprmrn sprmrn = new sprmrn();
      byte[] abyte = this.spr_u252E__u25A1_/* $VF was: spr┮□ */(sprhsaa, sprphja);
      sprtqo sprtqo = sprqjba == null ? new sprtqo(0.0, 0.0, 0.0, 0.0) : sprqjba.spr_u222C__u2509_/* $VF was: spr∬┉ */();
      sprson sprson = new sprson(sprgeja.spr_u2528__u2502_/* $VF was: spr┨│ */(), sprgeja.spr_u252F__u2013_/* $VF was: spr┯– */(), abyte, sprtqo);
      sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprson);
      sprmrn.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      this.spr_u2021_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprmrn);
   }

   @Override
   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u215D__u2122_/* $VF was: spr⅝™ */();
      }

      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public void spr_u2541__u25A0_/* $VF was: spr╁■ */(sprvkja sprvkja, int i, int j) {
      sprphja sprphja = new sprphja(sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      spreen spreen = new sprpdja();
      sprvkja.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(spreen, sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
      byte[] abyte1 = new byte[(int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      byte[] a = abyte1;
      spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(a, 0, a.length);
      sprmrn sprmrn = new sprmrn();
      sprson sprson = new sprson(new sprsuja(i, j), sprphja, a);
      sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprson);
      sprmrn.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      this.spr_u2021_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprmrn);
   }

   @Override
   public float spr_u2500__u00B6_/* $VF was: spr─¶ */() {
      return this.spr_u2026_;
   }

   public static float spr_u2594__u25A0_/* $VF was: spr▔■ */(sprqgp sprqgp) {
      float a = sprqgp.spr_u254B__u2527_/* $VF was: spr╋┧ */();
      float f1 = sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */();
      float ax;
      if ((ax = (float)Math.sqrt(a * a + f1 * f1)) < 1.0E-6F) {
         return 0.0F;
      }

      float f3 = a / ax;
      return ((float)Math.atan2(f1 / ax, f3) * (180.0F / (float)Math.PI) + 360.0F) % 360.0F;
   }

   public void spr_u215C__u25A0_/* $VF was: spr⅜■ */(sprrar sprrar, sprgeja sprgeja, sprqjba sprqjba, sprsuja sprsuja, boolean i) {
      sprphja sprphja = new sprphja(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprmrn sprmrn = new sprmrn();
      byte[] abyte = this.spr_u201D__u25A1_/* $VF was: spr”□ */(sprrar, sprphja);
      sprtqo sprtqo = sprqjba == null ? new sprtqo(0.0, 0.0, 0.0, 0.0) : sprqjba.spr_u222C__u2509_/* $VF was: spr∬┉ */();
      sprson sprson = new sprson(sprgeja.spr_u2528__u2502_/* $VF was: spr┨│ */(), sprgeja.spr_u252F__u2013_/* $VF was: spr┯– */(), abyte, sprtqo);
      sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprson);
      sprmrn.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      this.spr_u2021_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprmrn);
   }

   public void spr_u2020__u00B6_/* $VF was: spr†¶ */(sprgmja sprgmja, int i, int j) {
      sprphja sprphja = new sprphja(sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      spreen spreen = new sprpdja();
      sprgmja.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(spreen, sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
      byte[] abyte1 = new byte[Integer.valueOf(String.valueOf(spreen.spr_u2031__u2013_/* $VF was: spr‱– */()))];
      boolean flag = true;
      byte[] a = abyte1;
      spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(a, 0, a.length);
      sprmrn sprmrn = new sprmrn();
      sprson sprson = new sprson(new sprsuja(i, j), sprphja, a);
      sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprson);
      sprmrn.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u21A1__u25A1_/* $VF was: spr↡□ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      this.spr_u2021_.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprmrn);
   }

   public sprmrn spr_u2510__u25A1_/* $VF was: spr┐□ */() {
      return this.spr_u2021_;
   }

      public static com.spire.presentation.packages.sprmrn spr_u2533__u25A0_(com.spire.presentation.packages.sprthn arg0, com.spire.presentation.packages.sprtbp arg1, com.spire.presentation.packages.sprpln arg2) {
      com.spire.presentation.packages.sprmrn recoveredValue1 = new com.spire.presentation.packages.sprmrn();
      com.spire.presentation.packages.sprmrn recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprhhp recoveredValue3 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
      com.spire.presentation.packages.sprfzo recoveredValue4 = ((com.spire.presentation.packages.sprhhp)(recoveredValue3)).spr_u251E__u2510_();
      com.spire.presentation.packages.sprfzo recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprvqo recoveredValue6 = ((com.spire.presentation.packages.sprfzo)(recoveredValue4)).spr_u00AC__u2524_((boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprvqo recoveredValue7 = recoveredValue6;
      java.util.HashMap recoveredValue9 = new java.util.HashMap();
      java.util.HashMap recoveredValue10 = recoveredValue9;
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2523__u00AC_();
      char[] recoveredValue12 = ((java.lang.String)(recoveredValue11)).toCharArray();
      char[] recoveredValue13 = recoveredValue12;
      char[] recoveredValue14 = recoveredValue12;
      int recoveredValue15 = recoveredValue14.length;
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = 0;
      int recoveredValue18 = (int)(recoveredValue17);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         if (recoveredValue19 >= recoveredValue16) {
            com.spire.presentation.packages.sprrpp recoveredValue21 = ((com.spire.presentation.packages.sprvqo)(recoveredValue7)).spr_u2517__u251D_((com.spire.presentation.packages.sprqt)(null));
            com.spire.presentation.packages.sprrpp recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprsuja recoveredValue23 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
            float recoveredValue24 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
            float recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprsuja recoveredValue26 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u2505__u2509_();
            float recoveredValue27 = ((com.spire.presentation.packages.sprsuja)(recoveredValue26)).spr_u3181_();
            float recoveredValue28 = recoveredValue27;
            char[] recoveredValue29 = recoveredValue13;
            int recoveredValue30 = recoveredValue13.length;
            int recoveredValue31 = recoveredValue30;
            int recoveredValue32 = 0;
            float recoveredValue33 = (float)(recoveredValue25);
            int recoveredValue34 = (int)(recoveredValue32);
            int recoveredValue35 = (int)(0);
            looprecoveredValue36: while (true) {
               if (recoveredValue35 >= recoveredValue31) {
                  return (com.spire.presentation.packages.sprmrn)(recoveredValue2);
               } else {
                  char recoveredValue37 = recoveredValue29[recoveredValue34];
                  char recoveredValue38 = recoveredValue37;
                  joinrecoveredValue39: {
            if (recoveredValue37 == 32) {
                     
                     break joinrecoveredValue39;
                  } else {
                     java.lang.Character recoveredValue41 = java.lang.Character.valueOf((char)(recoveredValue38));
                     java.lang.Object recoveredValue42 = ((java.util.HashMap)(recoveredValue10)).get((java.lang.Object)(recoveredValue41));
                     java.lang.Integer recoveredValue43 = (java.lang.Integer)((java.lang.Object)(recoveredValue42));
                     int recoveredValue44 = ((java.lang.Integer)(recoveredValue43)).intValue();
                     int recoveredValue45 = ((com.spire.presentation.packages.sprvqo)(recoveredValue7)).spr_u2018__u2525_((int)(recoveredValue44));
                     int recoveredValue46 = recoveredValue45;
                     java.lang.Object recoveredValue47 = ((com.spire.presentation.packages.sprrpp)(recoveredValue22)).spr_u2534_((int)(recoveredValue46));
                     com.spire.presentation.packages.sprexo recoveredValue48 = (com.spire.presentation.packages.sprexo)((java.lang.Object)(recoveredValue47));
                     com.spire.presentation.packages.sprxln recoveredValue49 = ((com.spire.presentation.packages.sprexo)(recoveredValue48)).spr_u233C__u224B_();
                     com.spire.presentation.packages.sprxln recoveredValue50 = recoveredValue49;
                     com.spire.presentation.packages.sprhhp recoveredValue51 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                     float recoveredValue52 = ((com.spire.presentation.packages.sprhhp)(recoveredValue51)).spr_u00AC__u2519_();
                     com.spire.presentation.packages.sprwsz.spr_u222D__u251F_((com.spire.presentation.packages.sprxln)(recoveredValue50), (float)(recoveredValue52));
                     com.spire.presentation.packages.sprwsz.spr_u2580__u25A0_((com.spire.presentation.packages.sprxln)(recoveredValue50), (float)(recoveredValue33), (float)(recoveredValue28));
                     joinrecoveredValue53: {
               if (arg1 == null) {
                        ((com.spire.presentation.packages.sprxln)(recoveredValue50)).spr_u3028__u2508_((com.spire.presentation.packages.sprtbp)(arg1));
                        
                        break joinrecoveredValue53;
                     } else {
                        com.spire.presentation.packages.sprpln recoveredValue55 = ((com.spire.presentation.packages.sprtbp)(arg1)).spr_u2120__u2013_();
                        if (recoveredValue55 == null) {
                           ((com.spire.presentation.packages.sprxln)(recoveredValue50)).spr_u3028__u2508_((com.spire.presentation.packages.sprtbp)(arg1));
                           
                           break joinrecoveredValue53;
                        } else {
                           com.spire.presentation.packages.sprpln recoveredValue57 = ((com.spire.presentation.packages.sprtbp)(arg1)).spr_u2120__u2013_();
                           int recoveredValue58 = ((com.spire.presentation.packages.sprpln)(recoveredValue57)).spr_u2449__u250A_();
                           if (recoveredValue58 != 0) {
                              ((com.spire.presentation.packages.sprxln)(recoveredValue50)).spr_u3028__u2508_((com.spire.presentation.packages.sprtbp)(arg1));
                              
                              break joinrecoveredValue53;
                           } else {
                              com.spire.presentation.packages.sprwbp recoveredValue60 = ((com.spire.presentation.packages.sprtbp)(arg1)).spr_u224C__u00B6_();
                              int recoveredValue61 = ((com.spire.presentation.packages.sprwbp)(recoveredValue60)).spr_u2026__u00A9_();
                              if (recoveredValue61 == 0) {
                                 
                                 break joinrecoveredValue53;
                              } else {
                                 ((com.spire.presentation.packages.sprxln)(recoveredValue50)).spr_u3028__u2508_((com.spire.presentation.packages.sprtbp)(arg1));
                                 
                                 break joinrecoveredValue53;
                              }
                           }
                        }
                     }
                     }
                     ((com.spire.presentation.packages.sprxln)(recoveredValue50)).spr_u2502__u2013_((com.spire.presentation.packages.sprpln)(arg2));
                     int recoveredValue64 = ((com.spire.presentation.packages.sprmrn)(recoveredValue2)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue50));
                     
                     break joinrecoveredValue39;
                  }
                  }
                  java.lang.String recoveredValue66 = java.lang.String.valueOf((char)(recoveredValue38));
                  com.spire.presentation.packages.sprhhp recoveredValue67 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u250B__u00AC_();
                  float recoveredValue68 = ((com.spire.presentation.packages.sprhhp)(recoveredValue67)).spr_u00AC__u2519_();
                  float recoveredValue69 = ((com.spire.presentation.packages.sprfzo)(recoveredValue5)).spr_u253D__u00A9_((java.lang.String)(recoveredValue66), (float)(recoveredValue68));
                  float recoveredValue70 = (recoveredValue33 + recoveredValue69);
                  float recoveredValue71 = recoveredValue70;
                  int recoveredValue72 = recoveredValue34 + (1);
                  float recoveredValue73 = ((com.spire.presentation.packages.sprthn)(arg0)).spr_u00AE__u2509_();
                  float recoveredValue74 = (recoveredValue70 + recoveredValue73);
                  float recoveredValue75 = recoveredValue74;
                  float recoveredValue76 = (float)(recoveredValue75);
                  int recoveredValue77 = (int)(recoveredValue72);
                  int recoveredValue78 = (int)(recoveredValue72);
                  recoveredValue33 = recoveredValue76;
                  recoveredValue34 = recoveredValue77;
                  recoveredValue35 = recoveredValue78;
                  continue looprecoveredValue36;
               }
            }
         } else {
            char recoveredValue79 = recoveredValue14[recoveredValue18];
            char recoveredValue80 = recoveredValue79;
            com.spire.presentation.packages.sprzwo recoveredValue81 = ((com.spire.presentation.packages.sprfzo)(recoveredValue5)).spr_u2440__u2506_();
            com.spire.presentation.packages.sprivo recoveredValue82 = ((com.spire.presentation.packages.sprzwo)(recoveredValue81)).spr_u2555__u2524_((int)(recoveredValue80));
            int recoveredValue83 = ((com.spire.presentation.packages.sprivo)(recoveredValue82)).spr_u2520__u2507_();
            int recoveredValue84 = recoveredValue83;
            java.lang.Character recoveredValue85 = java.lang.Character.valueOf((char)(recoveredValue80));
            boolean recoveredValue86 = ((java.util.HashMap)(recoveredValue10)).containsKey((java.lang.Object)(recoveredValue85));
            joinrecoveredValue87: {
      if ((recoveredValue86 ? 1 : 0) != 0) {
               
               break joinrecoveredValue87;
            } else {
               java.lang.Character recoveredValue89 = java.lang.Character.valueOf((char)(recoveredValue80));
               java.lang.Integer recoveredValue90 = java.lang.Integer.valueOf((int)(recoveredValue84));
               java.lang.Object recoveredValue91 = ((java.util.HashMap)(recoveredValue10)).put((java.lang.Object)(recoveredValue89), (java.lang.Object)(recoveredValue90));
               
               break joinrecoveredValue87;
            }
            }
            int recoveredValue93 = recoveredValue18 + (1);
            int recoveredValue94 = ((com.spire.presentation.packages.sprvqo)(recoveredValue7)).spr_u2018__u2525_((int)(recoveredValue84));
            int recoveredValue95 = (int)(recoveredValue93);
            int recoveredValue96 = (int)(recoveredValue93);
            recoveredValue18 = recoveredValue95;
            recoveredValue19 = recoveredValue96;
            continue looprecoveredValue20;
         }
      }
   }


   @Override
   public sprqgp spr_u21A1__u25A1_/* $VF was: spr↡□ */() {
      return this.spr_u00AE_;
   }

   private static void spr_u2153__u25A0_(com.spire.presentation.packages.sprlsn arg0, com.spire.presentation.packages.sprsuja arg1, boolean arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlsn)(arg0)).spr_u2593__u00AC_();
      if (recoveredValue0 != 0) {
         if ((arg2 ? 1 : 0) == 0) {
            int recoveredValue1 = ((com.spire.presentation.packages.sprlsn)(arg0)).spr_u2593__u00AC_();
            int recoveredValue2 = (recoveredValue1 - 1);
            com.spire.presentation.packages.sprvjn recoveredValue3 = ((com.spire.presentation.packages.sprlsn)(arg0)).spr_u2534_((int)(recoveredValue2));
            com.spire.presentation.packages.sprvjn recoveredValue4 = recoveredValue3;
            boolean recoveredValue5 = (recoveredValue3 instanceof com.spire.presentation.packages.sprfqn);
            if ((recoveredValue5 ? 1 : 0) == 0) {
               boolean recoveredValue6 = (recoveredValue4 instanceof com.spire.presentation.packages.sprxnn);
               if ((recoveredValue6 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprxnn recoveredValue7 = (com.spire.presentation.packages.sprxnn)(recoveredValue4);
                  com.spire.presentation.packages.sprxnn recoveredValue8 = recoveredValue7;
                  if ((arg2 ? 1 : 0) == 0) {
                     ((com.spire.presentation.packages.sprxnn)(recoveredValue8)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(arg1));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprxnn)(recoveredValue8)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(arg1));
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprfqn recoveredValue9 = (com.spire.presentation.packages.sprfqn)(recoveredValue4);
               com.spire.presentation.packages.sprfqn recoveredValue10 = recoveredValue9;
               com.spire.presentation.packages.sprktp recoveredValue11 = ((com.spire.presentation.packages.sprfqn)(recoveredValue9)).spr_u2593__u00A7_();
               int recoveredValue12 = ((com.spire.presentation.packages.sprktp)(recoveredValue11)).spr_u2593__u00AC_();
               if (recoveredValue12 != 0) {
                  com.spire.presentation.packages.sprktp recoveredValue13 = ((com.spire.presentation.packages.sprfqn)(recoveredValue10)).spr_u2593__u00A7_();
                  if ((arg2 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprktp recoveredValue14 = ((com.spire.presentation.packages.sprfqn)(recoveredValue10)).spr_u2593__u00A7_();
                     int recoveredValue15 = ((com.spire.presentation.packages.sprktp)(recoveredValue14)).spr_u2593__u00AC_();
                     int recoveredValue16 = (recoveredValue15 - 1);
                     ((com.spire.presentation.packages.sprktp)(recoveredValue13)).spr_u2513__u2521_((int)(recoveredValue16), (com.spire.presentation.packages.sprsuja)(arg1));
                     boolean recoveredValue17 = (recoveredValue4 instanceof com.spire.presentation.packages.sprxnn);
                     if ((recoveredValue17 ? 1 : 0) == 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprxnn recoveredValue18 = (com.spire.presentation.packages.sprxnn)(recoveredValue4);
                        com.spire.presentation.packages.sprxnn recoveredValue19 = recoveredValue18;
                        if ((arg2 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprxnn)(recoveredValue19)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(arg1));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprxnn)(recoveredValue19)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(arg1));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.packages.sprktp)(recoveredValue13)).spr_u2513__u2521_((int)(0), (com.spire.presentation.packages.sprsuja)(arg1));
                     boolean recoveredValue20 = (recoveredValue4 instanceof com.spire.presentation.packages.sprxnn);
                     if ((recoveredValue20 ? 1 : 0) == 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprxnn recoveredValue21 = (com.spire.presentation.packages.sprxnn)(recoveredValue4);
                        com.spire.presentation.packages.sprxnn recoveredValue22 = recoveredValue21;
                        if ((arg2 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprxnn)(recoveredValue22)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(arg1));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprxnn)(recoveredValue22)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(arg1));
                           return;
                        }
                     }
                  }
               } else {
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprvjn recoveredValue23 = ((com.spire.presentation.packages.sprlsn)(arg0)).spr_u2534_((int)(0));
            com.spire.presentation.packages.sprvjn recoveredValue24 = recoveredValue23;
            boolean recoveredValue25 = (recoveredValue23 instanceof com.spire.presentation.packages.sprfqn);
            if ((recoveredValue25 ? 1 : 0) == 0) {
               boolean recoveredValue26 = (recoveredValue24 instanceof com.spire.presentation.packages.sprxnn);
               if ((recoveredValue26 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprxnn recoveredValue27 = (com.spire.presentation.packages.sprxnn)(recoveredValue24);
                  com.spire.presentation.packages.sprxnn recoveredValue28 = recoveredValue27;
                  if ((arg2 ? 1 : 0) == 0) {
                     ((com.spire.presentation.packages.sprxnn)(recoveredValue28)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(arg1));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprxnn)(recoveredValue28)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(arg1));
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprfqn recoveredValue29 = (com.spire.presentation.packages.sprfqn)(recoveredValue24);
               com.spire.presentation.packages.sprfqn recoveredValue30 = recoveredValue29;
               com.spire.presentation.packages.sprktp recoveredValue31 = ((com.spire.presentation.packages.sprfqn)(recoveredValue29)).spr_u2593__u00A7_();
               int recoveredValue32 = ((com.spire.presentation.packages.sprktp)(recoveredValue31)).spr_u2593__u00AC_();
               if (recoveredValue32 != 0) {
                  com.spire.presentation.packages.sprktp recoveredValue33 = ((com.spire.presentation.packages.sprfqn)(recoveredValue30)).spr_u2593__u00A7_();
                  if ((arg2 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprktp recoveredValue34 = ((com.spire.presentation.packages.sprfqn)(recoveredValue30)).spr_u2593__u00A7_();
                     int recoveredValue35 = ((com.spire.presentation.packages.sprktp)(recoveredValue34)).spr_u2593__u00AC_();
                     int recoveredValue36 = (recoveredValue35 - 1);
                     ((com.spire.presentation.packages.sprktp)(recoveredValue33)).spr_u2513__u2521_((int)(recoveredValue36), (com.spire.presentation.packages.sprsuja)(arg1));
                     boolean recoveredValue37 = (recoveredValue24 instanceof com.spire.presentation.packages.sprxnn);
                     if ((recoveredValue37 ? 1 : 0) == 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprxnn recoveredValue38 = (com.spire.presentation.packages.sprxnn)(recoveredValue24);
                        com.spire.presentation.packages.sprxnn recoveredValue39 = recoveredValue38;
                        if ((arg2 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprxnn)(recoveredValue39)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(arg1));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprxnn)(recoveredValue39)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(arg1));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.packages.sprktp)(recoveredValue33)).spr_u2513__u2521_((int)(0), (com.spire.presentation.packages.sprsuja)(arg1));
                     boolean recoveredValue40 = (recoveredValue24 instanceof com.spire.presentation.packages.sprxnn);
                     if ((recoveredValue40 ? 1 : 0) == 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprxnn recoveredValue41 = (com.spire.presentation.packages.sprxnn)(recoveredValue24);
                        com.spire.presentation.packages.sprxnn recoveredValue42 = recoveredValue41;
                        if ((arg2 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprxnn)(recoveredValue42)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(arg1));
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprxnn)(recoveredValue42)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(arg1));
                           return;
                        }
                     }
                  }
               } else {
                  return;
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2158__u25A0_(sprtbp pen, sprpln brush, sprsuja[] pointFs, float x, float y, boolean closed, sprxln path) {
      sprxln a = sprxln.spr_u257E__u2509_(pointFs, false, (boolean)closed);
      a.spr_u2502__u2013_(brush);
      sprxln var10000;
      if (path.spr_u322B__u20E1__u00AC_() != null) {
         var10000 = a;
         a.spr_u2595__u2508_(path.spr_u322B__u20E1__u00AC_().spr_u322E__u20DE__u2013_());
      } else {
         var10000 = a;
         a.spr_u2595__u2508_(new sprqgp());
      }

      var10000.spr_u322B__u20E1__u00AC_().spr_u2444__u2520_(x, y, 0);
      if (pen != null) {
         a.spr_u3028__u2508_(pen);
      }

      if (brush != null) {
         a.spr_u2502__u2013_(brush);
      }

      if (a.spr_u253F__u2509_() != null || a.spr_u2120__u2013_() != null) {
         this.spr_u2510__u25A1_().spr_u3181__u2509_(a);
      }

   }

   private void spr_u2528__u25A1_(sprtbp pen, sprpln brush, sprgeja rect, sprxln linePath) {
      sprxln a = new sprxln();
      sprozq.spr_u2159__u252C_(a, rect.spr_u2546__uFEFF__u2014_(), rect.spr_u3181_(), rect.spr_u222B__u00AC_(), rect.spr_u2525__uFEFF__u2014_());
      a.spr_u2595__u2508_(linePath.spr_u322B__u20E1__u00AC_().spr_u322E__u20DE__u2013_());
      if (pen != null) {
         a.spr_u3028__u2508_(pen);
      }

      if (brush != null) {
         a.spr_u2502__u2013_(brush);
      }

      if (a.spr_u253F__u2509_() != null || a.spr_u2120__u2013_() != null) {
         this.spr_u2510__u25A1_().spr_u3181__u2509_(a);
      }

   }

    private /* synthetic */ void spr_u2587__u25A0_(sprhhp drFont, sprybba fillParam, sprmgba lineParam, int textUnderlineType, sprmqja fontColor, sprsuja origin, String text, float charSpacing) {
        Object a;
        Object a2;
        sprybba sprybba2;
        Cloneable a3;
        sprpln a4;
        if ((textUnderlineType & 0x10) != 0) {
            drFont = sprhhp.spr_u2518__u2520_(drFont.spr_u2543__u250E_(), drFont.spr_u252F__u2013_(), drFont.spr_u2156__u00AE_() | 8);
        }
        sprphja a5 = sprmkba.spr_u2511__u322B__u20E1_(drFont, text);
        sprwbp a6 = new sprwbp(fontColor.spr_u2447__u2528_());
        sprwbp a7 = lineParam != null && lineParam.spr_u215E__u322E__u20DE_() ? new sprwbp(lineParam.spr_u25A9__u322D__u20DF_().spr_u2447__u2528_()) : sprwbp.spr_u2508_;
        sprthn a8 = new sprthn(drFont, a6, a7, origin, text, a5, charSpacing);
        sprpln sprpln2 = a4 = fillParam == null ? null : fillParam.spr_u2026__u322D__u20DF_();
        if (!(!this.spr_u00A7_ && (((Object)this.spr_u00A9_) != FileFormat.HTML || !this.spr_u00AC_) || a4 != null && (a4 instanceof sprgdp || a4 instanceof sprpip) || lineParam != null && lineParam.spr_u215E__u322E__u20DE_() && (lineParam.spr_u203C_ != null && lineParam.spr_u203C_.spr_u2583_() == sprbhba.spr_u203C_ || a8.spr_u224C__u00B6_() == null || a8.spr_u224C__u00B6_().spr_u2026__u00A9_() == 255))) {
            sprthn sprthn2;
            float a9 = 0.0f;
            if (spr_u2019_.equals(drFont.spr_u2543__u250E_()) || sprweaa.spr_u2156__u201C_("udZlTw_").equals(drFont.spr_u2543__u250E_()) || sprzhn.spr_u2156__u201C_("!,\u001f\r\u0017,").equals(drFont.spr_u251E__u2510_().spr_u215C__u251C_())) {
                sprthn sprthn3 = a8;
                sprthn2 = sprthn3;
                a3 = sprfdp.spr_u2524__u2520_(sprthn3.spr_u250B__u00AC_(), this.spr_u2022_);
                a9 = (float)((sprklja)a3).spr_u25A2__u00A9_().spr_u215A__u233B__uFEFF__u2014_(drFont.spr_u2156__u00AE_()) / (float)((sprklja)a3).spr_u25A2__u00A9_().spr_u2243__u233B__uFEFF__u2014_(drFont.spr_u2156__u00AE_()) * ((sprklja)a3).spr_u2525__uFEFF__u2014_() * 72.0f / 96.0f;
            } else {
                a9 = drFont.spr_u251E__u2510_().spr_u215A__u251D_(drFont.spr_u251E__u2510_().spr_u252F__u00AC_(), drFont.spr_u252F__u2013_());
                sprthn2 = a8;
            }
            sprthn2.spr_u257D__u2509_(new sprsuja(origin.spr_u2546__uFEFF__u2014_(), origin.spr_u3181_() + drFont.spr_u2550__u00AC_() - a9));
        }
        a8.spr_u00AC_ = textUnderlineType;
        a8.spr_u2595__u2508_(this.spr_u21A1__u25A1_().spr_u322E__u20DE__u2013_());
        if (fillParam.spr_u25A1__u322E__u20DE_()) {
            a8.spr_u322B__u20E1__u00AC_().spr_u250D__u2520_(-90.0f, new sprsuja(a8.spr_u2580__u2509_() + a8.spr_u252F__u2013_().spr_u222B__u00AC_() / 2.0f, a8.spr_u250E__u250A_() + a8.spr_u252F__u2013_().spr_u2525__uFEFF__u2014_() / 2.0f), 0);
        }
        if (this.spr_u2031_ != null && this.spr_u2031_.getAddress() != null) {
            sprsuja a9 = new sprsuja(a8.spr_u2505__u2509_().spr_u2546__uFEFF__u2014_(), a8.spr_u2505__u2509_().spr_u3181_() - a8.spr_u250B__u00AC_().spr_u2550__u00AC_());
            sprybba2 = fillParam;
            this.spr_u201C_ = new sprgeja(a9, a8.spr_u252F__u2013_());
            a8.spr_u2030__u2509_(this.spr_u2121__u25A0_(this.spr_u2031_));
        } else {
            if (this.spr_u2031_ != null) {
                sprsuja a10 = new sprsuja(a8.spr_u2505__u2509_().spr_u2546__uFEFF__u2014_(), a8.spr_u2505__u2509_().spr_u3181_() - a8.spr_u250B__u00AC_().spr_u2550__u00AC_());
                sprwsz sprwsz2 = this;
                sprwsz2.spr_u201C_ = new sprgeja(a10, a8.spr_u252F__u2013_());
                a3 = sprwsz2.spr_u2121__u25A0_(sprwsz2.spr_u2031_);
                a8.spr_u2030__u2509_((sprehn)a3);
                a2 = sprwsz2.spr_u2031_.getActionType();
                ISlide targetSlide = sprwsz2.spr_u2031_.getTargetSlide();
                if (a3 != null && ((sprehn)a3).spr_u2504__u21C7_() == null && a2 == HyperlinkActionType.GOTO_SLIDE && targetSlide != null) {
                    a8.spr_u2030__u2509_(new sprehn(this.spr_u201C_, new StringBuilder().insert(0, "#").append(targetSlide.getSlideNumber() - 1).append(sprweaa.spr_u2156__u201C_("Z\u0006Z\u0006")).toString()));
                }
                if (a3 != null && ((sprehn)a3).spr_u2504__u21C7_() == null && (a2 == HyperlinkActionType.GOTO_NEXT_SLIDE || a2 == HyperlinkActionType.GOTO_LAST_VIEWED_SLIDE || a2 == HyperlinkActionType.GOTO_LAST_SLIDE || a2 == HyperlinkActionType.GOTO_PREV_SLIDE)) {
                    a8.spr_u2030__u2509_(new sprehn(this.spr_u201C_, sprzhn.spr_u2156__u201C_("f-u-u")));
                }
            }
            sprybba2 = fillParam;
        }
        sprybba a11 = (sprybba)sprybba2.spr_u322E__u20DE__u2013_();
        a3 = a11.spr_u2026__u322D__u20DF_();
        if (lineParam != null && lineParam.spr_u215E__u322E__u20DE_() && (lineParam.spr_u203C_ != null && lineParam.spr_u203C_.spr_u2583_() == sprbhba.spr_u203C_ || a8.spr_u224C__u00B6_() == null || a8.spr_u224C__u00B6_().spr_u2026__u00A9_() == 255)) {
            a2 = this.spr_u21A1__u25A1_().spr_u322E__u20DE__u2013_();
            if (a4 instanceof sprgdp && (fillParam.spr_u2544__u322D__u20DF_() == 180 || fillParam.spr_u2544__u322D__u20DF_() % 360 == 0)) {
                sprthn sprthn4 = a8;
                float a12 = sprthn4.spr_u250E__u250A_();
                sprthn4.spr_u257D__u2509_(new sprsuja(a8.spr_u2505__u2509_().spr_u2546__uFEFF__u2014_(), a8.spr_u250B__u00AC_().spr_u2550__u00AC_()));
                ((sprqgp)a2).spr_u252F__u00A9_(0.0f, a12);
                sprpln a13 = a4;
                a11.spr_u2507__u2527_(new sprgeja(fillParam.spr_u2534__u2026_().spr_u2546__uFEFF__u2014_() + a8.spr_u2122__u2013_().spr_u2546__uFEFF__u2014_(), fillParam.spr_u2534__u2026_().spr_u3181_() + a8.spr_u2122__u2013_().spr_u3181_(), fillParam.spr_u2534__u2026_().spr_u222B__u00AC_(), a8.spr_u252F__u2013_().spr_u2525__uFEFF__u2014_()));
            }
            a = sprwsz.spr_u2533__u25A0_(a8, lineParam.spr_u2588__u322E__u20DE_(), (sprpln)a3);
            ((sprmrn)a).spr_u2595__u2508_((sprqgp)a2);
            this.spr_u2021_.spr_u3181__u2509_((sprvjn)a);
            return;
        }
        if (fillParam != null && (a4 instanceof sprgdp || a4 instanceof sprpip || a4 instanceof sprlrn)) {
            sprthn sprthn5 = a8;
            a2 = sprthn5.spr_u322B__u20E1__u00AC_().spr_u322E__u20DE__u2013_();
            if (sprthn5.spr_u250E__u250A_() < 0.0f && a4 instanceof sprgdp) {
                float a14 = a8.spr_u250E__u250A_();
                sprthn sprthn6 = a8;
                sprthn6.spr_u257D__u2509_(new sprsuja(sprthn6.spr_u2505__u2509_().spr_u2546__uFEFF__u2014_(), a8.spr_u250B__u00AC_().spr_u2550__u00AC_()));
                ((sprqgp)a2).spr_u252F__u00A9_(0.0f, a14);
            }
            if ((a = a4) instanceof sprgdp && (fillParam.spr_u2544__u322D__u20DF_() == 180 || fillParam.spr_u2544__u322D__u20DF_() % 360 == 0)) {
                a11.spr_u2507__u2527_(new sprgeja(fillParam.spr_u2534__u2026_().spr_u2546__uFEFF__u2014_() + a8.spr_u2122__u2013_().spr_u2546__uFEFF__u2014_(), fillParam.spr_u2534__u2026_().spr_u3181_() + a8.spr_u2122__u2013_().spr_u3181_(), fillParam.spr_u2534__u2026_().spr_u222B__u00AC_(), a8.spr_u252F__u2013_().spr_u2525__uFEFF__u2014_()));
            }
            sprmrn a13 = sprwsz.spr_u2533__u25A0_(a8, lineParam.spr_u2588__u322E__u20DE_(), (sprpln)a3);
            a13.spr_u2595__u2508_((sprqgp)a2);
            this.spr_u2021_.spr_u3181__u2509_(a13);
            return;
        }
        if (this.spr_u00A7_ && sprweaa.spr_u2156__u201C_("B|OupglWk\u001bH\u00072e").equals(drFont.spr_u2543__u250E_())) {
            sprthn sprthn7 = a8;
            sprthn7.spr_u257D__u2509_(origin);
            a2 = sprwsz.spr_u2533__u25A0_(sprthn7, lineParam.spr_u2588__u322E__u20DE_(), (sprpln)a3);
            ((sprmrn)a2).spr_u2595__u2508_(a8.spr_u322B__u20E1__u00AC_().spr_u322E__u20DE__u2013_());
            this.spr_u2021_.spr_u3181__u2509_((sprvjn)a2);
            return;
        }
        if (text != null && text.length() == 2 && sprtyaa.spr_u2535__u25A5_().containsKey(Character.valueOf(text.charAt(0))) && sprtyaa.spr_u2535__u25A5_().containsKey(Character.valueOf(text.charAt(1)))) {
            a2 = sprwsz.spr_u2509__u25A1_(a8, lineParam.spr_u2588__u322E__u20DE_(), fillParam.spr_u2026__u322D__u20DF_());
            sprwsz sprwsz3 = this;
            ((sprmrn)a2).spr_u2595__u2508_(sprwsz3.spr_u21A1__u25A1_().spr_u322E__u20DE__u2013_());
            sprwsz3.spr_u2021_.spr_u3181__u2509_((sprvjn)a2);
            return;
        }
        this.spr_u2021_.spr_u3181__u2509_(a8);
    }

   private sprehn spr_u2121__u25A0_(ClickHyperlink link) {
      sprehn a = null;
      switch (sprhuz.spr_u2031_[link.getActionType().ordinal()]) {
         case 1:
         case 2:
         case 3:

            if (link.getAddress() == null) {
               return a;
            } else {
               return link.getAddress() != null ? new sprehn(this.spr_u201C_, link.getAddress()) : new sprehn(this.spr_u201C_, "#");
            }
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            return new sprehn(this.spr_u201C_, "#");
         default:
            return a;
      }
   }

    private static /* synthetic */ boolean spr_u2553__u25A1_(int codePoint) {
        if (codePoint >= 127744 && codePoint <= 128511) {
            return true;
        }
        if (codePoint >= 128512 && codePoint <= 128591) {
            return true;
        }
        if (codePoint >= 128640 && codePoint <= 128767) {
            return true;
        }
        if (codePoint >= 129280 && codePoint <= 129535) {
            return true;
        }
        if (codePoint >= 129536 && codePoint <= 129647) {
            return true;
        }
        if (codePoint >= 129648 && codePoint <= 129791) {
            return true;
        }
        if (codePoint >= 127995 && codePoint <= 127999) {
            return true;
        }
        if (codePoint >= 127462 && codePoint <= 127487) {
            return true;
        }
        if (codePoint == 8205) {
            return true;
        }
        return codePoint == 65039;
    }


    private static /* synthetic */ sprmrn spr_u2509__u25A1_(sprthn glyphs, sprtbp pen, sprpln brush) {
        int a;
        char a2;
        int a3;
        sprmrn a4 = new sprmrn();
        sprthn sprthn2 = glyphs;
        sprfzo a5 = sprthn2.spr_u250B__u00AC_().spr_u251E__u2510_();
        sprvqo a6 = a5.spr_u00AC__u2524_(false);
        spralq a7 = new spralq();
        StringBuilder a8 = new StringBuilder();
        String a9 = sprthn2.spr_u2523__u00AC_();
        int n = a3 = 0;
        while (n < a9.length()) {
            a2 = a9.charAt(a3);
            a8.append(sprtyaa.spr_u2535__u25A5_().get(Character.valueOf(a2)));
            n = ++a3;
        }
        a9 = a8.toString();
        int n2 = a3 = 0;
        while (n2 < a9.length()) {
            a2 = a9.charAt(a3);
            int a10 = a5.spr_u2440__u2506_().spr_u2555__u2524_(a2).spr_u2520__u2507_();
            if (!a7.spr_u2444__u00A9_(Character.valueOf(a2))) {
                a7.spr_u2545__u00AC_(Character.valueOf(a2), a10);
            }
            a6.spr_u2018__u2525_(a10);
            n2 = ++a3;
        }
        sprrpp a22 = a6.spr_u2517__u251D_(null);
        sprthn sprthn3 = glyphs;
        float a11 = sprthn3.spr_u2505__u2509_().spr_u2546__uFEFF__u2014_();
        float a12 = sprthn3.spr_u2505__u2509_().spr_u3181_();
        int n3 = a = 0;
        while (n3 < a9.length()) {
            char a13 = a9.charAt(a);
            if (a13 != ' ') {
                sprqgp a14;
                int a15 = a6.spr_u2018__u2525_((Integer)a7.get(Character.valueOf(a13)));
                sprxln a16 = ((sprexo)a22.spr_u2534_(a15)).spr_u233C__u224B_();
                sprwsz.spr_u222D__u251F_(a16, glyphs.spr_u250B__u00AC_().spr_u00AC__u2519_());
                sprqgp sprqgp2 = a14 = new sprqgp();
                if (a == 0) {
                    sprqgp2.spr_u2545__u2527_(0.41666666f, 1.0f, 1);
                } else {
                    sprqgp2.spr_u2545__u2527_(0.5833333f, 1.0f, 1);
                }
                new sprxwq(a14).spr_u2543__u2519_(a16);
                sprwsz.spr_u2580__u25A0_(a16, a11, a12);
                if (pen == null || pen.spr_u2120__u2013_() == null || pen.spr_u2120__u2013_().spr_u2449__u250A_() != 0 || pen.spr_u224C__u00B6_().spr_u2026__u00A9_() != 0) {
                    a16.spr_u3028__u2508_(pen);
                }
                a16.spr_u2502__u2013_(brush);
                a4.spr_u3181__u2509_(a16);
            }
            float f = a11;
            a11 = a == 0 ? f + a5.spr_u253D__u00A9_(String.valueOf(a13), glyphs.spr_u250B__u00AC_().spr_u00AC__u2519_()) / 12.0f * 5.0f : f + a5.spr_u253D__u00A9_(String.valueOf(a13), glyphs.spr_u250B__u00AC_().spr_u00AC__u2519_()) / 12.0f * 7.0f;
            n3 = ++a;
        }
        return a4;
    }

    private /* synthetic */ byte[] spr_u201D__u25A1_(sprrar image, sprphja imageSize) {
        byte[] a = new byte[]{};
        try {
            a = image.spr_u2541__u2539_();
        }
        catch (Exception a2) {
            a2.printStackTrace();
        }
        try {
            if (!"image/x-emf".equals(image.getContentType())) {
                if (!"image/x-wmf".equals(image.getContentType())) return sprwsz.spr_u251D__u25A1_(a, sprmqja.spr_u2579__u2527_(255, 255, 255, 255));
            }
            if (!this.spr_u203B_) return sprwsz.spr_u251D__u25A1_(a, sprmqja.spr_u2579__u2527_(255, 255, 255, 255));
            a = sprwsz.spr_u2592__u25A0_(a, imageSize);
            return sprwsz.spr_u251D__u25A1_(a, sprmqja.spr_u2579__u2527_(255, 255, 255, 255));
        }
        catch (Exception a3) {
            a3.printStackTrace();
        }
        return sprwsz.spr_u251D__u25A1_(a, sprmqja.spr_u2579__u2527_(255, 255, 255, 255));
    }


    private /* synthetic */ boolean spr_u2444__u25A1_(sprsuja[] points) {
        return points[0].spr_u3181_() == points[1].spr_u3181_() && points[1].spr_u2546__uFEFF__u2014_() == points[2].spr_u2546__uFEFF__u2014_() && points[2].spr_u3181_() == points[3].spr_u3181_() && points[3].spr_u2546__uFEFF__u2014_() == points[0].spr_u2546__uFEFF__u2014_();
    }


    private static /* synthetic */ byte[] spr_u251D__u25A1_(byte[] imageBytes, sprmqja transparentColor) {
        if (transparentColor != sprmqja.spr_u2031_) {
            sprpdja a;
            sprpdja a2 = new sprpdja(imageBytes);
            sprvkja a3 = new sprvkja(a2);
            a3.spr_u322F__u20E0__u233C__uFEFF__u2014_(transparentColor);
            if (a3.spr_u2518__u2517_().spr_u2590__u2157_().equals(sprclja.spr_u06E9__u233A__uFEFF__u2014_().spr_u2590__u2157_()) || a3.spr_u2518__u2517_().spr_u2590__u2157_().equals(sprclja.spr_u2158__u233A__uFEFF__u2014_().spr_u2590__u2157_()) || a3.spr_u2518__u2517_().spr_u2590__u2157_().equals(sprclja.spr_u250A__u233A__uFEFF__u2014_().spr_u2590__u2157_())) {
                sprcsaa.spr_u2589__u25A5_(a3, transparentColor, 99);
            }
            sprpdja sprpdja2 = a = new sprpdja();
            a3.spr_u2154__u233A__uFEFF__u2014_(a, sprclja.spr_u2590__u2339__uFEFF__u2014_());
            sprpdja2.spr_u25CF__u2501_(0L);
            a3.dispose();
            byte[] a4 = new byte[(int)sprpdja2.spr_u2031__u2013_()];
            sprpdja2.spr_u2586__u00AC_(a4, 0, a4.length);
            a.spr_u215C__u2501_(0L);
            return a4;
        }
        return imageBytes;
    }

    private static /* synthetic */ byte[] spr_u2592__u25A0_(byte[] imageBytes, sprphja imageSize) {
        sprphja a = new sprphja(imageSize.spr_u222B__u00AC_() / 8.0f, imageSize.spr_u2525__uFEFF__u2014_() / 8.0f);
        try {
            return sprzyaa.spr_u2447__u25A5_(imageBytes, a, true);
        }
        catch (Exception a2) {
            a2.printStackTrace();
            return imageBytes;
        }
    }

   private void spr_u251B__u25A1_(sprphja size) {
      float scaleX = size.spr_u222B__u00AC_() / this.spr_u201D_.spr_u222B__u00AC_();
      float scaleY = size.spr_u2525__uFEFF__u2014_() / this.spr_u201D_.spr_u2525__uFEFF__u2014_();
      this.spr_u2021_.spr_u2595__u2508_(new sprqgp(scaleX, 0.0F, 0.0F, scaleY, 0.0F, 0.0F));
   }

   private static boolean spr_u2550__u25A0_(char value) {
      return value >= '\uD83C' && value <= '\uD83F'
         || value >= '\u2600' && value <= '\u26FF'
         || value >= '\u2700' && value <= '\u27BF'
         || value >= '\u2B50' && value <= '\u2BFF';

   }

   private static void spr_u222D__u251F_(sprxln path, float sizePoints) {
      float factor = sizePoints / 20480.0F;
      sprqgp scale = new sprqgp();
      scale.spr_u2539__u2520_(factor, factor);
      spr_u2520__u25A1_(path, scale);
   }

   private static void spr_u2580__u25A0_(sprxln path, float dx, float dy) {
      sprqgp translation = new sprqgp();
      translation.spr_u252F__u00A9_(dx, dy);
      spr_u2520__u25A1_(path, translation);
   }

   private static void spr_u2520__u25A1_(sprxln path, sprqgp transform) {
      new sprxwq(transform).spr_u2543__u2519_(path);
   }

   private void spr_u251C__u2515_(sprxln path, boolean isStroke, boolean isFill) {
      spr_u251D__u25A0_(path, isStroke, isFill, 0);
   }

   private void spr_u251D__u25A0_(sprxln path, boolean isStroke, boolean isFill, int fillMode) {
      if (!isStroke && !isFill) return;
      path.spr_u3028__u2508_(isStroke ? this.spr_uFE3B_ : null);
      path.spr_u2502__u2013_(isFill ? this.spr_u2046_ : null);
      if (this.spr_u2018_ != null) {
         sprehn link = this.spr_u2121__u25A0_(this.spr_u2018_);
         if (link != null) {
            sprphja size = new sprphja(link.spr_u2339__u2509_().spr_u222B__u00AC_(), link.spr_u2339__u2509_().spr_u2525__uFEFF__u2014_());
            sprgpaa font = new sprgpaa(sprweaa.spr_u2156__u201C_("udZlTw_"), 13.5F, 0);
            sprhhp hyperlinkFont = sprigp.spr_u232C__u2527_().spr_u2544__u00A9_(font.spr_u25A2__u00A9_(), font.spr_u2594__u25A5_() * 1.3333334F, font.spr_u2156__u00AE_());
            this.spr_u250D__u25A0_(hyperlinkFont, new sprybba(sprmqja.spr_u252C__u25A1_()), new sprmgba(sprmqja.spr_u252C__u25A1_(), 10.0F), sprmqja.spr_u252C__u25A1_(), new sprsuja(0.0F, 0.0F), "", 0.0F, size);
         }
      }
      this.spr_u2018_ = null;
      path.spr_u222D__u2013_(fillMode);
      path.spr_u2595__u2508_(this.spr_u21A1__u25A1_().spr_u322E__u20DE__u2013_());
      this.spr_u2021_.spr_u3181__u2509_(path);
   }

   private void spr_u250D__u25A0_(sprhhp font, sprybba fill, sprmgba line, sprmqja fontColor, sprsuja origin, String text, float charSpacing, sprphja size) {
      sprthn shape = new sprthn(font, new sprwbp(fontColor.spr_u2447__u2528_()), sprwbp.spr_u2508_, origin, text, size, charSpacing);
      shape.spr_u2595__u2508_(this.spr_u21A1__u25A1_().spr_u322E__u20DE__u2013_());
      shape.spr_u257D__u2509_(origin);
      if (fill.spr_u25A1__u322E__u20DE_()) {
         shape.spr_u322B__u20E1__u00AC_().spr_u250D__u2520_(-90.0F, new sprsuja(shape.spr_u2580__u2509_() + shape.spr_u252F__u2013_().spr_u222B__u00AC_() / 2.0F, shape.spr_u250E__u250A_() + shape.spr_u252F__u2013_().spr_u2525__uFEFF__u2014_() / 2.0F), 0);
      }
      if (this.spr_u2018_ != null) shape.spr_u2030__u2509_(this.spr_u2121__u25A0_(this.spr_u2018_));
      this.spr_u2021_.spr_u3181__u2509_(shape);
   }

   private byte[] spr_u252E__u25A1_(sprhsaa image, sprphja imageSize) {
      byte[] data = new byte[0];
      try {
         data = image.spr_u2013__u2508_();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
      try {
         sprclja format = image.spr_u2525__u2506_();
         if (format != sprclja.spr_u25D1__u233A__uFEFF__u2014_() && format != sprclja.spr_u2155__u233A__uFEFF__u2014_()) {
            return spr_u251D__u25A1_(data, image.spr_u2554__u00A9_());
         }
         if (!this.spr_u203B_) {
            return spr_u251D__u25A1_(data, image.spr_u2554__u00A9_());
         }
         data = spr_u2592__u25A0_(data, imageSize);
         return spr_u251D__u25A1_(data, image.spr_u2554__u00A9_());
      } catch (Exception exception) {
         exception.printStackTrace();
      }
      return spr_u251D__u25A1_(data, image.spr_u2554__u00A9_());
   }

      private void spr_u2021__u25A1_(com.spire.presentation.packages.spreoaa arg0, com.spire.presentation.packages.sprgpaa arg1, java.lang.String arg2, com.spire.presentation.packages.sprsuja arg3) {
      java.lang.Object recoveredValue0 = null;
      double recoveredValue1 = ((com.spire.presentation.packages.spreoaa)(arg0)).spr_u252D__u25A4_();
      float recoveredValue2 = (float)(recoveredValue1);
      float recoveredValue3 = recoveredValue2;
      double recoveredValue4 = ((com.spire.presentation.packages.spreoaa)(arg0)).spr_u2512__u3180_();
      float recoveredValue5 = (float)(recoveredValue4);
      float recoveredValue6 = recoveredValue5;
      float recoveredValue7 = ((com.spire.presentation.packages.spreoaa)(arg0)).spr_u2339__u2557_();
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = (recoveredValue8 * 3.141592653589793D);
      double recoveredValue10 = (recoveredValue9 / 180.0D);
      double recoveredValue11 = recoveredValue10;
      double recoveredValue12 = java.lang.Math.cos((double)(recoveredValue11));
      float recoveredValue13 = (float)(recoveredValue12);
      float recoveredValue14 = (recoveredValue3 * recoveredValue13);
      float recoveredValue15 = recoveredValue14;
      double recoveredValue16 = java.lang.Math.sin((double)(recoveredValue11));
      float recoveredValue17 = (float)(recoveredValue16);
      float recoveredValue18 = (recoveredValue3 * recoveredValue17);
      float recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprmqja recoveredValue20 = ((com.spire.presentation.packages.spreoaa)(arg0)).spr_uFE34__u258A_();
      com.spire.presentation.packages.sprpgja recoveredValue46;
      joinrecoveredValue21: {
if (recoveredValue20 == null) {
         com.spire.presentation.packages.sprmqja recoveredValue23;
         int recoveredValue24;
         int recoveredValue25;
         com.spire.presentation.packages.sprmqja recoveredValue26;
         float recoveredValue27;
         double recoveredValue28;
         int recoveredValue29;
         com.spire.presentation.packages.sprmqja recoveredValue35;
         com.spire.presentation.packages.sprmqja recoveredValue36;
         com.spire.presentation.packages.sprpgja recoveredValue37 = new com.spire.presentation.packages.sprpgja((switch (0) { default -> {
            recoveredValue23 = ((com.spire.presentation.packages.spreoaa)(arg0)).spr_u2592__u00A7_();
            recoveredValue24 = ((com.spire.presentation.packages.sprmqja)(recoveredValue23)).spr_u2589__u233C__uFEFF__u2014_();
            recoveredValue25 = (recoveredValue24 / 2);
            recoveredValue26 = ((com.spire.presentation.packages.spreoaa)(arg0)).spr_u2592__u00A7_();
            recoveredValue27 = ((com.spire.presentation.packages.sprmqja)(recoveredValue26)).spr_u25D1__u2508_();
            recoveredValue28 = (double)(recoveredValue27);
            recoveredValue29 = (recoveredValue28 < 0.5D ? -1 : recoveredValue28 == 0.5D ? 0 : 1);
            joinrecoveredValue30: {
   if (recoveredValue29 >= 0) {
            com.spire.presentation.packages.sprmqja recoveredValue31 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
            recoveredValue35 = (com.spire.presentation.packages.sprmqja)(recoveredValue31);
            break joinrecoveredValue30;
         } else {
            com.spire.presentation.packages.sprmqja recoveredValue33 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
            recoveredValue35 = (com.spire.presentation.packages.sprmqja)(recoveredValue33);
            break joinrecoveredValue30;
         }
         }
            recoveredValue36 = com.spire.presentation.packages.sprmqja.spr_u2020__u233E__uFEFF__u2014_((int)(recoveredValue25), (com.spire.presentation.packages.sprmqja)(recoveredValue35));
            yield (com.spire.presentation.packages.sprmqja)(recoveredValue36);
         } }));
         com.spire.presentation.packages.sprpgja recoveredValue38 = recoveredValue37;
         recoveredValue46 = (com.spire.presentation.packages.sprpgja)(recoveredValue38);
         break joinrecoveredValue21;
      } else {
         com.spire.presentation.packages.sprmqja recoveredValue40 = ((com.spire.presentation.packages.spreoaa)(arg0)).spr_uFE34__u258A_();
         com.spire.presentation.packages.sprmqja recoveredValue41 = recoveredValue40;
         com.spire.presentation.packages.sprpgja recoveredValue43 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)(recoveredValue41));
         com.spire.presentation.packages.sprpgja recoveredValue44 = recoveredValue43;
         recoveredValue46 = (com.spire.presentation.packages.sprpgja)(recoveredValue44);
         break joinrecoveredValue21;
      }
      }
      int recoveredValue47 = ((com.spire.presentation.packages.sprwsz)(this)).spr_u222B__u00AC_();
      int recoveredValue48 = recoveredValue47;
      int recoveredValue49 = ((com.spire.presentation.packages.sprwsz)(this)).spr_u2525__uFEFF__u2014_();
      int recoveredValue50 = recoveredValue49;
      com.spire.presentation.packages.sprvkja recoveredValue56 = new com.spire.presentation.packages.sprvkja((int)(((((recoveredValue48 * 4)) / 3))), (int)(((((recoveredValue50 * 4)) / 3))));
      com.spire.presentation.packages.sprvkja recoveredValue57 = recoveredValue56;
      ((com.spire.presentation.packages.sprvkja)(recoveredValue56)).spr_u215F__u2517_((float)(96.0F), (float)(96.0F));
      com.spire.presentation.packages.sprwsz recoveredValue61 = new com.spire.presentation.packages.sprwsz((int)((((com.spire.presentation.packages.sprwsz)(this)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprwsz)(this)).spr_u2525__uFEFF__u2014_())), (float)(96.0F), (float)(96.0F), (boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprwsz recoveredValue62 = recoveredValue61;
      ((com.spire.presentation.packages.sprwsz)(recoveredValue62)).spr_u00A7_ = ((1 & 1) != 0);
      com.spire.presentation.packages.sprqgp recoveredValue63 = ((com.spire.presentation.packages.sprwsz)(this)).spr_u21A1__u25A1_();
      com.spire.presentation.packages.sprqgp recoveredValue64 = ((com.spire.presentation.packages.sprqgp)(recoveredValue63)).spr_u322E__u20DE__u2013_();
      ((com.spire.presentation.packages.sprwsz)(recoveredValue62)).spr_u2523__u250B_((com.spire.presentation.packages.sprqgp)(recoveredValue64));
      com.spire.presentation.packages.sprhhp recoveredValue65 = ((com.spire.presentation.packages.sprgpaa)(arg1)).spr_u201C__u25A4_();
      com.spire.presentation.packages.sprybba recoveredValue68 = new com.spire.presentation.packages.sprybba((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprpgja)(recoveredValue46)).spr_u224C__u00B6_())));
      com.spire.presentation.packages.sprmqja recoveredValue69 = ((com.spire.presentation.packages.sprpgja)(recoveredValue46)).spr_u224C__u00B6_();
      float recoveredValue70 = ((com.spire.presentation.packages.spreoaa)(arg0)).spr_u215B__u00AC_();
      recoveredValue62.spr_u2587__u25A0_((com.spire.presentation.packages.sprhhp)(recoveredValue65), (com.spire.presentation.packages.sprybba)(recoveredValue68), (com.spire.presentation.packages.sprmgba)(null), (int)(0), (com.spire.presentation.packages.sprmqja)(recoveredValue69), (com.spire.presentation.packages.sprsuja)(arg3), (java.lang.String)(arg2), (float)(recoveredValue70));
      com.spire.presentation.packages.sprcho recoveredValue74 = new com.spire.presentation.packages.sprcho((com.spire.presentation.packages.spriy)((new com.spire.presentation.packages.sprolp())));
      com.spire.presentation.packages.sprcho recoveredValue75 = recoveredValue74;
      com.spire.presentation.packages.sprzyo recoveredValue77 = new com.spire.presentation.packages.sprzyo((com.spire.presentation.packages.sprgmja)(recoveredValue57));
      com.spire.presentation.packages.sprzyo recoveredValue78 = recoveredValue77;
      ((com.spire.presentation.packages.sprzyo)(recoveredValue78)).spr_u3020__u251A_();
      ((com.spire.presentation.packages.sprzyo)(recoveredValue78)).spr_u2539__u2517_();
      ((com.spire.presentation.packages.sprzyo)(recoveredValue78)).spr_u2583__u2517_();
      com.spire.presentation.packages.sprmrn recoveredValue79 = ((com.spire.presentation.packages.sprwsz)(recoveredValue62)).spr_u2510__u25A1_();
      com.spire.presentation.packages.sprfrja recoveredValue80 = ((com.spire.presentation.packages.sprzyo)(recoveredValue78)).spr_u201C__u2517_();
      ((com.spire.presentation.packages.sprcho)(recoveredValue75)).spr_u222B__u2519_((com.spire.presentation.packages.sprvjn)(recoveredValue79), (com.spire.presentation.packages.sprfrja)(recoveredValue80));
      ((com.spire.presentation.packages.sprzyo)(recoveredValue78)).spr_u222C__uFEFF__u2014_();
      com.spire.presentation.packages.spryar recoveredValue83 = new com.spire.presentation.packages.spryar((int)(((int)(recoveredValue6))));
      com.spire.presentation.packages.sprmqja recoveredValue84 = ((com.spire.presentation.packages.sprpgja)(recoveredValue46)).spr_u224C__u00B6_();
      com.spire.presentation.packages.sprvkja recoveredValue85 = ((com.spire.presentation.packages.spryar)(recoveredValue83)).spr_u253D__u253A_((com.spire.presentation.packages.sprgmja)(recoveredValue57), (com.spire.presentation.packages.sprmqja)(recoveredValue84));
      com.spire.presentation.packages.sprvkja recoveredValue86 = recoveredValue85;
      com.spire.presentation.packages.sprsuja recoveredValue90 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue15 / 2.5F))), (float)(((recoveredValue19 / 2.5F))));
      com.spire.presentation.packages.sprsuja recoveredValue91 = recoveredValue90;
      com.spire.presentation.packages.sprpdja recoveredValue93 = new com.spire.presentation.packages.sprpdja();
      com.spire.presentation.packages.sprpdja recoveredValue94 = recoveredValue93;
      com.spire.presentation.packages.sprclja recoveredValue95 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprvkja)(recoveredValue86)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue94), (com.spire.presentation.packages.sprclja)(recoveredValue95));
      com.spire.presentation.packages.sprson recoveredValue108 = new com.spire.presentation.packages.sprson((com.spire.presentation.packages.sprsuja)(recoveredValue91), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)(((((((float)((((com.spire.presentation.packages.sprvkja)(recoveredValue86)).spr_u222B__u00AC_()))) / 4.0F)) * 3.0F))), (float)(((((((float)((((com.spire.presentation.packages.sprvkja)(recoveredValue86)).spr_u2525__uFEFF__u2014_()))) / 4.0F)) * 3.0F)))))), (byte[])((((com.spire.presentation.packages.sprpdja)(recoveredValue94)).spr_u2584__u222B_())));
      com.spire.presentation.packages.sprson recoveredValue109 = recoveredValue108;
      com.spire.presentation.packages.sprmrn recoveredValue110 = ((com.spire.presentation.packages.sprwsz)(this)).spr_u2510__u25A1_();
      int recoveredValue111 = ((com.spire.presentation.packages.sprmrn)(recoveredValue110)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue109));
      ((com.spire.presentation.packages.sprpdja)(recoveredValue94)).spr_u222C__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprpgja)(recoveredValue46)).dispose();
      return;
   }

}
