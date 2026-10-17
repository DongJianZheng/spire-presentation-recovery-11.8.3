package com.spire.presentation.packages;


import com.spire.presentation.packages.sprecea;
import com.spire.presentation.packages.sprkgba;
import com.spire.presentation.packages.sprvrx;
import com.spire.presentation.packages.sprylp;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.Raster;
import java.awt.image.RenderedImage;
import java.awt.image.WritableRaster;
import javax.imageio.ImageTypeSpecifier;

public class sprcmea {
   public sprecea[] spr_u2122_;
   public int spr_u2021_;
   public static final int spr_u2022_ = 8;
   public sprecea spr_u00AE_;
   public Raster spr_u00A9_;
   public RenderedImage spr_u2019_;
   public int spr_u00B6_;
   public int spr_u201C_;
   public sprecea spr_u2018_;
   public ColorModel spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public sprecea[] spr_u2031_;

   public int spr_u2536__u00AC__uFEFF__u2014_/* $VF was: spr┶¬﻿— */(sprecea sprecea, Color color) {
      if (this.spr_u203C_ != 1 && color.getAlpha() != 255) {
         return 0;
      }

      if (sprecea.spr_u201D_) {
         return sprecea.spr_u2020_;
      }

      int i = this.spr_u2512__u00AC__uFEFF__u2014_/* $VF was: spr┒¬﻿— */(color, sprecea.spr_u201C_);
      return this.spr_u2536__u00AC__uFEFF__u2014_/* $VF was: spr┶¬﻿— */(sprecea.spr_u203C_[i], color);
   }

   public void spr_u203B__u00AC__uFEFF__u2014_/* $VF was: spr※¬﻿— */() {
      sprecea[] asprecea = new sprecea[9];
      boolean flag1 = true;
      this.spr_u2122_ = asprecea;

      int i;
      for (int l1 = i = 0; l1 < this.spr_u2122_.length; l1 = i) {
         this.spr_u2122_[i++] = null;
      }

      this.spr_u2026_ = 0;
      this.spr_u2021_ = 0;
      this.spr_u2018_ = null;
      this.spr_u201C_ = 0;
      this.spr_u201D_ = 8;
      boolean flag = false;
      int j = this.spr_u2019_.getWidth();
      int k = this.spr_u2019_.getHeight();

      int l;
      int i1;
      for (int j1 = l = 0; j1 < k; j1 = ++l) {
         for (int k1 = i1 = 0; k1 < j; k1 = ++i1) {
            Color color = this.spr_u2156__u00AC__uFEFF__u2014_/* $VF was: spr⅖¬﻿— */(j - i1 - 1, k - l - 1);
            sprcmea sprcmea;
            if (this.spr_u203C_ != 1 && color.getAlpha() != 255) {
               if (!flag) {
                  this.spr_u2018_ = this.spr_u257C__u00AC__uFEFF__u2014_/* $VF was: spr╼¬﻿— */(this.spr_u2018_, color, 0);
                  flag = true;
               }

               sprcmea = this;
               this.spr_u00AE_ = this.spr_u257C__u00AC__uFEFF__u2014_/* $VF was: spr╼¬﻿— */(this.spr_u00AE_, color, 0);
            } else {
               sprcmea = this;
               this.spr_u2018_ = this.spr_u257C__u00AC__uFEFF__u2014_/* $VF was: spr╼¬﻿— */(this.spr_u2018_, color, 0);
            }

            if (sprcmea.spr_u201C_ > this.spr_u00B6_) {
               this.spr_u2339__u00AC__uFEFF__u2014_/* $VF was: spr⌹¬﻿— */();
            }
         }
      }
   }

   public RenderedImage spr_u2534__u00AC__uFEFF__u2014_/* $VF was: spr┴¬﻿— */() {
      IndexColorModel indexcolormodel = this.spr_u25A6__u00AC__uFEFF__u2014_/* $VF was: spr▦¬﻿— */();
      BufferedImage bufferedimage;
      WritableRaster writableraster = (bufferedimage = new BufferedImage(this.spr_u2019_.getWidth(), this.spr_u2019_.getHeight(), 13, indexcolormodel)).getRaster();

      int i;
      int j;
      for (int l = i = 0; l < bufferedimage.getHeight(); l = ++i) {
         for (int k = j = 0; k < bufferedimage.getWidth(); k = j) {
            Color color = this.spr_u2156__u00AC__uFEFF__u2014_/* $VF was: spr⅖¬﻿— */(j, i);
            writableraster.setSample(j++, i, 0, this.spr_u2536__u00AC__uFEFF__u2014_/* $VF was: spr┶¬﻿— */(this.spr_u2018_, color));
         }
      }

      return bufferedimage;
   }

