package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.spraxfa;
import com.spire.presentation.packages.sprdlja;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprfsz;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprgvja;
import com.spire.presentation.packages.spricja;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnwfa;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprutja;
import com.spire.presentation.packages.spruwfa;
import com.spire.presentation.packages.sprvoja;
import com.spire.presentation.packages.sprxlia;
import com.spire.presentation.packages.sprycga;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;
import java.awt.Color;
import java.awt.Paint;

public final class sprwuja extends spricja {
   private boolean spr_u00AC_;
   private sprgeja spr_uFE3B_ ;
   private sprvoja spr_u203B_;
   private sprdlja spr_u00A7_;
   public int spr_u2046_;
   private static final double spr_u2122_ = 45.0;
   private boolean spr_u2021_;
   private sprsuja spr_u2022_;
   private spraxfa spr_u00AE_;
   private boolean spr_u00A9_ ;
   private sprsuja spr_u2019_;
   private boolean spr_u00B6_;
   private sprmqja spr_u201C_;
   private double spr_u2018_;
   public float spr_u2020_;
   public float spr_u2026_;
   private boolean spr_u203C_ ;
   private sprmqja spr_u2031_;

   public void spr_u232B__u233C__uFEFF__u2014_/* $VF was: spr⌫⌼﻿— */(float f) {
      this.spr_u25A2__u233B__uFEFF__u2014_/* $VF was: spr▢⌻﻿— */(f, 1.0F);
   }

   

