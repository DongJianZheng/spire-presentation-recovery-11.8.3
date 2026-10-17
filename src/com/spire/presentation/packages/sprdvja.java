package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcuja;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprfvja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprkq;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprqbga;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrdia;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtkja;
import com.spire.presentation.packages.sprtnca;
import com.spire.presentation.packages.sprtsa;
import com.spire.presentation.packages.sprudga;
import com.spire.presentation.packages.sprxaga;
import com.spire.presentation.packages.sprxlia;
import com.spire.presentation.packages.sprxt;
import com.spire.presentation.packages.sprycga;
import com.spire.presentation.packages.sprzfaa;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.Shape;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;

public class sprdvja implements sprkq, sprxt {
   public float spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   private boolean spr_u201C_ ;
   public float spr_u2018_;
   public int spr_u2020_;
   public sprdrja spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public sprdrja spr_u2031_;

   public void spr_u215D__u233C__uFEFF__u2014_/* $VF was: spr⅝⌼﻿— */(int i) {
      this.spr_u00B6_ = i;
   }

   public int spr_u2501__u233E__uFEFF__u2014_/* $VF was: spr━⌾﻿— */() {
      return this.spr_u00B6_;
   }

      public sprdvja() {
      super();
      this.spr_u201C_ = ((0 & 1) != 0);
      return;
   }


   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public static boolean spr_u2553__u233E__uFEFF__u2014_/* $VF was: spr╓⌾﻿— */(sprdvja source, sprdvja target) {
      if (source == null || target == null) {
         return false;
      }

      target.spr_u2019_ = source.spr_u2019_;
      target.spr_u203C_ = source.spr_u203C_;
      target.spr_u201D_ = source.spr_u201D_;
      target.spr_u00B6_ = source.spr_u00B6_;
      target.spr_u2018_ = source.spr_u2018_;
      target.spr_u00A9_ = source.spr_u00A9_;
      target.spr_u2020_ = source.spr_u2020_;
      sprdrja firstPath = source.spr_u2026_ == null ? null : (sprdrja)source.spr_u2026_.spr_u322E__u20DE__u2013_();
      target.spr_u2026_ = firstPath;
      sprdrja secondPath = source.spr_u2031_ == null ? null : (sprdrja)source.spr_u2031_.spr_u322E__u20DE__u2013_();
      target.spr_u2031_ = secondPath;
      return true;
   }


   public static double spr_u2019__u233E__uFEFF__u2014_/* $VF was: spr’⌾﻿— */(float f, float f1, float f2, float f3) {
      float f4 = 0.0F;
      double d0 = 0.0;
      double d1;
      if (f == f2) {
         d0 = f1 < f3 ? Math.PI : Math.PI * 2;
         d1 = d0;
      } else if (f1 == f3) {
         d0 = f < f2 ? Math.PI / 2 : -Math.PI / 2;
         d1 = d0;
      } else if (f1 < f3) {
         f4 = (f3 - f1) / (f2 - f);
         d0 = f < f2 ? Math.PI / 2 : -Math.PI / 2;
         d1 = d0;
      } else {
         f4 = (f2 - f) / (f1 - f3);
         d1 = d0;
      }

      return d1 + Math.atan(f4);
   }

   public void spr_u2557__u233C__uFEFF__u2014_/* $VF was: spr╗⌼﻿— */(int[] aint, int[] aint1) {
      if (!this.spr_u252A__u233C__uFEFF__u2014_/* $VF was: spr┪⌼﻿— */(aint, aint1)) {
         throw new sprquha();
      }
   }

   public float spr_u2541__u250A_/* $VF was: spr╁┊ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u2522__u233C__uFEFF__u2014_/* $VF was: spr┢⌼﻿— */(sprfrja sprfrja, sprfvja sprfvja, float f, float f1, float f2, float f3) {
      return sprfrja == null || sprfvja == null ? false : spr_u2578__u233C__uFEFF__u2014_/* $VF was: spr╸⌼﻿— */(sprfrja, sprfvja, this, f, f1, f2, f3, false) != null;
   }

   public float spr_u252A__u250B_/* $VF was: spr┪┋ */() {
      return this.spr_u00A9_;
   }

   public sprdrja spr_u00AE__u233E__uFEFF__u2014_/* $VF was: spr®⌾﻿— */() {
      return this.spr_u2026_;
   }

