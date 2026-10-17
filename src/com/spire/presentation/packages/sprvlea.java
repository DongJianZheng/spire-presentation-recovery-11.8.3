package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.ColorModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.ComponentColorModel;
import java.awt.image.SampleModel;
import javax.imageio.ImageTypeSpecifier;

public class sprvlea {
   private final int[] spr_u00B6_;
   private final int[] spr_u201C_;
   private final int[] spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int[] spr_u203C_;
   private int spr_u201D_;
   private final int spr_u2031_;

   public ImageTypeSpecifier spr_u2534__u2120_/* $VF was: spr┴℠ */() {
      if (this.spr_u2540__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╀﻿—﻿— */()) {
         return this.spr_u2545__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╅﻿—﻿— */();
      }

      if (this.spr_u2527__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┧﻿—﻿— */()) {
         return this.spr_u2532__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┲﻿—﻿— */();
      }

      if (this.spr_u2541__u2120_/* $VF was: spr╁℠ */()) {
         return this.spr_u201D__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr”﻿—﻿— */();
      }

      if (this.spr_u2521__u2120_/* $VF was: spr┡℠ */()) {
         return this.spr_u2590__u2120_/* $VF was: spr▐℠ */();
      }

      if (this.spr_u251B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┛﻿—﻿— */()) {
         return this.spr_u2547__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╇﻿—﻿— */();
      }

      if (this.spr_u252E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┮﻿—﻿— */()) {
         return this.spr_u244A__u2120_/* $VF was: spr⑊℠ */();
      }

      if (this.spr_u253D__u2120_/* $VF was: spr┽℠ */()) {
         return this.spr_u201C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr“﻿—﻿— */();
      }

      if (this.spr_u252C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┬﻿—﻿— */()) {
         return this.spr_u2501__u2120_/* $VF was: spr━℠ */();
      }

      if (this.spr_u2103__u2120_/* $VF was: spr℃℠ */()) {
         return this.spr_u00B6__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr¶﻿—﻿— */();
      }

      ImageTypeSpecifier imagetypespecifier;
      if (this.spr_u2121__u2120_/* $VF was: spr℡℠ */() && (imagetypespecifier = this.spr_u2507__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┇﻿—﻿— */()) != null) {
         return imagetypespecifier;
      }

      if (this.spr_u203C_ == null && this.spr_u201C_[0] != 3) {
         int i1 = 0;

         int i;
         for (int i3 = i = 0; i3 < this.spr_u2018_.length; i3 = ++i) {
            if (this.spr_u2018_[i] > i1) {
               i1 = this.spr_u2018_[i];
            }
         }

         boolean flag2 = this.spr_u201C_[0] == 2;
         if (this.spr_u2031_ == 1) {
            int l1 = this.spr_u2584__u2120_/* $VF was: spr▄℠ */(i1, flag2);
            return ImageTypeSpecifier.createGrayscale(i1, l1, flag2);
         }

         if (this.spr_u2031_ == 2) {
            boolean flag3 = false;
            if (this.spr_u00B6_ != null && this.spr_u00B6_[0] == 1) {
               flag3 = true;
            }

            int k2 = this.spr_u2584__u2120_/* $VF was: spr▄℠ */(i1, flag2);
            return ImageTypeSpecifier.createGrayscale(i1, k2, false, flag3);
         }

         if (this.spr_u2031_ != 3 && this.spr_u2031_ != 4) {
            int k1;
            SampleModel samplemodel = this.spr_u25A1__u2120_/* $VF was: spr□℠ */(k1 = this.spr_u2584__u2120_/* $VF was: spr▄℠ */(i1, flag2), this.spr_u2031_);
            ColorModel colormodel = this.spr_u251B__u2120_/* $VF was: spr┛℠ */(new sprxdea(this.spr_u2031_), this.spr_u2031_, k1, false, false);
            return new ImageTypeSpecifier(colormodel, samplemodel);
         }

         if (this.spr_u201D_ <= 32 && !flag2) {
            int j1 = this.spr_u2449__u2120_/* $VF was: spr⑉℠ */(this.spr_u2018_, 0);
            int j2 = this.spr_u2449__u2120_/* $VF was: spr⑉℠ */(this.spr_u2018_, 1);
            int l2 = this.spr_u2449__u2120_/* $VF was: spr⑉℠ */(this.spr_u2018_, 2);
            int k = this.spr_u2031_ == 4 ? this.spr_u2449__u2120_/* $VF was: spr⑉℠ */(this.spr_u2018_, 3) : 0;
            int l = this.spr_u2584__u2120_/* $VF was: spr▄℠ */(this.spr_u201D_, false);
            boolean flag1 = false;
            if (this.spr_u00B6_ != null && this.spr_u00B6_[0] == 1) {
               flag1 = true;
            }

            return ImageTypeSpecifier.createPacked(ColorSpace.getInstance(1000), j1, j2, l2, k, l, flag1);
         }

         if (this.spr_u2031_ == 3) {
            int[] aint3 = new int[3];
            boolean flag4 = true;
            aint3[0] = 0;
            aint3[1] = 1;
            aint3[2] = 2;
            int[] aint1 = aint3;
            int i2 = this.spr_u2584__u2120_/* $VF was: spr▄℠ */(i1, flag2);
            return ImageTypeSpecifier.createInterleaved(ColorSpace.getInstance(1000), aint1, i2, false, false);
         }

         if (this.spr_u2031_ == 4) {
            int[] aint2 = new int[4];
            boolean flag5 = true;
            aint2[0] = 0;
            aint2[1] = 1;
            aint2[2] = 2;
            aint2[3] = 3;
            int[] aint = aint2;
            int j = this.spr_u2584__u2120_/* $VF was: spr▄℠ */(i1, flag2);
            boolean flag = false;
            if (this.spr_u00B6_ != null && this.spr_u00B6_[0] == 1) {
               flag = true;
            }

            return ImageTypeSpecifier.createInterleaved(ColorSpace.getInstance(1000), aint, j, true, flag);
         }
      }

      return null;
   }

