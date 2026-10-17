package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

@sprrsa
public class sprpdja extends spreen {
   private boolean spr_u00A9_;
   private boolean spr_u2019_;
   private int spr_u00B6_;
   private boolean spr_u201C_;
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      if (this.spr_u201C_) {
         throw new sprofia(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Y\u0019S\u0006E'H\u0006Y\u0015Q"));
      }

      if (!this.spr_u2031_) {
         throw new sprmmia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0004X\u000bY\u0011\u0016\u0012D\fB\u0000\u0016\u0011YEB\r_\u0016\u0016\u0016B\u0017S\u0004[K"));
      }

      if (this.spr_u201D_ >= this.spr_u203C_) {
         this.spr_uFEFF__u2014__u232B__uFEFF__u2014_/* $VF was: spr﻿—⌫﻿— */(this.spr_u201D_ + 1);
         this.spr_u203C_ = this.spr_u201D_ + 1;
      }

      this.spr_u2020_[this.spr_u201D_++] = (byte)i;
   }

   public sprpdja(byte[] abyte, int i, int j, boolean k, boolean l) {
      this.spr_u3028__u2326__uFEFF__u2014_/* $VF was: spr〨⌦﻿— */(abyte, i, j, (boolean)k, (boolean)l);
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return !this.spr_u201C_ && this.spr_u2031_;
   }

   public sprpdja(byte[] abyte, int i, int j) {
      this.spr_u3028__u2326__uFEFF__u2014_/* $VF was: spr〨⌦﻿— */(abyte, i, j, true, false);
   }

   @Override
   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      if (this.spr_u201C_) {
         throw new sprofia(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Y\u0019S\u0006E'H\u0006Y\u0015Q"));
      } else {
         return this.spr_u201D_ >= this.spr_u203C_ ? -1 : this.spr_u2020_[this.spr_u201D_++] & 0xFF;
      }
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      if (this.spr_u201C_) {
         throw new sprofia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0000[\nD\u001ce\u0011D\u0000W\b"));
      } else {
         return this.spr_u2026_ - this.spr_u2018_;
      }
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      if (this.spr_u201C_) {
         throw new sprofia(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Y\u0019S\u0006E'H\u0006Y\u0015Q"));
      }

      if (i < 0L) {
         throw new sprawja("value", sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5Y\u0016_\u0011_\nXEU\u0004X\u000bY\u0011\u0016\u0007SEX\u0000Q\u0004B\f@\u0000"));
      }

      if (i > 2147483647L) {
         throw new sprawja(
            "value",
            sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "l\u001bO\u001dH\u001dS\u001a\u001c\u0019I\u0007HT^\u0011\u001c\u001aS\u001a\u0011\u001aY\u0013]\u0000U\u0002YT]\u001aXTP\u0011O\u0007\u001c\u0000T\u0015RT\u000e*\u000fE\u001cY\u001cE\u001cY\u001c\u001bN\u001d[\u001dR"
            )
         );
      }

      this.spr_u201D_ = this.spr_u2018_ + (int)i;
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (!this.spr_u2031_) {
         throw new sprmmia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0004X\u000bY\u0011\u0016\u0012D\fB\u0000\u0016\u0011YEB\r_\u0016\u0016\u0016B\u0017S\u0004[K"));
      }

      if (abyte == null) {
         throw new sprkyja(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016I\u0012Z\u0011N"));
      }

      if (i >= 0 && j >= 0) {
         if (abyte.length - i < j) {
            throw new sprquha(
               sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0003P\u0016S\u0011\u001d\u0006Y\u0010X\u0011"),
               sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "h\u001cYTO\u001dF\u0011\u001c\u001bZTH\u001cYT^\u0001Z\u0012Y\u0006\u001c\u001dOTP\u0011O\u0007\u001c\u0000T\u0015RTS\u0012Z\u0007Y\u0000\u001c_\u001c\u0017S\u0001R\u0000\u0012"
               )
            );
         }

         if (this.spr_u201C_) {
            throw new sprofia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0000[\nD\u001ce\u0011D\u0000W\b"));
         }

         if (this.spr_u201D_ > this.spr_u203C_ - j) {
            this.spr_uFEFF__u2014__u232B__uFEFF__u2014_/* $VF was: spr﻿—⌫﻿— */(this.spr_u201D_ + j);
         }

         System.arraycopy(abyte, i, this.spr_u2020_, this.spr_u201D_, j);
         this.spr_u201D_ += j;
         if (this.spr_u201D_ >= this.spr_u203C_) {
            this.spr_u203C_ = this.spr_u201D_;
         }
      } else {
         throw new sprawja();
      }
   }

   public short spr_u2592__u00AE_/* $VF was: spr▒® */() throws IOException {
      int i = this.spr_u2501__u00A9_/* $VF was: spr━© */();
      int j = this.spr_u2501__u00A9_/* $VF was: spr━© */();
      if ((i | j) < 0) {
         throw new EOFException();
      } else {
         return (short)((i << 8) + j);
      }
   }

   public sprpdja(byte[] abyte, int i, int j, boolean k) {
      this.spr_u3028__u2326__uFEFF__u2014_/* $VF was: spr〨⌦﻿— */(abyte, i, j, (boolean)k, false);
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      if (!this.spr_u2019_ && i > this.spr_u2026_) {
         throw new sprmmia(
            sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1D\u0004]\u001aX\u001dR\u0013\u001c\u0000T\u001dOTq\u0011Q\u001bN\ro\u0000N\u0011]\u0019\u001c\u001dOTR\u001bHTO\u0001L\u0004S\u0006H\u0011X"
            )
         );
      }

      if (this.spr_u201C_) {
         throw new sprofia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0000[\nD\u001ce\u0011D\u0000W\b"));
      }

      if (!this.spr_u2031_) {
         throw new sprmmia(
            sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u007f\u0015R\u001aS\u0000\u001c\u0003N\u001dH\u0011\u001c\u0000STH\u001cU\u0007\u001c9Y\u0019S\u0006E'H\u0006Y\u0015Q"
            )
         );
      }

      if (i >= 0L && i + this.spr_u2018_ <= 2147483647L) {
         int j;
         sprpdja sprpdja;
         if ((j = (int)i + this.spr_u2018_) > this.spr_u203C_) {
            sprpdja = this;
            this.spr_uFEFF__u2014__u232B__uFEFF__u2014_/* $VF was: spr﻿—⌫﻿— */(j);
         } else {
            if (j < this.spr_u203C_) {
               this.spr_u00B6_ = this.spr_u00B6_ + (this.spr_u203C_ - j);
            }

            sprpdja = this;
         }

         sprpdja.spr_u203C_ = j;
         if (this.spr_u201D_ > this.spr_u203C_) {
            this.spr_u201D_ = this.spr_u203C_;
         }
      } else {
         throw new sprawja();
      }
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0010P\u0003S\u0017"));
      }

      if (i >= 0 && j >= 0) {
         if (abyte.length - i < j) {
            throw new sprquha(
               sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0003P\u0016S\u0011\u001d\u0006Y\u0010X\u0011"),
               sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "h\u001cYTO\u001dF\u0011\u001c\u001bZTH\u001cYT^\u0001Z\u0012Y\u0006\u001c\u001dOTP\u0011O\u0007\u001c\u0000T\u0015RTS\u0012Z\u0007Y\u0000\u001c_\u001c\u0017S\u0001R\u0000\u0012"
               )
            );
         }

         if (this.spr_u201C_) {
            throw new sprofia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0000[\nD\u001ce\u0011D\u0000W\b"));
         }

         if (this.spr_u201D_ < this.spr_u203C_ && j != 0) {
            if (this.spr_u201D_ > this.spr_u203C_ - j) {
               j = this.spr_u203C_ - this.spr_u201D_;
            }

            System.arraycopy(this.spr_u2020_, this.spr_u201D_, abyte, i, j);
            this.spr_u201D_ += j;
            return j;
         } else {
            return 0;
         }
      } else {
         throw new sprawja(
            sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0012Z\u0007Y\u0000\u001c\u001bNT_\u001bI\u001aHTP\u0011O\u0007\u001c\u0000T\u0015RTF\u0011N\u001b\u0012")
         );
      }
   }

   public void spr_u215B__u3181_/* $VF was: spr⅛ㆁ */(spreen spreen) {
      if (this.spr_u201C_) {
         throw new sprofia(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Y\u0019S\u0006E'H\u0006Y\u0015Q"));
      }

      if (spreen == null) {
         throw new sprkyja("stream");
      }

      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2020_, this.spr_u2018_, this.spr_u203C_ - this.spr_u2018_);
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return !this.spr_u201C_;
   }

   public long spr_u2505__u232B__uFEFF__u2014_/* $VF was: spr┅⌫﻿— */(boolean i) {
      if (i) {
         this.spr_u21A0__u2326__uFEFF__u2014_/* $VF was: spr↠⌦﻿— */();
      }

      return this.spr_u203C_ - this.spr_u2018_;
   }

   public sprpdja(byte[] abyte, boolean i) {
      if (abyte == null) {
         throw new sprkyja(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0010P\u0003S\u0017"));
      }

      this.spr_u3028__u2326__uFEFF__u2014_/* $VF was: spr〨⌦﻿— */(abyte, 0, abyte.length, (boolean)i, false);
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (this.spr_u201C_) {
         throw new sprofia(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Y\u0019S\u0006E'H\u0006Y\u0015Q"));
      }

      if (!this.spr_u2019_) {
         throw new sprmmia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&W\u000bX\nBES\u001dF\u0004X\u0001\u0016\u0011^\fEE{\u0000[\nD\u001ce\u0011D\u0000W\b"));
      }

      if (i < 0 || i < this.spr_u203C_) {
         Object[] aobject = new Object[4];
         boolean flag1 = true;
         aobject[0] = sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ":Y\u0003\u001c\u0017]\u0004]\u0017U\u0000ET_\u0015R\u001aS\u0000\u001c\u0016YTR\u0011[\u0015H\u001dJ\u0011\u001c\u001bNTP\u0011O\u0007\u001c\u0000T\u0015RTH\u001cYT_\u0001N\u0006Y\u001aHT_\u0015L\u0015_\u001dH\r\u001c"
         );
         aobject[1] = i;
         aobject[2] = " ";
         aobject[3] = this.spr_u2026_;
         throw new sprawja("value", sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject));
      }

      if (this.spr_u2020_ == null || i != this.spr_u2020_.length) {
         byte[] abyte = null;
         if (i != 0) {
            byte[] abyte1 = new byte[i];
            boolean flag = true;
            abyte = abyte1;
            if (this.spr_u2020_ != null) {
               System.arraycopy(this.spr_u2020_, 0, abyte, 0, this.spr_u203C_);
            }
         }

         this.spr_u00B6_ = 0;
         this.spr_u2020_ = abyte;
         this.spr_u2026_ = i;
      }
   }

   public sprpdja(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0010P\u0003S\u0017"));
      }

      this.spr_u3028__u2326__uFEFF__u2014_/* $VF was: spr〨⌦﻿— */(abyte, 0, abyte.length, true, false);
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return !this.spr_u201C_;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      if (this.spr_u201C_) {
         throw new sprofia(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Y\u0019S\u0006E'H\u0006Y\u0015Q"));
      } else {
         return this.spr_u201D_ - this.spr_u2018_;
      }
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      this.spr_u201C_ = true;
      this.spr_u2019_ = false;
   }

   public void spr_u2020__u2326__uFEFF__u2014_/* $VF was: spr†⌦﻿— */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public sprpdja() {
      this(0);
   }

   public byte[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      int i;
      byte[] abyte1 = new byte[i = this.spr_u203C_ - this.spr_u2018_];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2020_ != null) {
         System.arraycopy(this.spr_u2020_, this.spr_u2018_, abyte, 0, i);
      }

      return abyte;
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      if (this.spr_u201C_) {
         throw new sprofia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0000[\nD\u001ce\u0011D\u0000W\b"));
      }

      if (i > 2147483647L) {
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0012Z\u0007Y\u0000\u001c\u001bI\u0000\u001c\u001bZTN\u0015R\u0013YZ\u001c");
         aobject[1] = i;
         throw new sprawja(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject));
      }

      int k1;
      switch (j) {
         case 0:

            if (i < 0L) {
               throw new sprwdda(
                  sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "$B\u0011S\bF\u0011S\u0001\u0016\u0011YEE\u0000S\u000e\u0016\u0007S\u0003Y\u0017SEE\u0011W\u0017BEY\u0003\u0016(S\bY\u0017O6B\u0017S\u0004[K"
                  )
               );
            }

            int i1;
            k1 = i1 = this.spr_u2018_;
            break;
         case 1:
            int l;
            k1 = l = this.spr_u201D_;
            break;
         case 2:
            int k;
            k1 = k = this.spr_u203C_;
            break;
         default:
            throw new sprquha(
               sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001b_"), sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u000b@\u0004Z\fREe\u0000S\u000ey\u0017_\u0002_\u000b")
            );
      }

      int j1;
      if ((j1 = k1 + (int)i) < this.spr_u2018_) {
         throw new sprwdda(
            sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "}\u0000H\u0011Q\u0004H\u0011XTH\u001b\u001c\u0007Y\u0011WT^\u0011Z\u001bN\u0011\u001c\u0007H\u0015N\u0000\u001c\u001bZTq\u0011Q\u001bN\ro\u0000N\u0011]\u0019\u0012"
            )
         );
      }