   public sprdrja spr_u2589__u233E__uFEFF__u2014_/* $VF was: spr▉⌾﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u201C_) {
         this.spr_u2520__u233E__uFEFF__u2014_/* $VF was: spr┠⌾﻿— */();
         this.spr_u201C_ = true;
      }
   }

      public sprdvja(com.spire.presentation.packages.sprdrja arg0, com.spire.presentation.packages.sprdrja arg1, int arg2, float arg3) {
      super();
      this.spr_u201C_ = ((0 & 1) != 0);
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      joinrecoveredValue2: {
if (arg0 != null) {
         
         break joinrecoveredValue2;
      } else {
         if (!(arg1 != null)) {
            com.spire.presentation.packages.sprquha recoveredValue7 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprtsa.spr_u2156__u201C_((java.lang.String)(("~\u001dD\tM\u000f\b\u0013N\\\u000f\u001aA\u0010D,I\b@[\b\u001dF\u0018\b[[\bZ\u0013C\u0019x\u001d\\\u0014\u000f\\K\u001dF\u0012G\b\b\u001eM\\F\tD\u0010\b\u001eG\b@"))))));
            throw recoveredValue7;
         }
         
         break joinrecoveredValue2;
      }
      }
      joinrecoveredValue9: {
if (arg0 == null) {
         
         break joinrecoveredValue9;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprdrja)(arg0)).spr_u2528__u2519_();
         if (recoveredValue11 <= 0) {
            
            break joinrecoveredValue9;
         } else {
            int recoveredValue13 = ((com.spire.presentation.packages.sprdrja)(arg0)).spr_u2528__u2519_();
            if (!(recoveredValue13 > 2)) {
               com.spire.presentation.packages.sprquha recoveredValue17 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprzfaa.spr_u2156__u201C_((java.lang.String)(("8W\u001aW\u0005S\u001cS\u001a\u0016\u0001EH_\u0006@\tZ\u0001R"))))));
               throw recoveredValue17;
            }
            
            break joinrecoveredValue9;
         }
      }
      }
      joinrecoveredValue19: {
if (arg0 == null) {
         
         break joinrecoveredValue19;
      } else {
         if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(arg0)))) {
            com.spire.presentation.packages.spreica recoveredValue24 = new com.spire.presentation.packages.spreica((java.lang.String)((com.spire.presentation.packages.sprtsa.spr_u2156__u201C_((java.lang.String)(("3J\u0016M\u001f\\\\A\u000f\b\u001f]\u000eZ\u0019F\bD\u0005\b\u0015F\\]\u000fM\\M\u0010[\u0019_\u0014M\u000eM"))))));
            throw recoveredValue24;
         }
         
         break joinrecoveredValue19;
      }
      }
      joinrecoveredValue26: {
if (arg0 == null) {
         
         break joinrecoveredValue26;
      } else {
         int recoveredValue28 = ((com.spire.presentation.packages.sprdrja)(arg0)).spr_u2528__u2519_();
         if (recoveredValue28 <= 0) {
            
            break joinrecoveredValue26;
         } else {
            java.awt.geom.Rectangle2D recoveredValue30 = ((com.spire.presentation.packages.sprdrja)(arg0)).getBounds2D();
            double recoveredValue31 = ((java.awt.geom.Rectangle2D)(recoveredValue30)).getMinX();
            int recoveredValue32 = (recoveredValue31 < 0.0D ? -1 : recoveredValue31 == 0.0D ? 0 : 1);
            joinrecoveredValue33: {
      if (recoveredValue32 > 0) {
               
               break joinrecoveredValue33;
            } else {
               java.awt.geom.Rectangle2D recoveredValue35 = ((com.spire.presentation.packages.sprdrja)(arg0)).getBounds2D();
               double recoveredValue36 = ((java.awt.geom.Rectangle2D)(recoveredValue35)).getMinY();
               int recoveredValue37 = (recoveredValue36 < 0.0D ? -1 : recoveredValue36 == 0.0D ? 0 : 1);
               if (recoveredValue37 >= 0) {
                  
                  break joinrecoveredValue33;
               } else {
                  java.awt.geom.Rectangle2D recoveredValue39 = ((com.spire.presentation.packages.sprdrja)(arg0)).getBounds2D();
                  double recoveredValue40 = ((java.awt.geom.Rectangle2D)(recoveredValue39)).getMaxX();
                  int recoveredValue41 = (recoveredValue40 > 0.0D ? 1 : recoveredValue40 == 0.0D ? 0 : -1);
                  if (!(recoveredValue41 >= 0)) {
                     
                     break joinrecoveredValue33;
                  }
                  
                  break joinrecoveredValue26;
               }
            }
            }
            com.spire.presentation.packages.sprrdia recoveredValue45 = new com.spire.presentation.packages.sprrdia();
            throw recoveredValue45;
         }
      }
      }
      joinrecoveredValue46: {
if (arg0 == null) {
         
         break joinrecoveredValue46;
      } else {
         int recoveredValue48 = ((com.spire.presentation.packages.sprdrja)(arg0)).spr_u2528__u2519_();
         if (recoveredValue48 <= 0) {
            
            break joinrecoveredValue46;
         } else {
            boolean recoveredValue50 = com.spire.presentation.packages.sprdvja.spr_u252F__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprdrja)(arg0));
            if (!((recoveredValue50 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprrdia recoveredValue52 = new com.spire.presentation.packages.sprrdia();
               throw recoveredValue52;
            }
            
            break joinrecoveredValue46;
         }
      }
      }
      ((com.spire.presentation.packages.sprdvja)(this)).spr_u2507__u233E__uFEFF__u2014_();
      if (arg0 == null) {
         this.spr_u2026_ = (com.spire.presentation.packages.sprdrja)(recoveredValue0);
         if (arg1 == null) {
            this.spr_u2031_ = (com.spire.presentation.packages.sprdrja)(recoveredValue1);
            this.spr_u2019_ = arg2;
            this.spr_u2018_ = arg3;
            return;
         } else {
            java.lang.Object recoveredValue54 = ((com.spire.presentation.packages.sprdrja)(arg1)).spr_u322E__u20DE__u2013_();
            com.spire.presentation.packages.sprdrja recoveredValue55 = (com.spire.presentation.packages.sprdrja)((java.lang.Object)(recoveredValue54));
            com.spire.presentation.packages.sprdrja recoveredValue56 = recoveredValue55;
            if (!(recoveredValue55 != null)) {
               com.spire.presentation.packages.sprxlia recoveredValue58 = new com.spire.presentation.packages.sprxlia();
               throw recoveredValue58;
            }
            this.spr_u2031_ = recoveredValue56;
            this.spr_u2019_ = arg2;
            this.spr_u2018_ = arg3;
            return;
         }
      } else {
         java.lang.Object recoveredValue59 = ((com.spire.presentation.packages.sprdrja)(arg0)).spr_u322E__u20DE__u2013_();
         com.spire.presentation.packages.sprdrja recoveredValue60 = (com.spire.presentation.packages.sprdrja)((java.lang.Object)(recoveredValue59));
         com.spire.presentation.packages.sprdrja recoveredValue61 = recoveredValue60;
         if (!(recoveredValue60 != null)) {
            com.spire.presentation.packages.sprxlia recoveredValue63 = new com.spire.presentation.packages.sprxlia();
            throw recoveredValue63;
         }
         this.spr_u2026_ = recoveredValue61;
         if (arg1 == null) {
            this.spr_u2031_ = (com.spire.presentation.packages.sprdrja)(recoveredValue1);
            this.spr_u2019_ = arg2;
            this.spr_u2018_ = arg3;
            return;
         } else {
            java.lang.Object recoveredValue64 = ((com.spire.presentation.packages.sprdrja)(arg1)).spr_u322E__u20DE__u2013_();
            com.spire.presentation.packages.sprdrja recoveredValue65 = (com.spire.presentation.packages.sprdrja)((java.lang.Object)(recoveredValue64));
            com.spire.presentation.packages.sprdrja recoveredValue66 = recoveredValue65;
            if (!(recoveredValue65 != null)) {
               com.spire.presentation.packages.sprxlia recoveredValue68 = new com.spire.presentation.packages.sprxlia();
               throw recoveredValue68;
            }
            this.spr_u2031_ = recoveredValue66;
            this.spr_u2019_ = arg2;
            this.spr_u2018_ = arg3;
            return;
         }
      }
   }


      public static void spr_u2504__u233E__uFEFF__u2014_(com.spire.presentation.packages.sprfvja arg0, java.awt.Shape arg1, com.spire.presentation.packages.sprdvja arg2, com.spire.presentation.packages.sprdvja arg3, com.spire.presentation.packages.sprfqja[] arg4) {
      com.spire.presentation.packages.sprdvja.spr_u222E__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(null), (com.spire.presentation.packages.sprfvja)(arg0), (java.awt.Shape)(arg1), (com.spire.presentation.packages.sprdvja)(arg2), (com.spire.presentation.packages.sprdvja)(arg3), (com.spire.presentation.packages.sprfqja[])(arg4), (boolean)(((1 & 1) != 0)));
      return;
   }


   public static sprdrja spr_u2500__u233E__uFEFF__u2014_/* $VF was: spr─⌾﻿— */(sprdrja sprdrja, float f, float f1, boolean i) {
      boolean flag = !sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()
         && sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2528__u2519_/* $VF was: spr┨┙ */() >= 2;
      if (flag && f1 != 0.0F) {
         sprdrja sprdrjax = (sprdrja)sprdrja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         f1 *= f;
         if (i) {
            sprdrjax.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         }

         sprsuja[] asprsuja = sprdrjax.spr_u258D__u2515_/* $VF was: spr▍┕ */();
         byte[] abyte = sprdrjax.spr_u203B__u2516_/* $VF was: spr※┖ */();
         int j;
         int i1 = j = asprsuja.length - 1;

         while (true) {
            if (i1 < 0) {
               
               break;
            }

            float f2;
            if ((f2 = sprudga.spr_u2547__u2046__uFEFF__u2014_/* $VF was: spr╇⁆﻿— */(asprsuja[j], sprdrjax.spr_u2156__u2509_/* $VF was: spr⅖┉ */()) - f1) > 0.0F) {
               byte[] abyte2 = new byte[j + 2];
               byte b0 = 1;
               byte[] abyte1 = abyte2;
               sprsuja[] asprsuja2 = new sprsuja[j + 2];
               sprsuja[] asprsuja1 = asprsuja2;

               int k;
               for (int l = k = 0; l <= j; l = k) {
                  asprsuja1[k] = asprsuja[k];
                  int j1 = k;
                  b0 = abyte[k];
                  k++;
                  abyte1[j1] = b0;
               }

               abyte1[j + 1] = abyte[j + 1];
               if ((abyte[abyte.length - 1] & 128) != 0) {
                  abyte1[j + 1] = (byte)(abyte1[j + 1] | 128);
               }

               float f7 = asprsuja[j].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f3 = asprsuja[j].spr_u3181_();
               float f4 = asprsuja[j + 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f5 = asprsuja[j + 1].spr_u3181_();
               float f6 = sprudga.spr_u2547__u2046__uFEFF__u2014_/* $VF was: spr╇⁆﻿— */(asprsuja[j], asprsuja[j + 1]);
               asprsuja1[j + 1] = new sprsuja(f7 + f2 / f6 * (f4 - f7), f3 + f2 / f6 * (f5 - f3));
               sprdrjax = new sprdrja(asprsuja1, abyte1);
               
               break;
            }

            i1 = --j;
         }

         if (i) {
            sprdrjax.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         }

         return sprdrjax;
      } else {
         return (sprdrja)sprdrja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }
   }

   public void spr_u251E__u250A_/* $VF was: spr┞┊ */(float f) {
      this.spr_u00A9_ = f;
   }

   public void spr_u2583__u233C__uFEFF__u2014_/* $VF was: spr▃⌼﻿— */(int i) {
      this.spr_u2019_ = i;
   }

   public void spr_u258C__u233C__uFEFF__u2014_/* $VF was: spr▌⌼﻿— */(int i, int j) {
      if (!this.spr_u2153__u233C__uFEFF__u2014_/* $VF was: spr⅓⌼﻿— */(i, j)) {
         throw new sprquha();
      }
   }

   public void spr_u2507__u233E__uFEFF__u2014_/* $VF was: spr┇⌾﻿— */() {
      this.spr_u2019_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2018_ = 0.0F;
      this.spr_u00A9_ = 1.0F;
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
   }

   public sprfqja spr_u2514__u233C__uFEFF__u2014_/* $VF was: spr└⌼﻿— */(sprfvja sprfvja, float f, float f1, float f2, float f3) {
      return sprfvja == null ? null : spr_u2578__u233C__uFEFF__u2014_/* $VF was: spr╸⌼﻿— */(null, sprfvja, this, f, f1, f2, f3, true);
   }

   public int spr_u2523__u233C__uFEFF__u2014_/* $VF was: spr┣⌼﻿— */() {
      return this.spr_u2019_;
   }

   public static sprdrja[] spr_u233E__u233E__uFEFF__u2014_/* $VF was: spr⌾⌾﻿— */(sprdrja sprdrja, float f, sprdvja sprdvja, boolean i) {
      float f4;
      sprdrja sprdrjax = null;
      if (sprdvja == null) {
         sprdrjax = (sprdrja)sprdrja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         sprdrja[] asprdrja2 = new sprdrja[2];
         boolean flag6 = true;
         asprdrja2[0] = sprdrjax;
         asprdrja2[1] = sprdrjax;
         return asprdrja2;
      }

      float f1 = sprdvja.spr_u2541__u250A_/* $VF was: spr╁┊ */();
      boolean flag = !sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()
         && sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2528__u2519_/* $VF was: spr┨┙ */() >= 2;
      if (!flag) {
         sprdrjax = sprdrjax == null ? (sprdrja)sprdrja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() : sprdrjax;
         sprdrja[] asprdrja1 = new sprdrja[2];
         boolean flag5 = true;
         asprdrja1[0] = sprdrjax;
         asprdrja1[1] = sprdrjax;
         return asprdrja1;
      }

      if (sprdrja.spr_u258D__u2515_/* $VF was: spr▍┕ */().length > 2) {
         spr_u2542__u233E__uFEFF__u2014_/* $VF was: spr╂⌾﻿— */(sprdrja, f);
      }

      sprdrja sprdrjaxx = sprdrjax == null ? (sprdrja)sprdrja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() : sprdrjax;
      sprdrjaxx.spr_u2587__u233C__uFEFF__u2014_/* $VF was: spr▇⌼﻿— */();
      new sprfvja(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
      boolean flag1 = !i;
      sprfqja[] asprfqja1 = new sprfqja[2];
      byte b1 = 1;
      boolean flag8 = false;
      asprfqja1[0] = new sprfqja();
      asprfqja1[1] = new sprfqja();
      sprfqja[] asprfqja = asprfqja1;
      sprfvja sprfvja = new sprfvja(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
      sprdvja sprdvjax;
      boolean flag7;
      if (i) {
         sprdvjax = sprdvja;
         flag7 = (boolean)i;
      } else {
         sprdvjax = null;
         flag7 = (boolean)i;
      }

      sprdvja sprdvjaxx;
      sprfqja[] asprfqja2;
      if (flag7) {
         sprdvjaxx = null;
         asprfqja2 = asprfqja;
      } else {
         sprdvjaxx = sprdvja;
         asprfqja2 = asprfqja;
      }

      spr_u2504__u233E__uFEFF__u2014_/* $VF was: spr┄⌾﻿— */(sprfvja, sprdrjaxx, sprdvjax, sprdvjaxx, asprfqja2);
      sprdrja sprdrjaxxx = sprdvja.spr_u00AE__u233E__uFEFF__u2014_/* $VF was: spr®⌾﻿— */();
      sprdrja sprdrjaxxxx = sprdvja.spr_u2589__u233E__uFEFF__u2014_/* $VF was: spr▉⌾﻿— */();
      float[] afloat1 = new float[2];
      afloat1[0] = 0.0F;
      afloat1[1] = 0.0F;
      float[] afloat = afloat1;
      f1 *= f > 1.0F ? f : 1.0F;
      sprdrja sprdrjaxxxxx = null;
      sprtnca sprtnca = new sprtnca<>(false);
      sprtnca sprtncax = new sprtnca<>(false);
      sprdrja sprdrjaxxxxxx;
      if (sprdrjaxxx != null) {
         sprdrjaxxxxx = (sprdrja)sprdrjaxxx.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         if (f > 1.0F) {
            sprfqja sprfqja = new sprfqja();
            sprfqja.spr_u2539__u2520_/* $VF was: spr┹┠ */(f, f);
            sprdrjaxxxxx.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja);
         }

         if (i) {
            sprdrjaxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         }

         sprdrjaxxxxxx = sprdrjaxx;
         afloat = spr_u2582__u233C__uFEFF__u2014_/* $VF was: spr▂⌼﻿— */(sprdrjaxx, sprdrjaxxxxx, f, sprtnca, sprtncax);
      } else if (sprdrjaxxxx != null) {
         sprdrjaxxxxx = (sprdrja)sprdrjaxxxx.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         if (i) {
            sprdrjaxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         }

         sprdrjaxxxxxx = sprdrjaxx;
         afloat = spr_u2582__u233C__uFEFF__u2014_/* $VF was: spr▂⌼﻿— */(sprdrjaxx, sprdrjaxxxxx, f, sprtnca, sprtncax);
      } else {
         if (i) {
            sprdrjaxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         }

         sprdrjaxxxxxx = sprdrjaxx;
      }

      sprsuja[] asprsuja1 = sprdrjaxxxxxx.spr_u258D__u2515_/* $VF was: spr▍┕ */();
      byte[] abyte = sprdrjaxx.spr_u203B__u2516_/* $VF was: spr※┖ */();
      sprsuja sprsujax = asprsuja1[asprsuja1.length - 1];
      int j = asprsuja1.length - 2;
      boolean flag2 = false;
      if (afloat[1] > 0.0F) {
         float f2 = 0.0F;
         int k;
         int j1 = k = asprsuja1.length - 1;

         while (true) {
            if (j1 < 0) {
               f4 = f2;
               break;
            }

            if ((f2 = sprudga.spr_u2547__u2046__uFEFF__u2014_/* $VF was: spr╇⁆﻿— */(asprsuja1[k], sprdrjaxx.spr_u2156__u2509_/* $VF was: spr⅖┉ */()) - afloat[1]) >= 0.0F) {
               byte[] abyte3 = new byte[k + 2];
               byte[] abyte1 = abyte3;
               sprsuja[] asprsuja3 = new sprsuja[k + 2];
               sprsuja[] asprsuja = asprsuja3;

               int l;
               for (int k1 = l = 0; k1 <= k; k1 = l) {
                  asprsuja[l] = asprsuja1[l];
                  int j2 = l;
                  b1 = abyte[l];
                  l++;
                  abyte1[j2] = b1;
               }

               asprsuja[k + 1] = sprsujax;
               abyte1[k + 1] = (byte)(abyte1[k + 1] | 1);
               j = k;
               sprdrjaxx = new sprdrja(asprsuja, abyte1);
               f4 = f2;
               break;
            }

            j1 = --k;
         }

         flag2 = f4 < 0.0F;
         if (flag2 && !(Boolean)sprtncax.spr_u2031_ && (sprdrjaxxxxx.spr_u232B__u233E__uFEFF__u2014_/* $VF was: spr⌫⌾﻿— */() && sprdrjaxxx != null || !(Boolean)sprtnca.spr_u2031_)) {
            flag2 = false;
         }
      }

      sprdrja sprdrjaxxxxxxx = (sprdrja)sprdrjaxx.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      boolean flag3;
      if (f1 >= 0.0F) {
         float f3 = sprudga.spr_u2547__u2046__uFEFF__u2014_/* $VF was: spr╇⁆﻿— */(sprsujax, asprsuja1[j]);
         byte[] abyte4 = new byte[j + 2];
         byte b0 = 1;
         byte[] abyte2 = abyte4;
         sprsuja[] asprsuja4 = new sprsuja[j + 2];
         sprsuja[] asprsuja2 = asprsuja4;

         int i1;
         for (int l1 = i1 = 0; l1 <= j; l1 = i1) {
            asprsuja2[i1] = asprsuja1[i1];
            int i2 = i1;
            b0 = abyte[i1];
            i1++;
            abyte2[i2] = b0;
         }

         byte[] abyte5;
         if (f1 <= f3) {
            asprsuja2[j + 1] = sprudga.spr_u2591__u2020__uFEFF__u2014_/* $VF was: spr░†﻿— */(asprsuja1[j], sprudga.spr_u25D1__u2020__uFEFF__u2014_/* $VF was: spr◑†﻿— */(asprsuja1[j], sprsujax), f3 - f1);
            abyte5 = abyte2;
         } else {
            asprsuja2[j + 1] = sprudga.spr_u2591__u2020__uFEFF__u2014_/* $VF was: spr░†﻿— */(asprsuja1[j], sprudga.spr_u25D1__u2020__uFEFF__u2014_/* $VF was: spr◑†﻿— */(sprsujax, asprsuja1[j]), f1 - f3);
            abyte5 = abyte2;
         }

         abyte5[j + 1] = (byte)(abyte5[j + 1] | 1);
         sprdrjaxx = new sprdrja(asprsuja2, abyte2);
         flag3 = (boolean)i;
      } else {
         sprsuja[] asprsuja5 = asprsuja1 = sprdrjaxxxxxxx.spr_u258D__u2515_/* $VF was: spr▍┕ */();
         sprsuja sprsujax__local452_18 = asprsuja5[asprsuja5.length - 2];
         sprsujax__local452_18 = asprsuja1[asprsuja1.length - 1];
         flag3 = (boolean)i;
         sprdrjaxx.spr_u2157__u2508_/* $VF was: spr⅗┈ */(
            sprsujax__local452_18, sprudga.spr_u2591__u2020__uFEFF__u2014_/* $VF was: spr░†﻿— */(sprsujax__local452_18, sprudga.spr_u25D1__u2020__uFEFF__u2014_/* $VF was: spr◑†﻿— */(sprsujax__local452_18, sprsujax__local452_18), Math.abs(f1))
         );
      }

      if (flag3) {
         sprdrjaxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
      }

      if (i) {
         sprdrjaxxxxxxx.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
      }

      sprdrja[] asprdrja = new sprdrja[2];
      boolean flag4 = true;
      asprdrja[0] = sprdrjaxxxxxxx;
      asprdrja[1] = flag2 ? new sprdrja() : sprdrjaxx;
      return asprdrja;
   }

      public sprdvja(com.spire.presentation.packages.sprdrja arg0, com.spire.presentation.packages.sprdrja arg1, int arg2) {
      this((com.spire.presentation.packages.sprdrja)(arg0), (com.spire.presentation.packages.sprdrja)(arg1), (int)(arg2), (float)(0.0F));
      return;
   }


      public static void spr_u2551__u233E__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0, com.spire.presentation.packages.sprfvja arg1, com.spire.presentation.packages.sprdvja arg2, com.spire.presentation.packages.sprdvja arg3, java.awt.Shape arg4) {
      com.spire.presentation.packages.sprfqja[] recoveredValue0 = new com.spire.presentation.packages.sprfqja[2];
      ((java.lang.Object[])(recoveredValue0))[0] = null;
      ((java.lang.Object[])(recoveredValue0))[1] = null;
      com.spire.presentation.packages.sprdvja.spr_u222E__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0), (com.spire.presentation.packages.sprfvja)(arg1), (java.awt.Shape)(arg4), (com.spire.presentation.packages.sprdvja)(arg2), (com.spire.presentation.packages.sprdvja)(arg3), (com.spire.presentation.packages.sprfqja[])(recoveredValue0), (boolean)(((0 & 1) != 0)));
      return;
   }


   public void spr_u224C__u250B_/* $VF was: spr≌┋ */(float f) {
      this.spr_u2018_ = f;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprtnca sprtnca = new sprtnca(null);
      if (!this.spr_u25CD__u233C__uFEFF__u2014_/* $VF was: spr◍⌼﻿— */(sprtnca)) {
         throw new sprquha();
      } else {
         return spr_u258A__u233C__uFEFF__u2014_/* $VF was: spr▊⌼﻿— */((sprdvja)sprtnca.spr_u2031_);
      }
   }

      public sprdvja(com.spire.presentation.packages.sprdrja arg0, com.spire.presentation.packages.sprdrja arg1) {
      this((com.spire.presentation.packages.sprdrja)(arg0), (com.spire.presentation.packages.sprdrja)(arg1), (int)(0));
      return;
   }


   private static sprfqja spr_u2578__u233C__uFEFF__u2014_(sprfrja arg0, sprfvja arg1, sprdvja arg2, float arg3, float arg4, float arg5, float arg6, boolean arg7) {
      if ((arg0 != null || arg7) && arg1 != null) {
         float var10 = arg1.spr_u222E__u233A__uFEFF__u2014_();
         double var8 = spr_u2019__u233E__uFEFF__u2014_(arg3, arg4, arg5, arg6);
         sprfqja var11 = new sprfqja();
         float[] var10000;
         if (!arg7) {
            var10000 = sprycga.spr_u2154__u2020__uFEFF__u2014_(arg0.spr_u203B__u2122_());
         } else {
            var10000 = new float[2];
            boolean var10002 = true;
            var10000[0] = 1.0F;
            var10000[1] = 1.0F;
         }

         float[] var12 = var10000;
         sprcuja var13 = arg7 ? null : arg0.spr_u2513__u00A9_();
         boolean var29 = false;

         label207: {
            try {
               var29 = true;
               new sprfqja();
               float var15 = 1.0F;
               if (!arg7) {
                  var15 = sprycga.spr_u2158__u2020__uFEFF__u2014_((new sprfqja(sprqbga.spr_u2155__u2020__uFEFF__u2014_(arg0.spr_u203B__u2122_().spr_u21A0__u00AC_(), arg0.spr_u222B__u00A7_(), arg0.spr_u25A0__u00B6_()))).spr_u322E__u20DE__u2013_());
                  arg0.spr_u2535__u00B6_(arg3, arg4);
                  arg0.spr_u215F__u00A7_((float)Math.toDegrees(var8));
               }

               var11.spr_u252F__u00A9_(arg3, arg4);
               var11.spr_uFE34__u2520_((float)Math.toDegrees(var8));
               if (arg2 != null) {
                  if (arg2.spr_u2031_ != null) {
                     sprfvja var32;
                     float var34 = (var32 = arg1.spr_u25CF__u233A__uFEFF__u2014_()).spr_u222E__u233A__uFEFF__u2014_();
                     sprfqja var35 = new sprfqja();
                     var35.spr_u2539__u2520_(var34, var34);
                     arg2.spr_u2031_.spr_u00AE__u2154_(var35);
                     if (!arg7 && var34 > 0.0F) {
                        arg0.spr_u222E__u232E__uFEFF__u2014_(var32, arg2.spr_u2031_);
                     }

                     var11.spr_u2539__u2520_(var34, var34);
                                          var29 = false;
                     break label207;
                  }

                  if (var12.length == 2 && arg2.spr_u2026_ != null) {
                     sprdrja var31 = spr_u258E__u233C__uFEFF__u2014_((sprdrja)arg2.spr_u2026_.spr_u322E__u20DE__u2013_());
                     sprfqja var33 = new sprfqja();
                     var12[0] = Math.abs(var12[0]);
                     var12[1] = Math.abs(var12[1]);
                     float var18 = var12[0];
                     float var19 = var12[1];
                     float var20 = 1.0F;
                     float var21 = 1.0F;
                     sprfqja var42;
                     if (var18 == var19) {
                        var42 = var33;
                     } else if (var18 < var19) {
                        var20 = 1.0F;
                        var21 = var19 / var18;
                        var42 = var33;
                        var33.spr_u2539__u2520_(var20, var21);
                     } else {
                        if (var18 > var19) {
                           var20 = var18 / var19;
                           var21 = 1.0F;
                           var33.spr_u2539__u2520_(var20, var21);
                        }

                        var42 = var33;
                     }

                     var42.spr_u2539__u2520_(1.0F / var18, 1.0F / var19);
                     var33.spr_u2539__u2520_(2.0F, 2.0F);
                     if (var10 > 1.0F) {
                        var33.spr_u2539__u2520_(var18, var19);
                        var33.spr_u2539__u2520_(0.5F, 0.5F);
                        float var22 = Math.min(var18, var19);
                        Math.min(var20, var21);
                        var33.spr_u2539__u2520_(var10 / var20, var10 / var21);
                        float var43 = var18 * var10;
                        var43 = var19 * var10;
                        float var26 = 2.0F / var10;
                        if (var18 < var26) {
                           var33.spr_u2539__u2520_(var26 / var18, 1.0F);
                        }

                        if (var19 < var26) {
                           var33.spr_u2539__u2520_(1.0F, var26 / var19);
                        }
                     }

                     var31.spr_u00AE__u2154_(var33);
                     if (!arg7) {
                        arg0.spr_u2546__u00B6_(arg1.spr_u2120__u2013_(), var31);
                     }

                     var11.spr_u250F__u233B__uFEFF__u2014_(var33);
                                          var29 = false;
                     break label207;
                  }

                  if (arg2.spr_u2026_ != null) {
                     sprdrja var16 = spr_u258E__u233C__uFEFF__u2014_((sprdrja)arg2.spr_u2026_.spr_u322E__u20DE__u2013_());
                     sprfqja var17 = new sprfqja();
                     if (Math.abs(var15) > 0.0F) {
                        var17.spr_u2539__u2520_(1.0F / var15, 1.0F / var15);
                     }

                     var17.spr_u2539__u2520_(2.0F, 2.0F);
                     var16.spr_u00AE__u2154_(var17);
                     if (!arg7) {
                        arg0.spr_u2546__u00B6_(arg1.spr_u2120__u2013_(), var16);
                     }

                     var11.spr_u250F__u233B__uFEFF__u2014_(var17);
                     var29 = false;
                  } else {
                     var29 = false;
                  }
               } else {
                  var29 = false;
               }
            } finally {
               if (var29) {
                  if (!arg7) {
                     arg0.spr_u2550__u00B6_(var13);
                  }

               }
            }

                     }

         if (!arg7) {
            arg0.spr_u2550__u00B6_(var13);
            return var11;
         } else {
            return var11;
         }
      } else {
         return null;
      }
   }

   private static void spr_u222E__u233E__uFEFF__u2014_(sprfrja arg0, sprfvja arg1, Shape arg2, sprdvja arg3, sprdvja arg4, sprfqja[] arg5, boolean arg6) {
      if ((arg3 != null || arg4 != null) && (arg2 instanceof GeneralPath || arg2 instanceof Line2D)) {
         if (arg2 instanceof Line2D) {
            float var7;
            float var8;
            float var9;
            float var10;
            sprdvja var10000;
            label45: {
               var7 = (float)((Line2D)arg2).getP1().getX();
               var8 = (float)((Line2D)arg2).getP1().getY();
               var9 = (float)((Line2D)arg2).getP2().getX();
               var10 = (float)((Line2D)arg2).getP2().getY();
               if (arg3 != null) {
                  if (arg6) {
                     var10000 = arg4;
                     arg5[0] = arg1.spr_u3028__u233A__uFEFF__u2014_().spr_u2514__u233C__uFEFF__u2014_(arg1, var7, var8, var9, var10);
                     break label45;
                  }

                  arg1.spr_u3028__u233A__uFEFF__u2014_().spr_u2522__u233C__uFEFF__u2014_(arg0, arg1, var7, var8, var9, var10);
               }

               var10000 = arg4;
            }

            if (var10000 != null) {
               if (arg6) {
                  arg5[1] = arg1.spr_u2592__u233A__uFEFF__u2014_().spr_u2514__u233C__uFEFF__u2014_(arg1, var9, var10, var7, var8);
                  return;
               }

               arg1.spr_u2592__u233A__uFEFF__u2014_().spr_u2522__u233C__uFEFF__u2014_(arg0, arg1, var9, var10, var7, var8);
               return;
            }
         } else if (arg2 instanceof GeneralPath) {
            spricga var19;
            if ((var19 = sprxaga.spr_u203C__u2046__uFEFF__u2014_(arg2)).spr_u25A7__u2042__uFEFF__u2014_() || var19.spr_u2528__u2519_() < 2) {
               return;
            }

            float var15;
            float var16;
            float var20;
            float var21;
            sprdvja var24;
            label51: {
               var20 = var19.spr_u2156__u2509_().spr_u2546__uFEFF__u2014_();
               var21 = var19.spr_u2156__u2509_().spr_u3181_();
               float[] var22 = var19.spr_u25A8__u2042__uFEFF__u2014_();
               float var11 = var22[0];
               float var12 = var22[1];
               sprdrja var13;
               sprdrja var23 = var13 = new sprdrja();
               var23.spr_u21A0__u00AC_().spr_u252F__u2042__uFEFF__u2014_(arg2);
               var23.spr_u2587__u233C__uFEFF__u2014_();
               sprsuja[] var14 = var23.spr_u258D__u2515_();
               var15 = var14[var13.spr_u2528__u2519_() - 2].spr_u2546__uFEFF__u2014_();
               var16 = var14[var13.spr_u2528__u2519_() - 2].spr_u3181_();
               float var17 = var14[1].spr_u2546__uFEFF__u2014_();
               float var18 = var14[1].spr_u3181_();
               if (arg3 != null) {
                  if (arg6) {
                     var24 = arg4;
                     arg5[0] = arg1.spr_u3028__u233A__uFEFF__u2014_().spr_u2514__u233C__uFEFF__u2014_(arg1, var11, var12, var17, var18);
                     break label51;
                  }

                  arg1.spr_u3028__u233A__uFEFF__u2014_().spr_u2522__u233C__uFEFF__u2014_(arg0, arg1, var11, var12, var17, var18);
               }

               var24 = arg4;
            }

            if (var24 != null) {
               if (arg6) {
                  arg5[1] = arg1.spr_u2592__u233A__uFEFF__u2014_().spr_u2514__u233C__uFEFF__u2014_(arg1, var20, var21, var15, var16);
                  return;
               }

               arg1.spr_u2592__u233A__uFEFF__u2014_().spr_u2522__u233C__uFEFF__u2014_(arg0, arg1, var20, var21, var15, var16);
            }
         }

      }
   }

   private static float[] spr_u2582__u233C__uFEFF__u2014_(sprdrja arg0, sprdrja arg1, float arg2, sprtnca<Boolean> arg3, sprtnca<Boolean> arg4) {
      float[] var10000 = new float[2];
      boolean var10002 = true;
      var10000[0] = 0.0F;
      var10000[1] = 0.0F;
      float[] var5 = var10000;
      if (arg0 != null && arg1 != null && arg0.spr_u2528__u2519_() >= 2 && arg1.spr_u2528__u2519_() >= 1) {
         sprsuja[] var7;
         sprsuja[] var36 = var7 = ((sprdrja)arg0.spr_u322E__u20DE__u2013_()).spr_u258D__u2515_();
         sprsuja var8 = var36[var36.length - 2];
         sprsuja var9 = var7[var7.length - 1];
         sprfqja var10 = new sprfqja();
         var10.spr_uFE34__u2520_(-90.0F);
         var10.spr_uFE34__u2520_((float)Math.toDegrees(sprudga.spr_u25D1__u2020__uFEFF__u2014_(var8, var9)));
         sprdrja var27;
         sprdrja var37 = var27 = (sprdrja)arg1.spr_u322E__u20DE__u2013_();
         var37.spr_u00AE__u2154_(var10);
         sprfqja var10001 = new sprfqja();
         var10001.spr_u252F__u00A9_(var9.spr_u2546__uFEFF__u2014_(), var9.spr_u3181_());
         var37.spr_u00AE__u2154_(var10001);
         int var11 = -1;
         int var12 = -1;
         boolean var13 = true;

         int var14;
         for(int var38 = var14 = var7.length - 1; var38 > 0; var38 = var14) {
            sprdrja var15 = (sprdrja)var27.spr_u322E__u20DE__u2013_();
            if (arg2 >= 1.5F) {
               var15.spr_u251B__u233C__uFEFF__u2014_(new sprfvja(sprmqja.spr_u254B__u25A1_(), arg2));
            }

            double var16 = sprudga.spr_u25D1__u2020__uFEFF__u2014_(var7[var14 - 1], var7[var14]);
            sprfqja var18 = new sprfqja();
            var18.spr_uFE34__u2520_(-((float)Math.toDegrees(var16)));
            var15.spr_u00AE__u2154_(var18);
            sprdrja var19 = new sprdrja();
            var19.spr_u2157__u2508_(var7[var14 - 1], var7[var14]);
            var19.spr_u232D__u2519_();
            var19.spr_u00AE__u2154_(var18);
            sprgeja var20 = var19.spr_u258D__u2515_()[1].spr_u2546__uFEFF__u2014_() >= var19.spr_u258D__u2515_()[0].spr_u2546__uFEFF__u2014_() ? new sprgeja(var19.spr_u258D__u2515_()[0].spr_u2546__uFEFF__u2014_(), var19.spr_u258D__u2515_()[0].spr_u3181_() - arg2 / 2.0F, var19.spr_u258D__u2515_()[1].spr_u2546__uFEFF__u2014_() - var19.spr_u258D__u2515_()[0].spr_u2546__uFEFF__u2014_(), arg2) : new sprgeja(var19.spr_u258D__u2515_()[1].spr_u2546__uFEFF__u2014_(), var19.spr_u258D__u2515_()[1].spr_u3181_() - arg2 / 2.0F, var19.spr_u258D__u2515_()[0].spr_u2546__uFEFF__u2014_() - var19.spr_u258D__u2515_()[1].spr_u2546__uFEFF__u2014_(), arg2);
            if (var15.spr_u251C__u233C__uFEFF__u2014_().spr_u2021__u2339__uFEFF__u2014_(var20) && var15.intersects((double)var20.spr_u2546__uFEFF__u2014_(), (double)var20.spr_u3181_(), (double)var20.spr_u222B__u00AC_(), (double)var20.spr_u2525__uFEFF__u2014_())) {
               if (var11 == -1 || var11 > var14) {
                  var11 = var14;
               }

               if (var12 == -1 || var12 < var14) {
                  var12 = var14;
               }
            }

            if (!var15.getBounds().contains((double)var20.spr_u2546__uFEFF__u2014_(), (double)var20.spr_u3181_(), (double)var20.spr_u222B__u00AC_(), (double)var20.spr_u2525__uFEFF__u2014_())) {
               var13 = false;
            }

            --var14;
         }

         arg4.spr_u2031_ = var13;
         var37 = (sprdrja)var27.spr_u322E__u20DE__u2013_();
         var37.spr_u2587__u233C__uFEFF__u2014_();
         sprsuja[] var28 = var37.spr_u258D__u2515_();
         boolean var29 = var11 == -1 && var12 == -1;
         int var17 = -1;
         int var30 = -1;

         int var31;
         for(int var40 = var31 = var7.length - 1; var40 > 0; var40 = var31) {
            int var33;
            for(int var41 = var33 = var28.length - 1; var41 > 0; var41 = var33) {
               sprsuja var21;
               if ((var21 = sprudga.spr_u2590__u2046__uFEFF__u2014_(var28[var33], var28[var33 - 1], var7[var31], var7[var31 - 1])) != null) {
                  if (sprudga.spr_u203B__u2046__uFEFF__u2014_(var28[var33], var28[var33 - 1], var21) && sprudga.spr_u203B__u2046__uFEFF__u2014_(var7[var31], var7[var31 - 1], var21)) {
                     arg3.spr_u2031_ = true;
                  }

                  if (var17 == -1 || var17 > var31) {
                     var17 = var31;
                  }

                  if (var30 == -1 || var30 < var31) {
                     var30 = var31;
                  }
               }

               --var33;
            }

            --var31;
         }

         boolean flag31 = var17 == -1 && var30 == -1;
         if (var29 && flag31) {
            return var5;
         } else {
            float var34 = 0.0F;
            float var35 = 0.0F;
            float var22 = -1.0F;
            if (var29) {
               var12 = var30;
            }

            int var23 = 0;

            int var24;
            for(int var42 = var24 = var28.length - 1; var42 > 0; var42 = var24) {
               sprsuja var25;
               if ((var25 = sprudga.spr_u2590__u2046__uFEFF__u2014_(var28[var24], var28[var24 - 1], var7[var12], var7[var12 - 1])) != null) {
                  float var26 = sprudga.spr_u2547__u2046__uFEFF__u2014_(var25, var9);
                  if (sprudga.spr_u203B__u2046__uFEFF__u2014_(var28[var24], var28[var24 - 1], var25)) {
                     if (var26 > var34) {
                        var34 = var26;
                     }

                     if (var26 < var22 || var22 == -1.0F) {
                        var22 = var26;
                     }

                     ++var23;
                  }
               }

               --var24;
            }

            var5[0] = var22;
            var5[1] = var34;
            return var5;
         }
      } else {
         return var5;
      }
   }

   private static /* synthetic */ sprdrja spr_u258E__u233C__uFEFF__u2014_(sprdrja arg0) {
        int n;
        sprdrja[] sprdrjaArray = arg0.spr_u00AC__u233E__uFEFF__u2014_(false);
        Area area = new Area();
        sprdrja[] sprdrjaArray2 = sprdrjaArray;
        int n2 = sprdrjaArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            sprdrja sprdrja2 = sprdrjaArray2[n];
            area.add(new Area(sprxaga.spr_u2583__u2046__uFEFF__u2014_((Shape)((Object)sprdrja2))));
            n3 = ++n;
        }
        return sprxaga.spr_u2500__u2046__uFEFF__u2014_((Shape)area);
    }
   private boolean spr_u252A__u233C__uFEFF__u2014_/* $VF was: spr┪⌼﻿— */(int[] first, int[] second) {
      if (first == null || second == null) {
         return false;
      }

      first[0] = this.spr_u203C_;
      second[0] = this.spr_u201D_;
      return true;
   }

   private boolean spr_u2153__u233C__uFEFF__u2014_/* $VF was: spr⅓⌼﻿— */(int first, int second) {
      this.spr_u203C_ = first;
      this.spr_u201D_ = second;
      return true;
   }

   private boolean spr_u2520__u233E__uFEFF__u2014_/* $VF was: spr┠⌾﻿— */() {
      return this.spr_u2447__u233E__uFEFF__u2014_/* $VF was: spr⑇⌾﻿— */();
   }

   private boolean spr_u2447__u233E__uFEFF__u2014_/* $VF was: spr⑇⌾﻿— */() {
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.dispose();
         this.spr_u2026_ = null;
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.dispose();
         this.spr_u2031_ = null;
      }

      return true;
   }

   private boolean spr_u25CD__u233C__uFEFF__u2014_/* $VF was: spr◍⌼﻿— */(sprtnca<sprdvja> holder) {
      if (holder == null) {
         return false;
      }

      return this.spr_u2532__u233C__uFEFF__u2014_/* $VF was: spr┲⌼﻿— */(holder);
   }

   private boolean spr_u2532__u233C__uFEFF__u2014_/* $VF was: spr┲⌼﻿— */(sprtnca<sprdvja> holder) {
      if (holder == null) {
         return false;
      }

      sprdvja copy = new sprdvja();
      spr_u2553__u233E__uFEFF__u2014_/* $VF was: spr╓⌾﻿— */(this, copy);
      holder.spr_u2031_ = copy;
      return true;
   }

   private static sprdvja spr_u258A__u233C__uFEFF__u2014_/* $VF was: spr▊⌼﻿— */(sprdvja source) {
      switch (source.spr_u2020_) {
         case 0:
            sprdvja copy = new sprdvja();
            spr_u2553__u233E__uFEFF__u2014_/* $VF was: spr╓⌾﻿— */(source, copy);
            return copy;
         case 1:
            return new sprtkja(source);
         default:
            source.spr_u2520__u233E__uFEFF__u2014_/* $VF was: spr┠⌾﻿— */();
            throw new sprrdia();
      }
   }