   public int spr_u222E__u00A9__uFEFF__u2014_/* $VF was: spr∮©﻿— */(sprecea sprecea, int i, byte[] abyte, byte[] abyte1, byte[] abyte2) {
      if (sprecea.spr_u201D_) {
         abyte[i] = (byte)(sprecea.spr_u2019_ / sprecea.spr_u00AE_);
         abyte1[i] = (byte)(sprecea.spr_u00B6_ / sprecea.spr_u00AE_);
         abyte2[i] = (byte)(sprecea.spr_u2026_ / sprecea.spr_u00AE_);
         sprecea.spr_u2020_ = i;
         this.spr_u2031_[i++] = sprecea;
         return i;
      }

      int j;
      for (int k = j = 0; k < 8; k = ++j) {
         if (sprecea.spr_u203C_[j] != null) {
            i = this.spr_u222E__u00A9__uFEFF__u2014_/* $VF was: spr∮©﻿— */(sprecea.spr_u203C_[j], i, abyte, abyte1, abyte2);
         }
      }

      return i;
   }

   public int spr_u2512__u00AC__uFEFF__u2014_/* $VF was: spr┒¬﻿— */(Color color, int i) {
      if (i <= 8 && i >= 0) {
         int j = 8 - i;
         int k = 1 & (0xFF & color.getRed()) >> j;
         int l = 1 & (0xFF & color.getGreen()) >> j;
         int i1 = 1 & (0xFF & color.getBlue()) >> j;
         return k << 2 | l << 1 | i1;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0000\u007f\u000fe\u0007mNf\r}\u001cl\u000b)\u0000f\nlNm\u000by\u001aaT)"))
               .append(i)
               .toString()
         );
      }
   }

   public static RenderedImage spr_u2502__u00AC__uFEFF__u2014_/* $VF was: spr│¬﻿— */(RenderedImage renderedimage) {
      int i;
      if ((i = renderedimage.getWidth() * renderedimage.getHeight()) >= 256) {
         sprcmea sprcmea = new sprcmea(renderedimage);
         sprcmea.spr_u203B__u00AC__uFEFF__u2014_/* $VF was: spr※¬﻿— */();
         return sprcmea.spr_u2534__u00AC__uFEFF__u2014_/* $VF was: spr┴¬﻿— */();
      }

      int j = -1;
      sprvrx sprvrx = new sprvrx();
      int[] aint1 = new int[i];
      byte b0 = 1;
      int[] aint = aint1;

      int k;
      int l;
      for (int k2 = k = 0; k2 < renderedimage.getHeight(); k2 = ++k) {
         for (int l2 = l = 0; l2 < renderedimage.getWidth(); l2 = ++l) {
            int i1 = ((BufferedImage)renderedimage).getRGB(l, k);
            Color color = new Color(i1, true);
            int j1 = l + k * renderedimage.getWidth();
            if (!sprvrx.contains(color)) {
               if (color.getAlpha() == 0) {
                  j = sprvrx.size();
               }

               aint[j1] = sprvrx.size();
               sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(color);
            } else {
               aint[j1] = sprvrx.indexOf(color);
            }
         }
      }

      byte[] abyte3 = new byte[i = sprvrx.size()];
      byte[] abyte = abyte3;
      abyte3 = new byte[i];
      byte[] abyte1 = abyte3;
      abyte3 = new byte[i];
      byte[] abyte2 = abyte3;

      int j2;
      for (int i3 = j2 = 0; i3 < i; i3 = j2) {
         abyte[j2] = (byte)((Color)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(j2)).getRed();
         abyte1[j2] = (byte)((Color)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(j2)).getGreen();
         int l3 = j2;
         b0 = (byte)((Color)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(j2)).getBlue();
         j2++;
         abyte2[l3] = b0;
      }

      IndexColorModel indexcolormodel = new IndexColorModel(8, i, abyte, abyte1, abyte2, j);
      BufferedImage bufferedimage = new BufferedImage(renderedimage.getWidth(), renderedimage.getHeight(), 13, indexcolormodel);

      int k1;
      int l1;
      for (int j3 = k1 = 0; j3 < renderedimage.getHeight(); j3 = ++k1) {
         for (int k3 = l1 = 0; k3 < renderedimage.getWidth(); k3 = l1) {
            int i2 = l1 + k1 * renderedimage.getWidth();
            bufferedimage.setRGB(l1, k1, ((BufferedImage)renderedimage).getRGB(l1++, k1));
         }
      }

      return bufferedimage;
   }

   public IndexColorModel spr_u25A6__u00AC__uFEFF__u2014_/* $VF was: spr▦¬﻿— */() {
      int i = this.spr_u201C_;
      if (this.spr_u203C_ == 2) {
         i++;
      }

      byte[] abyte3 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte3;
      abyte3 = new byte[i];
      flag = true;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[i];
      flag = true;
      byte[] abyte2 = abyte3;
      int j = 0;
      sprecea[] asprecea = new sprecea[i];
      boolean flag1 = true;
      this.spr_u2031_ = asprecea;
      if (this.spr_u203C_ == 2) {
         j++;
      }

      int k = this.spr_u222E__u00A9__uFEFF__u2014_/* $VF was: spr∮©﻿— */(this.spr_u2018_, j, abyte, abyte1, abyte2);
      Object object = null;
      return this.spr_u203C_ == 2 ? new IndexColorModel(8, i, abyte, abyte1, abyte2, 0) : new IndexColorModel(8, this.spr_u201C_, abyte, abyte1, abyte2);
   }

   public sprcmea(RenderedImage renderedimage, int i) {
      this.spr_u2019_ = renderedimage;
      this.spr_u2020_ = renderedimage.getColorModel();
      this.spr_u00A9_ = renderedimage.getData();
      this.spr_u203C_ = this.spr_u2020_.getTransparency();
      if (this.spr_u203C_ != 1) {
         this.spr_u00B6_ = i - 1;
         this.spr_u00AE_ = new sprecea(this);
         this.spr_u00AE_.spr_u201D_ = true;
      } else {
         this.spr_u00B6_ = i;
      }
   }

   public sprecea spr_u253C__u00AC__uFEFF__u2014_/* $VF was: spr┼¬﻿— */(sprecea sprecea) {
      if (sprecea == null) {
         return null;
      }

      int i;
      for (int j = i = 0; j < 8; j = i) {
         sprecea[] asprecea = sprecea.spr_u203C_;
         int k = i;
         sprecea spreceax = this.spr_u253C__u00AC__uFEFF__u2014_/* $VF was: spr┼¬﻿— */(sprecea.spr_u203C_[i]);
         i++;
         asprecea[k] = spreceax;
      }

      this.spr_u2026_--;
      return null;
   }

   public sprcmea(RenderedImage renderedimage) {
      this(renderedimage, Math.min(256, renderedimage.getHeight() * renderedimage.getWidth()));
   }

   public sprecea spr_u257C__u00AC__uFEFF__u2014_/* $VF was: spr╼¬﻿— */(sprecea sprecea, Color color, int i) {
      if (sprecea == null) {
         sprecea = new sprecea(this);
         this.spr_u2026_++;
         if (this.spr_u2026_ > this.spr_u2021_) {
            this.spr_u2021_ = this.spr_u2026_;
         }

         sprecea.spr_u201D_ = (sprecea.spr_u201C_ = i) > 8;
         if (sprecea.spr_u201D_) {
            this.spr_u201C_++;
         }
      }

      sprecea.spr_u00AE_++;
      sprecea.spr_u2019_ = sprecea.spr_u2019_ + color.getRed();
      sprecea.spr_u00B6_ = sprecea.spr_u00B6_ + color.getGreen();
      sprecea.spr_u2026_ = sprecea.spr_u2026_ + color.getBlue();
      if (!sprecea.spr_u201D_) {
         int j = this.spr_u2512__u00AC__uFEFF__u2014_/* $VF was: spr┒¬﻿— */(color, i);
         if (sprecea.spr_u203C_[j] == null) {
            sprecea.spr_u2031_++;
            if (sprecea.spr_u2031_ == 2) {
               sprecea.spr_u2018_ = this.spr_u2122_[i];
               this.spr_u2122_[i] = sprecea;
            }
         }

         sprecea.spr_u203C_[j] = this.spr_u257C__u00AC__uFEFF__u2014_/* $VF was: spr╼¬﻿— */(sprecea.spr_u203C_[j], color, i + 1);
      }

      return sprecea;
   }

   public static boolean spr_u2242__u00A9__uFEFF__u2014_/* $VF was: spr≂©﻿— */(RenderedImage renderedimage) {
      if (renderedimage == null) {
         throw new IllegalArgumentException(sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005{\rq\t6Q+Lx\u0019z\u0000"));
      } else {
         return spr_u2586__u00AC__uFEFF__u2014_/* $VF was: spr▆¬﻿— */(new ImageTypeSpecifier(renderedimage));
      }
   }

   public void spr_u2339__u00AC__uFEFF__u2014_/* $VF was: spr⌹¬﻿— */() {
      int i = this.spr_u2122_.length - 1;

      for (sprcmea sprcmea = this; sprcmea.spr_u2122_[i] == null && i >= 0; i--) {
         sprcmea = this;
      }

      sprecea spreceaxxx;
      if ((spreceaxxx = this.spr_u2122_[i]) != null) {
         sprecea spreceax;
         sprecea spreceaxx = spreceax = spreceaxxx;
         int j = spreceaxxx.spr_u00AE_;
         int k = 1;

         while (spreceaxx.spr_u2018_ != null) {
            if (j > spreceax.spr_u2018_.spr_u00AE_) {
               spreceaxxx = spreceax;
               j = spreceax.spr_u00AE_;
            }

            k++;
            spreceax = spreceax.spr_u2018_;
            spreceaxx = spreceax;
         }

         if (spreceaxxx == this.spr_u2122_[i]) {
            spreceaxx = spreceaxxx;
            this.spr_u2122_[i] = spreceaxxx.spr_u2018_;
         } else {
            spreceax = spreceaxxx.spr_u2018_;
            spreceaxxx.spr_u2018_ = spreceaxxx.spr_u2018_.spr_u2018_;
            spreceaxx = spreceaxxx = spreceax;
         }

         if (!spreceaxx.spr_u201D_) {
            int l = spreceaxxx.spr_u2518__u00A9__uFEFF__u2014_/* $VF was: spr┘©﻿— */();
            spreceaxxx.spr_u201D_ = true;
            this.spr_u201C_ -= l - 1;
            int i1 = spreceaxxx.spr_u201C_;

            int j1;
            for (int k1 = j1 = 0; k1 < 8; k1 = j1) {
               sprecea[] asprecea = spreceaxxx.spr_u203C_;
               int l1 = j1;
               sprecea spreceaxxx__local359_24 = this.spr_u253C__u00AC__uFEFF__u2014_/* $VF was: spr┼¬﻿— */(spreceaxxx.spr_u203C_[j1]);
               j1++;
               asprecea[l1] = spreceaxxx__local359_24;
            }

            spreceaxxx.spr_u2031_ = 0;
         }
      }
   }

   public static IndexColorModel spr_u25A1__u00AC__uFEFF__u2014_/* $VF was: spr□¬﻿— */(RenderedImage renderedimage) {
      sprcmea sprcmea = new sprcmea(renderedimage);
      sprcmea.spr_u203B__u00AC__uFEFF__u2014_/* $VF was: spr※¬﻿— */();
      return sprcmea.spr_u25A6__u00AC__uFEFF__u2014_/* $VF was: spr▦¬﻿— */();
   }

   public static boolean spr_u2586__u00AC__uFEFF__u2014_/* $VF was: spr▆¬﻿— */(ImageTypeSpecifier imagetypespecifier) {
      if (imagetypespecifier == null) {
         throw new IllegalArgumentException(sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ap\u001elN4S)\u0000|\u0002e"));
      } else {
         return true;
      }
   }

   private /* synthetic */ Color spr_u2156__u00AC__uFEFF__u2014_(int arg0, int arg1) {
        sprcmea sprcmea2 = this;
        int n = sprcmea2.spr_u2020_.getRGB(sprcmea2.spr_u00A9_.getDataElements(arg0, arg1, null));
        return new Color(n, this.spr_u203C_ != 1);
    }
}
