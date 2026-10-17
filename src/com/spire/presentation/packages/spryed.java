package com.spire.presentation.packages;

import java.util.Vector;

public class spryed implements sprpj {
   private byte[] spr_uFE3C_;
   private byte[] spr_u2023_;
   private sprff spr_u2013_;
   private int spr_uFEFF__u2014_;
   private Vector spr_u00AC_;
   private byte[] spr_uFE3B_ ;
   private long spr_u203B_;
   private byte[] spr_u00A7_;
   private long spr_u2046_;
   private byte[] spr_u2122_;
   private int spr_u2021_;
   private byte[] spr_u2022_;
   private byte[] spr_u00AE_;
   private int spr_u00A9_;
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private static final int spr_u201C_ = 16;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private boolean spr_u201D_;
   private sprff spr_u2031_;

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u2122_[this.spr_uFEFF__u2014_] = (byte)i;
      if (++this.spr_uFEFF__u2014_ == this.spr_u2122_.length) {
         this.spr_u2556__uFE3C_/* $VF was: spr╖︼ */();
      }
   }

   public void spr_u2556__uFE3C_/* $VF was: spr╖︼ */() {
      this.spr_u2515__uFE3C_/* $VF was: spr┕︼ */(this.spr_u257A__uFE3B_/* $VF was: spr╺︻ */(spr_u25A8__uFE3C_/* $VF was: spr▨︼ */(++this.spr_u2046_)));
      this.spr_uFEFF__u2014_ = 0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2013_.spr_u2589_/* $VF was: spr▉ */()).append(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0005T\b")).toString();
   }

   public static int spr_u25A4__uFE3B_/* $VF was: spr▤︻ */(byte[] abyte, byte[] abyte1) {
      int i = 16;
      int j = 0;

      while (--i >= 0) {
         int k = abyte[i] & 255;
         abyte1[i] = (byte)(k << 1 | j);
         j = k >>> 7 & 1;
      }

      return j;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      boolean flag = this.spr_u201D_;
      this.spr_u201D_ = (boolean)i;
      this.spr_u2020_ = null;
      sprnld sprnld;
      byte[] abyte;
      spryed spryed;
      if (sprt instanceof sprxfd) {
         sprxfd sprxfd;
         abyte = (sprxfd = (sprxfd)sprt).spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u2019_ = sprxfd.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         int j;
         if ((j = sprxfd.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()) < 64 || j > 128 || j % 8 != 0) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002D=K'C/\n=K'_.\n-E9\n\u0006k\b\n8C1Oq\n")).append(j).toString()
            );
         }

         spryed = this;
         this.spr_u00A9_ = j / 8;
         sprnld = sprxfd.spr_u2447_/* $VF was: spr⑇ */();
      } else {
         if (!(sprt instanceof sprnjd)) {
            throw new IllegalArgumentException(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("~$a+{#sjg+e+z/c/e97:v9d/sjc%7\u0005T\b"));
         }

         sprnjd sprnjdx;
         sprnjd sprnjdx__local94_17 = sprnjdx = (sprnjd)sprt;
         abyte = sprnjdx__local94_17.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u2019_ = null;
         this.spr_u00A9_ = 16;
         sprnld = (sprnld)sprnjdx__local94_17.spr_u25D1_/* $VF was: spr◑ */();
         spryed = this;
      }

      byte[] abyte3 = new byte[16];
      boolean flag3 = true;
      spryed.spr_u2122_ = abyte3;
      abyte3 = new byte[i ? 16 : 16 + this.spr_u00A9_];
      flag3 = true;
      this.spr_u2022_ = abyte3;
      if (abyte == null) {
         byte[] abyte1 = new byte[0];
         boolean flag2 = true;
         abyte = abyte1;
      }

      if (abyte.length > 15) {
         throw new IllegalArgumentException(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002|kG>Y?\n)OkD$\n&E9Ok^#K%\nz\u001fkH2^.Y"));
      }

      if (sprnld != null) {
         spryed = this;
         this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprnld);
         this.spr_u2013_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprnld);
         this.spr_uFE3B_ = null;
      } else {
         if (flag != i) {
            throw new IllegalArgumentException(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */(")v$y%cjt\"v$p/7/y)e3g>~$pjd>v>rj`#c\"x?cjg8x<~.~$pj|/nd"));
         }

         spryed = this;
      }

      abyte3 = new byte[16];
      flag3 = true;
      spryed.spr_u203C_ = abyte3;
      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u203C_, 0, this.spr_u203C_, 0);
      this.spr_u2023_ = spr_u2543__uFE3C_/* $VF was: spr╃︼ */(this.spr_u203C_);
      this.spr_u00AC_ = new Vector();
      this.spr_u00AC_.addElement(spr_u2543__uFE3C_/* $VF was: spr╃︼ */(this.spr_u2023_));
      int k1;
      int l1 = (k1 = this.spr_u2583__uFE3C_/* $VF was: spr▃︼ */(abyte)) % 8;
      int k = k1 / 8;
      if (l1 == 0) {
         spryed = this;
         System.arraycopy(this.spr_u2018_, k, this.spr_uFE3C_, 0, 16);
      } else {
         int l;
         for (int i2 = l = 0; i2 < 16; i2 = l) {
            byte b0 = this.spr_u2018_[k];
            k++;
            int i1 = b0 & 255;
            int j1 = this.spr_u2018_[k] & 255;
            int j2 = l;
            b0 = (byte)(i1 << l1 | j1 >>> 8 - l1);
            l++;
            this.spr_uFE3C_[j2] = b0;
         }

         spryed = this;
      }

      spryed.spr_uFEFF__u2014_ = 0;
      this.spr_u2021_ = 0;
      this.spr_u2046_ = 0L;
      this.spr_u203B_ = 0L;
      byte[] abyte5 = new byte[16];
      boolean flag5 = true;
      this.spr_u00A7_ = abyte5;
      byte[] abyte4 = new byte[16];
      boolean flag1 = true;
      this.spr_u00AE_ = abyte4;
      System.arraycopy(this.spr_uFE3C_, 0, this.spr_u00B6_, 0, 16);
      byte[] abyte2 = new byte[16];
      boolean flag4 = true;
      this.spr_u2026_ = abyte2;
      if (this.spr_u2019_ != null) {
         this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u2019_, 0, this.spr_u2019_.length);
      }
   }

   public static byte[] spr_u2543__uFE3C_/* $VF was: spr╃︼ */(byte[] abyte) {
      byte[] abyte2 = new byte[16];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int i = spr_u25A4__uFE3B_/* $VF was: spr▤︻ */(abyte, abyte1);
      abyte1[15] = (byte)(abyte1[15] ^ 135 >>> (1 - i << 3));
      return abyte1;
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }

   public void spr_u2515__uFE3C_/* $VF was: spr┕︼ */(byte[] abyte) {
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u00A7_, abyte);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2122_, this.spr_u00A7_);
      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2122_, 0, this.spr_u2122_, 0);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u00AE_, this.spr_u2122_);
   }

      public spryed(com.spire.presentation.packages.sprff arg0, com.spire.presentation.packages.sprff arg1) {
      super();
      this.spr_uFE3B_ = null;
      byte[] recoveredValue0 = new byte[24];
      this.spr_u2018_ = recoveredValue0;
      byte[] recoveredValue1 = new byte[16];
      this.spr_uFE3C_ = recoveredValue1;
      byte[] recoveredValue2 = new byte[16];
      this.spr_u00B6_ = recoveredValue2;
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqcs.spr_u2156__u201C_((java.lang.String)(("\r#K8B\bC;B.Xl\n(K%D$^kH.\n%_'F"))))));
         throw recoveredValue6;
      }
      int recoveredValue7 = ((com.spire.presentation.packages.sprff)(arg0)).spr_u257C_();
      if (!(recoveredValue7 == 16)) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprceea.spr_u2156__u201C_((java.lang.String)(("m\u007f+d\"T#g\"r80jz?d>7\"v<rjvju&x)|jd#m/7%qj&|"))))));
         throw recoveredValue11;
      }
      if (!(arg1 != null)) {
         java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqcs.spr_u2156__u201C_((java.lang.String)(("\r&K\"D\bC;B.Xl\n(K%D$^kH.\n%_'F"))))));
         throw recoveredValue15;
      }
      int recoveredValue16 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u257C_();
      if (!(recoveredValue16 == 16)) {
         java.lang.IllegalArgumentException recoveredValue20 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprceea.spr_u2156__u201C_((java.lang.String)(("mz+~$T#g\"r80jz?d>7\"v<rjvju&x)|jd#m/7%qj&|"))))));
         throw recoveredValue20;
      }
      java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprff)(arg0)).spr_u2589_();
      java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprff)(arg1)).spr_u2589_();
      boolean recoveredValue23 = ((java.lang.String)(recoveredValue21)).equals((java.lang.Object)(recoveredValue22));
      if (!((recoveredValue23 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqcs.spr_u2156__u201C_((java.lang.String)(("lB*Y#i\"Z#O9\rkK%Nk\r&K\"D\bC;B.Xl\n&_8^kH.\n?B.\n8K&OkK'M$X\"^#G"))))));
         throw recoveredValue27;
      }
      this.spr_u2031_ = arg0;
      this.spr_u2013_ = arg1;
      return;
   }


   @Override
   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2013_;
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = ++k) {
         this.spr_u2122_[this.spr_uFEFF__u2014_] = abyte[i + k];
         if (++this.spr_uFEFF__u2014_ == this.spr_u2122_.length) {
            this.spr_u2556__uFE3C_/* $VF was: spr╖︼ */();
         }
      }
   }

   public void spr_u3004__uFE3B_/* $VF was: spr〄︻ */(byte[] abyte, int i) {
      if (abyte.length < i + 16) {
         throw new spreid(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005b>g?cju?q,r87>x%79\u007f%e>"));
      }

      if (this.spr_u201D_) {
         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_u2022_);
         this.spr_u2021_ = 0;
      }

      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u00B6_, this.spr_u257A__uFE3B_/* $VF was: spr╺︻ */(spr_u25A8__uFE3C_/* $VF was: spr▨︼ */(++this.spr_u203B_)));
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2022_, this.spr_u00B6_);
      this.spr_u2013_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2022_, 0, this.spr_u2022_, 0);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2022_, this.spr_u00B6_);
      System.arraycopy(this.spr_u2022_, 0, abyte, i, 16);
      if (!this.spr_u201D_) {
         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_u2022_);
         System.arraycopy(this.spr_u2022_, 16, this.spr_u2022_, 0, this.spr_u00A9_);
         this.spr_u2021_ = this.spr_u00A9_;
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprpjd {
      byte[] abyte1 = null;
      if (!this.spr_u201D_) {
         if (this.spr_u2021_ < this.spr_u00A9_) {
            throw new sprpjd(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("/K?Kk^$EkY#E9^"));
         }

         this.spr_u2021_ = this.spr_u2021_ - this.spr_u00A9_;
         byte[] abyte4 = new byte[this.spr_u00A9_];
         boolean flag1 = true;
         abyte1 = abyte4;
         System.arraycopy(this.spr_u2022_, this.spr_u2021_, abyte1, 0, this.spr_u00A9_);
      }

      if (this.spr_uFEFF__u2014_ > 0) {
         spr_u2154__uFE3C_/* $VF was: spr⅔︼ */(this.spr_u2122_, this.spr_uFEFF__u2014_);
         this.spr_u2515__uFE3C_/* $VF was: spr┕︼ */(this.spr_u203C_);
      }

      if (this.spr_u2021_ > 0) {
         if (this.spr_u201D_) {
            spr_u2154__uFE3C_/* $VF was: spr⅔︼ */(this.spr_u2022_, this.spr_u2021_);
            spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_u2022_);
         }

         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u00B6_, this.spr_u203C_);
         byte[] abyte3 = new byte[16];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00B6_, 0, abyte2, 0);
         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2022_, abyte2);
         if (abyte.length < i + this.spr_u2021_) {
            throw new spreid(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005b>g?cju?q,r87>x%79\u007f%e>"));
         }

         System.arraycopy(this.spr_u2022_, 0, abyte, i, this.spr_u2021_);
         if (!this.spr_u201D_) {
            spr_u2154__uFE3C_/* $VF was: spr⅔︼ */(this.spr_u2022_, this.spr_u2021_);
            spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_u2022_);
         }
      }

      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_u00B6_);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_u2023_);
      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u2026_, 0);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_u00AE_);
      byte[] abyte5 = new byte[this.spr_u00A9_];
      boolean flag2 = true;
      this.spr_u2020_ = abyte5;
      System.arraycopy(this.spr_u2026_, 0, this.spr_u2020_, 0, this.spr_u00A9_);
      int j = this.spr_u2021_;
      spryed spryed;
      if (this.spr_u201D_) {
         if (abyte.length < i + j + this.spr_u00A9_) {
            throw new spreid(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("e>^;_?\n)_-L.Xk^$EkY#E9^"));
         }

         spryed = this;
         System.arraycopy(this.spr_u2020_, 0, abyte, i + j, this.spr_u00A9_);
         j += this.spr_u00A9_;
      } else {
         if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2020_, abyte1)) {
            throw new sprpjd(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("'v)7)\u007f/t!7#yjX\tUjq+~&r."));
         }

         spryed = this;
      }

      spryed.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(false);
      return j;
   }

   public int spr_u2583__uFE3C_/* $VF was: spr▃︼ */(byte[] abyte) {
      byte[] abyte3 = new byte[16];
      byte b0 = 1;
      byte[] abyte1 = abyte3;
      System.arraycopy(abyte, 0, abyte1, abyte1.length - abyte.length, abyte.length);
      abyte1[0] = (byte)(this.spr_u00A9_ << 4);
      abyte1[15 - abyte.length] = (byte)(abyte1[15 - abyte.length] | 1);
      int i = abyte1[15] & 63;
      abyte1[15] = (byte)(abyte1[15] & 192);
      if (this.spr_uFE3B_ == null || !sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, this.spr_uFE3B_)) {
         abyte3 = new byte[16];
         b0 = 1;
         byte[] abyte2 = abyte3;
         this.spr_uFE3B_ = abyte1;
         this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_uFE3B_, 0, abyte2, 0);
         System.arraycopy(abyte2, 0, this.spr_u2018_, 0, 16);
         int j = 0;

         for (int k = j; k < 8; k = j) {
            int l = 16 + j;
            b0 = (byte)(abyte2[j] ^ abyte2[j + 1]);
            j++;
            this.spr_u2018_[l] = b0;
         }
      }

      return i;
   }

   public static void spr_u2154__uFE3C_/* $VF was: spr⅔︼ */(byte[] abyte, int i) {
      abyte[i] = -128;

      while (++i < 16) {
         abyte[i] = 0;
      }
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u2021_;
      if (this.spr_u201D_) {
         return j + this.spr_u00A9_;
      } else {
         return j < this.spr_u00A9_ ? 0 : j - this.spr_u00A9_;
      }
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd {
      this.spr_u2022_[this.spr_u2021_] = (byte)i;
      if (++this.spr_u2021_ == this.spr_u2022_.length) {
         this.spr_u3004__uFE3B_/* $VF was: spr〄︻ */(abyte, j);
         return 16;
      } else {
         return 0;
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = i + this.spr_u2021_;
      if (!this.spr_u201D_) {
         if (j < this.spr_u00A9_) {
            return 0;
         }

         j -= this.spr_u00A9_;
      }

      return j - j % 16;
   }

   public void spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(boolean i) {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2013_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2122_);
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2022_);
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2021_ = 0;
      this.spr_u2046_ = 0L;
      this.spr_u203B_ = 0L;
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u00A7_);
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u00AE_);
      System.arraycopy(this.spr_uFE3C_, 0, this.spr_u00B6_, 0, 16);
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2026_);
      if (i) {
         this.spr_u2020_ = null;
      }

      if (this.spr_u2019_ != null) {
         this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u2019_, 0, this.spr_u2019_.length);
      }
   }

   public byte[] spr_u257A__uFE3B_/* $VF was: spr╺︻ */(int i) {
      for (int j = i; j >= this.spr_u00AC_.size(); j = i) {
         this.spr_u00AC_.addElement(spr_u2543__uFE3C_/* $VF was: spr╃︼ */((byte[])this.spr_u00AC_.lastElement()));
      }

      return (byte[])this.spr_u00AC_.elementAt(i);
   }

   public static int spr_u25A8__uFE3C_/* $VF was: spr▨︼ */(long i) {
      if (i == 0L) {
         return 64;
      }

      int j = 0;

      for (long k = i; (k & 1L) == 0L; i = k) {
         k = i >>> 1;
         j++;
      }

      return j;
   }

   public static void spr_u25D1__u2046_/* $VF was: spr◑⁆ */(byte[] abyte, byte[] abyte1) {
      int i;
      for (int j = i = 15; j >= 0; j = i) {
         int k = i;
         byte b0 = (byte)(abyte[i] ^ abyte1[i]);
         i--;
         abyte[k] = b0;
      }
   }

   public void spr_u2579__uFE3C_/* $VF was: spr╹︼ */(byte[] abyte) {
      if (abyte != null) {
         sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte, (byte)0);
      }
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd {
      if (abyte.length < i + j) {
         throw new sprjkd(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002D;_?\n)_-L.Xk^$EkY#E9^"));
      }

      byte b0 = 0;

      int l;
      for (int i1 = l = 0; i1 < j; i1 = ++l) {
         this.spr_u2022_[this.spr_u2021_] = abyte[i + l];
         if (++this.spr_u2021_ == this.spr_u2022_.length) {
            byte b1 = b0;
            b0 += 16;
            this.spr_u3004__uFE3B_/* $VF was: spr〄︻ */(abyte1, k + b1);
         }
      }

      return b0;
   }
}