private static /* synthetic */ boolean spr_u252F__u233C__uFEFF__u2014_(sprdrja arg0) {
        sprdrja sprdrja2;
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        block9: {
            sprdrja sprdrja3 = arg0;
            sprsuja[] sprsujaArray = sprdrja3.spr_u258D__u2515_();
            byte[] byArray = sprdrja3.spr_u203B__u2516_();
            int n6 = 0;
            n5 = 1;
            n4 = 0;
            n3 = 0;
            int n7 = n2 = 0;
            while (n7 < sprsujaArray.length) {
                if (n6 + n5 + n4 + n3 == 4) {
                    n = n6;
                    break block9;
                }
                if (sprsujaArray[n2].spr_u2546__uFEFF__u2014_() >= 0.0f) {
                    if (sprsujaArray[n2].spr_u3181_() >= 0.0f) {
                        n6 = 1;
                    } else {
                        n3 = 1;
                    }
                } else if (sprsujaArray[n2].spr_u3181_() >= 0.0f) {
                    n5 = 1;
                } else {
                    n4 = 1;
                }
                n7 = ++n2;
            }
            n = n6;
        }
        if (n + n5 + n4 + n3 == 4) {
            return true;
        }
        n2 = 999999;
        float f = 0.5f;
        sprdrja sprdrja4 = sprdrja2 = (sprdrja)arg0.spr_u322E__u20DE__u2013_();
        sprdrja4.spr_u2587__u233C__uFEFF__u2014_();
        boolean bl = sprdvja.spr_u2518__u233E__uFEFF__u2014_(sprdrja4, 0.0f, -n2, 0.0f, n2, f);
        return bl && sprdrja2.spr_u232B__u233E__uFEFF__u2014_() || sprdvja.spr_u2518__u233E__uFEFF__u2014_(sprdrja2, 0.0f, 0.0f, n2, 0.0f, f) && bl;
    }


