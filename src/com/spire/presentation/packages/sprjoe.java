package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprjoe implements sprtf {
   private final byte[] spr_u2020_;
   private final byte spr_u2026_;
   private static final byte spr_u203C_ = 61;
   private final byte[] spr_u201D_;
   private static final byte[] spr_u2031_;

   public sprjoe() {
      byte[] abyte = new byte[128];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u201D_ = spr_u2031_;
      this.spr_u2026_ = 61;
      this.spr_u2030__u2021_/* $VF was: spr‰‡ */();
   }

   @Override
   public int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
      byte[] abyte = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
      return this.spr_u2013_/* $VF was: spr– */(abyte, 0, abyte.length, outputstream);
   }

   public sprjoe(byte[] abyte, byte i) {
      byte[] abyte1 = new byte[128];
      boolean flag = true;
      this.spr_u2020_ = abyte1;
      if (abyte.length != 32) {
         throw new IllegalArgumentException(spridc.spr_u2156__u201C_/* $VF was: spr⅖“ */(",D*E-C'Mi^(H%OiD,O-Yi^&\n+OiF,D.^!\nz\u0018"));
      }

      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2026_ = (byte)i;
      this.spr_u2030__u2021_/* $VF was: spr‰‡ */();
   }

   public int spr_u222B_/* $VF was: spr∫ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IOException {
      int l = i;
      int i1 = i + j - 4;
      int j1 = k;

      for (int l1 = l; l1 < i1; l1 = l) {
         int i2 = l;
         l += 5;
         this.spr_u233A__u222D_/* $VF was: spr⌺∭ */(abyte, i2, abyte1, j1);
         j1 += 8;
      }

      int k1;
      if ((k1 = j - (l - i)) > 0) {
         byte[] abyte3 = new byte[5];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         System.arraycopy(abyte, l, abyte2, 0, k1);
         this.spr_u233A__u222D_/* $VF was: spr⌺∭ */(abyte2, 0, abyte1, j1);
         switch (k1) {
            case 1:

               abyte1[j1 + 2] = this.spr_u2026_;
               abyte1[j1 + 3] = this.spr_u2026_;
               abyte1[j1 + 4] = this.spr_u2026_;
               abyte1[j1 + 5] = this.spr_u2026_;
               abyte1[j1 + 6] = this.spr_u2026_;
               abyte1[j1 + 7] = this.spr_u2026_;
               break;
            case 2:
               abyte1[j1 + 4] = this.spr_u2026_;
               abyte1[j1 + 5] = this.spr_u2026_;
               abyte1[j1 + 6] = this.spr_u2026_;
               abyte1[j1 + 7] = this.spr_u2026_;
               break;
            case 3:
               abyte1[j1 + 5] = this.spr_u2026_;
               abyte1[j1 + 6] = this.spr_u2026_;
               abyte1[j1 + 7] = this.spr_u2026_;
               break;
            case 4:
               abyte1[j1 + 7] = this.spr_u2026_;
         }

         j1 += 8;
      }

      return j1 - k;
   }

   @Override
   public int spr_u2555__uFEFF__u2014_/* $VF was: spr╕﻿— */(int i) {
      return (i + 4) / 5 * 8;
   }

   public void spr_u2030__u2021_/* $VF was: spr‰‡ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2020_.length; k = i) {
         this.spr_u2020_[i++] = -1;
      }

      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         byte b0 = this.spr_u201D_[i];
         byte b1 = (byte)i;
         i++;
         this.spr_u2020_[b0] = b1;
      }
   }

   @Override
   public int spr_u2030_/* $VF was: spr‰ */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      if (j < 0) {
         return 0;
      }

      byte[] abyte2 = new byte[72];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int k;
      int j1 = k = j;

      while (j1 > 0) {
         int l = Math.min(45, k);
         int i1 = this.spr_u222B_/* $VF was: spr∫ */(abyte, i, l, abyte1, 0);
         outputstream.write(abyte1, 0, i1);
         i += l;
         j1 = k -= l;
      }

      return (j + 2) / 3 * 4;
   }

   @Override
   public int spr_u2013_/* $VF was: spr– */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      byte[] abyte2 = new byte[55];
      int l4 = 1;
      byte[] abyte1 = abyte2;
      int k = 0;
      byte b8 = 0;
      int l;
      int l3;
      int k3 = l = i + j;

      while (true) {
         if (k3 <= i) {
            l3 = l;
            break;
         }

         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[l - 1])) {
            l3 = l;
            break;
         }

         k3 = --l;
      }

      if (l3 == 0) {
         return 0;
      }

      int i1 = 0;

      int j1;
      for (int i4 = j1 = l; i4 > i && i1 != 8; i4 = --j1) {
         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[j1 - 1])) {
            i1++;
         }
      }

      int j4 = i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i, j1);

      while (j4 < j1) {
         byte b14 = abyte[i1];
         i1++;
         byte b0 = this.spr_u2020_[b14];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         byte b13 = abyte[i1];
         i1++;
         byte b1 = this.spr_u2020_[b13];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         byte b12 = abyte[i1];
         i1++;
         byte b2 = this.spr_u2020_[b12];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         byte b11 = abyte[i1];
         i1++;
         byte b3 = this.spr_u2020_[b11];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         byte b10 = abyte[i1];
         i1++;
         byte b4 = this.spr_u2020_[b10];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         byte b9 = abyte[i1];
         i1++;
         byte b5 = this.spr_u2020_[b9];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         int j5 = abyte[i1];
         i1++;
         byte b6 = this.spr_u2020_[j5];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         int k4 = abyte[i1];
         i1++;
         byte b7 = this.spr_u2020_[k4];
         if ((b0 | b1 | b2 | b3 | b4 | b5 | b6 | b7) < 0) {
            throw new IOException(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("R(M'W/_fX.Z4Z%O#I5\u001b#U%T3U2^4^\"\u001b/UfY'H#\bt\u001b\"Z2Z"));
         }

         int k5 = k;
         int l5 = b0 << 3;
         k++;
         abyte1[k5] = (byte)(l5 | b1 >> 2);
         j5 = k;
         k5 = b1 << 6;
         k++;
         abyte1[j5] = (byte)(k5 | b2 << 1 | b3 >> 4);
         int i5 = k;
         j5 = b3 << 4;
         k++;
         abyte1[i5] = (byte)(j5 | b4 >> 1);
         l4 = k;
         i5 = b4 << 7;
         k++;
         abyte1[l4] = (byte)(i5 | b5 << 2 | b6 >> 3);
         k4 = k;
         l4 = b6 << 5;
         k++;
         abyte1[k4] = (byte)(l4 | b7);
         if (k == abyte1.length) {
            outputstream.write(abyte1);
            k = 0;
         }

         b8 += 5;
         j4 = i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
      }

      if (k > 0) {
         outputstream.write(abyte1, 0, k);
      }

      int k1;
      int l1;
      int i2;
      int j2;
      int k2;
      int l2;
      int i3;
      int j3 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(
         abyte,
         (
               i3 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(
                  abyte,
                  (
                        l2 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(
                           abyte,
                           (
                                 k2 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(
                                    abyte,
                                    (
                                          j2 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(
                                             abyte,
                                             (
                                                   i2 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(
                                                      abyte,
                                                      (l1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, (k1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, l)) + 1, l))
                                                         + 1,
                                                      l
                                                   )
                                                )
                                                + 1,
                                             l
                                          )
                                       )
                                       + 1,
                                    l
                                 )
                              )
                              + 1,
                           l
                        )
                     )
                     + 1,
                  l
               )
            )
            + 1,
         l
      );
      return b8
         + this.spr_u21A1__u222D_/* $VF was: spr↡∭ */(
            outputstream,
            (char)abyte[k1],
            (char)abyte[l1],
            (char)abyte[i2],
            (char)abyte[j2],
            (char)abyte[k2],
            (char)abyte[l2],
            (char)abyte[i3],
            (char)abyte[j3]
         );
   }

   @Override
   public int spr_u3004_/* $VF was: spr〄 */(int i) {
      return i / 8 * 5;
   }

   static {
      byte[] abyte = new byte[32];
      boolean flag = true;
      abyte[0] = 65;
      abyte[1] = 66;
      abyte[2] = 67;
      abyte[3] = 68;
      abyte[4] = 69;
      abyte[5] = 70;
      abyte[6] = 71;
      abyte[7] = 72;
      abyte[8] = 73;
      abyte[9] = 74;
      abyte[10] = 75;
      abyte[11] = 76;
      abyte[12] = 77;
      abyte[13] = 78;
      abyte[14] = 79;
      abyte[15] = 80;
      abyte[16] = 81;
      abyte[17] = 82;
      abyte[18] = 83;
      abyte[19] = 84;
      abyte[20] = 85;
      abyte[21] = 86;
      abyte[22] = 87;
      abyte[23] = 88;
      abyte[24] = 89;
      abyte[25] = 90;
      abyte[26] = 50;
      abyte[27] = 51;
      abyte[28] = 52;
      abyte[29] = 53;
      abyte[30] = 54;
      abyte[31] = 55;
      spr_u2031_ = abyte;
   }


   private void spr_u233A__u222D_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      byte var5 = arg0[arg1];
      ++arg1;
      int var10003 = arg0[arg1] & 255;
      ++arg1;
      int var6 = var10003;
      int var10002 = arg0[arg1] & 255;
      ++arg1;
      int var7 = var10002;
      int var10001 = arg0[arg1] & 255;
      ++arg1;
      int var8 = var10001;
      int var9 = arg0[arg1] & 255;
      arg2[arg3++] = this.spr_u201D_[var5 >>> 3 & 31];
      arg2[arg3++] = this.spr_u201D_[(var5 << 2 | var6 >>> 6) & 31];
      arg2[arg3++] = this.spr_u201D_[var6 >>> 1 & 31];
      arg2[arg3++] = this.spr_u201D_[(var6 << 4 | var7 >>> 4) & 31];
      arg2[arg3++] = this.spr_u201D_[(var7 << 1 | var8 >>> 7) & 31];
      arg2[arg3++] = this.spr_u201D_[var8 >>> 2 & 31];
      arg2[arg3++] = this.spr_u201D_[(var8 << 3 | var9 >>> 5) & 31];
      arg2[arg3] = this.spr_u201D_[var9 & 31];
   }

   private boolean spr_u25CD__u201D_(char arg0) {
      return arg0 == 10 || arg0 == 13 || arg0 == 9 || arg0 == 32;
   }

   private int spr_uFE3C__u201D_(byte[] arg0, int arg1, int arg2) {
      for(int var10000 = arg1; var10000 < arg2 && this.spr_u25CD__u201D_((char)arg0[arg1]); var10000 = arg1) {
         ++arg1;
      }

      return arg1;
   }

   private int spr_u21A1__u222D_(OutputStream arg0, char arg1, char arg2, char arg3, char arg4, char arg5, char arg6, char arg7, char arg8) throws IOException {
      if (arg8 == this.spr_u2026_) {
         if (arg7 != this.spr_u2026_) {
            byte var21 = this.spr_u2020_[arg1];
            byte var25 = this.spr_u2020_[arg2];
            byte var28 = this.spr_u2020_[arg3];
            byte var31 = this.spr_u2020_[arg4];
            byte var33 = this.spr_u2020_[arg5];
            byte var34 = this.spr_u2020_[arg6];
            byte var35 = this.spr_u2020_[arg7];
            if ((var21 | var25 | var28 | var31 | var33 | var34 | var35) < 0) {
               throw new IOException(spridc.spr_u2156__u201C_(" D?K%C-\n*B(X(I=O;YiO'I&_'^,X,NiK=\n,D-\n&LiH(Y,\u0019{\n-K=K"));
            } else {
               arg0.write(var21 << 3 | var25 >> 2);
               arg0.write(var25 << 6 | var28 << 1 | var31 >> 4);
               arg0.write(var31 << 4 | var33 >> 1);
               arg0.write(var33 << 7 | var34 << 2 | var35 >> 3);
               return 4;
            }
         } else if (arg6 != this.spr_u2026_) {
            throw new IOException(sprqxn.spr_u2156__u201C_("/U0Z*R\"\u001b%S'I'X2^4Hf^(X)N(O#I#_fZ2\u001b#U\"\u001b)]fY'H#\bt\u001b\"Z2Z"));
         } else if (arg5 != this.spr_u2026_) {
            byte var20 = this.spr_u2020_[arg1];
            byte var24 = this.spr_u2020_[arg2];
            byte var27 = this.spr_u2020_[arg3];
            byte var30 = this.spr_u2020_[arg4];
            byte var32 = this.spr_u2020_[arg5];
            if ((var20 | var24 | var27 | var30 | var32) < 0) {
               throw new IOException(spridc.spr_u2156__u201C_(" D?K%C-\n*B(X(I=O;YiO'I&_'^,X,NiK=\n,D-\n&LiH(Y,\u0019{\n-K=K"));
            } else {
               arg0.write(var20 << 3 | var24 >> 2);
               arg0.write(var24 << 6 | var27 << 1 | var30 >> 4);
               arg0.write(var30 << 4 | var32 >> 1);
               return 3;
            }
         } else if (arg4 != this.spr_u2026_) {
            byte var19 = this.spr_u2020_[arg1];
            byte var23 = this.spr_u2020_[arg2];
            byte var26 = this.spr_u2020_[arg3];
            byte var29 = this.spr_u2020_[arg4];
            if ((var19 | var23 | var26 | var29) < 0) {
               throw new IOException(sprqxn.spr_u2156__u201C_("/U0Z*R\"\u001b%S'I'X2^4Hf^(X)N(O#I#_fZ2\u001b#U\"\u001b)]fY'H#\bt\u001b\"Z2Z"));
            } else {
               arg0.write(var19 << 3 | var23 >> 2);
               arg0.write(var23 << 6 | var26 << 1 | var29 >> 4);
               return 2;
            }
         } else if (arg3 != this.spr_u2026_) {
            throw new IOException(spridc.spr_u2156__u201C_(" D?K%C-\n*B(X(I=O;YiO'I&_'^,X,NiK=\n,D-\n&LiH(Y,\u0019{\n-K=K"));
         } else {
            byte var18 = this.spr_u2020_[arg1];
            byte var22 = this.spr_u2020_[arg2];
            if ((var18 | var22) < 0) {
               throw new IOException(sprqxn.spr_u2156__u201C_("/U0Z*R\"\u001b%S'I'X2^4Hf^(X)N(O#I#_fZ2\u001b#U\"\u001b)]fY'H#\bt\u001b\"Z2Z"));
            } else {
               arg0.write(var18 << 3 | var22 >> 2);
               return 1;
            }
         }
      } else {
         byte var10 = this.spr_u2020_[arg1];
         byte var11 = this.spr_u2020_[arg2];
         byte var12 = this.spr_u2020_[arg3];
         byte var13 = this.spr_u2020_[arg4];
         byte var14 = this.spr_u2020_[arg5];
         byte var15 = this.spr_u2020_[arg6];
         byte var16 = this.spr_u2020_[arg7];
         byte var17 = this.spr_u2020_[arg8];
         if ((var10 | var11 | var12 | var13 | var14 | var15 | var16 | var17) < 0) {
            throw new IOException(spridc.spr_u2156__u201C_(" D?K%C-\n*B(X(I=O;YiO'I&_'^,X,NiK=\n,D-\n&LiH(Y,\u0019{\n-K=K"));
         } else {
            arg0.write(var10 << 3 | var11 >> 2);
            arg0.write(var11 << 6 | var12 << 1 | var13 >> 4);
            arg0.write(var13 << 4 | var14 >> 1);
            arg0.write(var14 << 7 | var15 << 2 | var16 >> 3);
            arg0.write(var16 << 5 | var17);
            return 5;
         }
      }
   }
}
