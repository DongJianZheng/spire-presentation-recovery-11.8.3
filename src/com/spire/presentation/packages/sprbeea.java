package com.spire.presentation.packages;


import com.spire.presentation.packages.sprafea;
import com.spire.presentation.packages.sprbgea;
import com.spire.presentation.packages.sprblea;
import com.spire.presentation.packages.sprbnea;
import com.spire.presentation.packages.sprceea;
import com.spire.presentation.packages.sprddea;
import com.spire.presentation.packages.sprdeea;
import com.spire.presentation.packages.spremea;
import com.spire.presentation.packages.spreno;
import com.spire.presentation.packages.sprggea;
import com.spire.presentation.packages.sprhgea;
import com.spire.presentation.packages.spriiea;
import com.spire.presentation.packages.sprlfea;
import com.spire.presentation.packages.sprllea;
import com.spire.presentation.packages.sprmgea;
import com.spire.presentation.packages.sprmmea;
import com.spire.presentation.packages.sprmnea;
import com.spire.presentation.packages.sprndea;
import com.spire.presentation.packages.sprnkea;
import com.spire.presentation.packages.sprtgea;
import com.spire.presentation.packages.spruja;
import com.spire.presentation.packages.sprvhea;
import com.spire.presentation.packages.sprwjaa;
import com.spire.presentation.packages.sprwkea;
import com.spire.presentation.packages.sprzcea;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.zip.Deflater;
import java.io.IOException;
import java.util.zip.DeflaterOutputStream;
import javax.imageio.stream.ImageOutputStream;

public class sprbeea {
   private DeflaterOutputStream spr_u2013_;
   private final sprzcea spr_uFEFF__u2014_;
   public final sprndea spr_u00AC_;
   private sprbnea spr_uFE3B_;
   public byte[] spr_u203B_;
   private boolean spr_u00A7_;
   private final String spr_u2046_;
   private int spr_u2122_;
   private final int[] spr_u2021_;
   private spruja spr_u2022_;
   public byte[] spr_u00AE_;
   private boolean spr_u00A9_;
   public int spr_u2019_ = -1;
   public int spr_u00B6_ = -1;
   private sprblea spr_u201C_;
   public sprlfea spr_u2018_;
   private final sprbgea spr_u2020_;
   public byte[] spr_u2026_;
   private final ImageOutputStream spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_ = 6;

   public void spr_u322F__u20E0__u2013__uFEFF__u2014_/* $VF was: spr㈯⃠–﻿— */(int i) {
      this.spr_u2122_ = i;
   }

   public sprbeea(ImageOutputStream imageoutputstream, sprndea sprndea, String s) {
      this.spr_u00A9_ = true;
      this.spr_u201D_ = 1;
      int[] aint = new int[256];
      boolean flag3 = true;
      this.spr_u2021_ = aint;
      this.spr_u2122_ = 0;
      this.spr_u00AE_ = null;
      this.spr_u2026_ = null;
      this.spr_u203B_ = null;
      this.spr_u00A7_ = false;
      this.spr_u2022_ = null;
      this.spr_uFE3B_ = null;
      this.spr_u2046_ = s == null ? "" : s;
      this.spr_u203C_ = imageoutputstream;
      this.spr_u00AC_ = sprndea;
      byte[] abyte1 = new byte[sprndea.spr_u2026_ + 1];
      boolean flag2 = true;
      this.spr_u00AE_ = abyte1;
      byte[] abyte = new byte[this.spr_u00AE_.length];
      boolean flag = true;
      this.spr_u203B_ = abyte;
      abyte = new byte[this.spr_u00AE_.length];
      boolean flag1 = true;
      this.spr_u2026_ = abyte;
      this.spr_uFEFF__u2014_ = new sprzcea(sprndea);
      this.spr_u2020_ = new sprbgea(this.spr_uFEFF__u2014_);
      this.spr_u2018_ = new sprlfea(sprndea, sprtgea.spr_u2020_);
   }

   public void spr_u252C__u2013__uFEFF__u2014_/* $VF was: spr┬–﻿— */() {
      int k = this.spr_u00AC_.spr_u2026_;
      int j = 1 - this.spr_u00AC_.spr_u00A9_;

      int i;
      for (int l = i = 1; l <= k; l = i) {
         byte b0 = this.spr_u00AE_[i];
         int i1 = i;
         b0 = (byte)(b0 - ((this.spr_u203B_[i] & 255) + (j > 0 ? this.spr_u00AE_[j] & 0xFF : 0)) / 2);
         i++;
         this.spr_u2026_[i1] = b0;
         j++;
      }
   }

   public void spr_u2449__u2013__uFEFF__u2014_/* $VF was: spr⑉–﻿— */(sprmmea sprmmea, int i) {
      this.spr_u2157__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅗﻿—﻿— */(sprmmea, i, true);
   }

   public void spr_u21C7__u2013__uFEFF__u2014_/* $VF was: spr⇇–﻿— */() {
      int k = this.spr_u00AC_.spr_u2026_;
      int j = 1 - this.spr_u00AC_.spr_u00A9_;

      int i;
      for (int l = i = 1; l <= k; l = i) {
         byte[] abyte = this.spr_u2026_;
         int i1 = i;
         byte b0 = this.spr_u00AE_[i];
         int j1;
         sprbeea sprbeea;
         if (j > 0) {
            j1 = this.spr_u00AE_[j] & 255;
            sprbeea = this;
         } else {
            j1 = 0;
            sprbeea = this;
         }

         b0 = (byte)spriiea.spr_u251E__u2013__uFEFF__u2014_/* $VF was: spr┞–﻿— */(b0, j1, sprbeea.spr_u203B_[i] & 255, j > 0 ? this.spr_u203B_[j] & 0xFF : 0);
         i++;
         abyte[i1] = b0;
         j++;
      }
   }

