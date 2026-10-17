package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.IIOException;
import javax.imageio.ImageReadParam;
import javax.imageio.event.IIOReadProgressListener;
import javax.imageio.stream.ImageInputStream;

public final class sprimea {
   private IIOReadProgressListener spr_u2243_ = null;
   private final int[] spr_u2327_;
   private int spr_u232B_;
   private sprlgea[][] spr_u2339_;
   private final int[] spr_u21A0_;
   private int spr_u233B_;
   private int spr_u224C_;
   private int spr_u232D_;
   private static final int spr_u222E_ = 4;
   private int spr_u232C_;
   private int spr_u224B_;
   private final byte[] spr_uFE34_;
   private static final int spr_u2042_ = 4;
   private static final int spr_u2030_ = 4;
   private int spr_uFE3C_;
   private int spr_u2023_;
   private int spr_u2013_;
   private static final int spr_uFEFF__u2014_ = 8;
   private final byte[] spr_u00AC_;
   private static final int spr_uFE3B_ = 3;
   private int spr_u203B_;
   private int spr_u00A7_;
   private boolean spr_u2046_;
   private int spr_u2122_;
   private int spr_u2021_;
   private int spr_u2022_;
   private int spr_u00AE_;
   private final int[][][][] spr_u00A9_;
   private int spr_u2019_;
   private int[] spr_u00B6_;
   private static final int spr_u201C_ = 12;
   private int spr_u2018_;
   private final List<sprvfea> spr_u2020_;
   private final ImageInputStream spr_u2026_;
   private sprvfea spr_u203C_;
   private long spr_u201D_;
   private sprdiea spr_u2031_;

