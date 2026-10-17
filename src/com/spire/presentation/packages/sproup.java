package com.spire.presentation.packages;

@sprtea
public class sproup {
   public static byte spr_u2526__u2523_/* $VF was: spr┦┣ */(byte i) {
      return (byte)(((i & 0xFF) * 2050L & 139536L | (i & 0xFF) * 32800L & 558144L) * 65793L >> 16);
   }

   public static int spr_u2522__u252B_/* $VF was: spr┢┫ */(int i, int j) {
      return i ^ j;
   }

   public static boolean spr_u203C__u252B_/* $VF was: spr‼┫ */(int i, int j) {
      return (i & 65535 & j & 65535) != 0;
   }

   public static int spr_u251F__u2523_/* $VF was: spr┟┣ */(int i) {
      int j = 1431655765;
      int k = 858993459;
      int l = 252645135;
      int i1 = 16711935;
      char c0 = '\uffff';
      int j1;
      int k1;
      int l1;
      int i2;
      return ((i2 = ((l1 = ((k1 = ((j1 = (i & j) + (i >> 1 & j)) & k) + (j1 >> 2 & k)) & l) + (k1 >> 4 & l)) & i1) + (l1 >> 8 & i1)) & c0) + (i2 >> 16 & c0);
   }

   public static int spr_u2158__u2523_/* $VF was: spr⅘┣ */(int i) {
      return spr_u250E__u252B_/* $VF was: spr┎┫ */(i);
   }

   public static long spr_u222D__u252B_/* $VF was: spr∭┫ */(long i) {
      return (i & 4294967295L & 255L) << 24 | (i & 4294967295L & 65280L) << 8 | (i & 4294967295L & 16711680L) >> 8 | (i & 4294967295L & 4278190080L) >> 24;
   }

   public static boolean spr_u2502__u2523_/* $VF was: spr│┣ */(long i, long j) {
      return (i & 4294967295L & j & 4294967295L) != 0L;
   }

   public static long spr_u250D__u252B_/* $VF was: spr┍┫ */(long i) {
      return (i & 255L) << 56
         | (i & 65280L) << 40
         | (i & 16711680L) << 24
         | (i & 4278190080L) << 8
         | (i & 1095216660480L) >> 8
         | (i & 280375465082880L) >> 24
         | (i & 71776119061217280L) >> 40
         | i >> 56 & 255L;
   }

   public static int spr_u2503__u2523_/* $VF was: spr┃┣ */(int i, int j) {
      return i & (1 << j) - 1;
   }

   @sprtea
   public static int spr_u2587__u2523_/* $VF was: spr▇┣ */(int i, int j, int k, int l) {
      int i1;
      return (i1 = i & ~j) + (l << k & j);
   }

   public static int spr_u2555__u252B_/* $VF was: spr╕┫ */(int i) {
      return (i & 65535 & 0xFF) << 8 | (i & 65535 & 0xFF00) >> 8;
   }

   public static short spr_u2122__u252B_/* $VF was: spr™┫ */(short i) {
      return (short)(spr_u2555__u252B_/* $VF was: spr╕┫ */(i) & 65535);
   }

   public static int spr_u3028__u2523_/* $VF was: spr〨┣ */(int i, int j, boolean k) {
      return k ? i | j : i & ~j;
   }

   @sprtea
   public static long spr_u257C__u2523_/* $VF was: spr╼┣ */(long i, int j, int k) {
      long l;
      return ((l = i & ~j) & 4294967295L) + (k & j & 4294967295L);
   }

   public static int spr_u2501__u2523_/* $VF was: spr━┣ */(int i) {
      return (int)(spr_u222D__u252B_/* $VF was: spr∭┫ */(i) & 4294967295L);
   }

   @sprtea
   public static int spr_u2546__u2523_/* $VF was: spr╆┣ */(int i, int j, int k) {
      int l;
      return (l = i & ~j) + (k & j);
   }

   public static boolean spr_u2449__u252B_/* $VF was: spr⑉┫ */(int i, int j) {
      return (i & j) != 0;
   }

   public static boolean spr_u2557__u2523_/* $VF was: spr╗┣ */(byte i, byte j) {
      return (i & 0xFF & j & 0xFF) != 0;
   }

   public static boolean[] spr_u250F__u2523_/* $VF was: spr┏┣ */(byte i) {
      boolean[] aboolean1 = new boolean[8];
      boolean flag = true;
      boolean[] aboolean = aboolean1;

      int j;
      for (int k = j = 0; k < aboolean.length; k = ++j) {
         aboolean[j] = (i & 0xFF & 1 << j) != 0;
      }

      return aboolean;
   }

   public static int spr_u252A__u2523_/* $VF was: spr┪┣ */(long i) {
      long j = 6148914691236517205L;
      long k = 3689348814741910323L;
      long l = 1085102592571150095L;
      long i1 = 71777214294589695L;
      long j1 = 281470681808895L;
      long k1 = 4294967295L;
      long l1;
      long i2;
      long j2;
      long k2;
      long l2;
      return (int)(
         (
               (
                     l2 = ((k2 = ((j2 = ((i2 = ((l1 = (i & j) + (i >> 1 & j)) & k) + (l1 >> 2 & k)) & l) + (i2 >> 4 & l)) & i1) + (j2 >> 8 & i1)) & j1)
                        + (k2 >> 16 & j1)
                  )
                  & k1
            )
            + (l2 >> 32 & k1)
      );
   }

   public static int spr_u250E__u252B_/* $VF was: spr┎┫ */(long i) {
      long j = 2147483648L;
      int k = 32;

      for (long l = i; (l & 4294967295L & j & 4294967295L) == 0L && k > 1; l = i) {
         l = j & 4294967295L;
         k--;
         j = l >> 1;
      }

      return k;
   }
}