      this.spr_u201D_ = j1;
      return this.spr_u201D_;
   }

   public char spr_u257E__u2514_/* $VF was: spr╾└ */() throws IOException {
      int i = this.spr_u2501__u00A9_/* $VF was: spr━© */();
      int j = this.spr_u2501__u00A9_/* $VF was: spr━© */();
      if ((i | j) < 0) {
         throw new EOFException();
      } else {
         return (char)((i << 8) + j);
      }
   }

   public boolean spr_u2122__u2327__uFEFF__u2014_/* $VF was: spr™⌧﻿— */() {
      return this.spr_u00A9_;
   }

   public byte[] spr_u2157__uFE3B_/* $VF was: spr⅗︻ */() {
      if (!this.spr_u00A9_) {
         throw new sprwdda();
      } else {
         return this.spr_u2020_;
      }
   }

   public int spr_u2519__u00AC_/* $VF was: spr┙¬ */() throws IOException {
      int i = this.spr_u2501__u00A9_/* $VF was: spr━© */();
      int j = this.spr_u2501__u00A9_/* $VF was: spr━© */();
      int k = this.spr_u2501__u00A9_/* $VF was: spr━© */();
      int l = this.spr_u2501__u00A9_/* $VF was: spr━© */();
      if ((i | j | k | l) < 0) {
         throw new EOFException();
      } else {
         return (i << 24) + (j << 16) + (k << 8) + l;
      }
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2505__u232B__uFEFF__u2014_/* $VF was: spr┅⌫﻿— */(true);
   }

   public sprpdja(int i) {
      if (i < 0) {
         throw new sprawja(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017]\u0004]\u0017U\u0000E"));
      }

      this.spr_u2031_ = true;
      this.spr_u2026_ = i;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2019_ = true;
      this.spr_u00A9_ = true;
   }

   public static sprpdja spr_u253A__u2326__uFEFF__u2014_/* $VF was: spr┺⌦﻿— */(InputStream inputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      byte[] abyte1 = new byte[4096];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      while (-1 != (i = inputstream.read(abyte))) {
         bytearrayoutputstream.write(abyte, 0, i);
      }

      sprpdja sprpdja = new sprpdja(bytearrayoutputstream.toByteArray());
      bytearrayoutputstream.close();
      return sprpdja;
   }


