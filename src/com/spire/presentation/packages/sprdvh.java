package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcez;
import com.spire.presentation.packages.sprduh;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhe;
import com.spire.presentation.packages.sprjcz;
import com.spire.presentation.packages.sprpk;
import com.spire.presentation.packages.sprssh;
import com.spire.presentation.packages.sprwth;
import com.spire.presentation.packages.sprxyh;
import com.spire.presentation.packages.sprzi;
import java.math.BigInteger;

public abstract class sprdvh {
   private static final int spr_u2018_ = 16;
   private static final int[] spr_u2020_;
   public static final String spr_u2026_ = "bc_wnaf";
   private static final int[] spr_u203C_;
   private static final spreuh[] spr_u201D_;
   private static final byte[] spr_u2031_;

   public static byte[] spr_u3028__u203B_/* $VF was: spr〨※ */(int i, BigInteger biginteger) {
      if (i == 2) {
         return spr_u21A1__u203C_/* $VF was: spr↡‼ */(biginteger);
      }

      if (i >= 2 && i <= 8) {
         if (biginteger.signum() == 0) {
            return spr_u2031_;
         }

         byte[] abyte1 = new byte[biginteger.bitLength() + 1];
         byte b0 = 1;
         byte[] abyte = abyte1;
         int j;
         int k = (j = 1 << i) - 1;
         int l = j >>> 1;
         boolean flag = false;
         int k1 = 0;
         int i1;
         int l1 = i1 = 0;

         while (l1 <= biginteger.bitLength()) {
            if (biginteger.testBit(i1) == flag) {
               l1 = ++i1;
            } else {
               int j1 = (biginteger = biginteger.shiftRight(i1)).intValue() & k;
               if (flag) {
                  j1++;
               }

               flag = (j1 & l) != 0;
               if (flag) {
                  j1 -= j;
               }

               k1 += k1 > 0 ? i1 - 1 : i1;
               int i2 = k1;
               b0 = (byte)j1;
               k1++;
               abyte[i2] = b0;
               l1 = i1 = i;
            }
         }

         if (abyte.length > k1) {
            abyte = spr_u215A__u203C_/* $VF was: spr⅚‼ */(abyte, k1);
         }

         return abyte;
      } else {
         throw new IllegalArgumentException(
            sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0001f\u0012{\u001e(Vb\u0003|\u0002/\u0014jVf\u0018/\u0002g\u0013/\u0004n\u0018h\u0013/-=Z/NR")
         );
      }
   }

   public static sprssh spr_u2154__u233B_/* $VF was: spr⅔⌻ */(spreuh spreuh) {
      return spr_u2586__u233B_/* $VF was: spr▆⌻ */(spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u25CF__u233B_/* $VF was: spr●⌻ */(spreuh, "bc_wnaf"));
   }

   public static int spr_u322D__u20DF__u203B_/* $VF was: spr㈭⃟※ */(int i) {
      return spr_u25A1__u233B_/* $VF was: spr□⌻ */(i, spr_u2020_, 16);
   }

   public static int spr_u2511__u233C_/* $VF was: spr┑⌼ */(int i, int j) {
      return spr_u25A1__u233B_/* $VF was: spr□⌻ */(i, spr_u2020_, j);
   }

   public static void spr_u246B__u233C_/* $VF was: spr⑫⌼ */(spreuh spreuh) {
      sprgxh sprgxh = spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      if (null != sprgxh) {
         BigInteger biginteger = sprgxh.spr_u252D__u2013_/* $VF was: spr┭– */();
         int i = null == biginteger ? sprgxh.spr_u2588_/* $VF was: spr█ */() + 1 : biginteger.bitLength();
         int j = Math.min(16, spr_u322D__u20DF__u203B_/* $VF was: spr㈭⃟※ */(i) + 3);
         sprgxh.spr_u250B__u233C_/* $VF was: spr┋⌼ */(spreuh, "bc_wnaf", new sprwth(j));
      }
   }

   public static sprssh spr_u00AC__u233C_/* $VF was: spr¬⌼ */(spreuh spreuh, int i, boolean j) {
      sprgxh sprgxh;
      return (sprssh)(sprgxh = spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */()).spr_u250B__u233C_/* $VF was: spr┋⌼ */(spreuh, "bc_wnaf", new sprxyh(i, (boolean)j, spreuh, sprgxh));
   }

   public static int[] spr_u258C__u203C_/* $VF was: spr▌‼ */(int i, BigInteger biginteger) {
      if (i == 2) {
         return spr_u2581__u203C_/* $VF was: spr▁‼ */(biginteger);
      }

      if (i >= 2 && i <= 16) {
         if (biginteger.bitLength() >>> 16 != 0) {
            throw new IllegalArgumentException(sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("QdQ/\u001bz\u0005{Vg\u0017y\u0013/\u0014f\u0002c\u0013a\u0011{\u001e/J/DQG9"));
         }

         if (biginteger.signum() == 0) {
            return spr_u203C_;
         }

         int[] aint1 = new int[biginteger.bitLength() / i + 1];
         int k2 = 1;
         int[] aint = aint1;
         int j;
         int k = (j = 1 << i) - 1;
         int l = j >>> 1;
         boolean flag = false;
         int i1 = 0;
         int j1;
         int i2 = j1 = 0;

         while (i2 <= biginteger.bitLength()) {
            if (biginteger.testBit(j1) == flag) {
               i2 = ++j1;
            } else {
               int k1 = (biginteger = biginteger.shiftRight(j1)).intValue() & k;
               if (flag) {
                  k1++;
               }

               flag = (k1 & l) != 0;
               if (flag) {
                  k1 -= j;
               }

               int l1 = i1 > 0 ? j1 - 1 : j1;
               int j2 = i1;
               k2 = k1 << 16;
               i1++;
               aint[j2] = k2 | l1;
               i2 = j1 = i;
            }
         }

         if (aint.length > i1) {
            aint = spr_u25D0__u203B_/* $VF was: spr◐※ */(aint, i1);
         }

         return aint;
      } else {
         throw new IllegalArgumentException(
            sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0002c\u0011~\u001d-Ug\u0000y\u0001*\u0017oUc\u001b*\u0001b\u0010*\u0007k\u001bm\u0010*.8Y*D<(")
         );
      }
   }

   public static int[] spr_u2581__u203C_/* $VF was: spr▁‼ */(BigInteger biginteger) {
      if (biginteger.bitLength() >>> 16 != 0) {
         throw new IllegalArgumentException(sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u001e-Ug\u0000y\u0001*\u001dk\u0003oUh\u001c~\u0019o\u001bm\u0001bU6U8+;C"));
      }

      if (biginteger.signum() == 0) {
         return spr_u203C_;
      }

      BigInteger biginteger2 = biginteger.shiftLeft(1).add(biginteger);
      int i;
      int[] aint1 = new int[(i = biginteger2.bitLength()) >> 1];
      int k2 = 1;
      int[] aint = aint1;
      BigInteger biginteger1 = biginteger2.xor(biginteger);
      int j = i - 1;
      int k = 0;
      int l = 0;

      int i1;
      for (int k1 = i1 = 1; k1 < j; k1 = ++i1) {
         if (!biginteger1.testBit(i1)) {
            l++;
         } else {
            int j1 = biginteger.testBit(i1) ? -1 : 1;
            int l1 = k;
            int j2 = j1 << 16;
            k++;
            j2 |= l;
            i1++;
            aint[l1] = j2;
            l = 1;
         }
      }

      int i2 = k;
      k2 = 65536 | l;
      k++;
      aint[i2] = k2;
      if (aint.length > k) {
         aint = spr_u25D0__u203B_/* $VF was: spr◐※ */(aint, k);
      }

      return aint;
   }

   public static byte[] spr_u2527__u203C_/* $VF was: spr┧‼ */(BigInteger biginteger, BigInteger biginteger1) {
      byte[] abyte1 = new byte[Math.max(biginteger.bitLength(), biginteger1.bitLength()) + 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      BigInteger biginteger2 = biginteger;
      BigInteger biginteger3 = biginteger1;
      int i = 0;
      byte b0 = 0;
      byte b1 = 0;
      int j = 0;

      for (byte b2 = b0; (b2 | b1) != 0 || biginteger2.bitLength() > j || biginteger3.bitLength() > j; b2 = b0) {
         int k = (biginteger2.intValue() >>> j) + b0 & 7;
         int l = (biginteger3.intValue() >>> j) + b1 & 7;
         int i1;
         if ((i1 = k & 1) != 0) {
            i1 -= k & 2;
            if (k + i1 == 4 && (l & 3) == 2) {
               i1 = -i1;
            }
         }

         int j1;
         if ((j1 = l & 1) != 0) {
            j1 -= l & 2;
            if (l + j1 == 4 && (k & 3) == 2) {
               j1 = -j1;
            }
         }

         if (b0 << 1 == 1 + i1) {
            b0 ^= 1;
         }

         if (b1 << 1 == 1 + j1) {
            b1 ^= 1;
         }

         if (++j == 30) {
            j = 0;
            biginteger2 = biginteger2.shiftRight(30);
            biginteger3 = biginteger3.shiftRight(30);
         }

         int k1 = i;
         int l1 = i1 << 4;
         i++;
         abyte[k1] = (byte)(l1 | j1 & 15);
      }

      if (abyte.length > i) {
         abyte = spr_u215A__u203C_/* $VF was: spr⅚‼ */(abyte, i);
      }

      return abyte;
   }

   public static byte[] spr_u21A1__u203C_/* $VF was: spr↡‼ */(BigInteger biginteger) {
      if (biginteger.signum() == 0) {
         return spr_u2031_;
      }

      BigInteger biginteger2 = biginteger.shiftLeft(1).add(biginteger);
      int i;
      byte[] abyte1 = new byte[i = biginteger2.bitLength() - 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      BigInteger biginteger1 = biginteger2.xor(biginteger);

      int j;
      for (int k = j = 1; k < i; k = ++j) {
         if (biginteger1.testBit(j)) {
            int l = j - 1;
            byte b0 = (byte)(biginteger.testBit(j) ? -1 : 1);
            j++;
            abyte[l] = b0;
         }
      }

      abyte[i - 1] = 1;
      return abyte;
   }

   public static int spr_u2592__u203B_/* $VF was: spr▒※ */(BigInteger biginteger) {
      return biginteger.signum() == 0 ? 0 : biginteger.shiftLeft(1).add(biginteger).xor(biginteger).bitCount();
   }

   public static sprssh spr_u2586__u233B_/* $VF was: spr▆⌻ */(sprzi sprzi) {
      return sprzi instanceof sprssh ? (sprssh)sprzi : null;
   }

   public static int spr_u2546__u203C_/* $VF was: spr╆‼ */(int i, int[] aint) {
      return spr_u25A1__u233B_/* $VF was: spr□⌻ */(i, aint, 16);
   }

   public static int spr_u25A1__u233B_/* $VF was: spr□⌻ */(int i, int[] aint, int j) {
      int k;
      int l = k = 0;

      while (l < aint.length && i >= aint[k]) {
         l = ++k;
      }

      return Math.max(2, Math.min(j, k + 2));
   }

   static {
      int[] aint1 = new int[6];
      boolean flag = true;
      aint1[0] = 13;
      aint1[1] = 41;
      aint1[2] = 121;
      aint1[3] = 337;
      aint1[4] = 897;
      aint1[5] = 2305;
      spr_u2020_ = aint1;
      byte[] aint = new byte[0];
      flag = true;
      spr_u2031_ = (byte[])aint;
      int[] aint__int_array_735_330 = new int[0];
      flag = true;
      spr_u203C_ = aint__int_array_735_330;
      spreuh[] aspreuh = new spreuh[0];
      flag = true;
      spr_u201D_ = aspreuh;
   }

   public static com.spire.presentation.packages.sprssh spr_u2518__u233C_(com.spire.presentation.packages.spreuh arg0, com.spire.presentation.packages.sprhe arg1, com.spire.presentation.packages.sprssh arg2, boolean arg3) {
      com.spire.presentation.packages.sprgxh recoveredValue0 = ((com.spire.presentation.packages.spreuh)(arg0)).spr_u00AC__u203C_();
      java.lang.String recoveredValue1 = "bc_wnaf";
      com.spire.presentation.packages.sprduh recoveredValue3 = new com.spire.presentation.packages.sprduh((com.spire.presentation.packages.sprssh)(arg2), (boolean)(arg3), (com.spire.presentation.packages.sprhe)(arg1));
      com.spire.presentation.packages.sprzi recoveredValue4 = ((com.spire.presentation.packages.sprgxh)(recoveredValue0)).spr_u250B__u233C_((com.spire.presentation.packages.spreuh)(arg0), (java.lang.String)(recoveredValue1), (com.spire.presentation.packages.sprpk)(recoveredValue3));
      com.spire.presentation.packages.sprssh recoveredValue5 = (com.spire.presentation.packages.sprssh)((java.lang.Object)(recoveredValue4));
      return (com.spire.presentation.packages.sprssh)(recoveredValue5);
   }

   
       public static /* synthetic */ spreuh[] spr_u2584__u2022_() {
           return spr_u201D_;
       }

   private static /* synthetic */ byte[] spr_u215A__u203C_(byte[] arg0, int arg1) {
        byte[] byArray = new byte[arg1];
        System.arraycopy(arg0, 0, byArray, 0, byArray.length);
        return byArray;
    }

   private static /* synthetic */ int[] spr_u25D0__u203B_(int[] arg0, int arg1) {
        int[] nArray = new int[arg1];
        System.arraycopy(arg0, 0, nArray, 0, nArray.length);
        return nArray;
    }

   public static /* synthetic */ spreuh[] spr_u2535__u233C_(spreuh[] arg0, int arg1) {
        return sprdvh.spr_u2544__u233B_(arg0, arg1);
    }


    private static  spreuh[] spr_u2544__u233B_(spreuh[] arg0, int arg1) {
        spreuh[] spreuhArray = new spreuh[arg1];
        System.arraycopy(arg0, 0, spreuhArray, 0, arg0.length);
        return spreuhArray;
    }
}
