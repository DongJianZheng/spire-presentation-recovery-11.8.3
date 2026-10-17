package com.spire.presentation.packages;


import com.spire.presentation.packages.sprayca;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpek;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.ShapeAlignmentEnum;
import java.math.BigInteger;

public class sprzal {
   public static final double spr_u2020_ = Math.pow(2.0, 96.0);
   public static final String spr_u2026_ = "com.spire.psmodel.security.fpe.disable_ff1";
   public static final String spr_u203C_ = "com.spire.psmodel.security.fpe.disable";
   public static final double spr_u201D_ = Math.log(2.0);
   public static final int spr_u2031_ = 16;

   public static byte[] spr_u2508__u244A_/* $VF was: spr┈⑊ */(sprmr sprmr, sprpek sprpek, byte[] abyte, byte[] abyte1, int i, int j) {
      spr_u233C__u2449_/* $VF was: spr⌼⑉ */(sprmr, true, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), abyte1, i, j);
      int k = j;
      int l = j / 2;
      int i1 = k - l;
      short[] ashort = spr_u2507__u2447_/* $VF was: spr┇⑇ */(abyte1, i, l);
      short[] ashort1 = spr_u2507__u2447_/* $VF was: spr┇⑇ */(abyte1, i + l, i1);
      return spr_u25D0__u2446_/* $VF was: spr◐⑆ */(spr_u2031__u244A_/* $VF was: spr‱⑊ */(sprmr, sprpek, abyte, k, l, i1, ashort, ashort1));
   }

   public static BigInteger spr_u250B__u244A_/* $VF was: spr┋⑊ */(byte[] abyte, int i, int j) {
      return new BigInteger(1, sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + j));
   }

      public static short[] spr_u2031__u244A_(sprmr cipher, sprpek radixConverter, byte[] T, int n, int u, int v, short[] A, short[] B) {
        int radix = radixConverter.spr_u00A7__u2013_();
        int t = T.length;
        int b = spr_u2528__u2447_(radix, v);
        int d = (b + 7) & ~3;

        byte[] P = spr_u2526__u2447_(radix, (byte)u, n, t);

        BigInteger bigRadix = BigInteger.valueOf(radix);
        BigInteger[] modUV = spr_u322F__u20E0__u2447_(bigRadix, u, v);

        int m = u;

        for (int i = 9; i >= 0; --i)
        {
            // i. - iv.
            BigInteger y = spr_u3181__u2446_(cipher, T, b, d, i, P, A, radixConverter);

            // v.
            m = n - m;
            BigInteger modulus = modUV[i & 1];

            // vi.
            BigInteger c = radixConverter.spr_u2157__u2444_(B).subtract(y).mod(modulus);

            // vii. - ix.
            short[] C = B;
            B = A;
            A = C;
            radixConverter.spr_u2588__u2444_(c, m, C);
        }

        return sproze.spr_u3181__u222C_(A, B);
    }

   public static byte[] spr_u250C__u2449_/* $VF was: spr┌⑉ */(sprmr sprmr, sprpek sprpek, byte[] abyte, byte[] abyte1, int i, int j) {
      byte[] abyte2 = abyte;
      int k = j;
      int l = j / 2;
      int i1 = k - l;
      short[] ashort = spr_u2507__u2447_/* $VF was: spr┇⑇ */(abyte1, i, i1);
      short[] ashort1 = spr_u2507__u2447_/* $VF was: spr┇⑇ */(abyte1, i + i1, l);
      return spr_u25D0__u2446_/* $VF was: spr◐⑆ */(spr_u00B6__u2449_/* $VF was: spr¶⑉ */(sprmr, sprpek, abyte2, k, l, i1, ashort, ashort1));
   }

   public static short[] spr_u2553__u2449_/* $VF was: spr╓⑉ */(sprmr sprmr, sprpek sprpek, byte[] abyte, short[] ashort, int i, int j) {
      byte[] abyte1 = abyte;
      int k = j;
      int l = j / 2;
      int i1;
      short[] ashort3 = new short[i1 = k - l];
      boolean flag = true;
      short[] ashort1 = ashort3;
      ashort3 = new short[l];
      flag = true;
      short[] ashort2 = ashort3;
      System.arraycopy(ashort, i, ashort1, 0, i1);
      System.arraycopy(ashort, i + i1, ashort2, 0, l);
      return spr_u00B6__u2449_/* $VF was: spr¶⑉ */(sprmr, sprpek, abyte1, k, l, i1, ashort1, ashort2);
   }

   public static void spr_u2516__u244A_/* $VF was: spr┖⑊ */(byte[] abyte) {
      int i = abyte.length / 2;
      int j = abyte.length - 1;

      int k;
      for (int l = k = 0; l < i; l = k) {
         byte b0 = abyte[k];
         abyte[k] = abyte[j - k];
         int i1 = j - k;
         k++;
         abyte[i1] = b0;
      }
   }

   public static void spr_u233C__u2449_/* $VF was: spr⌼⑉ */(sprmr sprmr, boolean i, int j, byte[] abyte, int k, int l) {
      spr_u2031__u2449_/* $VF was: spr‱⑉ */(sprmr);
      if (j >= 2 && j <= 256) {
         spr_u21AE__u2447_/* $VF was: spr↮⑇ */((boolean)i, j, abyte, k, l);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static byte[] spr_u2514__u2449_/* $VF was: spr└⑉ */(sprmr sprmr, sprpek sprpek, byte[] abyte, byte[] abyte1, int i, int j) {
      spr_u233C__u2449_/* $VF was: spr⌼⑉ */(sprmr, true, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), abyte1, i, j);
      int k = j;
      int l = j / 2;
      int i1 = k - l;
      short[] ashort = spr_u2507__u2447_/* $VF was: spr┇⑇ */(abyte1, i, l);
      short[] ashort1 = spr_u2507__u2447_/* $VF was: spr┇⑇ */(abyte1, i + l, i1);
      return spr_u25D0__u2446_/* $VF was: spr◐⑆ */(spr_u25A0__u2446_/* $VF was: spr■⑆ */(sprmr, sprpek, abyte, k, l, i1, ashort, ashort1));
   }

   public static void spr_u2031__u2449_/* $VF was: spr‱⑉ */(sprmr sprmr) {
      if (16 != sprmr.spr_u257C_/* $VF was: spr╼ */()) {
         throw new IllegalArgumentException();
      }
   }

   public static void spr_u222F__u2447_/* $VF was: spr∯⑇ */(boolean i, int j, short[] ashort, int k, int l) {
      spr_u251F__u2447_/* $VF was: spr┟⑇ */((boolean)i, j, l);

      int i1;
      for (int j1 = i1 = 0; j1 < l; j1 = ++i1) {
         if ((ashort[k + i1] & '\uffff') >= j) {
            throw new IllegalArgumentException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("bX{C\u007f\u0016oW\u007fW+Y~Bx_oS+Ym\u0016yWo_s"));
         }
      }
   }

   public static byte[] spr_u21A1__u2447_/* $VF was: spr↡⑇ */(sprmr sprmr, sprpek sprpek, byte[] abyte, byte[] abyte1, int i, int j) {
      spr_u233C__u2449_/* $VF was: spr⌼⑉ */(sprmr, false, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), abyte1, i, j);
      if (abyte.length != 8) {
         throw new IllegalArgumentException();
      } else {
         return spr_u2013__u2449_/* $VF was: spr–⑉ */(sprmr, sprpek, abyte, abyte1, i, j);
      }
   }

   public static byte[] spr_u2593__u2446_/* $VF was: spr▓⑆ */(byte[] abyte) {
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      abyte1[0] = abyte[0];
      abyte1[1] = abyte[1];
      abyte1[2] = abyte[2];
      abyte1[3] = (byte)(abyte[3] & 240);
      abyte1[4] = abyte[4];
      abyte1[5] = abyte[5];
      abyte1[6] = abyte[6];
      abyte1[7] = (byte)(abyte[3] << 4);
      return abyte1;
   }

   public static short[] spr_u233E__u2447_/* $VF was: spr⌾⑇ */(sprmr sprmr, sprpek sprpek, byte[] abyte, short[] ashort, int i, int j) {
      spr_u201D__u2449_/* $VF was: spr”⑉ */(sprmr, true, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), ashort, i, j);
      int k = j;
      int l = j / 2;
      int i1 = k - l;
      short[] ashort3 = new short[l];
      boolean flag = true;
      short[] ashort1 = ashort3;
      ashort3 = new short[i1];
      flag = true;
      short[] ashort2 = ashort3;
      System.arraycopy(ashort, i, ashort1, 0, l);
      System.arraycopy(ashort, i + l, ashort2, 0, i1);
      return spr_u25A0__u2446_/* $VF was: spr■⑆ */(sprmr, sprpek, abyte, k, l, i1, ashort1, ashort2);
   }

   public static void spr_u201D__u2449_/* $VF was: spr”⑉ */(sprmr sprmr, boolean i, int j, short[] ashort, int k, int l) {
      spr_u2031__u2449_/* $VF was: spr‱⑉ */(sprmr);
      if (j >= 2 && j <= 65536) {
         spr_u222F__u2447_/* $VF was: spr∯⑇ */((boolean)i, j, ashort, k, l);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static short[] spr_u2102__u2447_/* $VF was: sprℂ⑇ */(sprmr sprmr, sprpek sprpek, byte[] abyte, short[] ashort, int i, int j) {
      spr_u201D__u2449_/* $VF was: spr”⑉ */(sprmr, false, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), ashort, i, j);
      if (abyte.length != 7) {
         throw new IllegalArgumentException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"{3m=,%d9y:hvn3,c:vn?x%"));
      }

      byte[] abyte1 = spr_u2593__u2446_/* $VF was: spr▓⑆ */(abyte);
      return spr_u21A1__u2449_/* $VF was: spr↡⑉ */(sprmr, sprpek, abyte1, ashort, i, j);
   }

   public static byte[] spr_u252C__u2447_/* $VF was: spr┬⑇ */(sprmr sprmr, sprpek sprpek, byte[] abyte, byte[] abyte1, int i, int j) {
      spr_u233C__u2449_/* $VF was: spr⌼⑉ */(sprmr, false, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), abyte1, i, j);
      if (abyte.length != 7) {
         throw new IllegalArgumentException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fAnW`\u0016x^dCgR+Tn\u0016>\u0000+TbBx"));
      }

      byte[] abyte2 = spr_u2593__u2446_/* $VF was: spr▓⑆ */(abyte);
      return spr_u2013__u2449_/* $VF was: spr–⑉ */(sprmr, sprpek, abyte2, abyte1, i, j);
   }

   public static byte[] spr_u25D0__u2447_/* $VF was: spr◐⑇ */(sprmr sprmr, sprpek sprpek, byte[] abyte, byte[] abyte1, int i, int j) {
      spr_u233C__u2449_/* $VF was: spr⌼⑉ */(sprmr, false, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), abyte1, i, j);
      if (abyte.length != 7) {
         throw new IllegalArgumentException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"{3m=,%d9y:hvn3,c:vn?x%"));
      }

      byte[] abyte2 = spr_u2593__u2446_/* $VF was: spr▓⑆ */(abyte);
      return spr_u25A1__u2447_/* $VF was: spr□⑇ */(sprmr, sprpek, abyte2, abyte1, i, j);
   }

   public static BigInteger spr_u3181__u2446_/* $VF was: sprㆁ⑆ */(sprmr sprmr, byte[] abyte, int i, int j, int k, byte[] abyte1, short[] ashort, sprpek sprpek) {
      int l = abyte.length;
      byte[] abyte2 = sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(sprpek.spr_u2157__u2444_/* $VF was: spr⅗⑄ */(ashort));
      int i1 = -(l + i + 1) & 15;
      byte[] abyte7 = new byte[l + i1 + 1 + i];
      boolean flag = true;
      byte[] abyte3 = abyte7;
      System.arraycopy(abyte, 0, abyte3, 0, l);
      abyte3[l + i1] = (byte)k;
      System.arraycopy(abyte2, 0, abyte3, abyte3.length - abyte2.length, abyte2.length);
      byte[] abyte4;
      byte[] abyte5 = abyte4 = spr_u322F__u20E0__u2446_/* $VF was: spr㈯⃠⑆ */(sprmr, sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1, abyte3));
      if (j > 16) {
         int j1;
         abyte7 = new byte[(j1 = (j + 16 - 1) / 16) * 16];
         flag = true;
         abyte5 = abyte7;
         System.arraycopy(abyte4, 0, abyte5, 0, 16);
         abyte7 = new byte[4];
         flag = true;
         byte[] abyte6 = abyte7;

         int k1;
         for (int i2 = k1 = 1; i2 < j1; i2 = k1) {
            int l1 = k1 * 16;
            System.arraycopy(abyte4, 0, abyte5, l1, 16);
            sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(k1, abyte6, 0);
            spr_u203B__u2449_/* $VF was: spr※⑉ */(abyte6, 0, abyte5, l1 + 16 - 4, 4);
            k1++;
            sprmr.spr_u2543_/* $VF was: spr╃ */(abyte5, l1, abyte5, l1);
         }
      }

      return spr_u250B__u244A_/* $VF was: spr┋⑊ */(abyte5, 0, j);
   }

   public static BigInteger[] spr_u322F__u20E0__u2447_/* $VF was: spr㈯⃠⑇ */(BigInteger biginteger, int i, int j) {
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      BigInteger[] abiginteger = abiginteger1;
      abiginteger[0] = biginteger.pow(i);
      abiginteger[1] = abiginteger[0];
      if (j != i) {
         abiginteger[1] = abiginteger[1].multiply(biginteger);
      }

      return abiginteger;
   }

   public static byte[] spr_u2526__u2447_/* $VF was: spr┦⑇ */(int i, byte j, int k, int l) {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = 1;
      abyte[1] = 2;
      abyte[2] = 1;
      abyte[3] = 0;
      abyte[4] = (byte)(i >> 8);
      abyte[5] = (byte)i;
      abyte[6] = 10;
      abyte[7] = (byte)j;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(k, abyte, 8);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(l, abyte, 12);
      return abyte;
   }

   public static short[] spr_u21A1__u2449_/* $VF was: spr↡⑉ */(sprmr sprmr, sprpek sprpek, byte[] abyte, short[] ashort, int i, int j) {
      byte[] abyte1 = abyte;
      int k = j;
      int l = j / 2;
      int i1;
      short[] ashort3 = new short[i1 = k - l];
      boolean flag = true;
      short[] ashort1 = ashort3;
      ashort3 = new short[l];
      flag = true;
      short[] ashort2 = ashort3;
      System.arraycopy(ashort, i, ashort1, 0, i1);
      System.arraycopy(ashort, i + i1, ashort2, 0, l);
      return spr_u2339__u2447_/* $VF was: spr⌹⑇ */(sprmr, sprpek, abyte1, k, l, i1, ashort1, ashort2);
   }

   public static byte[] spr_u2013__u2449_/* $VF was: spr–⑉ */(sprmr sprmr, sprpek sprpek, byte[] abyte, byte[] abyte1, int i, int j) {
      byte[] abyte2 = abyte;
      int k = j;
      int l = j / 2;
      int i1 = k - l;
      short[] ashort = spr_u2507__u2447_/* $VF was: spr┇⑇ */(abyte1, i, i1);
      short[] ashort1 = spr_u2507__u2447_/* $VF was: spr┇⑇ */(abyte1, i + i1, l);
      return spr_u25D0__u2446_/* $VF was: spr◐⑆ */(spr_u2339__u2447_/* $VF was: spr⌹⑇ */(sprmr, sprpek, abyte2, k, l, i1, ashort, ashort1));
   }

   public static short[] spr_u2539__u2447_/* $VF was: spr┹⑇ */(sprmr sprmr, sprpek sprpek, byte[] abyte, short[] ashort, int i, int j) {
      spr_u201D__u2449_/* $VF was: spr”⑉ */(sprmr, false, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), ashort, i, j);
      if (abyte.length != 7) {
         throw new IllegalArgumentException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fAnW`\u0016x^dCgR+Tn\u0016>\u0000+TbBx"));
      }

      byte[] abyte1 = spr_u2593__u2446_/* $VF was: spr▓⑆ */(abyte);
      return spr_u253B__u2447_/* $VF was: spr┻⑇ */(sprmr, sprpek, abyte1, ashort, i, j);
   }

   public static void spr_u203B__u2449_/* $VF was: spr※⑉ */(byte[] abyte, int i, byte[] abyte1, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = j + l;
         byte b0 = (byte)(abyte1[j + l] ^ abyte[i + l]);
         l++;
         abyte1[j1] = b0;
      }
   }

   public static BigInteger spr_u250D__u2447_/* $VF was: spr┍⑇ */(sprmr sprmr, byte[] abyte, int i, int j, short[] ashort, sprpek sprpek) {
      byte[] abyte4 = new byte[16];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(j, abyte1, 0);
      spr_u203B__u2449_/* $VF was: spr※⑉ */(abyte, i, abyte1, 0, 4);
      byte[] abyte2 = sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(sprpek.spr_u2157__u2444_/* $VF was: spr⅗⑄ */(ashort));
      if (abyte1.length - abyte2.length < 4) {
         throw new IllegalStateException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("e8|#xvc#xvc0,$m8k3"));
      }

      System.arraycopy(abyte2, 0, abyte1, abyte1.length - abyte2.length, abyte2.length);
      spr_u2516__u244A_/* $VF was: spr┖⑊ */(abyte1);
      sprmr.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
      spr_u2516__u244A_/* $VF was: spr┖⑊ */(abyte1);
      byte[] abyte3 = abyte1;
      return spr_u250B__u244A_/* $VF was: spr┋⑊ */(abyte3, 0, abyte3.length);
   }

   public static short[] spr_u253B__u2447_/* $VF was: spr┻⑇ */(sprmr sprmr, sprpek sprpek, byte[] abyte, short[] ashort, int i, int j) {
      spr_u201D__u2449_/* $VF was: spr”⑉ */(sprmr, false, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), ashort, i, j);
      if (abyte.length != 8) {
         throw new IllegalArgumentException();
      } else {
         return spr_u2553__u2449_/* $VF was: spr╓⑉ */(sprmr, sprpek, abyte, ashort, i, j);
      }
   }

   public static int spr_u2528__u2447_/* $VF was: spr┨⑇ */(int i, int j) {
      int k;
      int l = (k = spruaf.spr_u2506__u222D_/* $VF was: spr┆∭ */(i)) * j;
      int i1;
      if ((i1 = i >>> k) != 1) {
         l += BigInteger.valueOf(i1).pow(j).bitLength();
      }

      return (l + 7) / 8;
   }

   public static byte[] spr_u25A1__u2447_/* $VF was: spr□⑇ */(sprmr sprmr, sprpek sprpek, byte[] abyte, byte[] abyte1, int i, int j) {
      spr_u233C__u2449_/* $VF was: spr⌼⑉ */(sprmr, false, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), abyte1, i, j);
      if (abyte.length != 8) {
         throw new IllegalArgumentException();
      } else {
         return spr_u250C__u2449_/* $VF was: spr┌⑉ */(sprmr, sprpek, abyte, abyte1, i, j);
      }
   }

   public static void spr_u2153__u2446_/* $VF was: spr⅓⑆ */(short[] ashort) {
      int i = ashort.length / 2;
      int j = ashort.length - 1;

      int k;
      for (int l = k = 0; l < i; l = k) {
         short short1 = ashort[k];
         ashort[k] = ashort[j - k];
         int i1 = j - k;
         k++;
         ashort[i1] = short1;
      }
   }

   public static void spr_u21AE__u2447_/* $VF was: spr↮⑇ */(boolean i, int j, byte[] abyte, int k, int l) {
      spr_u251F__u2447_/* $VF was: spr┟⑇ */((boolean)i, j, l);

      int i1;
      for (int j1 = i1 = 0; j1 < l; j1 = ++i1) {
         if ((abyte[k + i1] & 255) >= j) {
            throw new IllegalArgumentException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("bX{C\u007f\u0016oW\u007fW+Y~Bx_oS+Ym\u0016yWo_s"));
         }
      }
   }

   public static short[] spr_u2121__u2446_/* $VF was: spr℡⑆ */(sprmr sprmr, sprpek sprpek, byte[] abyte, short[] ashort, int i, int j) {
      spr_u201D__u2449_/* $VF was: spr”⑉ */(sprmr, true, sprpek.spr_u00A7__u2013_/* $VF was: spr§– */(), ashort, i, j);
      int k = j;
      int l = j / 2;
      int i1 = k - l;
      short[] ashort3 = new short[l];
      boolean flag = true;
      short[] ashort1 = ashort3;
      ashort3 = new short[i1];
      flag = true;
      short[] ashort2 = ashort3;
      System.arraycopy(ashort, i, ashort1, 0, l);
      System.arraycopy(ashort, i + l, ashort2, 0, i1);
      return spr_u2031__u244A_/* $VF was: spr‱⑊ */(sprmr, sprpek, abyte, k, l, i1, ashort1, ashort2);
   }

   public static byte[] spr_u322F__u20E0__u2446_/* $VF was: spr㈯⃠⑆ */(sprmr sprmr, byte[] abyte) {
      if (abyte.length % 16 != 0) {
         throw new IllegalArgumentException();
      }

      int i = abyte.length / 16;
      byte[] abyte2 = new byte[16];
      boolean flag = true;
      byte[] abyte1 = abyte2;

      int j;
      for (int k = j = 0; k < i; k = j) {
         spr_u203B__u2449_/* $VF was: spr※⑉ */(abyte, j * 16, abyte1, 0, 16);
         j++;
         sprmr.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
      }

      return abyte1;
   }

   private static short[] spr_u2507__u2447_(byte[] arg0, int arg1, int arg2) {
      short[] var10000 = new short[arg2];
      short var10002 = 1;
      short[] var3 = var10000;

      int var4;
      for(int var5 = var4 = 0; var5 != var3.length; var5 = var4) {
         int var10001 = var4;
         var10002 = (short)(arg0[arg1 + var4] & 255);
         ++var4;
         var3[var10001] = var10002;
      }

      return var3;
   }

      private static short[] spr_u00B6__u2449_(sprmr cipher, sprpek radixConverter, byte[] T, int n, int v, int u, short[] A, short[] B) {
        BigInteger bigRadix = BigInteger.valueOf(radixConverter.spr_u00A7__u2013_());
        BigInteger[] modVU = spr_u322F__u20E0__u2447_(bigRadix, v, u);

        int m = v;

        // Note we keep A, B in reverse order throughout
        spr_u2153__u2446_(A);
        spr_u2153__u2446_(B);

        for (int i = 0; i < 8; ++i)
        {
            // i.
            m = n - m;
            BigInteger modulus = modVU[1 - (i & 1)];
            int wOff = 4 - ((i & 1) * 4);

            // ii. - iv.
            BigInteger y = spr_u250D__u2447_(cipher, T, wOff, i, B, radixConverter);

            // v.
            BigInteger c = radixConverter.spr_u2157__u2444_(A).add(y).mod(modulus);

            // vi. - viii.
            short[] C = A;
            A = B;
            B = C;
            radixConverter.spr_u2588__u2444_(c, m, C);
        }

        spr_u2153__u2446_(A);
        spr_u2153__u2446_(B);

        return sproze.spr_u3181__u222C_(A, B);
    }

      private static short[] spr_u25A0__u2446_(sprmr cipher, sprpek radixConverter, byte[] T, int n, int u, int v, short[] A, short[] B) {
        int radix = radixConverter.spr_u00A7__u2013_();
        int t = T.length;

        int b = spr_u2528__u2447_(radix, v);
        int d = (b + 7) & ~3;

        byte[] P = spr_u2526__u2447_(radix, (byte)u, n, t);

        BigInteger bigRadix = BigInteger.valueOf(radix);
        BigInteger[] modUV = spr_u322F__u20E0__u2447_(bigRadix, u, v);

        int m = v;

        for (int i = 0; i < 10; ++i)
        {
            // i. - iv.
            BigInteger y = spr_u3181__u2446_(cipher, T, b, d, i, P, B, radixConverter);

            // v.
            m = n - m;
            BigInteger modulus = modUV[i & 1];

            // vi.
            BigInteger num = radixConverter.spr_u2157__u2444_(A);
            BigInteger c = num.add(y).mod(modulus);

            // vii. - ix.
            short[] C = A;
            A = B;
            B = C;
            radixConverter.spr_u2588__u2444_(c, m, C);
        }

        return sproze.spr_u3181__u222C_(A, B);
    }

   private static /* synthetic */ void spr_u251F__u2447_(boolean arg0, int arg1, int arg2) {
        int n;
        if (arg2 < 2 || Math.pow(arg1, arg2) < 1000000.0) {
            throw new IllegalArgumentException(ShapeAlignmentEnum.spr_u2156__u201C_((String)"bX{C\u007f\u0016\u007fYd\u0016x^dD\u007f"));
        }
        if (!arg0 && arg2 > (n = 2 * (int)Math.floor(Math.log(spr_u2020_) / Math.log(arg1)))) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprayca.spr_u2156__u201C_((String)"a7t?a#ave8|#xv`3b1x>,?\u007fv")).append(n).toString());
        }
    }

      private static short[] spr_u2339__u2447_(sprmr cipher, sprpek radixConverter, byte[] T, int n, int v, int u, short[] A, short[] B) {
        BigInteger bigRadix = BigInteger.valueOf(radixConverter.spr_u00A7__u2013_());
        BigInteger[] modVU = spr_u322F__u20E0__u2447_(bigRadix, v, u);

        int m = u;

        // Note we keep A, B in reverse order throughout
        spr_u2153__u2446_(A);
        spr_u2153__u2446_(B);

        for (int i = 7; i >= 0; --i)
        {
            // i.
            m = n - m;
            BigInteger modulus = modVU[1 - (i & 1)];
            int wOff = 4 - ((i & 1) * 4);

            // ii. - iv.
            BigInteger y = spr_u250D__u2447_(cipher, T, wOff, i, A, radixConverter);

            // v.
            BigInteger c = radixConverter.spr_u2157__u2444_(B).subtract(y).mod(modulus);

            // vi. - viii.
            short[] C = B;
            B = A;
            A = C;
            radixConverter.spr_u2588__u2444_(c, m, C);
        }

        spr_u2153__u2446_(A);
        spr_u2153__u2446_(B);

        return sproze.spr_u3181__u222C_(A, B);
    }

   private static /* synthetic */ byte[] spr_u25D0__u2446_(short[] arg0) {
        int n;
        byte[] byArray = new byte[arg0.length];
        int n2 = n = 0;
        while (n2 != byArray.length) {
            int n3 = n++;
            byArray[n3] = (byte)arg0[n3];
            n2 = n;
        }
        return byArray;
    }


   public sprzal() {
      super();
      return;
   }
}
