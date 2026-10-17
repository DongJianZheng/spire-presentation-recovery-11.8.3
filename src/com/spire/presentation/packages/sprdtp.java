package com.spire.presentation.packages;

import java.nio.charset.Charset;

public final class sprdtp {
   public static final Charset spr_u2031_ = Charset.forName("UTF-8");

   public static short spr_u258D__u2536_/* $VF was: spr▍┶ */(short i) {
      int j;
      return (short)(((j = i & 65535) & 0xFF00) >>> 8 | (j & 0xFF) << 8);
   }

   public static boolean spr_u2504__u2536_/* $VF was: spr┄┶ */(byte[] abyte, int i, byte[] abyte1, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         if (abyte[l + i] != abyte1[l + j]) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u2528__u252B_/* $VF was: spr┨┫ */(int i) {
      return (i & 0xFF000000) >>> 24 | (i & 0xFF0000) >>> 8 | (i & 0xFF00) << 8 | (i & 0xFF) << 24;
   }

   public static void spr_u232D__u252B_/* $VF was: spr⌭┫ */(long i, long j, long k) {
      if ((j | k) < 0L || j > i || i - j < k) {
         String s = spruns.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010&\u0019*^j\u0010o\f)\u0005<\u0006;^j\u0010o\u00016\u0017*  \u0016!\u0017rF<");
         Object[] aobject = new Object[3];
         boolean flag = true;
         aobject[0] = i;
         aobject[1] = j;
         aobject[2] = k;
         throw new ArrayIndexOutOfBoundsException(String.format(s, aobject));
      }
   }

   public static void spr_u2505__u252B_(java.lang.Throwable arg0) {
      com.spire.presentation.packages.sprdtp.spr_u2509__u2536_((java.lang.Throwable)(arg0));
      return;
   }

   public static long spr_u2553__u2523_/* $VF was: spr╓┣ */(long i) {
      return (i & -72057594037927936L) >>> 56
         | (i & 71776119061217280L) >>> 40
         | (i & 280375465082880L) >>> 24
         | (i & 1095216660480L) >>> 8
         | (i & 4278190080L) << 8
         | (i & 16711680L) << 24
         | (i & 65280L) << 40
         | (i & 255L) << 56;
   }


    private static <T extends java.lang.Throwable> void spr_u2509__u2536_(java.lang.Throwable arg0) throws T {
      throw (T)(arg0);
   }


   private sprdtp() {
      super();
      return;
   }
}