private static /* synthetic */ void spr_u2505__u233E__uFEFF__u2014_(sprfqja arg0, float arg1, float arg2, float arg3, float arg4) {
        if (arg2 != 0.0f && arg1 != 0.0f) {
            if (arg2 > arg1) {
                if (arg2 >= 1.0f && arg1 >= 1.0f) {
                    arg0.spr_u2539__u2520_(arg2 / arg1, arg2 / arg1);
                    return;
                }
                arg0.spr_u2539__u2520_(2.0f * (arg2 / arg1), 2.0f * (arg2 / arg1));
                return;
            }
            if (arg2 < arg1) {
                if (arg2 >= 1.0f && arg1 >= 1.0f) {
                    arg0.spr_u2539__u2520_(arg1 / arg2, arg1 / arg2);
                    return;
                }
                arg0.spr_u2539__u2520_(2.0f * (arg1 / arg2), 2.0f * (arg1 / arg2));
                return;
            }
            if (arg2 > 1.0f) {
                float f = arg2;
                arg0.spr_u2539__u2520_(f, f);
                return;
            }
            sprfqja sprfqja2 = arg0;
            if (arg2 == 1.0f) {
                sprfqja2.spr_u2539__u2520_(2.0f, 2.0f);
                return;
            }
            sprfqja2.spr_u2539__u2520_(4.0f / arg2, 4.0f / arg2);
            return;
        }
        if (Math.abs(arg2) != 0.0f) {
            if (arg2 > 1.0f) {
                float f = arg2;
                arg0.spr_u2539__u2520_(f, f);
                return;
            }
            sprfqja sprfqja3 = arg0;
            if (arg2 == 1.0f) {
                sprfqja3.spr_u2539__u2520_(2.0f, 2.0f);
                return;
            }
            sprfqja3.spr_u2539__u2520_(4.0f / arg2, 4.0f / arg2);
            return;
        }
        if (Math.abs(arg1) != 0.0f) {
            if (arg2 > 1.0f) {
                float f = arg1;
                arg0.spr_u2539__u2520_(f, f);
                return;
            }
            sprfqja sprfqja4 = arg0;
            if (arg2 == 1.0f) {
                sprfqja4.spr_u2539__u2520_(2.0f, 2.0f);
                return;
            }
            sprfqja4.spr_u2539__u2520_(4.0f / arg1, 4.0f / arg1);
            return;
        }
        arg0.spr_u2539__u2520_(2.0f, 2.0f);
    }


