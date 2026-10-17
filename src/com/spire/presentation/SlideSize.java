package com.spire.presentation;

import com.spire.presentation.packages.sprgfz;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjjy;
import com.spire.presentation.packages.spronca;
import com.spire.presentation.packages.sproxc;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprvqz;
import java.awt.geom.Dimension2D;
import java.lang.reflect.InvocationTargetException;

public class SlideSize {
   public long spr_u201C_;
   public sprrbca spr_u2018_;
   public static sprvqz spr_u2020_;
   public SlideSizeType spr_u2026_;
   public long spr_u203C_ = -1L;
   public static String spr_u201D_ = "sldSz";
   public static long[] spr_u2031_;

   public void setSizeOfPx(Dimension2D dimension2d) {
      this.spr_u21C6__u2153_/* $VF was: spr⇆⅓ */(sprphja.spr_u2013__u232E__uFEFF__u2014_/* $VF was: spr–⌮﻿— */(dimension2d));
   }

   public sprphja spr_u2545__u2153_/* $VF was: spr╅⅓ */() {
      return this.spr_u203C_ < 0L ? new sprphja(Float.NaN, Float.NaN) : new sprphja((float)(this.spr_u203C_ / 9525.0), (float)(this.spr_u201C_ / 9525.0));
   }

   public SlideSize() {
      this.spr_u201C_ = -1L;
      this.spr_u2026_ = SlideSizeType.CUSTOM;
   }

   public SlideSizeType getType() {
      return this.spr_u2026_;
   }