// Original spr〨⌦﻿— ([BIIZZ)V flags=0x1002 Code SHA-256 0e6993997410a540e342f8dd856b2eb1143f118410f9c1d547fb0a1af0f2fa4b
private void spr_u3028__u2326__uFEFF__u2014_/* $VF was: spr〨⌦﻿— */(byte[] arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
      if (arg0 == null) {
         throw new sprkyja(sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016I\u0012Z\u0011N"));
      }

      if (arg1 >= 0 && arg2 >= 0) {
         if (arg0.length - arg1 < arg2) {
            throw new sprquha(
               sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001aX\u0011D__\u001bI\u001aH"),
               sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "b\rSEE\fL\u0000\u0016\nPEB\rSET\u0010P\u0003S\u0017\u0016\fEEZ\u0000E\u0016\u0016\u0011^\u0004XE_\u000bR\u0000NE\u001dEU\nC\u000bBK"
               )
            );
         }

         this.spr_u2031_ = (boolean)arg3;
         this.spr_u2020_ = arg0;
         this.spr_u2026_ = arg2 + arg1;
         this.spr_u203C_ = this.spr_u2026_;
         this.spr_u201D_ = arg1;
         this.spr_u2018_ = arg1;
         this.spr_u00A9_ = (boolean)arg4;
         this.spr_u2019_ = false;
      } else {
         throw new sprawja(
            sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u000bR\u0000NEY\u0017\u0016\u0006Y\u0010X\u0011\u0016\fEEZ\u0000E\u0016\u0016\u0011^\u0004XE\u0006K")
         );
      }
   }