   public sprvlea(sprxhea sprxhea) {
      super();
      int j = 0;
      this.spr_u2026_ = sprxhea.spr_u25A2__u00A9__uFEFF__u2014_/* $VF was: spr▢©﻿— */();
      this.spr_u2020_ = sprxhea.spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */();
      this.spr_u2031_ = sprxhea.spr_u2557__u00AE__uFEFF__u2014_/* $VF was: spr╗®﻿— */();
      this.spr_u2018_ = sprxhea.spr_u215A__u250A_/* $VF was: spr⅚┊ */();
      this.spr_u201C_ = sprxhea.spr_u2580__u00AE__uFEFF__u2014_/* $VF was: spr▀®﻿— */();
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = sprxhea.spr_u25CF__u00AE__uFEFF__u2014_/* $VF was: spr●®﻿— */();
      this.spr_u00B6_ = aint;
      this.spr_u203C_ = sprxhea.spr_u2500__u2527_/* $VF was: spr─┧ */();
      this.spr_u201D_ = 0;

      for (int i = 0; j < this.spr_u2018_.length; j = i) {
         this.spr_u201D_ = this.spr_u201D_ + this.spr_u2018_[i++];
      }
   }

   private int spr_u2584__u2120_(int arg0, boolean arg1) {
      if (arg0 <= 8) {
         return 0;
      } else if (arg0 <= 16) {
         return arg1 ? 2 : 1;
      } else {
         return 3;
      }
   }

   private int spr_u2449__u2120_(int[] arg0, int arg1) {
      int var3 = (1 << arg0[arg1]) - 1;

      int var4;
      for(int var10000 = var4 = arg1 + 1; var10000 < arg0.length; var10000 = var4) {
         var3 <<= arg0[var4++];
      }

      return var3;
   }


    private /* synthetic */ ImageTypeSpecifier spr_u2590__u2120_() {
        int n = this.spr_u201C_[0] == 2 ? 2 : 1;
        boolean bl = false;
        if (this.spr_u00B6_ != null && this.spr_u00B6_[0] == 1) {
            bl = true;
        }
        boolean bl2 = n == 2;
        return ImageTypeSpecifier.createGrayscale(16, n, bl2, bl);
    }