private static /* synthetic */ boolean spr_u222B__u233E__uFEFF__u2014_(sprfrja arg0, sprdvja arg1) {
        if (arg0 == null || arg1 == null) {
            return false;
        }
        throw new sprrdia();
    }


private static /* synthetic */ void spr_u2542__u233E__uFEFF__u2014_(sprdrja arg0, float arg1) {
        sprdrja sprdrja2 = arg0;
        byte[] byArray = sprdrja2.spr_u203B__u2516_();
        sprsuja[] sprsujaArray2 = sprdrja2.spr_u258D__u2515_();
        if (sprudga.spr_u2547__u2046__uFEFF__u2014_((sprsuja)sprsujaArray2[sprsujaArray2.length - 1], (sprsuja)sprsujaArray2[sprsujaArray2.length - 2]) >= arg1) {
            return;
        }
        byte[] byArray2 = null;
        sprsuja[] sprsujaArray3 = null;
        if (byArray[byArray.length - 1] == 3) {
            int n;
            sprdrja sprdrja3 = new sprdrja();
            sprsuja[] sprsujaArray4 = new sprsuja[3];
            sprsujaArray4[0] = sprsujaArray2[sprsujaArray2.length - 3];
            sprsujaArray4[1] = sprsujaArray2[sprsujaArray2.length - 2];
            sprsujaArray4[2] = sprsujaArray2[sprsujaArray2.length - 1];
            sprdrja3.spr_u2157__u2519_(sprsujaArray4);
            sprdrja sprdrja4 = sprdrja3;
            sprdrja4.spr_u2593__u233C__uFEFF__u2014_(new sprfqja(), arg1);
            byte[] byArray3 = sprdrja3.spr_u203B__u2516_();
            sprsuja[] sprsujaArray5 = sprdrja4.spr_u258D__u2515_();
            byArray2 = new byte[byArray.length - 3 + byArray3.length - 1];
            sprsujaArray3 = new sprsuja[sprsujaArray2.length - 3 + sprsujaArray5.length - 1];
            int n2 = n = 0;
            while (n2 < byArray2.length) {
                if (n < byArray.length - 3) {
                    int n3 = n;
                    byArray2[n3] = byArray[n3];
                    int n4 = n;
                    sprsujaArray3[n4] = sprsujaArray2[n4];
                } else {
                    int n5 = n;
                    byArray2[n5] = byArray3[n5 - (byArray.length - 3)];
                    int n6 = n;
                    sprsujaArray3[n6] = sprsujaArray5[n6 - (sprsujaArray2.length - 3)];
                }
                n2 = ++n;
            }
        } else {
            int n;
            byArray2 = new byte[byArray.length - 1];
            sprsujaArray3 = new sprsuja[sprsujaArray2.length - 1];
            int n7 = n = 0;
            while (n7 < byArray2.length) {
                int n8 = n;
                byArray2[n8] = byArray[n8];
                int n9 = n++;
                sprsujaArray3[n9] = sprsujaArray2[n9];
                n7 = n;
            }
        }
        if (arg0.spr_u21A0__u00AC_().spr_u25A7__u2042__uFEFF__u2014_()) {
            byte[] byArray4 = byArray2;
            int n = byArray2.length - 1;
            byArray4[n] = (byte)(byArray4[n] | 0x80);
        }
        arg0.spr_u2546__u233C__uFEFF__u2014_(sprsujaArray3, byArray2);
    }


