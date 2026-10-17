package com.spire.presentation.packages;

public class spradja {
   private byte[] spr_u203C_;
   private static int spr_u201D_ = 262144;
   private final sprhbja spr_u2031_;

   public byte[] spr_u258E__u232D__uFEFF__u2014_/* $VF was: spr▎⌭﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u21A1__u232D__uFEFF__u2014_/* $VF was: spr↡⌭﻿— */(byte[] abyte) {
      this.spr_u203C_ = abyte;
   }

   public int spr_u3181_() {
      return (int)Math.round(this.spr_u2031_.getBounds().getY());
   }

   public spradja(int i, int j, int k, int l, byte[] abyte) {
      this(new sprhbja(new sprgeja(i, j, k, l)));
      this.spr_u21A1__u232D__uFEFF__u2014_/* $VF was: spr↡⌭﻿— */(abyte);
   }

   public spradja(sprhbja sprhbja) {
      this.spr_u2031_ = sprhbja;
      this.spr_u203C_ = null;
   }

   public int spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return (int)Math.round(this.spr_u2031_.getBounds().getX());
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return (int)Math.round(this.spr_u2031_.getBounds().getWidth());
   }

   public static spradja spr_u2526__u232D__uFEFF__u2014_/* $VF was: spr┦⌭﻿— */(spricga spricga) {
      sprpeja sprpeja = new sprpeja();
      int k;
      if ((k = spricga.spr_u2528__u2519_/* $VF was: spr┨┙ */()) == 0) {
         return new spradja(new sprhbja(new sprgeja(0.0F, 0.0F, 0.0F, 0.0F)));
      }

      if (!spricga.spr_u215C__u2042__uFEFF__u2014_/* $VF was: spr⅜⁂﻿— */(new sprtnca<>(sprpeja), null, null)) {
         return null;
      }

      sprtnca sprtncax = new sprtnca<>(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      sprtnca sprtncax__local50_15 = new sprtnca<>(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      spr_u2026__u232E__uFEFF__u2014_/* $VF was: spr…⌮﻿— */(sprtncax__local50_15, sprtncax__local50_15);
      sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */((Integer)sprtncax__local50_15.spr_u2031_);
      sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */((Integer)sprtncax__local50_15.spr_u2031_);
      if (sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() != 0 && sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() != 0) {
         long l;
         if ((l = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 4 * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) >= 1L && l <= spr_u201D_ << 5) {
            sprdrja sprdrja = new sprdrja();
            int j = 0;
            byte[] abyte = spricga.spr_u215F__u253A_/* $VF was: spr⅟┺ */();
            float[] afloat = spricga.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */();

            int i;
            for (int j1 = i = 0; j1 < k; j1 = ++i) {
               sprsuja sprsuja = new sprsuja(afloat[i * 2], afloat[i * 2 + 1]);
               int i1 = abyte[i];
               sprsuja[] asprsuja1 = new sprsuja[3];
               boolean flag = true;
               sprsuja[] asprsuja = asprsuja1;
               switch (i1 & 7) {
                  case 0:

                     sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()
                        .spr_u250F__u2013_/* $VF was: spr┏– */(
                           sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_() - sprpeja.spr_u3181_()
                        );
                     j1 = i1;
                     break;
                  case 1:
                     sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()
                        .spr_u2243__u00A9_/* $VF was: spr≃© */(
                           sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_() - sprpeja.spr_u3181_()
                        );
                     j1 = i1;
                     break;
                  case 3:
                     if (j < 3) {
                        asprsuja[j++] = sprsuja;
                     }

                     if (j == 3) {
                        sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()
                           .spr_u21C6__u2019_/* $VF was: spr⇆’ */(
                              asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                              asprsuja[0].spr_u3181_() - sprpeja.spr_u3181_(),
                              asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                              asprsuja[1].spr_u3181_() - sprpeja.spr_u3181_(),
                              asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                              asprsuja[2].spr_u3181_() - sprpeja.spr_u3181_()
                           );
                        j = 0;
                     }
                  case 2:
                  default:
                     j1 = i1;
               }

               if ((j1 & 128) != 0) {
                  sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
               }
            }

            sprvkja sprvkjax;
            sprvkja sprvkjax__local113_21 = sprvkjax = new sprvkja(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 2498570);
            sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkjax__local113_21);
            sprfrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().clip(sprdrja);
            sprfrja.spr_u2446__u00B6_/* $VF was: spr⑆¶ */(new sprfvja(sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 255, 255)), sprdrja);
            spradja spradja = spr_u2591__u232D__uFEFF__u2014_/* $VF was: spr░⌭﻿— */(
               sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            spr_u253E__u232D__uFEFF__u2014_/* $VF was: spr┾⌭﻿— */(
               (byte[])sprvkjax__local113_21.spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(
                     new sprpeja(0, 0, sprvkjax__local113_21.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkjax__local113_21.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), 1, 2498570
                  )
                  .spr_u233A__u251C_/* $VF was: spr⌺├ */()
                  .spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */()
                  .spr_u2534__u00AE_/* $VF was: spr┴® */(),
               sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
               spradja.spr_u258E__u232D__uFEFF__u2014_/* $VF was: spr▎⌭﻿— */()
            );
            return spradja;
         } else {
            spramja.spr_u2536__u253D_/* $VF was: spr┶┽ */(
               new StringBuilder()
                  .insert(0, sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0002o\u000b;\u0000t\rm\u0006i\u0010r\fuCi\u0006j\u0016~\u0010o\u0006\u007fC"))
                  .append(l)
                  .append(sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y@\u0000V\u001cQY\n"))
                  .append(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                  .append(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("CcC"))
                  .append(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
                  .append(sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bW\u00024C\u0001K\u0014W\u0014\u0002\nK\u0003GYK\n\u0002"))
                  .append(spr_u201D_ << 5)
                  .append(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cy\u001ao\u0006hM"))
                  .toString()
            );
            return null;
         }
      } else {
         return new spradja(
            sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), null
         );
      }
   }

   public static void spr_u253E__u232D__uFEFF__u2014_/* $VF was: spr┾⌭﻿— */(byte[] abyte, int i, int j, byte[] abyte1) {
      int i1 = 0;
      short short1 = 0;
      int j1 = 0;

      int k;
      int l;
      for (int i2 = k = 0; i2 < j; i2 = ++k) {
         for (int l1 = l = 0; l1 < i; l1 = ++l) {
            int k1 = (k * i + l) * 4;
            if ((byte)(abyte[k1] | abyte[k1 + 1] | abyte[k1 + 2] | abyte[k1 + 3]) != 0) {
               short1 |= 128;
            }

            if (++i1 == 8) {
               int j2 = j1;
               byte b0 = (byte)short1;
               j1++;
               abyte1[j2] = b0;
               i1 = 0;
               short1 = 0;
            } else {
               short1 >>= 1;
            }
         }
      }
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return (int)Math.round(this.spr_u2031_.getBounds().getHeight());
   }

   private static com.spire.presentation.packages.spradja spr_u2591__u232D__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3) {
      com.spire.presentation.packages.sprtnca recoveredValue2 = new com.spire.presentation.packages.sprtnca((java.lang.Object)((java.lang.Integer.valueOf((int)(arg0)))));
      com.spire.presentation.packages.sprtnca recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprtnca recoveredValue6 = new com.spire.presentation.packages.sprtnca((java.lang.Object)((java.lang.Integer.valueOf((int)(arg2)))));
      com.spire.presentation.packages.sprtnca recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.spradja.spr_u2026__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprtnca)(recoveredValue3), (com.spire.presentation.packages.sprtnca)(recoveredValue7));
      java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprtnca)(recoveredValue3)).spr_u2031_;
      java.lang.Integer recoveredValue9 = (java.lang.Integer)(recoveredValue8);
      int recoveredValue10 = ((java.lang.Integer)(recoveredValue9)).intValue();
      int recoveredValue11 = recoveredValue10;
      java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.sprtnca)(recoveredValue7)).spr_u2031_;
      java.lang.Integer recoveredValue13 = (java.lang.Integer)(recoveredValue12);
      int recoveredValue14 = ((java.lang.Integer)(recoveredValue13)).intValue();
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (recoveredValue14 * arg3);
      int recoveredValue17 = (recoveredValue16 >> 3);
      byte[] recoveredValue18 = new byte[recoveredValue17];
      byte[] recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.spradja recoveredValue21 = new com.spire.presentation.packages.spradja((int)(recoveredValue11), (int)(arg1), (int)(recoveredValue15), (int)(arg3), (byte[])(recoveredValue19));
      return (com.spire.presentation.packages.spradja)(recoveredValue21);
   }

   private static void spr_u2026__u232E__uFEFF__u2014_(com.spire.presentation.packages.sprtnca<java.lang.Integer> arg0, com.spire.presentation.packages.sprtnca<java.lang.Integer> arg1) {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprtnca)(arg0)).spr_u2031_;
      java.lang.Integer recoveredValue1 = (java.lang.Integer)(recoveredValue0);
      int recoveredValue2 = ((java.lang.Integer)(recoveredValue1)).intValue();
      int recoveredValue3 = (recoveredValue2 & 7);
      int recoveredValue4 = recoveredValue3;
      if (recoveredValue3 <= 0) {
         java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_;
         java.lang.Integer recoveredValue6 = (java.lang.Integer)(recoveredValue5);
         int recoveredValue7 = ((java.lang.Integer)(recoveredValue6)).intValue();
         int recoveredValue8 = (recoveredValue7 & 7);
         int recoveredValue9 = recoveredValue8;
         if (recoveredValue8 <= 0) {
            return;
         } else {
            com.spire.presentation.packages.sprtnca recoveredValue10 = arg1;
            java.lang.Object recoveredValue11 = ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_;
            java.lang.Integer recoveredValue12 = (java.lang.Integer)(recoveredValue11);
            int recoveredValue13 = ((java.lang.Integer)(recoveredValue12)).intValue();
            int recoveredValue14 = (8 - recoveredValue9);
            int recoveredValue15 = (recoveredValue13 + recoveredValue14);
            java.lang.Integer recoveredValue16 = java.lang.Integer.valueOf((int)(recoveredValue15));
            ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue16;
            return;
         }
      } else {
         com.spire.presentation.packages.sprtnca recoveredValue17 = arg0;
         java.lang.Object recoveredValue18 = ((com.spire.presentation.packages.sprtnca)(arg0)).spr_u2031_;
         java.lang.Integer recoveredValue19 = (java.lang.Integer)(recoveredValue18);
         int recoveredValue20 = ((java.lang.Integer)(recoveredValue19)).intValue();
         int recoveredValue21 = (recoveredValue20 - recoveredValue4);
         java.lang.Integer recoveredValue22 = java.lang.Integer.valueOf((int)(recoveredValue21));
         ((com.spire.presentation.packages.sprtnca)(arg0)).spr_u2031_ = recoveredValue22;
         com.spire.presentation.packages.sprtnca recoveredValue23 = arg1;
         java.lang.Object recoveredValue24 = ((com.spire.presentation.packages.sprtnca)(recoveredValue23)).spr_u2031_;
         java.lang.Integer recoveredValue25 = (java.lang.Integer)(recoveredValue24);
         int recoveredValue26 = ((java.lang.Integer)(recoveredValue25)).intValue();
         int recoveredValue27 = (recoveredValue26 + recoveredValue4);
         java.lang.Integer recoveredValue28 = java.lang.Integer.valueOf((int)(recoveredValue27));
         ((com.spire.presentation.packages.sprtnca)(recoveredValue23)).spr_u2031_ = recoveredValue28;
         java.lang.Object recoveredValue29 = ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_;
         java.lang.Integer recoveredValue30 = (java.lang.Integer)(recoveredValue29);
         int recoveredValue31 = ((java.lang.Integer)(recoveredValue30)).intValue();
         int recoveredValue32 = (recoveredValue31 & 7);
         int recoveredValue33 = recoveredValue32;
         if (recoveredValue32 <= 0) {
            return;
         } else {
            com.spire.presentation.packages.sprtnca recoveredValue34 = arg1;
            java.lang.Object recoveredValue35 = ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_;
            java.lang.Integer recoveredValue36 = (java.lang.Integer)(recoveredValue35);
            int recoveredValue37 = ((java.lang.Integer)(recoveredValue36)).intValue();
            int recoveredValue38 = (8 - recoveredValue33);
            int recoveredValue39 = (recoveredValue37 + recoveredValue38);
            java.lang.Integer recoveredValue40 = java.lang.Integer.valueOf((int)(recoveredValue39));
            ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue40;
            return;
         }
      }
   }

   public static boolean spr_uFE3B__u232D__uFEFF__u2014_(com.spire.presentation.packages.spricga arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.spradja.spr_u3027__u232C__uFEFF__u2014_((com.spire.presentation.packages.spricga)(arg0));
      return recoveredValue0;
   }

   private static boolean spr_u3027__u232C__uFEFF__u2014_(com.spire.presentation.packages.spricga arg0) {
      com.spire.presentation.packages.sprpeja recoveredValue0 = com.spire.presentation.packages.sprpeja.spr_u203C_;
      com.spire.presentation.packages.sprpeja recoveredValue1 = ((com.spire.presentation.packages.sprpeja)(recoveredValue0)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprpeja recoveredValue2 = recoveredValue1;
      java.lang.Object recoveredValue3 = null;
      int recoveredValue4 = ((com.spire.presentation.packages.spricga)(arg0)).spr_u2528__u2519_();
      if (recoveredValue4 != 0) {
         com.spire.presentation.packages.sprtnca recoveredValue6 = new com.spire.presentation.packages.sprtnca((java.lang.Object)(recoveredValue2));
         boolean recoveredValue7 = ((com.spire.presentation.packages.spricga)(arg0)).spr_u215C__u2042__uFEFF__u2014_((com.spire.presentation.packages.sprtnca)(recoveredValue6), (com.spire.presentation.packages.sprfqja)(null), (com.spire.presentation.packages.sprfvja)(null));
         if ((recoveredValue7 ? 1 : 0) != 0) {
            int recoveredValue8 = ((com.spire.presentation.packages.sprpeja)(recoveredValue2)).spr_u222B__u00AC_();
            if (recoveredValue8 == 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue9 = ((com.spire.presentation.packages.sprpeja)(recoveredValue2)).spr_u2525__uFEFF__u2014_();
               if (recoveredValue9 != 0) {
                  int recoveredValue10 = ((com.spire.presentation.packages.sprpeja)(recoveredValue2)).spr_u222B__u00AC_();
                  int recoveredValue11 = (recoveredValue10 * 4);
                  int recoveredValue12 = ((com.spire.presentation.packages.sprpeja)(recoveredValue2)).spr_u2525__uFEFF__u2014_();
                  int recoveredValue13 = (recoveredValue11 * recoveredValue12);
                  long recoveredValue14 = (long)(recoveredValue13);
                  long recoveredValue15 = recoveredValue14;
                  int recoveredValue16 = (recoveredValue14 > 1L ? 1 : recoveredValue14 == 1L ? 0 : -1);
                  if (recoveredValue16 < 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue17 = com.spire.presentation.packages.spradja.spr_u201D_;
                     int recoveredValue18 = (recoveredValue17 << 5);
                     long recoveredValue19 = (long)(recoveredValue18);
                     int recoveredValue20 = (recoveredValue15 > recoveredValue19 ? 1 : recoveredValue15 == recoveredValue19 ? 0 : -1);
                     if (recoveredValue20 <= 0) {
                        int recoveredValue21 = (int)(recoveredValue15);
                        byte[] recoveredValue22 = new byte[recoveredValue21];
                        byte[] recoveredValue23 = recoveredValue22;
                        int recoveredValue24 = recoveredValue22.length;
                        if (recoveredValue24 != 0) {
                           return ((1 & 1) != 0);
                        } else {
                           return ((0 & 1) != 0);
                        }
                     } else {
                        return ((0 & 1) != 0);
                     }
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   public static com.spire.presentation.packages.sprhbja spr_u2109__u232D__uFEFF__u2014_(com.spire.presentation.packages.spradja arg0) {
      com.spire.presentation.packages.sprhbja recoveredValue0 = ((com.spire.presentation.packages.spradja)(arg0)).spr_u2031_;
      return (com.spire.presentation.packages.sprhbja)(recoveredValue0);
   }
}