// Original spr﻿—⌫﻿— (I)V flags=0x1002 Code SHA-256 a583be599520b10e7d1994cd50257a6e568eb642da8262045dbef36510fcc9e1
private void spr_uFEFF__u2014__u232B__uFEFF__u2014_/* $VF was: spr﻿—⌫﻿— */(int arg0) {
      if (arg0 > this.spr_u2026_) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u232C__u2326__uFEFF__u2014_/* $VF was: spr⌬⌦﻿— */(arg0));
      } else {
         if (this.spr_u00B6_ > 0) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2020_, this.spr_u203C_, this.spr_u00B6_);
            this.spr_u00B6_ = 0;
         }
      }
   }

// Original spr↠⌦﻿— ()V flags=0x1002 Code SHA-256 e3d04501ff76cd1cb176a689aa6961891e7d967ff6fc986c9b6d4dcb6cf9a1fd
private void spr_u21A0__u2326__uFEFF__u2014_/* $VF was: spr↠⌦﻿— */() {
      if (this.spr_u201C_) {
         throw new sprofia(sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0000[\nD\u001ce\u0011D\u0000W\b"));
      }
   }

// Original spr⌬⌦﻿— (I)I flags=0x1002 Code SHA-256 5373656526e583f4a35825b8d1816f458ada1e90363d78c3b45a1c8589d2dd9c
private int spr_u232C__u2326__uFEFF__u2014_/* $VF was: spr⌬⌦﻿— */(int arg0) {
      if (arg0 < 256) {
         arg0 = 256;
      }

      if (arg0 < this.spr_u2026_ * 2) {
         arg0 = this.spr_u2026_ * 2;
      }

      return arg0;
   }
}