   public sprgeja spr_u2534__u2026_/* $VF was: spr┴… */() {
      return this.spr_uFE3B_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public void spr_u2535__u00B6_/* $VF was: spr┵¶ */(float f, float f1) {
      this.spr_u2539__u232D__uFEFF__u2014_/* $VF was: spr┹⌭﻿— */(f, f1);
   }

   

   public sprfqja spr_u203B__u2122_/* $VF was: spr※™ */() {
      return this.spr_u25A4__u2518_/* $VF was: spr▤┘ */();
   }

   

   public void spr_u2535__u233B__uFEFF__u2014_/* $VF was: spr┵⌻﻿— */(sprvoja sprvoja) {
      if (sprvoja == null) {
         throw new sprdmia(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */(",m\u0016y\u001f,\u0015jZ+\fm\u0016y\u001f+Zo\u001bb\u0014c\u000e,\u0018iZb\u000f`\u0016"));
      }

      if (sprvoja.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */().length != sprvoja.spr_u2513__u233E__uFEFF__u2014_/* $VF was: spr┓⌾﻿— */().length) {
         throw new sprawja(sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("kKH[\\]MK]\u000e]GX^X]V@\u0019KAM\\K]]\u0019OK\\XW\u0019]PT\\"));
      }

      if (sprvoja.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */().length <= 1
         || sprvoja.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */()[0] == 0.0F
            && sprvoja.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */()[sprvoja.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */().length - 1] == 1.0F) {
         this.spr_u00AC_ = true;
         this.spr_u203B_ = sprvoja;
         sprdlja sprdlja;
         (sprdlja = new sprdlja()).spr_u2556__u233E__uFEFF__u2014_/* $VF was: spr╖⌾﻿— */(sprvoja.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */());
         sprmqja[] asprmqja1 = new sprmqja[sprvoja.spr_u2513__u233E__uFEFF__u2014_/* $VF was: spr┓⌾﻿— */().length];
         boolean flag = true;
         sprmqja[] asprmqja = asprmqja1;
         sprmqja sprmqjaxx = this.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */()[0];
         sprmqja sprmqjax = this.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */()[1];
         int i = (sprmqjax.spr_u2026__u00A9_/* $VF was: spr…© */() & 255) - (sprmqjaxx.spr_u2026__u00A9_/* $VF was: spr…© */() & 255);
         int j = (sprmqjax.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() & 255) - (sprmqjaxx.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() & 255);
         int k = (sprmqjax.spr_u2584__u2020_/* $VF was: spr▄† */() & 255) - (sprmqjaxx.spr_u2584__u2020_/* $VF was: spr▄† */() & 255);
         int l = (sprmqjax.spr_u2512__u00AC_/* $VF was: spr┒¬ */() & 255) - (sprmqjaxx.spr_u2512__u00AC_/* $VF was: spr┒¬ */() & 255);

         int i1;
         for (int j1 = i1 = 0; j1 < asprmqja.length; j1 = i1) {
            int k1 = i1;
            sprmqja sprmqjaxx__local110_21 = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
               (sprmqjaxx.spr_u2026__u00A9_/* $VF was: spr…© */() & 255) + (int)(i * sprvoja.spr_u2513__u233E__uFEFF__u2014_/* $VF was: spr┓⌾﻿— */()[i1]),
               (sprmqjaxx.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() & 255) + (int)(j * sprvoja.spr_u2513__u233E__uFEFF__u2014_/* $VF was: spr┓⌾﻿— */()[i1]),
               (sprmqjaxx.spr_u2584__u2020_/* $VF was: spr▄† */() & 255) + (int)(k * sprvoja.spr_u2513__u233E__uFEFF__u2014_/* $VF was: spr┓⌾﻿— */()[i1]),
               (sprmqjaxx.spr_u2512__u00AC_/* $VF was: spr┒¬ */() & 255) + (int)(l * sprvoja.spr_u2513__u233E__uFEFF__u2014_/* $VF was: spr┓⌾﻿— */()[i1])
            );
            i1++;
            asprmqja[k1] = sprmqjaxx__local110_21;
         }

         sprdlja.spr_u233E__u322B__u20E1_/* $VF was: spr⌾㈫⃡ */(asprmqja);
         this.spr_u2444__u233C__uFEFF__u2014_/* $VF was: spr⑄⌼﻿— */(sprdlja);
      } else {
         throw new sprquha(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u001b~\u001ba\u001fx\u001f~]\u007fZz\u001b`\u000fiZe\t,\u0013b\fm\u0016e\u001e"));
      }
   }

   public void spr_u2547__u00A7_/* $VF was: spr╇§ */() {
      this.spr_u251F__u232D__uFEFF__u2014_/* $VF was: spr┟⌭﻿— */();
   }

   public void spr_u2594__u00B6_/* $VF was: spr▔¶ */(sprfqja sprfqja) {
      this.spr_u232E__u232D__uFEFF__u2014_/* $VF was: spr⌮⌭﻿— */(sprfqja, 0);
   }

   public sprsuja[] spr_u25A0__u233B__uFEFF__u2014_/* $VF was: spr■⌻﻿— */(float f, float f1, float f2, float f3, float f4) {
      float f5 = f2 - f;
      float f6 = f3 - f1;
      sprsuja sprsuja = new sprsuja(f + f5 / 2.0F, f1 + f6 / 2.0F);
      float f7 = f5 * Math.abs((float)Math.cos(f4 * Math.PI / 180.0)) + f6 * Math.abs((float)Math.sin(f4 * Math.PI / 180.0));
      sprsuja[] asprsuja1 = new sprsuja[2];
      boolean flag = true;
      boolean flag1 = false;
      asprsuja1[0] = new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f7 / 2.0F, sprsuja.spr_u3181_());
      asprsuja1[1] = new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f7 / 2.0F, sprsuja.spr_u3181_());
      sprsuja[] asprsuja = asprsuja1;
      sprfqja sprfqjax;
      sprfqja sprfqjax__local147_15 = sprfqjax = new sprfqja();
      sprfqjax__local147_15.spr_u203C__u2520_/* $VF was: spr‼┠ */(f4, sprsuja.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      sprfqjax__local147_15.spr_u2525__u2515_/* $VF was: spr┥┕ */(asprsuja);
      return asprsuja;
   }

   public void spr_u215F__u00A7_/* $VF was: spr⅟§ */(float f) {
      this.spr_u2583__u232D__uFEFF__u2014_/* $VF was: spr▃⌭﻿— */(f, 0);
   }

   public void spr_u00A9__u00B6_/* $VF was: spr©¶ */(float f, float f1, int i) {
      this.spr_u2594__u232D__uFEFF__u2014_/* $VF was: spr▔⌭﻿— */(f, f1, i);
   }

   public void spr_u21AE__u233B__uFEFF__u2014_(float arg0, float arg1) {
      int recoveredValue0 = (arg0 < 0.0F ? -1 : arg0 == 0.0F ? 0 : 1);
      if (recoveredValue0 < 0) {
         com.spire.presentation.packages.sprquha recoveredValue4 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("~X\\XC\\Z\\\\\u0019GJ\u000eP@OOUG]"))))));
         throw recoveredValue4;
      } else {
         int recoveredValue5 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
         if (recoveredValue5 > 0) {
            com.spire.presentation.packages.sprquha recoveredValue9 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("~X\\XC\\Z\\\\\u0019GJ\u000eP@OOUG]"))))));
            throw recoveredValue9;
         } else {
            int recoveredValue10 = (arg1 < 0.0F ? -1 : arg1 == 0.0F ? 0 : 1);
            if (recoveredValue10 < 0) {
               com.spire.presentation.packages.sprquha recoveredValue14 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("~X\\XC\\Z\\\\\u0019GJ\u000eP@OOUG]"))))));
               throw recoveredValue14;
            } else {
               int recoveredValue15 = (arg1 > 1.0F ? 1 : arg1 == 1.0F ? 0 : -1);
               if (!(recoveredValue15 <= 0)) {
                  com.spire.presentation.packages.sprquha recoveredValue19 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("~X\\XC\\Z\\\\\u0019GJ\u000eP@OOUG]"))))));
                  throw recoveredValue19;
               }
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AC_ = ((0 & 1) != 0);
               boolean recoveredValue20 = this.spr_u2540__u233B__uFEFF__u2014_((float)(arg0), (float)(arg1));
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = null;
               return;
            }
         }
      }
   }

   

   public float spr_u2447__u00B6_/* $VF was: spr⑇¶ */() {
      return (float)this.spr_u2018_;
   }

   public sprmqja[] spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */() {
      sprmqja[] asprmqja = sprjgga.spr_u215A__u2042__uFEFF__u2014_/* $VF was: spr⅚⁂﻿— */(sprmqja.class, 2);
      this.spr_u2031_.spr_u2046__u233E__uFEFF__u2014_/* $VF was: spr⁆⌾﻿— */(asprmqja[0]);
      this.spr_u201C_.spr_u2046__u233E__uFEFF__u2014_/* $VF was: spr⁆⌾﻿— */(asprmqja[1]);
      return asprmqja;
   }

   

   public void spr_u25A2__u233B__uFEFF__u2014_(float arg0, float arg1) {
      int recoveredValue0 = (arg0 < 0.0F ? -1 : arg0 == 0.0F ? 0 : 1);
      if (recoveredValue0 < 0) {
         com.spire.presentation.packages.sprquha recoveredValue4 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprriia.spr_u2156__u201C_((java.lang.String)(("\\\u001b~\u001ba\u001fx\u001f~Ze\t,\u0013b\fm\u0016e\u001e"))))));
         throw recoveredValue4;
      } else {
         int recoveredValue5 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
         if (recoveredValue5 > 0) {
            com.spire.presentation.packages.sprquha recoveredValue9 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprriia.spr_u2156__u201C_((java.lang.String)(("\\\u001b~\u001ba\u001fx\u001f~Ze\t,\u0013b\fm\u0016e\u001e"))))));
            throw recoveredValue9;
         } else {
            int recoveredValue10 = (arg1 < 0.0F ? -1 : arg1 == 0.0F ? 0 : 1);
            if (recoveredValue10 < 0) {
               com.spire.presentation.packages.sprquha recoveredValue14 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprriia.spr_u2156__u201C_((java.lang.String)(("\\\u001b~\u001ba\u001fx\u001f~Ze\t,\u0013b\fm\u0016e\u001e"))))));
               throw recoveredValue14;
            } else {
               int recoveredValue15 = (arg1 > 1.0F ? 1 : arg1 == 1.0F ? 0 : -1);
               if (!(recoveredValue15 <= 0)) {
                  com.spire.presentation.packages.sprquha recoveredValue19 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprriia.spr_u2156__u201C_((java.lang.String)(("\\\u001b~\u001ba\u001fx\u001f~Ze\t,\u0013b\fm\u0016e\u001e"))))));
                  throw recoveredValue19;
               }
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AC_ = ((0 & 1) != 0);
               boolean recoveredValue20 = this.spr_u233C__u233B__uFEFF__u2014_((float)(arg0), (float)(arg1));
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = null;
               return;
            }
         }
      }
   }

   public void spr_u222D__u233B__uFEFF__u2014_/* $VF was: spr∭⌻﻿— */() {
      this.spr_u00B6_ = true;
   }

   

   public sprsuja spr_u3004__u2509_/* $VF was: spr〄┉ */() {
      return this.spr_u2022_;
   }

   public void spr_u2444__u233C__uFEFF__u2014_/* $VF was: spr⑄⌼﻿— */(sprdlja sprdlja) {
      this.spr_u203C_ = true;
      if (sprdlja == null) {
         throw new sprkyja(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0015`\u0015~8`\u001fb\u001e"));
      }

      if (sprdlja.spr_u2020__u250D_/* $VF was: spr†┍ */() != null && sprdlja.spr_u2020__u250D_/* $VF was: spr†┍ */().length != 0) {
         this.spr_u00A7_ = sprdlja;
         sprdlja.spr_u2020__u250D_/* $VF was: spr†┍ */()[0].spr_u2046__u233E__uFEFF__u2014_/* $VF was: spr⁆⌾﻿— */(this.spr_u2031_);
         sprdlja.spr_u2020__u250D_/* $VF was: spr†┍ */()[sprdlja.spr_u2020__u250D_/* $VF was: spr†┍ */().length - 1].spr_u2046__u233E__uFEFF__u2014_/* $VF was: spr⁆⌾﻿— */(this.spr_u201C_);
         this.spr_u00AE_ = null;
      } else {
         throw new sprquha(sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("mVBV\\{B\\@]"));
      }
   }

   public sprdlja spr_u2026__u250B_/* $VF was: spr…┋ */() {
      if (!this.spr_u203C_) {
         throw new sprquha(
            sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\\\bc\ni\bx\u0003,\u0017y\txZn\u001f,\ti\u000e,\u000ecZmZz\u001b`\u0013hZO\u0015`\u0015~8`\u001fb\u001e,\u0015n\u0010i\u0019xZx\u0015,\u000f\u007f\u001f,\u0013b\u000ei\b|\u0015`\u001bx\u0013c\u0014,\u0019c\u0016c\b\u007fT,9c\u0016c\bN\u0016i\u0014hZc\u0018f\u001fo\u000e\u007fZa\u000f\u007f\u000e,\u0018iZo\u0015b\tx\by\u0019x\u001fhZ{\u0013x\u0012,\u000ed\u001f,\tm\u0017iZb\u000fa\u0018i\b,\u0015jZ|\u0015\u007f\u0013x\u0013c\u0014\u007fZm\u0014hZo\u0015`\u0015~Zz\u001b`\u000fi\t\"Z\\\u0015\u007f\u0013x\u0013c\u0014\u007fZa\u000f\u007f\u000e,\u0018iZn\u001fx\ri\u001fbZ<T<Zm\u0014hZ=T<V,K\"J,\u0013b\u001ee\u0019m\u000ee\u0014kZx\u0012iZ`\u001b\u007f\u000e,\u001f`\u001fa\u001fb\u000e,\u0013bZx\u0012iZm\b~\u001buT"
            )
         );
      } else {
         return this.spr_u00A7_;
      }
   }

   public void spr_u252A__u250A_/* $VF was: spr┪┊ */(int i) {
      if (i == 4) {
         throw new sprquha(sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\\^[TKWZ\u0019\tOOU[\\\t\u0019GJ\u000eP@OOUG]"));
      }

      if (i >= 0 && i <= 4) {
         this.spr_u2046_ = i;
      } else {
         throw new sprutja("value");
      }
   }

   public sprvoja spr_u252F__u2547_/* $VF was: spr┯╇ */() {
      return this.spr_u203C_ ? null : this.spr_u203B_;
   }

   public void spr_u2521__u2122_/* $VF was: spr┡™ */(sprfqja sprfqja) {
      this.spr_u253F__u232D__uFEFF__u2014_/* $VF was: spr┿⌭﻿— */(sprfqja);
   }

   public sprsuja spr_u2525__u250A_/* $VF was: spr┥┊ */() {
      return this.spr_u2019_;
   }

   public void spr_u2046__u00A7_/* $VF was: spr⁆§ */(float f, float f1, int i) {
      this.spr_u2541__u232D__uFEFF__u2014_/* $VF was: spr╁⌭﻿— */(f, f1, i);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprwuja sprwuja;
      if ((sprwuja = (sprwuja)this.spr_u322D__u20DF__u232D__uFEFF__u2014_/* $VF was: spr㈭⃟⌭﻿— */()).spr_u00AE_ != null) {
         sprwuja.spr_u00AE_ = null;
      }

      if (this.spr_u00A7_ != null) {
         sprwuja.spr_u00A7_ = new sprdlja();
         if (this.spr_u00A7_.spr_u2020__u250D_/* $VF was: spr†┍ */() != null) {
            sprwuja.spr_u00A7_.spr_u233E__u322B__u20E1_/* $VF was: spr⌾㈫⃡ */((sprmqja[])this.spr_u00A7_.spr_u2020__u250D_/* $VF was: spr†┍ */().clone());
         }

         if (this.spr_u00A7_.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */() != null) {
            sprwuja.spr_u00A7_.spr_u2556__u233E__uFEFF__u2014_/* $VF was: spr╖⌾﻿— */((float[])this.spr_u00A7_.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */().clone());
         }
      }

      if (this.spr_u203B_ != null) {
         sprwuja.spr_u203B_ = new sprvoja();
         if (this.spr_u203B_.spr_u2513__u233E__uFEFF__u2014_/* $VF was: spr┓⌾﻿— */() != null) {
            sprwuja.spr_u203B_.spr_u224B__u233E__uFEFF__u2014_/* $VF was: spr≋⌾﻿— */((float[])this.spr_u203B_.spr_u2513__u233E__uFEFF__u2014_/* $VF was: spr┓⌾﻿— */().clone());
         }

         if (this.spr_u203B_.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */() != null) {
            sprwuja.spr_u203B_.spr_u257B__u233C__uFEFF__u2014_/* $VF was: spr╻⌼﻿— */((float[])this.spr_u203B_.spr_u2556__u233C__uFEFF__u2014_/* $VF was: spr╖⌼﻿— */().clone());
         }
      }

      sprwuja.spr_u21C7__u233C__uFEFF__u2014_/* $VF was: spr⇇⌼﻿— */((sprmqja[])this.spr_u252C__u233B__uFEFF__u2014_/* $VF was: spr┬⌻﻿— */().clone());
      sprwuja.spr_u2018_ = this.spr_u2018_;
      sprwuja.spr_u00A9_ = this.spr_u00A9_;
      sprwuja.spr_uFE3B_ = this.spr_uFE3B_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      sprwuja.spr_u203C_ = this.spr_u203C_;
      sprwuja.spr_u2026_ = this.spr_u2026_;
      sprwuja.spr_u2020_ = this.spr_u2020_;
      sprwuja.spr_u2021_ = this.spr_u2021_;
      sprwuja.spr_u2046_ = this.spr_u2046_;
      sprwuja.spr_u2022_ = this.spr_u2022_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      sprwuja.spr_u2019_ = this.spr_u2019_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      return sprwuja;
   }

   public boolean spr_u2122__u233A__uFEFF__u2014_/* $VF was: spr™⌺﻿— */() {
      return this.spr_u2021_;
   }

   public void spr_u250E__u233B__uFEFF__u2014_/* $VF was: spr┎⌻﻿— */(boolean i) {
      this.spr_u2021_ = (boolean)i;
   }

   

   @Override
   public java.awt.Paint spr_u21A0__u00AC_() {
      float[] recoveredValue0 = new float[2];
      recoveredValue0[0] = 0.0F;
      recoveredValue0[1] = 1.0F;
      float[] recoveredValue1 = recoveredValue0;
      java.awt.Color[] recoveredValue2 = new java.awt.Color[2];
      java.awt.Color recoveredValue16 = new java.awt.Color((int)((((((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_))).spr_u2557__uFE3C_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_))).spr_u2584__u2020_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_))).spr_u2512__u00AC_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_))).spr_u2026__u00A9_()) & 255))));
      ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue16;
      java.awt.Color recoveredValue30 = new java.awt.Color((int)((((((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_))).spr_u2557__uFE3C_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_))).spr_u2584__u2020_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_))).spr_u2512__u00AC_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_))).spr_u2026__u00A9_()) & 255))));
      ((java.lang.Object[])(recoveredValue2))[1] = recoveredValue30;
      java.awt.Color[] recoveredValue31 = recoveredValue2;
      boolean recoveredValue32 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_;
      if ((recoveredValue32 ? 1 : 0) == 0) {
         boolean recoveredValue33 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AC_;
         if ((recoveredValue33 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spruwfa recoveredValue34 = com.spire.presentation.packages.spruwfa.spr_u2026_;
            com.spire.presentation.packages.spruwfa recoveredValue35 = recoveredValue34;
            boolean recoveredValue36 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
            if ((recoveredValue36 ? 1 : 0) != 0) {
               com.spire.presentation.packages.spruwfa recoveredValue37 = com.spire.presentation.packages.spruwfa.spr_u203C_;
               com.spire.presentation.packages.spruwfa recoveredValue38 = recoveredValue37;
               com.spire.presentation.packages.spraxfa recoveredValue50 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue38), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue50;
               com.spire.presentation.packages.spraxfa recoveredValue51 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
               return (java.awt.Paint)(recoveredValue51);
            } else {
               int recoveredValue52 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
               if (recoveredValue52 == 1) {
                  com.spire.presentation.packages.spruwfa recoveredValue53 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                  com.spire.presentation.packages.spruwfa recoveredValue54 = recoveredValue53;
                  com.spire.presentation.packages.spraxfa recoveredValue66 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue54), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue66;
                  com.spire.presentation.packages.spraxfa recoveredValue67 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                  return (java.awt.Paint)(recoveredValue67);
               } else {
                  int recoveredValue68 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                  if (recoveredValue68 != 3) {
                     int recoveredValue69 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                     if (recoveredValue69 != 4) {
                        com.spire.presentation.packages.spraxfa recoveredValue81 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue35), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue81;
                        com.spire.presentation.packages.spraxfa recoveredValue82 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue82);
                     } else {
                        com.spire.presentation.packages.spruwfa recoveredValue83 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                        com.spire.presentation.packages.spruwfa recoveredValue84 = recoveredValue83;
                        com.spire.presentation.packages.spraxfa recoveredValue96 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue84), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue96;
                        com.spire.presentation.packages.spraxfa recoveredValue97 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue97);
                     }
                  } else {
                     com.spire.presentation.packages.spruwfa recoveredValue98 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                     com.spire.presentation.packages.spruwfa recoveredValue99 = recoveredValue98;
                     com.spire.presentation.packages.spraxfa recoveredValue111 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue99), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue111;
                     com.spire.presentation.packages.spraxfa recoveredValue112 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                     return (java.awt.Paint)(recoveredValue112);
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprvoja recoveredValue113 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            if (recoveredValue113 == null) {
               com.spire.presentation.packages.spruwfa recoveredValue114 = com.spire.presentation.packages.spruwfa.spr_u2026_;
               com.spire.presentation.packages.spruwfa recoveredValue115 = recoveredValue114;
               boolean recoveredValue116 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
               if ((recoveredValue116 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.spruwfa recoveredValue117 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                  com.spire.presentation.packages.spruwfa recoveredValue118 = recoveredValue117;
                  com.spire.presentation.packages.spraxfa recoveredValue130 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue118), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue130;
                  com.spire.presentation.packages.spraxfa recoveredValue131 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                  return (java.awt.Paint)(recoveredValue131);
               } else {
                  int recoveredValue132 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                  if (recoveredValue132 == 1) {
                     com.spire.presentation.packages.spruwfa recoveredValue133 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                     com.spire.presentation.packages.spruwfa recoveredValue134 = recoveredValue133;
                     com.spire.presentation.packages.spraxfa recoveredValue146 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue134), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue146;
                     com.spire.presentation.packages.spraxfa recoveredValue147 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                     return (java.awt.Paint)(recoveredValue147);
                  } else {
                     int recoveredValue148 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                     if (recoveredValue148 != 3) {
                        int recoveredValue149 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                        if (recoveredValue149 != 4) {
                           com.spire.presentation.packages.spraxfa recoveredValue161 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue115), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue161;
                           com.spire.presentation.packages.spraxfa recoveredValue162 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue162);
                        } else {
                           com.spire.presentation.packages.spruwfa recoveredValue163 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                           com.spire.presentation.packages.spruwfa recoveredValue164 = recoveredValue163;
                           com.spire.presentation.packages.spraxfa recoveredValue176 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue164), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue176;
                           com.spire.presentation.packages.spraxfa recoveredValue177 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue177);
                        }
                     } else {
                        com.spire.presentation.packages.spruwfa recoveredValue178 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                        com.spire.presentation.packages.spruwfa recoveredValue179 = recoveredValue178;
                        com.spire.presentation.packages.spraxfa recoveredValue191 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue179), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue191;
                        com.spire.presentation.packages.spraxfa recoveredValue192 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue192);
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprvoja recoveredValue193 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue194 = ((com.spire.presentation.packages.sprvoja)(recoveredValue193)).spr_u2513__u233E__uFEFF__u2014_();
               int recoveredValue195 = recoveredValue194.length;
               if (recoveredValue195 <= 2) {
                  com.spire.presentation.packages.spruwfa recoveredValue196 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                  com.spire.presentation.packages.spruwfa recoveredValue197 = recoveredValue196;
                  boolean recoveredValue198 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                  if ((recoveredValue198 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.spruwfa recoveredValue199 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                     com.spire.presentation.packages.spruwfa recoveredValue200 = recoveredValue199;
                     com.spire.presentation.packages.spraxfa recoveredValue212 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue200), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue212;
                     com.spire.presentation.packages.spraxfa recoveredValue213 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                     return (java.awt.Paint)(recoveredValue213);
                  } else {
                     int recoveredValue214 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                     if (recoveredValue214 == 1) {
                        com.spire.presentation.packages.spruwfa recoveredValue215 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                        com.spire.presentation.packages.spruwfa recoveredValue216 = recoveredValue215;
                        com.spire.presentation.packages.spraxfa recoveredValue228 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue216), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue228;
                        com.spire.presentation.packages.spraxfa recoveredValue229 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue229);
                     } else {
                        int recoveredValue230 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                        if (recoveredValue230 != 3) {
                           int recoveredValue231 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                           if (recoveredValue231 != 4) {
                              com.spire.presentation.packages.spraxfa recoveredValue243 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue197), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue243;
                              com.spire.presentation.packages.spraxfa recoveredValue244 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue244);
                           } else {
                              com.spire.presentation.packages.spruwfa recoveredValue245 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                              com.spire.presentation.packages.spruwfa recoveredValue246 = recoveredValue245;
                              com.spire.presentation.packages.spraxfa recoveredValue258 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue246), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue258;
                              com.spire.presentation.packages.spraxfa recoveredValue259 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue259);
                           }
                        } else {
                           com.spire.presentation.packages.spruwfa recoveredValue260 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                           com.spire.presentation.packages.spruwfa recoveredValue261 = recoveredValue260;
                           com.spire.presentation.packages.spraxfa recoveredValue273 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue261), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue273;
                           com.spire.presentation.packages.spraxfa recoveredValue274 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue274);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue275 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue276 = ((com.spire.presentation.packages.sprvoja)(recoveredValue275)).spr_u2556__u233C__uFEFF__u2014_();
                  int recoveredValue277 = recoveredValue276.length;
                  float[] recoveredValue278 = new float[recoveredValue277];
                  float[] recoveredValue279 = recoveredValue278;
                  com.spire.presentation.packages.sprvoja recoveredValue280 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue281 = ((com.spire.presentation.packages.sprvoja)(recoveredValue280)).spr_u2513__u233E__uFEFF__u2014_();
                  int recoveredValue282 = recoveredValue281.length;
                  java.awt.Color[] recoveredValue283 = new java.awt.Color[recoveredValue282];
                  java.awt.Color[] recoveredValue284 = recoveredValue283;
                  int recoveredValue285 = 0;
                  int recoveredValue286 = (int)(recoveredValue285);
                  int recoveredValue287 = (int)(0);
                  looprecoveredValue288: while (true) {
                     com.spire.presentation.packages.sprvoja recoveredValue289 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue290 = ((com.spire.presentation.packages.sprvoja)(recoveredValue289)).spr_u2556__u233C__uFEFF__u2014_();
                     int recoveredValue291 = recoveredValue290.length;
                     if (recoveredValue287 >= recoveredValue291) {
                        int recoveredValue292 = 1;
                        com.spire.presentation.packages.sprmqja recoveredValue293 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                        byte recoveredValue294 = ((com.spire.presentation.packages.sprmqja)(recoveredValue293)).spr_u2026__u00A9_();
                        int recoveredValue295 = (recoveredValue294 & 255);
                        com.spire.presentation.packages.sprmqja recoveredValue296 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                        byte recoveredValue297 = ((com.spire.presentation.packages.sprmqja)(recoveredValue296)).spr_u2026__u00A9_();
                        int recoveredValue298 = (recoveredValue297 & 255);
                        int recoveredValue299 = (recoveredValue295 - recoveredValue298);
                        float recoveredValue300 = (float)(recoveredValue299);
                        float recoveredValue301 = recoveredValue300;
                        com.spire.presentation.packages.sprmqja recoveredValue302 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                        byte recoveredValue303 = ((com.spire.presentation.packages.sprmqja)(recoveredValue302)).spr_u2557__uFE3C_();
                        int recoveredValue304 = (recoveredValue303 & 255);
                        com.spire.presentation.packages.sprmqja recoveredValue305 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                        byte recoveredValue306 = ((com.spire.presentation.packages.sprmqja)(recoveredValue305)).spr_u2557__uFE3C_();
                        int recoveredValue307 = (recoveredValue306 & 255);
                        int recoveredValue308 = (recoveredValue304 - recoveredValue307);
                        float recoveredValue309 = (float)(recoveredValue308);
                        float recoveredValue310 = recoveredValue309;
                        com.spire.presentation.packages.sprmqja recoveredValue311 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                        byte recoveredValue312 = ((com.spire.presentation.packages.sprmqja)(recoveredValue311)).spr_u2584__u2020_();
                        int recoveredValue313 = (recoveredValue312 & 255);
                        com.spire.presentation.packages.sprmqja recoveredValue314 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                        byte recoveredValue315 = ((com.spire.presentation.packages.sprmqja)(recoveredValue314)).spr_u2584__u2020_();
                        int recoveredValue316 = (recoveredValue315 & 255);
                        int recoveredValue317 = (recoveredValue313 - recoveredValue316);
                        float recoveredValue318 = (float)(recoveredValue317);
                        float recoveredValue319 = recoveredValue318;
                        com.spire.presentation.packages.sprmqja recoveredValue320 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                        byte recoveredValue321 = ((com.spire.presentation.packages.sprmqja)(recoveredValue320)).spr_u2512__u00AC_();
                        int recoveredValue322 = (recoveredValue321 & 255);
                        com.spire.presentation.packages.sprmqja recoveredValue323 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                        byte recoveredValue324 = ((com.spire.presentation.packages.sprmqja)(recoveredValue323)).spr_u2512__u00AC_();
                        int recoveredValue325 = (recoveredValue324 & 255);
                        int recoveredValue326 = (recoveredValue322 - recoveredValue325);
                        float recoveredValue327 = (float)(recoveredValue326);
                        float recoveredValue328 = recoveredValue327;
                        int recoveredValue329 = 0;
                        int recoveredValue330 = (int)(recoveredValue292);
                        int recoveredValue331 = (int)(recoveredValue329);
                        int recoveredValue332 = (int)(0);
                        looprecoveredValue333: while (true) {
                           com.spire.presentation.packages.sprvoja recoveredValue334 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue335 = ((com.spire.presentation.packages.sprvoja)(recoveredValue334)).spr_u2513__u233E__uFEFF__u2014_();
                           int recoveredValue336 = recoveredValue335.length;
                           if (recoveredValue332 >= recoveredValue336) {
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_ = 1.0F;
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_ = 1.0F;
                              com.spire.presentation.packages.spruwfa recoveredValue337 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                              com.spire.presentation.packages.spruwfa recoveredValue338 = recoveredValue337;
                              boolean recoveredValue339 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                              if ((recoveredValue339 ? 1 : 0) != 0) {
                                 com.spire.presentation.packages.spruwfa recoveredValue340 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                 com.spire.presentation.packages.spruwfa recoveredValue341 = recoveredValue340;
                                 com.spire.presentation.packages.spraxfa recoveredValue353 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue279), (java.awt.Color[])(recoveredValue284), (com.spire.presentation.packages.spruwfa)(recoveredValue341), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue353;
                                 com.spire.presentation.packages.spraxfa recoveredValue354 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                 return (java.awt.Paint)(recoveredValue354);
                              } else {
                                 int recoveredValue355 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                 if (recoveredValue355 == 1) {
                                    com.spire.presentation.packages.spruwfa recoveredValue356 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                    com.spire.presentation.packages.spruwfa recoveredValue357 = recoveredValue356;
                                    com.spire.presentation.packages.spraxfa recoveredValue369 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue279), (java.awt.Color[])(recoveredValue284), (com.spire.presentation.packages.spruwfa)(recoveredValue357), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                    ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue369;
                                    com.spire.presentation.packages.spraxfa recoveredValue370 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                    return (java.awt.Paint)(recoveredValue370);
                                 } else {
                                    int recoveredValue371 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                    if (recoveredValue371 != 3) {
                                       int recoveredValue372 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                       if (recoveredValue372 != 4) {
                                          com.spire.presentation.packages.spraxfa recoveredValue384 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue279), (java.awt.Color[])(recoveredValue284), (com.spire.presentation.packages.spruwfa)(recoveredValue338), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                          ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue384;
                                          com.spire.presentation.packages.spraxfa recoveredValue385 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                          return (java.awt.Paint)(recoveredValue385);
                                       } else {
                                          com.spire.presentation.packages.spruwfa recoveredValue386 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                                          com.spire.presentation.packages.spruwfa recoveredValue387 = recoveredValue386;
                                          com.spire.presentation.packages.spraxfa recoveredValue399 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue279), (java.awt.Color[])(recoveredValue284), (com.spire.presentation.packages.spruwfa)(recoveredValue387), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                          ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue399;
                                          com.spire.presentation.packages.spraxfa recoveredValue400 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                          return (java.awt.Paint)(recoveredValue400);
                                       }
                                    } else {
                                       com.spire.presentation.packages.spruwfa recoveredValue401 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                       com.spire.presentation.packages.spruwfa recoveredValue402 = recoveredValue401;
                                       com.spire.presentation.packages.spraxfa recoveredValue414 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue279), (java.awt.Color[])(recoveredValue284), (com.spire.presentation.packages.spruwfa)(recoveredValue402), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                       ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue414;
                                       com.spire.presentation.packages.spraxfa recoveredValue415 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                       return (java.awt.Paint)(recoveredValue415);
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprvoja recoveredValue416 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                              float[] recoveredValue417 = ((com.spire.presentation.packages.sprvoja)(recoveredValue416)).spr_u2513__u233E__uFEFF__u2014_();
                              float recoveredValue418 = recoveredValue417[recoveredValue331];
                              float recoveredValue419 = recoveredValue418;
                              com.spire.presentation.packages.sprmqja recoveredValue500;
                              tryExitrecoveredValue420: {
                        try {
                                 if (recoveredValue330 != 0) {
                                    com.spire.presentation.packages.sprmqja recoveredValue421 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                    byte recoveredValue422 = ((com.spire.presentation.packages.sprmqja)(recoveredValue421)).spr_u2026__u00A9_();
                                    int recoveredValue423 = (recoveredValue422 & 255);
                                    float recoveredValue424 = (float)(recoveredValue423);
                                    float recoveredValue425 = (1.0F - recoveredValue419);
                                    float recoveredValue426 = (recoveredValue301 * recoveredValue425);
                                    float recoveredValue427 = (recoveredValue424 - recoveredValue426);
                                    int recoveredValue428 = (int)(recoveredValue427);
                                    com.spire.presentation.packages.sprmqja recoveredValue429 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                    byte recoveredValue430 = ((com.spire.presentation.packages.sprmqja)(recoveredValue429)).spr_u2557__uFE3C_();
                                    int recoveredValue431 = (recoveredValue430 & 255);
                                    float recoveredValue432 = (float)(recoveredValue431);
                                    float recoveredValue433 = (1.0F - recoveredValue419);
                                    float recoveredValue434 = (recoveredValue310 * recoveredValue433);
                                    float recoveredValue435 = (recoveredValue432 - recoveredValue434);
                                    int recoveredValue436 = (int)(recoveredValue435);
                                    com.spire.presentation.packages.sprmqja recoveredValue437 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                    byte recoveredValue438 = ((com.spire.presentation.packages.sprmqja)(recoveredValue437)).spr_u2584__u2020_();
                                    int recoveredValue439 = (recoveredValue438 & 255);
                                    float recoveredValue440 = (float)(recoveredValue439);
                                    float recoveredValue441 = (1.0F - recoveredValue419);
                                    float recoveredValue442 = (recoveredValue319 * recoveredValue441);
                                    float recoveredValue443 = (recoveredValue440 - recoveredValue442);
                                    int recoveredValue444 = (int)(recoveredValue443);
                                    com.spire.presentation.packages.sprmqja recoveredValue445 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                    byte recoveredValue446 = ((com.spire.presentation.packages.sprmqja)(recoveredValue445)).spr_u2512__u00AC_();
                                    int recoveredValue447 = (recoveredValue446 & 255);
                                    float recoveredValue448 = (float)(recoveredValue447);
                                    float recoveredValue449 = (1.0F - recoveredValue419);
                                    float recoveredValue450 = (recoveredValue328 * recoveredValue449);
                                    float recoveredValue451 = (recoveredValue448 - recoveredValue450);
                                    int recoveredValue452 = (int)(recoveredValue451);
                                    com.spire.presentation.packages.sprmqja recoveredValue453 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue428), (int)(recoveredValue436), (int)(recoveredValue444), (int)(recoveredValue452));
                                    com.spire.presentation.packages.sprmqja recoveredValue454 = recoveredValue453;
                                    java.awt.Color recoveredValue455 = com.spire.presentation.packages.sprmqja.spr_u3181__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue454));
                                    ((java.lang.Object[])(recoveredValue284))[recoveredValue331] = recoveredValue455;
                                    recoveredValue500 = (com.spire.presentation.packages.sprmqja)(recoveredValue454);
                                    break tryExitrecoveredValue420;
                                 } else {
                                    com.spire.presentation.packages.sprmqja recoveredValue457 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                    byte recoveredValue458 = ((com.spire.presentation.packages.sprmqja)(recoveredValue457)).spr_u2026__u00A9_();
                                    int recoveredValue459 = (recoveredValue458 & 255);
                                    float recoveredValue460 = (float)(recoveredValue459);
                                    float recoveredValue461 = (recoveredValue301 * recoveredValue419);
                                    float recoveredValue462 = (recoveredValue460 + recoveredValue461);
                                    int recoveredValue463 = (int)(recoveredValue462);
                                    com.spire.presentation.packages.sprmqja recoveredValue464 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                    byte recoveredValue465 = ((com.spire.presentation.packages.sprmqja)(recoveredValue464)).spr_u2557__uFE3C_();
                                    int recoveredValue466 = (recoveredValue465 & 255);
                                    float recoveredValue467 = (float)(recoveredValue466);
                                    float recoveredValue468 = (recoveredValue310 * recoveredValue419);
                                    float recoveredValue469 = (recoveredValue467 + recoveredValue468);
                                    int recoveredValue470 = (int)(recoveredValue469);
                                    com.spire.presentation.packages.sprmqja recoveredValue471 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                    byte recoveredValue472 = ((com.spire.presentation.packages.sprmqja)(recoveredValue471)).spr_u2584__u2020_();
                                    int recoveredValue473 = (recoveredValue472 & 255);
                                    float recoveredValue474 = (float)(recoveredValue473);
                                    float recoveredValue475 = (recoveredValue319 * recoveredValue419);
                                    float recoveredValue476 = (recoveredValue474 + recoveredValue475);
                                    int recoveredValue477 = (int)(recoveredValue476);
                                    com.spire.presentation.packages.sprmqja recoveredValue478 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                    byte recoveredValue479 = ((com.spire.presentation.packages.sprmqja)(recoveredValue478)).spr_u2512__u00AC_();
                                    int recoveredValue480 = (recoveredValue479 & 255);
                                    float recoveredValue481 = (float)(recoveredValue480);
                                    float recoveredValue482 = (recoveredValue328 * recoveredValue419);
                                    float recoveredValue483 = (recoveredValue481 + recoveredValue482);
                                    int recoveredValue484 = (int)(recoveredValue483);
                                    com.spire.presentation.packages.sprmqja recoveredValue485 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue463), (int)(recoveredValue470), (int)(recoveredValue477), (int)(recoveredValue484));
                                    com.spire.presentation.packages.sprmqja recoveredValue486 = recoveredValue485;
                                    java.awt.Color recoveredValue487 = com.spire.presentation.packages.sprmqja.spr_u3181__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue486));
                                    ((java.lang.Object[])(recoveredValue284))[recoveredValue331] = recoveredValue487;
                                    recoveredValue500 = (com.spire.presentation.packages.sprmqja)(recoveredValue486);
                                    break tryExitrecoveredValue420;
                                 }
                              } catch (java.lang.Exception recoveredValue489) {
                                 if (recoveredValue330 != 0) {
                                    int recoveredValue490 = 0;
                                    int recoveredValue491 = recoveredValue331 + (1);
                                    int recoveredValue492 = (int)(recoveredValue490);
                                    int recoveredValue493 = (int)(recoveredValue491);
                                    int recoveredValue494 = (int)(recoveredValue491);
                                    recoveredValue330 = recoveredValue492;
                                    recoveredValue331 = recoveredValue493;
                                    recoveredValue332 = recoveredValue494;
                                    continue looprecoveredValue333;
                                 } else {
                                    int recoveredValue495 = 1;
                                    int recoveredValue496 = recoveredValue331 + (1);
                                    int recoveredValue497 = (int)(recoveredValue495);
                                    int recoveredValue498 = (int)(recoveredValue496);
                                    int recoveredValue499 = (int)(recoveredValue496);
                                    recoveredValue330 = recoveredValue497;
                                    recoveredValue331 = recoveredValue498;
                                    recoveredValue332 = recoveredValue499;
                                    continue looprecoveredValue333;
                                 }
                              }
                              }
                              if (recoveredValue330 != 0) {
                                 int recoveredValue501 = 0;
                                 int recoveredValue502 = recoveredValue331 + (1);
                                 int recoveredValue503 = (int)(recoveredValue501);
                                 int recoveredValue504 = (int)(recoveredValue502);
                                 int recoveredValue505 = (int)(recoveredValue502);
                                 recoveredValue330 = recoveredValue503;
                                 recoveredValue331 = recoveredValue504;
                                 recoveredValue332 = recoveredValue505;
                                 continue looprecoveredValue333;
                              } else {
                                 int recoveredValue506 = 1;
                                 int recoveredValue507 = recoveredValue331 + (1);
                                 int recoveredValue508 = (int)(recoveredValue506);
                                 int recoveredValue509 = (int)(recoveredValue507);
                                 int recoveredValue510 = (int)(recoveredValue507);
                                 recoveredValue330 = recoveredValue508;
                                 recoveredValue331 = recoveredValue509;
                                 recoveredValue332 = recoveredValue510;
                                 continue looprecoveredValue333;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue511 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue512 = ((com.spire.presentation.packages.sprvoja)(recoveredValue511)).spr_u2556__u233C__uFEFF__u2014_();
                        float recoveredValue513 = recoveredValue512[recoveredValue286];
                        int recoveredValue514 = recoveredValue286 + (1);
                        recoveredValue279[recoveredValue286] = recoveredValue513;
                        int recoveredValue515 = (int)(recoveredValue514);
                        int recoveredValue516 = (int)(recoveredValue514);
                        recoveredValue286 = recoveredValue515;
                        recoveredValue287 = recoveredValue516;
                        continue looprecoveredValue288;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprdlja recoveredValue517 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
         com.spire.presentation.packages.sprmqja[] recoveredValue518 = ((com.spire.presentation.packages.sprdlja)(recoveredValue517)).spr_u2020__u250D_();
         if (recoveredValue518 == null) {
            boolean recoveredValue519 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AC_;
            if ((recoveredValue519 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spruwfa recoveredValue520 = com.spire.presentation.packages.spruwfa.spr_u2026_;
               com.spire.presentation.packages.spruwfa recoveredValue521 = recoveredValue520;
               boolean recoveredValue522 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
               if ((recoveredValue522 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.spruwfa recoveredValue523 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                  com.spire.presentation.packages.spruwfa recoveredValue524 = recoveredValue523;
                  com.spire.presentation.packages.spraxfa recoveredValue536 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue524), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue536;
                  com.spire.presentation.packages.spraxfa recoveredValue537 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                  return (java.awt.Paint)(recoveredValue537);
               } else {
                  int recoveredValue538 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                  if (recoveredValue538 == 1) {
                     com.spire.presentation.packages.spruwfa recoveredValue539 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                     com.spire.presentation.packages.spruwfa recoveredValue540 = recoveredValue539;
                     com.spire.presentation.packages.spraxfa recoveredValue552 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue540), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue552;
                     com.spire.presentation.packages.spraxfa recoveredValue553 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                     return (java.awt.Paint)(recoveredValue553);
                  } else {
                     int recoveredValue554 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                     if (recoveredValue554 != 3) {
                        int recoveredValue555 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                        if (recoveredValue555 != 4) {
                           com.spire.presentation.packages.spraxfa recoveredValue567 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue521), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue567;
                           com.spire.presentation.packages.spraxfa recoveredValue568 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue568);
                        } else {
                           com.spire.presentation.packages.spruwfa recoveredValue569 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                           com.spire.presentation.packages.spruwfa recoveredValue570 = recoveredValue569;
                           com.spire.presentation.packages.spraxfa recoveredValue582 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue570), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue582;
                           com.spire.presentation.packages.spraxfa recoveredValue583 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue583);
                        }
                     } else {
                        com.spire.presentation.packages.spruwfa recoveredValue584 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                        com.spire.presentation.packages.spruwfa recoveredValue585 = recoveredValue584;
                        com.spire.presentation.packages.spraxfa recoveredValue597 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue585), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue597;
                        com.spire.presentation.packages.spraxfa recoveredValue598 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue598);
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprvoja recoveredValue599 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               if (recoveredValue599 == null) {
                  com.spire.presentation.packages.spruwfa recoveredValue600 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                  com.spire.presentation.packages.spruwfa recoveredValue601 = recoveredValue600;
                  boolean recoveredValue602 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                  if ((recoveredValue602 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.spruwfa recoveredValue603 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                     com.spire.presentation.packages.spruwfa recoveredValue604 = recoveredValue603;
                     com.spire.presentation.packages.spraxfa recoveredValue616 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue604), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue616;
                     com.spire.presentation.packages.spraxfa recoveredValue617 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                     return (java.awt.Paint)(recoveredValue617);
                  } else {
                     int recoveredValue618 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                     if (recoveredValue618 == 1) {
                        com.spire.presentation.packages.spruwfa recoveredValue619 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                        com.spire.presentation.packages.spruwfa recoveredValue620 = recoveredValue619;
                        com.spire.presentation.packages.spraxfa recoveredValue632 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue620), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue632;
                        com.spire.presentation.packages.spraxfa recoveredValue633 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue633);
                     } else {
                        int recoveredValue634 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                        if (recoveredValue634 != 3) {
                           int recoveredValue635 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                           if (recoveredValue635 != 4) {
                              com.spire.presentation.packages.spraxfa recoveredValue647 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue601), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue647;
                              com.spire.presentation.packages.spraxfa recoveredValue648 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue648);
                           } else {
                              com.spire.presentation.packages.spruwfa recoveredValue649 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                              com.spire.presentation.packages.spruwfa recoveredValue650 = recoveredValue649;
                              com.spire.presentation.packages.spraxfa recoveredValue662 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue650), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue662;
                              com.spire.presentation.packages.spraxfa recoveredValue663 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue663);
                           }
                        } else {
                           com.spire.presentation.packages.spruwfa recoveredValue664 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                           com.spire.presentation.packages.spruwfa recoveredValue665 = recoveredValue664;
                           com.spire.presentation.packages.spraxfa recoveredValue677 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue665), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue677;
                           com.spire.presentation.packages.spraxfa recoveredValue678 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue678);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue679 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue680 = ((com.spire.presentation.packages.sprvoja)(recoveredValue679)).spr_u2513__u233E__uFEFF__u2014_();
                  int recoveredValue681 = recoveredValue680.length;
                  if (recoveredValue681 <= 2) {
                     com.spire.presentation.packages.spruwfa recoveredValue682 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                     com.spire.presentation.packages.spruwfa recoveredValue683 = recoveredValue682;
                     boolean recoveredValue684 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                     if ((recoveredValue684 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.spruwfa recoveredValue685 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                        com.spire.presentation.packages.spruwfa recoveredValue686 = recoveredValue685;
                        com.spire.presentation.packages.spraxfa recoveredValue698 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue686), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue698;
                        com.spire.presentation.packages.spraxfa recoveredValue699 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue699);
                     } else {
                        int recoveredValue700 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                        if (recoveredValue700 == 1) {
                           com.spire.presentation.packages.spruwfa recoveredValue701 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                           com.spire.presentation.packages.spruwfa recoveredValue702 = recoveredValue701;
                           com.spire.presentation.packages.spraxfa recoveredValue714 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue702), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue714;
                           com.spire.presentation.packages.spraxfa recoveredValue715 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue715);
                        } else {
                           int recoveredValue716 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                           if (recoveredValue716 != 3) {
                              int recoveredValue717 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                              if (recoveredValue717 != 4) {
                                 com.spire.presentation.packages.spraxfa recoveredValue729 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue683), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue729;
                                 com.spire.presentation.packages.spraxfa recoveredValue730 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                 return (java.awt.Paint)(recoveredValue730);
                              } else {
                                 com.spire.presentation.packages.spruwfa recoveredValue731 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                                 com.spire.presentation.packages.spruwfa recoveredValue732 = recoveredValue731;
                                 com.spire.presentation.packages.spraxfa recoveredValue744 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue732), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue744;
                                 com.spire.presentation.packages.spraxfa recoveredValue745 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                 return (java.awt.Paint)(recoveredValue745);
                              }
                           } else {
                              com.spire.presentation.packages.spruwfa recoveredValue746 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                              com.spire.presentation.packages.spruwfa recoveredValue747 = recoveredValue746;
                              com.spire.presentation.packages.spraxfa recoveredValue759 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue747), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue759;
                              com.spire.presentation.packages.spraxfa recoveredValue760 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue760);
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue761 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue762 = ((com.spire.presentation.packages.sprvoja)(recoveredValue761)).spr_u2556__u233C__uFEFF__u2014_();
                     int recoveredValue763 = recoveredValue762.length;
                     float[] recoveredValue764 = new float[recoveredValue763];
                     float[] recoveredValue765 = recoveredValue764;
                     com.spire.presentation.packages.sprvoja recoveredValue766 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue767 = ((com.spire.presentation.packages.sprvoja)(recoveredValue766)).spr_u2513__u233E__uFEFF__u2014_();
                     int recoveredValue768 = recoveredValue767.length;
                     java.awt.Color[] recoveredValue769 = new java.awt.Color[recoveredValue768];
                     java.awt.Color[] recoveredValue770 = recoveredValue769;
                     int recoveredValue771 = 0;
                     int recoveredValue772 = (int)(recoveredValue771);
                     int recoveredValue773 = (int)(0);
                     looprecoveredValue774: while (true) {
                        com.spire.presentation.packages.sprvoja recoveredValue775 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue776 = ((com.spire.presentation.packages.sprvoja)(recoveredValue775)).spr_u2556__u233C__uFEFF__u2014_();
                        int recoveredValue777 = recoveredValue776.length;
                        if (recoveredValue773 >= recoveredValue777) {
                           int recoveredValue778 = 1;
                           com.spire.presentation.packages.sprmqja recoveredValue779 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                           byte recoveredValue780 = ((com.spire.presentation.packages.sprmqja)(recoveredValue779)).spr_u2026__u00A9_();
                           int recoveredValue781 = (recoveredValue780 & 255);
                           com.spire.presentation.packages.sprmqja recoveredValue782 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                           byte recoveredValue783 = ((com.spire.presentation.packages.sprmqja)(recoveredValue782)).spr_u2026__u00A9_();
                           int recoveredValue784 = (recoveredValue783 & 255);
                           int recoveredValue785 = (recoveredValue781 - recoveredValue784);
                           float recoveredValue786 = (float)(recoveredValue785);
                           float recoveredValue787 = recoveredValue786;
                           com.spire.presentation.packages.sprmqja recoveredValue788 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                           byte recoveredValue789 = ((com.spire.presentation.packages.sprmqja)(recoveredValue788)).spr_u2557__uFE3C_();
                           int recoveredValue790 = (recoveredValue789 & 255);
                           com.spire.presentation.packages.sprmqja recoveredValue791 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                           byte recoveredValue792 = ((com.spire.presentation.packages.sprmqja)(recoveredValue791)).spr_u2557__uFE3C_();
                           int recoveredValue793 = (recoveredValue792 & 255);
                           int recoveredValue794 = (recoveredValue790 - recoveredValue793);
                           float recoveredValue795 = (float)(recoveredValue794);
                           float recoveredValue796 = recoveredValue795;
                           com.spire.presentation.packages.sprmqja recoveredValue797 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                           byte recoveredValue798 = ((com.spire.presentation.packages.sprmqja)(recoveredValue797)).spr_u2584__u2020_();
                           int recoveredValue799 = (recoveredValue798 & 255);
                           com.spire.presentation.packages.sprmqja recoveredValue800 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                           byte recoveredValue801 = ((com.spire.presentation.packages.sprmqja)(recoveredValue800)).spr_u2584__u2020_();
                           int recoveredValue802 = (recoveredValue801 & 255);
                           int recoveredValue803 = (recoveredValue799 - recoveredValue802);
                           float recoveredValue804 = (float)(recoveredValue803);
                           float recoveredValue805 = recoveredValue804;
                           com.spire.presentation.packages.sprmqja recoveredValue806 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                           byte recoveredValue807 = ((com.spire.presentation.packages.sprmqja)(recoveredValue806)).spr_u2512__u00AC_();
                           int recoveredValue808 = (recoveredValue807 & 255);
                           com.spire.presentation.packages.sprmqja recoveredValue809 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                           byte recoveredValue810 = ((com.spire.presentation.packages.sprmqja)(recoveredValue809)).spr_u2512__u00AC_();
                           int recoveredValue811 = (recoveredValue810 & 255);
                           int recoveredValue812 = (recoveredValue808 - recoveredValue811);
                           float recoveredValue813 = (float)(recoveredValue812);
                           float recoveredValue814 = recoveredValue813;
                           int recoveredValue815 = 0;
                           int recoveredValue816 = (int)(recoveredValue778);
                           int recoveredValue817 = (int)(recoveredValue815);
                           int recoveredValue818 = (int)(0);
                           looprecoveredValue819: while (true) {
                              com.spire.presentation.packages.sprvoja recoveredValue820 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                              float[] recoveredValue821 = ((com.spire.presentation.packages.sprvoja)(recoveredValue820)).spr_u2513__u233E__uFEFF__u2014_();
                              int recoveredValue822 = recoveredValue821.length;
                              if (recoveredValue818 >= recoveredValue822) {
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_ = 1.0F;
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_ = 1.0F;
                                 com.spire.presentation.packages.spruwfa recoveredValue823 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                                 com.spire.presentation.packages.spruwfa recoveredValue824 = recoveredValue823;
                                 boolean recoveredValue825 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                                 if ((recoveredValue825 ? 1 : 0) != 0) {
                                    com.spire.presentation.packages.spruwfa recoveredValue826 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                    com.spire.presentation.packages.spruwfa recoveredValue827 = recoveredValue826;
                                    com.spire.presentation.packages.spraxfa recoveredValue839 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue765), (java.awt.Color[])(recoveredValue770), (com.spire.presentation.packages.spruwfa)(recoveredValue827), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                    ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue839;
                                    com.spire.presentation.packages.spraxfa recoveredValue840 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                    return (java.awt.Paint)(recoveredValue840);
                                 } else {
                                    int recoveredValue841 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                    if (recoveredValue841 == 1) {
                                       com.spire.presentation.packages.spruwfa recoveredValue842 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                       com.spire.presentation.packages.spruwfa recoveredValue843 = recoveredValue842;
                                       com.spire.presentation.packages.spraxfa recoveredValue855 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue765), (java.awt.Color[])(recoveredValue770), (com.spire.presentation.packages.spruwfa)(recoveredValue843), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                       ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue855;
                                       com.spire.presentation.packages.spraxfa recoveredValue856 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                       return (java.awt.Paint)(recoveredValue856);
                                    } else {
                                       int recoveredValue857 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                       if (recoveredValue857 != 3) {
                                          int recoveredValue858 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                          if (recoveredValue858 != 4) {
                                             com.spire.presentation.packages.spraxfa recoveredValue870 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue765), (java.awt.Color[])(recoveredValue770), (com.spire.presentation.packages.spruwfa)(recoveredValue824), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                             ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue870;
                                             com.spire.presentation.packages.spraxfa recoveredValue871 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                             return (java.awt.Paint)(recoveredValue871);
                                          } else {
                                             com.spire.presentation.packages.spruwfa recoveredValue872 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                                             com.spire.presentation.packages.spruwfa recoveredValue873 = recoveredValue872;
                                             com.spire.presentation.packages.spraxfa recoveredValue885 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue765), (java.awt.Color[])(recoveredValue770), (com.spire.presentation.packages.spruwfa)(recoveredValue873), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                             ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue885;
                                             com.spire.presentation.packages.spraxfa recoveredValue886 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                             return (java.awt.Paint)(recoveredValue886);
                                          }
                                       } else {
                                          com.spire.presentation.packages.spruwfa recoveredValue887 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                          com.spire.presentation.packages.spruwfa recoveredValue888 = recoveredValue887;
                                          com.spire.presentation.packages.spraxfa recoveredValue900 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue765), (java.awt.Color[])(recoveredValue770), (com.spire.presentation.packages.spruwfa)(recoveredValue888), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                          ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue900;
                                          com.spire.presentation.packages.spraxfa recoveredValue901 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                          return (java.awt.Paint)(recoveredValue901);
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprvoja recoveredValue902 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                                 float[] recoveredValue903 = ((com.spire.presentation.packages.sprvoja)(recoveredValue902)).spr_u2513__u233E__uFEFF__u2014_();
                                 float recoveredValue904 = recoveredValue903[recoveredValue817];
                                 float recoveredValue905 = recoveredValue904;
                                 com.spire.presentation.packages.sprmqja recoveredValue986;
                                 tryExitrecoveredValue906: {
                           try {
                                    if (recoveredValue816 != 0) {
                                       com.spire.presentation.packages.sprmqja recoveredValue907 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                       byte recoveredValue908 = ((com.spire.presentation.packages.sprmqja)(recoveredValue907)).spr_u2026__u00A9_();
                                       int recoveredValue909 = (recoveredValue908 & 255);
                                       float recoveredValue910 = (float)(recoveredValue909);
                                       float recoveredValue911 = (1.0F - recoveredValue905);
                                       float recoveredValue912 = (recoveredValue787 * recoveredValue911);
                                       float recoveredValue913 = (recoveredValue910 - recoveredValue912);
                                       int recoveredValue914 = (int)(recoveredValue913);
                                       com.spire.presentation.packages.sprmqja recoveredValue915 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                       byte recoveredValue916 = ((com.spire.presentation.packages.sprmqja)(recoveredValue915)).spr_u2557__uFE3C_();
                                       int recoveredValue917 = (recoveredValue916 & 255);
                                       float recoveredValue918 = (float)(recoveredValue917);
                                       float recoveredValue919 = (1.0F - recoveredValue905);
                                       float recoveredValue920 = (recoveredValue796 * recoveredValue919);
                                       float recoveredValue921 = (recoveredValue918 - recoveredValue920);
                                       int recoveredValue922 = (int)(recoveredValue921);
                                       com.spire.presentation.packages.sprmqja recoveredValue923 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                       byte recoveredValue924 = ((com.spire.presentation.packages.sprmqja)(recoveredValue923)).spr_u2584__u2020_();
                                       int recoveredValue925 = (recoveredValue924 & 255);
                                       float recoveredValue926 = (float)(recoveredValue925);
                                       float recoveredValue927 = (1.0F - recoveredValue905);
                                       float recoveredValue928 = (recoveredValue805 * recoveredValue927);
                                       float recoveredValue929 = (recoveredValue926 - recoveredValue928);
                                       int recoveredValue930 = (int)(recoveredValue929);
                                       com.spire.presentation.packages.sprmqja recoveredValue931 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                       byte recoveredValue932 = ((com.spire.presentation.packages.sprmqja)(recoveredValue931)).spr_u2512__u00AC_();
                                       int recoveredValue933 = (recoveredValue932 & 255);
                                       float recoveredValue934 = (float)(recoveredValue933);
                                       float recoveredValue935 = (1.0F - recoveredValue905);
                                       float recoveredValue936 = (recoveredValue814 * recoveredValue935);
                                       float recoveredValue937 = (recoveredValue934 - recoveredValue936);
                                       int recoveredValue938 = (int)(recoveredValue937);
                                       com.spire.presentation.packages.sprmqja recoveredValue939 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue914), (int)(recoveredValue922), (int)(recoveredValue930), (int)(recoveredValue938));
                                       com.spire.presentation.packages.sprmqja recoveredValue940 = recoveredValue939;
                                       java.awt.Color recoveredValue941 = com.spire.presentation.packages.sprmqja.spr_u3181__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue940));
                                       ((java.lang.Object[])(recoveredValue770))[recoveredValue817] = recoveredValue941;
                                       recoveredValue986 = (com.spire.presentation.packages.sprmqja)(recoveredValue940);
                                       break tryExitrecoveredValue906;
                                    } else {
                                       com.spire.presentation.packages.sprmqja recoveredValue943 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                       byte recoveredValue944 = ((com.spire.presentation.packages.sprmqja)(recoveredValue943)).spr_u2026__u00A9_();
                                       int recoveredValue945 = (recoveredValue944 & 255);
                                       float recoveredValue946 = (float)(recoveredValue945);
                                       float recoveredValue947 = (recoveredValue787 * recoveredValue905);
                                       float recoveredValue948 = (recoveredValue946 + recoveredValue947);
                                       int recoveredValue949 = (int)(recoveredValue948);
                                       com.spire.presentation.packages.sprmqja recoveredValue950 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                       byte recoveredValue951 = ((com.spire.presentation.packages.sprmqja)(recoveredValue950)).spr_u2557__uFE3C_();
                                       int recoveredValue952 = (recoveredValue951 & 255);
                                       float recoveredValue953 = (float)(recoveredValue952);
                                       float recoveredValue954 = (recoveredValue796 * recoveredValue905);
                                       float recoveredValue955 = (recoveredValue953 + recoveredValue954);
                                       int recoveredValue956 = (int)(recoveredValue955);
                                       com.spire.presentation.packages.sprmqja recoveredValue957 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                       byte recoveredValue958 = ((com.spire.presentation.packages.sprmqja)(recoveredValue957)).spr_u2584__u2020_();
                                       int recoveredValue959 = (recoveredValue958 & 255);
                                       float recoveredValue960 = (float)(recoveredValue959);
                                       float recoveredValue961 = (recoveredValue805 * recoveredValue905);
                                       float recoveredValue962 = (recoveredValue960 + recoveredValue961);
                                       int recoveredValue963 = (int)(recoveredValue962);
                                       com.spire.presentation.packages.sprmqja recoveredValue964 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                       byte recoveredValue965 = ((com.spire.presentation.packages.sprmqja)(recoveredValue964)).spr_u2512__u00AC_();
                                       int recoveredValue966 = (recoveredValue965 & 255);
                                       float recoveredValue967 = (float)(recoveredValue966);
                                       float recoveredValue968 = (recoveredValue814 * recoveredValue905);
                                       float recoveredValue969 = (recoveredValue967 + recoveredValue968);
                                       int recoveredValue970 = (int)(recoveredValue969);
                                       com.spire.presentation.packages.sprmqja recoveredValue971 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue949), (int)(recoveredValue956), (int)(recoveredValue963), (int)(recoveredValue970));
                                       com.spire.presentation.packages.sprmqja recoveredValue972 = recoveredValue971;
                                       java.awt.Color recoveredValue973 = com.spire.presentation.packages.sprmqja.spr_u3181__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue972));
                                       ((java.lang.Object[])(recoveredValue770))[recoveredValue817] = recoveredValue973;
                                       recoveredValue986 = (com.spire.presentation.packages.sprmqja)(recoveredValue972);
                                       break tryExitrecoveredValue906;
                                    }
                                 } catch (java.lang.Exception recoveredValue975) {
                                    if (recoveredValue816 != 0) {
                                       int recoveredValue976 = 0;
                                       int recoveredValue977 = recoveredValue817 + (1);
                                       int recoveredValue978 = (int)(recoveredValue976);
                                       int recoveredValue979 = (int)(recoveredValue977);
                                       int recoveredValue980 = (int)(recoveredValue977);
                                       recoveredValue816 = recoveredValue978;
                                       recoveredValue817 = recoveredValue979;
                                       recoveredValue818 = recoveredValue980;
                                       continue looprecoveredValue819;
                                    } else {
                                       int recoveredValue981 = 1;
                                       int recoveredValue982 = recoveredValue817 + (1);
                                       int recoveredValue983 = (int)(recoveredValue981);
                                       int recoveredValue984 = (int)(recoveredValue982);
                                       int recoveredValue985 = (int)(recoveredValue982);
                                       recoveredValue816 = recoveredValue983;
                                       recoveredValue817 = recoveredValue984;
                                       recoveredValue818 = recoveredValue985;
                                       continue looprecoveredValue819;
                                    }
                                 }
                                 }
                                 if (recoveredValue816 != 0) {
                                    int recoveredValue987 = 0;
                                    int recoveredValue988 = recoveredValue817 + (1);
                                    int recoveredValue989 = (int)(recoveredValue987);
                                    int recoveredValue990 = (int)(recoveredValue988);
                                    int recoveredValue991 = (int)(recoveredValue988);
                                    recoveredValue816 = recoveredValue989;
                                    recoveredValue817 = recoveredValue990;
                                    recoveredValue818 = recoveredValue991;
                                    continue looprecoveredValue819;
                                 } else {
                                    int recoveredValue992 = 1;
                                    int recoveredValue993 = recoveredValue817 + (1);
                                    int recoveredValue994 = (int)(recoveredValue992);
                                    int recoveredValue995 = (int)(recoveredValue993);
                                    int recoveredValue996 = (int)(recoveredValue993);
                                    recoveredValue816 = recoveredValue994;
                                    recoveredValue817 = recoveredValue995;
                                    recoveredValue818 = recoveredValue996;
                                    continue looprecoveredValue819;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue997 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue998 = ((com.spire.presentation.packages.sprvoja)(recoveredValue997)).spr_u2556__u233C__uFEFF__u2014_();
                           float recoveredValue999 = recoveredValue998[recoveredValue772];
                           int recoveredValue1000 = recoveredValue772 + (1);
                           recoveredValue765[recoveredValue772] = recoveredValue999;
                           int recoveredValue1001 = (int)(recoveredValue1000);
                           int recoveredValue1002 = (int)(recoveredValue1000);
                           recoveredValue772 = recoveredValue1001;
                           recoveredValue773 = recoveredValue1002;
                           continue looprecoveredValue774;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprdlja recoveredValue1003 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
            com.spire.presentation.packages.sprmqja[] recoveredValue1004 = ((com.spire.presentation.packages.sprdlja)(recoveredValue1003)).spr_u2020__u250D_();
            int recoveredValue1005 = recoveredValue1004.length;
            if (recoveredValue1005 <= 0) {
               boolean recoveredValue1006 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AC_;
               if ((recoveredValue1006 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spruwfa recoveredValue1007 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                  com.spire.presentation.packages.spruwfa recoveredValue1008 = recoveredValue1007;
                  boolean recoveredValue1009 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                  if ((recoveredValue1009 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.spruwfa recoveredValue1010 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                     com.spire.presentation.packages.spruwfa recoveredValue1011 = recoveredValue1010;
                     com.spire.presentation.packages.spraxfa recoveredValue1023 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1011), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1023;
                     com.spire.presentation.packages.spraxfa recoveredValue1024 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                     return (java.awt.Paint)(recoveredValue1024);
                  } else {
                     int recoveredValue1025 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                     if (recoveredValue1025 == 1) {
                        com.spire.presentation.packages.spruwfa recoveredValue1026 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                        com.spire.presentation.packages.spruwfa recoveredValue1027 = recoveredValue1026;
                        com.spire.presentation.packages.spraxfa recoveredValue1039 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1027), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1039;
                        com.spire.presentation.packages.spraxfa recoveredValue1040 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue1040);
                     } else {
                        int recoveredValue1041 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                        if (recoveredValue1041 != 3) {
                           int recoveredValue1042 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                           if (recoveredValue1042 != 4) {
                              com.spire.presentation.packages.spraxfa recoveredValue1054 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1008), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1054;
                              com.spire.presentation.packages.spraxfa recoveredValue1055 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue1055);
                           } else {
                              com.spire.presentation.packages.spruwfa recoveredValue1056 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                              com.spire.presentation.packages.spruwfa recoveredValue1057 = recoveredValue1056;
                              com.spire.presentation.packages.spraxfa recoveredValue1069 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1057), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1069;
                              com.spire.presentation.packages.spraxfa recoveredValue1070 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue1070);
                           }
                        } else {
                           com.spire.presentation.packages.spruwfa recoveredValue1071 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                           com.spire.presentation.packages.spruwfa recoveredValue1072 = recoveredValue1071;
                           com.spire.presentation.packages.spraxfa recoveredValue1084 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1072), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1084;
                           com.spire.presentation.packages.spraxfa recoveredValue1085 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue1085);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue1086 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  if (recoveredValue1086 == null) {
                     com.spire.presentation.packages.spruwfa recoveredValue1087 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                     com.spire.presentation.packages.spruwfa recoveredValue1088 = recoveredValue1087;
                     boolean recoveredValue1089 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                     if ((recoveredValue1089 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.spruwfa recoveredValue1090 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                        com.spire.presentation.packages.spruwfa recoveredValue1091 = recoveredValue1090;
                        com.spire.presentation.packages.spraxfa recoveredValue1103 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1091), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                        ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1103;
                        com.spire.presentation.packages.spraxfa recoveredValue1104 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                        return (java.awt.Paint)(recoveredValue1104);
                     } else {
                        int recoveredValue1105 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                        if (recoveredValue1105 == 1) {
                           com.spire.presentation.packages.spruwfa recoveredValue1106 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                           com.spire.presentation.packages.spruwfa recoveredValue1107 = recoveredValue1106;
                           com.spire.presentation.packages.spraxfa recoveredValue1119 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1107), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1119;
                           com.spire.presentation.packages.spraxfa recoveredValue1120 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue1120);
                        } else {
                           int recoveredValue1121 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                           if (recoveredValue1121 != 3) {
                              int recoveredValue1122 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                              if (recoveredValue1122 != 4) {
                                 com.spire.presentation.packages.spraxfa recoveredValue1134 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1088), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1134;
                                 com.spire.presentation.packages.spraxfa recoveredValue1135 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                 return (java.awt.Paint)(recoveredValue1135);
                              } else {
                                 com.spire.presentation.packages.spruwfa recoveredValue1136 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                                 com.spire.presentation.packages.spruwfa recoveredValue1137 = recoveredValue1136;
                                 com.spire.presentation.packages.spraxfa recoveredValue1149 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1137), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1149;
                                 com.spire.presentation.packages.spraxfa recoveredValue1150 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                 return (java.awt.Paint)(recoveredValue1150);
                              }
                           } else {
                              com.spire.presentation.packages.spruwfa recoveredValue1151 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                              com.spire.presentation.packages.spruwfa recoveredValue1152 = recoveredValue1151;
                              com.spire.presentation.packages.spraxfa recoveredValue1164 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1152), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1164;
                              com.spire.presentation.packages.spraxfa recoveredValue1165 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue1165);
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue1166 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue1167 = ((com.spire.presentation.packages.sprvoja)(recoveredValue1166)).spr_u2513__u233E__uFEFF__u2014_();
                     int recoveredValue1168 = recoveredValue1167.length;
                     if (recoveredValue1168 <= 2) {
                        com.spire.presentation.packages.spruwfa recoveredValue1169 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                        com.spire.presentation.packages.spruwfa recoveredValue1170 = recoveredValue1169;
                        boolean recoveredValue1171 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                        if ((recoveredValue1171 ? 1 : 0) != 0) {
                           com.spire.presentation.packages.spruwfa recoveredValue1172 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                           com.spire.presentation.packages.spruwfa recoveredValue1173 = recoveredValue1172;
                           com.spire.presentation.packages.spraxfa recoveredValue1185 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1173), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1185;
                           com.spire.presentation.packages.spraxfa recoveredValue1186 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                           return (java.awt.Paint)(recoveredValue1186);
                        } else {
                           int recoveredValue1187 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                           if (recoveredValue1187 == 1) {
                              com.spire.presentation.packages.spruwfa recoveredValue1188 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                              com.spire.presentation.packages.spruwfa recoveredValue1189 = recoveredValue1188;
                              com.spire.presentation.packages.spraxfa recoveredValue1201 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1189), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1201;
                              com.spire.presentation.packages.spraxfa recoveredValue1202 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue1202);
                           } else {
                              int recoveredValue1203 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                              if (recoveredValue1203 != 3) {
                                 int recoveredValue1204 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                 if (recoveredValue1204 != 4) {
                                    com.spire.presentation.packages.spraxfa recoveredValue1216 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1170), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                    ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1216;
                                    com.spire.presentation.packages.spraxfa recoveredValue1217 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                    return (java.awt.Paint)(recoveredValue1217);
                                 } else {
                                    com.spire.presentation.packages.spruwfa recoveredValue1218 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                                    com.spire.presentation.packages.spruwfa recoveredValue1219 = recoveredValue1218;
                                    com.spire.presentation.packages.spraxfa recoveredValue1231 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1219), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                    ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1231;
                                    com.spire.presentation.packages.spraxfa recoveredValue1232 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                    return (java.awt.Paint)(recoveredValue1232);
                                 }
                              } else {
                                 com.spire.presentation.packages.spruwfa recoveredValue1233 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                 com.spire.presentation.packages.spruwfa recoveredValue1234 = recoveredValue1233;
                                 com.spire.presentation.packages.spraxfa recoveredValue1246 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1), (java.awt.Color[])(recoveredValue31), (com.spire.presentation.packages.spruwfa)(recoveredValue1234), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1246;
                                 com.spire.presentation.packages.spraxfa recoveredValue1247 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                 return (java.awt.Paint)(recoveredValue1247);
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue1248 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue1249 = ((com.spire.presentation.packages.sprvoja)(recoveredValue1248)).spr_u2556__u233C__uFEFF__u2014_();
                        int recoveredValue1250 = recoveredValue1249.length;
                        float[] recoveredValue1251 = new float[recoveredValue1250];
                        float[] recoveredValue1252 = recoveredValue1251;
                        com.spire.presentation.packages.sprvoja recoveredValue1253 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue1254 = ((com.spire.presentation.packages.sprvoja)(recoveredValue1253)).spr_u2513__u233E__uFEFF__u2014_();
                        int recoveredValue1255 = recoveredValue1254.length;
                        java.awt.Color[] recoveredValue1256 = new java.awt.Color[recoveredValue1255];
                        java.awt.Color[] recoveredValue1257 = recoveredValue1256;
                        int recoveredValue1258 = 0;
                        int recoveredValue1259 = (int)(recoveredValue1258);
                        int recoveredValue1260 = (int)(0);
                        looprecoveredValue1261: while (true) {
                           com.spire.presentation.packages.sprvoja recoveredValue1262 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue1263 = ((com.spire.presentation.packages.sprvoja)(recoveredValue1262)).spr_u2556__u233C__uFEFF__u2014_();
                           int recoveredValue1264 = recoveredValue1263.length;
                           if (recoveredValue1260 >= recoveredValue1264) {
                              int recoveredValue1265 = 1;
                              com.spire.presentation.packages.sprmqja recoveredValue1266 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                              byte recoveredValue1267 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1266)).spr_u2026__u00A9_();
                              int recoveredValue1268 = (recoveredValue1267 & 255);
                              com.spire.presentation.packages.sprmqja recoveredValue1269 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                              byte recoveredValue1270 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1269)).spr_u2026__u00A9_();
                              int recoveredValue1271 = (recoveredValue1270 & 255);
                              int recoveredValue1272 = (recoveredValue1268 - recoveredValue1271);
                              float recoveredValue1273 = (float)(recoveredValue1272);
                              float recoveredValue1274 = recoveredValue1273;
                              com.spire.presentation.packages.sprmqja recoveredValue1275 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                              byte recoveredValue1276 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1275)).spr_u2557__uFE3C_();
                              int recoveredValue1277 = (recoveredValue1276 & 255);
                              com.spire.presentation.packages.sprmqja recoveredValue1278 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                              byte recoveredValue1279 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1278)).spr_u2557__uFE3C_();
                              int recoveredValue1280 = (recoveredValue1279 & 255);
                              int recoveredValue1281 = (recoveredValue1277 - recoveredValue1280);
                              float recoveredValue1282 = (float)(recoveredValue1281);
                              float recoveredValue1283 = recoveredValue1282;
                              com.spire.presentation.packages.sprmqja recoveredValue1284 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                              byte recoveredValue1285 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1284)).spr_u2584__u2020_();
                              int recoveredValue1286 = (recoveredValue1285 & 255);
                              com.spire.presentation.packages.sprmqja recoveredValue1287 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                              byte recoveredValue1288 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1287)).spr_u2584__u2020_();
                              int recoveredValue1289 = (recoveredValue1288 & 255);
                              int recoveredValue1290 = (recoveredValue1286 - recoveredValue1289);
                              float recoveredValue1291 = (float)(recoveredValue1290);
                              float recoveredValue1292 = recoveredValue1291;
                              com.spire.presentation.packages.sprmqja recoveredValue1293 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                              byte recoveredValue1294 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1293)).spr_u2512__u00AC_();
                              int recoveredValue1295 = (recoveredValue1294 & 255);
                              com.spire.presentation.packages.sprmqja recoveredValue1296 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                              byte recoveredValue1297 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1296)).spr_u2512__u00AC_();
                              int recoveredValue1298 = (recoveredValue1297 & 255);
                              int recoveredValue1299 = (recoveredValue1295 - recoveredValue1298);
                              float recoveredValue1300 = (float)(recoveredValue1299);
                              float recoveredValue1301 = recoveredValue1300;
                              int recoveredValue1302 = 0;
                              int recoveredValue1303 = (int)(recoveredValue1265);
                              int recoveredValue1304 = (int)(recoveredValue1302);
                              int recoveredValue1305 = (int)(0);
                              looprecoveredValue1306: while (true) {
                                 com.spire.presentation.packages.sprvoja recoveredValue1307 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                                 float[] recoveredValue1308 = ((com.spire.presentation.packages.sprvoja)(recoveredValue1307)).spr_u2513__u233E__uFEFF__u2014_();
                                 int recoveredValue1309 = recoveredValue1308.length;
                                 if (recoveredValue1305 >= recoveredValue1309) {
                                    ((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_ = 1.0F;
                                    ((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_ = 1.0F;
                                    com.spire.presentation.packages.spruwfa recoveredValue1310 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                                    com.spire.presentation.packages.spruwfa recoveredValue1311 = recoveredValue1310;
                                    boolean recoveredValue1312 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                                    if ((recoveredValue1312 ? 1 : 0) != 0) {
                                       com.spire.presentation.packages.spruwfa recoveredValue1313 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                       com.spire.presentation.packages.spruwfa recoveredValue1314 = recoveredValue1313;
                                       com.spire.presentation.packages.spraxfa recoveredValue1326 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1252), (java.awt.Color[])(recoveredValue1257), (com.spire.presentation.packages.spruwfa)(recoveredValue1314), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                       ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1326;
                                       com.spire.presentation.packages.spraxfa recoveredValue1327 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                       return (java.awt.Paint)(recoveredValue1327);
                                    } else {
                                       int recoveredValue1328 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                       if (recoveredValue1328 == 1) {
                                          com.spire.presentation.packages.spruwfa recoveredValue1329 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                          com.spire.presentation.packages.spruwfa recoveredValue1330 = recoveredValue1329;
                                          com.spire.presentation.packages.spraxfa recoveredValue1342 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1252), (java.awt.Color[])(recoveredValue1257), (com.spire.presentation.packages.spruwfa)(recoveredValue1330), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                          ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1342;
                                          com.spire.presentation.packages.spraxfa recoveredValue1343 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                          return (java.awt.Paint)(recoveredValue1343);
                                       } else {
                                          int recoveredValue1344 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                          if (recoveredValue1344 != 3) {
                                             int recoveredValue1345 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                             if (recoveredValue1345 != 4) {
                                                com.spire.presentation.packages.spraxfa recoveredValue1357 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1252), (java.awt.Color[])(recoveredValue1257), (com.spire.presentation.packages.spruwfa)(recoveredValue1311), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                                ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1357;
                                                com.spire.presentation.packages.spraxfa recoveredValue1358 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                                return (java.awt.Paint)(recoveredValue1358);
                                             } else {
                                                com.spire.presentation.packages.spruwfa recoveredValue1359 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                                                com.spire.presentation.packages.spruwfa recoveredValue1360 = recoveredValue1359;
                                                com.spire.presentation.packages.spraxfa recoveredValue1372 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1252), (java.awt.Color[])(recoveredValue1257), (com.spire.presentation.packages.spruwfa)(recoveredValue1360), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                                ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1372;
                                                com.spire.presentation.packages.spraxfa recoveredValue1373 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                                return (java.awt.Paint)(recoveredValue1373);
                                             }
                                          } else {
                                             com.spire.presentation.packages.spruwfa recoveredValue1374 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                             com.spire.presentation.packages.spruwfa recoveredValue1375 = recoveredValue1374;
                                             com.spire.presentation.packages.spraxfa recoveredValue1387 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1252), (java.awt.Color[])(recoveredValue1257), (com.spire.presentation.packages.spruwfa)(recoveredValue1375), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                             ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1387;
                                             com.spire.presentation.packages.spraxfa recoveredValue1388 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                             return (java.awt.Paint)(recoveredValue1388);
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprvoja recoveredValue1389 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                                    float[] recoveredValue1390 = ((com.spire.presentation.packages.sprvoja)(recoveredValue1389)).spr_u2513__u233E__uFEFF__u2014_();
                                    float recoveredValue1391 = recoveredValue1390[recoveredValue1304];
                                    float recoveredValue1392 = recoveredValue1391;
                                    com.spire.presentation.packages.sprmqja recoveredValue1473;
                                    tryExitrecoveredValue1393: {
                              try {
                                       if (recoveredValue1303 != 0) {
                                          com.spire.presentation.packages.sprmqja recoveredValue1394 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                          byte recoveredValue1395 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1394)).spr_u2026__u00A9_();
                                          int recoveredValue1396 = (recoveredValue1395 & 255);
                                          float recoveredValue1397 = (float)(recoveredValue1396);
                                          float recoveredValue1398 = (1.0F - recoveredValue1392);
                                          float recoveredValue1399 = (recoveredValue1274 * recoveredValue1398);
                                          float recoveredValue1400 = (recoveredValue1397 - recoveredValue1399);
                                          int recoveredValue1401 = (int)(recoveredValue1400);
                                          com.spire.presentation.packages.sprmqja recoveredValue1402 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                          byte recoveredValue1403 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1402)).spr_u2557__uFE3C_();
                                          int recoveredValue1404 = (recoveredValue1403 & 255);
                                          float recoveredValue1405 = (float)(recoveredValue1404);
                                          float recoveredValue1406 = (1.0F - recoveredValue1392);
                                          float recoveredValue1407 = (recoveredValue1283 * recoveredValue1406);
                                          float recoveredValue1408 = (recoveredValue1405 - recoveredValue1407);
                                          int recoveredValue1409 = (int)(recoveredValue1408);
                                          com.spire.presentation.packages.sprmqja recoveredValue1410 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                          byte recoveredValue1411 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1410)).spr_u2584__u2020_();
                                          int recoveredValue1412 = (recoveredValue1411 & 255);
                                          float recoveredValue1413 = (float)(recoveredValue1412);
                                          float recoveredValue1414 = (1.0F - recoveredValue1392);
                                          float recoveredValue1415 = (recoveredValue1292 * recoveredValue1414);
                                          float recoveredValue1416 = (recoveredValue1413 - recoveredValue1415);
                                          int recoveredValue1417 = (int)(recoveredValue1416);
                                          com.spire.presentation.packages.sprmqja recoveredValue1418 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_;
                                          byte recoveredValue1419 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1418)).spr_u2512__u00AC_();
                                          int recoveredValue1420 = (recoveredValue1419 & 255);
                                          float recoveredValue1421 = (float)(recoveredValue1420);
                                          float recoveredValue1422 = (1.0F - recoveredValue1392);
                                          float recoveredValue1423 = (recoveredValue1301 * recoveredValue1422);
                                          float recoveredValue1424 = (recoveredValue1421 - recoveredValue1423);
                                          int recoveredValue1425 = (int)(recoveredValue1424);
                                          com.spire.presentation.packages.sprmqja recoveredValue1426 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue1401), (int)(recoveredValue1409), (int)(recoveredValue1417), (int)(recoveredValue1425));
                                          com.spire.presentation.packages.sprmqja recoveredValue1427 = recoveredValue1426;
                                          java.awt.Color recoveredValue1428 = com.spire.presentation.packages.sprmqja.spr_u3181__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue1427));
                                          ((java.lang.Object[])(recoveredValue1257))[recoveredValue1304] = recoveredValue1428;
                                          recoveredValue1473 = (com.spire.presentation.packages.sprmqja)(recoveredValue1427);
                                          break tryExitrecoveredValue1393;
                                       } else {
                                          com.spire.presentation.packages.sprmqja recoveredValue1430 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                          byte recoveredValue1431 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1430)).spr_u2026__u00A9_();
                                          int recoveredValue1432 = (recoveredValue1431 & 255);
                                          float recoveredValue1433 = (float)(recoveredValue1432);
                                          float recoveredValue1434 = (recoveredValue1274 * recoveredValue1392);
                                          float recoveredValue1435 = (recoveredValue1433 + recoveredValue1434);
                                          int recoveredValue1436 = (int)(recoveredValue1435);
                                          com.spire.presentation.packages.sprmqja recoveredValue1437 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                          byte recoveredValue1438 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1437)).spr_u2557__uFE3C_();
                                          int recoveredValue1439 = (recoveredValue1438 & 255);
                                          float recoveredValue1440 = (float)(recoveredValue1439);
                                          float recoveredValue1441 = (recoveredValue1283 * recoveredValue1392);
                                          float recoveredValue1442 = (recoveredValue1440 + recoveredValue1441);
                                          int recoveredValue1443 = (int)(recoveredValue1442);
                                          com.spire.presentation.packages.sprmqja recoveredValue1444 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                          byte recoveredValue1445 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1444)).spr_u2584__u2020_();
                                          int recoveredValue1446 = (recoveredValue1445 & 255);
                                          float recoveredValue1447 = (float)(recoveredValue1446);
                                          float recoveredValue1448 = (recoveredValue1292 * recoveredValue1392);
                                          float recoveredValue1449 = (recoveredValue1447 + recoveredValue1448);
                                          int recoveredValue1450 = (int)(recoveredValue1449);
                                          com.spire.presentation.packages.sprmqja recoveredValue1451 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_;
                                          byte recoveredValue1452 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1451)).spr_u2512__u00AC_();
                                          int recoveredValue1453 = (recoveredValue1452 & 255);
                                          float recoveredValue1454 = (float)(recoveredValue1453);
                                          float recoveredValue1455 = (recoveredValue1301 * recoveredValue1392);
                                          float recoveredValue1456 = (recoveredValue1454 + recoveredValue1455);
                                          int recoveredValue1457 = (int)(recoveredValue1456);
                                          com.spire.presentation.packages.sprmqja recoveredValue1458 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue1436), (int)(recoveredValue1443), (int)(recoveredValue1450), (int)(recoveredValue1457));
                                          com.spire.presentation.packages.sprmqja recoveredValue1459 = recoveredValue1458;
                                          java.awt.Color recoveredValue1460 = com.spire.presentation.packages.sprmqja.spr_u3181__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue1459));
                                          ((java.lang.Object[])(recoveredValue1257))[recoveredValue1304] = recoveredValue1460;
                                          recoveredValue1473 = (com.spire.presentation.packages.sprmqja)(recoveredValue1459);
                                          break tryExitrecoveredValue1393;
                                       }
                                    } catch (java.lang.Exception recoveredValue1462) {
                                       if (recoveredValue1303 != 0) {
                                          int recoveredValue1463 = 0;
                                          int recoveredValue1464 = recoveredValue1304 + (1);
                                          int recoveredValue1465 = (int)(recoveredValue1463);
                                          int recoveredValue1466 = (int)(recoveredValue1464);
                                          int recoveredValue1467 = (int)(recoveredValue1464);
                                          recoveredValue1303 = recoveredValue1465;
                                          recoveredValue1304 = recoveredValue1466;
                                          recoveredValue1305 = recoveredValue1467;
                                          continue looprecoveredValue1306;
                                       } else {
                                          int recoveredValue1468 = 1;
                                          int recoveredValue1469 = recoveredValue1304 + (1);
                                          int recoveredValue1470 = (int)(recoveredValue1468);
                                          int recoveredValue1471 = (int)(recoveredValue1469);
                                          int recoveredValue1472 = (int)(recoveredValue1469);
                                          recoveredValue1303 = recoveredValue1470;
                                          recoveredValue1304 = recoveredValue1471;
                                          recoveredValue1305 = recoveredValue1472;
                                          continue looprecoveredValue1306;
                                       }
                                    }
                                    }
                                    if (recoveredValue1303 != 0) {
                                       int recoveredValue1474 = 0;
                                       int recoveredValue1475 = recoveredValue1304 + (1);
                                       int recoveredValue1476 = (int)(recoveredValue1474);
                                       int recoveredValue1477 = (int)(recoveredValue1475);
                                       int recoveredValue1478 = (int)(recoveredValue1475);
                                       recoveredValue1303 = recoveredValue1476;
                                       recoveredValue1304 = recoveredValue1477;
                                       recoveredValue1305 = recoveredValue1478;
                                       continue looprecoveredValue1306;
                                    } else {
                                       int recoveredValue1479 = 1;
                                       int recoveredValue1480 = recoveredValue1304 + (1);
                                       int recoveredValue1481 = (int)(recoveredValue1479);
                                       int recoveredValue1482 = (int)(recoveredValue1480);
                                       int recoveredValue1483 = (int)(recoveredValue1480);
                                       recoveredValue1303 = recoveredValue1481;
                                       recoveredValue1304 = recoveredValue1482;
                                       recoveredValue1305 = recoveredValue1483;
                                       continue looprecoveredValue1306;
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprvoja recoveredValue1484 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                              float[] recoveredValue1485 = ((com.spire.presentation.packages.sprvoja)(recoveredValue1484)).spr_u2556__u233C__uFEFF__u2014_();
                              float recoveredValue1486 = recoveredValue1485[recoveredValue1259];
                              int recoveredValue1487 = recoveredValue1259 + (1);
                              recoveredValue1252[recoveredValue1259] = recoveredValue1486;
                              int recoveredValue1488 = (int)(recoveredValue1487);
                              int recoveredValue1489 = (int)(recoveredValue1487);
                              recoveredValue1259 = recoveredValue1488;
                              recoveredValue1260 = recoveredValue1489;
                              continue looprecoveredValue1261;
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprdlja recoveredValue1490 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
               float[] recoveredValue1491 = ((com.spire.presentation.packages.sprdlja)(recoveredValue1490)).spr_u2556__u233C__uFEFF__u2014_();
               int recoveredValue1492 = recoveredValue1491.length;
               float[] recoveredValue1493 = new float[recoveredValue1492];
               float[] recoveredValue1494 = recoveredValue1493;
               com.spire.presentation.packages.sprdlja recoveredValue1495 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqja[] recoveredValue1496 = ((com.spire.presentation.packages.sprdlja)(recoveredValue1495)).spr_u2020__u250D_();
               int recoveredValue1497 = recoveredValue1496.length;
               java.awt.Color[] recoveredValue1498 = new java.awt.Color[recoveredValue1497];
               java.awt.Color[] recoveredValue1499 = recoveredValue1498;
               int recoveredValue1500 = 0;
               int recoveredValue1501 = (int)(recoveredValue1500);
               int recoveredValue1502 = (int)(0);
               looprecoveredValue1503: while (true) {
                  com.spire.presentation.packages.sprdlja recoveredValue1504 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  float[] recoveredValue1505 = ((com.spire.presentation.packages.sprdlja)(recoveredValue1504)).spr_u2556__u233C__uFEFF__u2014_();
                  int recoveredValue1506 = recoveredValue1505.length;
                  if (recoveredValue1502 >= recoveredValue1506) {
                     int recoveredValue1507 = 0;
                     int recoveredValue1508 = (int)(recoveredValue1507);
                     int recoveredValue1509 = (int)(0);
                     looprecoveredValue1510: while (true) {
                        com.spire.presentation.packages.sprdlja recoveredValue1511 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                        com.spire.presentation.packages.sprmqja[] recoveredValue1512 = ((com.spire.presentation.packages.sprdlja)(recoveredValue1511)).spr_u2020__u250D_();
                        int recoveredValue1513 = recoveredValue1512.length;
                        if (recoveredValue1509 >= recoveredValue1513) {
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_ = 1.0F;
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_ = 1.0F;
                           ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AC_ = ((0 & 1) != 0);
                           com.spire.presentation.packages.spruwfa recoveredValue1514 = com.spire.presentation.packages.spruwfa.spr_u2026_;
                           com.spire.presentation.packages.spruwfa recoveredValue1515 = recoveredValue1514;
                           boolean recoveredValue1516 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00B6_;
                           if ((recoveredValue1516 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.spruwfa recoveredValue1517 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                              com.spire.presentation.packages.spruwfa recoveredValue1518 = recoveredValue1517;
                              com.spire.presentation.packages.spraxfa recoveredValue1530 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1494), (java.awt.Color[])(recoveredValue1499), (com.spire.presentation.packages.spruwfa)(recoveredValue1518), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                              ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1530;
                              com.spire.presentation.packages.spraxfa recoveredValue1531 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                              return (java.awt.Paint)(recoveredValue1531);
                           } else {
                              int recoveredValue1532 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                              if (recoveredValue1532 == 1) {
                                 com.spire.presentation.packages.spruwfa recoveredValue1533 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                 com.spire.presentation.packages.spruwfa recoveredValue1534 = recoveredValue1533;
                                 com.spire.presentation.packages.spraxfa recoveredValue1546 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1494), (java.awt.Color[])(recoveredValue1499), (com.spire.presentation.packages.spruwfa)(recoveredValue1534), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                 ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1546;
                                 com.spire.presentation.packages.spraxfa recoveredValue1547 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                 return (java.awt.Paint)(recoveredValue1547);
                              } else {
                                 int recoveredValue1548 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                 if (recoveredValue1548 != 3) {
                                    int recoveredValue1549 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_;
                                    if (recoveredValue1549 != 4) {
                                       com.spire.presentation.packages.spraxfa recoveredValue1561 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1494), (java.awt.Color[])(recoveredValue1499), (com.spire.presentation.packages.spruwfa)(recoveredValue1515), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                       ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1561;
                                       com.spire.presentation.packages.spraxfa recoveredValue1562 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                       return (java.awt.Paint)(recoveredValue1562);
                                    } else {
                                       com.spire.presentation.packages.spruwfa recoveredValue1563 = com.spire.presentation.packages.spruwfa.spr_u201D_;
                                       com.spire.presentation.packages.spruwfa recoveredValue1564 = recoveredValue1563;
                                       com.spire.presentation.packages.spraxfa recoveredValue1576 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1494), (java.awt.Color[])(recoveredValue1499), (com.spire.presentation.packages.spruwfa)(recoveredValue1564), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                       ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1576;
                                       com.spire.presentation.packages.spraxfa recoveredValue1577 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                       return (java.awt.Paint)(recoveredValue1577);
                                    }
                                 } else {
                                    com.spire.presentation.packages.spruwfa recoveredValue1578 = com.spire.presentation.packages.spruwfa.spr_u203C_;
                                    com.spire.presentation.packages.spruwfa recoveredValue1579 = recoveredValue1578;
                                    com.spire.presentation.packages.spraxfa recoveredValue1591 = new com.spire.presentation.packages.spraxfa((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_))).spr_u3181_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_))).spr_u3181_())), (float[])(recoveredValue1494), (java.awt.Color[])(recoveredValue1499), (com.spire.presentation.packages.spruwfa)(recoveredValue1579), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_)), (float)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_)));
                                    ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_ = recoveredValue1591;
                                    com.spire.presentation.packages.spraxfa recoveredValue1592 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00AE_;
                                    return (java.awt.Paint)(recoveredValue1592);
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprdlja recoveredValue1593 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                           com.spire.presentation.packages.sprmqja[] recoveredValue1594 = ((com.spire.presentation.packages.sprdlja)(recoveredValue1593)).spr_u2020__u250D_();
                           com.spire.presentation.packages.sprmqja recoveredValue1595 = recoveredValue1594[recoveredValue1508];
                           com.spire.presentation.packages.sprmqja recoveredValue1596 = recoveredValue1595;
                           java.awt.Color recoveredValue1606 = new java.awt.Color((int)((((((com.spire.presentation.packages.sprmqja)(recoveredValue1596)).spr_u2557__uFE3C_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)(recoveredValue1596)).spr_u2584__u2020_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)(recoveredValue1596)).spr_u2512__u00AC_()) & 255))), (int)((((((com.spire.presentation.packages.sprmqja)(recoveredValue1596)).spr_u2026__u00A9_()) & 255))));
                           int recoveredValue1607 = recoveredValue1508 + (1);
                           ((java.lang.Object[])(recoveredValue1499))[recoveredValue1508] = recoveredValue1606;
                           int recoveredValue1608 = (int)(recoveredValue1607);
                           int recoveredValue1609 = (int)(recoveredValue1607);
                           recoveredValue1508 = recoveredValue1608;
                           recoveredValue1509 = recoveredValue1609;
                           continue looprecoveredValue1510;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprdlja recoveredValue1610 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     float[] recoveredValue1611 = ((com.spire.presentation.packages.sprdlja)(recoveredValue1610)).spr_u2556__u233C__uFEFF__u2014_();
                     float recoveredValue1612 = recoveredValue1611[recoveredValue1501];
                     int recoveredValue1613 = recoveredValue1501 + (1);
                     recoveredValue1494[recoveredValue1501] = recoveredValue1612;
                     int recoveredValue1614 = (int)(recoveredValue1613);
                     int recoveredValue1615 = (int)(recoveredValue1613);
                     recoveredValue1501 = recoveredValue1614;
                     recoveredValue1502 = recoveredValue1615;
                     continue looprecoveredValue1503;
                  }
               }
            }
         }
      }
   }

   public sprsuja[] spr_u2154__u233B__uFEFF__u2014_/* $VF was: spr⅔⌻﻿— */(float f, float f1, float f2, float f3, boolean i) {
      float f4 = f2 - f;
      float f5 = f3 - f1;
      sprsuja sprsuja = new sprsuja(f + f4 / 2.0F, f1 + f5 / 2.0F);
      float f6 = (float)Math.atan2(f4, f5);
      float f7 = f4 * (float)Math.cos(f6);
      if (!i) {
         f6 = -f6;
      }

      sprsuja[] asprsuja1 = new sprsuja[2];
      boolean flag = true;
      boolean flag1 = false;
      asprsuja1[0] = new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f7, sprsuja.spr_u3181_());
      asprsuja1[1] = new sprsuja(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f7, sprsuja.spr_u3181_());
      sprsuja[] asprsuja = asprsuja1;
      sprfqja sprfqja = new sprfqja();
      sprfqja.spr_u203C__u2520_/* $VF was: spr‼┠ */(f6 * (float) (180.0 / Math.PI), sprsuja.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      sprfqja.spr_u2525__u2515_/* $VF was: spr┥┕ */(asprsuja);
      this.spr_u2521__u2122_/* $VF was: spr┡™ */(sprfqja);
      return asprsuja;
   }

   

   public void spr_u2018__u233C__uFEFF__u2014_/* $VF was: spr‘⌼﻿— */(float f) {
      this.spr_u21AE__u233B__uFEFF__u2014_/* $VF was: spr↮⌻﻿— */(f, 1.0F);
   }

   public void spr_u2023__u00A7_/* $VF was: spr‣§ */(float f, int i) {
      this.spr_u2583__u232D__uFEFF__u2014_/* $VF was: spr▃⌭﻿— */(f, i);
   }

   public void spr_u21C7__u233C__uFEFF__u2014_/* $VF was: spr⇇⌼﻿— */(sprmqja[] asprmqja) {
      if (asprmqja == null) {
         throw new sprkyja("colors");
      }

      this.spr_u2031_ = sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(asprmqja[0].spr_u2447__u2528_/* $VF was: spr⑇┨ */());
      this.spr_u201C_ = sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(asprmqja[1].spr_u2447__u2528_/* $VF was: spr⑇┨ */());
      this.spr_u00AE_ = null;
   }

   public void spr_uFE34__u00A7_/* $VF was: spr︴§ */(sprfqja sprfqja, int i) {
      this.spr_u232E__u232D__uFEFF__u2014_/* $VF was: spr⌮⌭﻿— */(sprfqja, i);
   }

   public void spr_u2591__u00A7_/* $VF was: spr░§ */(float f, float f1) {
      this.spr_u2594__u232D__uFEFF__u2014_/* $VF was: spr▔⌭﻿— */(f, f1, 0);
   }

   public int spr_u2013__u250B_/* $VF was: spr–┋ */() {
      return this.spr_u2046_;
   }

   private void spr_u233E__u233B__uFEFF__u2014_(sprgeja arg0) {
      if ((double)arg0.spr_u222B__u00AC_() == (double)0.0F || (double)arg0.spr_u2525__uFEFF__u2014_() == (double)0.0F) {
         throw new sprquha(sprfsz.spr_u2156__u201C_("\\\\MMOWIUK\u0019MX@WAM\u000eQOOK\u0019YPJMF\u0019AK\u000eQKPIQZ\u0019KH[XB\u0019ZV\u000e\t"));
      }
   }


   private void spr_u21C7__u233B__uFEFF__u2014_(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprmqja arg1, com.spire.presentation.packages.sprmqja arg2, double arg3, boolean arg4, int arg5) {
      this.spr_u232D__u233C__uFEFF__u2014_();
      this.spr_u2046_ = arg5;
      int recoveredValue0 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u2447__u2528_();
      com.spire.presentation.packages.sprmqja recoveredValue1 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u2447__u2528_();
      com.spire.presentation.packages.sprmqja recoveredValue3 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue2));
      this.spr_u201C_ = recoveredValue3;
      boolean recoveredValue4 = java.lang.Double.isNaN((double)(arg3));
      if ((recoveredValue4 ? 1 : 0) != 0) {
         this.spr_u2018_ = 0.0D;
         this.spr_u00A9_ = arg4;
         com.spire.presentation.packages.sprsuja recoveredValue5 = this.spr_u2022_;
         float recoveredValue6 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u25A0__u253F_((float)(recoveredValue6));
         com.spire.presentation.packages.sprsuja recoveredValue7 = this.spr_u2022_;
         float recoveredValue8 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue7)).spr_u2514__u253F_((float)(recoveredValue8));
         com.spire.presentation.packages.sprsuja recoveredValue9 = this.spr_u2019_;
         float recoveredValue10 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_();
         float recoveredValue11 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_();
         float recoveredValue12 = (recoveredValue10 + recoveredValue11);
         ((com.spire.presentation.packages.sprsuja)(recoveredValue9)).spr_u25A0__u253F_((float)(recoveredValue12));
         com.spire.presentation.packages.sprsuja recoveredValue13 = this.spr_u2019_;
         float recoveredValue14 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue13)).spr_u2514__u253F_((float)(recoveredValue14));
         com.spire.presentation.packages.sprgeja recoveredValue15 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u215C__u2530_();
         this.spr_uFE3B_ = recoveredValue15;
         this.spr_u2522__u233B__uFEFF__u2014_();
         return;
      } else {
         double recoveredValue16 = (arg3 % 360.0D);
         this.spr_u2018_ = recoveredValue16;
         this.spr_u00A9_ = arg4;
         com.spire.presentation.packages.sprsuja recoveredValue17 = this.spr_u2022_;
         float recoveredValue18 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue17)).spr_u25A0__u253F_((float)(recoveredValue18));
         com.spire.presentation.packages.sprsuja recoveredValue19 = this.spr_u2022_;
         float recoveredValue20 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue19)).spr_u2514__u253F_((float)(recoveredValue20));
         com.spire.presentation.packages.sprsuja recoveredValue21 = this.spr_u2019_;
         float recoveredValue22 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_();
         float recoveredValue23 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_();
         float recoveredValue24 = (recoveredValue22 + recoveredValue23);
         ((com.spire.presentation.packages.sprsuja)(recoveredValue21)).spr_u25A0__u253F_((float)(recoveredValue24));
         com.spire.presentation.packages.sprsuja recoveredValue25 = this.spr_u2019_;
         float recoveredValue26 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue25)).spr_u2514__u253F_((float)(recoveredValue26));
         com.spire.presentation.packages.sprgeja recoveredValue27 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u215C__u2530_();
         this.spr_uFE3B_ = recoveredValue27;
         this.spr_u2522__u233B__uFEFF__u2014_();
         return;
      }
   }

   private void spr_u232D__u233C__uFEFF__u2014_() {
      this.spr_u2046_ = 0;
      com.spire.presentation.packages.sprfqja recoveredValue1 = new com.spire.presentation.packages.sprfqja();
      ((com.spire.presentation.packages.sprwuja)(this)).spr_u2521__u2122_((com.spire.presentation.packages.sprfqja)(recoveredValue1));
      com.spire.presentation.packages.sprgeja recoveredValue3 = new com.spire.presentation.packages.sprgeja();
      this.spr_uFE3B_ = recoveredValue3;
      this.spr_u2021_ = ((0 & 1) != 0);
      this.spr_u2018_ = 45.0D;
      this.spr_u00A9_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprdlja recoveredValue5 = new com.spire.presentation.packages.sprdlja((int)(0));
      this.spr_u00A7_ = recoveredValue5;
      this.spr_u2586__u233B__uFEFF__u2014_();
      return;
   }

   private void spr_u2586__u233B__uFEFF__u2014_() {
      com.spire.presentation.packages.sprvoja recoveredValue1 = new com.spire.presentation.packages.sprvoja((int)(1));
      this.spr_u203B_ = recoveredValue1;
      com.spire.presentation.packages.sprvoja recoveredValue2 = this.spr_u203B_;
      float[] recoveredValue3 = new float[1];
      recoveredValue3[0] = 1.0F;
      ((com.spire.presentation.packages.sprvoja)(recoveredValue2)).spr_u224B__u233E__uFEFF__u2014_((float[])(recoveredValue3));
      com.spire.presentation.packages.sprvoja recoveredValue4 = this.spr_u203B_;
      float[] recoveredValue5 = new float[1];
      recoveredValue5[0] = 0.0F;
      ((com.spire.presentation.packages.sprvoja)(recoveredValue4)).spr_u257B__u233C__uFEFF__u2014_((float[])(recoveredValue5));
      return;
   }

   private double spr_u250A__u233B__uFEFF__u2014_(int arg0) {
      switch (arg0) {
         case 0: default: {
         return (double)(0.0D);
         }
         case 1: {
         double recoveredValue0 = (double)(90.0D);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               double recoveredValue2 = (double)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return (double)(recoveredValue0);
            }
         }
         }
         case 2: {
         return (double)(45.0D);
         }
         case 3: {
         return (double)(135.0D);
         }
      }
   }


   public sprwuja(com.spire.presentation.packages.sprpeja arg0, com.spire.presentation.packages.sprmqja arg1, com.spire.presentation.packages.sprmqja arg2, float arg3) {
      com.spire.presentation.packages.sprmqja recoveredValue0 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprmqja recoveredValue1 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
      this((com.spire.presentation.packages.sprpeja)(arg0), (com.spire.presentation.packages.sprmqja)(recoveredValue0), (com.spire.presentation.packages.sprmqja)(recoveredValue1), (float)(arg3), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprwuja(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprmqja arg1, com.spire.presentation.packages.sprmqja arg2, int arg3) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue1 = new com.spire.presentation.packages.sprgeja();
      this.spr_uFE3B_ = recoveredValue1;
      this.spr_u00A9_ = ((0 & 1) != 0);
      this.spr_u203C_ = ((0 & 1) != 0);
      this.spr_u00AC_ = ((0 & 1) != 0);
      this.spr_u2018_ = 45.0D;
      this.spr_u00B6_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprsuja recoveredValue3 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2022_ = recoveredValue3;
      com.spire.presentation.packages.sprsuja recoveredValue5 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2019_ = recoveredValue5;
      com.spire.presentation.packages.sprmqja recoveredValue7 = new com.spire.presentation.packages.sprmqja();
      this.spr_u2031_ = recoveredValue7;
      com.spire.presentation.packages.sprmqja recoveredValue9 = new com.spire.presentation.packages.sprmqja();
      this.spr_u201C_ = recoveredValue9;
      this.spr_u2026_ = 1.0F;
      this.spr_u2020_ = 1.0F;
      this.spr_u00AE_ = null;
      if (arg3 < 0) {
         com.spire.presentation.packages.sprutja recoveredValue13 = new com.spire.presentation.packages.sprutja((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("BP@\\OKiKO]G\\@McVJ\\"))))));
         throw recoveredValue13;
      } else {
         if (!(arg3 <= 3)) {
            com.spire.presentation.packages.sprutja recoveredValue17 = new com.spire.presentation.packages.sprutja((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("BP@\\OKiKO]G\\@McVJ\\"))))));
            throw recoveredValue17;
         }
         this.spr_u233E__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(arg0));
         com.spire.presentation.packages.sprgeja recoveredValue18 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprmqja recoveredValue19 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprmqja recoveredValue20 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
         double recoveredValue21 = this.spr_u250A__u233B__uFEFF__u2014_((int)(arg3));
         this.spr_u21C7__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue18), (com.spire.presentation.packages.sprmqja)(recoveredValue19), (com.spire.presentation.packages.sprmqja)(recoveredValue20), (double)(recoveredValue21), (boolean)(((0 & 1) != 0)), (int)(0));
         return;
      }
   }

   public sprwuja(com.spire.presentation.packages.sprgvja arg0, com.spire.presentation.packages.sprgvja arg1, com.spire.presentation.packages.sprmqja arg2, com.spire.presentation.packages.sprmqja arg3) {
      com.spire.presentation.packages.sprnwfa recoveredValue0 = com.spire.presentation.packages.sprnwfa.spr_u2536__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprgvja)(arg0));
      com.spire.presentation.packages.sprnwfa recoveredValue1 = com.spire.presentation.packages.sprnwfa.spr_u2536__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprgvja)(arg1));
      com.spire.presentation.packages.sprmqja recoveredValue2 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprmqja recoveredValue3 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u215C__u2530_();
      this((com.spire.presentation.packages.sprnwfa)(recoveredValue0), (com.spire.presentation.packages.sprnwfa)(recoveredValue1), (com.spire.presentation.packages.sprmqja)(recoveredValue2), (com.spire.presentation.packages.sprmqja)(recoveredValue3));
      return;
   }

   public sprwuja(com.spire.presentation.packages.sprpeja arg0, com.spire.presentation.packages.sprmqja arg1, com.spire.presentation.packages.sprmqja arg2, float arg3, boolean arg4) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue1 = new com.spire.presentation.packages.sprgeja();
      this.spr_uFE3B_ = recoveredValue1;
      this.spr_u00A9_ = ((0 & 1) != 0);
      this.spr_u203C_ = ((0 & 1) != 0);
      this.spr_u00AC_ = ((0 & 1) != 0);
      this.spr_u2018_ = 45.0D;
      this.spr_u00B6_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprsuja recoveredValue3 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2022_ = recoveredValue3;
      com.spire.presentation.packages.sprsuja recoveredValue5 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2019_ = recoveredValue5;
      com.spire.presentation.packages.sprmqja recoveredValue7 = new com.spire.presentation.packages.sprmqja();
      this.spr_u2031_ = recoveredValue7;
      com.spire.presentation.packages.sprmqja recoveredValue9 = new com.spire.presentation.packages.sprmqja();
      this.spr_u201C_ = recoveredValue9;
      this.spr_u2026_ = 1.0F;
      this.spr_u2020_ = 1.0F;
      this.spr_u00AE_ = null;
      com.spire.presentation.packages.sprgeja recoveredValue10 = com.spire.presentation.packages.sprgeja.spr_u2122__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprpeja)(arg0));
      com.spire.presentation.packages.sprgeja recoveredValue11 = recoveredValue10;
      this.spr_u233E__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue10));
      this.spr_uFE3B_ = recoveredValue11;
      double recoveredValue12 = (double)(arg3);
      this.spr_u21C7__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue11), (com.spire.presentation.packages.sprmqja)(arg1), (com.spire.presentation.packages.sprmqja)(arg2), (double)(recoveredValue12), (boolean)(arg4), (int)(0));
      return;
   }

   public sprwuja(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprmqja arg2, com.spire.presentation.packages.sprmqja arg3) {
      com.spire.presentation.packages.sprnwfa recoveredValue0 = com.spire.presentation.packages.sprnwfa.spr_u2555__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprsuja)(arg0));
      com.spire.presentation.packages.sprnwfa recoveredValue1 = com.spire.presentation.packages.sprnwfa.spr_u2555__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprsuja)(arg1));
      com.spire.presentation.packages.sprmqja recoveredValue2 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprmqja recoveredValue3 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u215C__u2530_();
      this((com.spire.presentation.packages.sprnwfa)(recoveredValue0), (com.spire.presentation.packages.sprnwfa)(recoveredValue1), (com.spire.presentation.packages.sprmqja)(recoveredValue2), (com.spire.presentation.packages.sprmqja)(recoveredValue3));
      return;
   }

   private sprwuja(com.spire.presentation.packages.sprnwfa arg0, com.spire.presentation.packages.sprnwfa arg1, com.spire.presentation.packages.sprmqja arg2, com.spire.presentation.packages.sprmqja arg3) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue1 = new com.spire.presentation.packages.sprgeja();
      this.spr_uFE3B_ = recoveredValue1;
      this.spr_u00A9_ = ((0 & 1) != 0);
      this.spr_u203C_ = ((0 & 1) != 0);
      this.spr_u00AC_ = ((0 & 1) != 0);
      this.spr_u2018_ = 45.0D;
      this.spr_u00B6_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprsuja recoveredValue3 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2022_ = recoveredValue3;
      com.spire.presentation.packages.sprsuja recoveredValue5 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2019_ = recoveredValue5;
      com.spire.presentation.packages.sprmqja recoveredValue7 = new com.spire.presentation.packages.sprmqja();
      this.spr_u2031_ = recoveredValue7;
      com.spire.presentation.packages.sprmqja recoveredValue9 = new com.spire.presentation.packages.sprmqja();
      this.spr_u201C_ = recoveredValue9;
      this.spr_u2026_ = 1.0F;
      this.spr_u2020_ = 1.0F;
      this.spr_u00AE_ = null;
      com.spire.presentation.packages.sprgvja recoveredValue10 = com.spire.presentation.packages.sprnwfa.spr_u253F__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprnwfa)(arg0));
      com.spire.presentation.packages.sprgvja recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprgvja recoveredValue12 = com.spire.presentation.packages.sprnwfa.spr_u253F__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprnwfa)(arg1));
      com.spire.presentation.packages.sprgvja recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprgvja recoveredValue14 = com.spire.presentation.packages.sprnwfa.spr_u2527__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprnwfa)(arg0));
      com.spire.presentation.packages.sprgvja recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprgvja recoveredValue16 = com.spire.presentation.packages.sprnwfa.spr_u2527__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprnwfa)(arg1));
      com.spire.presentation.packages.sprgvja recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprsuja recoveredValue18 = com.spire.presentation.packages.sprnwfa.spr_u250D__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprnwfa)(arg0));
      com.spire.presentation.packages.sprsuja recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprsuja recoveredValue20 = com.spire.presentation.packages.sprnwfa.spr_u250D__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprnwfa)(arg1));
      com.spire.presentation.packages.sprsuja recoveredValue21 = recoveredValue20;
      boolean recoveredValue22 = ((com.spire.presentation.packages.sprgvja)(recoveredValue11)).equals((java.lang.Object)(recoveredValue13));
      if ((recoveredValue22 ? 1 : 0) != 0) {
         boolean recoveredValue23 = ((com.spire.presentation.packages.sprgvja)(recoveredValue15)).equals((java.lang.Object)(recoveredValue17));
         if ((recoveredValue23 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprsuja recoveredValue24 = com.spire.presentation.packages.sprnwfa.spr_u250D__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprnwfa)(arg0));
            com.spire.presentation.packages.sprsuja recoveredValue25 = com.spire.presentation.packages.sprnwfa.spr_u250D__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprnwfa)(arg1));
            com.spire.presentation.packages.sprmqja recoveredValue26 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprmqja recoveredValue27 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u215C__u2530_();
            this.spr_u232C__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprsuja)(recoveredValue24), (com.spire.presentation.packages.sprsuja)(recoveredValue25), (com.spire.presentation.packages.sprmqja)(recoveredValue26), (com.spire.presentation.packages.sprmqja)(recoveredValue27), (int)(0));
            this.spr_u00AE_ = null;
            return;
         } else {
            com.spire.presentation.packages.sprmqja recoveredValue28 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprmqja recoveredValue29 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u215C__u2530_();
            this.spr_u232C__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprsuja)(recoveredValue19), (com.spire.presentation.packages.sprsuja)(recoveredValue21), (com.spire.presentation.packages.sprmqja)(recoveredValue28), (com.spire.presentation.packages.sprmqja)(recoveredValue29), (int)(0));
            this.spr_u00AE_ = null;
            return;
         }
      } else {
         com.spire.presentation.packages.sprmqja recoveredValue30 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprmqja recoveredValue31 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u215C__u2530_();
         this.spr_u232C__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprsuja)(recoveredValue19), (com.spire.presentation.packages.sprsuja)(recoveredValue21), (com.spire.presentation.packages.sprmqja)(recoveredValue30), (com.spire.presentation.packages.sprmqja)(recoveredValue31), (int)(0));
         this.spr_u00AE_ = null;
         return;
      }
   }

   public sprwuja(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprmqja arg1, com.spire.presentation.packages.sprmqja arg2, float arg3) {
      com.spire.presentation.packages.sprmqja recoveredValue0 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprmqja recoveredValue1 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
      this((com.spire.presentation.packages.sprgeja)(arg0), (com.spire.presentation.packages.sprmqja)(recoveredValue0), (com.spire.presentation.packages.sprmqja)(recoveredValue1), (float)(arg3), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprwuja(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprmqja arg1, com.spire.presentation.packages.sprmqja arg2, float arg3, boolean arg4) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue1 = new com.spire.presentation.packages.sprgeja();
      this.spr_uFE3B_ = recoveredValue1;
      this.spr_u00A9_ = ((0 & 1) != 0);
      this.spr_u203C_ = ((0 & 1) != 0);
      this.spr_u00AC_ = ((0 & 1) != 0);
      this.spr_u2018_ = 45.0D;
      this.spr_u00B6_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprsuja recoveredValue3 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2022_ = recoveredValue3;
      com.spire.presentation.packages.sprsuja recoveredValue5 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2019_ = recoveredValue5;
      com.spire.presentation.packages.sprmqja recoveredValue7 = new com.spire.presentation.packages.sprmqja();
      this.spr_u2031_ = recoveredValue7;
      com.spire.presentation.packages.sprmqja recoveredValue9 = new com.spire.presentation.packages.sprmqja();
      this.spr_u201C_ = recoveredValue9;
      this.spr_u2026_ = 1.0F;
      this.spr_u2020_ = 1.0F;
      this.spr_u00AE_ = null;
      this.spr_u233E__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(arg0));
      double recoveredValue10 = (double)(arg3);
      this.spr_u21C7__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(arg0), (com.spire.presentation.packages.sprmqja)(arg1), (com.spire.presentation.packages.sprmqja)(arg2), (double)(recoveredValue10), (boolean)(arg4), (int)(0));
      return;
   }

   public sprwuja(com.spire.presentation.packages.sprpeja arg0, com.spire.presentation.packages.sprmqja arg1, com.spire.presentation.packages.sprmqja arg2, int arg3) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue1 = new com.spire.presentation.packages.sprgeja();
      this.spr_uFE3B_ = recoveredValue1;
      this.spr_u00A9_ = ((0 & 1) != 0);
      this.spr_u203C_ = ((0 & 1) != 0);
      this.spr_u00AC_ = ((0 & 1) != 0);
      this.spr_u2018_ = 45.0D;
      this.spr_u00B6_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprsuja recoveredValue3 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2022_ = recoveredValue3;
      com.spire.presentation.packages.sprsuja recoveredValue5 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      this.spr_u2019_ = recoveredValue5;
      com.spire.presentation.packages.sprmqja recoveredValue7 = new com.spire.presentation.packages.sprmqja();
      this.spr_u2031_ = recoveredValue7;
      com.spire.presentation.packages.sprmqja recoveredValue9 = new com.spire.presentation.packages.sprmqja();
      this.spr_u201C_ = recoveredValue9;
      this.spr_u2026_ = 1.0F;
      this.spr_u2020_ = 1.0F;
      this.spr_u00AE_ = null;
      if (arg3 < 0) {
         com.spire.presentation.packages.sprutja recoveredValue13 = new com.spire.presentation.packages.sprutja((java.lang.String)((com.spire.presentation.packages.sprriia.spr_u2156__u201C_((java.lang.String)(("`\u0013b\u001fm\bK\bm\u001ee\u001fb\u000eA\u0015h\u001f"))))));
         throw recoveredValue13;
      } else {
         if (!(arg3 <= 3)) {
            com.spire.presentation.packages.sprutja recoveredValue17 = new com.spire.presentation.packages.sprutja((java.lang.String)((com.spire.presentation.packages.sprriia.spr_u2156__u201C_((java.lang.String)(("`\u0013b\u001fm\bK\bm\u001ee\u001fb\u000eA\u0015h\u001f"))))));
            throw recoveredValue17;
         }
         com.spire.presentation.packages.sprgeja recoveredValue18 = com.spire.presentation.packages.sprgeja.spr_u2122__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprpeja)(arg0));
         this.spr_u233E__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue18));
         com.spire.presentation.packages.sprgeja recoveredValue19 = com.spire.presentation.packages.sprgeja.spr_u2122__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprpeja)(arg0));
         this.spr_uFE3B_ = recoveredValue19;
         com.spire.presentation.packages.sprgeja recoveredValue20 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprmqja recoveredValue21 = ((com.spire.presentation.packages.sprmqja)(arg1)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprmqja recoveredValue22 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u215C__u2530_();
         double recoveredValue23 = this.spr_u250A__u233B__uFEFF__u2014_((int)(arg3));
         this.spr_u21C7__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(recoveredValue20), (com.spire.presentation.packages.sprmqja)(recoveredValue21), (com.spire.presentation.packages.sprmqja)(recoveredValue22), (double)(recoveredValue23), (boolean)(((0 & 1) != 0)), (int)(0));
         return;
      }
   }

   private boolean spr_u2540__u233B__uFEFF__u2014_(float arg0, float arg1) {
      ((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_ = arg0;
      ((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_ = arg1;
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      int recoveredValue2 = 3;
      int recoveredValue3 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
      if (recoveredValue3 == 0) {
         int recoveredValue4 = 2;
         com.spire.presentation.packages.sprvoja recoveredValue5 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
         float[] recoveredValue6 = ((com.spire.presentation.packages.sprvoja)(recoveredValue5)).spr_u2556__u233C__uFEFF__u2014_();
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue7 == recoveredValue4) {
            com.spire.presentation.packages.sprdlja recoveredValue8 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
            com.spire.presentation.packages.sprmqja[] recoveredValue9 = ((com.spire.presentation.packages.sprdlja)(recoveredValue8)).spr_u2020__u250D_();
            int recoveredValue10 = recoveredValue9.length;
            if (recoveredValue10 == 0) {
               int recoveredValue11 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
               if (recoveredValue11 != 0) {
                  int recoveredValue12 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                  if (recoveredValue12 != 0) {
                     com.spire.presentation.packages.sprvoja recoveredValue13 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue14 = ((com.spire.presentation.packages.sprvoja)(recoveredValue13)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue14[0] = 0.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue15 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue16 = ((com.spire.presentation.packages.sprvoja)(recoveredValue15)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue16[0] = 0.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue17 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue18 = ((com.spire.presentation.packages.sprvoja)(recoveredValue17)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue18[1] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue19 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue20 = ((com.spire.presentation.packages.sprvoja)(recoveredValue19)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue20[1] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue21 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue22 = ((com.spire.presentation.packages.sprvoja)(recoveredValue21)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue22[2] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue23 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue24 = ((com.spire.presentation.packages.sprvoja)(recoveredValue23)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue24[2] = 0.0F;
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue25 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue26 = ((com.spire.presentation.packages.sprvoja)(recoveredValue25)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue26[0] = 0.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue27 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue28 = ((com.spire.presentation.packages.sprvoja)(recoveredValue27)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue28[0] = 0.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue29 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue30 = ((com.spire.presentation.packages.sprvoja)(recoveredValue29)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue30[1] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue31 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue32 = ((com.spire.presentation.packages.sprvoja)(recoveredValue31)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue32[1] = arg1;
                     return ((1 & 1) != 0);
                  }
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue33 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue34 = ((com.spire.presentation.packages.sprvoja)(recoveredValue33)).spr_u2556__u233C__uFEFF__u2014_();
                  recoveredValue34[0] = arg0;
                  com.spire.presentation.packages.sprvoja recoveredValue35 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue36 = ((com.spire.presentation.packages.sprvoja)(recoveredValue35)).spr_u2513__u233E__uFEFF__u2014_();
                  recoveredValue36[0] = arg1;
                  com.spire.presentation.packages.sprvoja recoveredValue37 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue38 = ((com.spire.presentation.packages.sprvoja)(recoveredValue37)).spr_u2556__u233C__uFEFF__u2014_();
                  recoveredValue38[1] = 1.0F;
                  com.spire.presentation.packages.sprvoja recoveredValue39 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue40 = ((com.spire.presentation.packages.sprvoja)(recoveredValue39)).spr_u2513__u233E__uFEFF__u2014_();
                  recoveredValue40[1] = 0.0F;
                  return ((1 & 1) != 0);
               }
            } else {
               com.spire.presentation.packages.sprdlja recoveredValue41 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
               ((com.spire.presentation.packages.sprdlja)(recoveredValue41)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
               com.spire.presentation.packages.sprdlja recoveredValue42 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
               ((com.spire.presentation.packages.sprdlja)(recoveredValue42)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
               int recoveredValue43 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
               if (recoveredValue43 != 0) {
                  int recoveredValue44 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                  if (recoveredValue44 != 0) {
                     com.spire.presentation.packages.sprvoja recoveredValue45 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue46 = ((com.spire.presentation.packages.sprvoja)(recoveredValue45)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue46[0] = 0.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue47 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue48 = ((com.spire.presentation.packages.sprvoja)(recoveredValue47)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue48[0] = 0.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue49 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue50 = ((com.spire.presentation.packages.sprvoja)(recoveredValue49)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue50[1] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue51 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue52 = ((com.spire.presentation.packages.sprvoja)(recoveredValue51)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue52[1] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue53 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue54 = ((com.spire.presentation.packages.sprvoja)(recoveredValue53)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue54[2] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue55 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue56 = ((com.spire.presentation.packages.sprvoja)(recoveredValue55)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue56[2] = 0.0F;
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue57 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue58 = ((com.spire.presentation.packages.sprvoja)(recoveredValue57)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue58[0] = 0.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue59 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue60 = ((com.spire.presentation.packages.sprvoja)(recoveredValue59)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue60[0] = 0.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue61 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue62 = ((com.spire.presentation.packages.sprvoja)(recoveredValue61)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue62[1] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue63 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue64 = ((com.spire.presentation.packages.sprvoja)(recoveredValue63)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue64[1] = arg1;
                     return ((1 & 1) != 0);
                  }
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue65 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue66 = ((com.spire.presentation.packages.sprvoja)(recoveredValue65)).spr_u2556__u233C__uFEFF__u2014_();
                  recoveredValue66[0] = arg0;
                  com.spire.presentation.packages.sprvoja recoveredValue67 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue68 = ((com.spire.presentation.packages.sprvoja)(recoveredValue67)).spr_u2513__u233E__uFEFF__u2014_();
                  recoveredValue68[0] = arg1;
                  com.spire.presentation.packages.sprvoja recoveredValue69 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue70 = ((com.spire.presentation.packages.sprvoja)(recoveredValue69)).spr_u2556__u233C__uFEFF__u2014_();
                  recoveredValue70[1] = 1.0F;
                  com.spire.presentation.packages.sprvoja recoveredValue71 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue72 = ((com.spire.presentation.packages.sprvoja)(recoveredValue71)).spr_u2513__u233E__uFEFF__u2014_();
                  recoveredValue72[1] = 0.0F;
                  return ((1 & 1) != 0);
               }
            }
         } else {
            float[] recoveredValue73 = new float[recoveredValue4];
            float[] recoveredValue74 = recoveredValue73;
            if (!(recoveredValue73 != null)) {
               com.spire.presentation.packages.sprxlia recoveredValue76 = new com.spire.presentation.packages.sprxlia();
               throw recoveredValue76;
            }
            float[] recoveredValue77 = new float[recoveredValue4];
            float[] recoveredValue78 = recoveredValue77;
            if (!(recoveredValue77 != null)) {
               com.spire.presentation.packages.sprxlia recoveredValue80 = new com.spire.presentation.packages.sprxlia();
               throw recoveredValue80;
            }
            com.spire.presentation.packages.sprvoja recoveredValue81 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            float[] recoveredValue82 = ((com.spire.presentation.packages.sprvoja)(recoveredValue81)).spr_u2556__u233C__uFEFF__u2014_();
            int recoveredValue83 = recoveredValue82.length;
            if (recoveredValue83 == 0) {
               com.spire.presentation.packages.sprvoja recoveredValue84 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               ((com.spire.presentation.packages.sprvoja)(recoveredValue84)).spr_u224B__u233E__uFEFF__u2014_((float[])(recoveredValue74));
               com.spire.presentation.packages.sprvoja recoveredValue85 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               ((com.spire.presentation.packages.sprvoja)(recoveredValue85)).spr_u257B__u233C__uFEFF__u2014_((float[])(recoveredValue78));
               com.spire.presentation.packages.sprdlja recoveredValue86 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqja[] recoveredValue87 = ((com.spire.presentation.packages.sprdlja)(recoveredValue86)).spr_u2020__u250D_();
               int recoveredValue88 = recoveredValue87.length;
               if (recoveredValue88 == 0) {
                  int recoveredValue89 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                  if (recoveredValue89 != 0) {
                     int recoveredValue90 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                     if (recoveredValue90 != 0) {
                        com.spire.presentation.packages.sprvoja recoveredValue91 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue92 = ((com.spire.presentation.packages.sprvoja)(recoveredValue91)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue92[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue93 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue94 = ((com.spire.presentation.packages.sprvoja)(recoveredValue93)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue94[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue95 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue96 = ((com.spire.presentation.packages.sprvoja)(recoveredValue95)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue96[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue97 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue98 = ((com.spire.presentation.packages.sprvoja)(recoveredValue97)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue98[1] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue99 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue100 = ((com.spire.presentation.packages.sprvoja)(recoveredValue99)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue100[2] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue101 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue102 = ((com.spire.presentation.packages.sprvoja)(recoveredValue101)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue102[2] = 0.0F;
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue103 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue104 = ((com.spire.presentation.packages.sprvoja)(recoveredValue103)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue104[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue105 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue106 = ((com.spire.presentation.packages.sprvoja)(recoveredValue105)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue106[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue107 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue108 = ((com.spire.presentation.packages.sprvoja)(recoveredValue107)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue108[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue109 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue110 = ((com.spire.presentation.packages.sprvoja)(recoveredValue109)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue110[1] = arg1;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue111 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue112 = ((com.spire.presentation.packages.sprvoja)(recoveredValue111)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue112[0] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue113 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue114 = ((com.spire.presentation.packages.sprvoja)(recoveredValue113)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue114[0] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue115 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue116 = ((com.spire.presentation.packages.sprvoja)(recoveredValue115)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue116[1] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue117 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue118 = ((com.spire.presentation.packages.sprvoja)(recoveredValue117)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue118[1] = 0.0F;
                     return ((1 & 1) != 0);
                  }
               } else {
                  com.spire.presentation.packages.sprdlja recoveredValue119 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprdlja)(recoveredValue119)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
                  com.spire.presentation.packages.sprdlja recoveredValue120 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprdlja)(recoveredValue120)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
                  int recoveredValue121 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                  if (recoveredValue121 != 0) {
                     int recoveredValue122 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                     if (recoveredValue122 != 0) {
                        com.spire.presentation.packages.sprvoja recoveredValue123 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue124 = ((com.spire.presentation.packages.sprvoja)(recoveredValue123)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue124[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue125 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue126 = ((com.spire.presentation.packages.sprvoja)(recoveredValue125)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue126[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue127 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue128 = ((com.spire.presentation.packages.sprvoja)(recoveredValue127)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue128[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue129 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue130 = ((com.spire.presentation.packages.sprvoja)(recoveredValue129)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue130[1] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue131 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue132 = ((com.spire.presentation.packages.sprvoja)(recoveredValue131)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue132[2] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue133 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue134 = ((com.spire.presentation.packages.sprvoja)(recoveredValue133)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue134[2] = 0.0F;
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue135 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue136 = ((com.spire.presentation.packages.sprvoja)(recoveredValue135)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue136[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue137 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue138 = ((com.spire.presentation.packages.sprvoja)(recoveredValue137)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue138[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue139 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue140 = ((com.spire.presentation.packages.sprvoja)(recoveredValue139)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue140[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue141 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue142 = ((com.spire.presentation.packages.sprvoja)(recoveredValue141)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue142[1] = arg1;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue143 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue144 = ((com.spire.presentation.packages.sprvoja)(recoveredValue143)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue144[0] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue145 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue146 = ((com.spire.presentation.packages.sprvoja)(recoveredValue145)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue146[0] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue147 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue148 = ((com.spire.presentation.packages.sprvoja)(recoveredValue147)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue148[1] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue149 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue150 = ((com.spire.presentation.packages.sprvoja)(recoveredValue149)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue150[1] = 0.0F;
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               com.spire.presentation.packages.sprvoja recoveredValue151 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               ((com.spire.presentation.packages.sprvoja)(recoveredValue151)).spr_u224B__u233E__uFEFF__u2014_((float[])(null));
               com.spire.presentation.packages.sprvoja recoveredValue152 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               ((com.spire.presentation.packages.sprvoja)(recoveredValue152)).spr_u257B__u233C__uFEFF__u2014_((float[])(null));
               com.spire.presentation.packages.sprvoja recoveredValue153 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               ((com.spire.presentation.packages.sprvoja)(recoveredValue153)).spr_u224B__u233E__uFEFF__u2014_((float[])(recoveredValue74));
               com.spire.presentation.packages.sprvoja recoveredValue154 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               ((com.spire.presentation.packages.sprvoja)(recoveredValue154)).spr_u257B__u233C__uFEFF__u2014_((float[])(recoveredValue78));
               com.spire.presentation.packages.sprdlja recoveredValue155 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqja[] recoveredValue156 = ((com.spire.presentation.packages.sprdlja)(recoveredValue155)).spr_u2020__u250D_();
               int recoveredValue157 = recoveredValue156.length;
               if (recoveredValue157 == 0) {
                  int recoveredValue158 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                  if (recoveredValue158 != 0) {
                     int recoveredValue159 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                     if (recoveredValue159 != 0) {
                        com.spire.presentation.packages.sprvoja recoveredValue160 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue161 = ((com.spire.presentation.packages.sprvoja)(recoveredValue160)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue161[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue162 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue163 = ((com.spire.presentation.packages.sprvoja)(recoveredValue162)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue163[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue164 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue165 = ((com.spire.presentation.packages.sprvoja)(recoveredValue164)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue165[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue166 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue167 = ((com.spire.presentation.packages.sprvoja)(recoveredValue166)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue167[1] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue168 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue169 = ((com.spire.presentation.packages.sprvoja)(recoveredValue168)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue169[2] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue170 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue171 = ((com.spire.presentation.packages.sprvoja)(recoveredValue170)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue171[2] = 0.0F;
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue172 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue173 = ((com.spire.presentation.packages.sprvoja)(recoveredValue172)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue173[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue174 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue175 = ((com.spire.presentation.packages.sprvoja)(recoveredValue174)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue175[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue176 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue177 = ((com.spire.presentation.packages.sprvoja)(recoveredValue176)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue177[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue178 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue179 = ((com.spire.presentation.packages.sprvoja)(recoveredValue178)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue179[1] = arg1;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue180 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue181 = ((com.spire.presentation.packages.sprvoja)(recoveredValue180)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue181[0] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue182 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue183 = ((com.spire.presentation.packages.sprvoja)(recoveredValue182)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue183[0] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue184 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue185 = ((com.spire.presentation.packages.sprvoja)(recoveredValue184)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue185[1] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue186 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue187 = ((com.spire.presentation.packages.sprvoja)(recoveredValue186)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue187[1] = 0.0F;
                     return ((1 & 1) != 0);
                  }
               } else {
                  com.spire.presentation.packages.sprdlja recoveredValue188 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprdlja)(recoveredValue188)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
                  com.spire.presentation.packages.sprdlja recoveredValue189 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprdlja)(recoveredValue189)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
                  int recoveredValue190 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                  if (recoveredValue190 != 0) {
                     int recoveredValue191 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                     if (recoveredValue191 != 0) {
                        com.spire.presentation.packages.sprvoja recoveredValue192 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue193 = ((com.spire.presentation.packages.sprvoja)(recoveredValue192)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue193[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue194 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue195 = ((com.spire.presentation.packages.sprvoja)(recoveredValue194)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue195[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue196 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue197 = ((com.spire.presentation.packages.sprvoja)(recoveredValue196)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue197[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue198 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue199 = ((com.spire.presentation.packages.sprvoja)(recoveredValue198)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue199[1] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue200 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue201 = ((com.spire.presentation.packages.sprvoja)(recoveredValue200)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue201[2] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue202 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue203 = ((com.spire.presentation.packages.sprvoja)(recoveredValue202)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue203[2] = 0.0F;
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue204 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue205 = ((com.spire.presentation.packages.sprvoja)(recoveredValue204)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue205[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue206 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue207 = ((com.spire.presentation.packages.sprvoja)(recoveredValue206)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue207[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue208 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue209 = ((com.spire.presentation.packages.sprvoja)(recoveredValue208)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue209[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue210 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue211 = ((com.spire.presentation.packages.sprvoja)(recoveredValue210)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue211[1] = arg1;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue212 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue213 = ((com.spire.presentation.packages.sprvoja)(recoveredValue212)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue213[0] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue214 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue215 = ((com.spire.presentation.packages.sprvoja)(recoveredValue214)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue215[0] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue216 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue217 = ((com.spire.presentation.packages.sprvoja)(recoveredValue216)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue217[1] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue218 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue219 = ((com.spire.presentation.packages.sprvoja)(recoveredValue218)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue219[1] = 0.0F;
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      } else {
         int recoveredValue220 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
         if (recoveredValue220 != 0) {
            com.spire.presentation.packages.sprvoja recoveredValue221 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            float[] recoveredValue222 = ((com.spire.presentation.packages.sprvoja)(recoveredValue221)).spr_u2556__u233C__uFEFF__u2014_();
            int recoveredValue223 = recoveredValue222.length;
            if (recoveredValue223 == recoveredValue2) {
               com.spire.presentation.packages.sprdlja recoveredValue224 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqja[] recoveredValue225 = ((com.spire.presentation.packages.sprdlja)(recoveredValue224)).spr_u2020__u250D_();
               int recoveredValue226 = recoveredValue225.length;
               if (recoveredValue226 == 0) {
                  int recoveredValue227 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                  if (recoveredValue227 != 0) {
                     int recoveredValue228 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                     if (recoveredValue228 != 0) {
                        com.spire.presentation.packages.sprvoja recoveredValue229 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue230 = ((com.spire.presentation.packages.sprvoja)(recoveredValue229)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue230[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue231 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue232 = ((com.spire.presentation.packages.sprvoja)(recoveredValue231)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue232[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue233 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue234 = ((com.spire.presentation.packages.sprvoja)(recoveredValue233)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue234[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue235 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue236 = ((com.spire.presentation.packages.sprvoja)(recoveredValue235)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue236[1] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue237 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue238 = ((com.spire.presentation.packages.sprvoja)(recoveredValue237)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue238[2] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue239 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue240 = ((com.spire.presentation.packages.sprvoja)(recoveredValue239)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue240[2] = 0.0F;
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue241 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue242 = ((com.spire.presentation.packages.sprvoja)(recoveredValue241)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue242[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue243 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue244 = ((com.spire.presentation.packages.sprvoja)(recoveredValue243)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue244[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue245 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue246 = ((com.spire.presentation.packages.sprvoja)(recoveredValue245)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue246[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue247 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue248 = ((com.spire.presentation.packages.sprvoja)(recoveredValue247)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue248[1] = arg1;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue249 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue250 = ((com.spire.presentation.packages.sprvoja)(recoveredValue249)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue250[0] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue251 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue252 = ((com.spire.presentation.packages.sprvoja)(recoveredValue251)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue252[0] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue253 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue254 = ((com.spire.presentation.packages.sprvoja)(recoveredValue253)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue254[1] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue255 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue256 = ((com.spire.presentation.packages.sprvoja)(recoveredValue255)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue256[1] = 0.0F;
                     return ((1 & 1) != 0);
                  }
               } else {
                  com.spire.presentation.packages.sprdlja recoveredValue257 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprdlja)(recoveredValue257)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
                  com.spire.presentation.packages.sprdlja recoveredValue258 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprdlja)(recoveredValue258)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
                  int recoveredValue259 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                  if (recoveredValue259 != 0) {
                     int recoveredValue260 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                     if (recoveredValue260 != 0) {
                        com.spire.presentation.packages.sprvoja recoveredValue261 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue262 = ((com.spire.presentation.packages.sprvoja)(recoveredValue261)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue262[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue263 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue264 = ((com.spire.presentation.packages.sprvoja)(recoveredValue263)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue264[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue265 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue266 = ((com.spire.presentation.packages.sprvoja)(recoveredValue265)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue266[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue267 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue268 = ((com.spire.presentation.packages.sprvoja)(recoveredValue267)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue268[1] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue269 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue270 = ((com.spire.presentation.packages.sprvoja)(recoveredValue269)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue270[2] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue271 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue272 = ((com.spire.presentation.packages.sprvoja)(recoveredValue271)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue272[2] = 0.0F;
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue273 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue274 = ((com.spire.presentation.packages.sprvoja)(recoveredValue273)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue274[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue275 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue276 = ((com.spire.presentation.packages.sprvoja)(recoveredValue275)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue276[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue277 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue278 = ((com.spire.presentation.packages.sprvoja)(recoveredValue277)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue278[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue279 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue280 = ((com.spire.presentation.packages.sprvoja)(recoveredValue279)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue280[1] = arg1;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue281 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue282 = ((com.spire.presentation.packages.sprvoja)(recoveredValue281)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue282[0] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue283 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue284 = ((com.spire.presentation.packages.sprvoja)(recoveredValue283)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue284[0] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue285 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue286 = ((com.spire.presentation.packages.sprvoja)(recoveredValue285)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue286[1] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue287 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue288 = ((com.spire.presentation.packages.sprvoja)(recoveredValue287)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue288[1] = 0.0F;
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               float[] recoveredValue289 = new float[recoveredValue2];
               float[] recoveredValue290 = recoveredValue289;
               if (!(recoveredValue289 != null)) {
                  com.spire.presentation.packages.sprxlia recoveredValue292 = new com.spire.presentation.packages.sprxlia();
                  throw recoveredValue292;
               }
               float[] recoveredValue293 = new float[recoveredValue2];
               float[] recoveredValue294 = recoveredValue293;
               if (!(recoveredValue293 != null)) {
                  com.spire.presentation.packages.sprxlia recoveredValue296 = new com.spire.presentation.packages.sprxlia();
                  throw recoveredValue296;
               }
               com.spire.presentation.packages.sprvoja recoveredValue297 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue298 = ((com.spire.presentation.packages.sprvoja)(recoveredValue297)).spr_u2556__u233C__uFEFF__u2014_();
               int recoveredValue299 = recoveredValue298.length;
               if (recoveredValue299 == 0) {
                  com.spire.presentation.packages.sprvoja recoveredValue300 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue300)).spr_u224B__u233E__uFEFF__u2014_((float[])(recoveredValue290));
                  com.spire.presentation.packages.sprvoja recoveredValue301 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue301)).spr_u257B__u233C__uFEFF__u2014_((float[])(recoveredValue294));
                  com.spire.presentation.packages.sprdlja recoveredValue302 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue303 = ((com.spire.presentation.packages.sprdlja)(recoveredValue302)).spr_u2020__u250D_();
                  int recoveredValue304 = recoveredValue303.length;
                  if (recoveredValue304 == 0) {
                     int recoveredValue305 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                     if (recoveredValue305 != 0) {
                        int recoveredValue306 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                        if (recoveredValue306 != 0) {
                           com.spire.presentation.packages.sprvoja recoveredValue307 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue308 = ((com.spire.presentation.packages.sprvoja)(recoveredValue307)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue308[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue309 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue310 = ((com.spire.presentation.packages.sprvoja)(recoveredValue309)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue310[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue311 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue312 = ((com.spire.presentation.packages.sprvoja)(recoveredValue311)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue312[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue313 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue314 = ((com.spire.presentation.packages.sprvoja)(recoveredValue313)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue314[1] = arg1;
                           com.spire.presentation.packages.sprvoja recoveredValue315 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue316 = ((com.spire.presentation.packages.sprvoja)(recoveredValue315)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue316[2] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue317 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue318 = ((com.spire.presentation.packages.sprvoja)(recoveredValue317)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue318[2] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue319 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue320 = ((com.spire.presentation.packages.sprvoja)(recoveredValue319)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue320[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue321 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue322 = ((com.spire.presentation.packages.sprvoja)(recoveredValue321)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue322[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue323 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue324 = ((com.spire.presentation.packages.sprvoja)(recoveredValue323)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue324[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue325 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue326 = ((com.spire.presentation.packages.sprvoja)(recoveredValue325)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue326[1] = arg1;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue327 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue328 = ((com.spire.presentation.packages.sprvoja)(recoveredValue327)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue328[0] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue329 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue330 = ((com.spire.presentation.packages.sprvoja)(recoveredValue329)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue330[0] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue331 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue332 = ((com.spire.presentation.packages.sprvoja)(recoveredValue331)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue332[1] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue333 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue334 = ((com.spire.presentation.packages.sprvoja)(recoveredValue333)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue334[1] = 0.0F;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprdlja recoveredValue335 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdlja)(recoveredValue335)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
                     com.spire.presentation.packages.sprdlja recoveredValue336 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdlja)(recoveredValue336)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
                     int recoveredValue337 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                     if (recoveredValue337 != 0) {
                        int recoveredValue338 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                        if (recoveredValue338 != 0) {
                           com.spire.presentation.packages.sprvoja recoveredValue339 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue340 = ((com.spire.presentation.packages.sprvoja)(recoveredValue339)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue340[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue341 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue342 = ((com.spire.presentation.packages.sprvoja)(recoveredValue341)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue342[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue343 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue344 = ((com.spire.presentation.packages.sprvoja)(recoveredValue343)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue344[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue345 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue346 = ((com.spire.presentation.packages.sprvoja)(recoveredValue345)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue346[1] = arg1;
                           com.spire.presentation.packages.sprvoja recoveredValue347 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue348 = ((com.spire.presentation.packages.sprvoja)(recoveredValue347)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue348[2] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue349 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue350 = ((com.spire.presentation.packages.sprvoja)(recoveredValue349)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue350[2] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue351 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue352 = ((com.spire.presentation.packages.sprvoja)(recoveredValue351)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue352[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue353 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue354 = ((com.spire.presentation.packages.sprvoja)(recoveredValue353)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue354[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue355 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue356 = ((com.spire.presentation.packages.sprvoja)(recoveredValue355)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue356[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue357 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue358 = ((com.spire.presentation.packages.sprvoja)(recoveredValue357)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue358[1] = arg1;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue359 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue360 = ((com.spire.presentation.packages.sprvoja)(recoveredValue359)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue360[0] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue361 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue362 = ((com.spire.presentation.packages.sprvoja)(recoveredValue361)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue362[0] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue363 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue364 = ((com.spire.presentation.packages.sprvoja)(recoveredValue363)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue364[1] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue365 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue366 = ((com.spire.presentation.packages.sprvoja)(recoveredValue365)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue366[1] = 0.0F;
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue367 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue367)).spr_u224B__u233E__uFEFF__u2014_((float[])(null));
                  com.spire.presentation.packages.sprvoja recoveredValue368 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue368)).spr_u257B__u233C__uFEFF__u2014_((float[])(null));
                  com.spire.presentation.packages.sprvoja recoveredValue369 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue369)).spr_u224B__u233E__uFEFF__u2014_((float[])(recoveredValue290));
                  com.spire.presentation.packages.sprvoja recoveredValue370 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue370)).spr_u257B__u233C__uFEFF__u2014_((float[])(recoveredValue294));
                  com.spire.presentation.packages.sprdlja recoveredValue371 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue372 = ((com.spire.presentation.packages.sprdlja)(recoveredValue371)).spr_u2020__u250D_();
                  int recoveredValue373 = recoveredValue372.length;
                  if (recoveredValue373 == 0) {
                     int recoveredValue374 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                     if (recoveredValue374 != 0) {
                        int recoveredValue375 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                        if (recoveredValue375 != 0) {
                           com.spire.presentation.packages.sprvoja recoveredValue376 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue377 = ((com.spire.presentation.packages.sprvoja)(recoveredValue376)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue377[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue378 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue379 = ((com.spire.presentation.packages.sprvoja)(recoveredValue378)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue379[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue380 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue381 = ((com.spire.presentation.packages.sprvoja)(recoveredValue380)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue381[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue382 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue383 = ((com.spire.presentation.packages.sprvoja)(recoveredValue382)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue383[1] = arg1;
                           com.spire.presentation.packages.sprvoja recoveredValue384 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue385 = ((com.spire.presentation.packages.sprvoja)(recoveredValue384)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue385[2] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue386 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue387 = ((com.spire.presentation.packages.sprvoja)(recoveredValue386)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue387[2] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue388 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue389 = ((com.spire.presentation.packages.sprvoja)(recoveredValue388)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue389[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue390 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue391 = ((com.spire.presentation.packages.sprvoja)(recoveredValue390)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue391[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue392 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue393 = ((com.spire.presentation.packages.sprvoja)(recoveredValue392)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue393[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue394 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue395 = ((com.spire.presentation.packages.sprvoja)(recoveredValue394)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue395[1] = arg1;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue396 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue397 = ((com.spire.presentation.packages.sprvoja)(recoveredValue396)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue397[0] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue398 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue399 = ((com.spire.presentation.packages.sprvoja)(recoveredValue398)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue399[0] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue400 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue401 = ((com.spire.presentation.packages.sprvoja)(recoveredValue400)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue401[1] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue402 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue403 = ((com.spire.presentation.packages.sprvoja)(recoveredValue402)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue403[1] = 0.0F;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprdlja recoveredValue404 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdlja)(recoveredValue404)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
                     com.spire.presentation.packages.sprdlja recoveredValue405 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdlja)(recoveredValue405)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
                     int recoveredValue406 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                     if (recoveredValue406 != 0) {
                        int recoveredValue407 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                        if (recoveredValue407 != 0) {
                           com.spire.presentation.packages.sprvoja recoveredValue408 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue409 = ((com.spire.presentation.packages.sprvoja)(recoveredValue408)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue409[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue410 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue411 = ((com.spire.presentation.packages.sprvoja)(recoveredValue410)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue411[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue412 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue413 = ((com.spire.presentation.packages.sprvoja)(recoveredValue412)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue413[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue414 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue415 = ((com.spire.presentation.packages.sprvoja)(recoveredValue414)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue415[1] = arg1;
                           com.spire.presentation.packages.sprvoja recoveredValue416 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue417 = ((com.spire.presentation.packages.sprvoja)(recoveredValue416)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue417[2] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue418 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue419 = ((com.spire.presentation.packages.sprvoja)(recoveredValue418)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue419[2] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue420 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue421 = ((com.spire.presentation.packages.sprvoja)(recoveredValue420)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue421[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue422 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue423 = ((com.spire.presentation.packages.sprvoja)(recoveredValue422)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue423[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue424 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue425 = ((com.spire.presentation.packages.sprvoja)(recoveredValue424)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue425[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue426 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue427 = ((com.spire.presentation.packages.sprvoja)(recoveredValue426)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue427[1] = arg1;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue428 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue429 = ((com.spire.presentation.packages.sprvoja)(recoveredValue428)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue429[0] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue430 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue431 = ((com.spire.presentation.packages.sprvoja)(recoveredValue430)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue431[0] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue432 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue433 = ((com.spire.presentation.packages.sprvoja)(recoveredValue432)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue433[1] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue434 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue435 = ((com.spire.presentation.packages.sprvoja)(recoveredValue434)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue435[1] = 0.0F;
                        return ((1 & 1) != 0);
                     }
                  }
               }
            }
         } else {
            int recoveredValue436 = 2;
            com.spire.presentation.packages.sprvoja recoveredValue437 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            float[] recoveredValue438 = ((com.spire.presentation.packages.sprvoja)(recoveredValue437)).spr_u2556__u233C__uFEFF__u2014_();
            int recoveredValue439 = recoveredValue438.length;
            if (recoveredValue439 == recoveredValue436) {
               com.spire.presentation.packages.sprdlja recoveredValue440 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
               com.spire.presentation.packages.sprmqja[] recoveredValue441 = ((com.spire.presentation.packages.sprdlja)(recoveredValue440)).spr_u2020__u250D_();
               int recoveredValue442 = recoveredValue441.length;
               if (recoveredValue442 == 0) {
                  int recoveredValue443 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                  if (recoveredValue443 != 0) {
                     int recoveredValue444 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                     if (recoveredValue444 != 0) {
                        com.spire.presentation.packages.sprvoja recoveredValue445 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue446 = ((com.spire.presentation.packages.sprvoja)(recoveredValue445)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue446[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue447 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue448 = ((com.spire.presentation.packages.sprvoja)(recoveredValue447)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue448[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue449 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue450 = ((com.spire.presentation.packages.sprvoja)(recoveredValue449)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue450[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue451 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue452 = ((com.spire.presentation.packages.sprvoja)(recoveredValue451)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue452[1] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue453 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue454 = ((com.spire.presentation.packages.sprvoja)(recoveredValue453)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue454[2] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue455 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue456 = ((com.spire.presentation.packages.sprvoja)(recoveredValue455)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue456[2] = 0.0F;
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue457 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue458 = ((com.spire.presentation.packages.sprvoja)(recoveredValue457)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue458[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue459 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue460 = ((com.spire.presentation.packages.sprvoja)(recoveredValue459)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue460[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue461 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue462 = ((com.spire.presentation.packages.sprvoja)(recoveredValue461)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue462[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue463 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue464 = ((com.spire.presentation.packages.sprvoja)(recoveredValue463)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue464[1] = arg1;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue465 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue466 = ((com.spire.presentation.packages.sprvoja)(recoveredValue465)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue466[0] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue467 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue468 = ((com.spire.presentation.packages.sprvoja)(recoveredValue467)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue468[0] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue469 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue470 = ((com.spire.presentation.packages.sprvoja)(recoveredValue469)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue470[1] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue471 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue472 = ((com.spire.presentation.packages.sprvoja)(recoveredValue471)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue472[1] = 0.0F;
                     return ((1 & 1) != 0);
                  }
               } else {
                  com.spire.presentation.packages.sprdlja recoveredValue473 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprdlja)(recoveredValue473)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
                  com.spire.presentation.packages.sprdlja recoveredValue474 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  ((com.spire.presentation.packages.sprdlja)(recoveredValue474)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
                  int recoveredValue475 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                  if (recoveredValue475 != 0) {
                     int recoveredValue476 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                     if (recoveredValue476 != 0) {
                        com.spire.presentation.packages.sprvoja recoveredValue477 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue478 = ((com.spire.presentation.packages.sprvoja)(recoveredValue477)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue478[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue479 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue480 = ((com.spire.presentation.packages.sprvoja)(recoveredValue479)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue480[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue481 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue482 = ((com.spire.presentation.packages.sprvoja)(recoveredValue481)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue482[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue483 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue484 = ((com.spire.presentation.packages.sprvoja)(recoveredValue483)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue484[1] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue485 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue486 = ((com.spire.presentation.packages.sprvoja)(recoveredValue485)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue486[2] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue487 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue488 = ((com.spire.presentation.packages.sprvoja)(recoveredValue487)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue488[2] = 0.0F;
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue489 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue490 = ((com.spire.presentation.packages.sprvoja)(recoveredValue489)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue490[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue491 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue492 = ((com.spire.presentation.packages.sprvoja)(recoveredValue491)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue492[0] = 0.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue493 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue494 = ((com.spire.presentation.packages.sprvoja)(recoveredValue493)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue494[1] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue495 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue496 = ((com.spire.presentation.packages.sprvoja)(recoveredValue495)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue496[1] = arg1;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue497 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue498 = ((com.spire.presentation.packages.sprvoja)(recoveredValue497)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue498[0] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue499 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue500 = ((com.spire.presentation.packages.sprvoja)(recoveredValue499)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue500[0] = arg1;
                     com.spire.presentation.packages.sprvoja recoveredValue501 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue502 = ((com.spire.presentation.packages.sprvoja)(recoveredValue501)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue502[1] = 1.0F;
                     com.spire.presentation.packages.sprvoja recoveredValue503 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue504 = ((com.spire.presentation.packages.sprvoja)(recoveredValue503)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue504[1] = 0.0F;
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               float[] recoveredValue505 = new float[recoveredValue436];
               float[] recoveredValue506 = recoveredValue505;
               if (!(recoveredValue505 != null)) {
                  com.spire.presentation.packages.sprxlia recoveredValue508 = new com.spire.presentation.packages.sprxlia();
                  throw recoveredValue508;
               }
               float[] recoveredValue509 = new float[recoveredValue436];
               float[] recoveredValue510 = recoveredValue509;
               if (!(recoveredValue509 != null)) {
                  com.spire.presentation.packages.sprxlia recoveredValue512 = new com.spire.presentation.packages.sprxlia();
                  throw recoveredValue512;
               }
               com.spire.presentation.packages.sprvoja recoveredValue513 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue514 = ((com.spire.presentation.packages.sprvoja)(recoveredValue513)).spr_u2556__u233C__uFEFF__u2014_();
               int recoveredValue515 = recoveredValue514.length;
               if (recoveredValue515 == 0) {
                  com.spire.presentation.packages.sprvoja recoveredValue516 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue516)).spr_u224B__u233E__uFEFF__u2014_((float[])(recoveredValue506));
                  com.spire.presentation.packages.sprvoja recoveredValue517 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue517)).spr_u257B__u233C__uFEFF__u2014_((float[])(recoveredValue510));
                  com.spire.presentation.packages.sprdlja recoveredValue518 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue519 = ((com.spire.presentation.packages.sprdlja)(recoveredValue518)).spr_u2020__u250D_();
                  int recoveredValue520 = recoveredValue519.length;
                  if (recoveredValue520 == 0) {
                     int recoveredValue521 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                     if (recoveredValue521 != 0) {
                        int recoveredValue522 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                        if (recoveredValue522 != 0) {
                           com.spire.presentation.packages.sprvoja recoveredValue523 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue524 = ((com.spire.presentation.packages.sprvoja)(recoveredValue523)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue524[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue525 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue526 = ((com.spire.presentation.packages.sprvoja)(recoveredValue525)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue526[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue527 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue528 = ((com.spire.presentation.packages.sprvoja)(recoveredValue527)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue528[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue529 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue530 = ((com.spire.presentation.packages.sprvoja)(recoveredValue529)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue530[1] = arg1;
                           com.spire.presentation.packages.sprvoja recoveredValue531 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue532 = ((com.spire.presentation.packages.sprvoja)(recoveredValue531)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue532[2] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue533 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue534 = ((com.spire.presentation.packages.sprvoja)(recoveredValue533)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue534[2] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue535 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue536 = ((com.spire.presentation.packages.sprvoja)(recoveredValue535)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue536[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue537 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue538 = ((com.spire.presentation.packages.sprvoja)(recoveredValue537)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue538[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue539 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue540 = ((com.spire.presentation.packages.sprvoja)(recoveredValue539)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue540[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue541 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue542 = ((com.spire.presentation.packages.sprvoja)(recoveredValue541)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue542[1] = arg1;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue543 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue544 = ((com.spire.presentation.packages.sprvoja)(recoveredValue543)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue544[0] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue545 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue546 = ((com.spire.presentation.packages.sprvoja)(recoveredValue545)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue546[0] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue547 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue548 = ((com.spire.presentation.packages.sprvoja)(recoveredValue547)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue548[1] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue549 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue550 = ((com.spire.presentation.packages.sprvoja)(recoveredValue549)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue550[1] = 0.0F;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprdlja recoveredValue551 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdlja)(recoveredValue551)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
                     com.spire.presentation.packages.sprdlja recoveredValue552 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdlja)(recoveredValue552)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
                     int recoveredValue553 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                     if (recoveredValue553 != 0) {
                        int recoveredValue554 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                        if (recoveredValue554 != 0) {
                           com.spire.presentation.packages.sprvoja recoveredValue555 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue556 = ((com.spire.presentation.packages.sprvoja)(recoveredValue555)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue556[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue557 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue558 = ((com.spire.presentation.packages.sprvoja)(recoveredValue557)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue558[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue559 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue560 = ((com.spire.presentation.packages.sprvoja)(recoveredValue559)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue560[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue561 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue562 = ((com.spire.presentation.packages.sprvoja)(recoveredValue561)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue562[1] = arg1;
                           com.spire.presentation.packages.sprvoja recoveredValue563 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue564 = ((com.spire.presentation.packages.sprvoja)(recoveredValue563)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue564[2] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue565 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue566 = ((com.spire.presentation.packages.sprvoja)(recoveredValue565)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue566[2] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue567 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue568 = ((com.spire.presentation.packages.sprvoja)(recoveredValue567)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue568[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue569 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue570 = ((com.spire.presentation.packages.sprvoja)(recoveredValue569)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue570[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue571 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue572 = ((com.spire.presentation.packages.sprvoja)(recoveredValue571)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue572[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue573 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue574 = ((com.spire.presentation.packages.sprvoja)(recoveredValue573)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue574[1] = arg1;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue575 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue576 = ((com.spire.presentation.packages.sprvoja)(recoveredValue575)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue576[0] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue577 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue578 = ((com.spire.presentation.packages.sprvoja)(recoveredValue577)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue578[0] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue579 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue580 = ((com.spire.presentation.packages.sprvoja)(recoveredValue579)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue580[1] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue581 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue582 = ((com.spire.presentation.packages.sprvoja)(recoveredValue581)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue582[1] = 0.0F;
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue583 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue583)).spr_u224B__u233E__uFEFF__u2014_((float[])(null));
                  com.spire.presentation.packages.sprvoja recoveredValue584 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue584)).spr_u257B__u233C__uFEFF__u2014_((float[])(null));
                  com.spire.presentation.packages.sprvoja recoveredValue585 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue585)).spr_u224B__u233E__uFEFF__u2014_((float[])(recoveredValue506));
                  com.spire.presentation.packages.sprvoja recoveredValue586 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  ((com.spire.presentation.packages.sprvoja)(recoveredValue586)).spr_u257B__u233C__uFEFF__u2014_((float[])(recoveredValue510));
                  com.spire.presentation.packages.sprdlja recoveredValue587 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                  com.spire.presentation.packages.sprmqja[] recoveredValue588 = ((com.spire.presentation.packages.sprdlja)(recoveredValue587)).spr_u2020__u250D_();
                  int recoveredValue589 = recoveredValue588.length;
                  if (recoveredValue589 == 0) {
                     int recoveredValue590 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                     if (recoveredValue590 != 0) {
                        int recoveredValue591 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                        if (recoveredValue591 != 0) {
                           com.spire.presentation.packages.sprvoja recoveredValue592 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue593 = ((com.spire.presentation.packages.sprvoja)(recoveredValue592)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue593[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue594 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue595 = ((com.spire.presentation.packages.sprvoja)(recoveredValue594)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue595[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue596 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue597 = ((com.spire.presentation.packages.sprvoja)(recoveredValue596)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue597[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue598 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue599 = ((com.spire.presentation.packages.sprvoja)(recoveredValue598)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue599[1] = arg1;
                           com.spire.presentation.packages.sprvoja recoveredValue600 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue601 = ((com.spire.presentation.packages.sprvoja)(recoveredValue600)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue601[2] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue602 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue603 = ((com.spire.presentation.packages.sprvoja)(recoveredValue602)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue603[2] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue604 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue605 = ((com.spire.presentation.packages.sprvoja)(recoveredValue604)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue605[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue606 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue607 = ((com.spire.presentation.packages.sprvoja)(recoveredValue606)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue607[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue608 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue609 = ((com.spire.presentation.packages.sprvoja)(recoveredValue608)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue609[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue610 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue611 = ((com.spire.presentation.packages.sprvoja)(recoveredValue610)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue611[1] = arg1;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue612 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue613 = ((com.spire.presentation.packages.sprvoja)(recoveredValue612)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue613[0] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue614 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue615 = ((com.spire.presentation.packages.sprvoja)(recoveredValue614)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue615[0] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue616 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue617 = ((com.spire.presentation.packages.sprvoja)(recoveredValue616)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue617[1] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue618 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue619 = ((com.spire.presentation.packages.sprvoja)(recoveredValue618)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue619[1] = 0.0F;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     com.spire.presentation.packages.sprdlja recoveredValue620 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdlja)(recoveredValue620)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
                     com.spire.presentation.packages.sprdlja recoveredValue621 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdlja)(recoveredValue621)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
                     int recoveredValue622 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
                     if (recoveredValue622 != 0) {
                        int recoveredValue623 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
                        if (recoveredValue623 != 0) {
                           com.spire.presentation.packages.sprvoja recoveredValue624 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue625 = ((com.spire.presentation.packages.sprvoja)(recoveredValue624)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue625[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue626 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue627 = ((com.spire.presentation.packages.sprvoja)(recoveredValue626)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue627[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue628 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue629 = ((com.spire.presentation.packages.sprvoja)(recoveredValue628)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue629[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue630 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue631 = ((com.spire.presentation.packages.sprvoja)(recoveredValue630)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue631[1] = arg1;
                           com.spire.presentation.packages.sprvoja recoveredValue632 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue633 = ((com.spire.presentation.packages.sprvoja)(recoveredValue632)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue633[2] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue634 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue635 = ((com.spire.presentation.packages.sprvoja)(recoveredValue634)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue635[2] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue636 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue637 = ((com.spire.presentation.packages.sprvoja)(recoveredValue636)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue637[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue638 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue639 = ((com.spire.presentation.packages.sprvoja)(recoveredValue638)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue639[0] = 0.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue640 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue641 = ((com.spire.presentation.packages.sprvoja)(recoveredValue640)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue641[1] = arg0;
                           com.spire.presentation.packages.sprvoja recoveredValue642 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue643 = ((com.spire.presentation.packages.sprvoja)(recoveredValue642)).spr_u2513__u233E__uFEFF__u2014_();
                           recoveredValue643[1] = arg1;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprvoja recoveredValue644 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue645 = ((com.spire.presentation.packages.sprvoja)(recoveredValue644)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue645[0] = arg0;
                        com.spire.presentation.packages.sprvoja recoveredValue646 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue647 = ((com.spire.presentation.packages.sprvoja)(recoveredValue646)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue647[0] = arg1;
                        com.spire.presentation.packages.sprvoja recoveredValue648 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue649 = ((com.spire.presentation.packages.sprvoja)(recoveredValue648)).spr_u2556__u233C__uFEFF__u2014_();
                        recoveredValue649[1] = 1.0F;
                        com.spire.presentation.packages.sprvoja recoveredValue650 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                        float[] recoveredValue651 = ((com.spire.presentation.packages.sprvoja)(recoveredValue650)).spr_u2513__u233E__uFEFF__u2014_();
                        recoveredValue651[1] = 0.0F;
                        return ((1 & 1) != 0);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean spr_u233C__u233B__uFEFF__u2014_(float arg0, float arg1) {
      ((com.spire.presentation.packages.sprwuja)(this)).spr_u2026_ = arg0;
      ((com.spire.presentation.packages.sprwuja)(this)).spr_u2020_ = arg1;
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      float recoveredValue2 = 0.0F;
      int recoveredValue3 = 511;
      float recoveredValue4 = 2.0F;
      int recoveredValue5 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
      int recoveredValue13;
      joinrecoveredValue6: {
if (recoveredValue5 == 0) {
         int recoveredValue7 = 256;
         recoveredValue13 = (int)(recoveredValue7);
         break joinrecoveredValue6;
      } else {
         int recoveredValue9 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
         if (recoveredValue9 != 0) {
            recoveredValue13 = (int)(recoveredValue3);
            break joinrecoveredValue6;
         } else {
            int recoveredValue11 = 256;
            recoveredValue13 = (int)(recoveredValue11);
            break joinrecoveredValue6;
         }
      }
      }
      com.spire.presentation.packages.sprvoja recoveredValue14 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
      float[] recoveredValue15 = ((com.spire.presentation.packages.sprvoja)(recoveredValue14)).spr_u2556__u233C__uFEFF__u2014_();
      int recoveredValue16 = recoveredValue15.length;
      if (recoveredValue16 == recoveredValue13) {
         com.spire.presentation.packages.sprdlja recoveredValue17 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
         com.spire.presentation.packages.sprmqja[] recoveredValue18 = ((com.spire.presentation.packages.sprdlja)(recoveredValue17)).spr_u2020__u250D_();
         int recoveredValue19 = recoveredValue18.length;
         joinrecoveredValue20: {
   if (recoveredValue19 == 0) {
            
            break joinrecoveredValue20;
         } else {
            com.spire.presentation.packages.sprdlja recoveredValue22 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprdlja)(recoveredValue22)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
            com.spire.presentation.packages.sprdlja recoveredValue23 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprdlja)(recoveredValue23)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
            ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
            
            break joinrecoveredValue20;
         }
         }
         int recoveredValue25 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
         if (recoveredValue25 != 0) {
            int recoveredValue26 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
            if (recoveredValue26 != 0) {
               float recoveredValue27 = (2.0F * recoveredValue4);
               float recoveredValue28 = (arg0 / recoveredValue27);
               float recoveredValue29 = recoveredValue28;
               float recoveredValue30 = (arg0 / 2.0F);
               float recoveredValue31 = recoveredValue30;
               float recoveredValue32 = (arg0 / 255.0F);
               float recoveredValue33 = recoveredValue32;
               com.spire.presentation.packages.sprvoja recoveredValue34 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue35 = ((com.spire.presentation.packages.sprvoja)(recoveredValue34)).spr_u2556__u233C__uFEFF__u2014_();
               recoveredValue35[0] = 0.0F;
               com.spire.presentation.packages.sprvoja recoveredValue36 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue37 = ((com.spire.presentation.packages.sprvoja)(recoveredValue36)).spr_u2513__u233E__uFEFF__u2014_();
               recoveredValue37[0] = 0.0F;
               float recoveredValue38 = this.spr_u2527__u233B__uFEFF__u2014_((float)(0.0F), (float)(recoveredValue29), (float)(recoveredValue31));
               float recoveredValue39 = (1.0F + recoveredValue38);
               float recoveredValue40 = (0.5F * recoveredValue39);
               float recoveredValue41 = recoveredValue40;
               float recoveredValue42 = this.spr_u2527__u233B__uFEFF__u2014_((float)(arg0), (float)(recoveredValue29), (float)(recoveredValue31));
               float recoveredValue43 = (1.0F + recoveredValue42);
               float recoveredValue44 = (0.5F * recoveredValue43);
               float recoveredValue45 = recoveredValue44;
               float recoveredValue46 = (recoveredValue44 - recoveredValue41);
               float recoveredValue47 = recoveredValue46;
               int recoveredValue48 = 1;
               float recoveredValue49 = recoveredValue33;
               float recoveredValue50 = (float)(recoveredValue49);
               int recoveredValue51 = (int)(recoveredValue48);
               int recoveredValue52 = (int)(recoveredValue48);
               looprecoveredValue53: while (true) {
                  if (recoveredValue52 >= 255) {
                     com.spire.presentation.packages.sprvoja recoveredValue54 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue55 = ((com.spire.presentation.packages.sprvoja)(recoveredValue54)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue55[recoveredValue51] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue56 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue57 = ((com.spire.presentation.packages.sprvoja)(recoveredValue56)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue57[recoveredValue51] = arg1;
                     float recoveredValue58 = (1.0F - arg0);
                     float recoveredValue59 = (2.0F * recoveredValue4);
                     float recoveredValue60 = (recoveredValue58 / recoveredValue59);
                     float recoveredValue61 = recoveredValue60;
                     float recoveredValue62 = (1.0F + arg0);
                     float recoveredValue63 = (recoveredValue62 / 2.0F);
                     float recoveredValue64 = recoveredValue63;
                     float recoveredValue65 = (1.0F - arg0);
                     float recoveredValue66 = (recoveredValue65 / 255.0F);
                     float recoveredValue67 = recoveredValue66;
                     float recoveredValue68 = this.spr_u2527__u233B__uFEFF__u2014_((float)(1.0F), (float)(recoveredValue61), (float)(recoveredValue64));
                     float recoveredValue69 = (1.0F - recoveredValue68);
                     float recoveredValue70 = (0.5F * recoveredValue69);
                     float recoveredValue71 = recoveredValue70;
                     float recoveredValue72 = this.spr_u2527__u233B__uFEFF__u2014_((float)(arg0), (float)(recoveredValue61), (float)(recoveredValue64));
                     float recoveredValue73 = (1.0F - recoveredValue72);
                     float recoveredValue74 = (0.5F * recoveredValue73);
                     float recoveredValue75 = recoveredValue74;
                     int recoveredValue76 = recoveredValue51 + (1);
                     float recoveredValue77 = (recoveredValue74 - recoveredValue71);
                     float recoveredValue78 = recoveredValue77;
                     float recoveredValue79 = (arg0 + recoveredValue67);
                     float recoveredValue80 = recoveredValue79;
                     float recoveredValue81 = (float)(recoveredValue80);
                     int recoveredValue82 = (int)(recoveredValue76);
                     int recoveredValue83 = (int)(recoveredValue76);
                     looprecoveredValue84: while (true) {
                        if (recoveredValue83 >= 510) {
                           com.spire.presentation.packages.sprvoja recoveredValue85 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue86 = ((com.spire.presentation.packages.sprvoja)(recoveredValue85)).spr_u2556__u233C__uFEFF__u2014_();
                           int recoveredValue87 = (recoveredValue13 - 1);
                           recoveredValue86[recoveredValue87] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue88 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue89 = ((com.spire.presentation.packages.sprvoja)(recoveredValue88)).spr_u2513__u233E__uFEFF__u2014_();
                           int recoveredValue90 = (recoveredValue13 - 1);
                           recoveredValue89[recoveredValue90] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue91 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue92 = ((com.spire.presentation.packages.sprvoja)(recoveredValue91)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue92[recoveredValue82] = recoveredValue81;
                           com.spire.presentation.packages.sprvoja recoveredValue93 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue94 = ((com.spire.presentation.packages.sprvoja)(recoveredValue93)).spr_u2513__u233E__uFEFF__u2014_();
                           float recoveredValue95 = (arg1 / recoveredValue78);
                           float recoveredValue96 = this.spr_u2527__u233B__uFEFF__u2014_((float)(recoveredValue81), (float)(recoveredValue61), (float)(recoveredValue64));
                           float recoveredValue97 = (1.0F - recoveredValue96);
                           float recoveredValue98 = (0.5F * recoveredValue97);
                           float recoveredValue99 = (recoveredValue98 - recoveredValue71);
                           float recoveredValue100 = (recoveredValue95 * recoveredValue99);
                           int recoveredValue101 = recoveredValue82 + (1);
                           recoveredValue94[recoveredValue82] = recoveredValue100;
                           float recoveredValue102 = (recoveredValue81 + recoveredValue67);
                           float recoveredValue103 = recoveredValue102;
                           float recoveredValue104 = (float)(recoveredValue103);
                           int recoveredValue105 = (int)(recoveredValue101);
                           int recoveredValue106 = (int)(recoveredValue101);
                           recoveredValue81 = recoveredValue104;
                           recoveredValue82 = recoveredValue105;
                           recoveredValue83 = recoveredValue106;
                           continue looprecoveredValue84;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue107 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue108 = ((com.spire.presentation.packages.sprvoja)(recoveredValue107)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue108[recoveredValue51] = recoveredValue50;
                     com.spire.presentation.packages.sprvoja recoveredValue109 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue110 = ((com.spire.presentation.packages.sprvoja)(recoveredValue109)).spr_u2513__u233E__uFEFF__u2014_();
                     float recoveredValue111 = (arg1 / recoveredValue47);
                     float recoveredValue112 = this.spr_u2527__u233B__uFEFF__u2014_((float)(recoveredValue50), (float)(recoveredValue29), (float)(recoveredValue31));
                     float recoveredValue113 = (1.0F + recoveredValue112);
                     float recoveredValue114 = (0.5F * recoveredValue113);
                     float recoveredValue115 = (recoveredValue114 - recoveredValue41);
                     float recoveredValue116 = (recoveredValue111 * recoveredValue115);
                     int recoveredValue117 = recoveredValue51 + (1);
                     recoveredValue110[recoveredValue51] = recoveredValue116;
                     float recoveredValue118 = (recoveredValue50 + recoveredValue33);
                     float recoveredValue119 = recoveredValue118;
                     float recoveredValue120 = (float)(recoveredValue119);
                     int recoveredValue121 = (int)(recoveredValue117);
                     int recoveredValue122 = (int)(recoveredValue117);
                     recoveredValue50 = recoveredValue120;
                     recoveredValue51 = recoveredValue121;
                     recoveredValue52 = recoveredValue122;
                     continue looprecoveredValue53;
                  }
               }
            } else {
               float recoveredValue123 = (1.0F / recoveredValue4);
               float recoveredValue124 = recoveredValue123;
               float recoveredValue125 = 0.5F;
               float recoveredValue126 = 0.003921568859368563F;
               float recoveredValue127 = this.spr_u2527__u233B__uFEFF__u2014_((float)(0.0F), (float)(recoveredValue124), (float)(recoveredValue125));
               float recoveredValue128 = (1.0F + recoveredValue127);
               float recoveredValue129 = (0.5F * recoveredValue128);
               float recoveredValue130 = recoveredValue129;
               float recoveredValue131 = this.spr_u2527__u233B__uFEFF__u2014_((float)(arg0), (float)(recoveredValue124), (float)(recoveredValue125));
               float recoveredValue132 = (1.0F + recoveredValue131);
               float recoveredValue133 = (0.5F * recoveredValue132);
               float recoveredValue134 = recoveredValue133;
               float recoveredValue135 = (recoveredValue133 - recoveredValue130);
               float recoveredValue136 = recoveredValue135;
               com.spire.presentation.packages.sprvoja recoveredValue137 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue138 = ((com.spire.presentation.packages.sprvoja)(recoveredValue137)).spr_u2556__u233C__uFEFF__u2014_();
               recoveredValue138[0] = 0.0F;
               com.spire.presentation.packages.sprvoja recoveredValue139 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue140 = ((com.spire.presentation.packages.sprvoja)(recoveredValue139)).spr_u2513__u233E__uFEFF__u2014_();
               recoveredValue140[0] = 0.0F;
               int recoveredValue141 = 1;
               float recoveredValue142 = recoveredValue126;
               float recoveredValue143 = (float)(recoveredValue142);
               int recoveredValue144 = (int)(recoveredValue141);
               int recoveredValue145 = (int)(recoveredValue141);
               looprecoveredValue146: while (true) {
                  if (recoveredValue145 >= 255) {
                     com.spire.presentation.packages.sprvoja recoveredValue147 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue148 = ((com.spire.presentation.packages.sprvoja)(recoveredValue147)).spr_u2556__u233C__uFEFF__u2014_();
                     int recoveredValue149 = (recoveredValue13 - 1);
                     recoveredValue148[recoveredValue149] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue150 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue151 = ((com.spire.presentation.packages.sprvoja)(recoveredValue150)).spr_u2513__u233E__uFEFF__u2014_();
                     int recoveredValue152 = (recoveredValue13 - 1);
                     recoveredValue151[recoveredValue152] = arg1;
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue153 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue154 = ((com.spire.presentation.packages.sprvoja)(recoveredValue153)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue154[recoveredValue144] = recoveredValue143;
                     com.spire.presentation.packages.sprvoja recoveredValue155 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue156 = ((com.spire.presentation.packages.sprvoja)(recoveredValue155)).spr_u2513__u233E__uFEFF__u2014_();
                     float recoveredValue157 = (arg1 / recoveredValue136);
                     float recoveredValue158 = this.spr_u2527__u233B__uFEFF__u2014_((float)(recoveredValue143), (float)(recoveredValue124), (float)(recoveredValue125));
                     float recoveredValue159 = (1.0F + recoveredValue158);
                     float recoveredValue160 = (0.5F * recoveredValue159);
                     float recoveredValue161 = (recoveredValue160 - recoveredValue130);
                     float recoveredValue162 = (recoveredValue157 * recoveredValue161);
                     int recoveredValue163 = recoveredValue144 + (1);
                     recoveredValue156[recoveredValue144] = recoveredValue162;
                     float recoveredValue164 = (recoveredValue143 + recoveredValue126);
                     float recoveredValue165 = recoveredValue164;
                     float recoveredValue166 = (float)(recoveredValue165);
                     int recoveredValue167 = (int)(recoveredValue163);
                     int recoveredValue168 = (int)(recoveredValue163);
                     recoveredValue143 = recoveredValue166;
                     recoveredValue144 = recoveredValue167;
                     recoveredValue145 = recoveredValue168;
                     continue looprecoveredValue146;
                  }
               }
            }
         } else {
            float recoveredValue169 = (1.0F / recoveredValue4);
            float recoveredValue170 = recoveredValue169;
            float recoveredValue171 = 0.5F;
            float recoveredValue172 = 0.003921568859368563F;
            float recoveredValue173 = this.spr_u2527__u233B__uFEFF__u2014_((float)(1.0F), (float)(recoveredValue170), (float)(recoveredValue171));
            float recoveredValue174 = (1.0F - recoveredValue173);
            float recoveredValue175 = (0.5F * recoveredValue174);
            float recoveredValue176 = recoveredValue175;
            float recoveredValue177 = this.spr_u2527__u233B__uFEFF__u2014_((float)(arg0), (float)(recoveredValue170), (float)(recoveredValue171));
            float recoveredValue178 = (1.0F - recoveredValue177);
            float recoveredValue179 = (0.5F * recoveredValue178);
            float recoveredValue180 = recoveredValue179;
            float recoveredValue181 = (recoveredValue179 - recoveredValue176);
            float recoveredValue182 = recoveredValue181;
            com.spire.presentation.packages.sprvoja recoveredValue183 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            float[] recoveredValue184 = ((com.spire.presentation.packages.sprvoja)(recoveredValue183)).spr_u2556__u233C__uFEFF__u2014_();
            recoveredValue184[0] = arg0;
            com.spire.presentation.packages.sprvoja recoveredValue185 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            float[] recoveredValue186 = ((com.spire.presentation.packages.sprvoja)(recoveredValue185)).spr_u2513__u233E__uFEFF__u2014_();
            recoveredValue186[0] = arg1;
            int recoveredValue187 = 1;
            float recoveredValue188 = recoveredValue172;
            float recoveredValue189 = (float)(recoveredValue188);
            int recoveredValue190 = (int)(recoveredValue187);
            int recoveredValue191 = (int)(recoveredValue187);
            looprecoveredValue192: while (true) {
               if (recoveredValue191 >= 255) {
                  com.spire.presentation.packages.sprvoja recoveredValue193 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue194 = ((com.spire.presentation.packages.sprvoja)(recoveredValue193)).spr_u2556__u233C__uFEFF__u2014_();
                  int recoveredValue195 = (recoveredValue13 - 1);
                  recoveredValue194[recoveredValue195] = 1.0F;
                  com.spire.presentation.packages.sprvoja recoveredValue196 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue197 = ((com.spire.presentation.packages.sprvoja)(recoveredValue196)).spr_u2513__u233E__uFEFF__u2014_();
                  int recoveredValue198 = (recoveredValue13 - 1);
                  recoveredValue197[recoveredValue198] = 0.0F;
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue199 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue200 = ((com.spire.presentation.packages.sprvoja)(recoveredValue199)).spr_u2556__u233C__uFEFF__u2014_();
                  recoveredValue200[recoveredValue190] = recoveredValue189;
                  com.spire.presentation.packages.sprvoja recoveredValue201 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue202 = ((com.spire.presentation.packages.sprvoja)(recoveredValue201)).spr_u2513__u233E__uFEFF__u2014_();
                  float recoveredValue203 = (arg1 / recoveredValue182);
                  float recoveredValue204 = this.spr_u2527__u233B__uFEFF__u2014_((float)(recoveredValue189), (float)(recoveredValue170), (float)(recoveredValue171));
                  float recoveredValue205 = (1.0F - recoveredValue204);
                  float recoveredValue206 = (0.5F * recoveredValue205);
                  float recoveredValue207 = (recoveredValue206 - recoveredValue176);
                  float recoveredValue208 = (recoveredValue203 * recoveredValue207);
                  int recoveredValue209 = recoveredValue190 + (1);
                  recoveredValue202[recoveredValue190] = recoveredValue208;
                  float recoveredValue210 = (recoveredValue189 + recoveredValue172);
                  float recoveredValue211 = recoveredValue210;
                  float recoveredValue212 = (float)(recoveredValue211);
                  int recoveredValue213 = (int)(recoveredValue209);
                  int recoveredValue214 = (int)(recoveredValue209);
                  recoveredValue189 = recoveredValue212;
                  recoveredValue190 = recoveredValue213;
                  recoveredValue191 = recoveredValue214;
                  continue looprecoveredValue192;
               }
            }
         }
      } else {
         float[] recoveredValue215 = new float[recoveredValue13];
         float[] recoveredValue216 = recoveredValue215;
         if (!(recoveredValue215 != null)) {
            com.spire.presentation.packages.sprxlia recoveredValue218 = new com.spire.presentation.packages.sprxlia();
            throw recoveredValue218;
         }
         float[] recoveredValue219 = new float[recoveredValue13];
         float[] recoveredValue220 = recoveredValue219;
         if (!(recoveredValue219 != null)) {
            com.spire.presentation.packages.sprxlia recoveredValue222 = new com.spire.presentation.packages.sprxlia();
            throw recoveredValue222;
         }
         com.spire.presentation.packages.sprvoja recoveredValue223 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
         float[] recoveredValue224 = ((com.spire.presentation.packages.sprvoja)(recoveredValue223)).spr_u2556__u233C__uFEFF__u2014_();
         int recoveredValue225 = recoveredValue224.length;
         joinrecoveredValue226: {
   if (recoveredValue225 == 0) {
            
            break joinrecoveredValue226;
         } else {
            com.spire.presentation.packages.sprvoja recoveredValue228 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            ((com.spire.presentation.packages.sprvoja)(recoveredValue228)).spr_u224B__u233E__uFEFF__u2014_((float[])(null));
            com.spire.presentation.packages.sprvoja recoveredValue229 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            ((com.spire.presentation.packages.sprvoja)(recoveredValue229)).spr_u257B__u233C__uFEFF__u2014_((float[])(null));
            
            break joinrecoveredValue226;
         }
         }
         com.spire.presentation.packages.sprvoja recoveredValue231 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
         ((com.spire.presentation.packages.sprvoja)(recoveredValue231)).spr_u224B__u233E__uFEFF__u2014_((float[])(recoveredValue216));
         com.spire.presentation.packages.sprvoja recoveredValue232 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
         ((com.spire.presentation.packages.sprvoja)(recoveredValue232)).spr_u257B__u233C__uFEFF__u2014_((float[])(recoveredValue220));
         com.spire.presentation.packages.sprdlja recoveredValue233 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
         com.spire.presentation.packages.sprmqja[] recoveredValue234 = ((com.spire.presentation.packages.sprdlja)(recoveredValue233)).spr_u2020__u250D_();
         int recoveredValue235 = recoveredValue234.length;
         joinrecoveredValue236: {
   if (recoveredValue235 == 0) {
            
            break joinrecoveredValue236;
         } else {
            com.spire.presentation.packages.sprdlja recoveredValue238 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprdlja)(recoveredValue238)).spr_u233E__u322B__u20E1_((com.spire.presentation.packages.sprmqja[])(null));
            com.spire.presentation.packages.sprdlja recoveredValue239 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprdlja)(recoveredValue239)).spr_u2556__u233E__uFEFF__u2014_((float[])(null));
            ((com.spire.presentation.packages.sprwuja)(this)).spr_u203C_ = ((0 & 1) != 0);
            
            break joinrecoveredValue236;
         }
         }
         int recoveredValue241 = (arg0 > 0.0F ? 1 : arg0 == 0.0F ? 0 : -1);
         if (recoveredValue241 != 0) {
            int recoveredValue242 = (arg0 > 1.0F ? 1 : arg0 == 1.0F ? 0 : -1);
            if (recoveredValue242 != 0) {
               float recoveredValue243 = (2.0F * recoveredValue4);
               float recoveredValue244 = (arg0 / recoveredValue243);
               float recoveredValue245 = recoveredValue244;
               float recoveredValue246 = (arg0 / 2.0F);
               float recoveredValue247 = recoveredValue246;
               float recoveredValue248 = (arg0 / 255.0F);
               float recoveredValue249 = recoveredValue248;
               com.spire.presentation.packages.sprvoja recoveredValue250 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue251 = ((com.spire.presentation.packages.sprvoja)(recoveredValue250)).spr_u2556__u233C__uFEFF__u2014_();
               recoveredValue251[0] = 0.0F;
               com.spire.presentation.packages.sprvoja recoveredValue252 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue253 = ((com.spire.presentation.packages.sprvoja)(recoveredValue252)).spr_u2513__u233E__uFEFF__u2014_();
               recoveredValue253[0] = 0.0F;
               float recoveredValue254 = this.spr_u2527__u233B__uFEFF__u2014_((float)(0.0F), (float)(recoveredValue245), (float)(recoveredValue247));
               float recoveredValue255 = (1.0F + recoveredValue254);
               float recoveredValue256 = (0.5F * recoveredValue255);
               float recoveredValue257 = recoveredValue256;
               float recoveredValue258 = this.spr_u2527__u233B__uFEFF__u2014_((float)(arg0), (float)(recoveredValue245), (float)(recoveredValue247));
               float recoveredValue259 = (1.0F + recoveredValue258);
               float recoveredValue260 = (0.5F * recoveredValue259);
               float recoveredValue261 = recoveredValue260;
               float recoveredValue262 = (recoveredValue260 - recoveredValue257);
               float recoveredValue263 = recoveredValue262;
               int recoveredValue264 = 1;
               float recoveredValue265 = recoveredValue249;
               float recoveredValue266 = (float)(recoveredValue265);
               int recoveredValue267 = (int)(recoveredValue264);
               int recoveredValue268 = (int)(recoveredValue264);
               looprecoveredValue269: while (true) {
                  if (recoveredValue268 >= 255) {
                     com.spire.presentation.packages.sprvoja recoveredValue270 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue271 = ((com.spire.presentation.packages.sprvoja)(recoveredValue270)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue271[recoveredValue267] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue272 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue273 = ((com.spire.presentation.packages.sprvoja)(recoveredValue272)).spr_u2513__u233E__uFEFF__u2014_();
                     recoveredValue273[recoveredValue267] = arg1;
                     float recoveredValue274 = (1.0F - arg0);
                     float recoveredValue275 = (2.0F * recoveredValue4);
                     float recoveredValue276 = (recoveredValue274 / recoveredValue275);
                     float recoveredValue277 = recoveredValue276;
                     float recoveredValue278 = (1.0F + arg0);
                     float recoveredValue279 = (recoveredValue278 / 2.0F);
                     float recoveredValue280 = recoveredValue279;
                     float recoveredValue281 = (1.0F - arg0);
                     float recoveredValue282 = (recoveredValue281 / 255.0F);
                     float recoveredValue283 = recoveredValue282;
                     float recoveredValue284 = this.spr_u2527__u233B__uFEFF__u2014_((float)(1.0F), (float)(recoveredValue277), (float)(recoveredValue280));
                     float recoveredValue285 = (1.0F - recoveredValue284);
                     float recoveredValue286 = (0.5F * recoveredValue285);
                     float recoveredValue287 = recoveredValue286;
                     float recoveredValue288 = this.spr_u2527__u233B__uFEFF__u2014_((float)(arg0), (float)(recoveredValue277), (float)(recoveredValue280));
                     float recoveredValue289 = (1.0F - recoveredValue288);
                     float recoveredValue290 = (0.5F * recoveredValue289);
                     float recoveredValue291 = recoveredValue290;
                     int recoveredValue292 = recoveredValue267 + (1);
                     float recoveredValue293 = (recoveredValue290 - recoveredValue287);
                     float recoveredValue294 = recoveredValue293;
                     float recoveredValue295 = (arg0 + recoveredValue283);
                     float recoveredValue296 = recoveredValue295;
                     float recoveredValue297 = (float)(recoveredValue296);
                     int recoveredValue298 = (int)(recoveredValue292);
                     int recoveredValue299 = (int)(recoveredValue292);
                     looprecoveredValue300: while (true) {
                        if (recoveredValue299 >= 510) {
                           com.spire.presentation.packages.sprvoja recoveredValue301 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue302 = ((com.spire.presentation.packages.sprvoja)(recoveredValue301)).spr_u2556__u233C__uFEFF__u2014_();
                           int recoveredValue303 = (recoveredValue13 - 1);
                           recoveredValue302[recoveredValue303] = 1.0F;
                           com.spire.presentation.packages.sprvoja recoveredValue304 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue305 = ((com.spire.presentation.packages.sprvoja)(recoveredValue304)).spr_u2513__u233E__uFEFF__u2014_();
                           int recoveredValue306 = (recoveredValue13 - 1);
                           recoveredValue305[recoveredValue306] = 0.0F;
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprvoja recoveredValue307 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue308 = ((com.spire.presentation.packages.sprvoja)(recoveredValue307)).spr_u2556__u233C__uFEFF__u2014_();
                           recoveredValue308[recoveredValue298] = recoveredValue297;
                           com.spire.presentation.packages.sprvoja recoveredValue309 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                           float[] recoveredValue310 = ((com.spire.presentation.packages.sprvoja)(recoveredValue309)).spr_u2513__u233E__uFEFF__u2014_();
                           float recoveredValue311 = (arg1 / recoveredValue294);
                           float recoveredValue312 = this.spr_u2527__u233B__uFEFF__u2014_((float)(recoveredValue297), (float)(recoveredValue277), (float)(recoveredValue280));
                           float recoveredValue313 = (1.0F - recoveredValue312);
                           float recoveredValue314 = (0.5F * recoveredValue313);
                           float recoveredValue315 = (recoveredValue314 - recoveredValue287);
                           float recoveredValue316 = (recoveredValue311 * recoveredValue315);
                           int recoveredValue317 = recoveredValue298 + (1);
                           recoveredValue310[recoveredValue298] = recoveredValue316;
                           float recoveredValue318 = (recoveredValue297 + recoveredValue283);
                           float recoveredValue319 = recoveredValue318;
                           float recoveredValue320 = (float)(recoveredValue319);
                           int recoveredValue321 = (int)(recoveredValue317);
                           int recoveredValue322 = (int)(recoveredValue317);
                           recoveredValue297 = recoveredValue320;
                           recoveredValue298 = recoveredValue321;
                           recoveredValue299 = recoveredValue322;
                           continue looprecoveredValue300;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue323 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue324 = ((com.spire.presentation.packages.sprvoja)(recoveredValue323)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue324[recoveredValue267] = recoveredValue266;
                     com.spire.presentation.packages.sprvoja recoveredValue325 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue326 = ((com.spire.presentation.packages.sprvoja)(recoveredValue325)).spr_u2513__u233E__uFEFF__u2014_();
                     float recoveredValue327 = (arg1 / recoveredValue263);
                     float recoveredValue328 = this.spr_u2527__u233B__uFEFF__u2014_((float)(recoveredValue266), (float)(recoveredValue245), (float)(recoveredValue247));
                     float recoveredValue329 = (1.0F + recoveredValue328);
                     float recoveredValue330 = (0.5F * recoveredValue329);
                     float recoveredValue331 = (recoveredValue330 - recoveredValue257);
                     float recoveredValue332 = (recoveredValue327 * recoveredValue331);
                     int recoveredValue333 = recoveredValue267 + (1);
                     recoveredValue326[recoveredValue267] = recoveredValue332;
                     float recoveredValue334 = (recoveredValue266 + recoveredValue249);
                     float recoveredValue335 = recoveredValue334;
                     float recoveredValue336 = (float)(recoveredValue335);
                     int recoveredValue337 = (int)(recoveredValue333);
                     int recoveredValue338 = (int)(recoveredValue333);
                     recoveredValue266 = recoveredValue336;
                     recoveredValue267 = recoveredValue337;
                     recoveredValue268 = recoveredValue338;
                     continue looprecoveredValue269;
                  }
               }
            } else {
               float recoveredValue339 = (1.0F / recoveredValue4);
               float recoveredValue340 = recoveredValue339;
               float recoveredValue341 = 0.5F;
               float recoveredValue342 = 0.003921568859368563F;
               float recoveredValue343 = this.spr_u2527__u233B__uFEFF__u2014_((float)(0.0F), (float)(recoveredValue340), (float)(recoveredValue341));
               float recoveredValue344 = (1.0F + recoveredValue343);
               float recoveredValue345 = (0.5F * recoveredValue344);
               float recoveredValue346 = recoveredValue345;
               float recoveredValue347 = this.spr_u2527__u233B__uFEFF__u2014_((float)(arg0), (float)(recoveredValue340), (float)(recoveredValue341));
               float recoveredValue348 = (1.0F + recoveredValue347);
               float recoveredValue349 = (0.5F * recoveredValue348);
               float recoveredValue350 = recoveredValue349;
               float recoveredValue351 = (recoveredValue349 - recoveredValue346);
               float recoveredValue352 = recoveredValue351;
               com.spire.presentation.packages.sprvoja recoveredValue353 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue354 = ((com.spire.presentation.packages.sprvoja)(recoveredValue353)).spr_u2556__u233C__uFEFF__u2014_();
               recoveredValue354[0] = 0.0F;
               com.spire.presentation.packages.sprvoja recoveredValue355 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
               float[] recoveredValue356 = ((com.spire.presentation.packages.sprvoja)(recoveredValue355)).spr_u2513__u233E__uFEFF__u2014_();
               recoveredValue356[0] = 0.0F;
               int recoveredValue357 = 1;
               float recoveredValue358 = recoveredValue342;
               float recoveredValue359 = (float)(recoveredValue358);
               int recoveredValue360 = (int)(recoveredValue357);
               int recoveredValue361 = (int)(recoveredValue357);
               looprecoveredValue362: while (true) {
                  if (recoveredValue361 >= 255) {
                     com.spire.presentation.packages.sprvoja recoveredValue363 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue364 = ((com.spire.presentation.packages.sprvoja)(recoveredValue363)).spr_u2556__u233C__uFEFF__u2014_();
                     int recoveredValue365 = (recoveredValue13 - 1);
                     recoveredValue364[recoveredValue365] = arg0;
                     com.spire.presentation.packages.sprvoja recoveredValue366 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue367 = ((com.spire.presentation.packages.sprvoja)(recoveredValue366)).spr_u2513__u233E__uFEFF__u2014_();
                     int recoveredValue368 = (recoveredValue13 - 1);
                     recoveredValue367[recoveredValue368] = arg1;
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprvoja recoveredValue369 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue370 = ((com.spire.presentation.packages.sprvoja)(recoveredValue369)).spr_u2556__u233C__uFEFF__u2014_();
                     recoveredValue370[recoveredValue360] = recoveredValue359;
                     com.spire.presentation.packages.sprvoja recoveredValue371 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                     float[] recoveredValue372 = ((com.spire.presentation.packages.sprvoja)(recoveredValue371)).spr_u2513__u233E__uFEFF__u2014_();
                     float recoveredValue373 = (arg1 / recoveredValue352);
                     float recoveredValue374 = this.spr_u2527__u233B__uFEFF__u2014_((float)(recoveredValue359), (float)(recoveredValue340), (float)(recoveredValue341));
                     float recoveredValue375 = (1.0F + recoveredValue374);
                     float recoveredValue376 = (0.5F * recoveredValue375);
                     float recoveredValue377 = (recoveredValue376 - recoveredValue346);
                     float recoveredValue378 = (recoveredValue373 * recoveredValue377);
                     int recoveredValue379 = recoveredValue360 + (1);
                     recoveredValue372[recoveredValue360] = recoveredValue378;
                     float recoveredValue380 = (recoveredValue359 + recoveredValue342);
                     float recoveredValue381 = recoveredValue380;
                     float recoveredValue382 = (float)(recoveredValue381);
                     int recoveredValue383 = (int)(recoveredValue379);
                     int recoveredValue384 = (int)(recoveredValue379);
                     recoveredValue359 = recoveredValue382;
                     recoveredValue360 = recoveredValue383;
                     recoveredValue361 = recoveredValue384;
                     continue looprecoveredValue362;
                  }
               }
            }
         } else {
            float recoveredValue385 = (1.0F / recoveredValue4);
            float recoveredValue386 = recoveredValue385;
            float recoveredValue387 = 0.5F;
            float recoveredValue388 = 0.003921568859368563F;
            float recoveredValue389 = this.spr_u2527__u233B__uFEFF__u2014_((float)(1.0F), (float)(recoveredValue386), (float)(recoveredValue387));
            float recoveredValue390 = (1.0F - recoveredValue389);
            float recoveredValue391 = (0.5F * recoveredValue390);
            float recoveredValue392 = recoveredValue391;
            float recoveredValue393 = this.spr_u2527__u233B__uFEFF__u2014_((float)(arg0), (float)(recoveredValue386), (float)(recoveredValue387));
            float recoveredValue394 = (1.0F - recoveredValue393);
            float recoveredValue395 = (0.5F * recoveredValue394);
            float recoveredValue396 = recoveredValue395;
            float recoveredValue397 = (recoveredValue395 - recoveredValue392);
            float recoveredValue398 = recoveredValue397;
            com.spire.presentation.packages.sprvoja recoveredValue399 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            float[] recoveredValue400 = ((com.spire.presentation.packages.sprvoja)(recoveredValue399)).spr_u2556__u233C__uFEFF__u2014_();
            recoveredValue400[0] = arg0;
            com.spire.presentation.packages.sprvoja recoveredValue401 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
            float[] recoveredValue402 = ((com.spire.presentation.packages.sprvoja)(recoveredValue401)).spr_u2513__u233E__uFEFF__u2014_();
            recoveredValue402[0] = arg1;
            int recoveredValue403 = 1;
            float recoveredValue404 = recoveredValue388;
            float recoveredValue405 = (float)(recoveredValue404);
            int recoveredValue406 = (int)(recoveredValue403);
            int recoveredValue407 = (int)(recoveredValue403);
            looprecoveredValue408: while (true) {
               if (recoveredValue407 >= 255) {
                  com.spire.presentation.packages.sprvoja recoveredValue409 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue410 = ((com.spire.presentation.packages.sprvoja)(recoveredValue409)).spr_u2556__u233C__uFEFF__u2014_();
                  int recoveredValue411 = (recoveredValue13 - 1);
                  recoveredValue410[recoveredValue411] = 1.0F;
                  com.spire.presentation.packages.sprvoja recoveredValue412 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue413 = ((com.spire.presentation.packages.sprvoja)(recoveredValue412)).spr_u2513__u233E__uFEFF__u2014_();
                  int recoveredValue414 = (recoveredValue13 - 1);
                  recoveredValue413[recoveredValue414] = 0.0F;
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprvoja recoveredValue415 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue416 = ((com.spire.presentation.packages.sprvoja)(recoveredValue415)).spr_u2556__u233C__uFEFF__u2014_();
                  recoveredValue416[recoveredValue406] = recoveredValue405;
                  com.spire.presentation.packages.sprvoja recoveredValue417 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u252F__u2547_();
                  float[] recoveredValue418 = ((com.spire.presentation.packages.sprvoja)(recoveredValue417)).spr_u2513__u233E__uFEFF__u2014_();
                  float recoveredValue419 = (arg1 / recoveredValue398);
                  float recoveredValue420 = this.spr_u2527__u233B__uFEFF__u2014_((float)(recoveredValue405), (float)(recoveredValue386), (float)(recoveredValue387));
                  float recoveredValue421 = (1.0F - recoveredValue420);
                  float recoveredValue422 = (0.5F * recoveredValue421);
                  float recoveredValue423 = (recoveredValue422 - recoveredValue392);
                  float recoveredValue424 = (recoveredValue419 * recoveredValue423);
                  int recoveredValue425 = recoveredValue406 + (1);
                  recoveredValue418[recoveredValue406] = recoveredValue424;
                  float recoveredValue426 = (recoveredValue405 + recoveredValue388);
                  float recoveredValue427 = recoveredValue426;
                  float recoveredValue428 = (float)(recoveredValue427);
                  int recoveredValue429 = (int)(recoveredValue425);
                  int recoveredValue430 = (int)(recoveredValue425);
                  recoveredValue405 = recoveredValue428;
                  recoveredValue406 = recoveredValue429;
                  recoveredValue407 = recoveredValue430;
                  continue looprecoveredValue408;
               }
            }
         }
      }
   }

   private void spr_u232C__u233C__uFEFF__u2014_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprmqja arg2, com.spire.presentation.packages.sprmqja arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      if (arg0 == null) {
         com.spire.presentation.packages.sprquha recoveredValue5 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("x\\^[TKWZ\u0019A_\u000e\u001e^VGWZ\b\t\u0019AK\u000e\u001e^VGWZ\u000b\t\u0019GJ\u000eP@OOUG]"))))));
         throw recoveredValue5;
      } else {
         if (!(arg1 != null)) {
            com.spire.presentation.packages.sprquha recoveredValue9 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprfsz.spr_u2156__u201C_((java.lang.String)(("x\\^[TKWZ\u0019A_\u000e\u001e^VGWZ\b\t\u0019AK\u000e\u001e^VGWZ\u000b\t\u0019GJ\u000eP@OOUG]"))))));
            throw recoveredValue9;
         }
         this.spr_u232D__u233C__uFEFF__u2014_();
         double recoveredValue10 = 9.999999747378752e-06D;
         ((com.spire.presentation.packages.sprwuja)(this)).spr_u2046_ = arg4;
         int recoveredValue11 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u2447__u2528_();
         com.spire.presentation.packages.sprmqja recoveredValue12 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue11));
         ((com.spire.presentation.packages.sprwuja)(this)).spr_u2031_ = recoveredValue12;
         int recoveredValue13 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u2447__u2528_();
         com.spire.presentation.packages.sprmqja recoveredValue14 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue13));
         ((com.spire.presentation.packages.sprwuja)(this)).spr_u201C_ = recoveredValue14;
         ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A9_ = ((0 & 1) != 0);
         com.spire.presentation.packages.sprgeja recoveredValue15 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue16 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
         float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
         float recoveredValue18 = (recoveredValue16 - recoveredValue17);
         ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u2339__u00AC_((float)(recoveredValue18));
         com.spire.presentation.packages.sprgeja recoveredValue19 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue20 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
         float recoveredValue21 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         float recoveredValue22 = (recoveredValue20 - recoveredValue21);
         ((com.spire.presentation.packages.sprgeja)(recoveredValue19)).spr_u2581__u2539_((float)(recoveredValue22));
         com.spire.presentation.packages.sprgeja recoveredValue23 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprgeja recoveredValue24 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue25 = ((com.spire.presentation.packages.sprgeja)(recoveredValue24)).spr_u222B__u00AC_();
         int recoveredValue26 = (recoveredValue25 < 0.0F ? -1 : recoveredValue25 == 0.0F ? 0 : 1);
         float recoveredValue32;
         joinrecoveredValue27: {
   if (recoveredValue26 >= 0) {
            float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
            recoveredValue32 = (float)(recoveredValue28);
            break joinrecoveredValue27;
         } else {
            float recoveredValue30 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
            recoveredValue32 = (float)(recoveredValue30);
            break joinrecoveredValue27;
         }
         }
         ((com.spire.presentation.packages.sprgeja)(recoveredValue23)).spr_u25A0__u253F_((float)(recoveredValue32));
         com.spire.presentation.packages.sprgeja recoveredValue33 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprgeja recoveredValue34 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue35 = ((com.spire.presentation.packages.sprgeja)(recoveredValue34)).spr_u2525__uFEFF__u2014_();
         int recoveredValue36 = (recoveredValue35 < 0.0F ? -1 : recoveredValue35 == 0.0F ? 0 : 1);
         float recoveredValue42;
         joinrecoveredValue37: {
   if (recoveredValue36 >= 0) {
            float recoveredValue38 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
            recoveredValue42 = (float)(recoveredValue38);
            break joinrecoveredValue37;
         } else {
            float recoveredValue40 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
            recoveredValue42 = (float)(recoveredValue40);
            break joinrecoveredValue37;
         }
         }
         ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2514__u253F_((float)(recoveredValue42));
         com.spire.presentation.packages.sprgeja recoveredValue43 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue44 = ((com.spire.presentation.packages.sprgeja)(recoveredValue43)).spr_u222B__u00AC_();
         int recoveredValue45 = (recoveredValue44 < 0.0F ? -1 : recoveredValue44 == 0.0F ? 0 : 1);
         int recoveredValue54;
         joinrecoveredValue46: {
   if (recoveredValue45 >= 0) {
            recoveredValue54 = (int)(recoveredValue0);
            break joinrecoveredValue46;
         } else {
            com.spire.presentation.packages.sprgeja recoveredValue48 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprgeja recoveredValue49 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
            float recoveredValue50 = ((com.spire.presentation.packages.sprgeja)(recoveredValue49)).spr_u222B__u00AC_();
            float recoveredValue51 = -(recoveredValue50);
            ((com.spire.presentation.packages.sprgeja)(recoveredValue48)).spr_u2339__u00AC_((float)(recoveredValue51));
            int recoveredValue52 = 1;
            recoveredValue54 = (int)(recoveredValue52);
            break joinrecoveredValue46;
         }
         }
         com.spire.presentation.packages.sprgeja recoveredValue55 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue56 = ((com.spire.presentation.packages.sprgeja)(recoveredValue55)).spr_u2525__uFEFF__u2014_();
         int recoveredValue57 = (recoveredValue56 < 0.0F ? -1 : recoveredValue56 == 0.0F ? 0 : 1);
         int recoveredValue66;
         joinrecoveredValue58: {
   if (recoveredValue57 >= 0) {
            recoveredValue66 = (int)(recoveredValue1);
            break joinrecoveredValue58;
         } else {
            com.spire.presentation.packages.sprgeja recoveredValue60 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprgeja recoveredValue61 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
            float recoveredValue62 = ((com.spire.presentation.packages.sprgeja)(recoveredValue61)).spr_u2525__uFEFF__u2014_();
            float recoveredValue63 = -(recoveredValue62);
            ((com.spire.presentation.packages.sprgeja)(recoveredValue60)).spr_u2581__u2539_((float)(recoveredValue63));
            int recoveredValue64 = 1;
            recoveredValue66 = (int)(recoveredValue64);
            break joinrecoveredValue58;
         }
         }
         com.spire.presentation.packages.sprgeja recoveredValue67 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue68 = ((com.spire.presentation.packages.sprgeja)(recoveredValue67)).spr_u2525__uFEFF__u2014_();
         double recoveredValue69 = (double)(recoveredValue68);
         double recoveredValue70 = -(recoveredValue10);
         int recoveredValue71 = (recoveredValue69 > recoveredValue70 ? 1 : recoveredValue69 == recoveredValue70 ? 0 : -1);
         joinrecoveredValue72: {
   if (recoveredValue71 < 0) {
            com.spire.presentation.packages.sprgeja recoveredValue73 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
            float recoveredValue74 = ((com.spire.presentation.packages.sprgeja)(recoveredValue73)).spr_u222B__u00AC_();
            double recoveredValue75 = (double)(recoveredValue74);
            double recoveredValue76 = -(recoveredValue10);
            int recoveredValue77 = (recoveredValue75 > recoveredValue76 ? 1 : recoveredValue75 == recoveredValue76 ? 0 : -1);
            if (recoveredValue77 < 0) {
               com.spire.presentation.packages.sprgeja recoveredValue78 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               float recoveredValue79 = ((com.spire.presentation.packages.sprgeja)(recoveredValue78)).spr_u2525__uFEFF__u2014_();
               com.spire.presentation.packages.sprgeja recoveredValue80 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               float recoveredValue81 = ((com.spire.presentation.packages.sprgeja)(recoveredValue80)).spr_u222B__u00AC_();
               float recoveredValue82 = (recoveredValue79 / recoveredValue81);
               double recoveredValue83 = (double)(recoveredValue82);
               double recoveredValue84 = java.lang.Math.atan((double)(recoveredValue83));
               double recoveredValue85 = java.lang.Math.toDegrees((double)(recoveredValue84));
               double recoveredValue86 = recoveredValue85;
               double recoveredValue92;
               joinrecoveredValue87: {
         if (recoveredValue54 == 0) {
                  recoveredValue92 = (double)(recoveredValue86);
                  break joinrecoveredValue87;
               } else {
                  double recoveredValue89 = (180.0D - recoveredValue86);
                  double recoveredValue90 = recoveredValue89;
                  recoveredValue92 = (double)(recoveredValue90);
                  break joinrecoveredValue87;
               }
               }
               double recoveredValue98;
               joinrecoveredValue93: {
         if (recoveredValue66 == 0) {
                  recoveredValue98 = (double)(recoveredValue92);
                  break joinrecoveredValue93;
               } else {
                  double recoveredValue95 = (360.0D - recoveredValue92);
                  double recoveredValue96 = recoveredValue95;
                  recoveredValue98 = (double)(recoveredValue96);
                  break joinrecoveredValue93;
               }
               }
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u2018_ = recoveredValue98;
               
               break joinrecoveredValue72;
            } else {
               com.spire.presentation.packages.sprgeja recoveredValue100 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               float recoveredValue101 = ((com.spire.presentation.packages.sprgeja)(recoveredValue100)).spr_u222B__u00AC_();
               double recoveredValue102 = (double)(recoveredValue101);
               int recoveredValue103 = (recoveredValue102 < recoveredValue10 ? -1 : recoveredValue102 == recoveredValue10 ? 0 : 1);
               if (recoveredValue103 > 0) {
                  com.spire.presentation.packages.sprgeja recoveredValue104 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  float recoveredValue105 = ((com.spire.presentation.packages.sprgeja)(recoveredValue104)).spr_u2525__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgeja recoveredValue106 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  float recoveredValue107 = ((com.spire.presentation.packages.sprgeja)(recoveredValue106)).spr_u222B__u00AC_();
                  float recoveredValue108 = (recoveredValue105 / recoveredValue107);
                  double recoveredValue109 = (double)(recoveredValue108);
                  double recoveredValue110 = java.lang.Math.atan((double)(recoveredValue109));
                  double recoveredValue111 = java.lang.Math.toDegrees((double)(recoveredValue110));
                  double recoveredValue112 = recoveredValue111;
                  double recoveredValue118;
                  joinrecoveredValue113: {
            if (recoveredValue54 == 0) {
                     recoveredValue118 = (double)(recoveredValue112);
                     break joinrecoveredValue113;
                  } else {
                     double recoveredValue115 = (180.0D - recoveredValue112);
                     double recoveredValue116 = recoveredValue115;
                     recoveredValue118 = (double)(recoveredValue116);
                     break joinrecoveredValue113;
                  }
                  }
                  double recoveredValue124;
                  joinrecoveredValue119: {
            if (recoveredValue66 == 0) {
                     recoveredValue124 = (double)(recoveredValue118);
                     break joinrecoveredValue119;
                  } else {
                     double recoveredValue121 = (360.0D - recoveredValue118);
                     double recoveredValue122 = recoveredValue121;
                     recoveredValue124 = (double)(recoveredValue122);
                     break joinrecoveredValue119;
                  }
                  }
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u2018_ = recoveredValue124;
                  
                  break joinrecoveredValue72;
               } else {
                  com.spire.presentation.packages.sprgeja recoveredValue126 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  com.spire.presentation.packages.sprgeja recoveredValue127 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  float recoveredValue128 = ((com.spire.presentation.packages.sprgeja)(recoveredValue127)).spr_u2525__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprgeja)(recoveredValue126)).spr_u2339__u00AC_((float)(recoveredValue128));
                  com.spire.presentation.packages.sprgeja recoveredValue129 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  com.spire.presentation.packages.sprgeja recoveredValue130 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  float recoveredValue131 = ((com.spire.presentation.packages.sprgeja)(recoveredValue130)).spr_u2546__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgeja recoveredValue132 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  float recoveredValue133 = ((com.spire.presentation.packages.sprgeja)(recoveredValue132)).spr_u222B__u00AC_();
                  float recoveredValue134 = (recoveredValue133 / 2.0F);
                  float recoveredValue135 = (recoveredValue131 - recoveredValue134);
                  ((com.spire.presentation.packages.sprgeja)(recoveredValue129)).spr_u25A0__u253F_((float)(recoveredValue135));
                  double recoveredValue139;
                  joinrecoveredValue136: {
            if (recoveredValue66 == 0) {
                     recoveredValue139 = (double)(90.0D);
                     break joinrecoveredValue136;
                  } else {
                     recoveredValue139 = (double)(270.0D);
                     break joinrecoveredValue136;
                  }
                  }
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u2018_ = recoveredValue139;
                  
                  break joinrecoveredValue72;
               }
            }
         } else {
            com.spire.presentation.packages.sprgeja recoveredValue141 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
            float recoveredValue142 = ((com.spire.presentation.packages.sprgeja)(recoveredValue141)).spr_u2525__uFEFF__u2014_();
            double recoveredValue143 = (double)(recoveredValue142);
            int recoveredValue144 = (recoveredValue143 < recoveredValue10 ? -1 : recoveredValue143 == recoveredValue10 ? 0 : 1);
            if (recoveredValue144 > 0) {
               com.spire.presentation.packages.sprgeja recoveredValue145 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               float recoveredValue146 = ((com.spire.presentation.packages.sprgeja)(recoveredValue145)).spr_u222B__u00AC_();
               double recoveredValue147 = (double)(recoveredValue146);
               double recoveredValue148 = -(recoveredValue10);
               int recoveredValue149 = (recoveredValue147 > recoveredValue148 ? 1 : recoveredValue147 == recoveredValue148 ? 0 : -1);
               if (recoveredValue149 < 0) {
                  com.spire.presentation.packages.sprgeja recoveredValue150 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  float recoveredValue151 = ((com.spire.presentation.packages.sprgeja)(recoveredValue150)).spr_u2525__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgeja recoveredValue152 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  float recoveredValue153 = ((com.spire.presentation.packages.sprgeja)(recoveredValue152)).spr_u222B__u00AC_();
                  float recoveredValue154 = (recoveredValue151 / recoveredValue153);
                  double recoveredValue155 = (double)(recoveredValue154);
                  double recoveredValue156 = java.lang.Math.atan((double)(recoveredValue155));
                  double recoveredValue157 = java.lang.Math.toDegrees((double)(recoveredValue156));
                  double recoveredValue158 = recoveredValue157;
                  double recoveredValue164;
                  joinrecoveredValue159: {
            if (recoveredValue54 == 0) {
                     recoveredValue164 = (double)(recoveredValue158);
                     break joinrecoveredValue159;
                  } else {
                     double recoveredValue161 = (180.0D - recoveredValue158);
                     double recoveredValue162 = recoveredValue161;
                     recoveredValue164 = (double)(recoveredValue162);
                     break joinrecoveredValue159;
                  }
                  }
                  double recoveredValue170;
                  joinrecoveredValue165: {
            if (recoveredValue66 == 0) {
                     recoveredValue170 = (double)(recoveredValue164);
                     break joinrecoveredValue165;
                  } else {
                     double recoveredValue167 = (360.0D - recoveredValue164);
                     double recoveredValue168 = recoveredValue167;
                     recoveredValue170 = (double)(recoveredValue168);
                     break joinrecoveredValue165;
                  }
                  }
                  ((com.spire.presentation.packages.sprwuja)(this)).spr_u2018_ = recoveredValue170;
                  
                  break joinrecoveredValue72;
               } else {
                  com.spire.presentation.packages.sprgeja recoveredValue172 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                  float recoveredValue173 = ((com.spire.presentation.packages.sprgeja)(recoveredValue172)).spr_u222B__u00AC_();
                  double recoveredValue174 = (double)(recoveredValue173);
                  int recoveredValue175 = (recoveredValue174 < recoveredValue10 ? -1 : recoveredValue174 == recoveredValue10 ? 0 : 1);
                  if (recoveredValue175 > 0) {
                     com.spire.presentation.packages.sprgeja recoveredValue176 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                     float recoveredValue177 = ((com.spire.presentation.packages.sprgeja)(recoveredValue176)).spr_u2525__uFEFF__u2014_();
                     com.spire.presentation.packages.sprgeja recoveredValue178 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                     float recoveredValue179 = ((com.spire.presentation.packages.sprgeja)(recoveredValue178)).spr_u222B__u00AC_();
                     float recoveredValue180 = (recoveredValue177 / recoveredValue179);
                     double recoveredValue181 = (double)(recoveredValue180);
                     double recoveredValue182 = java.lang.Math.atan((double)(recoveredValue181));
                     double recoveredValue183 = java.lang.Math.toDegrees((double)(recoveredValue182));
                     double recoveredValue184 = recoveredValue183;
                     double recoveredValue190;
                     joinrecoveredValue185: {
               if (recoveredValue54 == 0) {
                        recoveredValue190 = (double)(recoveredValue184);
                        break joinrecoveredValue185;
                     } else {
                        double recoveredValue187 = (180.0D - recoveredValue184);
                        double recoveredValue188 = recoveredValue187;
                        recoveredValue190 = (double)(recoveredValue188);
                        break joinrecoveredValue185;
                     }
                     }
                     double recoveredValue196;
                     joinrecoveredValue191: {
               if (recoveredValue66 == 0) {
                        recoveredValue196 = (double)(recoveredValue190);
                        break joinrecoveredValue191;
                     } else {
                        double recoveredValue193 = (360.0D - recoveredValue190);
                        double recoveredValue194 = recoveredValue193;
                        recoveredValue196 = (double)(recoveredValue194);
                        break joinrecoveredValue191;
                     }
                     }
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u2018_ = recoveredValue196;
                     
                     break joinrecoveredValue72;
                  } else {
                     com.spire.presentation.packages.sprgeja recoveredValue198 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                     com.spire.presentation.packages.sprgeja recoveredValue199 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                     float recoveredValue200 = ((com.spire.presentation.packages.sprgeja)(recoveredValue199)).spr_u2525__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprgeja)(recoveredValue198)).spr_u2339__u00AC_((float)(recoveredValue200));
                     com.spire.presentation.packages.sprgeja recoveredValue201 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                     com.spire.presentation.packages.sprgeja recoveredValue202 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                     float recoveredValue203 = ((com.spire.presentation.packages.sprgeja)(recoveredValue202)).spr_u2546__uFEFF__u2014_();
                     com.spire.presentation.packages.sprgeja recoveredValue204 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
                     float recoveredValue205 = ((com.spire.presentation.packages.sprgeja)(recoveredValue204)).spr_u222B__u00AC_();
                     float recoveredValue206 = (recoveredValue205 / 2.0F);
                     float recoveredValue207 = (recoveredValue203 - recoveredValue206);
                     ((com.spire.presentation.packages.sprgeja)(recoveredValue201)).spr_u25A0__u253F_((float)(recoveredValue207));
                     double recoveredValue211;
                     joinrecoveredValue208: {
               if (recoveredValue66 == 0) {
                        recoveredValue211 = (double)(90.0D);
                        break joinrecoveredValue208;
                     } else {
                        recoveredValue211 = (double)(270.0D);
                        break joinrecoveredValue208;
                     }
                     }
                     ((com.spire.presentation.packages.sprwuja)(this)).spr_u2018_ = recoveredValue211;
                     
                     break joinrecoveredValue72;
                  }
               }
            } else {
               com.spire.presentation.packages.sprgeja recoveredValue213 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               com.spire.presentation.packages.sprgeja recoveredValue214 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               float recoveredValue215 = ((com.spire.presentation.packages.sprgeja)(recoveredValue214)).spr_u222B__u00AC_();
               ((com.spire.presentation.packages.sprgeja)(recoveredValue213)).spr_u2581__u2539_((float)(recoveredValue215));
               com.spire.presentation.packages.sprgeja recoveredValue216 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               com.spire.presentation.packages.sprgeja recoveredValue217 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               float recoveredValue218 = ((com.spire.presentation.packages.sprgeja)(recoveredValue217)).spr_u3181_();
               com.spire.presentation.packages.sprgeja recoveredValue219 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
               float recoveredValue220 = ((com.spire.presentation.packages.sprgeja)(recoveredValue219)).spr_u2525__uFEFF__u2014_();
               float recoveredValue221 = (recoveredValue220 / 2.0F);
               float recoveredValue222 = (recoveredValue218 - recoveredValue221);
               ((com.spire.presentation.packages.sprgeja)(recoveredValue216)).spr_u2514__u253F_((float)(recoveredValue222));
               double recoveredValue226;
               joinrecoveredValue223: {
         if (recoveredValue54 == 0) {
                  recoveredValue226 = (double)(0.0D);
                  break joinrecoveredValue223;
               } else {
                  recoveredValue226 = (double)(180.0D);
                  break joinrecoveredValue223;
               }
               }
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u2018_ = recoveredValue226;
               
               break joinrecoveredValue72;
            }
         }
         }
         com.spire.presentation.packages.sprsuja recoveredValue228 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_;
         com.spire.presentation.packages.sprgeja recoveredValue229 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue230 = ((com.spire.presentation.packages.sprgeja)(recoveredValue229)).spr_u2546__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue228)).spr_u25A0__u253F_((float)(recoveredValue230));
         com.spire.presentation.packages.sprsuja recoveredValue231 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2022_;
         com.spire.presentation.packages.sprgeja recoveredValue232 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue233 = ((com.spire.presentation.packages.sprgeja)(recoveredValue232)).spr_u3181_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue231)).spr_u2514__u253F_((float)(recoveredValue233));
         com.spire.presentation.packages.sprsuja recoveredValue234 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_;
         com.spire.presentation.packages.sprgeja recoveredValue235 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue236 = ((com.spire.presentation.packages.sprgeja)(recoveredValue235)).spr_u2546__uFEFF__u2014_();
         com.spire.presentation.packages.sprgeja recoveredValue237 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue238 = ((com.spire.presentation.packages.sprgeja)(recoveredValue237)).spr_u222B__u00AC_();
         float recoveredValue239 = (recoveredValue236 + recoveredValue238);
         ((com.spire.presentation.packages.sprsuja)(recoveredValue234)).spr_u25A0__u253F_((float)(recoveredValue239));
         com.spire.presentation.packages.sprsuja recoveredValue240 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2019_;
         com.spire.presentation.packages.sprgeja recoveredValue241 = ((com.spire.presentation.packages.sprwuja)(this)).spr_uFE3B_;
         float recoveredValue242 = ((com.spire.presentation.packages.sprgeja)(recoveredValue241)).spr_u3181_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue240)).spr_u2514__u253F_((float)(recoveredValue242));
         this.spr_u2522__u233B__uFEFF__u2014_();
         return;
      }
   }

   private float spr_u2527__u233B__uFEFF__u2014_(float arg0, float arg1, float arg2) {
      double recoveredValue0 = java.lang.Math.sqrt((double)(3.141592653589793D));
      double recoveredValue1 = (2.0D / recoveredValue0);
      float recoveredValue2 = (float)(recoveredValue1);
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = (arg0 - arg2);
      float recoveredValue5 = (recoveredValue4 / arg1);
      float recoveredValue6 = recoveredValue5;
      double recoveredValue7 = (double)(recoveredValue5);
      double recoveredValue8 = java.lang.Math.sqrt((double)(2.0D));
      double recoveredValue9 = (recoveredValue7 / recoveredValue8);
      float recoveredValue10 = (float)(recoveredValue9);
      float recoveredValue11 = recoveredValue10;
      double recoveredValue12 = (double)(recoveredValue10);
      double recoveredValue13 = (double)(recoveredValue11);
      double recoveredValue14 = java.lang.Math.pow((double)(recoveredValue13), (double)(3.0D));
      double recoveredValue15 = (recoveredValue14 / 3.0D);
      double recoveredValue16 = (recoveredValue12 - recoveredValue15);
      double recoveredValue17 = (double)(recoveredValue11);
      double recoveredValue18 = java.lang.Math.pow((double)(recoveredValue17), (double)(5.0D));
      double recoveredValue19 = (recoveredValue18 / 10.0D);
      double recoveredValue20 = (recoveredValue16 + recoveredValue19);
      double recoveredValue21 = (double)(recoveredValue11);
      double recoveredValue22 = java.lang.Math.pow((double)(recoveredValue21), (double)(7.0D));
      double recoveredValue23 = (recoveredValue22 / 42.0D);
      double recoveredValue24 = (recoveredValue20 - recoveredValue23);
      double recoveredValue25 = (double)(recoveredValue11);
      double recoveredValue26 = java.lang.Math.pow((double)(recoveredValue25), (double)(9.0D));
      double recoveredValue27 = (recoveredValue26 / 216.0D);
      double recoveredValue28 = (recoveredValue24 + recoveredValue27);
      double recoveredValue29 = (double)(recoveredValue11);
      double recoveredValue30 = java.lang.Math.pow((double)(recoveredValue29), (double)(11.0D));
      double recoveredValue31 = (recoveredValue30 / 1420.0D);
      double recoveredValue32 = (recoveredValue28 - recoveredValue31);
      float recoveredValue33 = (float)(recoveredValue32);
      float recoveredValue34 = recoveredValue33;
      float recoveredValue35 = (recoveredValue3 * recoveredValue34);
      return (float)(recoveredValue35);
   }

   private void spr_u2522__u233B__uFEFF__u2014_() {
      java.awt.geom.Point2D[] recoveredValue0 = new java.awt.geom.Point2D[3];
      java.awt.geom.Point2D.Double recoveredValue2 = new java.awt.geom.Point2D.Double((double)(0.0D), (double)(0.0D));
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue2;
      java.awt.geom.Point2D.Double recoveredValue4 = new java.awt.geom.Point2D.Double((double)(0.0D), (double)(0.0D));
      ((java.lang.Object[])(recoveredValue0))[1] = recoveredValue4;
      java.awt.geom.Point2D.Double recoveredValue6 = new java.awt.geom.Point2D.Double((double)(0.0D), (double)(0.0D));
      ((java.lang.Object[])(recoveredValue0))[2] = recoveredValue6;
      java.awt.geom.Point2D[] recoveredValue7 = recoveredValue0;
      java.awt.geom.Rectangle2D.Double recoveredValue21 = new java.awt.geom.Rectangle2D.Double((double)(((double)((((com.spire.presentation.packages.sprgeja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2534__u2026_()))).spr_u2546__uFEFF__u2014_())))), (double)(((double)((((com.spire.presentation.packages.sprgeja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2534__u2026_()))).spr_u3181_())))), (double)(((double)((((com.spire.presentation.packages.sprgeja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2534__u2026_()))).spr_u222B__u00AC_())))), (double)(((double)((((com.spire.presentation.packages.sprgeja)((((com.spire.presentation.packages.sprwuja)(this)).spr_u2534__u2026_()))).spr_u2525__uFEFF__u2014_())))));
      java.awt.geom.Rectangle2D.Double recoveredValue22 = recoveredValue21;
      double recoveredValue23 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u2018_;
      double recoveredValue24 = java.lang.Math.toRadians((double)(recoveredValue23));
      double recoveredValue25 = recoveredValue24;
      double recoveredValue26 = java.lang.Math.cos((double)(recoveredValue24));
      double recoveredValue27 = recoveredValue26;
      double recoveredValue28 = java.lang.Math.sin((double)(recoveredValue25));
      double recoveredValue29 = recoveredValue28;
      double recoveredValue30 = java.lang.Math.abs((double)(recoveredValue27));
      double recoveredValue31 = recoveredValue30;
      double recoveredValue32 = java.lang.Math.abs((double)(recoveredValue29));
      double recoveredValue33 = recoveredValue32;
      double recoveredValue34 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
      double recoveredValue35 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
      double recoveredValue36 = (recoveredValue35 / 2.0D);
      double recoveredValue37 = (recoveredValue34 + recoveredValue36);
      double recoveredValue38 = recoveredValue37;
      double recoveredValue39 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
      double recoveredValue40 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
      double recoveredValue41 = (recoveredValue40 / 2.0D);
      double recoveredValue42 = (recoveredValue39 + recoveredValue41);
      double recoveredValue43 = recoveredValue42;
      double recoveredValue44 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
      double recoveredValue45 = (recoveredValue31 * recoveredValue44);
      double recoveredValue46 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
      double recoveredValue47 = (recoveredValue33 * recoveredValue46);
      double recoveredValue48 = (recoveredValue45 + recoveredValue47);
      double recoveredValue49 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
      double recoveredValue50 = (recoveredValue48 / recoveredValue49);
      double recoveredValue51 = recoveredValue50;
      double recoveredValue52 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
      double recoveredValue53 = (recoveredValue33 * recoveredValue52);
      double recoveredValue54 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
      double recoveredValue55 = (recoveredValue31 * recoveredValue54);
      double recoveredValue56 = (recoveredValue53 + recoveredValue55);
      double recoveredValue57 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
      double recoveredValue58 = (recoveredValue56 / recoveredValue57);
      double recoveredValue59 = recoveredValue58;
      com.spire.presentation.packages.sprfqja recoveredValue60 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u203B__u2122_();
      java.awt.geom.AffineTransform recoveredValue61 = ((com.spire.presentation.packages.sprfqja)(recoveredValue60)).spr_u21A0__u00AC_();
      java.awt.geom.AffineTransform recoveredValue62 = recoveredValue61;
      ((java.awt.geom.AffineTransform)(recoveredValue62)).translate((double)(recoveredValue38), (double)(recoveredValue43));
      ((java.awt.geom.AffineTransform)(recoveredValue62)).rotate((double)(recoveredValue25));
      ((java.awt.geom.AffineTransform)(recoveredValue62)).scale((double)(recoveredValue51), (double)(recoveredValue59));
      double recoveredValue63 = -(recoveredValue38);
      double recoveredValue64 = -(recoveredValue43);
      ((java.awt.geom.AffineTransform)(recoveredValue62)).translate((double)(recoveredValue63), (double)(recoveredValue64));
      com.spire.presentation.packages.sprfqja recoveredValue66 = new com.spire.presentation.packages.sprfqja((java.awt.geom.AffineTransform)(recoveredValue62));
      ((com.spire.presentation.packages.sprwuja)(this)).spr_u2521__u2122_((com.spire.presentation.packages.sprfqja)(recoveredValue66));
      boolean recoveredValue67 = ((com.spire.presentation.packages.sprwuja)(this)).spr_u00A9_;
      joinrecoveredValue68: {
if ((recoveredValue67 ? 1 : 0) == 0) {
         
         break joinrecoveredValue68;
      } else {
         boolean recoveredValue70 = com.spire.presentation.packages.sprycga.spr_u2476__u2046__uFEFF__u2014_((double)(recoveredValue27));
         if ((recoveredValue70 ? 1 : 0) != 0) {
            
            break joinrecoveredValue68;
         } else {
            boolean recoveredValue72 = com.spire.presentation.packages.sprycga.spr_u2476__u2046__uFEFF__u2014_((double)(recoveredValue29));
            if ((recoveredValue72 ? 1 : 0) != 0) {
               
               break joinrecoveredValue68;
            } else {
               double recoveredValue74 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
               double recoveredValue75 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
               double recoveredValue76 = (recoveredValue74 + recoveredValue75);
               double recoveredValue77 = recoveredValue76;
               double recoveredValue78 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
               double recoveredValue79 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
               double recoveredValue80 = (recoveredValue78 + recoveredValue79);
               double recoveredValue81 = recoveredValue80;
               java.awt.geom.Point2D recoveredValue82 = recoveredValue7[0];
               double recoveredValue83 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
               double recoveredValue84 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
               ((java.awt.geom.Point2D)(recoveredValue82)).setLocation((double)(recoveredValue83), (double)(recoveredValue84));
               java.awt.geom.Point2D recoveredValue85 = recoveredValue7[1];
               double recoveredValue86 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
               ((java.awt.geom.Point2D)(recoveredValue85)).setLocation((double)(recoveredValue77), (double)(recoveredValue86));
               java.awt.geom.Point2D recoveredValue87 = recoveredValue7[2];
               double recoveredValue88 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
               ((java.awt.geom.Point2D)(recoveredValue87)).setLocation((double)(recoveredValue88), (double)(recoveredValue81));
               com.spire.presentation.packages.sprycga.spr_u25A6__u2046__uFEFF__u2014_((java.awt.geom.AffineTransform)(recoveredValue62), (java.awt.geom.Point2D[])(recoveredValue7));
               int recoveredValue89 = (recoveredValue29 > 0.0D ? 1 : recoveredValue29 == 0.0D ? 0 : -1);
               double recoveredValue642;
               joinrecoveredValue90: {
         if (recoveredValue89 <= 0) {
                  int recoveredValue91 = (recoveredValue29 > 0.0D ? 1 : recoveredValue29 == 0.0D ? 0 : -1);
                  if (recoveredValue91 <= 0) {
                     int recoveredValue92 = (recoveredValue29 < 0.0D ? -1 : recoveredValue29 == 0.0D ? 0 : 1);
                     if (recoveredValue92 >= 0) {
                        double recoveredValue93 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                        double recoveredValue94 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                        double recoveredValue95 = (recoveredValue93 / recoveredValue94);
                        double recoveredValue96 = (recoveredValue25 - 4.71238898038469D);
                        double recoveredValue97 = java.lang.Math.tan((double)(recoveredValue96));
                        double recoveredValue98 = (recoveredValue95 * recoveredValue97);
                        double recoveredValue99 = (-1.0D / recoveredValue98);
                        double recoveredValue100 = recoveredValue99;
                        java.awt.geom.Point2D recoveredValue101 = recoveredValue7[0];
                        java.awt.geom.Point2D recoveredValue102 = recoveredValue7[0];
                        double recoveredValue103 = ((java.awt.geom.Point2D)(recoveredValue102)).getY();
                        double recoveredValue104 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                        double recoveredValue105 = (recoveredValue103 - recoveredValue104);
                        double recoveredValue106 = (recoveredValue105 / recoveredValue100);
                        double recoveredValue107 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                        double recoveredValue108 = (recoveredValue106 + recoveredValue107);
                        java.awt.geom.Point2D recoveredValue109 = recoveredValue7[0];
                        double recoveredValue110 = ((java.awt.geom.Point2D)(recoveredValue109)).getY();
                        ((java.awt.geom.Point2D)(recoveredValue101)).setLocation((double)(recoveredValue108), (double)(recoveredValue110));
                        java.awt.geom.Point2D recoveredValue111 = recoveredValue7[1];
                        java.awt.geom.Point2D recoveredValue112 = recoveredValue7[1];
                        double recoveredValue113 = ((java.awt.geom.Point2D)(recoveredValue112)).getX();
                        java.awt.geom.Point2D recoveredValue114 = recoveredValue7[1];
                        double recoveredValue115 = ((java.awt.geom.Point2D)(recoveredValue114)).getX();
                        double recoveredValue116 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                        double recoveredValue117 = (recoveredValue115 - recoveredValue116);
                        double recoveredValue118 = (recoveredValue100 * recoveredValue117);
                        double recoveredValue119 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                        double recoveredValue120 = (recoveredValue118 + recoveredValue119);
                        ((java.awt.geom.Point2D)(recoveredValue111)).setLocation((double)(recoveredValue113), (double)(recoveredValue120));
                        java.awt.geom.Point2D recoveredValue121 = recoveredValue7[2];
                        java.awt.geom.Point2D recoveredValue122 = recoveredValue7[2];
                        double recoveredValue123 = ((java.awt.geom.Point2D)(recoveredValue122)).getX();
                        java.awt.geom.Point2D recoveredValue124 = recoveredValue7[2];
                        double recoveredValue125 = ((java.awt.geom.Point2D)(recoveredValue124)).getX();
                        double recoveredValue126 = (recoveredValue125 - recoveredValue77);
                        double recoveredValue127 = (recoveredValue100 * recoveredValue126);
                        double recoveredValue128 = (recoveredValue127 + recoveredValue81);
                        ((java.awt.geom.Point2D)(recoveredValue121)).setLocation((double)(recoveredValue123), (double)(recoveredValue128));
                        recoveredValue642 = (double)(recoveredValue100);
                        break joinrecoveredValue90;
                     } else {
                        int recoveredValue130 = (recoveredValue27 < 0.0D ? -1 : recoveredValue27 == 0.0D ? 0 : 1);
                        if (recoveredValue130 >= 0) {
                           double recoveredValue131 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                           double recoveredValue132 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                           double recoveredValue133 = (recoveredValue131 / recoveredValue132);
                           double recoveredValue134 = (recoveredValue25 - 4.71238898038469D);
                           double recoveredValue135 = java.lang.Math.tan((double)(recoveredValue134));
                           double recoveredValue136 = (recoveredValue133 * recoveredValue135);
                           double recoveredValue137 = (-1.0D / recoveredValue136);
                           double recoveredValue138 = recoveredValue137;
                           java.awt.geom.Point2D recoveredValue139 = recoveredValue7[0];
                           java.awt.geom.Point2D recoveredValue140 = recoveredValue7[0];
                           double recoveredValue141 = ((java.awt.geom.Point2D)(recoveredValue140)).getY();
                           double recoveredValue142 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                           double recoveredValue143 = (recoveredValue141 - recoveredValue142);
                           double recoveredValue144 = (recoveredValue143 / recoveredValue138);
                           double recoveredValue145 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                           double recoveredValue146 = (recoveredValue144 + recoveredValue145);
                           java.awt.geom.Point2D recoveredValue147 = recoveredValue7[0];
                           double recoveredValue148 = ((java.awt.geom.Point2D)(recoveredValue147)).getY();
                           ((java.awt.geom.Point2D)(recoveredValue139)).setLocation((double)(recoveredValue146), (double)(recoveredValue148));
                           java.awt.geom.Point2D recoveredValue149 = recoveredValue7[1];
                           java.awt.geom.Point2D recoveredValue150 = recoveredValue7[1];
                           double recoveredValue151 = ((java.awt.geom.Point2D)(recoveredValue150)).getX();
                           java.awt.geom.Point2D recoveredValue152 = recoveredValue7[1];
                           double recoveredValue153 = ((java.awt.geom.Point2D)(recoveredValue152)).getX();
                           double recoveredValue154 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                           double recoveredValue155 = (recoveredValue153 - recoveredValue154);
                           double recoveredValue156 = (recoveredValue138 * recoveredValue155);
                           double recoveredValue157 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                           double recoveredValue158 = (recoveredValue156 + recoveredValue157);
                           ((java.awt.geom.Point2D)(recoveredValue149)).setLocation((double)(recoveredValue151), (double)(recoveredValue158));
                           java.awt.geom.Point2D recoveredValue159 = recoveredValue7[2];
                           java.awt.geom.Point2D recoveredValue160 = recoveredValue7[2];
                           double recoveredValue161 = ((java.awt.geom.Point2D)(recoveredValue160)).getX();
                           java.awt.geom.Point2D recoveredValue162 = recoveredValue7[2];
                           double recoveredValue163 = ((java.awt.geom.Point2D)(recoveredValue162)).getX();
                           double recoveredValue164 = (recoveredValue163 - recoveredValue77);
                           double recoveredValue165 = (recoveredValue138 * recoveredValue164);
                           double recoveredValue166 = (recoveredValue165 + recoveredValue81);
                           ((java.awt.geom.Point2D)(recoveredValue159)).setLocation((double)(recoveredValue161), (double)(recoveredValue166));
                           recoveredValue642 = (double)(recoveredValue138);
                           break joinrecoveredValue90;
                        } else {
                           double recoveredValue168 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                           double recoveredValue169 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                           double recoveredValue170 = (recoveredValue168 / recoveredValue169);
                           double recoveredValue171 = java.lang.Math.tan((double)(recoveredValue25));
                           double recoveredValue172 = (recoveredValue170 * recoveredValue171);
                           double recoveredValue173 = (-1.0D / recoveredValue172);
                           double recoveredValue174 = recoveredValue173;
                           java.awt.geom.Point2D recoveredValue175 = recoveredValue7[0];
                           java.awt.geom.Point2D recoveredValue176 = recoveredValue7[0];
                           double recoveredValue177 = ((java.awt.geom.Point2D)(recoveredValue176)).getX();
                           java.awt.geom.Point2D recoveredValue178 = recoveredValue7[0];
                           double recoveredValue179 = ((java.awt.geom.Point2D)(recoveredValue178)).getX();
                           double recoveredValue180 = (recoveredValue179 - recoveredValue77);
                           double recoveredValue181 = (recoveredValue174 * recoveredValue180);
                           double recoveredValue182 = (recoveredValue181 + recoveredValue81);
                           ((java.awt.geom.Point2D)(recoveredValue175)).setLocation((double)(recoveredValue177), (double)(recoveredValue182));
                           java.awt.geom.Point2D recoveredValue183 = recoveredValue7[1];
                           java.awt.geom.Point2D recoveredValue184 = recoveredValue7[1];
                           double recoveredValue185 = ((java.awt.geom.Point2D)(recoveredValue184)).getY();
                           double recoveredValue186 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                           double recoveredValue187 = (recoveredValue185 - recoveredValue186);
                           double recoveredValue188 = (recoveredValue187 / recoveredValue174);
                           double recoveredValue189 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                           double recoveredValue190 = (recoveredValue188 + recoveredValue189);
                           java.awt.geom.Point2D recoveredValue191 = recoveredValue7[1];
                           double recoveredValue192 = ((java.awt.geom.Point2D)(recoveredValue191)).getY();
                           ((java.awt.geom.Point2D)(recoveredValue183)).setLocation((double)(recoveredValue190), (double)(recoveredValue192));
                           java.awt.geom.Point2D recoveredValue193 = recoveredValue7[2];
                           java.awt.geom.Point2D recoveredValue194 = recoveredValue7[2];
                           double recoveredValue195 = ((java.awt.geom.Point2D)(recoveredValue194)).getY();
                           double recoveredValue196 = (recoveredValue195 - recoveredValue81);
                           double recoveredValue197 = (recoveredValue196 / recoveredValue174);
                           double recoveredValue198 = (recoveredValue197 + recoveredValue77);
                           java.awt.geom.Point2D recoveredValue199 = recoveredValue7[2];
                           double recoveredValue200 = ((java.awt.geom.Point2D)(recoveredValue199)).getY();
                           ((java.awt.geom.Point2D)(recoveredValue193)).setLocation((double)(recoveredValue198), (double)(recoveredValue200));
                           recoveredValue642 = (double)(recoveredValue174);
                           break joinrecoveredValue90;
                        }
                     }
                  } else {
                     int recoveredValue202 = (recoveredValue27 < 0.0D ? -1 : recoveredValue27 == 0.0D ? 0 : 1);
                     if (recoveredValue202 >= 0) {
                        int recoveredValue203 = (recoveredValue29 < 0.0D ? -1 : recoveredValue29 == 0.0D ? 0 : 1);
                        if (recoveredValue203 >= 0) {
                           double recoveredValue204 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                           double recoveredValue205 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                           double recoveredValue206 = (recoveredValue204 / recoveredValue205);
                           double recoveredValue207 = (recoveredValue25 - 4.71238898038469D);
                           double recoveredValue208 = java.lang.Math.tan((double)(recoveredValue207));
                           double recoveredValue209 = (recoveredValue206 * recoveredValue208);
                           double recoveredValue210 = (-1.0D / recoveredValue209);
                           double recoveredValue211 = recoveredValue210;
                           java.awt.geom.Point2D recoveredValue212 = recoveredValue7[0];
                           java.awt.geom.Point2D recoveredValue213 = recoveredValue7[0];
                           double recoveredValue214 = ((java.awt.geom.Point2D)(recoveredValue213)).getY();
                           double recoveredValue215 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                           double recoveredValue216 = (recoveredValue214 - recoveredValue215);
                           double recoveredValue217 = (recoveredValue216 / recoveredValue211);
                           double recoveredValue218 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                           double recoveredValue219 = (recoveredValue217 + recoveredValue218);
                           java.awt.geom.Point2D recoveredValue220 = recoveredValue7[0];
                           double recoveredValue221 = ((java.awt.geom.Point2D)(recoveredValue220)).getY();
                           ((java.awt.geom.Point2D)(recoveredValue212)).setLocation((double)(recoveredValue219), (double)(recoveredValue221));
                           java.awt.geom.Point2D recoveredValue222 = recoveredValue7[1];
                           java.awt.geom.Point2D recoveredValue223 = recoveredValue7[1];
                           double recoveredValue224 = ((java.awt.geom.Point2D)(recoveredValue223)).getX();
                           java.awt.geom.Point2D recoveredValue225 = recoveredValue7[1];
                           double recoveredValue226 = ((java.awt.geom.Point2D)(recoveredValue225)).getX();
                           double recoveredValue227 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                           double recoveredValue228 = (recoveredValue226 - recoveredValue227);
                           double recoveredValue229 = (recoveredValue211 * recoveredValue228);
                           double recoveredValue230 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                           double recoveredValue231 = (recoveredValue229 + recoveredValue230);
                           ((java.awt.geom.Point2D)(recoveredValue222)).setLocation((double)(recoveredValue224), (double)(recoveredValue231));
                           java.awt.geom.Point2D recoveredValue232 = recoveredValue7[2];
                           java.awt.geom.Point2D recoveredValue233 = recoveredValue7[2];
                           double recoveredValue234 = ((java.awt.geom.Point2D)(recoveredValue233)).getX();
                           java.awt.geom.Point2D recoveredValue235 = recoveredValue7[2];
                           double recoveredValue236 = ((java.awt.geom.Point2D)(recoveredValue235)).getX();
                           double recoveredValue237 = (recoveredValue236 - recoveredValue77);
                           double recoveredValue238 = (recoveredValue211 * recoveredValue237);
                           double recoveredValue239 = (recoveredValue238 + recoveredValue81);
                           ((java.awt.geom.Point2D)(recoveredValue232)).setLocation((double)(recoveredValue234), (double)(recoveredValue239));
                           recoveredValue642 = (double)(recoveredValue211);
                           break joinrecoveredValue90;
                        } else {
                           int recoveredValue241 = (recoveredValue27 < 0.0D ? -1 : recoveredValue27 == 0.0D ? 0 : 1);
                           if (recoveredValue241 >= 0) {
                              double recoveredValue242 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                              double recoveredValue243 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                              double recoveredValue244 = (recoveredValue242 / recoveredValue243);
                              double recoveredValue245 = (recoveredValue25 - 4.71238898038469D);
                              double recoveredValue246 = java.lang.Math.tan((double)(recoveredValue245));
                              double recoveredValue247 = (recoveredValue244 * recoveredValue246);
                              double recoveredValue248 = (-1.0D / recoveredValue247);
                              double recoveredValue249 = recoveredValue248;
                              java.awt.geom.Point2D recoveredValue250 = recoveredValue7[0];
                              java.awt.geom.Point2D recoveredValue251 = recoveredValue7[0];
                              double recoveredValue252 = ((java.awt.geom.Point2D)(recoveredValue251)).getY();
                              double recoveredValue253 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                              double recoveredValue254 = (recoveredValue252 - recoveredValue253);
                              double recoveredValue255 = (recoveredValue254 / recoveredValue249);
                              double recoveredValue256 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                              double recoveredValue257 = (recoveredValue255 + recoveredValue256);
                              java.awt.geom.Point2D recoveredValue258 = recoveredValue7[0];
                              double recoveredValue259 = ((java.awt.geom.Point2D)(recoveredValue258)).getY();
                              ((java.awt.geom.Point2D)(recoveredValue250)).setLocation((double)(recoveredValue257), (double)(recoveredValue259));
                              java.awt.geom.Point2D recoveredValue260 = recoveredValue7[1];
                              java.awt.geom.Point2D recoveredValue261 = recoveredValue7[1];
                              double recoveredValue262 = ((java.awt.geom.Point2D)(recoveredValue261)).getX();
                              java.awt.geom.Point2D recoveredValue263 = recoveredValue7[1];
                              double recoveredValue264 = ((java.awt.geom.Point2D)(recoveredValue263)).getX();
                              double recoveredValue265 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                              double recoveredValue266 = (recoveredValue264 - recoveredValue265);
                              double recoveredValue267 = (recoveredValue249 * recoveredValue266);
                              double recoveredValue268 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                              double recoveredValue269 = (recoveredValue267 + recoveredValue268);
                              ((java.awt.geom.Point2D)(recoveredValue260)).setLocation((double)(recoveredValue262), (double)(recoveredValue269));
                              java.awt.geom.Point2D recoveredValue270 = recoveredValue7[2];
                              java.awt.geom.Point2D recoveredValue271 = recoveredValue7[2];
                              double recoveredValue272 = ((java.awt.geom.Point2D)(recoveredValue271)).getX();
                              java.awt.geom.Point2D recoveredValue273 = recoveredValue7[2];
                              double recoveredValue274 = ((java.awt.geom.Point2D)(recoveredValue273)).getX();
                              double recoveredValue275 = (recoveredValue274 - recoveredValue77);
                              double recoveredValue276 = (recoveredValue249 * recoveredValue275);
                              double recoveredValue277 = (recoveredValue276 + recoveredValue81);
                              ((java.awt.geom.Point2D)(recoveredValue270)).setLocation((double)(recoveredValue272), (double)(recoveredValue277));
                              recoveredValue642 = (double)(recoveredValue249);
                              break joinrecoveredValue90;
                           } else {
                              double recoveredValue279 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                              double recoveredValue280 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                              double recoveredValue281 = (recoveredValue279 / recoveredValue280);
                              double recoveredValue282 = java.lang.Math.tan((double)(recoveredValue25));
                              double recoveredValue283 = (recoveredValue281 * recoveredValue282);
                              double recoveredValue284 = (-1.0D / recoveredValue283);
                              double recoveredValue285 = recoveredValue284;
                              java.awt.geom.Point2D recoveredValue286 = recoveredValue7[0];
                              java.awt.geom.Point2D recoveredValue287 = recoveredValue7[0];
                              double recoveredValue288 = ((java.awt.geom.Point2D)(recoveredValue287)).getX();
                              java.awt.geom.Point2D recoveredValue289 = recoveredValue7[0];
                              double recoveredValue290 = ((java.awt.geom.Point2D)(recoveredValue289)).getX();
                              double recoveredValue291 = (recoveredValue290 - recoveredValue77);
                              double recoveredValue292 = (recoveredValue285 * recoveredValue291);
                              double recoveredValue293 = (recoveredValue292 + recoveredValue81);
                              ((java.awt.geom.Point2D)(recoveredValue286)).setLocation((double)(recoveredValue288), (double)(recoveredValue293));
                              java.awt.geom.Point2D recoveredValue294 = recoveredValue7[1];
                              java.awt.geom.Point2D recoveredValue295 = recoveredValue7[1];
                              double recoveredValue296 = ((java.awt.geom.Point2D)(recoveredValue295)).getY();
                              double recoveredValue297 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                              double recoveredValue298 = (recoveredValue296 - recoveredValue297);
                              double recoveredValue299 = (recoveredValue298 / recoveredValue285);
                              double recoveredValue300 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                              double recoveredValue301 = (recoveredValue299 + recoveredValue300);
                              java.awt.geom.Point2D recoveredValue302 = recoveredValue7[1];
                              double recoveredValue303 = ((java.awt.geom.Point2D)(recoveredValue302)).getY();
                              ((java.awt.geom.Point2D)(recoveredValue294)).setLocation((double)(recoveredValue301), (double)(recoveredValue303));
                              java.awt.geom.Point2D recoveredValue304 = recoveredValue7[2];
                              java.awt.geom.Point2D recoveredValue305 = recoveredValue7[2];
                              double recoveredValue306 = ((java.awt.geom.Point2D)(recoveredValue305)).getY();
                              double recoveredValue307 = (recoveredValue306 - recoveredValue81);
                              double recoveredValue308 = (recoveredValue307 / recoveredValue285);
                              double recoveredValue309 = (recoveredValue308 + recoveredValue77);
                              java.awt.geom.Point2D recoveredValue310 = recoveredValue7[2];
                              double recoveredValue311 = ((java.awt.geom.Point2D)(recoveredValue310)).getY();
                              ((java.awt.geom.Point2D)(recoveredValue304)).setLocation((double)(recoveredValue309), (double)(recoveredValue311));
                              recoveredValue642 = (double)(recoveredValue285);
                              break joinrecoveredValue90;
                           }
                        }
                     } else {
                        double recoveredValue313 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                        double recoveredValue314 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                        double recoveredValue315 = (recoveredValue313 / recoveredValue314);
                        double recoveredValue316 = (recoveredValue25 - 1.5707963267948966D);
                        double recoveredValue317 = java.lang.Math.tan((double)(recoveredValue316));
                        double recoveredValue318 = (recoveredValue315 * recoveredValue317);
                        double recoveredValue319 = (-1.0D / recoveredValue318);
                        double recoveredValue320 = recoveredValue319;
                        java.awt.geom.Point2D recoveredValue321 = recoveredValue7[0];
                        java.awt.geom.Point2D recoveredValue322 = recoveredValue7[0];
                        double recoveredValue323 = ((java.awt.geom.Point2D)(recoveredValue322)).getY();
                        double recoveredValue324 = (recoveredValue323 - recoveredValue81);
                        double recoveredValue325 = (recoveredValue324 / recoveredValue320);
                        double recoveredValue326 = (recoveredValue325 + recoveredValue77);
                        java.awt.geom.Point2D recoveredValue327 = recoveredValue7[0];
                        double recoveredValue328 = ((java.awt.geom.Point2D)(recoveredValue327)).getY();
                        ((java.awt.geom.Point2D)(recoveredValue321)).setLocation((double)(recoveredValue326), (double)(recoveredValue328));
                        java.awt.geom.Point2D recoveredValue329 = recoveredValue7[1];
                        java.awt.geom.Point2D recoveredValue330 = recoveredValue7[1];
                        double recoveredValue331 = ((java.awt.geom.Point2D)(recoveredValue330)).getX();
                        java.awt.geom.Point2D recoveredValue332 = recoveredValue7[1];
                        double recoveredValue333 = ((java.awt.geom.Point2D)(recoveredValue332)).getX();
                        double recoveredValue334 = (recoveredValue333 - recoveredValue77);
                        double recoveredValue335 = (recoveredValue320 * recoveredValue334);
                        double recoveredValue336 = (recoveredValue335 + recoveredValue81);
                        ((java.awt.geom.Point2D)(recoveredValue329)).setLocation((double)(recoveredValue331), (double)(recoveredValue336));
                        java.awt.geom.Point2D recoveredValue337 = recoveredValue7[2];
                        java.awt.geom.Point2D recoveredValue338 = recoveredValue7[2];
                        double recoveredValue339 = ((java.awt.geom.Point2D)(recoveredValue338)).getX();
                        java.awt.geom.Point2D recoveredValue340 = recoveredValue7[2];
                        double recoveredValue341 = ((java.awt.geom.Point2D)(recoveredValue340)).getX();
                        double recoveredValue342 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                        double recoveredValue343 = (recoveredValue341 - recoveredValue342);
                        double recoveredValue344 = (recoveredValue320 * recoveredValue343);
                        double recoveredValue345 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                        double recoveredValue346 = (recoveredValue344 + recoveredValue345);
                        ((java.awt.geom.Point2D)(recoveredValue337)).setLocation((double)(recoveredValue339), (double)(recoveredValue346));
                        recoveredValue642 = (double)(recoveredValue320);
                        break joinrecoveredValue90;
                     }
                  }
               } else {
                  int recoveredValue348 = (recoveredValue27 > 0.0D ? 1 : recoveredValue27 == 0.0D ? 0 : -1);
                  if (recoveredValue348 <= 0) {
                     int recoveredValue349 = (recoveredValue29 > 0.0D ? 1 : recoveredValue29 == 0.0D ? 0 : -1);
                     if (recoveredValue349 <= 0) {
                        int recoveredValue350 = (recoveredValue29 < 0.0D ? -1 : recoveredValue29 == 0.0D ? 0 : 1);
                        if (recoveredValue350 >= 0) {
                           double recoveredValue351 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                           double recoveredValue352 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                           double recoveredValue353 = (recoveredValue351 / recoveredValue352);
                           double recoveredValue354 = (recoveredValue25 - 4.71238898038469D);
                           double recoveredValue355 = java.lang.Math.tan((double)(recoveredValue354));
                           double recoveredValue356 = (recoveredValue353 * recoveredValue355);
                           double recoveredValue357 = (-1.0D / recoveredValue356);
                           double recoveredValue358 = recoveredValue357;
                           java.awt.geom.Point2D recoveredValue359 = recoveredValue7[0];
                           java.awt.geom.Point2D recoveredValue360 = recoveredValue7[0];
                           double recoveredValue361 = ((java.awt.geom.Point2D)(recoveredValue360)).getY();
                           double recoveredValue362 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                           double recoveredValue363 = (recoveredValue361 - recoveredValue362);
                           double recoveredValue364 = (recoveredValue363 / recoveredValue358);
                           double recoveredValue365 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                           double recoveredValue366 = (recoveredValue364 + recoveredValue365);
                           java.awt.geom.Point2D recoveredValue367 = recoveredValue7[0];
                           double recoveredValue368 = ((java.awt.geom.Point2D)(recoveredValue367)).getY();
                           ((java.awt.geom.Point2D)(recoveredValue359)).setLocation((double)(recoveredValue366), (double)(recoveredValue368));
                           java.awt.geom.Point2D recoveredValue369 = recoveredValue7[1];
                           java.awt.geom.Point2D recoveredValue370 = recoveredValue7[1];
                           double recoveredValue371 = ((java.awt.geom.Point2D)(recoveredValue370)).getX();
                           java.awt.geom.Point2D recoveredValue372 = recoveredValue7[1];
                           double recoveredValue373 = ((java.awt.geom.Point2D)(recoveredValue372)).getX();
                           double recoveredValue374 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                           double recoveredValue375 = (recoveredValue373 - recoveredValue374);
                           double recoveredValue376 = (recoveredValue358 * recoveredValue375);
                           double recoveredValue377 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                           double recoveredValue378 = (recoveredValue376 + recoveredValue377);
                           ((java.awt.geom.Point2D)(recoveredValue369)).setLocation((double)(recoveredValue371), (double)(recoveredValue378));
                           java.awt.geom.Point2D recoveredValue379 = recoveredValue7[2];
                           java.awt.geom.Point2D recoveredValue380 = recoveredValue7[2];
                           double recoveredValue381 = ((java.awt.geom.Point2D)(recoveredValue380)).getX();
                           java.awt.geom.Point2D recoveredValue382 = recoveredValue7[2];
                           double recoveredValue383 = ((java.awt.geom.Point2D)(recoveredValue382)).getX();
                           double recoveredValue384 = (recoveredValue383 - recoveredValue77);
                           double recoveredValue385 = (recoveredValue358 * recoveredValue384);
                           double recoveredValue386 = (recoveredValue385 + recoveredValue81);
                           ((java.awt.geom.Point2D)(recoveredValue379)).setLocation((double)(recoveredValue381), (double)(recoveredValue386));
                           recoveredValue642 = (double)(recoveredValue358);
                           break joinrecoveredValue90;
                        } else {
                           int recoveredValue388 = (recoveredValue27 < 0.0D ? -1 : recoveredValue27 == 0.0D ? 0 : 1);
                           if (recoveredValue388 >= 0) {
                              double recoveredValue389 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                              double recoveredValue390 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                              double recoveredValue391 = (recoveredValue389 / recoveredValue390);
                              double recoveredValue392 = (recoveredValue25 - 4.71238898038469D);
                              double recoveredValue393 = java.lang.Math.tan((double)(recoveredValue392));
                              double recoveredValue394 = (recoveredValue391 * recoveredValue393);
                              double recoveredValue395 = (-1.0D / recoveredValue394);
                              double recoveredValue396 = recoveredValue395;
                              java.awt.geom.Point2D recoveredValue397 = recoveredValue7[0];
                              java.awt.geom.Point2D recoveredValue398 = recoveredValue7[0];
                              double recoveredValue399 = ((java.awt.geom.Point2D)(recoveredValue398)).getY();
                              double recoveredValue400 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                              double recoveredValue401 = (recoveredValue399 - recoveredValue400);
                              double recoveredValue402 = (recoveredValue401 / recoveredValue396);
                              double recoveredValue403 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                              double recoveredValue404 = (recoveredValue402 + recoveredValue403);
                              java.awt.geom.Point2D recoveredValue405 = recoveredValue7[0];
                              double recoveredValue406 = ((java.awt.geom.Point2D)(recoveredValue405)).getY();
                              ((java.awt.geom.Point2D)(recoveredValue397)).setLocation((double)(recoveredValue404), (double)(recoveredValue406));
                              java.awt.geom.Point2D recoveredValue407 = recoveredValue7[1];
                              java.awt.geom.Point2D recoveredValue408 = recoveredValue7[1];
                              double recoveredValue409 = ((java.awt.geom.Point2D)(recoveredValue408)).getX();
                              java.awt.geom.Point2D recoveredValue410 = recoveredValue7[1];
                              double recoveredValue411 = ((java.awt.geom.Point2D)(recoveredValue410)).getX();
                              double recoveredValue412 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                              double recoveredValue413 = (recoveredValue411 - recoveredValue412);
                              double recoveredValue414 = (recoveredValue396 * recoveredValue413);
                              double recoveredValue415 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                              double recoveredValue416 = (recoveredValue414 + recoveredValue415);
                              ((java.awt.geom.Point2D)(recoveredValue407)).setLocation((double)(recoveredValue409), (double)(recoveredValue416));
                              java.awt.geom.Point2D recoveredValue417 = recoveredValue7[2];
                              java.awt.geom.Point2D recoveredValue418 = recoveredValue7[2];
                              double recoveredValue419 = ((java.awt.geom.Point2D)(recoveredValue418)).getX();
                              java.awt.geom.Point2D recoveredValue420 = recoveredValue7[2];
                              double recoveredValue421 = ((java.awt.geom.Point2D)(recoveredValue420)).getX();
                              double recoveredValue422 = (recoveredValue421 - recoveredValue77);
                              double recoveredValue423 = (recoveredValue396 * recoveredValue422);
                              double recoveredValue424 = (recoveredValue423 + recoveredValue81);
                              ((java.awt.geom.Point2D)(recoveredValue417)).setLocation((double)(recoveredValue419), (double)(recoveredValue424));
                              recoveredValue642 = (double)(recoveredValue396);
                              break joinrecoveredValue90;
                           } else {
                              double recoveredValue426 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                              double recoveredValue427 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                              double recoveredValue428 = (recoveredValue426 / recoveredValue427);
                              double recoveredValue429 = java.lang.Math.tan((double)(recoveredValue25));
                              double recoveredValue430 = (recoveredValue428 * recoveredValue429);
                              double recoveredValue431 = (-1.0D / recoveredValue430);
                              double recoveredValue432 = recoveredValue431;
                              java.awt.geom.Point2D recoveredValue433 = recoveredValue7[0];
                              java.awt.geom.Point2D recoveredValue434 = recoveredValue7[0];
                              double recoveredValue435 = ((java.awt.geom.Point2D)(recoveredValue434)).getX();
                              java.awt.geom.Point2D recoveredValue436 = recoveredValue7[0];
                              double recoveredValue437 = ((java.awt.geom.Point2D)(recoveredValue436)).getX();
                              double recoveredValue438 = (recoveredValue437 - recoveredValue77);
                              double recoveredValue439 = (recoveredValue432 * recoveredValue438);
                              double recoveredValue440 = (recoveredValue439 + recoveredValue81);
                              ((java.awt.geom.Point2D)(recoveredValue433)).setLocation((double)(recoveredValue435), (double)(recoveredValue440));
                              java.awt.geom.Point2D recoveredValue441 = recoveredValue7[1];
                              java.awt.geom.Point2D recoveredValue442 = recoveredValue7[1];
                              double recoveredValue443 = ((java.awt.geom.Point2D)(recoveredValue442)).getY();
                              double recoveredValue444 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                              double recoveredValue445 = (recoveredValue443 - recoveredValue444);
                              double recoveredValue446 = (recoveredValue445 / recoveredValue432);
                              double recoveredValue447 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                              double recoveredValue448 = (recoveredValue446 + recoveredValue447);
                              java.awt.geom.Point2D recoveredValue449 = recoveredValue7[1];
                              double recoveredValue450 = ((java.awt.geom.Point2D)(recoveredValue449)).getY();
                              ((java.awt.geom.Point2D)(recoveredValue441)).setLocation((double)(recoveredValue448), (double)(recoveredValue450));
                              java.awt.geom.Point2D recoveredValue451 = recoveredValue7[2];
                              java.awt.geom.Point2D recoveredValue452 = recoveredValue7[2];
                              double recoveredValue453 = ((java.awt.geom.Point2D)(recoveredValue452)).getY();
                              double recoveredValue454 = (recoveredValue453 - recoveredValue81);
                              double recoveredValue455 = (recoveredValue454 / recoveredValue432);
                              double recoveredValue456 = (recoveredValue455 + recoveredValue77);
                              java.awt.geom.Point2D recoveredValue457 = recoveredValue7[2];
                              double recoveredValue458 = ((java.awt.geom.Point2D)(recoveredValue457)).getY();
                              ((java.awt.geom.Point2D)(recoveredValue451)).setLocation((double)(recoveredValue456), (double)(recoveredValue458));
                              recoveredValue642 = (double)(recoveredValue432);
                              break joinrecoveredValue90;
                           }
                        }
                     } else {
                        int recoveredValue460 = (recoveredValue27 < 0.0D ? -1 : recoveredValue27 == 0.0D ? 0 : 1);
                        if (recoveredValue460 >= 0) {
                           int recoveredValue461 = (recoveredValue29 < 0.0D ? -1 : recoveredValue29 == 0.0D ? 0 : 1);
                           if (recoveredValue461 >= 0) {
                              double recoveredValue462 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                              double recoveredValue463 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                              double recoveredValue464 = (recoveredValue462 / recoveredValue463);
                              double recoveredValue465 = (recoveredValue25 - 4.71238898038469D);
                              double recoveredValue466 = java.lang.Math.tan((double)(recoveredValue465));
                              double recoveredValue467 = (recoveredValue464 * recoveredValue466);
                              double recoveredValue468 = (-1.0D / recoveredValue467);
                              double recoveredValue469 = recoveredValue468;
                              java.awt.geom.Point2D recoveredValue470 = recoveredValue7[0];
                              java.awt.geom.Point2D recoveredValue471 = recoveredValue7[0];
                              double recoveredValue472 = ((java.awt.geom.Point2D)(recoveredValue471)).getY();
                              double recoveredValue473 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                              double recoveredValue474 = (recoveredValue472 - recoveredValue473);
                              double recoveredValue475 = (recoveredValue474 / recoveredValue469);
                              double recoveredValue476 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                              double recoveredValue477 = (recoveredValue475 + recoveredValue476);
                              java.awt.geom.Point2D recoveredValue478 = recoveredValue7[0];
                              double recoveredValue479 = ((java.awt.geom.Point2D)(recoveredValue478)).getY();
                              ((java.awt.geom.Point2D)(recoveredValue470)).setLocation((double)(recoveredValue477), (double)(recoveredValue479));
                              java.awt.geom.Point2D recoveredValue480 = recoveredValue7[1];
                              java.awt.geom.Point2D recoveredValue481 = recoveredValue7[1];
                              double recoveredValue482 = ((java.awt.geom.Point2D)(recoveredValue481)).getX();
                              java.awt.geom.Point2D recoveredValue483 = recoveredValue7[1];
                              double recoveredValue484 = ((java.awt.geom.Point2D)(recoveredValue483)).getX();
                              double recoveredValue485 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                              double recoveredValue486 = (recoveredValue484 - recoveredValue485);
                              double recoveredValue487 = (recoveredValue469 * recoveredValue486);
                              double recoveredValue488 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                              double recoveredValue489 = (recoveredValue487 + recoveredValue488);
                              ((java.awt.geom.Point2D)(recoveredValue480)).setLocation((double)(recoveredValue482), (double)(recoveredValue489));
                              java.awt.geom.Point2D recoveredValue490 = recoveredValue7[2];
                              java.awt.geom.Point2D recoveredValue491 = recoveredValue7[2];
                              double recoveredValue492 = ((java.awt.geom.Point2D)(recoveredValue491)).getX();
                              java.awt.geom.Point2D recoveredValue493 = recoveredValue7[2];
                              double recoveredValue494 = ((java.awt.geom.Point2D)(recoveredValue493)).getX();
                              double recoveredValue495 = (recoveredValue494 - recoveredValue77);
                              double recoveredValue496 = (recoveredValue469 * recoveredValue495);
                              double recoveredValue497 = (recoveredValue496 + recoveredValue81);
                              ((java.awt.geom.Point2D)(recoveredValue490)).setLocation((double)(recoveredValue492), (double)(recoveredValue497));
                              recoveredValue642 = (double)(recoveredValue469);
                              break joinrecoveredValue90;
                           } else {
                              int recoveredValue499 = (recoveredValue27 < 0.0D ? -1 : recoveredValue27 == 0.0D ? 0 : 1);
                              if (recoveredValue499 >= 0) {
                                 double recoveredValue500 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                                 double recoveredValue501 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                                 double recoveredValue502 = (recoveredValue500 / recoveredValue501);
                                 double recoveredValue503 = (recoveredValue25 - 4.71238898038469D);
                                 double recoveredValue504 = java.lang.Math.tan((double)(recoveredValue503));
                                 double recoveredValue505 = (recoveredValue502 * recoveredValue504);
                                 double recoveredValue506 = (-1.0D / recoveredValue505);
                                 double recoveredValue507 = recoveredValue506;
                                 java.awt.geom.Point2D recoveredValue508 = recoveredValue7[0];
                                 java.awt.geom.Point2D recoveredValue509 = recoveredValue7[0];
                                 double recoveredValue510 = ((java.awt.geom.Point2D)(recoveredValue509)).getY();
                                 double recoveredValue511 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                                 double recoveredValue512 = (recoveredValue510 - recoveredValue511);
                                 double recoveredValue513 = (recoveredValue512 / recoveredValue507);
                                 double recoveredValue514 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                                 double recoveredValue515 = (recoveredValue513 + recoveredValue514);
                                 java.awt.geom.Point2D recoveredValue516 = recoveredValue7[0];
                                 double recoveredValue517 = ((java.awt.geom.Point2D)(recoveredValue516)).getY();
                                 ((java.awt.geom.Point2D)(recoveredValue508)).setLocation((double)(recoveredValue515), (double)(recoveredValue517));
                                 java.awt.geom.Point2D recoveredValue518 = recoveredValue7[1];
                                 java.awt.geom.Point2D recoveredValue519 = recoveredValue7[1];
                                 double recoveredValue520 = ((java.awt.geom.Point2D)(recoveredValue519)).getX();
                                 java.awt.geom.Point2D recoveredValue521 = recoveredValue7[1];
                                 double recoveredValue522 = ((java.awt.geom.Point2D)(recoveredValue521)).getX();
                                 double recoveredValue523 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                                 double recoveredValue524 = (recoveredValue522 - recoveredValue523);
                                 double recoveredValue525 = (recoveredValue507 * recoveredValue524);
                                 double recoveredValue526 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                                 double recoveredValue527 = (recoveredValue525 + recoveredValue526);
                                 ((java.awt.geom.Point2D)(recoveredValue518)).setLocation((double)(recoveredValue520), (double)(recoveredValue527));
                                 java.awt.geom.Point2D recoveredValue528 = recoveredValue7[2];
                                 java.awt.geom.Point2D recoveredValue529 = recoveredValue7[2];
                                 double recoveredValue530 = ((java.awt.geom.Point2D)(recoveredValue529)).getX();
                                 java.awt.geom.Point2D recoveredValue531 = recoveredValue7[2];
                                 double recoveredValue532 = ((java.awt.geom.Point2D)(recoveredValue531)).getX();
                                 double recoveredValue533 = (recoveredValue532 - recoveredValue77);
                                 double recoveredValue534 = (recoveredValue507 * recoveredValue533);
                                 double recoveredValue535 = (recoveredValue534 + recoveredValue81);
                                 ((java.awt.geom.Point2D)(recoveredValue528)).setLocation((double)(recoveredValue530), (double)(recoveredValue535));
                                 recoveredValue642 = (double)(recoveredValue507);
                                 break joinrecoveredValue90;
                              } else {
                                 double recoveredValue537 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                                 double recoveredValue538 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                                 double recoveredValue539 = (recoveredValue537 / recoveredValue538);
                                 double recoveredValue540 = java.lang.Math.tan((double)(recoveredValue25));
                                 double recoveredValue541 = (recoveredValue539 * recoveredValue540);
                                 double recoveredValue542 = (-1.0D / recoveredValue541);
                                 double recoveredValue543 = recoveredValue542;
                                 java.awt.geom.Point2D recoveredValue544 = recoveredValue7[0];
                                 java.awt.geom.Point2D recoveredValue545 = recoveredValue7[0];
                                 double recoveredValue546 = ((java.awt.geom.Point2D)(recoveredValue545)).getX();
                                 java.awt.geom.Point2D recoveredValue547 = recoveredValue7[0];
                                 double recoveredValue548 = ((java.awt.geom.Point2D)(recoveredValue547)).getX();
                                 double recoveredValue549 = (recoveredValue548 - recoveredValue77);
                                 double recoveredValue550 = (recoveredValue543 * recoveredValue549);
                                 double recoveredValue551 = (recoveredValue550 + recoveredValue81);
                                 ((java.awt.geom.Point2D)(recoveredValue544)).setLocation((double)(recoveredValue546), (double)(recoveredValue551));
                                 java.awt.geom.Point2D recoveredValue552 = recoveredValue7[1];
                                 java.awt.geom.Point2D recoveredValue553 = recoveredValue7[1];
                                 double recoveredValue554 = ((java.awt.geom.Point2D)(recoveredValue553)).getY();
                                 double recoveredValue555 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                                 double recoveredValue556 = (recoveredValue554 - recoveredValue555);
                                 double recoveredValue557 = (recoveredValue556 / recoveredValue543);
                                 double recoveredValue558 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                                 double recoveredValue559 = (recoveredValue557 + recoveredValue558);
                                 java.awt.geom.Point2D recoveredValue560 = recoveredValue7[1];
                                 double recoveredValue561 = ((java.awt.geom.Point2D)(recoveredValue560)).getY();
                                 ((java.awt.geom.Point2D)(recoveredValue552)).setLocation((double)(recoveredValue559), (double)(recoveredValue561));
                                 java.awt.geom.Point2D recoveredValue562 = recoveredValue7[2];
                                 java.awt.geom.Point2D recoveredValue563 = recoveredValue7[2];
                                 double recoveredValue564 = ((java.awt.geom.Point2D)(recoveredValue563)).getY();
                                 double recoveredValue565 = (recoveredValue564 - recoveredValue81);
                                 double recoveredValue566 = (recoveredValue565 / recoveredValue543);
                                 double recoveredValue567 = (recoveredValue566 + recoveredValue77);
                                 java.awt.geom.Point2D recoveredValue568 = recoveredValue7[2];
                                 double recoveredValue569 = ((java.awt.geom.Point2D)(recoveredValue568)).getY();
                                 ((java.awt.geom.Point2D)(recoveredValue562)).setLocation((double)(recoveredValue567), (double)(recoveredValue569));
                                 recoveredValue642 = (double)(recoveredValue543);
                                 break joinrecoveredValue90;
                              }
                           }
                        } else {
                           double recoveredValue571 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                           double recoveredValue572 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                           double recoveredValue573 = (recoveredValue571 / recoveredValue572);
                           double recoveredValue574 = (recoveredValue25 - 1.5707963267948966D);
                           double recoveredValue575 = java.lang.Math.tan((double)(recoveredValue574));
                           double recoveredValue576 = (recoveredValue573 * recoveredValue575);
                           double recoveredValue577 = (-1.0D / recoveredValue576);
                           double recoveredValue578 = recoveredValue577;
                           java.awt.geom.Point2D recoveredValue579 = recoveredValue7[0];
                           java.awt.geom.Point2D recoveredValue580 = recoveredValue7[0];
                           double recoveredValue581 = ((java.awt.geom.Point2D)(recoveredValue580)).getY();
                           double recoveredValue582 = (recoveredValue581 - recoveredValue81);
                           double recoveredValue583 = (recoveredValue582 / recoveredValue578);
                           double recoveredValue584 = (recoveredValue583 + recoveredValue77);
                           java.awt.geom.Point2D recoveredValue585 = recoveredValue7[0];
                           double recoveredValue586 = ((java.awt.geom.Point2D)(recoveredValue585)).getY();
                           ((java.awt.geom.Point2D)(recoveredValue579)).setLocation((double)(recoveredValue584), (double)(recoveredValue586));
                           java.awt.geom.Point2D recoveredValue587 = recoveredValue7[1];
                           java.awt.geom.Point2D recoveredValue588 = recoveredValue7[1];
                           double recoveredValue589 = ((java.awt.geom.Point2D)(recoveredValue588)).getX();
                           java.awt.geom.Point2D recoveredValue590 = recoveredValue7[1];
                           double recoveredValue591 = ((java.awt.geom.Point2D)(recoveredValue590)).getX();
                           double recoveredValue592 = (recoveredValue591 - recoveredValue77);
                           double recoveredValue593 = (recoveredValue578 * recoveredValue592);
                           double recoveredValue594 = (recoveredValue593 + recoveredValue81);
                           ((java.awt.geom.Point2D)(recoveredValue587)).setLocation((double)(recoveredValue589), (double)(recoveredValue594));
                           java.awt.geom.Point2D recoveredValue595 = recoveredValue7[2];
                           java.awt.geom.Point2D recoveredValue596 = recoveredValue7[2];
                           double recoveredValue597 = ((java.awt.geom.Point2D)(recoveredValue596)).getX();
                           java.awt.geom.Point2D recoveredValue598 = recoveredValue7[2];
                           double recoveredValue599 = ((java.awt.geom.Point2D)(recoveredValue598)).getX();
                           double recoveredValue600 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                           double recoveredValue601 = (recoveredValue599 - recoveredValue600);
                           double recoveredValue602 = (recoveredValue578 * recoveredValue601);
                           double recoveredValue603 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                           double recoveredValue604 = (recoveredValue602 + recoveredValue603);
                           ((java.awt.geom.Point2D)(recoveredValue595)).setLocation((double)(recoveredValue597), (double)(recoveredValue604));
                           recoveredValue642 = (double)(recoveredValue578);
                           break joinrecoveredValue90;
                        }
                     }
                  } else {
                     double recoveredValue606 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth();
                     double recoveredValue607 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight();
                     double recoveredValue608 = (recoveredValue606 / recoveredValue607);
                     double recoveredValue609 = java.lang.Math.tan((double)(recoveredValue25));
                     double recoveredValue610 = (recoveredValue608 * recoveredValue609);
                     double recoveredValue611 = (-1.0D / recoveredValue610);
                     double recoveredValue612 = recoveredValue611;
                     java.awt.geom.Point2D recoveredValue613 = recoveredValue7[0];
                     java.awt.geom.Point2D recoveredValue614 = recoveredValue7[0];
                     double recoveredValue615 = ((java.awt.geom.Point2D)(recoveredValue614)).getX();
                     java.awt.geom.Point2D recoveredValue616 = recoveredValue7[0];
                     double recoveredValue617 = ((java.awt.geom.Point2D)(recoveredValue616)).getX();
                     double recoveredValue618 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                     double recoveredValue619 = (recoveredValue617 - recoveredValue618);
                     double recoveredValue620 = (recoveredValue612 * recoveredValue619);
                     double recoveredValue621 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                     double recoveredValue622 = (recoveredValue620 + recoveredValue621);
                     ((java.awt.geom.Point2D)(recoveredValue613)).setLocation((double)(recoveredValue615), (double)(recoveredValue622));
                     java.awt.geom.Point2D recoveredValue623 = recoveredValue7[1];
                     java.awt.geom.Point2D recoveredValue624 = recoveredValue7[1];
                     double recoveredValue625 = ((java.awt.geom.Point2D)(recoveredValue624)).getY();
                     double recoveredValue626 = (recoveredValue625 - recoveredValue81);
                     double recoveredValue627 = (recoveredValue626 / recoveredValue612);
                     double recoveredValue628 = (recoveredValue627 + recoveredValue77);
                     java.awt.geom.Point2D recoveredValue629 = recoveredValue7[1];
                     double recoveredValue630 = ((java.awt.geom.Point2D)(recoveredValue629)).getY();
                     ((java.awt.geom.Point2D)(recoveredValue623)).setLocation((double)(recoveredValue628), (double)(recoveredValue630));
                     java.awt.geom.Point2D recoveredValue631 = recoveredValue7[2];
                     java.awt.geom.Point2D recoveredValue632 = recoveredValue7[2];
                     double recoveredValue633 = ((java.awt.geom.Point2D)(recoveredValue632)).getY();
                     double recoveredValue634 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getY();
                     double recoveredValue635 = (recoveredValue633 - recoveredValue634);
                     double recoveredValue636 = (recoveredValue635 / recoveredValue612);
                     double recoveredValue637 = ((java.awt.geom.Rectangle2D)(recoveredValue22)).getX();
                     double recoveredValue638 = (recoveredValue636 + recoveredValue637);
                     java.awt.geom.Point2D recoveredValue639 = recoveredValue7[2];
                     double recoveredValue640 = ((java.awt.geom.Point2D)(recoveredValue639)).getY();
                     ((java.awt.geom.Point2D)(recoveredValue631)).setLocation((double)(recoveredValue638), (double)(recoveredValue640));
                     recoveredValue642 = (double)(recoveredValue612);
                     break joinrecoveredValue90;
                  }
               }
               }
               com.spire.presentation.packages.sprgeja recoveredValue653;
               com.spire.presentation.packages.sprsuja[] recoveredValue654;
               com.spire.presentation.packages.sprsuja recoveredValue662;
               com.spire.presentation.packages.sprsuja recoveredValue670;
               com.spire.presentation.packages.sprsuja recoveredValue678;
               com.spire.presentation.packages.sprfqja recoveredValue679 = new com.spire.presentation.packages.sprfqja((switch (0) { default -> {
                  recoveredValue653 = new com.spire.presentation.packages.sprgeja((float)(((float)((((java.awt.geom.Rectangle2D)(recoveredValue22)).getX())))), (float)(((float)((((java.awt.geom.Rectangle2D)(recoveredValue22)).getY())))), (float)(((float)((((java.awt.geom.Rectangle2D)(recoveredValue22)).getWidth())))), (float)(((float)((((java.awt.geom.Rectangle2D)(recoveredValue22)).getHeight())))));
                  recoveredValue654 = new com.spire.presentation.packages.sprsuja[3];
                  recoveredValue662 = new com.spire.presentation.packages.sprsuja((float)(((float)((((java.awt.geom.Point2D)((recoveredValue7[0]))).getX())))), (float)(((float)((((java.awt.geom.Point2D)((recoveredValue7[0]))).getY())))));
                  ((java.lang.Object[])(recoveredValue654))[0] = recoveredValue662;
                  recoveredValue670 = new com.spire.presentation.packages.sprsuja((float)(((float)((((java.awt.geom.Point2D)((recoveredValue7[1]))).getX())))), (float)(((float)((((java.awt.geom.Point2D)((recoveredValue7[1]))).getY())))));
                  ((java.lang.Object[])(recoveredValue654))[1] = recoveredValue670;
                  recoveredValue678 = new com.spire.presentation.packages.sprsuja((float)(((float)((((java.awt.geom.Point2D)((recoveredValue7[2]))).getX())))), (float)(((float)((((java.awt.geom.Point2D)((recoveredValue7[2]))).getY())))));
                  ((java.lang.Object[])(recoveredValue654))[2] = recoveredValue678;
                  yield (com.spire.presentation.packages.sprgeja)(recoveredValue653);
               } }), (com.spire.presentation.packages.sprsuja[])(recoveredValue654));
               ((com.spire.presentation.packages.sprwuja)(this)).spr_u2521__u2122_((com.spire.presentation.packages.sprfqja)(recoveredValue679));
               
               break joinrecoveredValue68;
            }
         }
      }
      }
      return;
   }
}