   public void spr_u2518__u2013__uFEFF__u2014_/* $VF was: spr┘–﻿— */(sprtgea sprtgea) {
      this.spr_u2018_ = new sprlfea(this.spr_u00AC_, sprtgea);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u2502__u00AE_/* $VF was: spr│® */() {
      if (this.spr_u2019_ != this.spr_u00AC_.spr_u2020_ - 1) {
         throw new sprvhea(sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002k\u000f'\u0011h\u0014tCo\u0002q\u0006'\rh\u0017'\u0001b\u0006iCp\u0011n\u0017s\u0006i"));
      }

      try {
         this.spr_u2013_.finish();
         this.spr_u201C_.flush();
         this.spr_u2102__u2013__uFEFF__u2014_/* $VF was: sprℂ–﻿— */();
         this.spr_u2522__u2013__uFEFF__u2014_/* $VF was: spr┢–﻿— */();
         if (this.spr_u00A9_) {
            this.spr_u203C_.close();
         }
      } catch (IOException ioexception) {
         throw new sprvhea(ioexception);
      }
   }

   public void spr_u3027__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〧﻿—﻿— */(boolean i) {
      this.spr_u00A7_ = (boolean)i;
   }

   public int spr_u222C__u2013__uFEFF__u2014_/* $VF was: spr∬–﻿— */() {
      byte b0 = 0;

      int i;
      for (int j = i = 1; j <= this.spr_u00AC_.spr_u2026_; j = ++i) {
         if (this.spr_u2026_[i] < 0) {
            b0 -= this.spr_u2026_[i];
         } else {
            b0 += this.spr_u2026_[i];
         }
      }

      return b0;
   }

   public void spr_u258B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▋﻿—﻿— */(byte[] abyte) {
      if (abyte.length == this.spr_u00AC_.spr_u2031_) {
         int i = 1;
         if (this.spr_u00AC_.spr_u00AE_ <= 8) {
            byte[] abyte1 = abyte;
            int j = abyte.length;

            int k;
            for (int l3 = k = 0; l3 < j; l3 = k) {
               byte b0 = abyte1[k];
               int i4 = i++;
               k++;
               this.spr_u00AE_[i4] = b0;
            }
         } else {
            byte[] abyte2 = abyte;
            int l1 = abyte.length;

            int i2;
            for (int j2 = i2 = 0; j2 < l1; j2 = ++i2) {
               byte b1 = abyte2[i2];
               int i3 = i;
               i += 2;
               this.spr_u00AE_[i3] = b1;
            }
         }
      } else {
         if (abyte.length >= this.spr_u00AC_.spr_u2018_ && this.spr_u00A7_) {
            sprnkea.spr_u25A9__u00AC__uFEFF__u2014_/* $VF was: spr▩¬﻿— */(this.spr_u00AC_, abyte, abyte, false);
         }

         if (this.spr_u00AC_.spr_u00AE_ <= 8) {
            int l = 0;
            int j1 = 1;

            for (int k2 = l; k2 < this.spr_u00AC_.spr_u2031_; k2 = l) {
               int j3 = j1++;
               byte b2 = abyte[l];
               l++;
               this.spr_u00AE_[j3] = b2;
            }
         } else {
            int i1 = 0;
            int k1 = 1;

            for (int l2 = i1; l2 < this.spr_u00AC_.spr_u2031_; l2 = i1) {
               this.spr_u00AE_[k1++] = abyte[i1];
               int k3 = k1++;
               i1++;
               this.spr_u00AE_[k3] = 0;
            }
         }
      }
   }

   public void spr_u2243__u2013__uFEFF__u2014_/* $VF was: spr≃–﻿— */(int[] aint, int i) {
      this.spr_u2154__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅔﻿—﻿— */(i);
      this.spr_u2593__u2013__uFEFF__u2014_/* $VF was: spr▓–﻿— */(aint);
      this.spr_u3020__u2013__uFEFF__u2014_/* $VF was: spr〠–﻿— */(i);
   }

   public void spr_u2531__u2013__uFEFF__u2014_/* $VF was: spr┱–﻿— */() {
      int i;
      for (int i1 = i = 1; i1 <= this.spr_u00AC_.spr_u00A9_; i1 = i) {
         int j1 = i;
         byte b1 = this.spr_u00AE_[i];
         i++;
         this.spr_u2026_[j1] = b1;
      }

      int j = 1;

      for (int k = i = this.spr_u00AC_.spr_u00A9_ + 1; k <= this.spr_u00AC_.spr_u2026_; k = i) {
         byte[] abyte = this.spr_u2026_;
         int l = i;
         byte b0 = (byte)spriiea.spr_u2046__u2013__uFEFF__u2014_/* $VF was: spr⁆–﻿— */(this.spr_u00AE_[i], this.spr_u00AE_[j]);
         i++;
         abyte[l] = b0;
         j++;
      }
   }

   public sprbeea(ImageOutputStream imageoutputstream, sprndea sprndea) {
      this(imageoutputstream, sprndea, spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("?)+G\".(\"*&)\"D&2&-+%%(\"9"));
   }

   public void spr_u2593__u2013__uFEFF__u2014_/* $VF was: spr▓–﻿— */(int[] aint) {
      if (aint.length == this.spr_u00AC_.spr_u2031_) {
         int i = 1;
         if (this.spr_u00AC_.spr_u00AE_ <= 8) {
            int[] aint1 = aint;
            int j = aint.length;

            int k;
            for (int k4 = k = 0; k4 < j; k4 = k) {
               int l = aint1[k];
               int l4 = i;
               byte b3 = (byte)l;
               i++;
               k++;
               this.spr_u00AE_[l4] = b3;
            }
         } else {
            int[] aint2 = aint;
            int i2 = aint.length;

            int j2;
            for (int l2 = j2 = 0; l2 < i2; l2 = j2) {
               int k2 = aint2[j2];
               int j4 = i;
               int i5 = k2 >> 8;
               i++;
               this.spr_u00AE_[j4] = (byte)i5;
               int k3 = i;
               byte b0 = (byte)k2;
               i++;
               j2++;
               this.spr_u00AE_[k3] = b0;
            }
         }
      } else {
         if (aint.length >= this.spr_u00AC_.spr_u2018_ && this.spr_u00A7_) {
            sprnkea.spr_u201C__u00A9__uFEFF__u2014_/* $VF was: spr“©﻿— */(this.spr_u00AC_, aint, aint, false);
         }

         if (this.spr_u00AC_.spr_u00AE_ <= 8) {
            int i1 = 0;
            int k1 = 1;

            for (int i3 = i1; i3 < this.spr_u00AC_.spr_u2031_; i3 = i1) {
               int l3 = k1++;
               byte b1 = (byte)aint[i1];
               i1++;
               this.spr_u00AE_[l3] = b1;
            }
         } else {
            int j1 = 0;
            int l1 = 1;

            for (int j3 = j1; j3 < this.spr_u00AC_.spr_u2031_; j3 = j1) {
               this.spr_u00AE_[l1++] = (byte)(aint[j1] >> 8);
               int i4 = l1++;
               byte b2 = (byte)aint[j1];
               j1++;
               this.spr_u00AE_[i4] = b2;
            }
         }
      }
   }

   public void spr_u2579__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╹﻿—﻿— */(sprmmea sprmmea, int i) {
      this.spr_u2157__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅗﻿—﻿— */(sprmmea, i, false);
   }

   public void spr_u25D0__u2013__uFEFF__u2014_/* $VF was: spr◐–﻿— */(sprbnea sprbnea, spruja spruja) {
      if (spruja == null) {
         throw new sprvhea(
            sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\fw\u001aD\u000br\rl\u0010A\u0011h\u000e'\u0011b\u0012r\nu\u0006tCfCw\u0011b\u0007n\u0000f\u0017b")
         );
      }

      this.spr_uFE3B_ = sprbnea;
      this.spr_u2022_ = spruja;
   }

   public void spr_u2120__u2013__uFEFF__u2014_/* $VF was: spr℠–﻿— */(sprbnea sprbnea, int i) {
      this.spr_u25D0__u2013__uFEFF__u2014_/* $VF was: spr◐–﻿— */(sprbnea, sprceea.spr_u2584__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▄﻿—﻿— */(i, this.spr_u00AC_));
   }

   public void spr_u00AE__u00AC__uFEFF__u2014_/* $VF was: spr®¬﻿— */(int[] aint) {
      this.spr_u250D__u2013__uFEFF__u2014_/* $VF was: spr┍–﻿— */(aint, -1);
   }

   public void spr_u2102__uFEFF__u2014__uFEFF__u2014_/* $VF was: sprℂ﻿—﻿— */(int i) {
      if (i >= 0 && i <= 9) {
         this.spr_u2031_ = i;
      } else {
         throw new sprvhea(
            new StringBuilder()
               .insert(0, spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\b\t\u0017\u0016\u0002\u0017\u0014\r\b\nG\b\u0002\u0012\u0002\bG\r\t\u0012\u0006\b\u000e\u0000GL"))
               .append(i)
               .append(sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J'.r\u0010sCe\u0006'S)M>"))
               .toString()
         );
      }
   }

   public void spr_u253C__u2013__uFEFF__u2014_/* $VF was: spr┼–﻿— */() {
      int i;
      for (int j = i = 1; j <= this.spr_u00AC_.spr_u2026_; j = i) {
         byte[] abyte = this.spr_u2026_;
         byte b0 = this.spr_u00AE_[i];
         int k = i;
         b0 = (byte)spriiea.spr_u2547__u2013__uFEFF__u2014_/* $VF was: spr╇–﻿— */(b0, this.spr_u203B_[i]);
         i++;
         abyte[k] = b0;
      }
   }

   public void spr_u250D__u2013__uFEFF__u2014_/* $VF was: spr┍–﻿— */(int[] aint, int i) {
      this.spr_u2243__u2013__uFEFF__u2014_/* $VF was: spr≃–﻿— */(aint, i);
   }

   public void spr_u2521__u2013__uFEFF__u2014_/* $VF was: spr┡–﻿— */(sprbnea sprbnea) {
      this.spr_u2120__u2013__uFEFF__u2014_/* $VF was: spr℠–﻿— */(sprbnea, 8);
   }

   public void spr_u215B__u2013__uFEFF__u2014_/* $VF was: spr⅛–﻿— */() {
      int i;
      for (int j = i = 1; j <= this.spr_u00AC_.spr_u2026_; j = i) {
         int k = i;
         byte b0 = this.spr_u00AE_[i];
         i++;
         this.spr_u2026_[k] = b0;
      }
   }

   public void spr_u233A__u2013__uFEFF__u2014_/* $VF was: spr⌺–﻿— */(sprnkea sprnkea, int i) {
      this.spr_u00A7_ = sprnkea.spr_u201D_;
      if (sprnkea.spr_u2020_ == sprddea.spr_u201D_) {
         this.spr_u2243__u2013__uFEFF__u2014_/* $VF was: spr≃–﻿— */(sprnkea.spr_u2018_, i);
      } else {
         this.spr_u254B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╋﻿—﻿— */(sprnkea.spr_u00B6_, i);
      }
   }

   public void spr_u3180__uFEFF__u2014__uFEFF__u2014_/* $VF was: sprㆀ﻿—﻿— */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public sprbgea spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u2327__u2013__uFEFF__u2014_/* $VF was: spr⌧–﻿— */(int i) {
      this.spr_u201D_ = i;
   }

   public String spr_u250E__u215F_/* $VF was: spr┎⅟ */() {
      return this.spr_u2046_;
   }

   public void spr_u2583__u2013__uFEFF__u2014_/* $VF was: spr▃–﻿— */(byte[][] abyte) {
      int i;
      for (int j = i = 0; j < this.spr_u00AC_.spr_u2020_; j = i) {
         this.spr_u254B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╋﻿—﻿— */(abyte[i], i++);
      }
   }

   public void spr_u322C__u20DD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr㈬⃝﻿—﻿— */(int[][] aint) {
      int i;
      for (int j = i = 0; j < this.spr_u00AC_.spr_u2020_; j = i) {
         this.spr_u2243__u2013__uFEFF__u2014_/* $VF was: spr≃–﻿— */(aint[i], i++);
      }
   }

   public void spr_u254B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╋﻿—﻿— */(byte[] abyte, int i) {
      this.spr_u2154__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅔﻿—﻿— */(i);
      this.spr_u258B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▋﻿—﻿— */(abyte);
      this.spr_u3020__u2013__uFEFF__u2014_/* $VF was: spr〠–﻿— */(i);
   }

   public boolean spr_u258F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▏﻿—﻿— */() {
      return this.spr_u00A7_;
   }

   @Deprecated
   public void spr_u2540__u2013__uFEFF__u2014_/* $VF was: spr╀–﻿— */(sprnkea sprnkea) {
      this.spr_u250D__u2013__uFEFF__u2014_/* $VF was: spr┍–﻿— */(sprnkea.spr_u2018_, sprnkea.spr_u250E__u00AC__uFEFF__u2014_/* $VF was: spr┎¬﻿— */());
   }

   public double spr_u251B__u2013__uFEFF__u2014_/* $VF was: spr┛–﻿— */() {
      if (this.spr_u00B6_ < 6) {
         throw new sprvhea(
            spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u0011\u0014\u0010G\u0006\u0002D\u0004\u0005\u000b\b\u0002\u0000G\u0005\u0001\u0010\u0002\u0016G\u0001\t\u0000OM"
            )
         );
      }

      double d0 = this.spr_u201C_.spr_u253E__u2013__uFEFF__u2014_/* $VF was: spr┾–﻿— */();
      double d1 = (this.spr_u00AC_.spr_u2026_ + 1) * this.spr_u00AC_.spr_u2020_;
      return d0 / d1;
   }

   public sprzcea spr_u2501__u2013__uFEFF__u2014_/* $VF was: spr━–﻿— */() {
      return this.spr_uFEFF__u2014_;
   }

   private /* synthetic */ void spr_u2157__uFEFF__u2014__uFEFF__u2014_(sprmmea arg0, int arg1, boolean arg2) {
        boolean bl;
        boolean bl2 = bl = this.spr_u00B6_ >= 4;
        if (arg2 && arg0.spr_u25A8__uFEFF__u2014__uFEFF__u2014_() < 6) {
            throw new sprmnea(spreno.spr_u2156__u201C_((String)"\u0013\u0016\u000e\u0001\u0003D\u0013\u000bG\u0007\b\u0014\u001eD\u000b\u0005\u0014\u0010G\u0007\u000f\u0011\t\u000f\u0014D\u0005\u0011\u0013D\u0015\u0001\u0006\u0000\u0002\u0016G\f\u0006\u0017G\n\b\u0010G\u0001\t\u0000\u0002\u0000"));
        }
        Iterator iterator = arg0.spr_u2501__u2013__uFEFF__u2014_().spr_u258D__u2013__uFEFF__u2014_().iterator();
        block0: while (true) {
            Iterator iterator2 = iterator;
            while (iterator2.hasNext()) {
                boolean bl3;
                sprwkea sprwkea2;
                block14: {
                    boolean bl4;
                    block13: {
                        block12: {
                            sprwkea2 = (sprwkea)iterator.next();
                            if (sprwkea2.spr_u2580__u2013__uFEFF__u2014_() < 4 && bl) {
                                iterator2 = iterator;
                                continue;
                            }
                            bl4 = false;
                            if (!sprwkea2.spr_u2026_) break block12;
                            if (!sprwkea2.spr_u2020_.equals("PLTE")) break block13;
                            if (this.spr_u00AC_.spr_u201C_ && sprafea.spr_u258C__u2013__uFEFF__u2014_((int)arg1, (int)1)) {
                                bl4 = true;
                            }
                            if (this.spr_u00AC_.spr_u201D_ || !sprafea.spr_u258C__u2013__uFEFF__u2014_((int)arg1, (int)8)) break block13;
                            bl3 = bl4 = true;
                            break block14;
                        }
                        boolean bl5 = sprwkea2 instanceof sprdeea;
                        boolean bl6 = sprwkea2.spr_u2018_;
                        if (sprafea.spr_u258C__u2013__uFEFF__u2014_((int)arg1, (int)8)) {
                            bl4 = true;
                        }
                        if (bl6 && sprafea.spr_u258C__u2013__uFEFF__u2014_((int)arg1, (int)4)) {
                            bl4 = true;
                        }
                        if (sprwkea2.spr_u2020_.equals("tRNS") && sprafea.spr_u258C__u2013__uFEFF__u2014_((int)arg1, (int)64)) {
                            bl4 = true;
                        }
                        if (sprwkea2.spr_u2020_.equals("pHYs") && sprafea.spr_u258C__u2013__uFEFF__u2014_((int)arg1, (int)16)) {
                            bl4 = true;
                        }
                        if (bl5 && sprafea.spr_u258C__u2013__uFEFF__u2014_((int)arg1, (int)32)) {
                            bl4 = true;
                        }
                        if (!(!sprafea.spr_u258C__u2013__uFEFF__u2014_((int)arg1, (int)256) || sprafea.spr_u258C__uFEFF__u2014__uFEFF__u2014_((sprwkea)sprwkea2) || bl5 || sprwkea2.spr_u2020_.equals("hIST") || sprwkea2.spr_u2020_.equals("tIME"))) {
                            bl4 = true;
                        }
                        if (sprwkea2 instanceof spremea) {
                            bl4 = false;
                        }
                    }
                    bl3 = bl4;
                }
                if (!bl3) continue block0;
                this.spr_uFEFF__u2014_.spr_u2534__u2013__uFEFF__u2014_(sprwkea.spr_u2517__u2013__uFEFF__u2014_((sprwkea)sprwkea2, (sprndea)this.spr_u00AC_));
                continue block0;
            }
            break;
        }
    }

   private /* synthetic */ void spr_u2154__uFEFF__u2014__uFEFF__u2014_(int arg0) {
        if (this.spr_u201C_ == null) {
            this.spr_u2523__u2013_();
        }
        ++this.spr_u2019_;
        if (arg0 >= 0 && this.spr_u2019_ != arg0) {
            throw new sprvhea(new StringBuilder().insert(0, spreno.spr_u2156__u201C_((String)"\u0015\u000b\u0010\u0017G\t\u0012\u0017\u0013D\u0005\u0001G\u0013\u0015\r\u0013\u0010\u0002\nG\r\tD\b\u0016\u0003\u0001\u0015^G\u0001\u001f\u0014\u0002\u0007\u0013\u0001\u0003^")).append(this.spr_u2019_).append(sprwjaa.spr_u2156__u201C_((String)"Cw\u0002t\u0010b\u0007=")).append(arg0).toString());
        }
        sprbeea sprbeea2 = this;
        byte[] byArray = sprbeea2.spr_u00AE_;
        sprbeea2.spr_u00AE_ = sprbeea2.spr_u203B_;
        sprbeea2.spr_u203B_ = byArray;
    }

   private /* synthetic */ void spr_u3020__u2013__uFEFF__u2014_(int arg0) {
        this.spr_u258A__uFEFF__u2014__uFEFF__u2014_(arg0);
        try {
            sprbeea sprbeea2 = this;
            sprbeea2.spr_u2013_.write(sprbeea2.spr_u2026_, 0, this.spr_u00AC_.spr_u2026_ + 1);
            return;
        }
        catch (IOException iOException) {
            throw new sprvhea((Throwable)iOException);
        }
    }

   private void spr_u2522__u2013__uFEFF__u2014_() {
      com.spire.presentation.packages.sprmgea recoveredValue2 = new com.spire.presentation.packages.sprmgea((com.spire.presentation.packages.sprndea)((this.spr_u00AC_)));
      com.spire.presentation.packages.sprpfea recoveredValue3 = ((com.spire.presentation.packages.sprmgea)(recoveredValue2)).spr_u2121__u2013__uFEFF__u2014_();
      javax.imageio.stream.ImageOutputStream recoveredValue4 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprpfea)(recoveredValue3)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue4));
      return;
   }

   private void spr_u2523__u2013_() {
      com.spire.presentation.packages.sprblea recoveredValue3 = new com.spire.presentation.packages.sprblea((javax.imageio.stream.ImageOutputStream)((this.spr_u203C_)), (int)((this.spr_u2122_)));
      this.spr_u201C_ = recoveredValue3;
      java.util.zip.Deflater recoveredValue6 = new java.util.zip.Deflater((int)((this.spr_u2031_)));
      java.util.zip.Deflater recoveredValue7 = recoveredValue6;
      int recoveredValue8 = this.spr_u201D_;
      ((java.util.zip.Deflater)(recoveredValue6)).setStrategy((int)(recoveredValue8));
      java.util.zip.DeflaterOutputStream recoveredValue11 = new java.util.zip.DeflaterOutputStream((java.io.OutputStream)((this.spr_u201C_)), (java.util.zip.Deflater)(recoveredValue7));
      this.spr_u2013_ = recoveredValue11;
      this.spr_u2109__uFEFF__u2014__uFEFF__u2014_();
      this.spr_u21A1__u2013__uFEFF__u2014_();
      return;
   }

   private void spr_u2102__u2013__uFEFF__u2014_() {
      this.spr_u322E__u20DE__uFEFF__u2014__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 5;
      com.spire.presentation.packages.sprzcea recoveredValue0 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
      javax.imageio.stream.ImageOutputStream recoveredValue1 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprzcea)(recoveredValue0)).spr_u250F__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue1), (int)(recoveredValue2));
      com.spire.presentation.packages.sprzcea recoveredValue4 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
      java.util.List recoveredValue5 = ((com.spire.presentation.packages.sprzcea)(recoveredValue4)).spr_u00AC__u00AC__uFEFF__u2014_();
      java.util.List recoveredValue6 = recoveredValue5;
      boolean recoveredValue7 = ((java.util.List)(recoveredValue6)).isEmpty();
      if (!((recoveredValue7 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprvhea recoveredValue21 = new com.spire.presentation.packages.sprvhea((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).append((int)((((java.util.List)(recoveredValue6)).size())))))).append((java.lang.String)((com.spire.presentation.packages.sprwjaa.spr_u2156__u201C_((java.lang.String)(("Cd\u000br\rl\u0010'\u0014b\u0011bCi\fsCp\u0011n\u0017s\u0006iB'&`Y'"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprwkea)(((com.spire.presentation.packages.sprwkea)((java.lang.Object)((((java.util.List)(recoveredValue6)).get((int)(0)))))))).toString())))))).toString())));
         throw recoveredValue21;
      }
      ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 6;
      return;
   }

   private void spr_u2109__uFEFF__u2014__uFEFF__u2014_() {
      ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 0;
      javax.imageio.stream.ImageOutputStream recoveredValue0 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
      byte[] recoveredValue1 = com.spire.presentation.packages.spriiea.spr_u322D__u20DF__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.spriiea.spr_u25D0__uFEFF__u2014__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue0), (byte[])(recoveredValue1));
      com.spire.presentation.packages.sprggea recoveredValue4 = new com.spire.presentation.packages.sprggea((com.spire.presentation.packages.sprndea)((((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_)));
      com.spire.presentation.packages.sprggea recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprndea recoveredValue6 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprndea)(recoveredValue6)).spr_u2021_;
      ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2595__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue7));
      com.spire.presentation.packages.sprndea recoveredValue8 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprndea)(recoveredValue8)).spr_u2020_;
      ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u251A__u2013__uFEFF__u2014_((int)(recoveredValue9));
      com.spire.presentation.packages.sprndea recoveredValue10 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
      int recoveredValue11 = ((com.spire.presentation.packages.sprndea)(recoveredValue10)).spr_u00AE_;
      ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u233C__u2013__uFEFF__u2014_((int)(recoveredValue11));
      int recoveredValue12 = 0;
      com.spire.presentation.packages.sprndea recoveredValue13 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
      boolean recoveredValue14 = ((com.spire.presentation.packages.sprndea)(recoveredValue13)).spr_u2122_;
      if ((recoveredValue14 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprndea recoveredValue15 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
         boolean recoveredValue16 = ((com.spire.presentation.packages.sprndea)(recoveredValue15)).spr_u201C_;
         if ((recoveredValue16 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprndea recoveredValue17 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
            boolean recoveredValue18 = ((com.spire.presentation.packages.sprndea)(recoveredValue17)).spr_u201D_;
            if ((recoveredValue18 ? 1 : 0) != 0) {
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2588__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue12));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u3181__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2545__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2557__u2013__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprpfea recoveredValue19 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2121__u2013__uFEFF__u2014_();
               javax.imageio.stream.ImageOutputStream recoveredValue20 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprpfea)(recoveredValue19)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue20));
               return;
            } else {
               int recoveredValue21 = recoveredValue12 + (2);
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2588__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue21));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u3181__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2545__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2557__u2013__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprpfea recoveredValue22 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2121__u2013__uFEFF__u2014_();
               javax.imageio.stream.ImageOutputStream recoveredValue23 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprpfea)(recoveredValue22)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue23));
               return;
            }
         } else {
            int recoveredValue24 = recoveredValue12 + (1);
            com.spire.presentation.packages.sprndea recoveredValue25 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
            boolean recoveredValue26 = ((com.spire.presentation.packages.sprndea)(recoveredValue25)).spr_u201D_;
            if ((recoveredValue26 ? 1 : 0) != 0) {
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2588__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue24));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u3181__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2545__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2557__u2013__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprpfea recoveredValue27 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2121__u2013__uFEFF__u2014_();
               javax.imageio.stream.ImageOutputStream recoveredValue28 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprpfea)(recoveredValue27)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue28));
               return;
            } else {
               int recoveredValue29 = recoveredValue24 + (2);
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2588__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue29));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u3181__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2545__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2557__u2013__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprpfea recoveredValue30 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2121__u2013__uFEFF__u2014_();
               javax.imageio.stream.ImageOutputStream recoveredValue31 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprpfea)(recoveredValue30)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue31));
               return;
            }
         }
      } else {
         int recoveredValue32 = recoveredValue12 + (4);
         com.spire.presentation.packages.sprndea recoveredValue33 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
         boolean recoveredValue34 = ((com.spire.presentation.packages.sprndea)(recoveredValue33)).spr_u201C_;
         if ((recoveredValue34 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprndea recoveredValue35 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
            boolean recoveredValue36 = ((com.spire.presentation.packages.sprndea)(recoveredValue35)).spr_u201D_;
            if ((recoveredValue36 ? 1 : 0) != 0) {
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2588__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue32));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u3181__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2545__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2557__u2013__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprpfea recoveredValue37 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2121__u2013__uFEFF__u2014_();
               javax.imageio.stream.ImageOutputStream recoveredValue38 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprpfea)(recoveredValue37)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue38));
               return;
            } else {
               int recoveredValue39 = recoveredValue32 + (2);
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2588__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue39));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u3181__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2545__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2557__u2013__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprpfea recoveredValue40 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2121__u2013__uFEFF__u2014_();
               javax.imageio.stream.ImageOutputStream recoveredValue41 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprpfea)(recoveredValue40)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue41));
               return;
            }
         } else {
            int recoveredValue42 = recoveredValue32 + (1);
            com.spire.presentation.packages.sprndea recoveredValue43 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
            boolean recoveredValue44 = ((com.spire.presentation.packages.sprndea)(recoveredValue43)).spr_u201D_;
            if ((recoveredValue44 ? 1 : 0) != 0) {
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2588__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue42));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u3181__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2545__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2557__u2013__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprpfea recoveredValue45 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2121__u2013__uFEFF__u2014_();
               javax.imageio.stream.ImageOutputStream recoveredValue46 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprpfea)(recoveredValue45)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue46));
               return;
            } else {
               int recoveredValue47 = recoveredValue42 + (2);
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2588__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue47));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u3181__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2545__u2013__uFEFF__u2014_((int)(0));
               ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2557__u2013__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprpfea recoveredValue48 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u2121__u2013__uFEFF__u2014_();
               javax.imageio.stream.ImageOutputStream recoveredValue49 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprpfea)(recoveredValue48)).spr_u2447__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue49));
               return;
            }
         }
      }
   }

   private void spr_u21A1__u2013__uFEFF__u2014_() {
      int recoveredValue0 = 0;
      ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 1;
      this.spr_u322E__u20DE__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprzcea recoveredValue1 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
      javax.imageio.stream.ImageOutputStream recoveredValue2 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprzcea)(recoveredValue1)).spr_u250F__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue2), (int)(recoveredValue3));
      int recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 2;
      com.spire.presentation.packages.sprzcea recoveredValue6 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
      javax.imageio.stream.ImageOutputStream recoveredValue7 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprzcea)(recoveredValue6)).spr_u250F__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue7), (int)(recoveredValue8));
      int recoveredValue10 = recoveredValue9;
      if (recoveredValue9 <= 0) {
         if (recoveredValue10 != 0) {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 3;
            com.spire.presentation.packages.sprzcea recoveredValue11 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
            javax.imageio.stream.ImageOutputStream recoveredValue12 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
            int recoveredValue13 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprzcea)(recoveredValue11)).spr_u250F__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue12), (int)(recoveredValue13));
            int recoveredValue15 = recoveredValue14;
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 4;
            return;
         } else {
            com.spire.presentation.packages.sprndea recoveredValue16 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
            boolean recoveredValue17 = ((com.spire.presentation.packages.sprndea)(recoveredValue16)).spr_u201C_;
            if (!((recoveredValue17 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprvhea recoveredValue21 = new com.spire.presentation.packages.sprvhea((java.lang.String)((com.spire.presentation.packages.sprwjaa.spr_u2156__u201C_((java.lang.String)(("j\nt\u0010n\r`Cw\u0002k\u0006s\u0017b"))))));
               throw recoveredValue21;
            }
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 3;
            com.spire.presentation.packages.sprzcea recoveredValue22 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
            javax.imageio.stream.ImageOutputStream recoveredValue23 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
            int recoveredValue24 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_;
            int recoveredValue25 = ((com.spire.presentation.packages.sprzcea)(recoveredValue22)).spr_u250F__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue23), (int)(recoveredValue24));
            int recoveredValue26 = recoveredValue25;
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 4;
            return;
         }
      } else {
         com.spire.presentation.packages.sprndea recoveredValue27 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
         boolean recoveredValue28 = ((com.spire.presentation.packages.sprndea)(recoveredValue27)).spr_u201D_;
         if (!((recoveredValue28 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprvhea recoveredValue32 = new com.spire.presentation.packages.sprvhea((java.lang.String)((com.spire.presentation.packages.spreno.spr_u2156__u201C_((java.lang.String)(("\u0004\u0005\t\n\b\u0010G\u0013\u0015\r\u0013\u0001G\u0014\u0006\b\u0002\u0010\u0013\u0001G\u0002\b\u0016G\u0010\u000f\r\u0014D\u0001\u000b\u0015\t\u0006\u0010"))))));
            throw recoveredValue32;
         }
         if (recoveredValue10 != 0) {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 3;
            com.spire.presentation.packages.sprzcea recoveredValue33 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
            javax.imageio.stream.ImageOutputStream recoveredValue34 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
            int recoveredValue35 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_;
            int recoveredValue36 = ((com.spire.presentation.packages.sprzcea)(recoveredValue33)).spr_u250F__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue34), (int)(recoveredValue35));
            int recoveredValue37 = recoveredValue36;
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 4;
            return;
         } else {
            com.spire.presentation.packages.sprndea recoveredValue38 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
            boolean recoveredValue39 = ((com.spire.presentation.packages.sprndea)(recoveredValue38)).spr_u201C_;
            if (!((recoveredValue39 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprvhea recoveredValue43 = new com.spire.presentation.packages.sprvhea((java.lang.String)((com.spire.presentation.packages.sprwjaa.spr_u2156__u201C_((java.lang.String)(("j\nt\u0010n\r`Cw\u0002k\u0006s\u0017b"))))));
               throw recoveredValue43;
            }
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 3;
            com.spire.presentation.packages.sprzcea recoveredValue44 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
            javax.imageio.stream.ImageOutputStream recoveredValue45 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u203C_;
            int recoveredValue46 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_;
            int recoveredValue47 = ((com.spire.presentation.packages.sprzcea)(recoveredValue44)).spr_u250F__u2013__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue45), (int)(recoveredValue46));
            int recoveredValue48 = recoveredValue47;
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_ = 4;
            return;
         }
      }
   }

   private void spr_u258A__uFEFF__u2014__uFEFF__u2014_(int arg0) {
      com.spire.presentation.packages.sprlfea recoveredValue0 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2018_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprlfea)(recoveredValue0)).spr_u250C__u00AC__uFEFF__u2014_((int)(arg0));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprlfea recoveredValue2 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2018_;
         com.spire.presentation.packages.sprtgea recoveredValue3 = ((com.spire.presentation.packages.sprlfea)(recoveredValue2)).spr_u222B__u00AC__uFEFF__u2014_((int)(arg0), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprtgea recoveredValue4 = recoveredValue3;
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2026_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprtgea)(recoveredValue4)).spr_u00B6_;
         byte recoveredValue7 = (byte)(recoveredValue6);
         recoveredValue5[0] = recoveredValue7;
         int[] recoveredValue8 = com.spire.presentation.packages.sprhgea.spr_u2031_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprtgea)(recoveredValue4)).ordinal();
         int recoveredValue10 = recoveredValue8[recoveredValue9];
         switch (recoveredValue10) {
            case 1: {
            com.spire.presentation.packages.sprbeea recoveredValue11 = (com.spire.presentation.packages.sprbeea)(this);
            looprecoveredValue12: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprbeea recoveredValue13 = (com.spire.presentation.packages.sprbeea)(recoveredValue11);
                  recoveredValue11 = recoveredValue13;
                  continue looprecoveredValue12;
               } else {
                  ((com.spire.presentation.packages.sprbeea)(recoveredValue11)).spr_u215B__u2013__uFEFF__u2014_();
                  recoveredValue11.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue4), (boolean)(((0 & 1) != 0)));
                  return;
               }
            }
            }
            case 2: {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u2531__u2013__uFEFF__u2014_();
            this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue4), (boolean)(((0 & 1) != 0)));
            return;
            }
            case 3: {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u253C__u2013__uFEFF__u2014_();
            this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue4), (boolean)(((0 & 1) != 0)));
            return;
            }
            case 4: {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u252C__u2013__uFEFF__u2014_();
            this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue4), (boolean)(((0 & 1) != 0)));
            return;
            }
            case 5: {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u21C7__u2013__uFEFF__u2014_();
            this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue4), (boolean)(((0 & 1) != 0)));
            return;
            }
            default: {
            com.spire.presentation.packages.sprllea recoveredValue25 = new com.spire.presentation.packages.sprllea((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spreno.spr_u2156__u201C_((java.lang.String)(("!\r\u000b\u0010\u0002\u0016G\u0010\u001e\u0014\u0002D"))))))))).append((java.lang.Object)(recoveredValue4))))).append((java.lang.String)((com.spire.presentation.packages.sprwjaa.spr_u2156__u201C_((java.lang.String)(("Ci\fsCn\u000ew\u000fb\u000eb\rs\u0006c"))))))))).toString())));
            throw recoveredValue25;
            }
         }
      } else {
         ((com.spire.presentation.packages.sprbeea)(this)).spr_u215B__u2013__uFEFF__u2014_();
         com.spire.presentation.packages.sprtgea recoveredValue26 = com.spire.presentation.packages.sprtgea.spr_u2026_;
         this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue26), (boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.packages.sprbeea)(this)).spr_u2531__u2013__uFEFF__u2014_();
         com.spire.presentation.packages.sprtgea recoveredValue27 = com.spire.presentation.packages.sprtgea.spr_u2019_;
         this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue27), (boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.packages.sprbeea)(this)).spr_u253C__u2013__uFEFF__u2014_();
         com.spire.presentation.packages.sprtgea recoveredValue28 = com.spire.presentation.packages.sprtgea.spr_u201C_;
         this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue28), (boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.packages.sprbeea)(this)).spr_u252C__u2013__uFEFF__u2014_();
         com.spire.presentation.packages.sprtgea recoveredValue29 = com.spire.presentation.packages.sprtgea.spr_u2018_;
         this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue29), (boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.packages.sprbeea)(this)).spr_u21C7__u2013__uFEFF__u2014_();
         com.spire.presentation.packages.sprtgea recoveredValue30 = com.spire.presentation.packages.sprtgea.spr_u00AE_;
         this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue30), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprlfea recoveredValue31 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2018_;
         com.spire.presentation.packages.sprtgea recoveredValue32 = ((com.spire.presentation.packages.sprlfea)(recoveredValue31)).spr_u222B__u00AC__uFEFF__u2014_((int)(arg0), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprtgea recoveredValue33 = recoveredValue32;
         byte[] recoveredValue34 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2026_;
         int recoveredValue35 = ((com.spire.presentation.packages.sprtgea)(recoveredValue33)).spr_u00B6_;
         byte recoveredValue36 = (byte)(recoveredValue35);
         recoveredValue34[0] = recoveredValue36;
         int[] recoveredValue37 = com.spire.presentation.packages.sprhgea.spr_u2031_;
         int recoveredValue38 = ((com.spire.presentation.packages.sprtgea)(recoveredValue33)).ordinal();
         int recoveredValue39 = recoveredValue37[recoveredValue38];
         switch (recoveredValue39) {
            case 1: {
            com.spire.presentation.packages.sprbeea recoveredValue40 = (com.spire.presentation.packages.sprbeea)(this);
            looprecoveredValue41: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprbeea recoveredValue42 = (com.spire.presentation.packages.sprbeea)(recoveredValue40);
                  recoveredValue40 = recoveredValue42;
                  continue looprecoveredValue41;
               } else {
                  ((com.spire.presentation.packages.sprbeea)(recoveredValue40)).spr_u215B__u2013__uFEFF__u2014_();
                  recoveredValue40.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue33), (boolean)(((0 & 1) != 0)));
                  return;
               }
            }
            }
            case 2: {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u2531__u2013__uFEFF__u2014_();
            this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue33), (boolean)(((0 & 1) != 0)));
            return;
            }
            case 3: {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u253C__u2013__uFEFF__u2014_();
            this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue33), (boolean)(((0 & 1) != 0)));
            return;
            }
            case 4: {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u252C__u2013__uFEFF__u2014_();
            this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue33), (boolean)(((0 & 1) != 0)));
            return;
            }
            case 5: {
            ((com.spire.presentation.packages.sprbeea)(this)).spr_u21C7__u2013__uFEFF__u2014_();
            this.spr_u215C__uFEFF__u2014__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(recoveredValue33), (boolean)(((0 & 1) != 0)));
            return;
            }
            default: {
            com.spire.presentation.packages.sprllea recoveredValue54 = new com.spire.presentation.packages.sprllea((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spreno.spr_u2156__u201C_((java.lang.String)(("!\r\u000b\u0010\u0002\u0016G\u0010\u001e\u0014\u0002D"))))))))).append((java.lang.Object)(recoveredValue33))))).append((java.lang.String)((com.spire.presentation.packages.sprwjaa.spr_u2156__u201C_((java.lang.String)(("Ci\fsCn\u000ew\u000fb\u000eb\rs\u0006c"))))))))).toString())));
            throw recoveredValue54;
            }
         }
      }
   }

   private void spr_u215C__uFEFF__u2014__uFEFF__u2014_(int arg0, com.spire.presentation.packages.sprtgea arg1, boolean arg2) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2021_;
      java.util.Arrays.fill((int[])(recoveredValue0), (int)(0));
      int recoveredValue1 = 0;
      int recoveredValue2 = 1;
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(1);
      looprecoveredValue6: while (true) {
         com.spire.presentation.packages.sprndea recoveredValue7 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00AC_;
         int recoveredValue8 = ((com.spire.presentation.packages.sprndea)(recoveredValue7)).spr_u2026_;
         if (recoveredValue5 > recoveredValue8) {
            com.spire.presentation.packages.sprlfea recoveredValue9 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2018_;
            double recoveredValue10 = (double)(recoveredValue3);
            int[] recoveredValue11 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2021_;
            ((com.spire.presentation.packages.sprlfea)(recoveredValue9)).spr_u258F__u00AC__uFEFF__u2014_((int)(arg0), (com.spire.presentation.packages.sprtgea)(arg1), (double)(recoveredValue10), (int[])(recoveredValue11), (boolean)(arg2));
            return;
         } else {
            byte[] recoveredValue12 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2026_;
            byte recoveredValue13 = recoveredValue12[recoveredValue4];
            byte recoveredValue14 = recoveredValue13;
            if (recoveredValue13 >= 0) {
               int recoveredValue15 = (recoveredValue3 + recoveredValue14);
               int recoveredValue16 = recoveredValue15;
               int[] recoveredValue17 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2021_;
               int recoveredValue18 = (recoveredValue14 & 255);
               int recoveredValue19 = recoveredValue17[recoveredValue18];
               int recoveredValue20 = (recoveredValue19 + 1);
               int recoveredValue21 = recoveredValue4 + (1);
               recoveredValue17[recoveredValue18] = recoveredValue20;
               int recoveredValue22 = (int)(recoveredValue16);
               int recoveredValue23 = (int)(recoveredValue21);
               int recoveredValue24 = (int)(recoveredValue21);
               recoveredValue3 = recoveredValue22;
               recoveredValue4 = recoveredValue23;
               recoveredValue5 = recoveredValue24;
               continue looprecoveredValue6;
            } else {
               int recoveredValue25 = (recoveredValue3 - recoveredValue14);
               int recoveredValue26 = recoveredValue25;
               int[] recoveredValue27 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2021_;
               int recoveredValue28 = (recoveredValue14 & 255);
               int recoveredValue29 = recoveredValue27[recoveredValue28];
               int recoveredValue30 = (recoveredValue29 + 1);
               int recoveredValue31 = recoveredValue4 + (1);
               recoveredValue27[recoveredValue28] = recoveredValue30;
               int recoveredValue32 = (int)(recoveredValue26);
               int recoveredValue33 = (int)(recoveredValue31);
               int recoveredValue34 = (int)(recoveredValue31);
               recoveredValue3 = recoveredValue32;
               recoveredValue4 = recoveredValue33;
               recoveredValue5 = recoveredValue34;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private void spr_u322E__u20DE__uFEFF__u2014__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbnea recoveredValue0 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFE3B_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.spruja recoveredValue1 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
         if (!(recoveredValue1 != null)) {
            return;
         }
         int recoveredValue2 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u00B6_;
         int recoveredValue6;
         joinrecoveredValue3: {
   if (recoveredValue2 < 4) {
            recoveredValue6 = (int)(0);
            break joinrecoveredValue3;
         } else {
            recoveredValue6 = (int)(1);
            break joinrecoveredValue3;
         }
         }
         int recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprbnea recoveredValue8 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFE3B_;
         java.util.ArrayList recoveredValue9 = ((com.spire.presentation.packages.sprbnea)(recoveredValue8)).spr_u258D__u2013__uFEFF__u2014_();
         java.util.Iterator recoveredValue10 = ((java.util.ArrayList)(recoveredValue9)).iterator();
         java.util.Iterator recoveredValue11 = recoveredValue10;
         looprecoveredValue12: while (true) {
            java.util.Iterator recoveredValue13 = (java.util.Iterator)(recoveredValue11);
            looprecoveredValue14: while (true) {
               boolean recoveredValue15 = ((java.util.Iterator)(recoveredValue13)).hasNext();
               if ((recoveredValue15 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue16 = ((java.util.Iterator)(recoveredValue11)).next();
                  com.spire.presentation.packages.sprwkea recoveredValue17 = (com.spire.presentation.packages.sprwkea)((java.lang.Object)(recoveredValue16));
                  com.spire.presentation.packages.sprwkea recoveredValue18 = recoveredValue17;
                  int recoveredValue19 = ((com.spire.presentation.packages.sprwkea)(recoveredValue17)).spr_u2580__u2013__uFEFF__u2014_();
                  int recoveredValue20 = recoveredValue19;
                  if (recoveredValue19 > 4) {
                     if (recoveredValue20 < 4) {
                        boolean recoveredValue21 = ((com.spire.presentation.packages.sprwkea)(recoveredValue18)).spr_u2026_;
                        if ((recoveredValue21 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spruja recoveredValue22 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
                           boolean recoveredValue23 = ((com.spire.presentation.packages.spruja)(recoveredValue22)).spr_u252A__u2018_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                           if ((recoveredValue23 ? 1 : 0) == 0) {
                              continue looprecoveredValue12;
                           } else {
                              com.spire.presentation.packages.sprzcea recoveredValue24 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                              java.util.List recoveredValue25 = ((com.spire.presentation.packages.sprzcea)(recoveredValue24)).spr_u3028__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                              boolean recoveredValue26 = ((java.util.List)(recoveredValue25)).isEmpty();
                              if ((recoveredValue26 ? 1 : 0) == 0) {
                                 continue looprecoveredValue12;
                              } else {
                                 com.spire.presentation.packages.sprzcea recoveredValue27 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                 java.util.List recoveredValue28 = ((com.spire.presentation.packages.sprzcea)(recoveredValue27)).spr_u2530__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                 boolean recoveredValue29 = ((java.util.List)(recoveredValue28)).isEmpty();
                                 if ((recoveredValue29 ? 1 : 0) == 0) {
                                    continue looprecoveredValue12;
                                 } else {
                                    com.spire.presentation.packages.sprzcea recoveredValue30 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                    boolean recoveredValue31 = ((com.spire.presentation.packages.sprzcea)(recoveredValue30)).spr_u2534__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                    continue looprecoveredValue12;
                                 }
                              }
                           }
                        } else {
                           java.lang.String recoveredValue32 = ((com.spire.presentation.packages.sprwkea)(recoveredValue18)).spr_u2020_;
                           java.lang.String recoveredValue33 = "PLTE";
                           boolean recoveredValue34 = ((java.lang.String)(recoveredValue32)).equals((java.lang.Object)(recoveredValue33));
                           if ((recoveredValue34 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.spruja recoveredValue35 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
                              boolean recoveredValue36 = ((com.spire.presentation.packages.spruja)(recoveredValue35)).spr_u252A__u2018_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                              if ((recoveredValue36 ? 1 : 0) == 0) {
                                 continue looprecoveredValue12;
                              } else {
                                 com.spire.presentation.packages.sprzcea recoveredValue37 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                 java.util.List recoveredValue38 = ((com.spire.presentation.packages.sprzcea)(recoveredValue37)).spr_u3028__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                 boolean recoveredValue39 = ((java.util.List)(recoveredValue38)).isEmpty();
                                 if ((recoveredValue39 ? 1 : 0) == 0) {
                                    continue looprecoveredValue12;
                                 } else {
                                    com.spire.presentation.packages.sprzcea recoveredValue40 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                    java.util.List recoveredValue41 = ((com.spire.presentation.packages.sprzcea)(recoveredValue40)).spr_u2530__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                    boolean recoveredValue42 = ((java.util.List)(recoveredValue41)).isEmpty();
                                    if ((recoveredValue42 ? 1 : 0) == 0) {
                                       continue looprecoveredValue12;
                                    } else {
                                       com.spire.presentation.packages.sprzcea recoveredValue43 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                       boolean recoveredValue44 = ((com.spire.presentation.packages.sprzcea)(recoveredValue43)).spr_u2534__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                       continue looprecoveredValue12;
                                    }
                                 }
                              }
                           } else {
                              java.util.Iterator recoveredValue45 = (java.util.Iterator)(recoveredValue11);
                              recoveredValue13 = recoveredValue45;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        if (recoveredValue7 != 0) {
                           boolean recoveredValue46 = ((com.spire.presentation.packages.sprwkea)(recoveredValue18)).spr_u2026_;
                           if ((recoveredValue46 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.spruja recoveredValue47 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
                              boolean recoveredValue48 = ((com.spire.presentation.packages.spruja)(recoveredValue47)).spr_u252A__u2018_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                              if ((recoveredValue48 ? 1 : 0) == 0) {
                                 continue looprecoveredValue12;
                              } else {
                                 com.spire.presentation.packages.sprzcea recoveredValue49 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                 java.util.List recoveredValue50 = ((com.spire.presentation.packages.sprzcea)(recoveredValue49)).spr_u3028__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                 boolean recoveredValue51 = ((java.util.List)(recoveredValue50)).isEmpty();
                                 if ((recoveredValue51 ? 1 : 0) == 0) {
                                    continue looprecoveredValue12;
                                 } else {
                                    com.spire.presentation.packages.sprzcea recoveredValue52 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                    java.util.List recoveredValue53 = ((com.spire.presentation.packages.sprzcea)(recoveredValue52)).spr_u2530__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                    boolean recoveredValue54 = ((java.util.List)(recoveredValue53)).isEmpty();
                                    if ((recoveredValue54 ? 1 : 0) == 0) {
                                       continue looprecoveredValue12;
                                    } else {
                                       com.spire.presentation.packages.sprzcea recoveredValue55 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                       boolean recoveredValue56 = ((com.spire.presentation.packages.sprzcea)(recoveredValue55)).spr_u2534__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                       continue looprecoveredValue12;
                                    }
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprwkea)(recoveredValue18)).spr_u2020_;
                              java.lang.String recoveredValue58 = "PLTE";
                              boolean recoveredValue59 = ((java.lang.String)(recoveredValue57)).equals((java.lang.Object)(recoveredValue58));
                              if ((recoveredValue59 ? 1 : 0) != 0) {
                                 com.spire.presentation.packages.spruja recoveredValue60 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
                                 boolean recoveredValue61 = ((com.spire.presentation.packages.spruja)(recoveredValue60)).spr_u252A__u2018_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                 if ((recoveredValue61 ? 1 : 0) == 0) {
                                    continue looprecoveredValue12;
                                 } else {
                                    com.spire.presentation.packages.sprzcea recoveredValue62 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                    java.util.List recoveredValue63 = ((com.spire.presentation.packages.sprzcea)(recoveredValue62)).spr_u3028__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                    boolean recoveredValue64 = ((java.util.List)(recoveredValue63)).isEmpty();
                                    if ((recoveredValue64 ? 1 : 0) == 0) {
                                       continue looprecoveredValue12;
                                    } else {
                                       com.spire.presentation.packages.sprzcea recoveredValue65 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                       java.util.List recoveredValue66 = ((com.spire.presentation.packages.sprzcea)(recoveredValue65)).spr_u2530__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                       boolean recoveredValue67 = ((java.util.List)(recoveredValue66)).isEmpty();
                                       if ((recoveredValue67 ? 1 : 0) == 0) {
                                          continue looprecoveredValue12;
                                       } else {
                                          com.spire.presentation.packages.sprzcea recoveredValue68 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                          boolean recoveredValue69 = ((com.spire.presentation.packages.sprzcea)(recoveredValue68)).spr_u2534__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                          continue looprecoveredValue12;
                                       }
                                    }
                                 }
                              } else {
                                 java.util.Iterator recoveredValue70 = (java.util.Iterator)(recoveredValue11);
                                 recoveredValue13 = recoveredValue70;
                                 continue looprecoveredValue14;
                              }
                           }
                        } else {
                           java.util.Iterator recoveredValue71 = (java.util.Iterator)(recoveredValue11);
                           recoveredValue13 = recoveredValue71;
                           continue looprecoveredValue14;
                        }
                     }
                  } else {
                     if (recoveredValue7 == 0) {
                        if (recoveredValue20 < 4) {
                           boolean recoveredValue72 = ((com.spire.presentation.packages.sprwkea)(recoveredValue18)).spr_u2026_;
                           if ((recoveredValue72 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.spruja recoveredValue73 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
                              boolean recoveredValue74 = ((com.spire.presentation.packages.spruja)(recoveredValue73)).spr_u252A__u2018_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                              if ((recoveredValue74 ? 1 : 0) == 0) {
                                 continue looprecoveredValue12;
                              } else {
                                 com.spire.presentation.packages.sprzcea recoveredValue75 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                 java.util.List recoveredValue76 = ((com.spire.presentation.packages.sprzcea)(recoveredValue75)).spr_u3028__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                 boolean recoveredValue77 = ((java.util.List)(recoveredValue76)).isEmpty();
                                 if ((recoveredValue77 ? 1 : 0) == 0) {
                                    continue looprecoveredValue12;
                                 } else {
                                    com.spire.presentation.packages.sprzcea recoveredValue78 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                    java.util.List recoveredValue79 = ((com.spire.presentation.packages.sprzcea)(recoveredValue78)).spr_u2530__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                    boolean recoveredValue80 = ((java.util.List)(recoveredValue79)).isEmpty();
                                    if ((recoveredValue80 ? 1 : 0) == 0) {
                                       continue looprecoveredValue12;
                                    } else {
                                       com.spire.presentation.packages.sprzcea recoveredValue81 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                       boolean recoveredValue82 = ((com.spire.presentation.packages.sprzcea)(recoveredValue81)).spr_u2534__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                       continue looprecoveredValue12;
                                    }
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprwkea)(recoveredValue18)).spr_u2020_;
                              java.lang.String recoveredValue84 = "PLTE";
                              boolean recoveredValue85 = ((java.lang.String)(recoveredValue83)).equals((java.lang.Object)(recoveredValue84));
                              if ((recoveredValue85 ? 1 : 0) != 0) {
                                 com.spire.presentation.packages.spruja recoveredValue86 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
                                 boolean recoveredValue87 = ((com.spire.presentation.packages.spruja)(recoveredValue86)).spr_u252A__u2018_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                 if ((recoveredValue87 ? 1 : 0) == 0) {
                                    continue looprecoveredValue12;
                                 } else {
                                    com.spire.presentation.packages.sprzcea recoveredValue88 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                    java.util.List recoveredValue89 = ((com.spire.presentation.packages.sprzcea)(recoveredValue88)).spr_u3028__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                    boolean recoveredValue90 = ((java.util.List)(recoveredValue89)).isEmpty();
                                    if ((recoveredValue90 ? 1 : 0) == 0) {
                                       continue looprecoveredValue12;
                                    } else {
                                       com.spire.presentation.packages.sprzcea recoveredValue91 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                       java.util.List recoveredValue92 = ((com.spire.presentation.packages.sprzcea)(recoveredValue91)).spr_u2530__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                       boolean recoveredValue93 = ((java.util.List)(recoveredValue92)).isEmpty();
                                       if ((recoveredValue93 ? 1 : 0) == 0) {
                                          continue looprecoveredValue12;
                                       } else {
                                          com.spire.presentation.packages.sprzcea recoveredValue94 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                          boolean recoveredValue95 = ((com.spire.presentation.packages.sprzcea)(recoveredValue94)).spr_u2534__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                          continue looprecoveredValue12;
                                       }
                                    }
                                 }
                              } else {
                                 java.util.Iterator recoveredValue96 = (java.util.Iterator)(recoveredValue11);
                                 recoveredValue13 = recoveredValue96;
                                 continue looprecoveredValue14;
                              }
                           }
                        } else {
                           if (recoveredValue7 != 0) {
                              boolean recoveredValue97 = ((com.spire.presentation.packages.sprwkea)(recoveredValue18)).spr_u2026_;
                              if ((recoveredValue97 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.spruja recoveredValue98 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
                                 boolean recoveredValue99 = ((com.spire.presentation.packages.spruja)(recoveredValue98)).spr_u252A__u2018_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                 if ((recoveredValue99 ? 1 : 0) == 0) {
                                    continue looprecoveredValue12;
                                 } else {
                                    com.spire.presentation.packages.sprzcea recoveredValue100 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                    java.util.List recoveredValue101 = ((com.spire.presentation.packages.sprzcea)(recoveredValue100)).spr_u3028__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                    boolean recoveredValue102 = ((java.util.List)(recoveredValue101)).isEmpty();
                                    if ((recoveredValue102 ? 1 : 0) == 0) {
                                       continue looprecoveredValue12;
                                    } else {
                                       com.spire.presentation.packages.sprzcea recoveredValue103 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                       java.util.List recoveredValue104 = ((com.spire.presentation.packages.sprzcea)(recoveredValue103)).spr_u2530__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                       boolean recoveredValue105 = ((java.util.List)(recoveredValue104)).isEmpty();
                                       if ((recoveredValue105 ? 1 : 0) == 0) {
                                          continue looprecoveredValue12;
                                       } else {
                                          com.spire.presentation.packages.sprzcea recoveredValue106 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                          boolean recoveredValue107 = ((com.spire.presentation.packages.sprzcea)(recoveredValue106)).spr_u2534__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                          continue looprecoveredValue12;
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.String recoveredValue108 = ((com.spire.presentation.packages.sprwkea)(recoveredValue18)).spr_u2020_;
                                 java.lang.String recoveredValue109 = "PLTE";
                                 boolean recoveredValue110 = ((java.lang.String)(recoveredValue108)).equals((java.lang.Object)(recoveredValue109));
                                 if ((recoveredValue110 ? 1 : 0) != 0) {
                                    com.spire.presentation.packages.spruja recoveredValue111 = ((com.spire.presentation.packages.sprbeea)(this)).spr_u2022_;
                                    boolean recoveredValue112 = ((com.spire.presentation.packages.spruja)(recoveredValue111)).spr_u252A__u2018_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                    if ((recoveredValue112 ? 1 : 0) == 0) {
                                       continue looprecoveredValue12;
                                    } else {
                                       com.spire.presentation.packages.sprzcea recoveredValue113 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                       java.util.List recoveredValue114 = ((com.spire.presentation.packages.sprzcea)(recoveredValue113)).spr_u3028__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                       boolean recoveredValue115 = ((java.util.List)(recoveredValue114)).isEmpty();
                                       if ((recoveredValue115 ? 1 : 0) == 0) {
                                          continue looprecoveredValue12;
                                       } else {
                                          com.spire.presentation.packages.sprzcea recoveredValue116 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                          java.util.List recoveredValue117 = ((com.spire.presentation.packages.sprzcea)(recoveredValue116)).spr_u2530__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                          boolean recoveredValue118 = ((java.util.List)(recoveredValue117)).isEmpty();
                                          if ((recoveredValue118 ? 1 : 0) == 0) {
                                             continue looprecoveredValue12;
                                          } else {
                                             com.spire.presentation.packages.sprzcea recoveredValue119 = ((com.spire.presentation.packages.sprbeea)(this)).spr_uFEFF__u2014_;
                                             boolean recoveredValue120 = ((com.spire.presentation.packages.sprzcea)(recoveredValue119)).spr_u2534__u2013__uFEFF__u2014_((com.spire.presentation.packages.sprwkea)(recoveredValue18));
                                             continue looprecoveredValue12;
                                          }
                                       }
                                    }
                                 } else {
                                    java.util.Iterator recoveredValue121 = (java.util.Iterator)(recoveredValue11);
                                    recoveredValue13 = recoveredValue121;
                                    continue looprecoveredValue14;
                                 }
                              }
                           } else {
                              java.util.Iterator recoveredValue122 = (java.util.Iterator)(recoveredValue11);
                              recoveredValue13 = recoveredValue122;
                              continue looprecoveredValue14;
                           }
                        }
                     } else {
                        java.util.Iterator recoveredValue123 = (java.util.Iterator)(recoveredValue11);
                        recoveredValue13 = recoveredValue123;
                        continue looprecoveredValue14;
                     }
                  }
               }
            }
         }
      }
   }
}