    private /* synthetic */ boolean spr_u2540__uFEFF__u2014__uFEFF__u2014_() {
        return this.spr_u2031_ == 1 && (this.spr_u2018_[0] == 1 || this.spr_u2018_[0] == 2 || this.spr_u2018_[0] == 4 || this.spr_u2018_[0] == 8 || this.spr_u2018_[0] == 16) && this.spr_u203C_ == null;
    }


    private /* synthetic */ ImageTypeSpecifier spr_u201D__uFEFF__u2014__uFEFF__u2014_() {
        int n = 0;
        boolean bl = false;
        if (this.spr_u00B6_ != null && this.spr_u00B6_[0] == 1) {
            bl = true;
        }
        return ImageTypeSpecifier.createGrayscale(8, n, false, bl);
    }


    private /* synthetic */ ImageTypeSpecifier spr_u2532__uFEFF__u2014__uFEFF__u2014_() {
        int n;
        int n2 = 1 << this.spr_u2018_[0];
        byte[] byArray = new byte[n2];
        byte[] byArray2 = new byte[n2];
        byte[] byArray3 = new byte[n2];
        byte[] byArray4 = null;
        boolean bl = false;
        int n3 = n = 0;
        while (n3 < this.spr_u203C_.length) {
            if ((this.spr_u203C_[n] & 0xFFFF) > 255) {
                bl = true;
                break;
            }
            n3 = ++n;
        }
        int n4 = n = 0;
        while (n4 < n2) {
            byte[] byArray5 = byArray;
            if (bl) {
                int n5 = n;
                byArray5[n5] = (byte)((this.spr_u203C_[n5] & 0xFFFF) >> 8 & 0xFF);
                int n6 = n;
                byArray2[n6] = (byte)((this.spr_u203C_[n2 + n6] & 0xFFFF) >> 8 & 0xFF);
                int n7 = n;
                byArray3[n7] = (byte)((this.spr_u203C_[2 * n2 + n7] & 0xFFFF) >> 8 & 0xFF);
            } else {
                byArray5[n] = (byte)this.spr_u203C_[n];
                int n8 = n;
                byArray2[n8] = (byte)this.spr_u203C_[n2 + n8];
                int n9 = n;
                byArray3[n9] = (byte)this.spr_u203C_[2 * n2 + n9];
            }
            n4 = ++n;
        }
        n = this.spr_u2018_[0] <= 8 ? 0 : 1;
        return ImageTypeSpecifier.createIndexed(byArray, byArray2, byArray3, byArray4, this.spr_u2018_[0], n);
    }


    private /* synthetic */ boolean spr_u252C__uFEFF__u2014__uFEFF__u2014_() {
        return this.spr_u2031_ == 4 && this.spr_u2018_[0] == 16 && this.spr_u2018_[1] == 16 && this.spr_u2018_[2] == 16 && this.spr_u2018_[3] == 16;
    }


    private /* synthetic */ boolean spr_u2121__u2120_() {
        return this.spr_u2018_[0] % 8 == 0;
    }


    private /* synthetic */ boolean spr_u253D__u2120_() {
        return this.spr_u2031_ == 3 && this.spr_u2018_[0] == 16 && this.spr_u2018_[1] == 16 && this.spr_u2018_[2] == 16;
    }


    private /* synthetic */ boolean spr_u2521__u2120_() {
        return this.spr_u2031_ == 2 && this.spr_u2018_[0] == 16 && this.spr_u2018_[1] == 16;
    }