   public void spr_u258A__u2153_/* $VF was: spr▊⅓ */(sprgfz sprgfz) {
      sprphja sprphja = null;
      sprphja[] asprphja1 = new sprphja[1];
      boolean flag = true;
      asprphja1[0] = sprphja;
      sprphja[] asprphja = asprphja1;
      SlideSizeType[] aslidesizetype1 = new SlideSizeType[1];
      flag = true;
      aslidesizetype1[0] = this.spr_u2026_;
      SlideSizeType[] a = aslidesizetype1;
      spronca.spr_u252D__u2154_/* $VF was: spr┭⅔ */(sprgfz.spr_u2539__u2589_/* $VF was: spr┹▉ */(), sprgfz.spr_u224B__u2589_/* $VF was: spr≋▉ */(), asprphja, a);
      sprphja sprphjax = sprphja = asprphja[0];
      this.spr_u2026_ = a[0];
      this.spr_u203C_ = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 12700.0);
      this.spr_u201C_ = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprphjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 12700.0);
   }

   public void spr_u232B__u2509_/* $VF was: spr⌫┉ */(sprphja sprphja) {
      if (sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 1.0F || sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 1.0F) {
         try {
            throw new DocumentEditException(sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u001eR\u0012\b\u0004@\u0018]\u001bLWJ\u0012\b\u0007G\u0004A\u0003A\u0001MY"));
         } catch (DocumentEditException documenteditexception1) {
            documenteditexception1.printStackTrace();
         }
      }

      if (sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 72.0F || sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 72.0F) {
         try {
            throw new DocumentEditException(sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003n*bpj%t$'2bpj?u5'$o1ip0b)"));
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      }

      if (!Float.isNaN(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) && !Float.isNaN(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())) {
         SlideSize slidesize1;
         label27: {
            try {
               this.spr_u2018_.spr_u222F__u2155_/* $VF was: spr∯⅕ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), false);
            } catch (Exception exception) {
               slidesize1 = this;
               exception.printStackTrace();
               break label27;
            }

            slidesize1 = this;
         }

         slidesize1.spr_u2026_ = SlideSizeType.CUSTOM;
         this.spr_u203C_ = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 12700.0);
         this.spr_u201C_ = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 12700.0);
      } else {
         this.spr_u203C_ = this.spr_u201C_ = -1L;
      }
   }

   public Dimension2D getSize() {
      return this.spr_u203C_ < 0L
         ? sprphja.spr_u252F__u232D__uFEFF__u2014_/* $VF was: spr┯⌭﻿— */(new sprphja(Float.NaN, Float.NaN))
         : sprphja.spr_u252F__u232D__uFEFF__u2014_/* $VF was: spr┯⌭﻿— */(new sprphja((float)(this.spr_u203C_ / 12700.0), (float)(this.spr_u201C_ / 12700.0)));
   }

   public SlideOrienation getOrientation() {
      return this.spr_u203C_ >= this.spr_u201C_ ? SlideOrienation.LANDSCAPE : SlideOrienation.PORTRAIT;
   }

   public void spr_u21C6__u2153_/* $VF was: spr⇆⅓ */(sprphja sprphja) {
      if (sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 1.0F || sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 1.0F) {
         try {
            throw new DocumentEditException(sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u001eR\u0012\b\u0004@\u0018]\u001bLWJ\u0012\b\u0007G\u0004A\u0003A\u0001MY"));
         } catch (DocumentEditException documenteditexception1) {
            documenteditexception1.printStackTrace();
         }
      }

      if (sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 72.0F || sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 72.0F) {
         try {
            throw new DocumentEditException(sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003n*bpj%t$'2bpj?u5'$o1ip0b)"));
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      }

      if (!Float.isNaN(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) && !Float.isNaN(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())) {
         this.spr_u2026_ = SlideSizeType.CUSTOM;
         this.spr_u203C_ = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 9525.0);
         this.spr_u201C_ = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 9525.0);
      } else {
         this.spr_u203C_ = this.spr_u201C_ = -1L;
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("sldSz", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         this.spr_u203C_ = sprhfrx.spr_u252D__u253B_/* $VF was: spr┭┻ */("cx", "", -1L);
         this.spr_u201C_ = sprhfrx.spr_u252D__u253B_/* $VF was: spr┭┻ */("cy", "", -1L);
         this.spr_u2026_ = SlideSizeType.getSlideSizeTypeFromValue(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2020_, "type", "", SlideSizeType.CUSTOM.getValue()));
      } else {
         this.spr_u203C_ = this.spr_u201C_ = -1L;
         this.spr_u2026_ = SlideSizeType.CUSTOM;
      }
   }

   static {
      long[] along = new long[32];
      boolean flag = true;
      along[0] = 9144000L;
      along[1] = 6858000L;
      along[2] = 9144000L;
      along[3] = 6858000L;
      along[4] = 9906000L;
      along[5] = 6858000L;
      along[6] = 10287000L;
      along[7] = 6858000L;
      along[8] = 9144000L;
      along[9] = 6858000L;
      along[10] = 7315200L;
      along[11] = 914400L;
      along[12] = 0L;
      along[13] = 0L;
      along[14] = 12179300L;
      along[15] = 9134475L;
      along[16] = 12801600L;
      along[17] = 9601200L;
      along[18] = 10826750L;
      along[19] = 8120063L;
      along[20] = 7169150L;
      along[21] = 5376863L;
      along[22] = 10972800L;
      along[23] = 8229600L;
      along[24] = 7315200L;
      along[25] = 5486400L;
      along[26] = 4572000L;
      along[27] = 2971800L;
      along[28] = 12192000L;
      along[29] = 6858000L;
      along[30] = 9144000L;
      along[31] = 5715000L;
      spr_u2031_ = along;
      String[] astring = new String[16];
      boolean flag1 = true;
      astring[0] = "screen4x3";
      astring[1] = "letter";
      astring[2] = "A4";
      astring[3] = "35mm";
      astring[4] = "overhead";
      astring[5] = "banner";
      astring[6] = "custom";
      astring[7] = "ledger";
      astring[8] = "A3";
      astring[9] = "B4ISO";
      astring[10] = "B5ISO";
      astring[11] = "B4JIS";
      astring[12] = "B5JIS";
      astring[13] = "hagakiCard";
      astring[14] = "screen16x9";
      astring[15] = "screen16x10";
      spr_u2020_ = new sprvqz(astring);
   }

   public Dimension2D getSizeOfPx() {
      return sprphja.spr_u252F__u232D__uFEFF__u2014_/* $VF was: spr┯⌭﻿— */(this.spr_u2545__u2153_/* $VF was: spr╅⅓ */());
   }

   public sprphja spr_u2020__u2153_/* $VF was: spr†⅓ */() {
      return this.spr_u203C_ < 0L ? new sprphja(Float.NaN, Float.NaN) : new sprphja((float)(this.spr_u203C_ / 12700.0), (float)(this.spr_u201C_ / 12700.0));
   }

   public void setSize(Dimension2D dimension2d) {
      this.spr_u232B__u2509_/* $VF was: spr⌫┉ */(sprphja.spr_u2013__u232E__uFEFF__u2014_/* $VF was: spr–⌮﻿— */(dimension2d));
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      if (this.spr_u203C_ > 0L) {
         sprhfr sprhfrx = null;
         label21: {
            try {
               sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("sldSz", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
            } catch (IllegalAccessException illegalaccessexception) {
               sprhfrx = sprhfrx;
               illegalaccessexception.printStackTrace();
               break label21;
            } catch (InvocationTargetException invocationtargetexception) {
               sprhfrx = sprhfrx;
               invocationtargetexception.printStackTrace();
               break label21;
            } catch (InstantiationException instantiationexception) {
               sprhfrx = sprhfrx;
               instantiationexception.printStackTrace();
               break label21;
            }

            sprhfrx = sprhfrx;
         }

         sprhfrx.spr_u257C__u253A_/* $VF was: spr╼┺ */("cx", "", this.spr_u203C_);
         sprhfrx.spr_u257C__u253A_/* $VF was: spr╼┺ */("cy", "", this.spr_u201C_);
         sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2020_, "type", "", this.spr_u2026_.getValue(), SlideSizeType.CUSTOM.getValue());
      }
   }

   public void spr_u3028__u2153_/* $VF was: spr〨⅓ */(float f, float f1, boolean i) throws DocumentEditException {
      float f2;
      float f3;
      float f4;
      if (i) {
         f2 = (float)((float)this.spr_u203C_ * f / 12700.0);
         f3 = (float)((float)this.spr_u201C_ * f1 / 12700.0);
         f4 = f2;
      } else {
         f2 = f;
         f3 = f1;
         f4 = f2;
      }

      if (f4 < 1.0F || f3 < 1.0F) {
         throw new DocumentEditException(sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u001eR\u0012\b\u0004@\u0018]\u001bLWJ\u0012\b\u0007G\u0004A\u0003A\u0001MY"));
      }

      if (f2 < 72.0F || f3 < 72.0F) {
         throw new DocumentEditException(sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003n*bpj%t$'2bpj?u5'$o1ip0b)"));
      }

      if (!Float.isNaN(f2) && !Float.isNaN(f3)) {
         this.spr_u2026_ = SlideSizeType.CUSTOM;
         this.spr_u203C_ = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f2 * 12700.0);
         this.spr_u201C_ = (long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f3 * 12700.0);
      } else {
         this.spr_u203C_ = this.spr_u201C_ = -1L;
      }
   }

   public void setOrientation(SlideOrienation slideorienation) {
      boolean flag;
      SlideOrienation slideorienation1;
      if (this.spr_u203C_ < this.spr_u201C_) {
         flag = true;
         slideorienation1 = slideorienation;
      } else {
         flag = false;
         slideorienation1 = slideorienation;
      }

      if (flag ^ slideorienation1 == SlideOrienation.PORTRAIT) {
         long a = this.spr_u203C_;
         this.spr_u203C_ = this.spr_u201C_;
         this.spr_u201C_ = a;

         try {
            this.spr_u2018_.spr_u2522__u2155_/* $VF was: spr┢⅕ */((float)this.spr_u203C_, (float)this.spr_u201C_);
            return;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public void setType(SlideSizeType slidesizetype) {
      if ((this.spr_u2026_ = slidesizetype) != SlideSizeType.CUSTOM && slidesizetype != SlideSizeType.NONE) {
         int i = 2 * slidesizetype.getValue();
         if (this.spr_u203C_ >= this.spr_u201C_) {
            float f2 = (float)spr_u2031_[i] / (float)this.spr_u203C_;
            float f3 = (float)spr_u2031_[i + 1] / (float)this.spr_u201C_;
            this.spr_u203C_ = spr_u2031_[i];
            this.spr_u201C_ = spr_u2031_[i + 1];

            try {
               this.spr_u2018_.spr_u222F__u2155_/* $VF was: spr∯⅕ */(f2, f3, true);
               return;
            } catch (Exception exception) {
               exception.printStackTrace();
               return;
            }
         }

         float f = (float)spr_u2031_[i + 1] / (float)this.spr_u203C_;
         float f1 = (float)spr_u2031_[i] / (float)this.spr_u201C_;
         this.spr_u203C_ = spr_u2031_[i + 1];
         this.spr_u201C_ = spr_u2031_[i];

         try {
            this.spr_u2018_.spr_u222F__u2155_/* $VF was: spr∯⅕ */(f, f1, true);
            return;
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }
   }
}
