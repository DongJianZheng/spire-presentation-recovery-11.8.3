package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

@sprtea
public abstract class sprgbf extends sprxgf implements sprml, sprkn {
   public static final sprqbn spr_u203C_ = new sprcym(sprgbf.class, 3);
   public final byte[] spr_u201D_;
   private static final char[] spr_u2031_;

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprgbf)) {
         return false;
      }

      sprgbf sprgbf = (sprgbf)sprxgf;
      byte[] abyte = this.spr_u201D_;
      byte[] abyte1 = sprgbf.spr_u201D_;
      int i = abyte.length;
      if (abyte1.length != i) {
         return false;
      }

      if (i == 1) {
         return true;
      }

      int j = i - 1;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         if (abyte[k] != abyte1[k]) {
            return false;
         }
      }

      k = abyte[0] & 255;
      byte b0 = (byte)(abyte[j] & 255 << k);
      byte b1 = (byte)(abyte1[j] & 255 << k);
      return b0 == b1;
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      if (this.spr_u201D_[0] != 0) {
         throw new IllegalStateException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("srfc\u007fvf&fi2awr2h}h?iqrwr2g~ouhwb2bsrs&tt}k2D[R2UFT[HU"));
      } else {
         return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u201D_, 1, this.spr_u201D_.length);
      }
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return new sprbfn(this.spr_u201D_, false);
   }

   public static byte[] spr_u2587__u201D_/* $VF was: spr▇” */(int i) {
      if (i == 0) {
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }

      int j = 4;
      int k;
      int j1 = k = 3;

      while (true) {
         if (j1 < 1) {
            j1 = j;
            break;
         }

         if ((i & 255 << k * 8) != 0) {
            j1 = j;
            break;
         }

         j--;
         j1 = --k;
      }

      byte[] abyte1 = new byte[j1];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         int k1 = l;
         b0 = (byte)(i >> l * 8 & 0xFF);
         l++;
         abyte[k1] = b0;
      }

      return abyte;
   }

   public sprgbf(byte i, int j) {
      if (j <= 7 && j >= 0) {
         byte[] abyte = new byte[2];
         boolean flag = true;
         abyte[0] = (byte)j;
         abyte[1] = (byte)i;
         this.spr_u201D_ = abyte;
      } else {
         throw new IllegalArgumentException(sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("lIx\b~Ah[<K}FrGh\b~M<OnM}\\yZ<\\tIr\b+\bsZ<Dy[o\bh@}F<\u0018"));
      }
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public static sprgbf spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      int i;
      if ((i = abyte.length) < 1) {
         throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ftghqgfcv&POF&AR@O\\A2bwrwefcv"));
      }

      int j;
      if ((j = abyte[0] & 255) > 0) {
         if (j > 7 || i < 2) {
            throw new IllegalArgumentException(sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ar^}DuL<X}L<Ju\\o\bxMhM\u007f\\yL"));
         }

         if (abyte[i - 1] != (byte)(abyte[i - 1] & 255 << j)) {
            return new sprbfn(abyte, false);
         }
      }

      return new sprdye(abyte, false);
   }

   public int spr_u25A1__u201C_/* $VF was: spr□“ */() {
      int i = 0;
      int j = Math.min(5, this.spr_u201D_.length - 1);

      int k;
      for (int l = k = 1; l < j; l = k) {
         int i1 = this.spr_u201D_[k] & 255;
         int j1 = 8 * (k - 1);
         k++;
         i |= i1 << j1;
      }

      if (1 <= j && j < 5) {
         k = this.spr_u201D_[0] & 255;
         byte b0 = (byte)(this.spr_u201D_[j] & 255 << k);
         i |= (b0 & 255) << 8 * (j - 1);
      }

      return i;
   }

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this.spr_u201C_/* $VF was: spr“ */();
   }

   public sprkn spr_u2515__u222B_/* $VF was: spr┕∫ */() {
      return this;
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      if (this.spr_u201D_.length == 1) {
         return sproug.spr_u201D_;
      }

      int i = this.spr_u201D_[0] & 255;
      byte[] abyte;
      byte[] abyte1 = abyte = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(this.spr_u201D_, 1, this.spr_u201D_.length);
      abyte1[abyte1.length - 1] = (byte)(abyte1[abyte1.length - 1] & (byte)(255 << i));
      return abyte;
   }

   public sprgbf(byte[] abyte, int i) {
      if (abyte == null) {
         throw new NullPointerException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("5bsrs!2esh|if&pc2hgj~"));
      }

      if (abyte.length == 0 && i != 0) {
         throw new IllegalArgumentException(sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("RyZs\bpMrOh@<L}\\}\bkAh@<FsF1RyZs\blIx\b~Ah["));
      }

      if (i <= 7 && i >= 0) {
         this.spr_u201D_ = sproze.spr_u233E__u201D_/* $VF was: spr⌾” */(abyte, (byte)i);
      } else {
         throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("vsb2d{ra&qg|h}r2dw&utwgfc`&fnsh212i`&~cau2rzg|&\""));
      }
   }

   public sprgbf(byte[] abyte, boolean i) {
      if (i) {
         if (null == abyte) {
            throw new NullPointerException(sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u007fGr\\yFh[;\b\u007fIrFs\\<Jy\br]pD"));
         }

         if (abyte.length < 1) {
            throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("!qi|rwhfu5&qg|h}r2dw&wkbrk"));
         }

         int j;
         if ((j = abyte[0] & 255) > 0) {
            if (abyte.length < 2) {
               throw new IllegalArgumentException(sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("RyZs\bpMrOh@<L}\\}\bkAh@<FsF1RyZs\blIx\b~Ah["));
            }

            if (j > 7) {
               throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("vsb2d{ra&qg|h}r2dw&utwgfc`&fnsh212i`&~cau2rzg|&\""));
            }
         }
      }

      this.spr_u201D_ = abyte;
   }

   @Override
   public InputStream spr_u25A7_/* $VF was: spr▧ */() throws IOException {
      return new ByteArrayInputStream(this.spr_u201D_, 1, this.spr_u201D_.length - 1);
   }

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() throws IOException {
      int i = this.spr_u201D_[0] & 255;
      if (0 != i) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("MdXyKhMx\bsKhMh\u0005}DuOrMx\b~Ah[hZuF{\u0004<Ji\\<Ns]rL<X}L^Ah[&\b"))
               .append(i)
               .toString()
         );
      } else {
         return this.spr_u25A7_/* $VF was: spr▧ */();
      }
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return new sprdye(this.spr_u201D_, false);
   }

   static {
      char[] achar = new char[16];
      boolean flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'A';
      achar[11] = 'B';
      achar[12] = 'C';
      achar[13] = 'D';
      achar[14] = 'E';
      achar[15] = 'F';
      spr_u2031_ = achar;
   }

   public static sprgbf spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprgbf)) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprgbf) {
               return (sprgbf)sprxgf;
            }
         } else if (object instanceof byte[]) {
            try {
               return (sprgbf)spr_u203C_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("`so~cv&fi2e}har`sqr2D[R2UFT[HU&tt}k2dkrw]O<2"))
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("ApDyO}D<G~ByKh\buF<Oy\\UFo\\}F\u007fM&\b"))
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return (sprgbf)object;
      }
   }

   @Override
   public int hashCode() {
      if (this.spr_u201D_.length < 2) {
         return 1;
      }

      int i = this.spr_u201D_[0] & 255;
      int j = this.spr_u201D_.length - 1;
      byte b0 = (byte)(this.spr_u201D_[j] & 255 << i);
      return sproze.spr_u2557__u201D_/* $VF was: spr╗” */(this.spr_u201D_, 0, j) * 257 ^ b0;
   }

   public static int spr_u2476__u201D_/* $VF was: spr⑶” */(int i) {
      int j = 0;
      int k;
      int i1 = k = 3;

      while (true) {
         if (i1 < 0) {
            i1 = j;
            break;
         }

         if (k != 0) {
            if (i >> k * 8 != 0) {
               i1 = j = i >> k * 8 & 0xFF;
               break;
            }
         } else if (i != 0) {
            i1 = j = i & 0xFF;
            break;
         }

         i1 = --k;
      }

      if (i1 == 0) {
         return 0;
      }

      k = 1;

      for (int l = j; ((j = l << 1) & 0xFF) != 0; k++) {
         l = j;
      }

      return 8 - k;
   }

   public static sprgbf spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprgbf)spr_u203C_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      byte[] abyte;
      try {
         abyte = this.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new sprhbn(
            new StringBuilder().insert(0, sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("[hfc`hsj2c`t}t2c|e}b{hu&PofUft{hu<2")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }

      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer(1 + abyte.length * 2)).append('#');
      int i = 0;

      for (int j = i; j != abyte.length; j = i) {
         byte b0 = abyte[i];
         stringbuffer.append(spr_u2031_[b0 >>> 4 & 15]);
         int k = b0 & 15;
         i++;
         stringbuffer.append(spr_u2031_[k]);
      }

      return stringbuffer.toString();
   }

   @Override
   public int spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */() {
      return this.spr_u201D_[0] & 0xFF;
   }
}