    private /* synthetic */ ColorModel spr_u251B__u2120_(ColorSpace arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
        int n;
        int n2;
        int n3;
        int n4 = n3 = arg3 ? 3 : 1;
        if (arg2 == 4 || arg2 == 5) {
            return new ComponentColorModel(arg0, arg3, arg4, n3, arg2);
        }
        int[] nArray = new int[arg1];
        if (arg2 == 0) {
            n2 = 8;
        } else if (arg2 == 2 || arg2 == 1) {
            n2 = 16;
        } else if (arg2 == 3) {
            n2 = 32;
        } else {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprmvo.spr_u2156__u201C_((String)"eNuNUVqJ!\u0012!")).append(arg2).toString());
        }
        int n5 = n = 0;
        while (n5 < arg1) {
            nArray[n++] = n2;
            n5 = n;
        }
        return new ComponentColorModel(arg0, nArray, arg3, arg4, n3, arg2);
    }


    private /* synthetic */ ImageTypeSpecifier spr_u2501__u2120_() {
        boolean bl = false;
        if (this.spr_u00B6_ != null && this.spr_u00B6_[0] == 1) {
            bl = true;
        }
        if (bl) {
            return sprhqfa.spr_u2519__u201D__uFEFF__u2014_();
        }
        return sprhqfa.spr_u2534__u201D__uFEFF__u2014_();
    }


    private /* synthetic */ ImageTypeSpecifier spr_u00B6__uFEFF__u2014__uFEFF__u2014_() {
        int n;
        sprvlea sprvlea2 = this;
        int n2 = sprvlea2.spr_u2449__u2120_(sprvlea2.spr_u2018_, 0);
        int n3 = sprvlea2.spr_u2449__u2120_(sprvlea2.spr_u2018_, 1);
        int n4 = sprvlea2.spr_u2449__u2120_(sprvlea2.spr_u2018_, 2);
        if (sprvlea2.spr_u2031_ == 4) {
            sprvlea sprvlea3 = this;
            n = sprvlea3.spr_u2449__u2120_(sprvlea3.spr_u2018_, 3);
        } else {
            n = 0;
        }
        int n5 = n;
        int n6 = this.spr_u201D_ == 8 ? 0 : 1;
        boolean bl = false;
        if (this.spr_u00B6_ != null && this.spr_u00B6_[0] == 1) {
            bl = true;
        }
        return ImageTypeSpecifier.createPacked(ColorSpace.getInstance(1000), n2, n3, n4, n5, n6, bl);
    }


    private /* synthetic */ boolean spr_u2103__u2120_() {
        return !(this.spr_u2031_ != 3 && this.spr_u2031_ != 4 || this.spr_u201D_ != 8 && this.spr_u201D_ != 16);
    }


    private /* synthetic */ boolean spr_u251B__uFEFF__u2014__uFEFF__u2014_() {
        return this.spr_u2031_ == 3 && this.spr_u2018_[0] == 8 && this.spr_u2018_[1] == 8 && this.spr_u2018_[2] == 8;
    }


    private /* synthetic */ ImageTypeSpecifier spr_u2545__uFEFF__u2014__uFEFF__u2014_() {
        sprvlea sprvlea2;
        int n;
        boolean bl;
        if (this.spr_u2018_[0] == 16) {
            return ImageTypeSpecifier.createFromBufferedImageType(6);
        }
        boolean bl2 = bl = this.spr_u201C_[0] == 2;
        if (this.spr_u2018_[0] <= 8) {
            n = 0;
            sprvlea2 = this;
        } else {
            n = this.spr_u201C_[0] == 2 ? 2 : 1;
            sprvlea2 = this;
        }
        return ImageTypeSpecifier.createGrayscale(sprvlea2.spr_u2018_[0], n, bl);
    }


    private /* synthetic */ ImageTypeSpecifier spr_u244A__u2120_() {
        if (sprpdga.spr_u233B__u2046__uFEFF__u2014_() && this.spr_u2026_ == 5) {
            return sprhqfa.spr_u21A0__u2021__uFEFF__u2014_((sprbfea)sprpmfa.spr_u2522__u201C__uFEFF__u2014_(), (sprbfea)sprpmfa.spr_u2013__u201C__uFEFF__u2014_());
        }
        return ImageTypeSpecifier.createFromBufferedImageType(6);
    }


    private /* synthetic */ ImageTypeSpecifier spr_u2507__uFEFF__u2014__uFEFF__u2014_() {
        ColorModel colorModel;
        boolean bl;
        int n;
        block10: {
            boolean bl2;
            block9: {
                boolean bl3 = true;
                int n2 = n = 1;
                while (n2 < this.spr_u2018_.length) {
                    if (this.spr_u2018_[n] != this.spr_u2018_[n - 1]) {
                        bl2 = bl3 = false;
                        break block9;
                    }
                    n2 = ++n;
                }
                bl2 = bl3;
            }
            if (!bl2) return null;
            n = -1;
            boolean bl4 = false;
            switch (this.spr_u2018_[0]) {
                case 8: {
                    if (this.spr_u201C_[0] == 3) break;
                    n = 0;
                    bl = bl4 = true;
                    break block10;
                }
                case 16: {
                    if (this.spr_u201C_[0] == 3) break;
                    n = this.spr_u201C_[0] == 2 ? 2 : 1;
                    bl = bl4 = true;
                    break block10;
                }
                case 32: {
                    n = this.spr_u201C_[0] == 3 ? 4 : 3;
                    bl4 = true;
                }
            }
            bl = bl4;
        }
        if (!bl) return null;
        sprvlea sprvlea2 = this;
        SampleModel sampleModel = sprvlea2.spr_u25A1__u2120_(n, sprvlea2.spr_u2031_);
        if (sprvlea2.spr_u2031_ >= 1 && this.spr_u2031_ <= 4 && (n == 3 || n == 4)) {
            ColorSpace colorSpace = this.spr_u2031_ <= 2 ? ColorSpace.getInstance(1003) : ColorSpace.getInstance(1000);
            boolean bl5 = this.spr_u2031_ % 2 == 0;
            boolean bl6 = false;
            if (bl5 && this.spr_u00B6_ != null && this.spr_u00B6_[0] == 1) {
                bl6 = true;
            }
            colorModel = this.spr_u251B__u2120_(colorSpace, this.spr_u2031_, n, bl5, bl6);
            return new ImageTypeSpecifier(colorModel, sampleModel);
        }
        sprxdea sprxdea2 = new sprxdea(this.spr_u2031_);
        sprvlea sprvlea3 = this;
        colorModel = sprvlea3.spr_u251B__u2120_((ColorSpace)sprxdea2, sprvlea3.spr_u2031_, n, false, false);
        return new ImageTypeSpecifier(colorModel, sampleModel);
    }


    private /* synthetic */ SampleModel spr_u25A1__u2120_(int arg0, int arg1) {
        int n;
        int[] nArray = new int[arg1];
        int n2 = n = 0;
        while (n2 < arg1) {
            int n3 = n++;
            nArray[n3] = n3;
            n2 = n;
        }
        int n4 = arg1;
        return new PixelInterleavedSampleModel(arg0, 1, 1, n4, n4, nArray);
    }


    private /* synthetic */ boolean spr_u2541__u2120_() {
        return this.spr_u2031_ == 2 && this.spr_u2018_[0] == 8 && this.spr_u2018_[1] == 8;
    }


    private /* synthetic */ ImageTypeSpecifier spr_u2547__uFEFF__u2014__uFEFF__u2014_() {
        return ImageTypeSpecifier.createFromBufferedImageType(5);
    }


    private /* synthetic */ boolean spr_u2527__uFEFF__u2014__uFEFF__u2014_() {
        return this.spr_u2031_ == 1 && (this.spr_u2018_[0] == 1 || this.spr_u2018_[0] == 2 || this.spr_u2018_[0] == 4 || this.spr_u2018_[0] == 8 || this.spr_u2018_[0] == 16) && this.spr_u203C_ != null;
    }


    private /* synthetic */ boolean spr_u252E__uFEFF__u2014__uFEFF__u2014_() {
        return this.spr_u2031_ == 4 && this.spr_u2018_[0] == 8 && this.spr_u2018_[1] == 8 && this.spr_u2018_[2] == 8 && this.spr_u2018_[3] == 8;
    }


    private /* synthetic */ ImageTypeSpecifier spr_u201C__uFEFF__u2014__uFEFF__u2014_() {
        return sprhqfa.spr_u253B__u201D__uFEFF__u2014_();
    }

}
