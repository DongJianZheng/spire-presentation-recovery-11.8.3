package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Arrays;

public final class sproze {
   public static void spr_u2326__u201D_/* $VF was: spr⌦” */(short[] ashort, short i) {
      Arrays.fill(ashort, (short)i);
   }

   public static int spr_u224C__u222C_/* $VF was: spr≌∬ */(long[] along, int i, int j) {
      if (along == null) {
         return 0;
      }

      int k = j;
      int l = j + 1;

      while (--k >= 0) {
         long i1 = along[i + k];
         int j1;
         l = ((j1 = l * 257) ^ (int)i1) * 257 ^ (int)(i1 >>> 32);
      }

      return l;
   }

   public static byte[][][] spr_u2440__u2021_/* $VF was: spr⑀‡ */(byte[][][] abyte) {
      if (abyte == null) {
         return (byte[][][])null;
      }

      byte[][][] abyte3 = new byte[abyte.length][][];
      boolean flag = true;
      byte[][][] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j != abyte1.length; j = i) {
         int k = i;
         byte[][] abyte2 = spr_u2522__u201D_/* $VF was: spr┢” */(abyte[i]);
         i++;
         abyte1[k] = abyte2;
      }

      return abyte1;
   }

   public static void spr_u2579__uFE3C_/* $VF was: spr╹︼ */(byte[] abyte) {
      if (null != abyte) {
         Arrays.fill(abyte, (byte)0);
      }
   }

   public static short[] spr_u2504__u2021_/* $VF was: spr┄‡ */(short[] ashort, short i) {
      if (ashort == null) {
         short[] ashort2 = new short[1];
         boolean flag = true;
         ashort2[0] = (short)i;
         return ashort2;
      } else {
         int j;
         short[] ashort3 = new short[(j = ashort.length) + 1];
         boolean flag1 = true;
         short[] ashort1 = ashort3;
         System.arraycopy(ashort, 0, ashort1, 0, j);
         ashort1[j] = (short)i;
         return ashort1;
      }
   }

   public static void spr_u2587__u222C_/* $VF was: spr▇∬ */(char[] achar, int i, int j, char k) {
      Arrays.fill(achar, i, j, (char)k);
   }

   public static void spr_u25A9__u222C_/* $VF was: spr▩∬ */(byte[] abyte, int i, int j) {
      int k = i;
      int l = i + j - 1;

      for (int i1 = k; i1 < l; i1 = k) {
         byte b0 = abyte[k];
         byte b1 = abyte[l];
         abyte[k++] = b1;
         abyte[l--] = b0;
      }
   }

   public static boolean spr_u251D__u201D_/* $VF was: spr┝” */(short[] ashort, short i) {
      int j;
      for (int k = j = 0; k < ashort.length; k = ++j) {
         if (ashort[j] == i) {
            return true;
         }
      }

      return false;
   }

   public static int spr_u2505__u2021_/* $VF was: spr┅‡ */(int[] aint, int i, int j) {
      if (aint == null) {
         return 0;
      }

      int k = j;
      int l = j + 1;

      while (--k >= 0) {
         int i1;
         l = (i1 = l * 257) ^ aint[i + k];
      }

      return l;
   }

   public static boolean spr_u2242__u2021_/* $VF was: spr≂‡ */(char[] achar, char[] achar1) {
      return Arrays.equals(achar, achar1);
   }

   public static int[] spr_u21A0__u222C_/* $VF was: spr↠∬ */(int[] aint) {
      if (null == aint) {
         return null;
      }

      int i = 0;
      int j = aint.length - 1;

      for (int i1 = i; i1 < j; i1 = i) {
         int k = aint[i];
         int l = aint[j];
         aint[i++] = l;
         aint[j--] = k;
      }

      return aint;
   }

   public static void spr_u21C7__u2021_/* $VF was: spr⇇‡ */(byte[] abyte, byte i) {
      Arrays.fill(abyte, (byte)i);
   }

   public static boolean spr_u2516__u2021_/* $VF was: spr┖‡ */(Object[] aobject, Object[] aobject1) {
      return Arrays.equals(aobject, aobject1);
   }

   public static long[] spr_u2103__u201D_/* $VF was: spr℃” */(long[] along, int i, int j) {
      int k;
      long[] along2 = new long[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      long[] along1 = along2;
      System.arraycopy(along, i, along1, 0, Math.min(along.length - i, k));
      return along1;
   }

   public static boolean spr_u222D__u222C_/* $VF was: spr∭∬ */(Object[] aobject) {
      return null == aobject || aobject.length < 1;
   }

   public static short[] spr_u232E__u201D_/* $VF was: spr⌮” */(short[] ashort, short i) {
      if (ashort == null) {
         short[] ashort2 = new short[1];
         boolean flag = true;
         ashort2[0] = (short)i;
         return ashort2;
      } else {
         int j;
         short[] ashort3 = new short[(j = ashort.length) + 1];
         boolean flag1 = true;
         short[] ashort1 = ashort3;
         System.arraycopy(ashort, 0, ashort1, 1, j);
         ashort1[0] = (short)i;
         return ashort1;
      }
   }

   public static short[] spr_u251E__u222C_/* $VF was: spr┞∬ */(short[] ashort, int i, int j) {
      int k;
      short[] ashort2 = new short[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      short[] ashort1 = ashort2;
      System.arraycopy(ashort, i, ashort1, 0, Math.min(ashort.length - i, k));
      return ashort1;
   }

   public static void spr_u25A5__u222C_/* $VF was: spr▥∬ */(Object[] aobject, Object object) {
      Arrays.fill(aobject, object);
   }

   public static long[] spr_u244A__u2021_/* $VF was: spr⑊‡ */(long[] along, int i) {
      long[] along2 = new long[i];
      boolean flag = true;
      long[] along1 = along2;
      System.arraycopy(along, 0, along1, 0, Math.min(along.length, i));
      return along1;
   }

   public static int spr_u215E__u201D_/* $VF was: spr⅞” */(int[] aint) {
      if (aint == null) {
         return 0;
      }

      int i;
      int j = (i = aint.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ aint[i];
      }

      return j;
   }

   public static void spr_u257A__u201D_/* $VF was: spr╺” */(long[] along, long i) {
      Arrays.fill(along, i);
   }

   public static int spr_u2157__u201D_/* $VF was: spr⅗” */(short[] ashort) {
      if (ashort == null) {
         return 0;
      }

      int i;
      int j = (i = ashort.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ ashort[i] & 255;
      }

      return j;
   }

   public static boolean spr_u233C__u2021_/* $VF was: spr⌼‡ */(byte[] abyte, byte[] abyte1) {
      if (abyte == null || abyte1 == null) {
         return false;
      }

      if (abyte == abyte1) {
         return true;
      }

      int i = abyte.length < abyte1.length ? abyte.length : abyte1.length;
      int j = abyte.length ^ abyte1.length;

      int k;
      for (int j1 = k = 0; j1 != i; j1 = k) {
         byte b1 = abyte[k];
         byte b2 = abyte1[k];
         k++;
         j |= b1 ^ b2;
      }

      for (int l = k = i; l < abyte1.length; l = k) {
         byte b0 = abyte1[k];
         int i1 = ~abyte1[k];
         k++;
         j |= b0 ^ i1;
      }

      return j == 0;
   }

   public static boolean spr_u252B__u222C_/* $VF was: spr┫∬ */(short[] ashort, short[] ashort1) {
      return Arrays.equals(ashort, ashort1);
   }

   public static boolean spr_u224C__u222D_/* $VF was: spr≌∭ */(int i, byte[] abyte, int j, byte[] abyte1, int k) {
      if (null == abyte) {
         throw new NullPointerException(sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */("_l_-\u001bl\u0016c\u0017yXo\u001d-\u0016x\u0014a"));
      }

      if (null == abyte1) {
         throw new NullPointerException(sprisda.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u001biY-\u0018 \u0017!\rn\u001b+Y \f\"\u0015"));
      }

      if (i < 0) {
         throw new IllegalArgumentException(sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */("_a\u001dc_-\u001bl\u0016c\u0017yXo\u001d-\u0016h\u001fl\fd\u000eh"));
      }

      if (j > abyte.length - i) {
         throw new IndexOutOfBoundsException(
            sprisda.spr_u2156__u201C_/* $VF was: spr⅖“ */("^/6(\u001fiY8\u0018\"\f+Y'\u00178\u0018\"\u0010*Y(\u0016<Y=\t+\u001a'\u001f'\u001c*Y\"\u001c \u001e:\u0011")
         );
      }

      if (k > abyte1.length - i) {
         throw new IndexOutOfBoundsException(
            sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*\u001aB\u001ek_-\u000el\u0014x\u001d-\u0011c\u000el\u0014d\u001c-\u001eb\n-\u000b}\u001dn\u0011k\u0011h\u001c-\u0014h\u0016j\fe"
            )
         );
      }

      int l = 0;

      int i1;
      for (int j1 = i1 = 0; j1 < i; j1 = i1) {
         byte b0 = abyte[j + i1];
         byte b1 = abyte1[k + i1];
         i1++;
         l |= b0 ^ b1;
      }

      return 0 == l;
   }

   public static int[] spr_u250E__u2021_/* $VF was: spr┎‡ */(int[] aint, int i) {
      int[] aint2 = new int[i];
      boolean flag = true;
      int[] aint1 = aint2;
      System.arraycopy(aint, 0, aint1, 0, Math.min(aint.length, i));
      return aint1;
   }

   public static short[] spr_u2339__u222C_/* $VF was: spr⌹∬ */(short[] ashort, int i) {
      short[] ashort2 = new short[i];
      boolean flag = true;
      short[] ashort1 = ashort2;
      System.arraycopy(ashort, 0, ashort1, 0, Math.min(ashort.length, i));
      return ashort1;
   }

   public static boolean spr_u2446__u222D_/* $VF was: spr⑆∭ */(byte[] abyte) {
      return null == abyte || abyte.length < 1;
   }

   public static long[] spr_u2535__u201D_/* $VF was: spr┵” */(long[] along, long[] along1) {
      if (along == null) {
         return null;
      } else if (along1 != null && along1.length == along.length) {
         System.arraycopy(along, 0, along1, 0, along1.length);
         return along1;
      } else {
         return spr_u257E__u201D_/* $VF was: spr╾” */(along);
      }
   }

   public static byte[] spr_u2510__u2021_/* $VF was: spr┐‡ */(byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      if (null == abyte) {
         return spr_u2584__u201D_/* $VF was: spr▄” */(abyte1, abyte2, abyte3);
      }

      if (null == abyte1) {
         return spr_u2584__u201D_/* $VF was: spr▄” */(abyte, abyte2, abyte3);
      }

      if (null == abyte2) {
         return spr_u2584__u201D_/* $VF was: spr▄” */(abyte, abyte1, abyte3);
      }

      if (null == abyte3) {
         return spr_u2584__u201D_/* $VF was: spr▄” */(abyte, abyte1, abyte2);
      }

      byte[] abyte5 = new byte[abyte.length + abyte1.length + abyte2.length + abyte3.length];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      int i = 0;
      System.arraycopy(abyte, 0, abyte4, i, abyte.length);
      i += abyte.length;
      System.arraycopy(abyte1, 0, abyte4, i, abyte1.length);
      i += abyte1.length;
      System.arraycopy(abyte2, 0, abyte4, i, abyte2.length);
      i += abyte2.length;
      System.arraycopy(abyte3, 0, abyte4, i, abyte3.length);
      return abyte4;
   }

   public static byte[] spr_u25A7__u201D_/* $VF was: spr▧” */(byte[] abyte, int i, int j) {
      int k;
      byte[] abyte2 = new byte[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, i, abyte1, 0, Math.min(abyte.length - i, k));
      return abyte1;
   }

   public static int spr_u2585__u201D_/* $VF was: spr▅” */(char[] achar) {
      if (achar == null) {
         return 0;
      }

      int i;
      int j = (i = achar.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ achar[i];
      }

      return j;
   }

   public static void spr_u322F__u20E0__u201D_/* $VF was: spr㈯⃠” */(int[] aint, int i) {
      Arrays.fill(aint, i);
   }

   public static byte[][] spr_u2522__u201D_/* $VF was: spr┢” */(byte[][] abyte) {
      if (abyte == null) {
         return (byte[][])null;
      }

      byte[][] abyte3 = new byte[abyte.length][];
      boolean flag = true;
      byte[][] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j != abyte1.length; j = i) {
         int k = i;
         byte[] abyte2 = spr_u2592__u201D_/* $VF was: spr▒” */(abyte[i]);
         i++;
         abyte1[k] = abyte2;
      }

      return abyte1;
   }

   public static String[] spr_u2516__u222C_/* $VF was: spr┖∬ */(String[] astring, String s) {
      if (astring == null) {
         String[] astring2 = new String[1];
         boolean flag = true;
         astring2[0] = s;
         return astring2;
      } else {
         int i;
         String[] astring3 = new String[(i = astring.length) + 1];
         boolean flag1 = true;
         String[] astring1 = astring3;
         System.arraycopy(astring, 0, astring1, 0, i);
         astring1[i] = s;
         return astring1;
      }
   }

   public static BigInteger[] spr_u2533__u201D_/* $VF was: spr┳” */(BigInteger[] abiginteger) {
      return null == abiginteger ? null : (BigInteger[])abiginteger.clone();
   }

   public static byte[] spr_u2584__u201D_/* $VF was: spr▄” */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      if (null == abyte) {
         return spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1, abyte2);
      }

      if (null == abyte1) {
         return spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte2);
      }

      if (null == abyte2) {
         return spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte1);
      }

      byte[] abyte4 = new byte[abyte.length + abyte1.length + abyte2.length];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      int i = 0;
      System.arraycopy(abyte, 0, abyte3, i, abyte.length);
      i += abyte.length;
      System.arraycopy(abyte1, 0, abyte3, i, abyte1.length);
      i += abyte1.length;
      System.arraycopy(abyte2, 0, abyte3, i, abyte2.length);
      return abyte3;
   }

   public static byte[] spr_u201C__u222C_/* $VF was: spr“∬ */(byte[] abyte) {
      if (null == abyte) {
         return null;
      }

      int i = 0;
      int j = abyte.length - 1;

      for (int k = i; k < j; k = i) {
         byte b0 = abyte[i];
         byte b1 = abyte[j];
         abyte[i++] = b1;
         abyte[j--] = b0;
      }

      return abyte;
   }

   public static int spr_u203B__u201D_/* $VF was: spr※” */(int[][] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k != aint.length; k = j) {
         k = i * 257;
         int[] aint1 = aint[j];
         j++;
         i = k + spr_u215E__u201D_/* $VF was: spr⅞” */(aint1);
      }

      return i;
   }

   public static void spr_u2103__u222C_/* $VF was: spr℃∬ */(int[] aint) {
      if (null != aint) {
         Arrays.fill(aint, 0);
      }
   }

   public static boolean spr_u2584__u222C_/* $VF was: spr▄∬ */(char[] achar, char[] achar1) {
      if (achar == null || achar1 == null) {
         return false;
      }

      if (achar == achar1) {
         return true;
      }

      int i = Math.min(achar.length, achar1.length);
      int j = achar.length ^ achar1.length;

      int k;
      for (int i1 = k = 0; i1 != i; i1 = k) {
         char c0 = achar[k];
         char c1 = achar1[k];
         k++;
         j |= c0 ^ c1;
      }

      for (int l = k = i; l < achar1.length; l = k) {
         byte b0 = (byte)achar1[k];
         byte b1 = (byte)(~achar1[k]);
         k++;
         j |= b0 ^ b1;
      }

      return j == 0;
   }

   public static int spr_u233A__u2021_/* $VF was: spr⌺‡ */(Object[] aobject) {
      if (aobject == null) {
         return 0;
      }

      int i;
      int j = (i = aobject.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ sprmye.spr_u252B__u2018_/* $VF was: spr┫‘ */(aobject[i]);
      }

      return j;
   }

   public static byte[] spr_u2339__u2021_/* $VF was: spr⌹‡ */(byte[] abyte, byte[] abyte1) {
      if (null == abyte) {
         return spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
      }

      if (null == abyte1) {
         return spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      }

      byte[] abyte3 = new byte[abyte.length + abyte1.length];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte, 0, abyte2, 0, abyte.length);
      System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
      return abyte2;
   }

   public static boolean spr_u2520__u201D_/* $VF was: spr┠” */(byte[] abyte, byte[] abyte1) {
      return Arrays.equals(abyte, abyte1);
   }

   public static byte[] spr_u233E__u201D_/* $VF was: spr⌾” */(byte[] abyte, byte i) {
      if (abyte == null) {
         byte[] abyte2 = new byte[1];
         boolean flag = true;
         abyte2[0] = (byte)i;
         return abyte2;
      } else {
         int j;
         byte[] abyte3 = new byte[(j = abyte.length) + 1];
         boolean flag1 = true;
         byte[] abyte1 = abyte3;
         System.arraycopy(abyte, 0, abyte1, 1, j);
         abyte1[0] = (byte)i;
         return abyte1;
      }
   }

   public static boolean spr_u2514__u2021_/* $VF was: spr└‡ */(int[] aint, int i) {
      int j;
      for (int k = j = 0; k < aint.length; k = ++j) {
         if (aint[j] == i) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u251B__u222C_/* $VF was: spr┛∬ */(boolean[] aboolean, boolean i) {
      int j;
      for (int k = j = 0; k < aboolean.length; k = ++j) {
         if (aboolean[j] == i) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u250D__u2021_/* $VF was: spr┍‡ */(boolean[] aboolean, boolean[] aboolean1) {
      return Arrays.equals(aboolean, aboolean1);
   }

   public static boolean spr_u2447__u201D_/* $VF was: spr⑇” */(int[] aint, int[] aint1) {
      return Arrays.equals(aint, aint1);
   }

   public static void spr_u2518__u222C_/* $VF was: spr┘∬ */(long[] along, int i, int j, long k) {
      Arrays.fill(along, i, j, k);
   }

   public static int[] spr_u2247__u2021_/* $VF was: spr≇‡ */(int[] aint) {
      return null == aint ? null : (int[])aint.clone();
   }

   public static boolean[] spr_u233C__u222D_/* $VF was: spr⌼∭ */(boolean[] aboolean, int i) {
      boolean[] aboolean2 = new boolean[i];
      boolean flag = true;
      boolean[] aboolean1 = aboolean2;
      System.arraycopy(aboolean, 0, aboolean1, 0, Math.min(aboolean.length, i));
      return aboolean1;
   }

   public static boolean[] spr_u2581__u222C_/* $VF was: spr▁∬ */(boolean[] aboolean, int i, int j) {
      int k;
      boolean[] aboolean2 = new boolean[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      boolean[] aboolean1 = aboolean2;
      System.arraycopy(aboolean, i, aboolean1, 0, Math.min(aboolean.length - i, k));
      return aboolean1;
   }

   public static long[] spr_u257E__u201D_/* $VF was: spr╾” */(long[] along) {
      return null == along ? null : (long[])along.clone();
   }

   public static int[] spr_u2019__u2021_/* $VF was: spr’‡ */(int[] aint, int i) {
      if (aint == null) {
         int[] aint2 = new int[1];
         boolean flag = true;
         aint2[0] = i;
         return aint2;
      } else {
         int j;
         int[] aint3 = new int[(j = aint.length) + 1];
         boolean flag1 = true;
         int[] aint1 = aint3;
         System.arraycopy(aint, 0, aint1, 0, j);
         aint1[j] = i;
         return aint1;
      }
   }

   public static boolean spr_u21C7__u222D_/* $VF was: spr⇇∭ */(byte[] abyte, int i, int j, byte[] abyte1, int k, int l) {
      int i1 = j - i;
      int j1 = l - k;
      if (i1 != j1) {
         return false;
      }

      int k1;
      for (int l1 = k1 = 0; l1 < i1; l1 = ++k1) {
         if (abyte[i + k1] != abyte1[k + k1]) {
            return false;
         }
      }

      return true;
   }

   public static BigInteger[] spr_u222E__u2021_/* $VF was: spr∮‡ */(BigInteger[] abiginteger, int i) {
      BigInteger[] abiginteger2 = new BigInteger[i];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;
      System.arraycopy(abiginteger, 0, abiginteger1, 0, Math.min(abiginteger.length, i));
      return abiginteger1;
   }

   public static byte[] spr_u2042__u201D_/* $VF was: spr⁂” */(byte[] abyte, byte[] abyte1) {
      if (abyte == null) {
         return null;
      } else if (abyte1 != null && abyte1.length == abyte.length) {
         System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
         return abyte1;
      } else {
         return spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      }
   }

   public static boolean spr_u00AE__u222D_/* $VF was: spr®∭ */(long[] along, long i) {
      int j;
      for (int k = j = 0; k < along.length; k = ++j) {
         if (along[j] == i) {
            return true;
         }
      }

      return false;
   }

   public static int spr_u2242__u201D_/* $VF was: spr≂” */(short[][] ashort) {
      int i = 0;

      int j;
      for (int k = j = 0; k != ashort.length; k = j) {
         k = i * 257;
         short[] ashort1 = ashort[j];
         j++;
         i = k + spr_u2157__u201D_/* $VF was: spr⅗” */(ashort1);
      }

      return i;
   }

   public static void spr_u215D__u222C_/* $VF was: spr⅝∬ */(int[] aint, int i, int j, int k) {
      Arrays.fill(aint, i, j, k);
   }

   public static void spr_u2506__u222C_/* $VF was: spr┆∬ */(Object[] aobject, int i, int j, Object object) {
      Arrays.fill(aobject, i, j, object);
   }

   public static short[] spr_u3181__u222C_/* $VF was: sprㆁ∬ */(short[] ashort, short[] ashort1) {
      if (null == ashort) {
         return spr_u2449__u2021_/* $VF was: spr⑉‡ */(ashort1);
      }

      if (null == ashort1) {
         return spr_u2449__u2021_/* $VF was: spr⑉‡ */(ashort);
      }

      short[] ashort3 = new short[ashort.length + ashort1.length];
      boolean flag = true;
      short[] ashort2 = ashort3;
      System.arraycopy(ashort, 0, ashort2, 0, ashort.length);
      System.arraycopy(ashort1, 0, ashort2, ashort.length, ashort1.length);
      return ashort2;
   }

   public static byte[] spr_u222D__u201D_/* $VF was: spr∭” */(byte[] abyte) {
      if (abyte == null) {
         return null;
      }

      int i = 0;
      int j;
      byte[] abyte2 = new byte[j = abyte.length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      while (--j >= 0) {
         b0 = abyte[i];
         i++;
         abyte1[j] = b0;
      }

      return abyte1;
   }

   public static void spr_u2018__u222D_/* $VF was: spr‘∭ */(boolean[] aboolean, boolean i) {
      Arrays.fill(aboolean, (boolean)i);
   }

   public static byte[] spr_u2326__u2021_/* $VF was: spr⌦‡ */(byte[] abyte, byte i) {
      if (abyte == null) {
         byte[] abyte2 = new byte[1];
         boolean flag = true;
         abyte2[0] = (byte)i;
         return abyte2;
      } else {
         int j;
         byte[] abyte3 = new byte[(j = abyte.length) + 1];
         boolean flag1 = true;
         byte[] abyte1 = abyte3;
         System.arraycopy(abyte, 0, abyte1, 0, j);
         abyte1[j] = (byte)i;
         return abyte1;
      }
   }

   public static void spr_u2594__u222C_/* $VF was: spr▔∬ */(byte[] abyte, byte[] abyte1) {
      int i = abyte.length - 1;

      int j;
      for (int k = j = 0; k <= i; k = j) {
         int l = j;
         byte b0 = abyte[i - j];
         j++;
         abyte1[l] = b0;
      }
   }

   public static int spr_u2020__u201D_/* $VF was: spr†” */(short[][][] ashort) {
      int i = 0;

      int j;
      for (int k = j = 0; k != ashort.length; k = j) {
         k = i * 257;
         short[][] ashort1 = ashort[j];
         j++;
         i = k + spr_u2242__u201D_/* $VF was: spr≂” */(ashort1);
      }

      return i;
   }

   public static boolean spr_u250D__u201D_/* $VF was: spr┍” */(long[] along, long[] along1) {
      return Arrays.equals(along, along1);
   }

   public static int spr_u2557__u201D_/* $VF was: spr╗” */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         return 0;
      }

      int k = j;
      int l = j + 1;

      while (--k >= 0) {
         int i1;
         l = (i1 = l * 257) ^ abyte[i + k];
      }

      return l;
   }

   public static char[] spr_u2580__u2046_/* $VF was: spr▀⁆ */(char[] achar) {
      return null == achar ? null : (char[])achar.clone();
   }

   public static void spr_u2557__u222C_/* $VF was: spr╗∬ */(byte[] abyte, int i, int j, byte k) {
      Arrays.fill(abyte, i, j, (byte)k);
   }

   public static char[] spr_u2500__u2021_/* $VF was: spr─‡ */(char[] achar, int i) {
      char[] achar2 = new char[i];
      boolean flag = true;
      char[] achar1 = achar2;
      System.arraycopy(achar, 0, achar1, 0, Math.min(achar.length, i));
      return achar1;
   }

   public static void spr_u25A8__u222C_/* $VF was: spr▨∬ */(boolean[] aboolean, int i, int j, boolean k) {
      Arrays.fill(aboolean, i, j, (boolean)k);
   }

   public static boolean spr_u250F__u222D_/* $VF was: spr┏∭ */(int[] aint) {
      return null == aint || aint.length < 1;
   }

   public static short[] spr_u2449__u2021_/* $VF was: spr⑉‡ */(short[] ashort) {
      return null == ashort ? null : (short[])ashort.clone();
   }

   public static void spr_u2519__u222D_/* $VF was: spr┙∭ */(short[] ashort, int i, int j, short k) {
      Arrays.fill(ashort, i, j, (short)k);
   }

   public static boolean spr_u215C__u222C_/* $VF was: spr⅜∬ */(char[] achar, char i) {
      int j;
      for (int k = j = 0; k < achar.length; k = ++j) {
         if (achar[j] == i) {
            return true;
         }
      }

      return false;
   }

   public static int spr_u06E9__u2021_/* $VF was: spr۩‡ */(byte[] abyte) {
      if (abyte == null) {
         return 0;
      }

      int i;
      int j = (i = abyte.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ abyte[i];
      }

      return j;
   }

   public static int[] spr_u3004__u201D_/* $VF was: spr〄” */(int[] aint, int i, int j) {
      int k;
      int[] aint2 = new int[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      int[] aint1 = aint2;
      System.arraycopy(aint, i, aint1, 0, Math.min(aint.length - i, k));
      return aint1;
   }

   public static int spr_u2023__u222C_/* $VF was: spr‣∬ */(long[] along) {
      if (along == null) {
         return 0;
      }

      int i;
      int j = (i = along.length) + 1;

      while (--i >= 0) {
         long k = along[i];
         int l;
         j = ((l = j * 257) ^ (int)k) * 257 ^ (int)(k >>> 32);
      }

      return j;
   }

   public static BigInteger[] spr_u2544__u201D_/* $VF was: spr╄” */(BigInteger[] abiginteger, int i, int j) {
      int k;
      BigInteger[] abiginteger2 = new BigInteger[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;
      System.arraycopy(abiginteger, i, abiginteger1, 0, Math.min(abiginteger.length - i, k));
      return abiginteger1;
   }

   public static boolean[] spr_u2501__u222D_/* $VF was: spr━∭ */(boolean[] aboolean) {
      return null == aboolean ? null : (boolean[])aboolean.clone();
   }

   public static char[] spr_u00A9__u222D_/* $VF was: spr©∭ */(char[] achar, int i, int j) {
      int k;
      char[] achar2 = new char[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      char[] achar1 = achar2;
      System.arraycopy(achar, i, achar1, 0, Math.min(achar.length - i, k));
      return achar1;
   }

   public static byte[] spr_u2592__u201D_/* $VF was: spr▒” */(byte[] abyte) {
      return null == abyte ? null : (byte[])abyte.clone();
   }

   public static boolean spr_u258D__u222C_/* $VF was: spr▍∬ */(byte[] abyte, int i, int j) {
      byte b0 = 0;

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = i + k;
         k++;
         b0 |= abyte[i1];
      }

      return b0 == 0;
   }

   public static int[] spr_u2538__u222C_/* $VF was: spr┸∬ */(int[] aint) {
      if (aint == null) {
         return null;
      }

      int i = 0;
      int j;
      int[] aint2 = new int[j = aint.length];
      int k = 1;
      int[] aint1 = aint2;

      while (--j >= 0) {
         k = aint[i];
         i++;
         aint1[j] = k;
      }

      return aint1;
   }

   public static int spr_u3180__u222C_/* $VF was: sprㆀ∬ */(byte[] abyte, byte[] abyte1) {
      if (abyte == abyte1) {
         return 0;
      }

      if (abyte == null) {
         return -1;
      }

      if (abyte1 == null) {
         return 1;
      }

      int i = Math.min(abyte.length, abyte1.length);

      int j;
      for (int i1 = j = 0; i1 < i; i1 = ++j) {
         int k = abyte[j] & 255;
         int l = abyte1[j] & 255;
         if (k < l) {
            return -1;
         }

         if (k > l) {
            return 1;
         }
      }

      if (abyte.length < abyte1.length) {
         return -1;
      } else {
         return abyte.length > abyte1.length ? 1 : 0;
      }
   }

   public static int[] spr_u3181__u201D_/* $VF was: sprㆁ” */(int[] aint, int[] aint1) {
      if (null == aint) {
         return spr_u2247__u2021_/* $VF was: spr≇‡ */(aint1);
      }

      if (null == aint1) {
         return spr_u2247__u2021_/* $VF was: spr≇‡ */(aint);
      }

      int[] aint3 = new int[aint.length + aint1.length];
      boolean flag = true;
      int[] aint2 = aint3;
      System.arraycopy(aint, 0, aint2, 0, aint.length);
      System.arraycopy(aint1, 0, aint2, aint.length, aint1.length);
      return aint2;
   }

   public static byte[] spr_u2551__u2046_/* $VF was: spr║⁆ */(byte[][] abyte) {
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 != abyte.length; j1 = j) {
         byte[] abyte4 = abyte[j];
         j++;
         i += abyte4.length;
      }

      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int k = 0;

      int l;
      for (int i1 = l = 0; i1 != abyte.length; i1 = l) {
         System.arraycopy(abyte[l], 0, abyte1, k, abyte[l].length);
         byte[] abyte3 = abyte[l];
         l++;
         k += abyte3.length;
      }

      return abyte1;
   }

   public static void spr_u25A4__u201D_/* $VF was: spr▤” */(char[] achar, char i) {
      Arrays.fill(achar, (char)i);
   }

   public static boolean spr_u232C__u222D_/* $VF was: spr⌬∭ */(Object[] aobject) {
      if (null == aobject) {
         return true;
      }

      int i = aobject.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (null == aobject[j]) {
            return true;
         }
      }

      return false;
   }

   public static int[] spr_u21C6__u2021_/* $VF was: spr⇆‡ */(int[] aint, int i) {
      if (aint == null) {
         int[] aint2 = new int[1];
         boolean flag = true;
         aint2[0] = i;
         return aint2;
      } else {
         int j;
         int[] aint3 = new int[(j = aint.length) + 1];
         boolean flag1 = true;
         int[] aint1 = aint3;
         System.arraycopy(aint, 0, aint1, 1, j);
         aint1[0] = i;
         return aint1;
      }
   }

   public static byte[] spr_u2023__u201D_/* $VF was: spr‣” */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, Math.min(abyte.length, i));
      return abyte1;
   }

   public static boolean spr_u2020__u222D_/* $VF was: spr†∭ */(byte[] abyte, byte i) {
      int j;
      for (int k = j = 0; k < abyte.length; k = ++j) {
         if (abyte[j] == i) {
            return true;
         }
      }

      return false;
   }

   private static int spr_u253D__u201D_(int arg0, int arg1) {
      int var2;
      if ((var2 = arg1 - arg0) < 0) {
         StringBuffer var3;
         (var3 = new StringBuffer(arg0)).append(sprisda.spr_u2156__u201C_("YpY")).append(arg1);
         throw new IllegalArgumentException(var3.toString());
      } else {
         return var2;
      }
   }
}
