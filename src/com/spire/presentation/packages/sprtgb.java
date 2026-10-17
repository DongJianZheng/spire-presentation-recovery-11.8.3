package com.spire.presentation.packages;

import java.math.BigInteger;

public final class sprtgb {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(0L);
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   public static sprsma spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(int i, int j, byte[] abyte) {
      if (i < j) {
         throw new IllegalArgumentException(sprbgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("74e4-"));
      }

      BigInteger biginteger = sprzma.spr_u2327__u2020_/* $VF was: spr⌧† */(i, j);
      BigInteger biginteger1;
      if ((biginteger1 = new BigInteger(1, abyte)).compareTo(biginteger) >= 0) {
         throw new IllegalArgumentException(sprrhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("fo@nGdG!MtNcFs\u0003uLn\u0003mBsDd\r"));
      }

      sprsma sprsma = new sprsma(i);
      int k = i;
      int l = j;

      int i1;
      for (int j1 = i1 = 0; j1 < i; j1 = ++i1) {
         BigInteger biginteger2 = biginteger.multiply(BigInteger.valueOf(k - l));
         long k1 = k;
         k--;
         biginteger = biginteger2.divide(BigInteger.valueOf(k1));
         if (biginteger.compareTo(biginteger1) <= 0) {
            l--;
            sprsma.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(i1);
            biginteger1 = biginteger1.subtract(biginteger);
            if (k == l) {
               biginteger = spr_u2031_;
            } else {
               biginteger = biginteger.multiply(BigInteger.valueOf(l + 1)).divide(BigInteger.valueOf(k - l));
            }
         }
      }

      return sprsma;
   }

   public static byte[] spr_u203C__u203B_/* $VF was: spr‼※ */(int i, int j, sprsma sprsma) {
      if (sprsma.spr_u2031__u2013_/* $VF was: spr‱– */() == i && sprsma.spr_u2595__u2046_/* $VF was: spr▕⁆ */() == j) {
         int[] aint = sprsma.spr_u252D__u2046_/* $VF was: spr┭⁆ */();
         BigInteger biginteger = sprzma.spr_u2327__u2020_/* $VF was: spr⌧† */(i, j);
         BigInteger biginteger1 = spr_u201D_;
         int k = i;
         int l = j;

         int i1;
         for (int k1 = i1 = 0; k1 < i; k1 = ++i1) {
            BigInteger biginteger2 = biginteger.multiply(BigInteger.valueOf(k - l));
            long l1 = k;
            k--;
            biginteger = biginteger2.divide(BigInteger.valueOf(l1));
            int j1 = i1 >> 5;
            if ((aint[j1] & 1 << (i1 & 31)) != 0) {
               l--;
               biginteger1 = biginteger1.add(biginteger);
               if (k == l) {
                  biginteger = spr_u2031_;
               } else {
                  biginteger = biginteger.multiply(BigInteger.valueOf(l + 1)).divide(BigInteger.valueOf(k - l));
               }
            }
         }

         return sprdra.spr_u2513__u2046_/* $VF was: spr┓⁆ */(biginteger1);
      } else {
         throw new IllegalArgumentException(sprbgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/q:`6fy|8gyc+{7syx<z>`146fy|8y4}7syc<}>|-"));
      }
   }

   public static byte[] spr_u233C__u203B_/* $VF was: spr⌼※ */(int i, int j, byte[] abyte) {
      if (i < j) {
         throw new IllegalArgumentException(sprrhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("M!\u001f!W"));
      }

      BigInteger biginteger;
      int k;
      int l = (k = (biginteger = sprzma.spr_u2327__u2020_/* $VF was: spr⌧† */(i, j)).bitLength() - 1) >> 3;
      int i1;
      if ((i1 = k & 7) == 0) {
         i1 = 8;
         l--;
      }

      int j1 = i >> 3;
      int k1;
      if ((k1 = i & 7) == 0) {
         k1 = 8;
         j1--;
      }

      byte[] abyte4 = new byte[j1 + 1];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      if (abyte.length < abyte1.length) {
         System.arraycopy(abyte, 0, abyte1, 0, abyte.length);

         int l1;
         for (int l3 = l1 = abyte.length; l3 < abyte1.length; l3 = l1) {
            abyte1[l1++] = 0;
         }
      } else {
         System.arraycopy(abyte, 0, abyte1, 0, j1);
         int j3 = (1 << k1) - 1;
         abyte1[j1] = (byte)(j3 & abyte[j1]);
      }

      BigInteger biginteger1 = spr_u201D_;
      int i2 = i;
      int j2 = j;

      int k2;
      for (int i4 = k2 = 0; i4 < i; i4 = ++k2) {
         BigInteger biginteger2 = biginteger.multiply(new BigInteger(Integer.toString(i2 - j2)));
         String s = Integer.toString(i2);
         i2--;
         biginteger = biginteger2.divide(new BigInteger(s));
         int l2 = k2 >>> 3;
         int i3 = k2 & 7;
         if ((byte)((i3 = 1 << i3) & abyte1[l2]) != 0) {
            j2--;
            biginteger1 = biginteger1.add(biginteger);
            if (i2 == j2) {
               biginteger = spr_u2031_;
            } else {
               biginteger = biginteger.multiply(new BigInteger(Integer.toString(j2 + 1))).divide(new BigInteger(Integer.toString(i2 - j2)));
            }
         }
      }

      abyte4 = new byte[l + 1];
      flag = true;
      byte[] abyte2 = abyte4;
      byte[] abyte3;
      if ((abyte3 = biginteger1.toByteArray()).length < abyte2.length) {
         System.arraycopy(abyte3, 0, abyte2, 0, abyte3.length);

         int k3;
         for (int j4 = k3 = abyte3.length; j4 < abyte2.length; j4 = k3) {
            abyte2[k3++] = 0;
         }
      } else {
         System.arraycopy(abyte3, 0, abyte2, 0, l);
         abyte2[l] = (byte)((1 << i1) - 1 & abyte3[l]);
      }

      return abyte2;
   }
}
