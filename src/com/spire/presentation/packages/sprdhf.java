package com.spire.presentation.packages;

import java.math.BigInteger;

public final class sprdhf {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(0L);

   public static byte[] spr_u233C__u203B_/* $VF was: spr⌼※ */(int i, int j, byte[] abyte) {
      if (i < j) {
         throw new IllegalArgumentException(sprqvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("!EsE;"));
      }

      BigInteger biginteger;
      int k;
      int l = (k = (biginteger = sproef.spr_u2327__u2020_/* $VF was: spr⌧† */(i, j)).bitLength() - 1) >> 3;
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

      BigInteger biginteger1 = spr_u2031_;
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
               biginteger = spr_u201D_;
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

   public static spradf spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(int i, int j, byte[] abyte) {
      if (i < j) {
         throw new IllegalArgumentException(sprrgf.spr_u2156__u201C_/* $VF was: spr⅖“ */("os=su"));
      }

      BigInteger biginteger = sproef.spr_u2327__u2020_/* $VF was: spr⌧† */(i, j);
      BigInteger biginteger1;
      if ((biginteger1 = new BigInteger(1, abyte)).compareTo(biginteger) >= 0) {
         throw new IllegalArgumentException(sprqvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u000b,\n+\u0000+E!\u0010\"\u0007*\u0017o\u0011 \no\t.\u0017(\u0000a"));
      }

      spradf spradf = new spradf(i);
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
            spradf.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(i1);
            biginteger1 = biginteger1.subtract(biginteger);
            if (k == l) {
               biginteger = spr_u201D_;
            } else {
               biginteger = biginteger.multiply(BigInteger.valueOf(l + 1)).divide(BigInteger.valueOf(k - l));
            }
         }
      }

      return spradf;
   }

   public static byte[] spr_u00AE__u222E_/* $VF was: spr®∮ */(int i, int j, spradf spradf) {
      if (spradf.spr_u2031__u2013_/* $VF was: spr‱– */() == i && spradf.spr_u2595__u2046_/* $VF was: spr▕⁆ */() == j) {
         int[] aint = spradf.spr_u252D__u2046_/* $VF was: spr┭⁆ */();
         BigInteger biginteger = sproef.spr_u2327__u2020_/* $VF was: spr⌧† */(i, j);
         BigInteger biginteger1 = spr_u2031_;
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
                  biginteger = spr_u201D_;
               } else {
                  biginteger = biginteger.multiply(BigInteger.valueOf(l + 1)).divide(BigInteger.valueOf(k - l));
               }
            }
         }

         return sprtze.spr_u2513__u2046_/* $VF was: spr┓⁆ */(biginteger1);
      } else {
         throw new IllegalArgumentException(sprrgf.spr_u2156__u201C_/* $VF was: spr⅖“ */("w6b'n!!;` !$s<o4!?d=f'isn!!;`>l:o4!$d:f;u"));
      }
   }
}