   public sprhiea spr_u2446__u2121_/* $VF was: spr⑆℡ */(sprhiea sprhiea, sprcdea sprcdea) {
      sprlgea sprlgeaxx = sprhiea.spr_u2021__u2121_/* $VF was: spr‡℡ */();
      int i = sprlgeaxx.spr_u2513__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┓﻿—﻿— */(sprhiea);
      int j = sprlgeaxx.spr_u2157__u2121_/* $VF was: spr⅗℡ */(sprhiea);
      if (sprcdea == sprcdea.spr_u2020_) {
         if (j == 0 && i < 3) {
            return this.spr_u222E__u2121_/* $VF was: spr∮℡ */(sprlgeaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprlgeaxx.spr_u3181_() - 1).spr_u2122__u2120_/* $VF was: spr™℠ */(sprcdea, i + 1, 3);
         }

         if (j == 0 && i == 3) {
            sprlgea sprlgeax;
            sprlgea sprlgeaxx__local64_21 = sprlgeax = this.spr_u222E__u2121_/* $VF was: spr∮℡ */(sprlgeaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + 1, sprlgeaxx.spr_u3181_() - 1);
            sprhiea sprhieax = sprlgeaxx__local64_21.spr_u2122__u2120_/* $VF was: spr™℠ */(sprcdea, 0, 3);
            if (sprlgeaxx__local64_21.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() == this.spr_uFE3C__u2120_/* $VF was: spr︼℠ */()) {
               int[][] aint = new int[4][4];

               int k;
               int l;
               for (int i1 = k = 0; i1 < 4; i1 = ++k) {
                  for (int j1 = l = 0; j1 < 4; j1 = ++l) {
                     if (sprlgeax.spr_u3181_() < 0) {
                        aint[l][k] = 127;
                     } else {
                        aint[l][k] = this.spr_u222E__u2121_/* $VF was: spr∮℡ */(sprlgeaxx__local64_21.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprlgeaxx__local64_21.spr_u3181_() - 1)
                           .spr_u2122__u2120_/* $VF was: spr™℠ */(sprcdea.spr_u2020_, 3, 3)
                           .spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][3];
                     }
                  }
               }

               (sprhieax = new sprhiea(sprlgeax, null, null, sprcdea.spr_u2020_)).spr_u2328__u2120_/* $VF was: spr⌨℠ */(aint);
            }

            return sprhieax;
         } else {
            if (j > 0 && i < 3) {
               return sprlgeaxx.spr_u2122__u2120_/* $VF was: spr™℠ */(sprcdea, i + 1, j - 1);
            }

            sprhiea sprhieax = sprlgeaxx.spr_u2122__u2120_/* $VF was: spr™℠ */(sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */(), 3, 0);
            return this.spr_u2446__u2121_/* $VF was: spr⑆℡ */(sprhieax, sprcdea);
         }
      } else {
         throw new IllegalArgumentException(sprmye.spr_u2156__u201C_/* $VF was: spr⅖“ */("-1+p&>?%;jo7*$\u000e2 &*\u0002&7'$\u001c%-\u0012#?,;gy"));
      }
   }

   public sprvfea spr_u2594__u2121_/* $VF was: spr▔℡ */() throws IOException {
      this.spr_u203C_.spr_u252E__u2120_/* $VF was: spr┮℠ */();
      return this.spr_u203C_;
   }

   public sprimea(ImageInputStream imageinputstream) throws IOException {
      int[] aint1 = new int[4];
      boolean flag3 = true;
      this.spr_u21A0_ = aint1;
      this.spr_u00A7_ = 0;
      int[] aint = new int[4];
      boolean flag2 = true;
      this.spr_u2327_ = aint;
      byte[] abyte1 = new byte[3];
      boolean flag1 = true;
      this.spr_uFE34_ = abyte1;
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u00AC_ = abyte;
      this.spr_u2026_ = imageinputstream;
      this.spr_u201D_ = this.spr_u2026_.getStreamPosition();
      this.spr_u00A9_ = sprbkea.spr_u2020__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr†﻿—﻿— */();
      this.spr_u2020_ = new ArrayList<>();
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u224C_;
   }

   public int spr_u2589__u2122_/* $VF was: spr▉™ */() {
      return this.spr_u2019_;
   }

   public sprdiea spr_u2592__u2121_/* $VF was: spr▒℡ */() {
      return this.spr_u2031_;
   }

   public int spr_u2156__u2122_/* $VF was: spr⅖™ */() {
      return this.spr_uFE3C_;
   }

   public boolean spr_u232D__u2121_/* $VF was: spr⌭℡ */(WritableRaster writableraster, ImageReadParam imagereadparam) throws IOException {
      this.spr_u2031_ = new sprdiea();
      int i;
      this.spr_u2019_ = this.spr_u2530__u2121_/* $VF was: spr┰℡ */(i = this.spr_u2026_.readUnsignedByte(), 0);
      if (this.spr_u2019_ != 0) {
         return false;
      }

      int j = (this.spr_u2530__u2121_/* $VF was: spr┰℡ */(i, 1) << 1) + (this.spr_u2530__u2121_/* $VF was: spr┰℡ */(i, 2) << 1) + this.spr_u2530__u2121_/* $VF was: spr┰℡ */(i, 3);
      int k = this.spr_u2530__u2121_/* $VF was: spr┰℡ */(i, 5) + (this.spr_u2530__u2121_/* $VF was: spr┰℡ */(i, 6) << 1) + (this.spr_u2530__u2121_/* $VF was: spr┰℡ */(i, 7) << 2);
      i = this.spr_u2026_.readUnsignedByte();
      k += i << 3;
      i = this.spr_u2026_.readUnsignedByte();
      k += i << 11;
      i = this.spr_u2026_.readUnsignedByte();
      i = this.spr_u2026_.readUnsignedByte();
      i = this.spr_u2026_.readUnsignedByte();
      int l = this.spr_u2026_.readUnsignedByte();
      i = this.spr_u2026_.readUnsignedByte();
      int j3;
      this.spr_u00AE_ = (j3 = l + (i << 8)) & 16383;
      int i1 = this.spr_u2026_.readUnsignedByte();
      i = this.spr_u2026_.readUnsignedByte();
      int k3;
      this.spr_u224C_ = (k3 = i1 + (i << 8)) & 16383;
      int j1 = this.spr_u00AE_;
      int k1 = this.spr_u224C_;
      if ((j1 & 15) != 0) {
         j1 += 16 - (j1 & 15);
      }

      if ((k1 & 15) != 0) {
         k1 += 16 - (k1 & 15);
      }

      this.spr_uFE3C_ = k1 >> 4;
      this.spr_u2122_ = j1 >> 4;
      this.spr_u2030__u2120_/* $VF was: spr‰℠ */();
      this.spr_u201D_ = this.spr_u2026_.getStreamPosition();
      sprvfea sprvfea = new sprvfea(this.spr_u2026_, this.spr_u201D_);
      if (this.spr_u2019_ == 0) {
         int l1 = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
         int i2 = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
      }

      this.spr_u224B_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
      if (this.spr_u224B_ > 0) {
         this.spr_u2021_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
         this.spr_u232C_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
         if (this.spr_u232C_ > 0) {
            int i9 = 0;
            this.spr_u2013_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();

            for (int l3 = 0; i9 < 4; i9 = l3) {
               int i5 = 0;
               if (sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0) {
                  i5 = sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(sprbkea.spr_u224B_[0]);
                  if (sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0) {
                     i5 = -i5;
                  }
               }

               this.spr_u2031_.spr_u2539__u2121_/* $VF was: spr┹℡ */()[l3++].spr_u215A__u2121_/* $VF was: spr⅚℡ */(i5);
            }

            int i4;
            for (int k6 = i4 = 0; k6 < 4; k6 = i4) {
               int j5 = 0;
               if (sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0) {
                  j5 = sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(sprbkea.spr_u224B_[1]);
                  if (sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0) {
                     j5 = -j5;
                  }
               }

               this.spr_u2031_.spr_u2539__u2121_/* $VF was: spr┹℡ */()[i4++].spr_u2578__u2121_/* $VF was: spr╸℡ */(j5);
            }

            if (this.spr_u2021_ > 0) {
               i9 = 0;
               int[] aint = new int[3];
               boolean flag1 = true;
               this.spr_u00B6_ = aint;

               for (int j4 = 0; i9 < 3; i9 = j4) {
                  int k5 = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0 ? sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(8) : 255;
                  this.spr_u00B6_[j4++] = k5;
               }
            }
         }
      }

      this.spr_u2046_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() != 0;
      this.spr_u2022_ = sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(6);
      this.spr_u2023_ = sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(3);
      this.spr_u203B_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
      if (this.spr_u203B_ > 0) {
         this.spr_u232D_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
         if (this.spr_u232D_ > 0) {
            int k4;
            for (int l6 = k4 = 0; l6 < 4; l6 = ++k4) {
               if (sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0) {
                  this.spr_u2327_[k4] = sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(6);
                  if (sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0) {
                     this.spr_u2327_[k4] = this.spr_u2327_[k4] * -1;
                  }
               }
            }

            for (int i7 = k4 = 0; i7 < 4; i7 = ++k4) {
               if (sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0) {
                  this.spr_u21A0_[k4] = sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(6);
                  if (sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */() > 0) {
                     this.spr_u21A0_[k4] = this.spr_u21A0_[k4] * -1;
                  }
               }
            }
         }
      }

      this.spr_u2030__u2121_/* $VF was: spr‰℡ */(sprvfea, k, this.spr_u201D_);
      sprvfea.spr_u252E__u2120_/* $VF was: spr┮℠ */();
      boolean flag;
      sprimea sprimea;
      if (this.spr_u224B_ == 1) {
         flag = true;
         sprimea = this;
      } else {
         flag = false;
         sprimea = this;
      }

      this.spr_u2031_.spr_u2510__u2121_/* $VF was: spr┐℡ */(sprvfea, flag, sprimea.spr_u2013_ == 1);
      if (this.spr_u2019_ != 0) {
         throw new IllegalArgumentException(
            sprxan.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "?\u000e\u0019O\u0014\u0001\r\u001a\tU]!\u0012\u001b]\u000e\u0013O4\u0001\t\u001d\u001cO\u001b\u001d\u001c\u0002\u0018"
            )
         );
      }

      this.spr_u2018_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
      if (this.spr_u2018_ > 0) {
      }

      this.spr_u233B_ = 0;
      if (this.spr_u2019_ == 0) {
         this.spr_u233B_ = 1;
      } else {
         this.spr_u233B_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
      }

      int l4;
      int l5;
      for (int j7 = l4 = 0; j7 < 4; j7 = ++l4) {
         int j2;
         for (int k7 = l5 = 0; k7 < 8; k7 = ++l5) {
            int k2;
            for (int l7 = j2 = 0; l7 < 3; l7 = ++j2) {
               for (int i8 = k2 = 0; i8 < 11; i8 = ++k2) {
                  if (sprvfea.spr_u2514__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr└﻿—﻿— */(sprbkea.spr_u2018_[l4][l5][j2][k2]) > 0) {
                     int l2 = sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(8);
                     this.spr_u00A9_[l4][l5][j2][k2] = l2;
                  }
               }
            }
         }
      }

      this.spr_u232B_ = sprvfea.spr_u2018__u2517_/* $VF was: spr‘┗ */();
      if (this.spr_u2019_ != 0) {
         throw new IIOException(sprmye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012.4o9! :$up\u0001?;p.>o\u0019!$=1o6=1\"5"));
      }

      this.spr_u2120__u2122_/* $VF was: spr℠™ */(sprvfea);
      l4 = 0;
      l5 = 1 << this.spr_u00A7_;
      Rectangle rectangle = imagereadparam != null && imagereadparam.getSourceRegion() != null ? imagereadparam.getSourceRegion() : writableraster.getBounds();
      int i6 = imagereadparam != null ? imagereadparam.getSourceXSubsampling() : 1;
      int j6 = imagereadparam != null ? imagereadparam.getSourceYSubsampling() : 1;

      int i3;
      for (int j8 = i3 = 0; j8 < this.spr_uFE3C_; j8 = i3) {
         if (l5 > 1) {
            this.spr_u203C_ = this.spr_u2020_.get(l4);
            l4++;
            this.spr_u203C_.spr_u252E__u2120_/* $VF was: spr┮℠ */();
            if (l4 == l5) {
               l4 = 0;
            }
         }

         int l8 = i3;
         int k8 = i3++;
         this.spr_u2103__u2121_/* $VF was: spr℃℡ */(l8, writableraster, rectangle, i6, j6);
         this.spr_u2588__u2121_/* $VF was: spr█℡ */(k8);
      }

      return true;
   }

   public int spr_uFE3C__u2120_/* $VF was: spr︼℠ */() {
      return this.spr_u2122_;
   }

   public BufferedImage spr_u258C__u2121_/* $VF was: spr▌℡ */() {
      BufferedImage bufferedimage;
      WritableRaster writableraster = (bufferedimage = new BufferedImage(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 1))
         .getWritableTile(0, 0);

      int i;
      int j;
      for (int k1 = i = 0; k1 < this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(); k1 = ++i) {
         for (k1 = j = 0; k1 < this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(); k1 = j) {
            int[] aint1 = new int[3];
            boolean flag = true;
            int[] aint = aint1;
            int k = 127
               + this.spr_u222E__u2121_/* $VF was: spr∮℡ */(i / 16, j / 16).spr_u2122__u2120_/* $VF was: spr™℠ */(sprcdea.spr_u2020_, i % 16 / 4, j % 16 / 4).spr_u2122__u2121_/* $VF was: spr™℡ */()[i
                  % 4][j % 4];
            int l = 127
               + this.spr_u222E__u2121_/* $VF was: spr∮℡ */(i / 16, j / 16)
                  .spr_u2122__u2120_/* $VF was: spr™℠ */(sprcdea.spr_u201D_, i / 2 % 8 / 4, j / 2 % 8 / 4)
                  .spr_u2122__u2121_/* $VF was: spr™℡ */()[i / 2 % 4][j / 2 % 4];
            int i1 = 127
               + this.spr_u222E__u2121_/* $VF was: spr∮℡ */(i / 16, j / 16)
                  .spr_u2122__u2120_/* $VF was: spr™℠ */(sprcdea.spr_u203C_, i / 2 % 8 / 4, j / 2 % 8 / 4)
                  .spr_u2122__u2121_/* $VF was: spr™℡ */()[i / 2 % 4][j / 2 % 4];
            k1 = 0;
            aint[0] = (int)(1.164 * (k - 16) + 1.596 * (i1 - 128));
            aint[1] = (int)(1.164 * (k - 16) - 0.813 * (i1 - 128) - 0.391 * (l - 128));
            aint[2] = (int)(1.164 * (k - 16) + 2.018 * (l - 128));

            for (int j1 = 0; k1 < 3; k1 = ++j1) {
               if (aint[j1] < 0) {
                  aint[j1] = 0;
               }

               if (aint[j1] > 255) {
                  aint[j1] = 255;
               }
            }

            writableraster.setPixel(i, j++, aint);
         }
      }

      return bufferedimage;
   }

   public int[][][][] spr_u250B__u2121_/* $VF was: spr┋℡ */() {
      return this.spr_u00A9_;
   }

   public sprlgea spr_u222E__u2121_/* $VF was: spr∮℡ */(int i, int j) {
      return this.spr_u2339_[j + 1][i + 1];
   }

   public sprhiea spr_u3180__u2121_/* $VF was: sprㆀ℡ */(sprhiea sprhiea, sprcdea sprcdea) {
      sprhiea sprhieax;
      if ((sprhieax = sprhiea.spr_u2580__u2509_/* $VF was: spr▀┉ */()) == null) {
         sprlgea sprlgeax = sprhiea.spr_u2021__u2121_/* $VF was: spr‡℡ */();
         int i = sprlgeax.spr_u2157__u2121_/* $VF was: spr⅗℡ */(sprhiea);
         sprlgea sprlgeax__local404_18 = this.spr_u222E__u2121_/* $VF was: spr∮℡ */(sprlgeax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - 1, sprlgeax.spr_u3181_());

         for (sprcdea sprcdeax = sprcdea; sprcdeax == sprcdea.spr_u2031_ && sprlgeax__local404_18.spr_u2506__u2120_/* $VF was: spr┆℠ */() == 4; sprcdeax = sprcdea) {
            sprlgeax__local404_18 = this.spr_u222E__u2121_/* $VF was: spr∮℡ */(sprlgeax__local404_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - 1, sprlgeax__local404_18.spr_u3181_());
         }

         sprhieax = sprlgeax__local404_18.spr_u2022__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr•﻿—﻿— */(i, sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */());
      }

      return sprhieax;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u00AE_;
   }

   public sprhiea spr_u215A__u2122_/* $VF was: spr⅚™ */(sprhiea sprhiea, sprcdea sprcdea) {
      sprhiea sprhieax;
      if ((sprhieax = sprhiea.spr_u2022__u2121_/* $VF was: spr•℡ */()) == null) {
         sprlgea sprlgeax = sprhiea.spr_u2021__u2121_/* $VF was: spr‡℡ */();
         int i = sprlgeax.spr_u2513__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┓﻿—﻿— */(sprhiea);
         sprlgea sprlgeax__local425_18 = this.spr_u222E__u2121_/* $VF was: spr∮℡ */(sprlgeax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprlgeax.spr_u3181_() - 1);

         for (sprcdea sprcdeax = sprcdea; sprcdeax == sprcdea.spr_u2031_ && sprlgeax__local425_18.spr_u2506__u2120_/* $VF was: spr┆℠ */() == 4; sprcdeax = sprcdea) {
            sprlgeax__local425_18 = this.spr_u222E__u2121_/* $VF was: spr∮℡ */(sprlgeax__local425_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprlgeax__local425_18.spr_u3181_() - 1);
         }

         sprhieax = sprlgeax__local425_18.spr_u233B__u2120_/* $VF was: spr⌻℠ */(i, sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */());
      }

      return sprhieax;
   }

   public void spr_u2122__u2120_/* $VF was: spr™℠ */(IIOReadProgressListener iioreadprogresslistener) {
      this.spr_u2243_ = iioreadprogresslistener;
   }

   private int spr_u2530__u2121_(int arg0, int arg1) {
      return (arg0 & 1 << arg1) != 0 ? 1 : 0;
   }

   private void spr_u2588__u2121_(int arg0) {
      javax.imageio.event.IIOReadProgressListener recoveredValue0 = this.spr_u2243_;
      if (recoveredValue0 == null) {
         return;
      } else {
         int recoveredValue1 = (arg0 + 1);
         float recoveredValue2 = (float)(recoveredValue1);
         int recoveredValue3 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2156__u2122_();
         float recoveredValue4 = (float)(recoveredValue3);
         float recoveredValue5 = (recoveredValue2 / recoveredValue4);
         float recoveredValue6 = (100.0F * recoveredValue5);
         float recoveredValue7 = recoveredValue6;
         javax.imageio.event.IIOReadProgressListener recoveredValue8 = this.spr_u2243_;
         ((javax.imageio.event.IIOReadProgressListener)(recoveredValue8)).imageProgress((javax.imageio.ImageReader)(null), (float)(recoveredValue7));
         return;
      }
   }

   private void spr_u2030__u2121_(com.spire.presentation.packages.sprvfea arg0, int arg1, long arg2) throws java.io.IOException {
      long recoveredValue0 = (long)(arg1);
      long recoveredValue1 = (arg2 + recoveredValue0);
      long recoveredValue2 = recoveredValue1;
      long recoveredValue3 = recoveredValue1;
      int recoveredValue4 = ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u232E__uFEFF__u2014__uFEFF__u2014_((int)(2));
      ((com.spire.presentation.packages.sprimea)(this)).spr_u00A7_ = recoveredValue4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprimea)(this)).spr_u00A7_;
      int recoveredValue6 = (1 << recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue6 <= 1) {
         int recoveredValue8 = 0;
         long recoveredValue9 = (long)(recoveredValue3);
         int recoveredValue10 = (int)(recoveredValue8);
         int recoveredValue11 = (int)(0);
         looprecoveredValue12: while (true) {
            if (recoveredValue11 >= recoveredValue7) {
               java.util.List recoveredValue13 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2020_;
               java.lang.Object recoveredValue14 = ((java.util.List)(recoveredValue13)).get((int)(0));
               com.spire.presentation.packages.sprvfea recoveredValue15 = (com.spire.presentation.packages.sprvfea)(recoveredValue14);
               ((com.spire.presentation.packages.sprimea)(this)).spr_u203C_ = recoveredValue15;
               return;
            } else {
               int recoveredValue16 = (recoveredValue7 - 1);
               if (recoveredValue10 >= recoveredValue16) {
                  javax.imageio.stream.ImageInputStream recoveredValue17 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2026_;
                  long recoveredValue18 = ((javax.imageio.stream.ImageInputStream)(recoveredValue17)).length();
                  long recoveredValue19 = (recoveredValue18 - recoveredValue9);
                  long recoveredValue20 = recoveredValue19;
                  java.util.List recoveredValue21 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprvfea recoveredValue24 = new com.spire.presentation.packages.sprvfea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprimea)(this)).spr_u2026_)), (long)(recoveredValue9));
                  boolean recoveredValue25 = ((java.util.List)(recoveredValue21)).add((java.lang.Object)(recoveredValue24));
                  int recoveredValue26 = recoveredValue10 + (1);
                  long recoveredValue27 = (recoveredValue9 + recoveredValue20);
                  long recoveredValue28 = recoveredValue27;
                  long recoveredValue29 = (long)(recoveredValue28);
                  int recoveredValue30 = (int)(recoveredValue26);
                  int recoveredValue31 = (int)(recoveredValue26);
                  recoveredValue9 = recoveredValue29;
                  recoveredValue10 = recoveredValue30;
                  recoveredValue11 = recoveredValue31;
                  continue looprecoveredValue12;
               } else {
                  long recoveredValue32 = (long)(recoveredValue10);
                  long recoveredValue33 = (recoveredValue32 * 3L);
                  long recoveredValue34 = (recoveredValue2 + recoveredValue33);
                  int recoveredValue35 = this.spr_u2120__u2121_((long)(recoveredValue34));
                  long recoveredValue36 = (long)(recoveredValue35);
                  long recoveredValue37 = recoveredValue36;
                  ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u252E__u2120_();
                  java.util.List recoveredValue38 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprvfea recoveredValue41 = new com.spire.presentation.packages.sprvfea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprimea)(this)).spr_u2026_)), (long)(recoveredValue9));
                  boolean recoveredValue42 = ((java.util.List)(recoveredValue38)).add((java.lang.Object)(recoveredValue41));
                  int recoveredValue43 = recoveredValue10 + (1);
                  long recoveredValue44 = (recoveredValue9 + recoveredValue37);
                  long recoveredValue45 = recoveredValue44;
                  long recoveredValue46 = (long)(recoveredValue45);
                  int recoveredValue47 = (int)(recoveredValue43);
                  int recoveredValue48 = (int)(recoveredValue43);
                  recoveredValue9 = recoveredValue46;
                  recoveredValue10 = recoveredValue47;
                  recoveredValue11 = recoveredValue48;
                  continue looprecoveredValue12;
               }
            }
         }
      } else {
         int recoveredValue49 = (recoveredValue7 - 1);
         long recoveredValue50 = (long)(recoveredValue49);
         long recoveredValue51 = (3L * recoveredValue50);
         long recoveredValue52 = (recoveredValue3 + recoveredValue51);
         long recoveredValue53 = recoveredValue52;
         int recoveredValue54 = 0;
         long recoveredValue55 = (long)(recoveredValue53);
         int recoveredValue56 = (int)(recoveredValue54);
         int recoveredValue57 = (int)(0);
         looprecoveredValue58: while (true) {
            if (recoveredValue57 >= recoveredValue7) {
               java.util.List recoveredValue59 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2020_;
               java.lang.Object recoveredValue60 = ((java.util.List)(recoveredValue59)).get((int)(0));
               com.spire.presentation.packages.sprvfea recoveredValue61 = (com.spire.presentation.packages.sprvfea)(recoveredValue60);
               ((com.spire.presentation.packages.sprimea)(this)).spr_u203C_ = recoveredValue61;
               return;
            } else {
               int recoveredValue62 = (recoveredValue7 - 1);
               if (recoveredValue56 >= recoveredValue62) {
                  javax.imageio.stream.ImageInputStream recoveredValue63 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2026_;
                  long recoveredValue64 = ((javax.imageio.stream.ImageInputStream)(recoveredValue63)).length();
                  long recoveredValue65 = (recoveredValue64 - recoveredValue55);
                  long recoveredValue66 = recoveredValue65;
                  java.util.List recoveredValue67 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprvfea recoveredValue70 = new com.spire.presentation.packages.sprvfea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprimea)(this)).spr_u2026_)), (long)(recoveredValue55));
                  boolean recoveredValue71 = ((java.util.List)(recoveredValue67)).add((java.lang.Object)(recoveredValue70));
                  int recoveredValue72 = recoveredValue56 + (1);
                  long recoveredValue73 = (recoveredValue55 + recoveredValue66);
                  long recoveredValue74 = recoveredValue73;
                  long recoveredValue75 = (long)(recoveredValue74);
                  int recoveredValue76 = (int)(recoveredValue72);
                  int recoveredValue77 = (int)(recoveredValue72);
                  recoveredValue55 = recoveredValue75;
                  recoveredValue56 = recoveredValue76;
                  recoveredValue57 = recoveredValue77;
                  continue looprecoveredValue58;
               } else {
                  long recoveredValue78 = (long)(recoveredValue56);
                  long recoveredValue79 = (recoveredValue78 * 3L);
                  long recoveredValue80 = (recoveredValue2 + recoveredValue79);
                  int recoveredValue81 = this.spr_u2120__u2121_((long)(recoveredValue80));
                  long recoveredValue82 = (long)(recoveredValue81);
                  long recoveredValue83 = recoveredValue82;
                  ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u252E__u2120_();
                  java.util.List recoveredValue84 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprvfea recoveredValue87 = new com.spire.presentation.packages.sprvfea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprimea)(this)).spr_u2026_)), (long)(recoveredValue55));
                  boolean recoveredValue88 = ((java.util.List)(recoveredValue84)).add((java.lang.Object)(recoveredValue87));
                  int recoveredValue89 = recoveredValue56 + (1);
                  long recoveredValue90 = (recoveredValue55 + recoveredValue83);
                  long recoveredValue91 = recoveredValue90;
                  long recoveredValue92 = (long)(recoveredValue91);
                  int recoveredValue93 = (int)(recoveredValue89);
                  int recoveredValue94 = (int)(recoveredValue89);
                  recoveredValue55 = recoveredValue92;
                  recoveredValue56 = recoveredValue93;
                  recoveredValue57 = recoveredValue94;
                  continue looprecoveredValue58;
               }
            }
         }
      }
   }

   private void spr_u2103__u2121_(int arg0, java.awt.image.WritableRaster arg1, java.awt.Rectangle arg2, int arg3, int arg4) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2022_;
      if (recoveredValue0 == 0) {
         int recoveredValue1 = 0;
         java.lang.Object recoveredValue2 = null;
         com.spire.presentation.packages.sprlgea[][] recoveredValue3 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2339_;
         com.spire.presentation.packages.sprlgea[] recoveredValue4 = recoveredValue3[arg0];
         com.spire.presentation.packages.sprlgea[] recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprlgea[][] recoveredValue6 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2339_;
         int recoveredValue7 = (arg0 + 1);
         com.spire.presentation.packages.sprlgea[] recoveredValue8 = recoveredValue6[recoveredValue7];
         com.spire.presentation.packages.sprlgea[] recoveredValue9 = recoveredValue8;
         int recoveredValue10 = 0;
         com.spire.presentation.packages.sprlgea recoveredValue11 = (com.spire.presentation.packages.sprlgea)((com.spire.presentation.packages.sprlgea)(recoveredValue2));
         int recoveredValue12 = (int)(recoveredValue10);
         int recoveredValue13 = (int)(0);
         looprecoveredValue14: while (true) {
            int recoveredValue15 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2122_;
            if (recoveredValue13 >= recoveredValue15) {
               return;
            } else {
               int recoveredValue16 = (recoveredValue12 + 1);
               com.spire.presentation.packages.sprlgea recoveredValue17 = recoveredValue9[recoveredValue16];
               com.spire.presentation.packages.sprlgea recoveredValue18 = recoveredValue17;
               ((com.spire.presentation.packages.sprlgea)(recoveredValue18)).spr_u222F__u2121_((com.spire.presentation.packages.sprimea)(this));
               ((com.spire.presentation.packages.sprlgea)(recoveredValue18)).spr_u215E__u2122_((com.spire.presentation.packages.sprimea)(this));
               if (recoveredValue1 == 0) {
                  int recoveredValue19 = recoveredValue12 + (1);
                  this.spr_u21C7__u2120_((com.spire.presentation.packages.sprlgea)(recoveredValue18), (java.awt.image.WritableRaster)(arg1), (java.awt.Rectangle)(arg2), (int)(arg3), (int)(arg4));
                  com.spire.presentation.packages.sprlgea recoveredValue20 = recoveredValue18;
                  com.spire.presentation.packages.sprlgea recoveredValue21 = (com.spire.presentation.packages.sprlgea)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue19);
                  int recoveredValue23 = (int)(recoveredValue19);
                  recoveredValue11 = recoveredValue21;
                  recoveredValue12 = recoveredValue22;
                  recoveredValue13 = recoveredValue23;
                  continue looprecoveredValue14;
               } else {
                  if (arg0 <= 0) {
                     java.lang.Object recoveredValue24 = null;
                     int recoveredValue25 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2019_;
                     boolean recoveredValue26 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2046_;
                     int recoveredValue27 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2023_;
                     com.spire.presentation.packages.sprpmea.spr_u2556__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprlgea)(recoveredValue18), (com.spire.presentation.packages.sprlgea)(recoveredValue11), (com.spire.presentation.packages.sprlgea)((com.spire.presentation.packages.sprlgea)(recoveredValue24)), (int)(recoveredValue25), (boolean)(recoveredValue26), (int)(recoveredValue27));
                     int recoveredValue28 = recoveredValue12 + (1);
                     this.spr_u21C7__u2120_((com.spire.presentation.packages.sprlgea)(recoveredValue18), (java.awt.image.WritableRaster)(arg1), (java.awt.Rectangle)(arg2), (int)(arg3), (int)(arg4));
                     com.spire.presentation.packages.sprlgea recoveredValue29 = recoveredValue18;
                     com.spire.presentation.packages.sprlgea recoveredValue30 = (com.spire.presentation.packages.sprlgea)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue28);
                     int recoveredValue32 = (int)(recoveredValue28);
                     recoveredValue11 = recoveredValue30;
                     recoveredValue12 = recoveredValue31;
                     recoveredValue13 = recoveredValue32;
                     continue looprecoveredValue14;
                  } else {
                     int recoveredValue33 = (recoveredValue12 + 1);
                     com.spire.presentation.packages.sprlgea recoveredValue34 = recoveredValue5[recoveredValue33];
                     com.spire.presentation.packages.sprlgea recoveredValue35 = recoveredValue34;
                     int recoveredValue36 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2019_;
                     boolean recoveredValue37 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2046_;
                     int recoveredValue38 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2023_;
                     com.spire.presentation.packages.sprpmea.spr_u2556__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprlgea)(recoveredValue18), (com.spire.presentation.packages.sprlgea)(recoveredValue11), (com.spire.presentation.packages.sprlgea)(recoveredValue35), (int)(recoveredValue36), (boolean)(recoveredValue37), (int)(recoveredValue38));
                     int recoveredValue39 = recoveredValue12 + (1);
                     this.spr_u21C7__u2120_((com.spire.presentation.packages.sprlgea)(recoveredValue18), (java.awt.image.WritableRaster)(arg1), (java.awt.Rectangle)(arg2), (int)(arg3), (int)(arg4));
                     com.spire.presentation.packages.sprlgea recoveredValue40 = recoveredValue18;
                     com.spire.presentation.packages.sprlgea recoveredValue41 = (com.spire.presentation.packages.sprlgea)(recoveredValue40);
                     int recoveredValue42 = (int)(recoveredValue39);
                     int recoveredValue43 = (int)(recoveredValue39);
                     recoveredValue11 = recoveredValue41;
                     recoveredValue12 = recoveredValue42;
                     recoveredValue13 = recoveredValue43;
                     continue looprecoveredValue14;
                  }
               }
            }
         }
      } else {
         int recoveredValue44 = 1;
         java.lang.Object recoveredValue45 = null;
         com.spire.presentation.packages.sprlgea[][] recoveredValue46 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2339_;
         com.spire.presentation.packages.sprlgea[] recoveredValue47 = recoveredValue46[arg0];
         com.spire.presentation.packages.sprlgea[] recoveredValue48 = recoveredValue47;
         com.spire.presentation.packages.sprlgea[][] recoveredValue49 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2339_;
         int recoveredValue50 = (arg0 + 1);
         com.spire.presentation.packages.sprlgea[] recoveredValue51 = recoveredValue49[recoveredValue50];
         com.spire.presentation.packages.sprlgea[] recoveredValue52 = recoveredValue51;
         int recoveredValue53 = 0;
         com.spire.presentation.packages.sprlgea recoveredValue54 = (com.spire.presentation.packages.sprlgea)((com.spire.presentation.packages.sprlgea)(recoveredValue45));
         int recoveredValue55 = (int)(recoveredValue53);
         int recoveredValue56 = (int)(0);
         looprecoveredValue57: while (true) {
            int recoveredValue58 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2122_;
            if (recoveredValue56 >= recoveredValue58) {
               return;
            } else {
               int recoveredValue59 = (recoveredValue55 + 1);
               com.spire.presentation.packages.sprlgea recoveredValue60 = recoveredValue52[recoveredValue59];
               com.spire.presentation.packages.sprlgea recoveredValue61 = recoveredValue60;
               ((com.spire.presentation.packages.sprlgea)(recoveredValue61)).spr_u222F__u2121_((com.spire.presentation.packages.sprimea)(this));
               ((com.spire.presentation.packages.sprlgea)(recoveredValue61)).spr_u215E__u2122_((com.spire.presentation.packages.sprimea)(this));
               if (recoveredValue44 == 0) {
                  int recoveredValue62 = recoveredValue55 + (1);
                  this.spr_u21C7__u2120_((com.spire.presentation.packages.sprlgea)(recoveredValue61), (java.awt.image.WritableRaster)(arg1), (java.awt.Rectangle)(arg2), (int)(arg3), (int)(arg4));
                  com.spire.presentation.packages.sprlgea recoveredValue63 = recoveredValue61;
                  com.spire.presentation.packages.sprlgea recoveredValue64 = (com.spire.presentation.packages.sprlgea)(recoveredValue63);
                  int recoveredValue65 = (int)(recoveredValue62);
                  int recoveredValue66 = (int)(recoveredValue62);
                  recoveredValue54 = recoveredValue64;
                  recoveredValue55 = recoveredValue65;
                  recoveredValue56 = recoveredValue66;
                  continue looprecoveredValue57;
               } else {
                  if (arg0 <= 0) {
                     java.lang.Object recoveredValue67 = null;
                     int recoveredValue68 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2019_;
                     boolean recoveredValue69 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2046_;
                     int recoveredValue70 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2023_;
                     com.spire.presentation.packages.sprpmea.spr_u2556__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprlgea)(recoveredValue61), (com.spire.presentation.packages.sprlgea)(recoveredValue54), (com.spire.presentation.packages.sprlgea)((com.spire.presentation.packages.sprlgea)(recoveredValue67)), (int)(recoveredValue68), (boolean)(recoveredValue69), (int)(recoveredValue70));
                     int recoveredValue71 = recoveredValue55 + (1);
                     this.spr_u21C7__u2120_((com.spire.presentation.packages.sprlgea)(recoveredValue61), (java.awt.image.WritableRaster)(arg1), (java.awt.Rectangle)(arg2), (int)(arg3), (int)(arg4));
                     com.spire.presentation.packages.sprlgea recoveredValue72 = recoveredValue61;
                     com.spire.presentation.packages.sprlgea recoveredValue73 = (com.spire.presentation.packages.sprlgea)(recoveredValue72);
                     int recoveredValue74 = (int)(recoveredValue71);
                     int recoveredValue75 = (int)(recoveredValue71);
                     recoveredValue54 = recoveredValue73;
                     recoveredValue55 = recoveredValue74;
                     recoveredValue56 = recoveredValue75;
                     continue looprecoveredValue57;
                  } else {
                     int recoveredValue76 = (recoveredValue55 + 1);
                     com.spire.presentation.packages.sprlgea recoveredValue77 = recoveredValue48[recoveredValue76];
                     com.spire.presentation.packages.sprlgea recoveredValue78 = recoveredValue77;
                     int recoveredValue79 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2019_;
                     boolean recoveredValue80 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2046_;
                     int recoveredValue81 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2023_;
                     com.spire.presentation.packages.sprpmea.spr_u2556__uFEFF__u2014__uFEFF__u2014_((com.spire.presentation.packages.sprlgea)(recoveredValue61), (com.spire.presentation.packages.sprlgea)(recoveredValue54), (com.spire.presentation.packages.sprlgea)(recoveredValue78), (int)(recoveredValue79), (boolean)(recoveredValue80), (int)(recoveredValue81));
                     int recoveredValue82 = recoveredValue55 + (1);
                     this.spr_u21C7__u2120_((com.spire.presentation.packages.sprlgea)(recoveredValue61), (java.awt.image.WritableRaster)(arg1), (java.awt.Rectangle)(arg2), (int)(arg3), (int)(arg4));
                     com.spire.presentation.packages.sprlgea recoveredValue83 = recoveredValue61;
                     com.spire.presentation.packages.sprlgea recoveredValue84 = (com.spire.presentation.packages.sprlgea)(recoveredValue83);
                     int recoveredValue85 = (int)(recoveredValue82);
                     int recoveredValue86 = (int)(recoveredValue82);
                     recoveredValue54 = recoveredValue84;
                     recoveredValue55 = recoveredValue85;
                     recoveredValue56 = recoveredValue86;
                     continue looprecoveredValue57;
                  }
               }
            }
         }
      }
   }

   private void spr_u2030__u2120_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprimea)(this)).spr_uFE3C_;
      int recoveredValue1 = (recoveredValue0 + 2);
      int recoveredValue2 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2122_;
      int recoveredValue3 = (recoveredValue2 + 2);
      com.spire.presentation.packages.sprlgea[][] recoveredValue4 = new com.spire.presentation.packages.sprlgea[recoveredValue1][recoveredValue3];
      ((com.spire.presentation.packages.sprimea)(this)).spr_u2339_ = recoveredValue4;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.sprimea)(this)).spr_uFE3C_;
         int recoveredValue10 = (recoveredValue9 + 2);
         if (recoveredValue7 >= recoveredValue10) {
            return;
         } else {
            int recoveredValue11 = 0;
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(0);
            looprecoveredValue14: while (true) {
               int recoveredValue15 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2122_;
               int recoveredValue16 = (recoveredValue15 + 2);
               if (recoveredValue13 >= recoveredValue16) {
                  int recoveredValue17 = recoveredValue6 + (1);
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue17);
                  recoveredValue6 = recoveredValue18;
                  recoveredValue7 = recoveredValue19;
                  continue looprecoveredValue8;
               } else {
                  com.spire.presentation.packages.sprlgea[][] recoveredValue20 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2339_;
                  com.spire.presentation.packages.sprlgea[] recoveredValue21 = recoveredValue20[recoveredValue6];
                  com.spire.presentation.packages.sprlgea recoveredValue23 = new com.spire.presentation.packages.sprlgea((int)(recoveredValue12), (int)(recoveredValue6));
                  int recoveredValue24 = recoveredValue12 + (1);
                  ((java.lang.Object[])(recoveredValue21))[recoveredValue12] = recoveredValue23;
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue12 = recoveredValue25;
                  recoveredValue13 = recoveredValue26;
                  continue looprecoveredValue14;
               }
            }
         }
      }
   }

   private int spr_u2120__u2121_(long arg0) throws java.io.IOException {
      javax.imageio.stream.ImageInputStream recoveredValue0 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2026_;
      ((javax.imageio.stream.ImageInputStream)(recoveredValue0)).seek((long)(arg0));
      javax.imageio.stream.ImageInputStream recoveredValue1 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2026_;
      int recoveredValue2 = ((javax.imageio.stream.ImageInputStream)(recoveredValue1)).readUnsignedByte();
      javax.imageio.stream.ImageInputStream recoveredValue3 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2026_;
      int recoveredValue4 = ((javax.imageio.stream.ImageInputStream)(recoveredValue3)).readUnsignedByte();
      int recoveredValue5 = (recoveredValue4 << 8);
      int recoveredValue6 = (recoveredValue2 + recoveredValue5);
      javax.imageio.stream.ImageInputStream recoveredValue7 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2026_;
      int recoveredValue8 = ((javax.imageio.stream.ImageInputStream)(recoveredValue7)).readUnsignedByte();
      int recoveredValue9 = (recoveredValue8 << 16);
      int recoveredValue10 = (recoveredValue6 + recoveredValue9);
      return (int)(recoveredValue10);
   }

   private void spr_u21C7__u2120_(com.spire.presentation.packages.sprlgea arg0, java.awt.image.WritableRaster arg1, java.awt.Rectangle arg2, int arg3, int arg4) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlgea)(arg0)).spr_u3181_();
      int recoveredValue1 = (recoveredValue0 * 16);
      int recoveredValue2 = ((java.awt.Rectangle)(arg2)).y;
      int recoveredValue3 = (recoveredValue1 - recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((java.awt.image.WritableRaster)(arg1)).getHeight();
      int recoveredValue6 = (recoveredValue5 * arg4);
      int recoveredValue7 = (recoveredValue6 - recoveredValue4);
      int recoveredValue8 = java.lang.Math.min((int)(16), (int)(recoveredValue7));
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.sprlgea)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue11 = (recoveredValue10 * 16);
      int recoveredValue12 = ((java.awt.Rectangle)(arg2)).x;
      int recoveredValue13 = (recoveredValue11 - recoveredValue12);
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = ((java.awt.image.WritableRaster)(arg1)).getWidth();
      int recoveredValue16 = (recoveredValue15 * arg3);
      int recoveredValue17 = (recoveredValue16 - recoveredValue14);
      int recoveredValue18 = java.lang.Math.min((int)(16), (int)(recoveredValue17));
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = 0;
      int recoveredValue21 = (int)(recoveredValue20);
      int recoveredValue22 = (int)(0);
      looprecoveredValue23: while (true) {
         if (recoveredValue22 >= recoveredValue9) {
            return;
         } else {
            int recoveredValue24 = (recoveredValue4 + recoveredValue21);
            int recoveredValue25 = (recoveredValue24 / arg4);
            int recoveredValue26 = recoveredValue25;
            if (recoveredValue25 >= 0) {
               int recoveredValue27 = 0;
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(0);
               looprecoveredValue30: while (true) {
                  if (recoveredValue29 >= recoveredValue19) {
                     int recoveredValue31 = (recoveredValue21 + arg4);
                     int recoveredValue32 = recoveredValue31;
                     int recoveredValue33 = (int)(recoveredValue32);
                     int recoveredValue34 = (int)(recoveredValue31);
                     recoveredValue21 = recoveredValue33;
                     recoveredValue22 = recoveredValue34;
                     continue looprecoveredValue23;
                  } else {
                     int recoveredValue35 = (recoveredValue14 + recoveredValue28);
                     int recoveredValue36 = (recoveredValue35 / arg3);
                     int recoveredValue37 = recoveredValue36;
                     if (recoveredValue36 >= 0) {
                        byte[] recoveredValue38 = ((com.spire.presentation.packages.sprimea)(this)).spr_uFE34_;
                        com.spire.presentation.packages.sprcdea recoveredValue39 = com.spire.presentation.packages.sprcdea.spr_u2020_;
                        int recoveredValue40 = (recoveredValue28 / 4);
                        int recoveredValue41 = (recoveredValue21 / 4);
                        com.spire.presentation.packages.sprhiea recoveredValue42 = ((com.spire.presentation.packages.sprlgea)(arg0)).spr_u2122__u2120_((com.spire.presentation.packages.sprcdea)(recoveredValue39), (int)(recoveredValue40), (int)(recoveredValue41));
                        int[][] recoveredValue43 = ((com.spire.presentation.packages.sprhiea)(recoveredValue42)).spr_u2587__u250F_();
                        int recoveredValue44 = (recoveredValue28 % 4);
                        int[] recoveredValue45 = recoveredValue43[recoveredValue44];
                        int recoveredValue46 = (recoveredValue21 % 4);
                        int recoveredValue47 = recoveredValue45[recoveredValue46];
                        byte recoveredValue48 = (byte)(recoveredValue47);
                        recoveredValue38[0] = recoveredValue48;
                        byte[] recoveredValue49 = ((com.spire.presentation.packages.sprimea)(this)).spr_uFE34_;
                        com.spire.presentation.packages.sprcdea recoveredValue50 = com.spire.presentation.packages.sprcdea.spr_u201D_;
                        int recoveredValue51 = (recoveredValue28 / 2);
                        int recoveredValue52 = (recoveredValue51 / 4);
                        int recoveredValue53 = (recoveredValue21 / 2);
                        int recoveredValue54 = (recoveredValue53 / 4);
                        com.spire.presentation.packages.sprhiea recoveredValue55 = ((com.spire.presentation.packages.sprlgea)(arg0)).spr_u2122__u2120_((com.spire.presentation.packages.sprcdea)(recoveredValue50), (int)(recoveredValue52), (int)(recoveredValue54));
                        int[][] recoveredValue56 = ((com.spire.presentation.packages.sprhiea)(recoveredValue55)).spr_u2587__u250F_();
                        int recoveredValue57 = (recoveredValue28 / 2);
                        int recoveredValue58 = (recoveredValue57 % 4);
                        int[] recoveredValue59 = recoveredValue56[recoveredValue58];
                        int recoveredValue60 = (recoveredValue21 / 2);
                        int recoveredValue61 = (recoveredValue60 % 4);
                        int recoveredValue62 = recoveredValue59[recoveredValue61];
                        byte recoveredValue63 = (byte)(recoveredValue62);
                        recoveredValue49[1] = recoveredValue63;
                        byte[] recoveredValue64 = ((com.spire.presentation.packages.sprimea)(this)).spr_uFE34_;
                        com.spire.presentation.packages.sprcdea recoveredValue65 = com.spire.presentation.packages.sprcdea.spr_u203C_;
                        int recoveredValue66 = (recoveredValue28 / 2);
                        int recoveredValue67 = (recoveredValue66 / 4);
                        int recoveredValue68 = (recoveredValue21 / 2);
                        int recoveredValue69 = (recoveredValue68 / 4);
                        com.spire.presentation.packages.sprhiea recoveredValue70 = ((com.spire.presentation.packages.sprlgea)(arg0)).spr_u2122__u2120_((com.spire.presentation.packages.sprcdea)(recoveredValue65), (int)(recoveredValue67), (int)(recoveredValue69));
                        int[][] recoveredValue71 = ((com.spire.presentation.packages.sprhiea)(recoveredValue70)).spr_u2587__u250F_();
                        int recoveredValue72 = (recoveredValue28 / 2);
                        int recoveredValue73 = (recoveredValue72 % 4);
                        int[] recoveredValue74 = recoveredValue71[recoveredValue73];
                        int recoveredValue75 = (recoveredValue21 / 2);
                        int recoveredValue76 = (recoveredValue75 % 4);
                        int recoveredValue77 = recoveredValue74[recoveredValue76];
                        byte recoveredValue78 = (byte)(recoveredValue77);
                        recoveredValue64[2] = recoveredValue78;
                        byte[] recoveredValue79 = ((com.spire.presentation.packages.sprimea)(this)).spr_uFE34_;
                        byte[] recoveredValue80 = ((com.spire.presentation.packages.sprimea)(this)).spr_u00AC_;
                        com.spire.presentation.packages.sprjjea.spr_u254B__u2120_((byte[])(recoveredValue79), (byte[])(recoveredValue80), (int)(0));
                        byte[] recoveredValue81 = ((com.spire.presentation.packages.sprimea)(this)).spr_u00AC_;
                        ((java.awt.image.WritableRaster)(arg1)).setDataElements((int)(recoveredValue37), (int)(recoveredValue26), (java.lang.Object)(recoveredValue81));
                        int recoveredValue82 = (recoveredValue28 + arg3);
                        int recoveredValue83 = recoveredValue82;
                        int recoveredValue84 = (int)(recoveredValue83);
                        int recoveredValue85 = (int)(recoveredValue82);
                        recoveredValue28 = recoveredValue84;
                        recoveredValue29 = recoveredValue85;
                        continue looprecoveredValue30;
                     } else {
                        int recoveredValue86 = (recoveredValue28 + arg3);
                        int recoveredValue87 = recoveredValue86;
                        int recoveredValue88 = (int)(recoveredValue87);
                        int recoveredValue89 = (int)(recoveredValue86);
                        recoveredValue28 = recoveredValue88;
                        recoveredValue29 = recoveredValue89;
                        continue looprecoveredValue30;
                     }
                  }
               }
            } else {
               int recoveredValue90 = (recoveredValue21 + arg4);
               int recoveredValue91 = recoveredValue90;
               int recoveredValue92 = (int)(recoveredValue91);
               int recoveredValue93 = (int)(recoveredValue90);
               recoveredValue21 = recoveredValue92;
               recoveredValue22 = recoveredValue93;
               continue looprecoveredValue23;
            }
         }
      }
   }

   private void spr_u2120__u2122_(com.spire.presentation.packages.sprvfea arg0) throws java.io.IOException {
      int recoveredValue0 = -1;
      int recoveredValue1 = 0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprimea)(this)).spr_u232B_;
      int recoveredValue8;
      joinrecoveredValue3: {
if (recoveredValue2 <= 0) {
         recoveredValue8 = (int)(recoveredValue1);
         break joinrecoveredValue3;
      } else {
         int recoveredValue5 = ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u232E__uFEFF__u2014__uFEFF__u2014_((int)(8));
         int recoveredValue6 = recoveredValue5;
         recoveredValue8 = (int)(recoveredValue6);
         break joinrecoveredValue3;
      }
      }
      int recoveredValue9 = (int)(recoveredValue0);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = recoveredValue9 + (1);
         int recoveredValue12 = ((com.spire.presentation.packages.sprimea)(this)).spr_uFE3C_;
         if (recoveredValue11 >= recoveredValue12) {
            return;
         } else {
            int recoveredValue13 = -1;
            int recoveredValue14 = (int)(recoveredValue13);
            looprecoveredValue15: while (true) {
               int recoveredValue16 = recoveredValue14 + (1);
               int recoveredValue17 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2122_;
               if (recoveredValue16 >= recoveredValue17) {
                  int recoveredValue18 = (int)(recoveredValue11);
                  recoveredValue9 = recoveredValue18;
                  continue looprecoveredValue10;
               } else {
                  com.spire.presentation.packages.sprlgea recoveredValue19 = ((com.spire.presentation.packages.sprimea)(this)).spr_u222E__u2121_((int)(recoveredValue16), (int)(recoveredValue11));
                  com.spire.presentation.packages.sprlgea recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = ((com.spire.presentation.packages.sprimea)(this)).spr_u224B_;
                  joinrecoveredValue22: {
            if (recoveredValue21 <= 0) {
                     
                     break joinrecoveredValue22;
                  } else {
                     int recoveredValue24 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2021_;
                     if (recoveredValue24 <= 0) {
                        
                        break joinrecoveredValue22;
                     } else {
                        int[] recoveredValue26 = com.spire.presentation.packages.sprbkea.spr_u00B6_;
                        int[] recoveredValue27 = ((com.spire.presentation.packages.sprimea)(this)).spr_u00B6_;
                        int recoveredValue28 = ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u2247__uFEFF__u2014__uFEFF__u2014_((int[])(recoveredValue26), (int[])(recoveredValue27), (int)(0));
                        int recoveredValue29 = recoveredValue28;
                        ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2018__u2120_((int)(recoveredValue28));
                        
                        break joinrecoveredValue22;
                     }
                  }
                  }
                  int recoveredValue31 = ((com.spire.presentation.packages.sprimea)(this)).spr_u203B_;
                  joinrecoveredValue32: {
            if (recoveredValue31 <= 0) {
                     com.spire.presentation.packages.sprdiea recoveredValue33 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprzkea[] recoveredValue34 = ((com.spire.presentation.packages.sprdiea)(recoveredValue33)).spr_u2539__u2121_();
                     int recoveredValue35 = ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2534__uFEFF__u2014__uFEFF__u2014_();
                     com.spire.presentation.packages.sprzkea recoveredValue36 = recoveredValue34[recoveredValue35];
                     int recoveredValue37 = ((com.spire.presentation.packages.sprzkea)(recoveredValue36)).spr_u233C__u2121_();
                     ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2580__u2121_((int)(recoveredValue37));
                     
                     break joinrecoveredValue32;
                  } else {
                     int recoveredValue39 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2022_;
                     int recoveredValue40 = recoveredValue39;
                     int[] recoveredValue41 = ((com.spire.presentation.packages.sprimea)(this)).spr_u2327_;
                     int recoveredValue42 = recoveredValue41[0];
                     int recoveredValue43 = (recoveredValue39 + recoveredValue42);
                     int recoveredValue44 = recoveredValue43;
                     int recoveredValue49;
                     joinrecoveredValue45: {
               if (recoveredValue43 >= 0) {
                        int recoveredValue46 = java.lang.Math.min((int)(recoveredValue44), (int)(63));
                        recoveredValue49 = (int)(recoveredValue46);
                        break joinrecoveredValue45;
                     } else {
                        recoveredValue49 = (int)(0);
                        break joinrecoveredValue45;
                     }
                     }
                     int recoveredValue50 = recoveredValue49;
                     ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2580__u2121_((int)(recoveredValue50));
                     
                     break joinrecoveredValue32;
                  }
                  }
                  int recoveredValue52 = ((com.spire.presentation.packages.sprimea)(this)).spr_u232B_;
                  int recoveredValue57;
                  joinrecoveredValue53: {
            if (recoveredValue52 <= 0) {
                     recoveredValue57 = (int)(0);
                     break joinrecoveredValue53;
                  } else {
                     int recoveredValue55 = ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u2514__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue8));
                     recoveredValue57 = (int)(recoveredValue55);
                     break joinrecoveredValue53;
                  }
                  }
                  int recoveredValue58 = recoveredValue57;
                  ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2519__u2120_((int)(recoveredValue58));
                  int recoveredValue59 = this.spr_u222D__u2120_((com.spire.presentation.packages.sprvfea)(arg0));
                  int recoveredValue60 = recoveredValue59;
                  ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u201D__u2120_((int)(recoveredValue59));
                  if (recoveredValue60 != 4) {
                     switch (recoveredValue60) {
                        case 0: default: {
                        int recoveredValue61 = 0;
                        int recoveredValue62 = 0;
                        int recoveredValue63 = (int)(recoveredValue62);
                        int recoveredValue64 = (int)(0);
                        looprecoveredValue65: while (true) {
                           if (recoveredValue64 >= 4) {
                              int recoveredValue66 = this.spr_u233A__u2120_((com.spire.presentation.packages.sprvfea)(arg0));
                              int recoveredValue67 = recoveredValue66;
                              ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u250C__u2120_((int)(recoveredValue67));
                              int recoveredValue68 = (int)(recoveredValue16);
                              recoveredValue14 = recoveredValue68;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue69 = 0;
                              int recoveredValue70 = (int)(recoveredValue69);
                              int recoveredValue71 = (int)(0);
                              looprecoveredValue72: while (true) {
                                 if (recoveredValue71 >= 4) {
                                    int recoveredValue73 = recoveredValue63 + (1);
                                    int recoveredValue74 = (int)(recoveredValue73);
                                    int recoveredValue75 = (int)(recoveredValue73);
                                    recoveredValue63 = recoveredValue74;
                                    recoveredValue64 = recoveredValue75;
                                    continue looprecoveredValue65;
                                 } else {
                                    com.spire.presentation.packages.sprhiea recoveredValue76 = ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2327__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue63), (int)(recoveredValue70));
                                    int recoveredValue77 = recoveredValue70 + (1);
                                    com.spire.presentation.packages.sprhiea recoveredValue78 = recoveredValue76;
                                    ((com.spire.presentation.packages.sprhiea)(recoveredValue76)).spr_u2243__u2517_((int)(recoveredValue61));
                                    int recoveredValue79 = (int)(recoveredValue77);
                                    int recoveredValue80 = (int)(recoveredValue77);
                                    recoveredValue70 = recoveredValue79;
                                    recoveredValue71 = recoveredValue80;
                                    continue looprecoveredValue72;
                                 }
                              }
                           }
                        }
                        }
                        case 1: {
                        int recoveredValue81 = (int)(2);
                        looprecoveredValue82: while (true) {
                           if (0 != 0) {
                              int recoveredValue83 = (int)(recoveredValue81);
                              recoveredValue81 = recoveredValue83;
                              continue looprecoveredValue82;
                           } else {
                              int recoveredValue84 = recoveredValue81;
                              int recoveredValue85 = 0;
                              int recoveredValue86 = (int)(recoveredValue85);
                              int recoveredValue87 = (int)(0);
                              looprecoveredValue88: while (true) {
                                 if (recoveredValue87 >= 4) {
                                    int recoveredValue89 = this.spr_u233A__u2120_((com.spire.presentation.packages.sprvfea)(arg0));
                                    int recoveredValue90 = recoveredValue89;
                                    ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u250C__u2120_((int)(recoveredValue90));
                                    int recoveredValue91 = (int)(recoveredValue16);
                                    recoveredValue14 = recoveredValue91;
                                    continue looprecoveredValue15;
                                 } else {
                                    int recoveredValue92 = 0;
                                    int recoveredValue93 = (int)(recoveredValue92);
                                    int recoveredValue94 = (int)(0);
                                    looprecoveredValue95: while (true) {
                                       if (recoveredValue94 >= 4) {
                                          int recoveredValue96 = recoveredValue86 + (1);
                                          int recoveredValue97 = (int)(recoveredValue96);
                                          int recoveredValue98 = (int)(recoveredValue96);
                                          recoveredValue86 = recoveredValue97;
                                          recoveredValue87 = recoveredValue98;
                                          continue looprecoveredValue88;
                                       } else {
                                          com.spire.presentation.packages.sprhiea recoveredValue99 = ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2327__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue86), (int)(recoveredValue93));
                                          int recoveredValue100 = recoveredValue93 + (1);
                                          com.spire.presentation.packages.sprhiea recoveredValue101 = recoveredValue99;
                                          ((com.spire.presentation.packages.sprhiea)(recoveredValue99)).spr_u2243__u2517_((int)(recoveredValue84));
                                          int recoveredValue102 = (int)(recoveredValue100);
                                          int recoveredValue103 = (int)(recoveredValue100);
                                          recoveredValue93 = recoveredValue102;
                                          recoveredValue94 = recoveredValue103;
                                          continue looprecoveredValue95;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                        }
                        case 2: {
                        int recoveredValue104 = 3;
                        int recoveredValue105 = 0;
                        int recoveredValue106 = (int)(recoveredValue105);
                        int recoveredValue107 = (int)(0);
                        looprecoveredValue108: while (true) {
                           if (recoveredValue107 >= 4) {
                              int recoveredValue109 = this.spr_u233A__u2120_((com.spire.presentation.packages.sprvfea)(arg0));
                              int recoveredValue110 = recoveredValue109;
                              ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u250C__u2120_((int)(recoveredValue110));
                              int recoveredValue111 = (int)(recoveredValue16);
                              recoveredValue14 = recoveredValue111;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue112 = 0;
                              int recoveredValue113 = (int)(recoveredValue112);
                              int recoveredValue114 = (int)(0);
                              looprecoveredValue115: while (true) {
                                 if (recoveredValue114 >= 4) {
                                    int recoveredValue116 = recoveredValue106 + (1);
                                    int recoveredValue117 = (int)(recoveredValue116);
                                    int recoveredValue118 = (int)(recoveredValue116);
                                    recoveredValue106 = recoveredValue117;
                                    recoveredValue107 = recoveredValue118;
                                    continue looprecoveredValue108;
                                 } else {
                                    com.spire.presentation.packages.sprhiea recoveredValue119 = ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2327__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue106), (int)(recoveredValue113));
                                    int recoveredValue120 = recoveredValue113 + (1);
                                    com.spire.presentation.packages.sprhiea recoveredValue121 = recoveredValue119;
                                    ((com.spire.presentation.packages.sprhiea)(recoveredValue119)).spr_u2243__u2517_((int)(recoveredValue104));
                                    int recoveredValue122 = (int)(recoveredValue120);
                                    int recoveredValue123 = (int)(recoveredValue120);
                                    recoveredValue113 = recoveredValue122;
                                    recoveredValue114 = recoveredValue123;
                                    continue looprecoveredValue115;
                                 }
                              }
                           }
                        }
                        }
                        case 3: {
                        int recoveredValue124 = 1;
                        int recoveredValue125 = 0;
                        int recoveredValue126 = (int)(recoveredValue125);
                        int recoveredValue127 = (int)(0);
                        looprecoveredValue128: while (true) {
                           if (recoveredValue127 >= 4) {
                              int recoveredValue129 = this.spr_u233A__u2120_((com.spire.presentation.packages.sprvfea)(arg0));
                              int recoveredValue130 = recoveredValue129;
                              ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u250C__u2120_((int)(recoveredValue130));
                              int recoveredValue131 = (int)(recoveredValue16);
                              recoveredValue14 = recoveredValue131;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue132 = 0;
                              int recoveredValue133 = (int)(recoveredValue132);
                              int recoveredValue134 = (int)(0);
                              looprecoveredValue135: while (true) {
                                 if (recoveredValue134 >= 4) {
                                    int recoveredValue136 = recoveredValue126 + (1);
                                    int recoveredValue137 = (int)(recoveredValue136);
                                    int recoveredValue138 = (int)(recoveredValue136);
                                    recoveredValue126 = recoveredValue137;
                                    recoveredValue127 = recoveredValue138;
                                    continue looprecoveredValue128;
                                 } else {
                                    com.spire.presentation.packages.sprhiea recoveredValue139 = ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2327__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue126), (int)(recoveredValue133));
                                    int recoveredValue140 = recoveredValue133 + (1);
                                    com.spire.presentation.packages.sprhiea recoveredValue141 = recoveredValue139;
                                    ((com.spire.presentation.packages.sprhiea)(recoveredValue139)).spr_u2243__u2517_((int)(recoveredValue124));
                                    int recoveredValue142 = (int)(recoveredValue140);
                                    int recoveredValue143 = (int)(recoveredValue140);
                                    recoveredValue133 = recoveredValue142;
                                    recoveredValue134 = recoveredValue143;
                                    continue looprecoveredValue135;
                                 }
                              }
                           }
                        }
                        }
                     }
                  } else {
                     int recoveredValue144 = 0;
                     int recoveredValue145 = (int)(recoveredValue144);
                     int recoveredValue146 = (int)(0);
                     looprecoveredValue147: while (true) {
                        if (recoveredValue146 >= 4) {
                           int recoveredValue148 = ((com.spire.presentation.packages.sprimea)(this)).spr_u203B_;
                           int recoveredValue164;
                           joinrecoveredValue149: {
                     if (recoveredValue148 <= 0) {
                              recoveredValue164 = (int)(recoveredValue145);
                              break joinrecoveredValue149;
                           } else {
                              int recoveredValue151 = ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2528__uFEFF__u2014__uFEFF__u2014_();
                              int recoveredValue152 = recoveredValue151;
                              int[] recoveredValue153 = ((com.spire.presentation.packages.sprimea)(this)).spr_u21A0_;
                              int recoveredValue154 = recoveredValue153[0];
                              int recoveredValue155 = (recoveredValue151 + recoveredValue154);
                              int recoveredValue156 = recoveredValue155;
                              int recoveredValue161;
                              joinrecoveredValue157: {
                        if (recoveredValue155 >= 0) {
                                 int recoveredValue158 = java.lang.Math.min((int)(recoveredValue156), (int)(63));
                                 recoveredValue161 = (int)(recoveredValue158);
                                 break joinrecoveredValue157;
                              } else {
                                 recoveredValue161 = (int)(0);
                                 break joinrecoveredValue157;
                              }
                              }
                              int recoveredValue162 = recoveredValue161;
                              ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2580__u2121_((int)(recoveredValue162));
                              recoveredValue164 = (int)(recoveredValue162);
                              break joinrecoveredValue149;
                           }
                           }
                           int recoveredValue165 = this.spr_u233A__u2120_((com.spire.presentation.packages.sprvfea)(arg0));
                           int recoveredValue166 = recoveredValue165;
                           ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u250C__u2120_((int)(recoveredValue166));
                           int recoveredValue167 = (int)(recoveredValue16);
                           recoveredValue14 = recoveredValue167;
                           continue looprecoveredValue15;
                        } else {
                           int recoveredValue168 = 0;
                           int recoveredValue169 = (int)(recoveredValue168);
                           int recoveredValue170 = (int)(0);
                           looprecoveredValue171: while (true) {
                              if (recoveredValue170 >= 4) {
                                 int recoveredValue172 = recoveredValue145 + (1);
                                 int recoveredValue173 = (int)(recoveredValue172);
                                 int recoveredValue174 = (int)(recoveredValue172);
                                 recoveredValue145 = recoveredValue173;
                                 recoveredValue146 = recoveredValue174;
                                 continue looprecoveredValue147;
                              } else {
                                 com.spire.presentation.packages.sprhiea recoveredValue175 = ((com.spire.presentation.packages.sprlgea)(recoveredValue20)).spr_u2327__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue169), (int)(recoveredValue145));
                                 com.spire.presentation.packages.sprhiea recoveredValue176 = recoveredValue175;
                                 com.spire.presentation.packages.sprcdea recoveredValue177 = com.spire.presentation.packages.sprcdea.spr_u2020_;
                                 com.spire.presentation.packages.sprhiea recoveredValue178 = ((com.spire.presentation.packages.sprimea)(this)).spr_u215A__u2122_((com.spire.presentation.packages.sprhiea)(recoveredValue176), (com.spire.presentation.packages.sprcdea)(recoveredValue177));
                                 com.spire.presentation.packages.sprhiea recoveredValue179 = recoveredValue178;
                                 com.spire.presentation.packages.sprcdea recoveredValue180 = com.spire.presentation.packages.sprcdea.spr_u2020_;
                                 com.spire.presentation.packages.sprhiea recoveredValue181 = ((com.spire.presentation.packages.sprimea)(this)).spr_u3180__u2121_((com.spire.presentation.packages.sprhiea)(recoveredValue176), (com.spire.presentation.packages.sprcdea)(recoveredValue180));
                                 com.spire.presentation.packages.sprhiea recoveredValue182 = recoveredValue181;
                                 int recoveredValue183 = ((com.spire.presentation.packages.sprhiea)(recoveredValue179)).spr_u253A__uFE34_();
                                 int recoveredValue184 = ((com.spire.presentation.packages.sprhiea)(recoveredValue182)).spr_u253A__uFE34_();
                                 int recoveredValue185 = this.spr_u2247__u2121_((com.spire.presentation.packages.sprvfea)(arg0), (int)(recoveredValue183), (int)(recoveredValue184));
                                 int recoveredValue186 = recoveredValue185;
                                 int recoveredValue187 = recoveredValue169 + (1);
                                 ((com.spire.presentation.packages.sprhiea)(recoveredValue176)).spr_u2243__u2517_((int)(recoveredValue186));
                                 int recoveredValue188 = (int)(recoveredValue187);
                                 int recoveredValue189 = (int)(recoveredValue187);
                                 recoveredValue169 = recoveredValue188;
                                 recoveredValue170 = recoveredValue189;
                                 continue looprecoveredValue171;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int spr_u2247__u2121_(com.spire.presentation.packages.sprvfea arg0, int arg1, int arg2) throws java.io.IOException {
      int[] recoveredValue0 = com.spire.presentation.packages.sprbkea.spr_u2023_;
      int[][][] recoveredValue1 = com.spire.presentation.packages.sprbkea.spr_u201C_;
      int[][] recoveredValue2 = recoveredValue1[arg1];
      int[] recoveredValue3 = recoveredValue2[arg2];
      int recoveredValue4 = ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u2247__uFEFF__u2014__uFEFF__u2014_((int[])(recoveredValue0), (int[])(recoveredValue3), (int)(0));
      return (int)(recoveredValue4);
   }

   private int spr_u233A__u2120_(com.spire.presentation.packages.sprvfea arg0) throws java.io.IOException {
      int[] recoveredValue0 = com.spire.presentation.packages.sprbkea.spr_u2328_;
      int[] recoveredValue1 = com.spire.presentation.packages.sprbkea.spr_u203B_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u2247__uFEFF__u2014__uFEFF__u2014_((int[])(recoveredValue0), (int[])(recoveredValue1), (int)(0));
      return (int)(recoveredValue2);
   }

   private int spr_u222D__u2120_(com.spire.presentation.packages.sprvfea arg0) throws java.io.IOException {
      int[] recoveredValue0 = com.spire.presentation.packages.sprbkea.spr_u224C_;
      int[] recoveredValue1 = com.spire.presentation.packages.sprbkea.spr_u2122_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprvfea)(arg0)).spr_u2247__uFEFF__u2014__uFEFF__u2014_((int[])(recoveredValue0), (int[])(recoveredValue1), (int)(0));
      return (int)(recoveredValue2);
   }
}