private static /* synthetic */ boolean spr_u2518__u233E__uFEFF__u2014_(sprdrja arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        int n;
        sprdrja sprdrja2 = arg0;
        sprsuja[] sprsujaArray = sprdrja2.spr_u258D__u2515_();
        byte[] byArray = sprdrja2.spr_u203B__u2516_();
        sprsuja sprsuja2 = new sprsuja(arg1, arg2);
        sprsuja sprsuja3 = new sprsuja(arg1 + arg3, arg2 + arg4);
        int n2 = 0;
        int n3 = -1;
        int n4 = n = 0;
        while (n4 < sprsujaArray.length) {
            sprdrja sprdrja3;
            sprsuja[] sprsujaArray2;
            int n5 = n + 1;
            if ((byArray[n] & 0x80) != 0 && n3 == n - 1) {
                n5 = n2;
                n2 = n + 1;
                n3 = n--;
                sprsujaArray2 = sprsujaArray;
            } else if (n == sprsujaArray.length - 1) {
                if ((byArray[n] & 0x80) == 0) break;
                n5 = 0;
                n3 = n;
                sprsujaArray2 = sprsujaArray;
            } else {
                n3 = n;
                sprsujaArray2 = sprsujaArray;
            }
            sprsuja sprsuja4 = sprudga.spr_u2590__u2046__uFEFF__u2014_((sprsuja)sprsujaArray2[n3], (sprsuja)sprsujaArray[n5], (sprsuja)sprsuja3, (sprsuja)sprsuja2);
            if (sprsuja4 != null && sprudga.spr_u2544__u2046__uFEFF__u2014_((sprsuja)sprsujaArray[n3], (sprsuja)sprsujaArray[n5], (sprsuja)sprsuja4, (float)arg5) && sprudga.spr_u2544__u2046__uFEFF__u2014_((sprsuja)sprsuja3, (sprsuja)sprsuja2, (sprsuja)sprsuja4, (float)arg5)) {
                return true;
            }
            double d = sprudga.spr_u25D1__u2020__uFEFF__u2014_((sprsuja)sprsujaArray[n3], (sprsuja)sprsujaArray[n5]);
            sprdrja sprdrja4 = new sprdrja();
            sprdrja4.spr_u2157__u2508_(sprsujaArray[n3], sprsujaArray[n5]);
            sprfqja sprfqja2 = new sprfqja(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
            sprfqja2.spr_uFE34__u2520_((float)(-Math.toDegrees(d)));
            sprdrja4.spr_u00AE__u2154_(sprfqja2);
            sprdrja sprdrja5 = sprdrja3 = new sprdrja();
            sprdrja3.spr_u2157__u2508_(sprsuja2, sprsuja3);
            sprdrja5.spr_u00AE__u2154_(sprfqja2);
            if (sprdrja5.intersects(sprdrja4.getBounds2D().getMinX() - (double)arg5, sprdrja4.getBounds2D().getMinY() - (double)arg5, sprdrja4.getBounds2D().getWidth() + (double)(arg5 * 2.0f), (double)(arg5 * 2.0f))) {
                return true;
            }
            n4 = ++n;
        }
        return false;
    }


private /* synthetic */ boolean spr_u2030__u233E__uFEFF__u2014_(sprfrja arg0) {
        if (arg0 == null) {
            return false;
        }
        return sprdvja.spr_u222B__u233E__uFEFF__u2014_(arg0, this);
    }

}
