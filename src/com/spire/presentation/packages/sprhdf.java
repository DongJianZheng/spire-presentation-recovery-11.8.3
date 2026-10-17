package com.spire.presentation.packages;


import com.spire.presentation.packages.sprnvn;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqlh;
import com.spire.presentation.packages.sprvih;
import com.spire.presentation.charts.entity.ChartTextArea;
import java.math.BigInteger;
import java.security.SecureRandom;

public final class sprhdf {
   private static final BigInteger spr_u201C_ = new BigInteger(
      ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "C3H:\u001e:\u001a2\u001da\u001d1\u001a6\u001e:OcL5JfO2\u001dfH2NfLdOc\u001a7B1K4\u001f5I7Jf\u001e7OfB:\u001adCd\u001e;N5I;\u001a3\u001d5HfC;Hd\u001a6I6\u0018fIg\u001faC4H4\u001a4\u00181I:NgK0I`KgH:M4\u001a7M7\u001agC3K:\u001eg\u001f:N;Ja\u001f6\u001dgCfIa\u001e:M3M7\u001a;L:\u001f5J;\u001e`\u001d4O5\u001d1M0\u001f1Hd\u0018cI;\u0018fJ5Bd\u00196I6K3\u0018`\u001adHf\u001d2\u00184J6K7MdBaCdHa\u001dfN3\u001e6L6\u001ad\u00194\u0019aM;L6\u001d5Cf\u0019:\u001a`\u001a:\u001e;\u001e7J5\u001df\u001efM7C7B3\u001a`L7K0\u0019fO3C6B6M0\u001d"
      ),
      16
   );
   public static final BigInteger spr_u2018_ = BigInteger.valueOf(2L);
   public static final BigInteger spr_u2020_ = BigInteger.valueOf(0L);
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(3L);
   public static final BigInteger spr_u203C_ = BigInteger.valueOf(1L);
   private static final int spr_u201D_ = BigInteger.valueOf(743L).bitLength();
   private static final int spr_u2031_ = 1000;

   public static byte[] spr_u2508__u201D_/* $VF was: spr┈” */(BigInteger biginteger) {
      byte[] abyte;
      if ((abyte = biginteger.toByteArray())[0] == 0 && abyte.length != 1) {
         byte[] abyte2 = new byte[abyte.length - 1];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 1, abyte1, 0, abyte1.length);
         return abyte1;
      } else {
         return abyte;
      }
   }

   public static void spr_u2022__u222D_/* $VF was: spr•∭ */(BigInteger biginteger, byte[] abyte, int i, int j) {
      byte[] abyte1;
      if ((abyte1 = biginteger.toByteArray()).length == j) {
         System.arraycopy(abyte1, 0, abyte, i, j);
      } else {
         int k = abyte1[0] == 0 && abyte1.length != 1 ? 1 : 0;
         int l;
         if ((l = abyte1.length - k) > j) {
            throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ufg|bstv&~c|afn2cjewcvcv&ti`&dg~sw"));
         }

         int i1 = j - l;
         sproze.spr_u2557__u222C_/* $VF was: spr╗∬ */(abyte, i, i + i1, (byte)0);
         System.arraycopy(abyte1, k, abyte, i + i1, l);
      }
   }

   public static int spr_u253C__u222C_/* $VF was: spr┼∬ */(BigInteger biginteger) {
      if (biginteger.bitLength() > 31) {
         throw new ArithmeticException(
            ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("9k\u001cK\u0015v\u001ee\u001ep[m\u000ev[m\u001d\"\u0012l\u000f\"\tc\u0015e\u001e")
         );
      } else {
         return biginteger.intValue();
      }
   }

   public static long spr_u232B__u222C_/* $VF was: spr⌫∬ */(BigInteger biginteger) {
      if (biginteger.bitLength() > 63) {
         throw new ArithmeticException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("D{a[hfcuc`&}sf&}`2j}hu&`g|aw"));
      } else {
         return biginteger.longValue();
      }
   }

   public static byte spr_u3020__u222C_/* $VF was: spr〠∬ */(BigInteger biginteger) {
      if (biginteger.bitLength() > 7) {
         throw new ArithmeticException(
            ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("9k\u001cK\u0015v\u001ee\u001ep[m\u000ev[m\u001d\"\u0012l\u000f\"\tc\u0015e\u001e")
         );
      } else {
         return biginteger.byteValue();
      }
   }

   public static short spr_u2520__u222C_/* $VF was: spr┠∬ */(BigInteger biginteger) {
      if (biginteger.bitLength() > 15) {
         throw new ArithmeticException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("PouO|rwawt2igr2it&{hf&`g|aw"));
      } else {
         return biginteger.shortValue();
      }
   }

   public static int spr_u25A2__u222C_/* $VF was: spr▢∬ */(BigInteger biginteger) {
      return biginteger.equals(spr_u2020_) ? 1 : (biginteger.bitLength() + 7) / 8;
   }

   public static BigInteger spr_u2518__u2021_/* $VF was: spr┘‡ */(byte[] abyte) {
      return new BigInteger(1, abyte);
   }

   public static BigInteger spr_u203B__u222D_/* $VF was: spr※∭ */(int i, SecureRandom securerandom) {
      return new BigInteger(1, spr_u25A7__u222C_/* $VF was: spr▧∬ */(i, securerandom));
   }

   public static BigInteger spr_u250B__u2021_/* $VF was: spr┋‡ */(byte[] abyte, int i, int j) {
      byte[] abyte1 = abyte;
      if (i != 0 || j != abyte.length) {
         byte[] abyte2 = new byte[j];
         boolean flag = true;
         abyte1 = abyte2;
         System.arraycopy(abyte, i, abyte1, 0, j);
      }

      return new BigInteger(1, abyte1);
   }

   public static BigInteger spr_u2109__u201D_/* $VF was: spr℉” */(BigInteger biginteger, BigInteger biginteger1, SecureRandom securerandom) {
      int i;
      if ((i = biginteger.compareTo(biginteger1)) >= 0) {
         if (i > 0) {
            throw new IllegalArgumentException(
               ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\o\u0012l\\\"\u0016c\u0002\"\u0015m\u000f\"\u0019g[e\tg\u001av\u001ep[v\u0013c\u0015\"\\o\u001az\\")
            );
         } else {
            return biginteger;
         }
      } else {
         if (biginteger.bitLength() > biginteger1.bitLength() / 2) {
            return spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2020_, biginteger1.subtract(biginteger), securerandom).add(biginteger);
         }

         int j;
         for (int k = j = 0; k < 1000; k = ++j) {
            BigInteger biginteger2;
            if ((biginteger2 = spr_u203B__u222D_/* $VF was: spr※∭ */(biginteger1.bitLength(), securerandom)).compareTo(biginteger) >= 0
               && biginteger2.compareTo(biginteger1) <= 0) {
               return biginteger2;
            }
         }

         return spr_u203B__u222D_/* $VF was: spr※∭ */(biginteger1.subtract(biginteger).bitLength() - 1, securerandom).add(biginteger);
      }
   }

   public static byte[] spr_u2517__u201D_/* $VF was: spr┗” */(int i, BigInteger biginteger) {
      byte[] abyte;
      if ((abyte = biginteger.toByteArray()).length == i) {
         return abyte;
      }

      int j = abyte[0] == 0 && abyte.length != 1 ? 1 : 0;
      int k;
      if ((k = abyte.length - j) > i) {
         throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("ufg|bstv&~c|afn2cjewcvcv&ti`&dg~sw"));
      }

      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, j, abyte1, abyte1.length - k, k);
      return abyte1;
   }

   public static BigInteger spr_u2026__u222C_/* $VF was: spr…∬ */(BigInteger biginteger, BigInteger biginteger1) {
      if (!biginteger.testBit(0)) {
         throw new IllegalArgumentException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\O\\\"\u0016w\bv[`\u001e\"\u0014f\u001f"));
      }

      if (biginteger.signum() != 1) {
         throw new ArithmeticException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("D{a[hfcuc`<2k}bgjgu2h}r2v}u{r{pw"));
      }

      if (biginteger.equals(spr_u203C_)) {
         return spr_u2020_;
      }

      if (biginteger1.signum() < 0 || biginteger1.compareTo(biginteger) >= 0) {
         biginteger1 = biginteger1.mod(biginteger);
      }

      if (biginteger1.equals(spr_u203C_)) {
         return spr_u203C_;
      } else {
         int i;
         int[] aint = sprvih.spr_u2554__u2042_/* $VF was: spr╔⁂ */(i = biginteger.bitLength(), biginteger);
         int[] aint1 = sprvih.spr_u2554__u2042_/* $VF was: spr╔⁂ */(i, biginteger1);
         int j;
         int[] aint2 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(j = aint.length);
         if (!sprqlh.spr_u253A__u233A_/* $VF was: spr┺⌺ */(aint, aint1, aint2)) {
            throw new ArithmeticException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0012e2l\u000fg\u001cg\t\"\u0015m\u000f\"\u0012l\rg\tv\u0012`\u0017gU"));
         } else {
            return sprvih.spr_u232D__u203C_/* $VF was: spr⌭‼ */(j, aint2);
         }
      }
   }

   public static BigInteger spr_u2502__u222C_/* $VF was: spr│∬ */(BigInteger biginteger, BigInteger biginteger1) {
      if (!biginteger.testBit(0)) {
         throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("5K5&\u007fsar2dw&}bv"));
      }

      if (biginteger.signum() != 1) {
         throw new ArithmeticException(
            ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0012e2l\u000fg\u001cg\t8[o\u0014f\u000en\u000eq[l\u0014v[r\u0014q\u0012v\u0012t\u001e")
         );
      }

      if (biginteger1.signum() < 0 || biginteger1.compareTo(biginteger) >= 0) {
         biginteger1 = biginteger1.mod(biginteger);
      }

      int i;
      int[] aint = sprvih.spr_u2554__u2042_/* $VF was: spr╔⁂ */(i = biginteger.bitLength(), biginteger);
      int[] aint1 = sprvih.spr_u2554__u2042_/* $VF was: spr╔⁂ */(i, biginteger1);
      int j;
      int[] aint2 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(j = aint.length);
      if (0 == sprqlh.spr_u00AC__u233A_/* $VF was: spr¬⌺ */(aint, aint1, aint2)) {
         throw new ArithmeticException(sprnvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("D{a[hfcuc`&|if&{hdc`r{d~c<"));
      } else {
         return sprvih.spr_u232D__u203C_/* $VF was: spr⌭‼ */(j, aint2);
      }
   }

   public static BigInteger spr_u2158__u222C_/* $VF was: spr⅘∬ */(int i, int j, SecureRandom securerandom) {
      if (i < 2) {
         throw new IllegalArgumentException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019k\u000fN\u001el\u001cv\u0013\"G\"I"));
      }

      if (i == 2) {
         return securerandom.nextInt() < 0 ? spr_u2018_ : spr_u2026_;
      }

      BigInteger biginteger;
      do {
         byte[] abyte = spr_u25A7__u222C_/* $VF was: spr▧∬ */(i, securerandom);
         int k = 8 * abyte.length - i;
         byte b0 = (byte)(1 << 7 - k);
         abyte[0] |= b0;
         abyte[abyte.length - 1] = (byte)(abyte[abyte.length - 1] | 1);
         biginteger = new BigInteger(1, abyte);
         if (i > spr_u201D_) {
            BigInteger biginteger1 = biginteger;

            while (!biginteger1.gcd(spr_u201C_).equals(spr_u203C_)) {
               biginteger1 = biginteger = biginteger.add(spr_u2018_);
            }
         }
      } while (!biginteger.isProbablePrime(j));

      return biginteger;
   }

   private static /* synthetic */ byte[] spr_u25A7__u222C_(int arg0, SecureRandom arg1) throws IllegalArgumentException {
        if (arg0 < 1) {
            throw new IllegalArgumentException(sprnvn.spr_u2156__u201C_((String)"d{r^c|afn2kguf&pc2gf&~csuf&#"));
        }
        int n = (arg0 + 7) / 8;
        byte[] byArray = new byte[n];
        arg1.nextBytes(byArray);
        int n2 = 8 * n - arg0;
        byArray[0] = (byte)(byArray[0] & (byte)(255 >>> n2));
        return byArray;
    }
}
