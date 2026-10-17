package com.spire.presentation.packages;

import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public final class sprgtja extends spryhea<sprgtja> implements Comparable<sprgtja>, sprlda {
   private static String[] spr_u250A_;
   public char[] spr_u250B_;
   public static final sprgtja spr_u250C_ = new sprgtja(3155378975999999999L, 0L);
   private static final long spr_u2506_ = 36000000000L;
   private static final int spr_u250D_ = 86400000;
   private static final double spr_u2511_ = 2958466.0;
   private static final long spr_u2510_ = 4611686018427387903L;
   private static final int spr_u244A_ = 3652059;
   private static final long spr_u222F_ = 504911232000000000L;
   private static String[] spr_u2242_;
   public static final long spr_u21AE_ = 10000L;
   public static final long spr_u2247_ = 3155378975999999999L;
   private Locale spr_u222D_;
   private static final int spr_u21A1_ = 0;
   private static final long spr_u2328_ = 31241376000000000L;
   private static String[] spr_u232E_;
   private static final long spr_u222B_ = 4611686018427387904L;
   private static final int spr_u21C6_ = 1461;
   private static final long spr_u06E9_ = 600000000L;
   private static final long spr_u233A_ = 10000L;
   private static final int spr_u222C_ = 60000;
   private static final int spr_u2326_ = 365;
   private static final long spr_u2243_ = Long.MIN_VALUE;
   private static String[] spr_u2327_;
   private static final int spr_u232B_ = 1;
   private static final long spr_u2339_ = 10000000L;
   private static final String spr_u21A0_ = "dateData";
   private static final long spr_u233B_ = 864000000000L;
   private static final long spr_u224C_ = -4611686018427387904L;
   public static final long spr_u232D_ = -62135769599766L - TimeZone.getDefault().getOffset(sprgtja.spr_u232D_);
   private static final int[] spr_u222E_;
   private static String[] spr_u232C_;
   private static String[] spr_u224B_;
   private static final int spr_uFE34_ = 3;
   public static final sprgtja spr_u2042_ = new sprgtja(0L, 0L);
   private static final int spr_u2030_ = 36524;
   private static final int spr_uFE3C_ = 2;
   private long spr_u2023_;
   private static final long spr_u2013_ = 4611686018427387904L;
   public static final long spr_uFEFF__u2014_ = 0L;
   private static String[] spr_u00AC_;
   private static final long spr_uFE3B_ = Long.MIN_VALUE;
   private static final int spr_u203B_ = 3600000;
   private static final int spr_u00A7_ = 146097;
   private static final double spr_u2046_ = -657435.0;
   private static final int spr_u2122_ = 693593;
   public static final long spr_u2021_ = 11644473600000L;
   private static final long spr_u2022_ = 0L;
   private static final int spr_u00AE_ = 62;
   private static final int spr_u00A9_ = 1000;
   private static final int spr_u2019_ = 584388;
   private static final String spr_u00B6_ = "ticks";
   private static final int[] spr_u201C_;
   private static final long spr_u2018_ = 599264352000000000L;
   private static final String spr_u2020_ = "String was not recognized as a valid DateTime.";
   public static final long spr_u2026_ = 62135596800000L;
   private static final long spr_u203C_ = -4611686018427387904L;
   private static String[] spr_u201D_;
   private static final long spr_u2031_ = 315537897600000L;
   private static final boolean spr_u21C7_ = false;

   @Override
   public void spr_uFEFF__u2014__u252F_(sprgtja value) {
      value.spr_u2023_ = this.spr_u2023_;
      value.spr_u222D_ = this.spr_u222D_;
      value.spr_u250B_ = this.spr_u250B_ == null ? null : this.spr_u250B_.clone();
   }

      private long spr_u203C__u2440__uFEFF__u2014_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u2023_;
      long recoveredValue1 = (recoveredValue0 & 4611686018427387903L);
      return (long)(recoveredValue1);
   }


      private long spr_u322F__u20E0__u233E__uFEFF__u2014_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u2023_;
      long recoveredValue1 = (recoveredValue0 & -4611686018427387904L);
      return (long)(recoveredValue1);
   }


      private com.spire.presentation.packages.sprgtja spr_u2159__u233E__uFEFF__u2014_(double arg0, int arg1) {
      double recoveredValue0 = (double)(arg1);
      double recoveredValue1 = (arg0 * recoveredValue0);
      long recoveredValue2 = (long)(recoveredValue1);
      long recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue2 > -315537897600000L ? 1 : recoveredValue2 == -315537897600000L ? 0 : -1);
      if (recoveredValue4 <= 0) {
         com.spire.presentation.packages.sprawja recoveredValue7 = new com.spire.presentation.packages.sprawja((java.lang.String)(("value")));
         throw recoveredValue7;
      } else {
         int recoveredValue8 = (recoveredValue3 > 315537897600000L ? 1 : recoveredValue3 == 315537897600000L ? 0 : -1);
         if (!(recoveredValue8 < 0)) {
            com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)(("value")));
            throw recoveredValue11;
         }
         double recoveredValue12 = (double)(arg1);
         double recoveredValue13 = (arg0 * recoveredValue12);
         double recoveredValue14 = (recoveredValue13 * 10000.0D);
         long recoveredValue15 = (long)(recoveredValue14);
         com.spire.presentation.packages.sprgtja recoveredValue16 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u2030__u2444__uFEFF__u2014_((long)(recoveredValue15));
         return (com.spire.presentation.packages.sprgtja)(recoveredValue16);
      }
   }


   @Override
   public int compareTo(sprgtja value) {
      return Long.compare(this.spr_u203C__u2440__uFEFF__u2014_(), value.spr_u203C__u2440__uFEFF__u2014_());
   }

      private long spr_u2476__u2440__uFEFF__u2014_() {
      long recoveredValue0 = this.spr_u203C__u2440__uFEFF__u2014_();
      double recoveredValue1 = (double)(recoveredValue0);
      double recoveredValue2 = (recoveredValue1 / 10000.0D);
      double recoveredValue3 = (recoveredValue2 - 62135596800000.0D);
      double recoveredValue4 = recoveredValue3;
      java.util.TimeZone recoveredValue5 = java.util.TimeZone.getDefault();
      long recoveredValue6 = (long)(recoveredValue4);
      int recoveredValue7 = ((java.util.TimeZone)(recoveredValue5)).getOffset((long)(recoveredValue6));
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = recoveredValue8;
      double recoveredValue10 = (62135596800000.0D + recoveredValue4);
      double recoveredValue11 = (recoveredValue10 - recoveredValue9);
      double recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue11 < 0.0D ? -1 : recoveredValue11 == 0.0D ? 0 : 1);
      if (recoveredValue13 >= 0) {
         double recoveredValue14 = (recoveredValue12 * 10000.0D);
         long recoveredValue15 = (long)(recoveredValue14);
         return (long)(recoveredValue15);
      } else {
         double recoveredValue16 = 0.0D;
         double recoveredValue17 = (recoveredValue16 * 10000.0D);
         long recoveredValue18 = (long)(recoveredValue17);
         return (long)(recoveredValue18);
      }
   }


      private static java.lang.String[] spr_u215B__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprmeja arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprmeja)(arg0)).spr_u203B__u232C__uFEFF__u2014_();
      int recoveredValue1 = ((java.lang.String)(recoveredValue0)).indexOf((int)(100));
      int recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprmeja)(arg0)).spr_u203B__u232C__uFEFF__u2014_();
      int recoveredValue4 = ((java.lang.String)(recoveredValue3)).indexOf((int)(77));
      int recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprmeja)(arg0)).spr_u203B__u232C__uFEFF__u2014_();
      int recoveredValue7 = ((java.lang.String)(recoveredValue6)).indexOf((int)(121));
      int recoveredValue8 = recoveredValue7;
      if (recoveredValue2 == -1) {
         java.lang.String[] recoveredValue9 = com.spire.presentation.packages.sprgtja.spr_u232C_;
         return (java.lang.String[])(recoveredValue9);
      } else {
         if (recoveredValue5 == -1) {
            java.lang.String[] recoveredValue10 = com.spire.presentation.packages.sprgtja.spr_u232C_;
            return (java.lang.String[])(recoveredValue10);
         } else {
            if (!(recoveredValue8 != -1)) {
               java.lang.String[] recoveredValue11 = com.spire.presentation.packages.sprgtja.spr_u232C_;
               return (java.lang.String[])(recoveredValue11);
            }
            if (!(recoveredValue8 >= recoveredValue5)) {
               if (!(recoveredValue5 >= recoveredValue2)) {
                  java.lang.String[] recoveredValue12 = com.spire.presentation.packages.sprgtja.spr_u232E_;
                  return (java.lang.String[])(recoveredValue12);
               }
               if (!(recoveredValue8 >= recoveredValue2)) {
                  java.lang.String[] recoveredValue13 = com.spire.presentation.packages.sprgtja.spr_u00AC_;
                  return (java.lang.String[])(recoveredValue13);
               }
               java.lang.String[] recoveredValue14 = com.spire.presentation.packages.sprgtja.spr_u232C_;
               return (java.lang.String[])(recoveredValue14);
            }
            if (!(recoveredValue2 >= recoveredValue5)) {
               java.lang.String[] recoveredValue15 = com.spire.presentation.packages.sprgtja.spr_u250A_;
               return (java.lang.String[])(recoveredValue15);
            }
            if (!(recoveredValue2 >= recoveredValue8)) {
               java.lang.String[] recoveredValue16 = com.spire.presentation.packages.sprgtja.spr_u2327_;
               return (java.lang.String[])(recoveredValue16);
            }
            java.lang.String[] recoveredValue17 = com.spire.presentation.packages.sprgtja.spr_u232C_;
            return (java.lang.String[])(recoveredValue17);
         }
      }
   }


      private java.lang.String[] spr_u21A1__u2440__uFEFF__u2014_(char arg0, com.spire.presentation.packages.sprmeja arg1) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      switch ((int)(arg0)) {
         case 68: case 70: case 71: case 77: case 84: case 89: case 100: case 102: case 103: case 109: case 116: case 121: {
         java.lang.Object recoveredValue2 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
         java.lang.Object recoveredValue3 = (java.lang.Object)((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprmeja recoveredValue4 = (com.spire.presentation.packages.sprmeja)(arg1);
         looprecoveredValue5: while (true) {
            if (0 != 0) {
               java.lang.Object recoveredValue6 = (java.lang.Object)((java.lang.Object)(recoveredValue2));
               java.lang.Object recoveredValue7 = (java.lang.Object)((java.lang.Object)(recoveredValue3));
               com.spire.presentation.packages.sprmeja recoveredValue8 = (com.spire.presentation.packages.sprmeja)(recoveredValue4);
               recoveredValue2 = recoveredValue6;
               recoveredValue3 = recoveredValue7;
               recoveredValue4 = recoveredValue8;
               continue looprecoveredValue5;
            } else {
               java.lang.String[] recoveredValue9 = ((com.spire.presentation.packages.sprmeja)(recoveredValue4)).spr_u2525__u232B__uFEFF__u2014_((char)(arg0));
               java.lang.String[] recoveredValue10 = recoveredValue9;
               int recoveredValue11 = recoveredValue9.length;
               java.lang.String[] recoveredValue12 = new java.lang.String[recoveredValue11];
               java.lang.String[] recoveredValue13 = recoveredValue12;
               int recoveredValue14 = 0;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  int recoveredValue18 = recoveredValue10.length;
                  if (recoveredValue16 >= recoveredValue18) {
                     return (java.lang.String[])(recoveredValue13);
                  } else {
                     java.lang.String recoveredValue19 = recoveredValue10[recoveredValue15];
                     java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue19), (com.spire.presentation.packages.sprcta)(arg1));
                     int recoveredValue21 = recoveredValue15 + (1);
                     ((java.lang.Object[])(recoveredValue13))[recoveredValue15] = recoveredValue20;
                     int recoveredValue22 = (int)(recoveredValue21);
                     int recoveredValue23 = (int)(recoveredValue21);
                     recoveredValue15 = recoveredValue22;
                     recoveredValue16 = recoveredValue23;
                     continue looprecoveredValue17;
                  }
               }
            }
         }
         }
         case 69: case 72: case 73: case 74: case 75: case 76: case 78: case 80: case 81: case 83: case 86: case 87: case 88: case 90: case 91: case 92: case 93: case 94: case 95: case 96: case 97: case 98: case 99: case 101: case 104: case 105: case 106: case 107: case 108: case 110: case 112: case 113: case 118: case 119: case 120: default: {
         com.spire.presentation.packages.sprrpha recoveredValue25 = new com.spire.presentation.packages.sprrpha();
         throw recoveredValue25;
         }
         case 79: case 111: case 115: case 117: {
         java.lang.String[] recoveredValue26 = new java.lang.String[1];
         char[] recoveredValue28;
         java.lang.String recoveredValue29 = new java.lang.String((switch (0) { default -> {
            recoveredValue28 = new char[1];
            recoveredValue28[0] = arg0;
            yield (char[])(recoveredValue28);
         } }));
         java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue29), (com.spire.presentation.packages.sprcta)(arg1));
         ((java.lang.Object[])(recoveredValue26))[0] = recoveredValue30;
         return (java.lang.String[])(recoveredValue26);
         }
         case 82: case 114: {
         java.lang.String[] recoveredValue31 = new java.lang.String[1];
         char[] recoveredValue33;
         java.lang.String recoveredValue34 = new java.lang.String((switch (0) { default -> {
            recoveredValue33 = new char[1];
            recoveredValue33[0] = arg0;
            yield (char[])(recoveredValue33);
         } }));
         com.spire.presentation.packages.sprmeja recoveredValue35 = com.spire.presentation.packages.sprmeja.spr_u2550__u232C__uFEFF__u2014_();
         java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue34), (com.spire.presentation.packages.sprcta)(recoveredValue35));
         ((java.lang.Object[])(recoveredValue31))[0] = recoveredValue36;
         return (java.lang.String[])(recoveredValue31);
         }
         case 85: {
         com.spire.presentation.packages.sprgtja recoveredValue37 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u25A5__u2440__uFEFF__u2014_();
         com.spire.presentation.packages.sprgtja recoveredValue38 = recoveredValue37;
         java.lang.String[] recoveredValue39 = ((com.spire.presentation.packages.sprmeja)(arg1)).spr_u2525__u232B__uFEFF__u2014_((char)(arg0));
         java.lang.String[] recoveredValue40 = recoveredValue39;
         int recoveredValue41 = recoveredValue39.length;
         java.lang.String[] recoveredValue42 = new java.lang.String[recoveredValue41];
         java.lang.String[] recoveredValue43 = recoveredValue42;
         int recoveredValue44 = 0;
         int recoveredValue45 = (int)(recoveredValue44);
         int recoveredValue46 = (int)(0);
         looprecoveredValue47: while (true) {
            int recoveredValue48 = recoveredValue40.length;
            if (recoveredValue46 >= recoveredValue48) {
               return (java.lang.String[])(recoveredValue43);
            } else {
               java.lang.String recoveredValue49 = recoveredValue40[recoveredValue45];
               java.lang.String recoveredValue50 = ((com.spire.presentation.packages.sprgtja)(recoveredValue38)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue49), (com.spire.presentation.packages.sprcta)(arg1));
               int recoveredValue51 = recoveredValue45 + (1);
               ((java.lang.Object[])(recoveredValue43))[recoveredValue45] = recoveredValue50;
               int recoveredValue52 = (int)(recoveredValue51);
               int recoveredValue53 = (int)(recoveredValue51);
               recoveredValue45 = recoveredValue52;
               recoveredValue46 = recoveredValue53;
               continue looprecoveredValue47;
            }
         }
         }
      }
   }

      private java.lang.String[] spr_u2507__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprmeja arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         char[] recoveredValue7 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u250B_;
         int recoveredValue8 = recoveredValue7.length;
         if (recoveredValue5 >= recoveredValue8) {
            java.lang.Class recoveredValue9 = java.lang.String.class;
            com.spire.presentation.packages.sprvfia recoveredValue10 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue9));
            com.spire.presentation.packages.sprvvja recoveredValue11 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue10));
            java.lang.Object recoveredValue12 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue11));
            java.lang.String[] recoveredValue13 = (java.lang.String[])((java.lang.Object)(recoveredValue12));
            java.lang.String[] recoveredValue14 = (java.lang.String[])((java.lang.Object)(recoveredValue13));
            return (java.lang.String[])(recoveredValue14);
         } else {
            char[] recoveredValue15 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u250B_;
            char recoveredValue16 = recoveredValue15[recoveredValue4];
            java.lang.String[] recoveredValue17 = this.spr_u21A1__u2440__uFEFF__u2014_((char)(recoveredValue16), (com.spire.presentation.packages.sprmeja)(arg0));
            java.lang.String[] recoveredValue18 = recoveredValue17;
            int recoveredValue19 = 0;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(0);
            looprecoveredValue22: while (true) {
               int recoveredValue23 = recoveredValue18.length;
               if (recoveredValue21 >= recoveredValue23) {
                  int recoveredValue24 = recoveredValue4 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue4 = recoveredValue25;
                  recoveredValue5 = recoveredValue26;
                  continue looprecoveredValue6;
               } else {
                  int recoveredValue27 = recoveredValue20 + (1);
                  java.lang.String recoveredValue28 = recoveredValue18[recoveredValue20];
                  int recoveredValue29 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue28));
                  int recoveredValue30 = (int)(recoveredValue27);
                  int recoveredValue31 = (int)(recoveredValue27);
                  recoveredValue20 = recoveredValue30;
                  recoveredValue21 = recoveredValue31;
                  continue looprecoveredValue22;
               }
            }
         }
      }
   }

      private static void spr_u2013__u2440__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = (arg0 & 128);
      if (recoveredValue0 == 0) {
         int recoveredValue1 = (arg0 & 64);
         if (recoveredValue1 == 0) {
            return;
         } else {
            int recoveredValue2 = (arg0 & 32);
            if (!(recoveredValue2 == 0)) {
               com.spire.presentation.packages.sprquha recoveredValue7 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("Hcy+XjhnHbqnO\u007fegyx<}}gino+]xo~qnPd\u007fjp+}ex+]xo~qnIeu}yyojp+\u007fjres\u007f<iy+ixyo<\u007fsly\u007ftnn%"))))), (java.lang.String)(("style")));
               throw recoveredValue7;
            }
            return;
         }
      } else {
         int recoveredValue8 = (arg0 & 16);
         if (recoveredValue8 != 0) {
            com.spire.presentation.packages.sprquha recoveredValue13 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\b>9v\u00187(3\b?13\u000f\"%:9%| =:)3|\u00043#22($5&\u0017?22|5=829(v>3|#/38v+?(>|\"43| =:)3/v\u001d%/#13\u00109?70z|\u0017/3.%=:|9.v\u001d26#/\"\b9\t85 9$/70x"))))), (java.lang.String)(("style")));
            throw recoveredValue13;
         } else {
            int recoveredValue14 = (arg0 & 32);
            if (recoveredValue14 != 0) {
               com.spire.presentation.packages.sprquha recoveredValue19 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\b>9v\u00187(3\b?13\u000f\"%:9%| =:)3|\u00043#22($5&\u0017?22|5=829(v>3|#/38v+?(>|\"43| =:)3/v\u001d%/#13\u00109?70z|\u0017/3.%=:|9.v\u001d26#/\"\b9\t85 9$/70x"))))), (java.lang.String)(("style")));
               throw recoveredValue19;
            } else {
               int recoveredValue20 = (arg0 & 64);
               if (!(recoveredValue20 == 0)) {
                  com.spire.presentation.packages.sprquha recoveredValue25 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\b>9v\u00187(3\b?13\u000f\"%:9%| =:)3|\u00043#22($5&\u0017?22|5=829(v>3|#/38v+?(>|\"43| =:)3/v\u001d%/#13\u00109?70z|\u0017/3.%=:|9.v\u001d26#/\"\b9\t85 9$/70x"))))), (java.lang.String)(("style")));
                  throw recoveredValue25;
               }
               int recoveredValue26 = (arg0 & 64);
               if (recoveredValue26 == 0) {
                  return;
               } else {
                  int recoveredValue27 = (arg0 & 32);
                  if (!(recoveredValue27 == 0)) {
                     com.spire.presentation.packages.sprquha recoveredValue32 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("Hcy+XjhnHbqnO\u007fegyx<}}gino+]xo~qnPd\u007fjp+}ex+]xo~qnIeu}yyojp+\u007fjres\u007f<iy+ixyo<\u007fsly\u007ftnn%"))))), (java.lang.String)(("style")));
                     throw recoveredValue32;
                  }
                  return;
               }
            }
         }
      }
   }


      private static long spr_u2243__u2440__uFEFF__u2014_(int arg0, int arg1, int arg2) {
      if (arg0 < 1) {
         com.spire.presentation.packages.sprawja recoveredValue3 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("En}y0+Qdr\u007ft'<jro<O}r<{}y}fy\u007fyyo+xnohnb~n<jr+ie1yy{nnonr\u007f}ipn<O}\u007fy_ufy%"))))));
         throw recoveredValue3;
      } else {
         if (arg0 > 9999) {
            com.spire.presentation.packages.sprawja recoveredValue7 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("En}y0+Qdr\u007ft'<jro<O}r<{}y}fy\u007fyyo+xnohnb~n<jr+ie1yy{nnonr\u007f}ipn<O}\u007fy_ufy%"))))));
            throw recoveredValue7;
         } else {
            if (arg1 < 1) {
               com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("En}y0+Qdr\u007ft'<jro<O}r<{}y}fy\u007fyyo+xnohnb~n<jr+ie1yy{nnonr\u007f}ipn<O}\u007fy_ufy%"))))));
               throw recoveredValue11;
            } else {
               if (arg1 > 12) {
                  com.spire.presentation.packages.sprawja recoveredValue15 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("En}y0+Qdr\u007ft'<jro<O}r<{}y}fy\u007fyyo+xnohnb~n<jr+ie1yy{nnonr\u007f}ipn<O}\u007fy_ufy%"))))));
                  throw recoveredValue15;
               } else {
                  boolean recoveredValue16 = com.spire.presentation.packages.sprgtja.spr_u21C7__u2326__uFEFF__u2014_((int)(arg0));
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     int[] recoveredValue17 = com.spire.presentation.packages.sprgtja.spr_u222E_;
                     int[] recoveredValue18 = recoveredValue17;
                     if (arg2 < 1) {
                        com.spire.presentation.packages.sprawja recoveredValue22 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("En}y0+Qdr\u007ft'<jro<O}r<{}y}fy\u007fyyo+xnohnb~n<jr+ie1yy{nnonr\u007f}ipn<O}\u007fy_ufy%"))))));
                        throw recoveredValue22;
                     } else {
                        int recoveredValue23 = recoveredValue18[arg1];
                        int recoveredValue24 = (arg1 - 1);
                        int recoveredValue25 = recoveredValue18[recoveredValue24];
                        int recoveredValue26 = (recoveredValue23 - recoveredValue25);
                        if (!(arg2 > recoveredValue26)) {
                           int recoveredValue27 = (arg0 - 1);
                           int recoveredValue28 = recoveredValue27;
                           int recoveredValue29 = (recoveredValue27 * 365);
                           int recoveredValue30 = (recoveredValue28 / 4);
                           int recoveredValue31 = (recoveredValue29 + recoveredValue30);
                           int recoveredValue32 = (recoveredValue28 / 100);
                           int recoveredValue33 = (recoveredValue31 - recoveredValue32);
                           int recoveredValue34 = (recoveredValue28 / 400);
                           int recoveredValue35 = (recoveredValue33 + recoveredValue34);
                           int recoveredValue36 = (arg1 - 1);
                           int recoveredValue37 = recoveredValue18[recoveredValue36];
                           int recoveredValue38 = (recoveredValue35 + recoveredValue37);
                           int recoveredValue39 = (recoveredValue38 + arg2);
                           int recoveredValue40 = (recoveredValue39 - 1);
                           long recoveredValue41 = (long)(recoveredValue40);
                           long recoveredValue42 = (recoveredValue41 * 864000000000L);
                           return (long)(recoveredValue42);
                        }
                        com.spire.presentation.packages.sprawja recoveredValue46 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("En}y0+Qdr\u007ft'<jro<O}r<{}y}fy\u007fyyo+xnohnb~n<jr+ie1yy{nnonr\u007f}ipn<O}\u007fy_ufy%"))))));
                        throw recoveredValue46;
                     }
                  } else {
                     int[] recoveredValue47 = com.spire.presentation.packages.sprgtja.spr_u201C_;
                     int[] recoveredValue48 = recoveredValue47;
                     if (arg2 < 1) {
                        com.spire.presentation.packages.sprawja recoveredValue52 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("En}y0+Qdr\u007ft'<jro<O}r<{}y}fy\u007fyyo+xnohnb~n<jr+ie1yy{nnonr\u007f}ipn<O}\u007fy_ufy%"))))));
                        throw recoveredValue52;
                     } else {
                        int recoveredValue53 = recoveredValue48[arg1];
                        int recoveredValue54 = (arg1 - 1);
                        int recoveredValue55 = recoveredValue48[recoveredValue54];
                        int recoveredValue56 = (recoveredValue53 - recoveredValue55);
                        if (!(arg2 > recoveredValue56)) {
                           int recoveredValue57 = (arg0 - 1);
                           int recoveredValue58 = recoveredValue57;
                           int recoveredValue59 = (recoveredValue57 * 365);
                           int recoveredValue60 = (recoveredValue58 / 4);
                           int recoveredValue61 = (recoveredValue59 + recoveredValue60);
                           int recoveredValue62 = (recoveredValue58 / 100);
                           int recoveredValue63 = (recoveredValue61 - recoveredValue62);
                           int recoveredValue64 = (recoveredValue58 / 400);
                           int recoveredValue65 = (recoveredValue63 + recoveredValue64);
                           int recoveredValue66 = (arg1 - 1);
                           int recoveredValue67 = recoveredValue48[recoveredValue66];
                           int recoveredValue68 = (recoveredValue65 + recoveredValue67);
                           int recoveredValue69 = (recoveredValue68 + arg2);
                           int recoveredValue70 = (recoveredValue69 - 1);
                           long recoveredValue71 = (long)(recoveredValue70);
                           long recoveredValue72 = (recoveredValue71 * 864000000000L);
                           return (long)(recoveredValue72);
                        }
                        com.spire.presentation.packages.sprawja recoveredValue76 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprouba.spr_u2156__u201C_((java.lang.String)(("En}y0+Qdr\u007ft'<jro<O}r<{}y}fy\u007fyyo+xnohnb~n<jr+ie1yy{nnonr\u007f}ipn<O}\u007fy_ufy%"))))));
                        throw recoveredValue76;
                     }
                  }
               }
            }
         }
      }
   }


      private static long spr_u2513__u2326__uFEFF__u2014_(int arg0, int arg1, int arg2) {
      if (arg0 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue3 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u00149)$pv\u0011?2#(3pv=88v\u000f3?922|&=$=;9\"9$/v83/5.?>3|72v)8q$9&.3/32\"=403|\u0012=\"9\u00025;9x"))))));
         throw recoveredValue3;
      } else {
         if (arg0 >= 24) {
            com.spire.presentation.packages.sprawja recoveredValue7 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u00149)$pv\u0011?2#(3pv=88v\u000f3?922|&=$=;9\"9$/v83/5.?>3|72v)8q$9&.3/32\"=403|\u0012=\"9\u00025;9x"))))));
            throw recoveredValue7;
         } else {
            if (arg1 < 0) {
               com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u00149)$pv\u0011?2#(3pv=88v\u000f3?922|&=$=;9\"9$/v83/5.?>3|72v)8q$9&.3/32\"=403|\u0012=\"9\u00025;9x"))))));
               throw recoveredValue11;
            } else {
               if (arg1 >= 60) {
                  com.spire.presentation.packages.sprawja recoveredValue15 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u00149)$pv\u0011?2#(3pv=88v\u000f3?922|&=$=;9\"9$/v83/5.?>3|72v)8q$9&.3/32\"=403|\u0012=\"9\u00025;9x"))))));
                  throw recoveredValue15;
               } else {
                  if (arg2 < 0) {
                     com.spire.presentation.packages.sprawja recoveredValue19 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u00149)$pv\u0011?2#(3pv=88v\u000f3?922|&=$=;9\"9$/v83/5.?>3|72v)8q$9&.3/32\"=403|\u0012=\"9\u00025;9x"))))));
                     throw recoveredValue19;
                  } else {
                     if (!(arg2 >= 60)) {
                        com.spire.presentation.packages.sprfoha recoveredValue21 = new com.spire.presentation.packages.sprfoha((int)(arg0), (int)(arg1), (int)(arg2));
                        long recoveredValue22 = ((com.spire.presentation.packages.sprfoha)(recoveredValue21)).spr_u2522__u21C7__uFEFF__u2014_();
                        return (long)(recoveredValue22);
                     }
                     com.spire.presentation.packages.sprawja recoveredValue26 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u00149)$pv\u0011?2#(3pv=88v\u000f3?922|&=$=;9\"9$/v83/5.?>3|72v)8q$9&.3/32\"=403|\u0012=\"9\u00025;9x"))))));
                     throw recoveredValue26;
                  }
               }
            }
         }
      }
   }


      private static double spr_u250D__u2440__uFEFF__u2014_(long arg0) {
      int recoveredValue0 = (arg0 > 0L ? 1 : arg0 == 0L ? 0 : -1);
      if (!(recoveredValue0 != 0)) {
         return (double)(0.0D);
      }
      int recoveredValue1 = (arg0 > 864000000000L ? 1 : arg0 == 864000000000L ? 0 : -1);
      if (recoveredValue1 >= 0) {
         int recoveredValue2 = (arg0 > 31241376000000000L ? 1 : arg0 == 31241376000000000L ? 0 : -1);
         if (!(recoveredValue2 >= 0)) {
            java.lang.IllegalStateException recoveredValue6 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u0017.1\u0003\u001903\u001d#(\u0012=\"9\u001f2 =:52"))))));
            throw recoveredValue6;
         }
         long recoveredValue7 = (arg0 - 599264352000000000L);
         long recoveredValue8 = (recoveredValue7 / 10000L);
         long recoveredValue9 = recoveredValue8;
         int recoveredValue10 = (recoveredValue8 > 0L ? 1 : recoveredValue8 == 0L ? 0 : -1);
         if (recoveredValue10 >= 0) {
            double recoveredValue11 = (double)(recoveredValue9);
            double recoveredValue12 = (recoveredValue11 / 86400000.0D);
            return (double)(recoveredValue12);
         } else {
            long recoveredValue13 = (recoveredValue9 % 86400000L);
            long recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (recoveredValue13 > 0L ? 1 : recoveredValue13 == 0L ? 0 : -1);
            if (recoveredValue15 == 0) {
               double recoveredValue16 = (double)(recoveredValue9);
               double recoveredValue17 = (recoveredValue16 / 86400000.0D);
               return (double)(recoveredValue17);
            } else {
               long recoveredValue18 = (86400000L + recoveredValue14);
               long recoveredValue19 = (recoveredValue18 * 2L);
               long recoveredValue20 = (recoveredValue9 - recoveredValue19);
               long recoveredValue21 = recoveredValue20;
               double recoveredValue22 = (double)(recoveredValue21);
               double recoveredValue23 = (recoveredValue22 / 86400000.0D);
               return (double)(recoveredValue23);
            }
         }
      } else {
         long recoveredValue24 = (arg0 + 599264352000000000L);
         long recoveredValue25 = recoveredValue24;
         int recoveredValue26 = (recoveredValue25 > 31241376000000000L ? 1 : recoveredValue25 == 31241376000000000L ? 0 : -1);
         if (!(recoveredValue26 >= 0)) {
            java.lang.IllegalStateException recoveredValue30 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u0017.1\u0003\u001903\u001d#(\u0012=\"9\u001f2 =:52"))))));
            throw recoveredValue30;
         }
         long recoveredValue31 = (recoveredValue25 - 599264352000000000L);
         long recoveredValue32 = (recoveredValue31 / 10000L);
         long recoveredValue33 = recoveredValue32;
         int recoveredValue34 = (recoveredValue32 > 0L ? 1 : recoveredValue32 == 0L ? 0 : -1);
         if (recoveredValue34 >= 0) {
            double recoveredValue35 = (double)(recoveredValue33);
            double recoveredValue36 = (recoveredValue35 / 86400000.0D);
            return (double)(recoveredValue36);
         } else {
            long recoveredValue37 = (recoveredValue33 % 86400000L);
            long recoveredValue38 = recoveredValue37;
            int recoveredValue39 = (recoveredValue37 > 0L ? 1 : recoveredValue37 == 0L ? 0 : -1);
            if (recoveredValue39 == 0) {
               double recoveredValue40 = (double)(recoveredValue33);
               double recoveredValue41 = (recoveredValue40 / 86400000.0D);
               return (double)(recoveredValue41);
            } else {
               long recoveredValue42 = (86400000L + recoveredValue38);
               long recoveredValue43 = (recoveredValue42 * 2L);
               long recoveredValue44 = (recoveredValue33 - recoveredValue43);
               long recoveredValue45 = recoveredValue44;
               double recoveredValue46 = (double)(recoveredValue45);
               double recoveredValue47 = (recoveredValue46 / 86400000.0D);
               return (double)(recoveredValue47);
            }
         }
      }
   }


      private static com.spire.presentation.packages.sprgtja spr_uFE34__u2440__uFEFF__u2014_(long arg0) {
      com.spire.presentation.packages.sprgtja recoveredValue1 = new com.spire.presentation.packages.sprgtja();
      ((com.spire.presentation.packages.sprgtja)(recoveredValue1)).spr_u2023_ = arg0;
      return (com.spire.presentation.packages.sprgtja)(recoveredValue1);
   }


      private int spr_uFE34__u2444__uFEFF__u2014_(int arg0) {
      long recoveredValue0 = this.spr_u203C__u2440__uFEFF__u2014_();
      long recoveredValue1 = (recoveredValue0 / 864000000000L);
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue2 / 146097);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue5 * 146097);
      int recoveredValue7 = (recoveredValue3 - recoveredValue6);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (recoveredValue7 / 36524);
      int recoveredValue10 = recoveredValue9;
      int recoveredValue15;
      joinrecoveredValue11: {
if (recoveredValue9 != 4) {
         recoveredValue15 = (int)(recoveredValue10);
         break joinrecoveredValue11;
      } else {
         int recoveredValue13 = 3;
         recoveredValue15 = (int)(recoveredValue13);
         break joinrecoveredValue11;
      }
      }
      int recoveredValue16 = (recoveredValue15 * 36524);
      int recoveredValue17 = (recoveredValue8 - recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = (recoveredValue17 / 1461);
      int recoveredValue20 = recoveredValue19;
      int recoveredValue21 = (recoveredValue20 * 1461);
      int recoveredValue22 = (recoveredValue18 - recoveredValue21);
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = (recoveredValue22 / 365);
      int recoveredValue25 = recoveredValue24;
      int recoveredValue30;
      joinrecoveredValue26: {
if (recoveredValue24 != 4) {
         recoveredValue30 = (int)(recoveredValue25);
         break joinrecoveredValue26;
      } else {
         int recoveredValue28 = 3;
         recoveredValue30 = (int)(recoveredValue28);
         break joinrecoveredValue26;
      }
      }
      if (!(arg0 != 0)) {
         int recoveredValue31 = (recoveredValue5 * 400);
         int recoveredValue32 = (recoveredValue15 * 100);
         int recoveredValue33 = (recoveredValue31 + recoveredValue32);
         int recoveredValue34 = (recoveredValue20 * 4);
         int recoveredValue35 = (recoveredValue33 + recoveredValue34);
         int recoveredValue36 = (recoveredValue35 + recoveredValue30);
         int recoveredValue37 = (recoveredValue36 + 1);
         return (int)(recoveredValue37);
      }
      int recoveredValue38 = (recoveredValue30 * 365);
      int recoveredValue39 = (recoveredValue23 - recoveredValue38);
      int recoveredValue40 = recoveredValue39;
      if (!(arg0 != 1)) {
         int recoveredValue41 = (recoveredValue40 + 1);
         return (int)(recoveredValue41);
      }
      int recoveredValue47;
      joinrecoveredValue42: {
if (recoveredValue30 != 3) {
         recoveredValue47 = (int)(0);
         break joinrecoveredValue42;
      } else {
         if (recoveredValue20 != 24) {
            recoveredValue47 = (int)(1);
            break joinrecoveredValue42;
         } else {
            if (recoveredValue15 != 3) {
               recoveredValue47 = (int)(0);
               break joinrecoveredValue42;
            } else {
               recoveredValue47 = (int)(1);
               break joinrecoveredValue42;
            }
         }
      }
      }
      int recoveredValue48 = recoveredValue47;
      int[] recoveredValue54;
      joinrecoveredValue49: {
if (recoveredValue48 == 0) {
         int[] recoveredValue50 = com.spire.presentation.packages.sprgtja.spr_u222E_;
         recoveredValue54 = (int[])(recoveredValue50);
         break joinrecoveredValue49;
      } else {
         int[] recoveredValue52 = com.spire.presentation.packages.sprgtja.spr_u201C_;
         recoveredValue54 = (int[])(recoveredValue52);
         break joinrecoveredValue49;
      }
      }
      int[] recoveredValue55 = recoveredValue54;
      int recoveredValue56 = (recoveredValue40 >> 6);
      int recoveredValue57 = recoveredValue56;
      int recoveredValue58 = (int)(recoveredValue57);
      int recoveredValue59 = (int)(recoveredValue40);
      looprecoveredValue60: while (true) {
         int recoveredValue61 = recoveredValue55[recoveredValue58];
         if (recoveredValue59 < recoveredValue61) {
            if (!(arg0 != 2)) {
               return (int)(recoveredValue58);
            }
            int recoveredValue62 = (recoveredValue58 - 1);
            int recoveredValue63 = recoveredValue55[recoveredValue62];
            int recoveredValue64 = (recoveredValue40 - recoveredValue63);
            int recoveredValue65 = (recoveredValue64 + 1);
            return (int)(recoveredValue65);
         } else {
            int recoveredValue66 = recoveredValue58 + (1);
            int recoveredValue67 = (int)(recoveredValue66);
            int recoveredValue68 = (int)(recoveredValue40);
            recoveredValue58 = recoveredValue67;
            recoveredValue59 = recoveredValue68;
            continue looprecoveredValue60;
         }
      }
   }


      private long spr_u2528__u2440__uFEFF__u2014_() {
      long recoveredValue0 = this.spr_u203C__u2440__uFEFF__u2014_();
      double recoveredValue1 = (double)(recoveredValue0);
      double recoveredValue2 = (recoveredValue1 / 10000.0D);
      double recoveredValue3 = (recoveredValue2 - 62135596800000.0D);
      double recoveredValue4 = recoveredValue3;
      java.util.TimeZone recoveredValue5 = java.util.TimeZone.getDefault();
      long recoveredValue6 = (long)(recoveredValue4);
      int recoveredValue7 = ((java.util.TimeZone)(recoveredValue5)).getOffset((long)(recoveredValue6));
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = recoveredValue8;
      double recoveredValue10 = (62135596800000.0D + recoveredValue4);
      double recoveredValue11 = (recoveredValue10 + recoveredValue9);
      double recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue11 < 0.0D ? -1 : recoveredValue11 == 0.0D ? 0 : 1);
      if (recoveredValue13 >= 0) {
         double recoveredValue14 = (recoveredValue12 * 10000.0D);
         long recoveredValue15 = (long)(recoveredValue14);
         return (long)(recoveredValue15);
      } else {
         double recoveredValue16 = 0.0D;
         double recoveredValue17 = (recoveredValue16 * 10000.0D);
         long recoveredValue18 = (long)(recoveredValue17);
         return (long)(recoveredValue18);
      }
   }


      private static boolean spr_u322B__u20E1__u233E__uFEFF__u2014_(java.lang.String arg0, java.lang.String[] arg1, com.spire.presentation.packages.sprmeja arg2, int arg3, com.spire.presentation.packages.sprgtja[] arg4, boolean arg5, boolean[] arg6, boolean arg7, java.lang.RuntimeException[] arg8) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg1.length;
         if (recoveredValue4 >= recoveredValue6) {
            joinrecoveredValue7: {
      if ((arg7 ? 1 : 0) == 0) {
               
               break joinrecoveredValue7;
            } else {
               com.spire.presentation.packages.sprrpha recoveredValue12 = new com.spire.presentation.packages.sprrpha((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u001f2 =:52|03$17(v/\".?21"))))));
               ((java.lang.Object[])(arg8))[0] = recoveredValue12;
               
               break joinrecoveredValue7;
            }
            }
            com.spire.presentation.packages.sprgtja recoveredValue14 = com.spire.presentation.packages.sprgtja.spr_u2042_;
            com.spire.presentation.packages.sprgtja recoveredValue15 = arg4[0];
            ((com.spire.presentation.packages.sprgtja)(recoveredValue14)).spr_u2328__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue15));
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprgtja recoveredValue17 = new com.spire.presentation.packages.sprgtja();
            com.spire.presentation.packages.sprgtja recoveredValue18 = recoveredValue17;
            java.lang.String recoveredValue19 = arg1[recoveredValue2];
            java.lang.String recoveredValue20 = recoveredValue19;
            if (recoveredValue19 == null) {
               joinrecoveredValue21: {
         if ((arg7 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue21;
               } else {
                  com.spire.presentation.packages.sprrpha recoveredValue26 = new com.spire.presentation.packages.sprrpha((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u001f2 =:52|03$17(v/\".?21"))))));
                  ((java.lang.Object[])(arg8))[0] = recoveredValue26;
                  
                  break joinrecoveredValue21;
               }
               }
               com.spire.presentation.packages.sprgtja recoveredValue28 = com.spire.presentation.packages.sprgtja.spr_u2042_;
               com.spire.presentation.packages.sprgtja recoveredValue29 = arg4[0];
               ((com.spire.presentation.packages.sprgtja)(recoveredValue28)).spr_u2328__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue29));
               return ((0 & 1) != 0);
            } else {
               java.lang.String recoveredValue30 = "";
               boolean recoveredValue31 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue30));
               if ((recoveredValue31 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprnuja recoveredValue33 = new com.spire.presentation.packages.sprnuja();
                  com.spire.presentation.packages.sprnuja recoveredValue34 = recoveredValue33;
                  com.spire.presentation.packages.sprgtja[] recoveredValue35 = new com.spire.presentation.packages.sprgtja[1];
                  ((java.lang.Object[])(recoveredValue35))[0] = recoveredValue18;
                  com.spire.presentation.packages.sprgtja[] recoveredValue36 = recoveredValue35;
                  com.spire.presentation.packages.sprnuja[] recoveredValue37 = new com.spire.presentation.packages.sprnuja[1];
                  ((java.lang.Object[])(recoveredValue37))[0] = recoveredValue34;
                  com.spire.presentation.packages.sprnuja[] recoveredValue38 = recoveredValue37;
                  boolean[] recoveredValue39 = new boolean[1];
                  recoveredValue39[0] = ((recoveredValue3 & 1) != 0);
                  boolean[] recoveredValue40 = recoveredValue39;
                  java.lang.String recoveredValue41 = arg1[recoveredValue2];
                  boolean recoveredValue42 = com.spire.presentation.packages.sprgtja.spr_u254B__u2440__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(recoveredValue41), (java.lang.String)(null), (boolean)(arg5), (com.spire.presentation.packages.sprgtja[])(recoveredValue36), (com.spire.presentation.packages.sprnuja[])(recoveredValue38), (com.spire.presentation.packages.sprmeja)(arg2), (int)(arg3), (boolean)(((0 & 1) != 0)), (boolean[])(recoveredValue40), (boolean[])(arg6));
                  boolean recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sprgtja recoveredValue44 = recoveredValue36[0];
                  ((com.spire.presentation.packages.sprgtja)(recoveredValue44)).spr_u2328__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue18));
                  com.spire.presentation.packages.sprnuja recoveredValue45 = recoveredValue38[0];
                  ((com.spire.presentation.packages.sprnuja)(recoveredValue45)).spr_u2505__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprnuja)(recoveredValue34));
                  boolean recoveredValue46 = recoveredValue39[0];
                  boolean recoveredValue47 = recoveredValue46;
                  if (!((recoveredValue43 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprgtja recoveredValue48 = arg4[0];
                     ((com.spire.presentation.packages.sprgtja)(recoveredValue18)).spr_u2328__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue48));
                     return ((1 & 1) != 0);
                  }
                  int recoveredValue49 = recoveredValue2 + (1);
                  int recoveredValue50 = (int)(recoveredValue49);
                  int recoveredValue51 = (int)((recoveredValue47 ? 1 : 0));
                  int recoveredValue52 = (int)(recoveredValue49);
                  recoveredValue2 = recoveredValue50;
                  recoveredValue3 = recoveredValue51;
                  recoveredValue4 = recoveredValue52;
                  continue looprecoveredValue5;
               } else {
                  joinrecoveredValue53: {
            if ((arg7 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue53;
                  } else {
                     com.spire.presentation.packages.sprrpha recoveredValue58 = new com.spire.presentation.packages.sprrpha((java.lang.String)((com.spire.presentation.packages.sprhsd.spr_u2156__u201C_((java.lang.String)(("\u001f2 =:52|03$17(v/\".?21"))))));
                     ((java.lang.Object[])(arg8))[0] = recoveredValue58;
                     
                     break joinrecoveredValue53;
                  }
                  }
                  com.spire.presentation.packages.sprgtja recoveredValue60 = com.spire.presentation.packages.sprgtja.spr_u2042_;
                  com.spire.presentation.packages.sprgtja recoveredValue61 = arg4[0];
                  ((com.spire.presentation.packages.sprgtja)(recoveredValue60)).spr_u2328__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue61));
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }


   private static boolean spr_u254B__u2440__uFEFF__u2014_(
      String arg0,
      String arg1,
      String arg2,
      boolean arg3,
      sprgtja[] arg4,
      sprnuja[] arg5,
      sprmeja arg6,
      int arg7,
      boolean arg8,
      boolean[] arg9,
      boolean[] arg10
   ) {
      boolean var11 = false;
      boolean var12 = false;
      boolean var13 = false;
      boolean var10005 = false;
      arg5[0] = new sprnuja(0L, sprfoha.spr_u201D_.spr_u215C__u2530_());
      boolean var14 = !arg3 && arg2 != null;
      arg9[0] = false;
      int var15 = 0;
      String var16 = arg1;
      boolean var17 = false;
      sprmeja var18 = sprmeja.spr_u2550__u232C__uFEFF__u2014_();
      if (var16.length() == 1) {
         boolean[] var10000 = new boolean[1];
         boolean var10002 = true;
         var10000[0] = var11;
         boolean[] var19 = var10000;
         var10000 = new boolean[1];
         var10002 = true;
         var10000[0] = var12;
         boolean[] var20 = var10000;
         var16 = sprumja.spr_u322C__u20DD__u233E__uFEFF__u2014_(var16.charAt(0), arg6, var19, var20);
         var11 = var19[0];
         var12 = var20[0];
      }

      arg4[0] = new sprgtja(0L);
      if (var16 == null) {
         return false;
      }

      if (arg0 == null) {
         return false;
      }

      if ((arg7 & 1) != 0) {
         var16 = sprraia.spr_u257F__u21C6__uFEFF__u2014_(var16, null);
         arg0 = sprraia.spr_u257F__u21C6__uFEFF__u2014_(arg0, null);
      }

      if ((arg7 & 2) != 0) {
         var16 = sprraia.spr_u232E__u222B__uFEFF__u2014_(var16, null);
         arg0 = sprraia.spr_u232E__u222B__uFEFF__u2014_(arg0, null);
      }

      if (var12) {
         arg6 = var18;
      }

      if ((arg7 & 4) != 0) {
         var13 = true;
      }

      String var48 = var16;
      int var49 = var16.length();
      int var50 = 0;
      int var22 = 0;
      if (var49 == 0) {
         return false;
      }

      int var23 = -1;
      int var24 = -1;
      int var25 = -1;
      int var26 = -1;
      int var27 = -1;
      int var28 = -1;
      int var29 = -1;
      double var30 = -1.0;
      int var32 = -1;
      byte var33 = -1;
      int var34 = -1;
      int var35 = -1;
      boolean var36 = true;
      boolean var37 = false;

      label979:
      while (true) {
         int var115 = var15;

         while (true) {
            while (true) {
               if (var115 == arg0.length()) {
                  var115 = var50;
                  break;
               }

               int var38 = 0;
               if (var14 && var50 + var22 == 0) {
                  boolean var39;
                  if (var39 = spr_u222E__u2440__uFEFF__u2014_(arg0, var15)) {
                     if (arg0.charAt(var15) == 'Z') {
                        var115 = var38 = 1;
                     } else {
                        int[] var117 = new int[1];
                        boolean var180 = true;
                        var117[0] = var38;
                        int[] var40 = var117;
                        spr_u2013__u2444__uFEFF__u2014_(arg0, var15, 0, sprouba.spr_u2156__u201C_("LQ_"), var40);
                        var38 = var40[0];
                        var115 = var38;
                     }

                     if (var115 > 0 && !spr_u222E__u2440__uFEFF__u2014_(arg0, var15 + var38)) {
                        var15 += var38;
                        var11 = true;
                        var115 = var15;
                        continue;
                     }
                  }

                  int[] var65;
                  boolean var120;
                  label962: {
                     int[] var118 = new int[1];
                     boolean var181 = true;
                     var118[0] = var38;
                     var65 = var118;
                     int[] var119 = new int[1];
                     var181 = true;
                     var119[0] = var32;
                     int[] var41 = var119;
                     boolean var42 = !var17 && spr_u222C__u2440__uFEFF__u2014_(arg0, var15, 0, arg6, (boolean)arg3, var65, var41);
                     var38 = var65[0];
                     var32 = var41[0];
                     if (var42) {
                        if (spr_u222E__u2440__uFEFF__u2014_(arg0, var15 + var38)) {
                           var32 = -1;
                           var120 = var17;
                           break label962;
                        }

                        if (var38 > 0) {
                           var115 = var15 += var38;
                           continue;
                        }
                     }

                     var120 = var17;
                  }

                  if (!var120 && var24 == -1 && var39) {
                     var65[0] = var38;
                     var24 = spr_u2536__u2440__uFEFF__u2014_(
                        arg0, var15, arg6.spr_u250E__u232B__uFEFF__u2014_(), var18.spr_u250E__u232B__uFEFF__u2014_(), (boolean)arg3, var65
                     );
                     var38 = var65[0];
                     if (var24 == -1) {
                        var65[0] = var38;
                        var24 = spr_u2536__u2440__uFEFF__u2014_(
                           arg0, var15, arg6.spr_u253D__u232B__uFEFF__u2014_(), var18.spr_u253D__u232B__uFEFF__u2014_(), (boolean)arg3, var65
                        );
                        var38 = var65[0];
                     }

                     if (var24 != -1 && !spr_u222E__u2440__uFEFF__u2014_(arg0, var15 + var38)) {
                        var115 = var15 += var38;
                        continue;
                     }

                     var24 = -1;
                  }

                  if (sprmbka.spr_u215B__u2446__uFEFF__u2014_(arg0.charAt(var15)) || arg0.charAt(var15) == ',') {
                     var115 = ++var15;
                     continue;
                  }

                  var38 = 0;
               }

               if (var50 + var22 < var49) {
                  boolean var62 = true;
                  if (var48.charAt(var50) == '\'') {
                     var22 = 1;
                     var115 = var50;

                     while (true) {
                        if (var115 + var22 < var49) {
                           if (var48.charAt(var50 + var22) != '\'') {
                              if (var15 != arg0.length() && arg0.charAt(var15) == var48.charAt(var50 + var22)) {
                                 var15++;
                                 var115 = var50;
                                 var22++;
                                 continue;
                              }

                              return false;
                           }

                           var115 = var50;
                        } else {
                           var115 = var50;
                        }

                        var50 = var115 + var22 + 1;
                        var22 = 0;
                        var115 = var15;
                        break;
                     }
                  } else if (var48.charAt(var50) == '"') {
                     var22 = 1;
                     var115 = var50;

                     while (true) {
                        if (var115 + var22 < var49) {
                           if (var48.charAt(var50 + var22) != '"') {
                              if (var15 != arg0.length() && arg0.charAt(var15) == var48.charAt(var50 + var22)) {
                                 var15++;
                                 var115 = var50;
                                 var22++;
                                 continue;
                              }

                              return false;
                           }

                           var115 = var50;
                        } else {
                           var115 = var50;
                        }

                        var50 = var115 + var22 + 1;
                        var22 = 0;
                        var115 = var15;
                        break;
                     }
                  } else if (var48.charAt(var50) == '\\') {
                     var50 += var22 + 1;
                     var22 = 0;
                     if (var50 >= var49) {
                        return false;
                     }

                     if (arg0.charAt(var15) != var48.charAt(var50)) {
                        return false;
                     }

                     var115 = ++var15;
                     var50++;
                  } else if (var48.charAt(var50) == '%') {
                     var115 = var15;
                     var50++;
                  } else if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_(arg0.charAt(var15))
                     && (arg0.charAt(var15) != ',' || (arg3 || var48.charAt(var50) != '/') && !sprmbka.spr_u215B__u2446__uFEFF__u2014_(var48.charAt(var50)))) {
                     if (var50 + var22 + 1 < var49 && var48.charAt(var50 + var22 + 1) == var48.charAt(var50 + var22)) {
                        var115 = var15;
                        var22++;
                     } else {
                        label907: {
                           switch (var48.charAt(var50)) {
                              case '.':
                                 

                                 if (arg0.charAt(var15) == '.') {
                                    var22 = 0;
                                    var115 = var38 = 1;
                                 } else {
                                    if (var50 + 1 >= var49 || var48.charAt(var50 + 1) != 'F') {
                                       return false;
                                    }

                                    var115 = ++var50;

                                    while (var115 + 1 < var49 && var48.charAt(var50 + 1) == 'F') {
                                       var115 = ++var50;
                                    }

                                    var22 = 0;
                                    var115 = var38 = 0;
                                 }
                                 break label907;
                              case '/':
                                 int[] var166 = new int[1];
                                 boolean var218 = true;
                                 var166[0] = var38;
                                 int[] var99 = var166;
                                 boolean var109 = !spr_u2447__u2440__uFEFF__u2014_(arg0, var15, arg6, (boolean)arg3, var99);
                                 var38 = var99[0];
                                 if (var109) {
                                    return false;
                                 }

                                 var22 = 0;
                                 var115 = var38;
                                 break label907;
                              case '0':
                              case '1':
                              case '2':
                              case '3':
                              case '4':
                              case '5':
                              case '6':
                              case '7':
                              case '8':
                              case '9':
                              case ';':
                              case '<':
                              case '=':
                              case '>':
                              case '?':
                              case '@':
                              case 'A':
                              case 'B':
                              case 'C':
                              case 'D':
                              case 'I':
                              case 'J':
                              case 'L':
                              case 'N':
                              case 'O':
                              case 'P':
                              case 'Q':
                              case 'R':
                              case 'S':
                              case 'T':
                              case 'U':
                              case 'V':
                              case 'W':
                              case 'X':
                              case 'Y':
                              case '[':
                              case '\\':
                              case ']':
                              case '^':
                              case '_':
                              case '`':
                              case 'a':
                              case 'b':
                              case 'c':
                              case 'e':
                              case 'g':
                              case 'i':
                              case 'j':
                              case 'k':
                              case 'l':
                              case 'n':
                              case 'o':
                              case 'p':
                              case 'q':
                              case 'r':
                              case 'u':
                              case 'v':
                              case 'w':
                              case 'x':
                              default:
                                 if (arg0.charAt(var15) != var48.charAt(var50)) {
                                    return false;
                                 }

                                 var22 = 0;
                                 var38 = 1;
                                 break;
                              case ':':
                                 int[] var165 = new int[1];
                                 boolean var217 = true;
                                 var165[0] = var38;
                                 int[] var98 = var165;
                                 boolean var108 = !spr_u322E__u20DE__u233E__uFEFF__u2014_(arg0, var15, arg6, (boolean)arg3, var98);
                                 var38 = var98[0];
                                 if (var108) {
                                    return false;
                                 }
                                 break;
                              case 'E':
                                 if (var24 != -1) {
                                    return false;
                                 }

                                 if (var22 == 2) {
                                    int[] var163 = new int[1];
                                    boolean var215 = true;
                                    var163[0] = var38;
                                    int[] var96 = var163;
                                    var24 = spr_u2536__u2440__uFEFF__u2014_(
                                       arg0, var15, arg6.spr_u253D__u232B__uFEFF__u2014_(), var18.spr_u253D__u232B__uFEFF__u2014_(), (boolean)arg3, var96
                                    );
                                    var115 = var38 = var163[0];
                                 } else {
                                    int[] var164 = new int[1];
                                    boolean var216 = true;
                                    var164[0] = var38;
                                    int[] var97 = var164;
                                    var24 = spr_u2536__u2440__uFEFF__u2014_(
                                       arg0, var15, arg6.spr_u250E__u232B__uFEFF__u2014_(), var18.spr_u250E__u232B__uFEFF__u2014_(), (boolean)arg3, var97
                                    );
                                    var115 = var38 = var164[0];
                                 }
                                 break label907;
                              case 'F':
                              case 'f':
                                 if (var48.charAt(var50) == 'F') {
                                    var62 = false;
                                 }

                                 if (var22 > 6 || var30 != -1.0) {
                                    return false;
                                 }

                                 int var95 = 0;
                                 int var106;
                                 if (!arg3) {
                                    for (int var161 = var106 = var15; var161 < arg0.length() && Character.isDigit(arg0.charAt(var106)); var161 = ++var106) {
                                       var95++;
                                    }
                                 } else {
                                    var95 = var22 + 1;
                                 }

                                 int[] var162 = new int[1];
                                 boolean var214 = true;
                                 var162[0] = var38;
                                 int[] var107 = var162;
                                 double var113 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 0, var95, var62, var13, var107);
                                 if ((var38 = var162[0]) == -1) {
                                    return false;
                                 }

                                 var30 = var113 / Math.pow(10.0, var38);
                                 var115 = var38;
                                 break label907;
                              case 'G':
                                 if (arg0.charAt(var15) != 'G') {
                                    return false;
                                 }

                                 if (var50 + 2 < var49
                                    && var15 + 2 < arg0.length()
                                    && var48.charAt(var50 + 1) == 'M'
                                    && arg0.charAt(var15 + 1) == 'M'
                                    && var48.charAt(var50 + 2) == 'T'
                                    && arg0.charAt(var15 + 2) == 'T') {
                                    var11 = true;
                                    var22 = 2;
                                    var115 = var38 = 3;
                                 } else {
                                    var22 = 0;
                                    var115 = var38 = 1;
                                 }
                                 break label907;
                              case 'H':
                                 if (var27 != -1 || !var14 && var32 >= 0) {
                                    return false;
                                 }

                                 if (var22 == 0) {
                                    int[] var158 = new int[1];
                                    boolean var212 = true;
                                    var158[0] = var38;
                                    int[] var93 = var158;
                                    var27 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var93);
                                    var38 = var158[0];
                                    var115 = var27;
                                 } else {
                                    int[] var160 = new int[1];
                                    boolean var213 = true;
                                    var160[0] = var38;
                                    int[] var94 = var160;
                                    var27 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var94);
                                    var38 = var160[0];
                                    var115 = var27;
                                 }

                                 if (var115 >= 24) {
                                    return false;
                                 }

                                 var37 = true;
                                 var115 = var38;
                                 break label907;
                              case 'K':
                                 if (arg0.charAt(var15) == 'Z') {
                                    var11 = true;
                                    var115 = var38;
                                    var15++;
                                    break label907;
                                 }

                                 if (arg0.charAt(var15) == '+' || arg0.charAt(var15) == '-') {
                                    if (var33 != -1) {
                                       return false;
                                    }

                                    if (arg0.charAt(var15) == '+') {
                                       var33 = 0;
                                    } else if (arg0.charAt(var15) == '-') {
                                       var33 = 1;
                                    }

                                    var15++;
                                    int[] var156 = new int[1];
                                    boolean var211 = true;
                                    var156[0] = var38;
                                    int[] var92 = var156;
                                    var34 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 0, 2, true, var13, var92);
                                    var38 = var156[0];
                                    var15 += var38;
                                    if (var38 < 0) {
                                       return false;
                                    }

                                    if (Character.isDigit(arg0.charAt(var15))) {
                                       var38 = 0;
                                       var115 = var15;
                                    } else {
                                       var92[0] = var38;
                                       boolean var105 = !spr_u2013__u2444__uFEFF__u2014_(arg0, var15, 0, arg6.spr_u2551__u232B__uFEFF__u2014_(), var92);
                                       var38 = var92[0];
                                       if (var105) {
                                          return false;
                                       }

                                       var115 = var15;
                                    }

                                    var15 = var115 + var38;
                                    var92[0] = var38;
                                    var35 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 0, 2, true, var13, var92);
                                    var38 = var92[0];
                                    var22 = 2;
                                    if (var38 < 0) {
                                       return false;
                                    }
                                 }
                                 break;
                              case 'M':
                                 if (var25 != -1) {
                                    return false;
                                 }

                                 if (!var14) {
                                    if (var22 == 0) {
                                       int[] var152 = new int[1];
                                       boolean var207 = true;
                                       var152[0] = var38;
                                       int[] var88 = var152;
                                       var25 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var88);
                                       var115 = var38 = var152[0];
                                    } else if (var22 == 1) {
                                       int[] var153 = new int[1];
                                       boolean var208 = true;
                                       var153[0] = var38;
                                       int[] var89 = var153;
                                       var25 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var89);
                                       var115 = var38 = var153[0];
                                    } else if (var22 == 2) {
                                       int[] var154 = new int[1];
                                       boolean var209 = true;
                                       var154[0] = var38;
                                       int[] var90 = var154;
                                       var25 = spr_u2536__u2440__uFEFF__u2014_(
                                             arg0, var15, arg6.spr_u2021__u232C__uFEFF__u2014_(), var18.spr_u2021__u232C__uFEFF__u2014_(), (boolean)arg3, var90
                                          )
                                          + 1;
                                       var115 = var38 = var154[0];
                                    } else {
                                       int[] var155 = new int[1];
                                       boolean var210 = true;
                                       var155[0] = var38;
                                       int[] var91 = var155;
                                       var25 = spr_u2536__u2440__uFEFF__u2014_(
                                             arg0, var15, arg6.spr_u251D__u232C__uFEFF__u2014_(), var18.spr_u251D__u232C__uFEFF__u2014_(), (boolean)arg3, var91
                                          )
                                          + 1;
                                       var115 = var38 = var155[0];
                                    }
                                    break label907;
                                 }

                                 var38 = -1;
                                 if (var22 == 0 || var22 == 3) {
                                    int[] var149 = new int[1];
                                    boolean var204 = true;
                                    var149[0] = var38;
                                    int[] var85 = var149;
                                    var25 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var85);
                                    var38 = var149[0];
                                 }

                                 if (var22 > 1 && var38 == -1) {
                                    int[] var150 = new int[1];
                                    boolean var205 = true;
                                    var150[0] = var38;
                                    int[] var86 = var150;
                                    var25 = spr_u2536__u2440__uFEFF__u2014_(
                                          arg0, var15, arg6.spr_u251D__u232C__uFEFF__u2014_(), var18.spr_u251D__u232C__uFEFF__u2014_(), (boolean)arg3, var86
                                       )
                                       + 1;
                                    var38 = var150[0];
                                 }

                                 if (var22 > 1 && var38 == -1) {
                                    int[] var151 = new int[1];
                                    boolean var206 = true;
                                    var151[0] = var38;
                                    int[] var87 = var151;
                                    var25 = spr_u2536__u2440__uFEFF__u2014_(
                                          arg0, var15, arg6.spr_u2021__u232C__uFEFF__u2014_(), var18.spr_u2021__u232C__uFEFF__u2014_(), (boolean)arg3, var87
                                       )
                                       + 1;
                                    var115 = var38 = var151[0];
                                    break label907;
                                 }
                                 break;
                              case 'Z':
                                 if (arg0.charAt(var15) != 'Z') {
                                    return false;
                                 }

                                 var22 = 0;
                                 var38 = 1;
                                 var11 = true;
                                 var115 = var38;
                                 break label907;
                              case 'd':
                                 if (var22 < 2 && var23 != -1 || var22 >= 2 && var24 != -1) {
                                    return false;
                                 }

                                 if (var22 == 0) {
                                    int[] var145 = new int[1];
                                    boolean var200 = true;
                                    var145[0] = var38;
                                    int[] var81 = var145;
                                    var23 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var81);
                                    var115 = var38 = var145[0];
                                 } else if (var22 == 1) {
                                    int[] var146 = new int[1];
                                    boolean var201 = true;
                                    var146[0] = var38;
                                    int[] var82 = var146;
                                    var23 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var82);
                                    var115 = var38 = var146[0];
                                 } else if (var22 == 2) {
                                    int[] var147 = new int[1];
                                    boolean var202 = true;
                                    var147[0] = var38;
                                    int[] var83 = var147;
                                    var24 = spr_u2536__u2440__uFEFF__u2014_(
                                       arg0, var15, arg6.spr_u253D__u232B__uFEFF__u2014_(), var18.spr_u253D__u232B__uFEFF__u2014_(), (boolean)arg3, var83
                                    );
                                    var115 = var38 = var147[0];
                                 } else {
                                    int[] var148 = new int[1];
                                    boolean var203 = true;
                                    var148[0] = var38;
                                    int[] var84 = var148;
                                    var24 = spr_u2536__u2440__uFEFF__u2014_(
                                       arg0, var15, arg6.spr_u250E__u232B__uFEFF__u2014_(), var18.spr_u250E__u232B__uFEFF__u2014_(), (boolean)arg3, var84
                                    );
                                    var115 = var38 = var148[0];
                                 }
                                 break label907;
                              case 'h':
                                 if (var27 != -1) {
                                    return false;
                                 }

                                 if (var22 == 0) {
                                    int[] var142 = new int[1];
                                    boolean var198 = true;
                                    var142[0] = var38;
                                    int[] var79 = var142;
                                    var27 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var79);
                                    var38 = var142[0];
                                    var115 = var27;
                                 } else {
                                    int[] var144 = new int[1];
                                    boolean var199 = true;
                                    var144[0] = var38;
                                    int[] var80 = var144;
                                    var27 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var80);
                                    var38 = var144[0];
                                    var115 = var27;
                                 }

                                 if (var115 > 12) {
                                    return false;
                                 }

                                 if (var27 == 12) {
                                    var27 = 0;
                                    var115 = var38;
                                    break label907;
                                 }
                                 break;
                              case 'm':
                                 if (var28 != -1) {
                                    return false;
                                 }

                                 if (var22 == 0) {
                                    int[] var139 = new int[1];
                                    boolean var196 = true;
                                    var139[0] = var38;
                                    int[] var77 = var139;
                                    var28 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var77);
                                    var38 = var139[0];
                                    var115 = var28;
                                 } else {
                                    int[] var141 = new int[1];
                                    boolean var197 = true;
                                    var141[0] = var38;
                                    int[] var78 = var141;
                                    var28 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var78);
                                    var38 = var141[0];
                                    var115 = var28;
                                 }

                                 if (var115 >= 60) {
                                    return false;
                                 }
                                 break;
                              case 's':
                                 if (var29 != -1) {
                                    return false;
                                 }

                                 if (var22 == 0) {
                                    int[] var136 = new int[1];
                                    boolean var194 = true;
                                    var136[0] = var38;
                                    int[] var75 = var136;
                                    var29 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var75);
                                    var38 = var136[0];
                                    var115 = var29;
                                 } else {
                                    int[] var138 = new int[1];
                                    boolean var195 = true;
                                    var138[0] = var38;
                                    int[] var76 = var138;
                                    var29 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var76);
                                    var38 = var138[0];
                                    var115 = var29;
                                 }

                                 if (var115 >= 60) {
                                    return false;
                                 }
                                 break;
                              case 't':
                                 int[] var134 = new int[1];
                                 byte var191 = 1;
                                 var134[0] = var38;
                                 int[] var74 = var134;
                                 int[] var135 = new int[1];
                                 var191 = 1;
                                 var135[0] = var32;
                                 int[] var104 = var135;
                                 sprmeja var10003;
                                 if (var22 > 0) {
                                    var191 = 0;
                                    var10003 = arg6;
                                 } else {
                                    var191 = 1;
                                    var10003 = arg6;
                                 }

                                 boolean var112 = !spr_u222C__u2440__uFEFF__u2014_(arg0, var15, var191, var10003, (boolean)arg3, var74, var104);
                                 var38 = var74[0];
                                 var32 = var104[0];
                                 if (var112) {
                                    return false;
                                 }
                                 break;
                              case 'y':
                                 if (var26 != -1) {
                                    return false;
                                 }

                                 if (var22 == 0) {
                                    int[] var129 = new int[1];
                                    boolean var187 = true;
                                    var129[0] = var38;
                                    int[] var71 = var129;
                                    var26 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var71);
                                    var115 = var38 = var129[0];
                                 } else if (var22 < 3) {
                                    int[] var131 = new int[1];
                                    boolean var188 = true;
                                    var131[0] = var38;
                                    int[] var72 = var131;
                                    var26 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var72);
                                    var115 = var38 = var131[0];
                                 } else {
                                    int[] var132 = new int[1];
                                    boolean var189 = true;
                                    var132[0] = var38;
                                    int[] var73 = var132;
                                    var26 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, arg3 ? 4 : 3, 4, false, var13, var73);
                                    var38 = var73[0];
                                    if (var26 >= 1000 && var38 == 4 && !arg10[0] && arg0.length() > 4 + var15) {
                                       int var102 = 0;
                                       int[] var133 = new int[1];
                                       var189 = true;
                                       var133[0] = var102;
                                       int[] var111 = var133;
                                       int var43 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 5, 5, false, var13, var111);
                                       var102 = var111[0];
                                       arg10[0] = var43 > 9999;
                                    }

                                    var22 = 3;
                                    var115 = var38;
                                 }

                                 if (var115 <= 2) {
                                    var26 += var26 < 30 ? 2000 : 1900;
                                    var115 = var38;
                                    break label907;
                                 }
                                 break;
                              case 'z':
                                 if (var33 != -1) {
                                    return false;
                                 }

                                 if (arg0.charAt(var15) == '+') {
                                    var33 = 0;
                                 } else {
                                    if (arg0.charAt(var15) != '-') {
                                       return false;
                                    }

                                    var33 = 1;
                                 }

                                 var15++;
                                 if (var22 == 0) {
                                    int[] var128 = new int[1];
                                    boolean var186 = true;
                                    var128[0] = var38;
                                    int[] var70 = var128;
                                    var34 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, false, var13, var70);
                                    var115 = var38 = var128[0];
                                    break label907;
                                 }

                                 if (var22 == 1) {
                                    int[] var126 = new int[1];
                                    boolean var185 = true;
                                    var126[0] = var38;
                                    int[] var69 = var126;
                                    var34 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var69);
                                    var115 = var38 = var126[0];
                                    break label907;
                                 }

                                 int[] var125 = new int[1];
                                 boolean var184 = true;
                                 var125[0] = var38;
                                 int[] var68 = var125;
                                 var34 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, true, var68);
                                 var38 = var125[0];
                                 var15 += var38;
                                 if (var38 < 0) {
                                    return false;
                                 }

                                 int var57 = 0;
                                 var68[0] = var57;
                                 boolean var101 = var15 < arg0.length() && Character.isDigit(arg0.charAt(var15))
                                    || spr_u322E__u20DE__u233E__uFEFF__u2014_(arg0, var15, arg6, (boolean)arg3, var68);
                                 var57 = var68[0];
                                 if (var101) {
                                    var15 += var57;
                                    var68[0] = var57;
                                    var35 = spr_uFE3B__u2440__uFEFF__u2014_(arg0, var15, 1, 2, true, var13, var68);
                                    if ((var38 = var68[0]) < 0) {
                                       return false;
                                    }
                                 } else {
                                    if (!var14) {
                                       return false;
                                    }

                                    var38 = 0;
                                 }
                           }

                           var115 = var38;
                        }

                        if (var115 < 0) {
                           return false;
                        }

                        var15 += var38;
                        if (!arg3 && !var14) {
                           switch (var48.charAt(var50)) {
                              case 'F':
                              case 'f':
                              case 'm':
                              case 's':
                              case 'z':
                                 

                                 if (arg0.length() > var15 && arg0.charAt(var15) == 'Z' && (var50 + 1 == var48.length() || var48.charAt(var50 + 1) != 'Z')) {
                                    var15++;
                                    var11 = true;
                                 }
                           }
                        }

                        var50 = var50 + var22 + 1;
                        var22 = 0;
                        var115 = var15;
                     }
                  } else {
                     var15++;
                     var22 = 0;
                     if (!arg3 || (arg7 & 4) != 0) {
                        int var66;
                        var115 = var66 = var15;

                        while (var115 < arg0.length() && (sprmbka.spr_u215B__u2446__uFEFF__u2014_(arg0.charAt(var66)) || arg0.charAt(var66) == ',')) {
                           var115 = ++var66;
                        }

                        var15 = var66;
                        var115 = var66 = var50;

                        while (var115 < var48.length() && (sprmbka.spr_u215B__u2446__uFEFF__u2014_(var48.charAt(var66)) || var48.charAt(var66) == ',')) {
                           var115 = ++var66;
                        }

                        var50 = var66;
                        if (!arg3 && var50 < var48.length() && var48.charAt(var50) == '/') {
                           int[] var124 = new int[1];
                           boolean var183 = true;
                           var124[0] = var38;
                           int[] var100 = var124;
                           boolean var110 = !spr_u2447__u2440__uFEFF__u2014_(arg0, var15, arg6, (boolean)arg3, var100);
                           var38 = var100[0];
                           if (var110) {
                              var50++;
                           }
                        }
                        continue label979;
                     }

                     if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_(var48.charAt(var50))) {
                        return false;
                     }

                     var50++;
                     var115 = var15;
                  }
               } else {
                  if (var14 && var22 == 0) {
                     var17 = var36 && arg1.charAt(arg1.length() - 1) == 'T';
                     if (var36 || !"".equals(var16)) {
                        var50 = 0;
                        var48 = var36 ? (var16 = arg2) : (var16 = "");
                        var49 = var48.length();
                        var36 = false;
                        var115 = var15;
                        continue;
                     }

                     var115 = var50;
                     break;
                  }

                  var115 = var50;
                  break;
               }
            }

            if (var115 + 1 < var49 && var48.charAt(var50) == '.' && var48.charAt(var50 + 1) == 'F') {
               var115 = ++var50;

               while (var115 < var49 && var48.charAt(var50) == 'F') {
                  var115 = ++var50;
               }
            }

            var115 = var50;

            while (var115 < var49 && var48.charAt(var50) == 'K') {
               var115 = ++var50;
            }

            if (var50 < var49) {
               return false;
            }

            if (arg0.length() > var15) {
               if (var15 == 0) {
                  return false;
               }

               if (Character.isDigit(arg0.charAt(var15)) && Character.isDigit(arg0.charAt(var15 - 1))) {
                  return false;
               }

               if (Character.isLetter(arg0.charAt(var15)) && Character.isLetter(arg0.charAt(var15 - 1))) {
                  return false;
               }

               arg9[0] = true;
               return false;
            }

            if (var27 == -1) {
               var27 = 0;
            }

            if (var28 == -1) {
               var28 = 0;
            }

            if (var29 == -1) {
               var29 = 0;
            }

            if (var30 == -1.0) {
               var30 = 0.0;
            }

            label695: {
               if (var23 == -1 && var25 == -1 && var26 == -1) {
                  if ((arg7 & 8) != 0) {
                     var23 = 1;
                     var25 = 1;
                     var26 = 1;
                     var115 = var23;
                     break label695;
                  }

                  var23 = spr_u2026__u2440__uFEFF__u2014_().spr_u2541__u2013__uFEFF__u2014_();
                  var25 = spr_u2026__u2440__uFEFF__u2014_().spr_u2122__u233E__uFEFF__u2014_();
                  var26 = spr_u2026__u2440__uFEFF__u2014_().spr_u2580__uFEFF__u2014__uFEFF__u2014_();
               }

               var115 = var23;
            }

            if (var115 == -1) {
               var23 = 1;
            }

            if (var25 == -1) {
               var25 = 1;
            }

            label684: {
               if (var26 == -1) {
                  if ((arg7 & 8) != 0) {
                     var26 = 1;
                     var115 = var32;
                     break label684;
                  }

                  var26 = spr_u2026__u2440__uFEFF__u2014_().spr_u2580__uFEFF__u2014__uFEFF__u2014_();
               }

               var115 = var32;
            }

            label678: {
               if (var115 == 0) {
                  if (var27 >= 12 && var37 && arg3) {
                     return false;
                  }

                  if (var27 == 12) {
                     var27 = 0;
                     var115 = var26;
                     break label678;
                  }
               } else if (var32 == 1 && var27 < 12) {
                  if (var37 && arg3) {
                     return false;
                  }

                  var27 += 12;
               }

               var115 = var26;
            }

            if (var115 >= 1
               && var26 <= 9999
               && var25 >= 1
               && var25 <= 12
               && var23 >= 1
               && var23 <= spr_u252F__u2440__uFEFF__u2014_(var26, var25)
               && var27 >= 0
               && var27 <= 23
               && var28 >= 0
               && var28 <= 59
               && var29 >= 0
               && var29 <= 59) {
               arg4[0] = new sprgtja(var26, var25, var23, var27, var28, var29, 0);
               arg4[0].spr_u25A0__u233E__uFEFF__u2014_(var30).spr_u2328__u2440__uFEFF__u2014_(arg4[0]);
               if (var24 != -1 && var24 != arg4[0].spr_u2516__u2440__uFEFF__u2014_()) {
                  return false;
               }

               label658: {
                  if (var33 == -1) {
                     if (!spr_u215E__u233E__uFEFF__u2014_(arg4[0], spr_u2042_)) {
                        try {
                           arg5[0] = new sprnuja(arg4[0].spr_u215C__u2530_());
                        } catch (sprcqq var44) {
                           var115 = arg7;
                           break label658;
                        }

                        var115 = arg7;
                        break label658;
                     }
                  } else {
                     label1043: {
                        if (var35 == -1) {
                           var35 = 0;
                        }

                        if (var34 == -1) {
                           var34 = 0;
                        }

                        if (var33 == 1) {
                           var34 = -var34;
                           var35 = -var35;
                        }

                        try {
                           arg5[0] = new sprnuja(arg4[0].spr_u215C__u2530_(), new sprfoha(var34, var35, 0));
                        } catch (sprcqq var45) {
                           break label1043;
                        }

                        var115 = arg7;
                        break label658;
                     }
                  }

                  var115 = arg7;
               }

               boolean var61;
               boolean var178;
               label636: {
                  var61 = (var115 & 16) != 0;
                  if (var33 != -1) {
                     long var63;
                     if ((var63 = spr_u21A0__u2444__uFEFF__u2014_(arg4[0], arg5[0].spr_u257B__u00A7_()).spr_u2522__u21C7__uFEFF__u2014_()) < 0L) {
                        var63 += 864000000000L;
                     }

                     arg4[0] = new sprgtja(var63, 1L);
                     if ((arg7 & 128) != 0) {
                        arg4[0].spr_u3181__u233E__uFEFF__u2014_().spr_u2328__u2440__uFEFF__u2014_(arg4[0]);
                     }
                  } else {
                     if (var11 || (arg7 & 64) != 0) {
                        arg4[0].spr_u2023_ |= 4611686018427387904L;
                        var178 = var61;
                        break label636;
                     }

                     if ((arg7 & 32) != 0) {
                        arg4[0].spr_u2023_ |= Long.MIN_VALUE;
                     }
                  }

                  var178 = var61;
               }

               boolean var64 = !var178 && (arg7 & 128) == 0;
               if ((int)(arg4[0].spr_u2023_ >> 62) != 0L) {
                  if (var61) {
                     arg4[0].spr_u25A5__u2440__uFEFF__u2014_().spr_u2328__u2440__uFEFF__u2014_(arg4[0]);
                  } else if (var64) {
                     arg4[0].spr_u3181__u233E__uFEFF__u2014_().spr_u2328__u2440__uFEFF__u2014_(arg4[0]);
                  }
               }

               return true;
            }

            return false;
         }
      }
   }

      public java.lang.Object clone() {
      com.spire.presentation.packages.sprgtja recoveredValue0 = ((com.spire.presentation.packages.sprgtja)(this)).spr_u215C__u2530_();
      return (java.lang.Object)(recoveredValue0);
   }


      public static com.spire.presentation.packages.sprgtja spr_u2021__u2444__uFEFF__u2014_(java.util.Date arg0) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprgtja recoveredValue1 = new com.spire.presentation.packages.sprgtja();
         return (com.spire.presentation.packages.sprgtja)(recoveredValue1);
      }
      long recoveredValue2 = ((java.util.Date)(arg0)).getTime();
      long recoveredValue3 = recoveredValue2;
      java.util.TimeZone recoveredValue4 = java.util.TimeZone.getDefault();
      int recoveredValue5 = ((java.util.TimeZone)(recoveredValue4)).getOffset((long)(recoveredValue3));
      long recoveredValue6 = (long)(recoveredValue5);
      long recoveredValue7 = (recoveredValue3 + recoveredValue6);
      long recoveredValue8 = com.spire.presentation.packages.sprgtja.spr_u21A1__u2444__uFEFF__u2014_((long)(recoveredValue7));
      long recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprgtja recoveredValue11 = new com.spire.presentation.packages.sprgtja((long)(recoveredValue9), (long)(0L));
      return (com.spire.presentation.packages.sprgtja)(recoveredValue11);
   }


   public static long spr_u21A1__u2444__uFEFF__u2014_/* $VF was: spr↡⑄﻿— */(long i) {
      long j;
      if ((j = 62135596800000L + i) < 0L) {
         j = 0L;
      }

      return j * 10000L;
   }

   public Locale spr_u250B__u2022_/* $VF was: spr┋• */() {
      return this.spr_u222D_;
   }

   public static boolean spr_u2541__u2440__uFEFF__u2014_/* $VF was: spr╁⑀﻿— */(String s, String s1, sprcta sprcta, int i, sprgtja[] asprgtja) {
      String[] astring1 = new String[1];
      boolean flag = true;
      String[] astring = astring1;
      astring[0] = s1;
      return spr_u2531__u2440__uFEFF__u2014_/* $VF was: spr┱⑀﻿— */(s, astring, sprcta, i, asprgtja);
   }

   public sprgtja spr_u25A5__u2440__uFEFF__u2014_/* $VF was: spr▥⑀﻿— */() {
      if (this.spr_u25A5__u2530_/* $VF was: spr▥┰ */() == 1L) {
         return this;
      } else {
         long i;
         if ((i = this.spr_u2476__u2440__uFEFF__u2014_/* $VF was: spr⑶⑀﻿— */()) > 3155378975999999999L) {
            return new sprgtja(3155378975999999999L, 1L);
         } else {
            return i < 0L ? new sprgtja(0L, 1L) : new sprgtja(i, 1L);
         }
      }
   }

   public String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      return this.spr_u21A1__u00A7_/* $VF was: spr↡§ */(s, null);
   }

   public static int spr_u252F__u2440__uFEFF__u2014_/* $VF was: spr┯⑀﻿— */(int i, int j) {
      if (j >= 1 && j <= 12) {
         int[] aint = spr_u21C7__u2326__uFEFF__u2014_/* $VF was: spr⇇⌦﻿— */(i) ? spr_u201C_ : spr_u222E_;
         return aint[j] - aint[j - 1];
      } else {
         throw new sprawja("month", sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fsehc<fixh+~n<iy\u007fknye<drn<jro<\u007fknp}y%"));
      }
   }

      public static boolean spr_u2520__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (arg1 == null) {
            return ((1 & 1) != 0);
         } else {
            long recoveredValue0 = arg0.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue1 = arg1.spr_u203C__u2440__uFEFF__u2014_();
            int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
            if (!(recoveredValue2 < 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }


   public static sprgtja spr_u2026__u2440__uFEFF__u2014_/* $VF was: spr…⑀﻿— */() {
      return spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   public static sprgtja spr_u2542__u2440__uFEFF__u2014_/* $VF was: spr╂⑀﻿— */(String s, String s1, sprcta sprcta) {
      return spr_u3027__u233E__uFEFF__u2014_/* $VF was: spr〧⌾﻿— */(s, s1, sprcta, 0);
   }

   public static boolean spr_u253B__u2440__uFEFF__u2014_/* $VF was: spr┻⑀﻿— */(
      String s, sprcta sprcta, int i, sprgtja[] asprgtja, sprnuja[] asprnuja, boolean j, RuntimeException[] aruntimeexception
   ) {
      boolean flag16 = false;
      asprnuja[0] = new sprnuja(0L, sprfoha.spr_u201D_.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      if (s != null && s.length() != 0) {
         if (sprcta == null) {
            sprcta = sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */();
         }

         sprmeja sprmeja;
         String[] astring;
         if ((astring = spr_u215B__u2440__uFEFF__u2014_/* $VF was: spr⅛⑀﻿— */(sprmeja = com.spire.presentation.packages.sprmeja.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta))) == null) {
            spr_u2042_.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(asprgtja[0]);
            return false;
         }

         boolean flag = false;

         int k;
         for (int i3 = k = 0; i3 < astring.length; i3 = ++k) {
            String s1 = astring[k];
            boolean flag1 = false;
            boolean[] aboolean7 = new boolean[1];
            boolean flag15 = true;
            aboolean7[0] = flag1;
            boolean[] aboolean = aboolean7;
            boolean[] aboolean8 = new boolean[1];
            flag15 = true;
            aboolean8[0] = flag;
            boolean[] aboolean1 = aboolean8;
            boolean flag2 = spr_u254B__u2440__uFEFF__u2014_/* $VF was: spr╋⑀﻿— */(s, s1, "", false, asprgtja, asprnuja, sprmeja, i, true, aboolean, aboolean1);
            flag1 = aboolean[0];
            flag = aboolean8[0];
            if (flag2) {
               return true;
            }

            int l;
            if (flag1) {
               for (int l1 = l = 0; l1 < spr_u224B_.length; l1 = ++l) {
                  aboolean[0] = flag1;
                  aboolean1[0] = flag;
                  boolean flag3 = spr_u254B__u2440__uFEFF__u2014_/* $VF was: spr╋⑀﻿— */(s, s1, spr_u224B_[l], false, asprgtja, asprnuja, sprmeja, i, true, aboolean, aboolean1);
                  flag1 = aboolean[0];
                  flag = aboolean1[0];
                  if (flag3) {
                     return true;
                  }
               }
            }
         }

         k = sprmeja.spr_u222F__u232C__uFEFF__u2014_/* $VF was: spr∯⌬﻿— */().indexOf(100);
         int j1 = sprmeja.spr_u222F__u232C__uFEFF__u2014_/* $VF was: spr∯⌬﻿— */().indexOf(77);
         if (k != -1 && j1 != -1) {
            boolean flag8 = k < j1;
            String[] astring1 = flag8 ? spr_u201D_ : spr_u2242_;

            int k1;
            for (int i2 = k1 = 0; i2 < astring1.length; i2 = ++k1) {
               boolean flag9 = false;
               boolean[] aboolean9 = new boolean[1];
               boolean flag12 = true;
               aboolean9[0] = flag9;
               boolean[] aboolean3 = aboolean9;
               boolean[] aboolean10 = new boolean[1];
               flag12 = true;
               aboolean10[0] = flag;
               boolean[] aboolean4 = aboolean10;
               boolean flag4 = spr_u254B__u2440__uFEFF__u2014_/* $VF was: spr╋⑀﻿— */(s, astring1[k1], "", false, asprgtja, asprnuja, sprmeja, i, true, aboolean3, aboolean4);
               flag9 = aboolean3[0];
               flag = aboolean10[0];
               if (flag4) {
                  return true;
               }
            }

            for (int j2 = k1 = 0; j2 < spr_u224B_.length; j2 = ++k1) {
               String s2 = spr_u224B_[k1];
               boolean flag11 = false;
               boolean[] aboolean11 = new boolean[1];
               boolean flag13 = true;
               aboolean11[0] = flag11;
               boolean[] aboolean5 = aboolean11;
               boolean[] aboolean12 = new boolean[1];
               flag13 = true;
               aboolean12[0] = flag;
               boolean[] aboolean6 = aboolean12;
               boolean flag5 = spr_u254B__u2440__uFEFF__u2014_/* $VF was: spr╋⑀﻿— */(s, s2, "", false, asprgtja, asprnuja, sprmeja, i, false, aboolean5, aboolean6);
               flag11 = aboolean5[0];
               flag = aboolean12[0];
               if (flag5) {
                  return true;
               }

               if (flag11) {
                  int i1;
                  for (int k2 = i1 = 0; k2 < astring1.length; k2 = ++i1) {
                     aboolean5[0] = flag11;
                     aboolean6[0] = flag;
                     boolean flag6 = spr_u254B__u2440__uFEFF__u2014_/* $VF was: spr╋⑀﻿— */(s, s2, astring1[i1], false, asprgtja, asprnuja, sprmeja, i, false, aboolean5, aboolean6);
                     flag11 = aboolean5[0];
                     flag = aboolean6[0];
                     if (flag6) {
                        return true;
                     }
                  }

                  for (int l2 = i1 = 0; l2 < astring.length; l2 = ++i1) {
                     String s3;
                     String s4 = s3 = astring[i1];
                     if (s4.charAt(s4.length() - 1) != 'T') {
                        aboolean5[0] = flag11;
                        aboolean6[0] = flag;
                        boolean flag7 = spr_u254B__u2440__uFEFF__u2014_/* $VF was: spr╋⑀﻿— */(s, s2, s3, false, asprgtja, asprnuja, sprmeja, i, false, aboolean5, aboolean6);
                        flag11 = aboolean5[0];
                        flag = aboolean6[0];
                        if (flag7) {
                           return true;
                        }
                     }
                  }
               }
            }

            boolean[] aboolean13 = new boolean[1];
            boolean flag14 = true;
            aboolean13[0] = flag;
            boolean[] aboolean2 = aboolean13;
            boolean flag10 = spr_u322B__u20E1__u233E__uFEFF__u2014_/* $VF was: spr㈫⃡⌾﻿— */(
               s, sprmeja.spr_u2594__u232B__uFEFF__u2014_/* $VF was: spr▔⌫﻿— */(), sprmeja, i, asprgtja, false, aboolean2, (boolean)j, aruntimeexception
            );
            flag = aboolean13[0];
            if (flag10) {
               return true;
            }

            if (!j) {
               return false;
            }

            aruntimeexception[0] = new sprrpha("String was not recognized as a valid DateTime.");
            return false;
         } else {
            spr_u2042_.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(asprgtja[0]);
            if (j) {
               String s5 = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019.29$|9:v192\"4v=88v87(3|?/v29(v83:?238v>/|-l+");
               Object[] aobject = new Object[1];
               boolean flag17 = true;
               aobject[0] = sprmeja.spr_u222F__u232C__uFEFF__u2014_/* $VF was: spr∯⌬﻿— */();
               aruntimeexception[0] = new sprrpha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s5, aobject));
            }

            return false;
         }
      } else {
         if (j) {
            aruntimeexception[0] = new sprrpha("String was not recognized as a valid DateTime.");
         }

         spr_u2042_.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(asprgtja[0]);
         return false;
      }
   }

   @Override
   public String spr_u21A1__u00A7_/* $VF was: spr↡§ */(String s, sprcta sprcta) {
      sprmeja sprmeja = com.spire.presentation.packages.sprmeja.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta);
      if (s == null || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, "")) {
         s = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("L");
      }

      boolean flag = false;
      boolean flag1 = false;
      if (s.length() == 1) {
         char c0 = s.charAt(0);
         boolean[] aboolean2 = new boolean[1];
         boolean flag2 = true;
         aboolean2[0] = flag;
         boolean[] aboolean = aboolean2;
         aboolean2 = new boolean[1];
         flag2 = true;
         aboolean2[0] = flag1;
         boolean[] aboolean1 = aboolean2;
         s = sprumja.spr_u322C__u20DD__u233E__uFEFF__u2014_/* $VF was: spr㈬⃝⌾﻿— */(c0, sprmeja, aboolean, aboolean1);
         flag = aboolean[0];
         flag1 = aboolean1[0];
         if (c0 == 'U') {
            return sprumja.spr_u2550__u2440__uFEFF__u2014_/* $VF was: spr═⑀﻿— */(this.spr_u25A5__u2440__uFEFF__u2014_/* $VF was: spr▥⑀﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(), s, sprmeja);
         }

         if (s == null) {
            throw new sprrpha(
               sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("03$17(v5%|83\"|923|9:v(>9v:9.;=\"|%,3??:?9$|547.7?\"9$/v83:?238v:9.v\u00187(3\b?13\u001a9.;=\"\u00158:9")
            );
         }
      }

      return sprumja.spr_u2550__u2440__uFEFF__u2014_/* $VF was: spr═⑀﻿— */(this.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), s, sprmeja);
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprgtja && spr_u215E__u233E__uFEFF__u2014_/* $VF was: spr⅞⌾﻿— */(this, (sprgtja)object);
   }

   public int spr_u2508__u2590_/* $VF was: spr┈▐ */() {
      return this.hashCode();
   }

   public int spr_u233E__u2440__uFEFF__u2014_/* $VF was: spr⌾⑀﻿— */() {
      return (int)(this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */() / 10000000L % 60L);
   }

      public static int spr_u2529__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1)))) {
         return (int)(0);
      }
      if (arg0 != null) {
         if (arg1 != null) {
            long recoveredValue0 = arg0.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue1 = recoveredValue0;
            long recoveredValue2 = arg1.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue3 = recoveredValue2;
            int recoveredValue4 = (recoveredValue1 > recoveredValue3 ? 1 : recoveredValue1 == recoveredValue3 ? 0 : -1);
            if (!(recoveredValue4 <= 0)) {
               return (int)(1);
            }
            int recoveredValue5 = (recoveredValue1 > recoveredValue3 ? 1 : recoveredValue1 == recoveredValue3 ? 0 : -1);
            if (!(recoveredValue5 >= 0)) {
               return (int)(-1);
            }
            return (int)(0);
         } else {
            com.spire.presentation.packages.sprgtja recoveredValue6 = com.spire.presentation.packages.sprgtja.spr_u2042_;
            com.spire.presentation.packages.sprgtja recoveredValue7 = ((com.spire.presentation.packages.sprgtja)(recoveredValue6)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprgtja recoveredValue8 = recoveredValue7;
            long recoveredValue9 = arg0.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue10 = recoveredValue9;
            long recoveredValue11 = recoveredValue8.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (recoveredValue10 > recoveredValue12 ? 1 : recoveredValue10 == recoveredValue12 ? 0 : -1);
            if (!(recoveredValue13 <= 0)) {
               return (int)(1);
            }
            int recoveredValue14 = (recoveredValue10 > recoveredValue12 ? 1 : recoveredValue10 == recoveredValue12 ? 0 : -1);
            if (!(recoveredValue14 >= 0)) {
               return (int)(-1);
            }
            return (int)(0);
         }
      } else {
         com.spire.presentation.packages.sprgtja recoveredValue15 = com.spire.presentation.packages.sprgtja.spr_u2042_;
         com.spire.presentation.packages.sprgtja recoveredValue16 = ((com.spire.presentation.packages.sprgtja)(recoveredValue15)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprgtja recoveredValue17 = recoveredValue16;
         if (arg1 != null) {
            long recoveredValue18 = recoveredValue17.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue19 = recoveredValue18;
            long recoveredValue20 = arg1.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue21 = recoveredValue20;
            int recoveredValue22 = (recoveredValue19 > recoveredValue21 ? 1 : recoveredValue19 == recoveredValue21 ? 0 : -1);
            if (!(recoveredValue22 <= 0)) {
               return (int)(1);
            }
            int recoveredValue23 = (recoveredValue19 > recoveredValue21 ? 1 : recoveredValue19 == recoveredValue21 ? 0 : -1);
            if (!(recoveredValue23 >= 0)) {
               return (int)(-1);
            }
            return (int)(0);
         } else {
            com.spire.presentation.packages.sprgtja recoveredValue24 = com.spire.presentation.packages.sprgtja.spr_u2042_;
            com.spire.presentation.packages.sprgtja recoveredValue25 = ((com.spire.presentation.packages.sprgtja)(recoveredValue24)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprgtja recoveredValue26 = recoveredValue25;
            long recoveredValue27 = recoveredValue17.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue28 = recoveredValue27;
            long recoveredValue29 = recoveredValue26.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue30 = recoveredValue29;
            int recoveredValue31 = (recoveredValue28 > recoveredValue30 ? 1 : recoveredValue28 == recoveredValue30 ? 0 : -1);
            if (!(recoveredValue31 <= 0)) {
               return (int)(1);
            }
            int recoveredValue32 = (recoveredValue28 > recoveredValue30 ? 1 : recoveredValue28 == recoveredValue30 ? 0 : -1);
            if (!(recoveredValue32 >= 0)) {
               return (int)(-1);
            }
            return (int)(0);
         }
      }
   }


   public static String spr_u2550__u2440__uFEFF__u2014_/* $VF was: spr═⑀﻿— */(sprgtja sprgtja, String s, sprmeja sprmeja) {
      if (sprgtja == null) {
         throw new sprdmia();
      } else {
         return sprgtja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(s, sprmeja);
      }
   }

   public long spr_u25A9__u2021_/* $VF was: spr▩‡ */() {
      return (this.spr_u2023_ & Long.MIN_VALUE) != 0L ? this.spr_u25A5__u2440__uFEFF__u2014_/* $VF was: spr▥⑀﻿— */().spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() | Long.MIN_VALUE : this.spr_u2023_;
   }

   public static long spr_u25CD__u2440__uFEFF__u2014_/* $VF was: spr◍⑀﻿— */(sprgtja sprgtja) {
      return sprgtja == null ? 0L : sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */();
   }

   public static sprgtja spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u233E__uFEFF__u2014_/* $VF was: spr□⌾﻿— */(s, sprcta, 7);
   }

   public sprgtja(int i, int j, int k, int l, int i1, int j1, int k1, long l1) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      long i2 = spr_u2243__u2440__uFEFF__u2014_/* $VF was: spr≃⑀﻿— */(i, j, k) + spr_u2513__u2326__uFEFF__u2014_/* $VF was: spr┓⌦﻿— */(l, i1, j1);
      if (k1 >= 0 && k1 < 1000) {
         if ((i2 = i2 + k1 * 10000L) < 0L || i2 > 3155378975999999999L) {
            throw new sprquha(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017.1\u0003\u0012=\"9\u00025;9\u0004=8;3"));
         }

         if (l1 >= 0L && l1 <= 2L) {
            this.spr_u2023_ = i2 | l1 << 62;
         } else {
            throw new sprquha(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Br}}guo<O}\u007fy_ufy@uex+jjp~y%"));
         }
      } else {
         throw new sprawja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("fugpbon\u007fdro"));
      }
   }

   public long spr_u2506__u2440__uFEFF__u2014_/* $VF was: spr┆⑀﻿— */() {
      return this.spr_u2023_;
   }

   public static String spr_u224C__u2440__uFEFF__u2014_/* $VF was: spr≌⑀﻿— */(String s) {
      StringBuffer stringbuffer = new StringBuffer();
      String[] astring = s.split(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("t"));

      int i;
      for (int l = i = 0; l < astring.length; l = ++i) {
         if (i % 2 != 0) {
            stringbuffer.append(astring[i]);
            stringbuffer.append(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("t"));
         } else {
            String[] astring1 = astring[i].split(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */(","));
            StringBuffer stringbuffer1 = new StringBuffer();

            int j;
            for (int k = j = 0; k < astring1.length; k = ++j) {
               if (j % 2 == 0) {
                  stringbuffer1.append(
                     astring1[j]
                        .replaceAll(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8282"), sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("YNYN"))
                        .replaceAll(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("282"), sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("NYN"))
                        .replaceAll("f", sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005"))
                        .replaceAll("g", sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("L"))
                        .replaceAll("t", "a")
                        .replaceAll("h", sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d"))
                        .replaceAll("z", sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q"))
                        .replaceAll(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0006\f"), "z")
                  );
                  if (j < astring1.length - 1) {
                     stringbuffer1.append(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */(","));
                  }
               } else {
                  stringbuffer1.append(astring1[j]);
                  stringbuffer1.append(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q"));
               }
            }

            stringbuffer.append(stringbuffer1);
            if (i < astring.length - 1) {
               stringbuffer.append(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */(")"));
            }
         }
      }

      return stringbuffer.toString();
   }

   public sprfoha spr_u2511__u2440__uFEFF__u2014_/* $VF was: spr┑⑀﻿— */(sprgtja sprgtja) {
      return spr_u222B__u2440__uFEFF__u2014_/* $VF was: spr∫⑀﻿— */(this, sprgtja);
   }

   public sprgtja(int i, int j, int k, int l, int i1, int j1, int k1, sprwcja sprwcja, long l1) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      if (sprwcja == null) {
         throw new sprkyja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fjpnro}y"));
      }

      long i2 = sprwcja.spr_u2476__u232B__uFEFF__u2014_/* $VF was: spr⑶⌫﻿— */(i, j, k, l, i1, j1, 0).spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */();
      if (k1 >= 0 && k1 < 1000) {
         if ((i2 = i2 + k1 * 10000L) < 0L || i2 > 3155378975999999999L) {
            throw new sprquha(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("JnlCO}\u007fy_ufyY}e{n"));
         }

         if (l1 >= 0L && l1 <= 2L) {
            this.spr_u2023_ = i2 | l1 << 62;
         } else {
            throw new sprquha("kind");
         }
      } else {
         throw new sprawja(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(";5:0?/3?922"));
      }
   }

   public static sprgtja spr_u25A1__u233E__uFEFF__u2014_/* $VF was: spr□⌾﻿— */(String s, sprcta sprcta, int i) {
      if (s == null) {
         throw new sprkyja("s");
      } else {
         sprgtja sprgtja = new sprgtja();
         sprnuja sprnuja = new sprnuja();
         Object object = null;
         sprgtja[] asprgtja1 = new sprgtja[1];
         boolean flag1 = true;
         asprgtja1[0] = sprgtja;
         sprgtja[] asprgtja = asprgtja1;
         sprnuja[] asprnuja1 = new sprnuja[1];
         flag1 = true;
         asprnuja1[0] = sprnuja;
         sprnuja[] asprnuja = asprnuja1;
         RuntimeException[] aruntimeexception1 = new RuntimeException[1];
         flag1 = true;
         aruntimeexception1[0] = (RuntimeException)object;
         RuntimeException[] aruntimeexception = aruntimeexception1;
         boolean flag = !spr_u253B__u2440__uFEFF__u2014_/* $VF was: spr┻⑀﻿— */(s, sprcta, i, asprgtja, asprnuja, true, aruntimeexception);
         asprgtja[0].spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(sprgtja);
         asprnuja[0].spr_u2505__u2440__uFEFF__u2014_/* $VF was: spr┅⑀﻿— */(sprnuja);
         object = aruntimeexception[0];
         if (flag) {
            throw (RuntimeException)object;
         } else {
            return sprgtja;
         }
      }
   }

   public static boolean spr_u2590__u2440__uFEFF__u2014_/* $VF was: spr▐⑀﻿— */(String s, sprgtja[] asprgtja) {
      try {
         sprgtja sprgtja = spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         asprgtja[0] = sprgtja;
         return true;
      } catch (sprrpha sprrpha) {
         asprgtja[0] = spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         return false;
      }
   }

   public int spr_u2516__u2440__uFEFF__u2014_/* $VF was: spr┖⑀﻿— */() {
      return (int)((this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */() / 864000000000L + 1L) % 7L);
   }

   public sprgtja(int i, int j, int k, int l, int i1, int j1, int k1, sprwcja sprwcja) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      if (sprwcja == null) {
         throw new sprkyja(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?70322=$"));
      }

      long l1 = sprwcja.spr_u2476__u232B__uFEFF__u2014_/* $VF was: spr⑶⌫﻿— */(i, j, k, l, i1, j1, 0).spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */();
      if (k1 >= 0 && k1 < 1000) {
         if ((l1 = l1 + k1 * 10000L) >= 0L && l1 <= 3155378975999999999L) {
            this.spr_u2023_ = l1;
         } else {
            throw new sprquha(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017.1\u0003\u0012=\"9\u00025;9\u0004=8;3"));
         }
      } else {
         throw new sprawja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("fugpbon\u007fdro"));
      }
   }

   public double spr_u25A6__u233E__uFEFF__u2014_/* $VF was: spr▦⌾﻿— */() {
      return spr_u250D__u2440__uFEFF__u2014_/* $VF was: spr┍⑀﻿— */(this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */());
   }

   public static String spr_u3028__u233E__uFEFF__u2014_/* $VF was: spr〨⌾﻿— */(sprgtja sprgtja) {
      if (sprgtja == null) {
         throw new sprdmia();
      } else {
         return sprgtja.toString();
      }
   }

   public int spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(sprgtja sprgtja) {
      if (sprgtja == null) {
         return 1;
      } else {
         long i = sprgtja.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */();
         long j;
         if ((j = this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */()) > i) {
            return 1;
         } else {
            return j < i ? -1 : 0;
         }
      }
   }

   public sprgtja(int i, int j, int k, int l, int i1, int j1) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      this.spr_u2023_ = spr_u2243__u2440__uFEFF__u2014_/* $VF was: spr≃⑀﻿— */(i, j, k) + spr_u2513__u2326__uFEFF__u2014_/* $VF was: spr┓⌦﻿— */(l, i1, j1);
   }

   public sprgtja(int i, int j, int k, int l, int i1, int j1, int k1) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      long l1 = spr_u2243__u2440__uFEFF__u2014_/* $VF was: spr≃⑀﻿— */(i, j, k) + spr_u2513__u2326__uFEFF__u2014_/* $VF was: spr┓⌦﻿— */(l, i1, j1);
      if (k1 >= 0 && k1 < 1000) {
         if ((l1 = l1 + k1 * 10000L) >= 0L && l1 <= 3155378975999999999L) {
            this.spr_u2023_ = l1;
         } else {
            throw new sprquha(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("JnlCO}\u007fy_ufyY}e{n"));
         }
      } else {
         throw new sprawja(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(";5:0?/3?922"));
      }
   }

   public static sprgtja spr_u2042__u2444__uFEFF__u2014_/* $VF was: spr⁂⑄﻿— */(sprgtja sprgtja, long i) {
      return new sprgtja(sprgtja.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */(), i);
   }

   public String[] spr_u2530__u2440__uFEFF__u2014_/* $VF was: spr┰⑀﻿— */(char i, sprcta sprcta) {
      return this.spr_u21A1__u2440__uFEFF__u2014_/* $VF was: spr↡⑀﻿— */((char)i, sprmeja.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta));
   }

      public static boolean spr_u215E__u233E__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprgtja.spr_u25D0__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(arg0), (com.spire.presentation.packages.sprgtja)(arg1));
      return recoveredValue0;
   }


   public int spr_u2155__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅕﻿—﻿— */() {
      return (int)(this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */() / 36000000000L % 24L);
   }

   public long spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() {
      return this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */();
   }

   public sprgtja spr_u2519__u2440__uFEFF__u2014_/* $VF was: spr┙⑀﻿— */(double d0) {
      return this.spr_u2159__u233E__uFEFF__u2014_/* $VF was: spr⅙⌾﻿— */(d0, 86400000);
   }

   public static String spr_u21AE__u2444__uFEFF__u2014_/* $VF was: spr↮⑄﻿— */(sprgtja sprgtja, String s) {
      if (sprgtja == null) {
         throw new sprdmia();
      } else {
         return sprgtja.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(s);
      }
   }

   public long spr_u2103__u233E__uFEFF__u2014_/* $VF was: spr℃⌾﻿— */() {
      return this.spr_u25A5__u2440__uFEFF__u2014_/* $VF was: spr▥⑀﻿— */().spr_u201C__u2444__uFEFF__u2014_/* $VF was: spr“⑄﻿— */();
   }

   public String spr_u2586__u201C_/* $VF was: spr▆“ */(sprcta sprcta) {
      return this.spr_u21A1__u00A7_/* $VF was: spr↡§ */(null, sprcta);
   }

   public String spr_u25D1__u233E__uFEFF__u2014_/* $VF was: spr◑⌾﻿— */() {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */("t");
   }

      public static boolean spr_u2547__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprgtja.spr_u25D0__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(arg0), (com.spire.presentation.packages.sprgtja)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


      public static boolean spr_u00B6__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      if (arg0 == null) {
         return ((1 & 1) != 0);
      } else {
         if (arg1 == null) {
            return ((0 & 1) != 0);
         } else {
            long recoveredValue0 = arg0.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue1 = arg1.spr_u203C__u2440__uFEFF__u2014_();
            int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
            if (!(recoveredValue2 > 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }


   public String spr_u258E__u233E__uFEFF__u2014_/* $VF was: spr▎⌾﻿— */() {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */("d");
   }

   public static boolean spr_u21C7__u2326__uFEFF__u2014_/* $VF was: spr⇇⌦﻿— */(int i) {
      if (i >= 1 && i <= 9999) {
         return i % 4 == 0 && (i % 100 != 0 || i % 400 == 0);
      } else {
         throw new sprawja("year");
      }
   }

   public sprgtja spr_u2594__u233E__uFEFF__u2014_/* $VF was: spr▔⌾﻿— */(double d0) {
      return this.spr_u2159__u233E__uFEFF__u2014_/* $VF was: spr⅙⌾﻿— */(d0, 3600000);
   }

   public static Date spr_u2503__u2440__uFEFF__u2014_/* $VF was: spr┃⑀﻿— */(sprgtja sprgtja) {
      if (sprgtja == null) {
         return null;
      }

      long i;
      if (spr_u2042_.equals(sprgtja)) {
         i = spr_u232D_;
      } else {
         long j = sprgtja.spr_u2585__u2440__uFEFF__u2014_/* $VF was: spr▅⑀﻿— */();
         i = j - TimeZone.getDefault().getOffset(j);
      }

      return new Date(i);
   }

   public sprgtja(int i, int j, int k, int l, int i1, int j1, long k1) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      long l1 = spr_u2243__u2440__uFEFF__u2014_/* $VF was: spr≃⑀﻿— */(i, j, k) + spr_u2513__u2326__uFEFF__u2014_/* $VF was: spr┓⌦﻿— */(l, i1, j1);
      if (k1 >= 0L && k1 <= 2L) {
         this.spr_u2023_ = l1 | k1 << 62;
      } else {
         throw new sprquha(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Br}}guo<O}\u007fy_ufy@uex+jjp~y%"));
      }
   }

   public static sprgtja spr_u222D__u2440__uFEFF__u2014_/* $VF was: spr∭⑀﻿— */(long i) {
      switch ((int)(i >> 62)) {
         case 0:
            return new sprgtja(i, 0L);
         case 1:
            return new sprgtja(i & 4611686018427387903L, 1L);
         default:
            return new sprgtja(i & 4611686018427387903L, 1L).spr_u3181__u233E__uFEFF__u2014_/* $VF was: sprㆁ⌾﻿— */();
      }
   }

   public static sprgtja spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */() {
      return spr_uFE34__u2440__uFEFF__u2014_/* $VF was: spr︴⑀﻿— */(spr_u21A1__u2444__uFEFF__u2014_/* $VF was: spr↡⑄﻿— */(System.currentTimeMillis()) | 4611686018427387904L);
   }

   public int spr_u2553__u2440__uFEFF__u2014_/* $VF was: spr╓⑀﻿— */() {
      return (int)(this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */() / 10000L % 1000L);
   }

      public static boolean spr_u25D0__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprgtja.spr_u2529__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(arg0), (com.spire.presentation.packages.sprgtja)(arg1));
      if (!(recoveredValue0 != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public long spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      long i;
      if ((i = this.spr_u322F__u20E0__u233E__uFEFF__u2014_/* $VF was: spr㈯⃠⌾﻿— */()) == 0L) {
         return 0L;
      } else {
         return i == 4611686018427387904L ? 1L : 2L;
      }
   }

   public static sprgtja spr_u250E__u2523_/* $VF was: spr┎┣ */() {
      return spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */().spr_u3181__u233E__uFEFF__u2014_/* $VF was: sprㆁ⌾﻿— */();
   }

      public static com.spire.presentation.packages.sprfoha spr_u222B__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      com.spire.presentation.packages.sprfoha recoveredValue4 = new com.spire.presentation.packages.sprfoha((long)((((arg0.spr_u203C__u2440__uFEFF__u2014_()) - (arg1.spr_u203C__u2440__uFEFF__u2014_())))));
      return (com.spire.presentation.packages.sprfoha)(recoveredValue4);
   }


      public static boolean spr_u2545__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (arg1 == null) {
            return ((1 & 1) != 0);
         } else {
            long recoveredValue0 = arg0.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue1 = arg1.spr_u203C__u2440__uFEFF__u2014_();
            int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
            if (!(recoveredValue2 <= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }


   public sprgtja spr_u2557__u2031_/* $VF was: spr╗‱ */() {
      long i = this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */();
      return spr_uFE34__u2440__uFEFF__u2014_/* $VF was: spr︴⑀﻿— */(i - i % 864000000000L | this.spr_u322F__u20E0__u233E__uFEFF__u2014_/* $VF was: spr㈯⃠⌾﻿— */());
   }

   public static long spr_u258C__u2440__uFEFF__u2014_/* $VF was: spr▌⑀﻿— */() {
      return (System.currentTimeMillis() + 11644473600000L) * 10000L;
   }

   public String spr_u258D__u2440__uFEFF__u2014_/* $VF was: spr▍⑀﻿— */() {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012"));
   }

   public sprgtja spr_u257B__u2440__uFEFF__u2014_/* $VF was: spr╻⑀﻿— */(int i) {
      if (i >= -10000 && i <= 10000) {
         return this.spr_u215F__u2440__uFEFF__u2014_/* $VF was: spr⅟⑀﻿— */(i * 12);
      } else {
         throw new sprawja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("ryjnx"));
      }
   }

   public int spr_u2541__u2013__uFEFF__u2014_/* $VF was: spr╁–﻿— */() {
      return this.spr_uFE34__u2444__uFEFF__u2014_/* $VF was: spr︴⑄﻿— */(3);
   }

   public sprgtja spr_u2507__u21C7__uFEFF__u2014_/* $VF was: spr┇⇇﻿— */(sprfoha sprfoha) {
      return spr_u21A0__u2444__uFEFF__u2014_/* $VF was: spr↠⑄﻿— */(this, sprfoha);
   }

   public int spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() {
      return this.spr_uFE34__u2444__uFEFF__u2014_/* $VF was: spr︴⑄﻿— */(0);
   }

   public static long spr_u3004__u2440__uFEFF__u2014_/* $VF was: spr〄⑀﻿— */(double d0) {
      if (!(d0 >= 2958466.0) && !(d0 <= -657435.0)) {
         long i;
         if ((i = (long)(d0 * 8.64E7 + (d0 >= 0.0 ? 0.5 : -0.5))) < 0L) {
            i -= i % 86400000L * 2L;
         }

         if ((i = i + 59926435200000L) >= 0L && i < 315537897600000L) {
            return i * 10000L;
         } else {
            throw new sprquha(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("SgyJi\u007f<o}\u007fy+xbx+rdh+\u007fdr}yyh+hd<j<O}\u007fy_ufy+\u007fdnyyhhge%"));
         }
      } else {
         throw new sprquha(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00129(v=v03;70v\u0013:9\u0017)\"|2=\"9x"));
      }
   }

   public static sprgtja spr_u2339__u2440__uFEFF__u2014_/* $VF was: spr⌹⑀﻿— */(long i) {
      if (i >= 0L && i <= 2650467743999999999L) {
         long j = i + 504911232000000000L;
         return new sprgtja(j, 1L);
      } else {
         throw new sprawja(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(":?03\b?13"));
      }
   }

   public sprgtja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprgtja sprgtja = new sprgtja();
      sprgtja.spr_u2023_ = this.spr_u2023_;
      sprgtja.spr_u222D_ = this.spr_u222D_;
      return sprgtja;
   }

   public long spr_u2585__u2440__uFEFF__u2014_/* $VF was: spr▅⑀﻿— */() {
      return this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */() / 10000L - 62135596800000L;
   }

   public sprgtja spr_u3181__u233E__uFEFF__u2014_/* $VF was: sprㆁ⌾﻿— */() {
      if (this.spr_u25A5__u2530_/* $VF was: spr▥┰ */() == 2L) {
         return this;
      } else {
         long i;
         if ((i = this.spr_u2528__u2440__uFEFF__u2014_/* $VF was: spr┨⑀﻿— */()) > 3155378975999999999L) {
            return new sprgtja(3155378975999999999L, 2L);
         } else {
            return i < 0L ? new sprgtja(0L, 2L) : new sprgtja(i, 2L);
         }
      }
   }

   public static sprgtja spr_u3027__u233E__uFEFF__u2014_/* $VF was: spr〧⌾﻿— */(String s, String s1, sprcta sprcta, int i) {
      if (s1 == null) {
         throw new sprkyja("format");
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      String[] astring = astring1;
      astring[0] = s1;
      return spr_u2018__u2444__uFEFF__u2014_/* $VF was: spr‘⑄﻿— */(s, astring, sprcta, i);
   }

   public String spr_u2595__u233E__uFEFF__u2014_/* $VF was: spr▕⌾﻿— */() {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("_"));
   }

   public static boolean spr_u2531__u2440__uFEFF__u2014_/* $VF was: spr┱⑀﻿— */(String s, String[] astring, sprcta sprcta, int i, sprgtja[] asprgtja) {
      try {
         sprmeja sprmeja = com.spire.presentation.packages.sprmeja.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta);
         boolean[] aboolean1 = new boolean[1];
         boolean flag = true;
         aboolean1[0] = false;
         boolean[] aboolean = aboolean1;
         sprcqq[] asprcqq1 = new sprcqq[1];
         flag = true;
         asprcqq1[0] = null;
         sprcqq[] asprcqq = asprcqq1;
         return spr_u322B__u20E1__u233E__uFEFF__u2014_/* $VF was: spr㈫⃡⌾﻿— */(s, astring, sprmeja, i, asprgtja, true, aboolean, false, asprcqq);
      } catch (RuntimeException runtimeexception) {
         asprgtja[0] = spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         return false;
      }
   }

   public String[] spr_u322F__u20E0__u2440__uFEFF__u2014_/* $VF was: spr㈯⃠⑀﻿— */(char i) {
      return this.spr_u2530__u2440__uFEFF__u2014_/* $VF was: spr┰⑀﻿— */((char)i, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 16;
   }

   public sprgtja spr_uFEFF__u2014__u2440__uFEFF__u2014_/* $VF was: spr﻿—⑀﻿— */(double d0) {
      return this.spr_u2159__u233E__uFEFF__u2014_/* $VF was: spr⅙⌾﻿— */(d0, 60000);
   }

   public sprgtja() {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      this.spr_u2023_ = 0L;
   }

   public String[] spr_u252D__u2440__uFEFF__u2014_/* $VF was: spr┭⑀﻿— */(sprcta sprcta) {
      return this.spr_u2507__u2440__uFEFF__u2014_/* $VF was: spr┇⑀﻿— */(sprmeja.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta));
   }

   public int spr_u2122__u233E__uFEFF__u2014_/* $VF was: spr™⌾﻿— */() {
      return this.spr_uFE34__u2444__uFEFF__u2014_/* $VF was: spr︴⑄﻿— */(2);
   }

   public static String spr_u2504__u2440__uFEFF__u2014_/* $VF was: spr┄⑀﻿— */(sprgtja sprgtja, sprvfja sprvfja) {
      if (sprgtja == null) {
         throw new sprdmia();
      } else {
         return sprgtja.spr_u2586__u201C_/* $VF was: spr▆“ */(sprvfja);
      }
   }

   public int spr_u25A7__u233E__uFEFF__u2014_/* $VF was: spr▧⌾﻿— */() {
      return this.spr_uFE34__u2444__uFEFF__u2014_/* $VF was: spr︴⑄﻿— */(1);
   }

   public long spr_u201C__u2444__uFEFF__u2014_/* $VF was: spr“⑄﻿— */() {
      long i = (this.spr_u322F__u20E0__u233E__uFEFF__u2014_/* $VF was: spr㈯⃠⌾﻿— */() & Long.MIN_VALUE) != 0L
         ? this.spr_u25A5__u2440__uFEFF__u2014_/* $VF was: spr▥⑀﻿— */().spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */()
         : this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */();
      if ((i = i - 504911232000000000L) < 0L) {
         throw new sprawja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Es\u007f<j<}}guo<\\ue/9<Mugy_ufy%"));
      } else {
         return i;
      }
   }

   public static sprgtja spr_u21A0__u2444__uFEFF__u2014_/* $VF was: spr↠⑄﻿— */(sprgtja sprgtja, sprfoha sprfoha) {
      long i = sprgtja.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */();
      long j = sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */();
      if (i - 0L >= j && i - 3155378975999999999L <= j) {
         return spr_uFE34__u2440__uFEFF__u2014_/* $VF was: spr︴⑀﻿— */(i - j | sprgtja.spr_u322F__u20E0__u233E__uFEFF__u2014_/* $VF was: spr㈯⃠⌾﻿— */());
      } else {
         throw new sprawja("t");
      }
   }

   public static boolean spr_u2580__u2440__uFEFF__u2014_/* $VF was: spr▀⑀﻿— */(String s, sprcta sprcta, int i, sprgtja[] asprgtja) {
      if (s != null) {
         try {
            Object object = null;
            sprnuja sprnuja = new sprnuja();
            sprnuja[] asprnuja1 = new sprnuja[1];
            boolean flag = true;
            asprnuja1[0] = sprnuja;
            sprnuja[] asprnuja = asprnuja1;
            RuntimeException[] aruntimeexception1 = new RuntimeException[1];
            flag = true;
            aruntimeexception1[0] = (RuntimeException)object;
            RuntimeException[] aruntimeexception = aruntimeexception1;
            return spr_u253B__u2440__uFEFF__u2014_/* $VF was: spr┻⑀﻿— */(s, sprcta, i, asprgtja, asprnuja, false, aruntimeexception);
         } catch (sprcqq sprcqq) {
         }
      }

      spr_u2042_.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(asprgtja[0]);
      return false;
   }

   public boolean spr_u232E__u2440__uFEFF__u2014_/* $VF was: spr⌮⑀﻿— */() {
      return TimeZone.getDefault().inDaylightTime(spr_u2503__u2440__uFEFF__u2014_/* $VF was: spr┃⑀﻿— */(this));
   }

   public static sprgtja spr_u2551__u2440__uFEFF__u2014_/* $VF was: spr║⑀﻿— */(double d0) {
      return new sprgtja(spr_u3004__u2440__uFEFF__u2014_/* $VF was: spr〄⑀﻿— */(d0), 0L);
   }

   public sprgtja spr_u215F__u2440__uFEFF__u2014_/* $VF was: spr⅟⑀﻿— */(int i) {
      if (i >= -120000 && i <= 120000) {
         int j = this.spr_uFE34__u2444__uFEFF__u2014_/* $VF was: spr︴⑄﻿— */(0);
         int k = this.spr_uFE34__u2444__uFEFF__u2014_/* $VF was: spr︴⑄﻿— */(2);
         int l = this.spr_uFE34__u2444__uFEFF__u2014_/* $VF was: spr︴⑄﻿— */(3);
         int i1;
         int k1;
         if ((i1 = k - 1 + i) >= 0) {
            k = i1 % 12 + 1;
            k1 = j = j + i1 / 12;
         } else {
            k = 12 + (i1 + 1) % 12;
            k1 = j = j + (i1 - 11) / 12;
         }

         if (k1 >= 1 && j <= 9999) {
            int j1 = spr_u252F__u2440__uFEFF__u2014_/* $VF was: spr┯⑀﻿— */(j, k);
            if (l > j1) {
               l = j1;
            }

            return spr_uFE34__u2440__uFEFF__u2014_/* $VF was: spr︴⑀﻿— */(
               spr_u2243__u2440__uFEFF__u2014_/* $VF was: spr≃⑀﻿— */(j, k, l) + this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */() % 864000000000L | this.spr_u322F__u20E0__u233E__uFEFF__u2014_/* $VF was: spr㈯⃠⌾﻿— */()
            );
         } else {
            throw new IndexOutOfBoundsException(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("192\"4%"));
         }
      } else {
         throw new sprawja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("qdr\u007ftx"));
      }
   }

   public static sprgtja spr_u2517__u2440__uFEFF__u2014_/* $VF was: spr┗⑀﻿— */(sprgtja sprgtja, sprfoha sprfoha) {
      return sprgtja.spr_u215A__u21C7__uFEFF__u2014_/* $VF was: spr⅚⇇﻿— */(sprfoha);
   }

   public sprgtja spr_u215A__u21C7__uFEFF__u2014_/* $VF was: spr⅚⇇﻿— */(sprfoha sprfoha) {
      return this.spr_u2030__u2444__uFEFF__u2014_/* $VF was: spr‰⑄﻿— */(sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
   }

   public sprgtja(int i, int j, int k) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      this.spr_u2023_ = spr_u2243__u2440__uFEFF__u2014_/* $VF was: spr≃⑀﻿— */(i, j, k);
   }

   public String[] spr_u201D__u2440__uFEFF__u2014_/* $VF was: spr”⑀﻿— */() {
      return this.spr_u252D__u2440__uFEFF__u2014_/* $VF was: spr┭⑀﻿— */(sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public sprfoha spr_u3020__u233E__uFEFF__u2014_/* $VF was: spr〠⌾﻿— */() {
      return new sprfoha(this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */() % 864000000000L);
   }

   public sprgtja(long i, long j) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      if (i < 0L || i > 3155378975999999999L) {
         throw new sprawja(
            "ticks", sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b??=/v1#/\"|49v>3(!932v\u00187(3\b?13r\u001b58\n70#9x\b??=/v=88v\u00187(3\b?13r\u001b=.\n70#9x\b??=/x")
         );
      }

      if (j >= 0L && j <= 2L) {
         this.spr_u2023_ = i | j << 62;
      } else {
         throw new sprquha(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Br}}guo<O}\u007fy_ufy@uex+jjp~y%"));
      }
   }

   public sprgtja(long i, long j, boolean k) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      if (i < 0L || i > 3155378975999999999L) {
         throw new sprawja(
            "ticks", sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b??=/v1#/\"|49v>3(!932v\u00187(3\b?13r\u001b58\n70#9x\b??=/v=88v\u00187(3\b?13r\u001b=.\n70#9x\b??=/x")
         );
      }

      if (!spr_u21C7_ && j != 2L) {
         throw new AssertionError(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Uehnne}g<Hseo\u007fn~\u007f\u007fsy<bo+zdn+pd\u007fjp+hbqno+sepr"));
      }

      this.spr_u2023_ = i | (k ? -4611686018427387904L : Long.MIN_VALUE);
   }

   public sprgtja spr_u2030__u2444__uFEFF__u2014_/* $VF was: spr‰⑄﻿— */(long i) {
      long j = this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */();
      if (i <= 3155378975999999999L - j && i >= 0L - j) {
         return spr_uFE34__u2440__uFEFF__u2014_/* $VF was: spr︴⑀﻿— */(j + i | this.spr_u322F__u20E0__u233E__uFEFF__u2014_/* $VF was: spr㈯⃠⌾﻿— */());
      } else {
         throw new sprawja("value");
      }
   }

   public static sprgtja spr_u253E__u2440__uFEFF__u2014_/* $VF was: spr┾⑀﻿— */(long i) {
      return spr_u2339__u2440__uFEFF__u2014_/* $VF was: spr⌹⑀﻿— */(i).spr_u3181__u233E__uFEFF__u2014_/* $VF was: sprㆁ⌾﻿— */();
   }

   @Override
   public String toString() {
      return this.spr_u21A1__u00A7_/* $VF was: spr↡§ */(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011"), null);
   }

   public static String spr_u2578__u2440__uFEFF__u2014_/* $VF was: spr╸⑀﻿— */(sprgtja sprgtja, String s, sprvfja sprvfja) {
      if (sprgtja == null) {
         throw new sprdmia();
      } else {
         return sprgtja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(s, sprvfja);
      }
   }

   static {
      int[] aint = new int[13];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 31;
      aint[2] = 59;
      aint[3] = 90;
      aint[4] = 120;
      aint[5] = 151;
      aint[6] = 181;
      aint[7] = 212;
      aint[8] = 243;
      aint[9] = 273;
      aint[10] = 304;
      aint[11] = 334;
      aint[12] = 365;
      spr_u222E_ = aint;
      aint = new int[13];
      flag = true;
      aint[0] = 0;
      aint[1] = 31;
      aint[2] = 60;
      aint[3] = 91;
      aint[4] = 121;
      aint[5] = 152;
      aint[6] = 182;
      aint[7] = 213;
      aint[8] = 244;
      aint[9] = 274;
      aint[10] = 305;
      aint[11] = 335;
      aint[12] = 366;
      spr_u201C_ = aint;
      String[] astring = new String[7];
      flag = true;
      astring[0] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rere$Q$x_");
      astring[1] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/s\u001bs2");
      astring[2] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("F3rere$x_");
      astring[3] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011y%/%/s2");
      astring[4] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("erer;广;F;會;o;旮");
      astring[5] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%qqq\u0011qqq8\u0002");
      astring[6] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("erer;&;F;&;o");
      spr_u232C_ = astring;
      String[] astring1 = new String[12];
      flag = true;
      astring1[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%y\u0011y8\u0002");
      astring1[1] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("F3rere$x_");
      astring1[2] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/{帢{\u001b{杞{2{斳");
      astring1[3] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rere$QFQF3o");
      astring1[4] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/s2s\u001b\u0011\u001b");
      astring1[5] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("FQFQ$x$erer");
      astring1[6] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8y\u0011\u001b\u0011y%/%/");
      astring1[7] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("FQFQ$erer3o");
      astring1[8] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8y%/%/s\u001b\u0011\u001b");
      astring1[9] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("re$QFQF3o");
      astring1[10] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/s2s\u001b\u0011\u001b");
      astring1[11] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("QFQ$er3o");
      spr_u232E_ = astring1;
      String[] astring2 = new String[11];
      flag = true;
      astring2[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%y\u0011y8\u0002");
      astring2[1] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("F3rere$x_");
      astring2[2] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/{帢{\u001b{杞{2{斳");
      astring2[3] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rere$x$QFQF");
      astring2[4] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/s\u001b\u0011\u001bs2");
      astring2[5] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("o3FQFQ$erer");
      astring2[6] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("28y\u0011\u001b\u0011y%/");
      astring2[7] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("QFQ$x$erer");
      astring2[8] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("2s/%/%y\u0011\u001b\u0011\u001b");
      astring2[9] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("QFQ$erer3o");
      astring2[10] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/s2s\u001b");
      spr_u00AC_ = astring2;
      String[] astring3 = new String[15];
      flag = true;
      astring3[0] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rere$Q$x_");
      astring3[1] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bs/%/%y8\u0002");
      astring3[2] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("erer;广;F;會;o;旮");
      astring3[3] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%y\u0011\u001b\u0011\u001bs2");
      astring3[4] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("erer3o3FQF");
      astring3[5] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("2s\u001b\u0011\u001b\u0011y%/%/");
      astring3[6] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("QFQ$x$erer");
      astring3[7] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0011\u001b\u0011y%/%/s2");
      astring3[8] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("x$erer3FQF");
      astring3[9] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("2s\u001b\u0011\u001b\u0011y%/");
      astring3[10] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("er3FQF3o");
      astring3[11] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8y%/s\u001b\u0011\u001b");
      astring3[12] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("er3o3FQF");
      astring3[13] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b\u0011y8y%/");
      astring3[14] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("QFQ$er3o");
      spr_u250A_ = astring3;
      String[] astring4 = new String[16];
      flag = true;
      astring4[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%y\u0011y8\u0002");
      astring4[1] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("F3rere$x_");
      astring4[2] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/{帢{\u001b{杞{2{斳");
      astring4[3] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rere$QFQF3o");
      astring4[4] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/s2s\u001b\u0011\u001b");
      astring4[5] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("FQFQ$x$erer");
      astring4[6] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8y\u0011\u001b\u0011y%/%/");
      astring4[7] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("FQFQ$erer3o");
      astring4[8] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8y%/%/s\u001b\u0011\u001b");
      astring4[9] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("FQFQ$x$er");
      astring4[10] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b\u0011y%/s2");
      astring4[11] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("x$QFQ$er");
      astring4[12] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("28y\u0011\u001b\u0011y%/");
      astring4[13] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("er3FQF3o");
      astring4[14] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("8y%/s\u001b\u0011\u001b");
      astring4[15] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("er3o3FQF");
      spr_u2327_ = astring4;
      String[] astring5 = new String[17];
      flag = true;
      astring5[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ef;f%r0:0|,&,");
      astring5[1] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("T1q1o%zmzmzmzqfq");
      astring5[2] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ef;f%r0:0:0:0");
      astring5[3] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("T1q1o%zmzmzm");
      astring5[4] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ef;f%r0:0:0:,&,");
      astring5[5] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("C&f&x2mzmzm");
      astring5[6] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014l1l/x:0:0");
      astring5[7] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("C&f&x2mzm");
      astring5[8] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014l1l/x:0");
      astring5[9] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("C&f&x2m");
      astring5[10] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014l1l/v(\"|,&,");
      astring5[11] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("T1q1oqfq");
      astring5[12] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ef;f%");
      astring5[13] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("T1qqfq");
      astring5[14] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ef;");
      astring5[15] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("T+h\u007f");
      astring5[16] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014q昞q1q剚q/q禎q");
      spr_u224B_ = astring5;
      String[] astring6 = new String[4];
      flag = true;
      astring6[0] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("QFQF3o");
      astring6[1] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("2s\u001b\u0011\u001b");
      astring6[2] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rere$QFQF");
      astring6[3] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b\u0011v%/%/");
      spr_u2242_ = astring6;
      String[] astring7 = new String[4];
      flag = true;
      astring7[0] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("x$QFQF");
      astring7[1] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b\u0011y%/");
      astring7[2] = sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rere$QFQF");
      astring7[3] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001b\u0011v%/%/");
      spr_u201D_ = astring7;
   }

   public sprgtja spr_u25A0__u233E__uFEFF__u2014_/* $VF was: spr■⌾﻿— */(double d0) {
      return this.spr_u2159__u233E__uFEFF__u2014_/* $VF was: spr⅙⌾﻿— */(d0, 1000);
   }

   public void spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(sprgtja sprgtja) {
      sprgtja.spr_u2023_ = this.spr_u2023_;
      sprgtja.spr_u222D_ = this.spr_u222D_;
   }

   public static sprgtja spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, null);
   }

   public sprgtja spr_u252E__u2440__uFEFF__u2014_/* $VF was: spr┮⑀﻿— */(double d0) {
      return this.spr_u2159__u233E__uFEFF__u2014_/* $VF was: spr⅙⌾﻿— */(d0, 1);
   }

      public static boolean spr_u2533__u2440__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, com.spire.presentation.packages.sprgtja arg1) {
      if (arg0 == null) {
         return ((1 & 1) != 0);
      } else {
         if (arg1 == null) {
            return ((0 & 1) != 0);
         } else {
            long recoveredValue0 = arg0.spr_u203C__u2440__uFEFF__u2014_();
            long recoveredValue1 = arg1.spr_u203C__u2440__uFEFF__u2014_();
            int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
            if (!(recoveredValue2 >= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }


   public static sprgtja spr_u2018__u2444__uFEFF__u2014_/* $VF was: spr‘⑄﻿— */(String s, String[] astring, sprcta sprcta, int i) {
      sprmeja sprmeja = com.spire.presentation.packages.sprmeja.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta);
      spr_u2013__u2440__uFEFF__u2014_/* $VF was: spr–⑀﻿— */(i);
      if (s == null) {
         throw new sprkyja("s");
      } else if (astring == null) {
         throw new sprkyja("formats");
      } else if (astring.length == 0) {
         throw new sprrpha(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Msyqjh+o{yhumunn+kjo+uejjpbx%"));
      } else {
         sprgtja sprgtja = new sprgtja();
         boolean flag = false;
         Object object = null;
         sprgtja[] asprgtja1 = new sprgtja[1];
         boolean flag2 = true;
         asprgtja1[0] = sprgtja;
         sprgtja[] asprgtja = asprgtja1;
         boolean[] aboolean1 = new boolean[1];
         flag2 = true;
         aboolean1[0] = flag;
         boolean[] aboolean = aboolean1;
         RuntimeException[] aruntimeexception1 = new RuntimeException[1];
         flag2 = true;
         aruntimeexception1[0] = (RuntimeException)object;
         RuntimeException[] aruntimeexception = aruntimeexception1;
         boolean flag1 = !spr_u322B__u20E1__u233E__uFEFF__u2014_/* $VF was: spr㈫⃡⌾﻿— */(s, astring, sprmeja, i, asprgtja, true, aboolean, true, aruntimeexception);
         asprgtja[0].spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(sprgtja);
         flag = aboolean[0];
         object = aruntimeexception[0];
         if (flag1) {
            throw (RuntimeException)object;
         } else {
            return sprgtja;
         }
      }
   }

   @Override
   public int hashCode() {
      long i;
      return (int)(i = this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */()) ^ (int)(i >> 32);
   }

   public int spr_u215A__u2440__uFEFF__u2014_/* $VF was: spr⅚⑀﻿— */() {
      return (int)(this.spr_u203C__u2440__uFEFF__u2014_/* $VF was: spr‼⑀﻿— */() / 600000000L % 60L);
   }

   public void spr_u2121__u222D_/* $VF was: spr℡∭ */(Locale locale) {
      this.spr_u222D_ = locale;
   }

   public sprgtja(long i) {
      char[] achar = new char[19];
      boolean flag = true;
      achar[0] = 'd';
      achar[1] = 'D';
      achar[2] = 'f';
      achar[3] = 'F';
      achar[4] = 'g';
      achar[5] = 'G';
      achar[6] = 'm';
      achar[7] = 'M';
      achar[8] = 'o';
      achar[9] = 'O';
      achar[10] = 'r';
      achar[11] = 'R';
      achar[12] = 's';
      achar[13] = 't';
      achar[14] = 'T';
      achar[15] = 'u';
      achar[16] = 'U';
      achar[17] = 'y';
      achar[18] = 'Y';
      this.spr_u250B_ = achar;
      this.spr_u222D_ = Locale.getDefault();
      if (i >= 0L && i <= 3155378975999999999L) {
         this.spr_u2023_ = i;
      } else {
         throw new sprawja(
            "ticks", sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b??=/v1#/\"|49v>3(!932v\u00187(3\b?13r\u001b58\n70#9x\b??=/v=88v\u00187(3\b?13r\u001b=.\n70#9x\b??=/x")
         );
      }
   }

   private static boolean spr_u2447__u2440__uFEFF__u2014_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprmeja arg2, boolean arg3, int[] arg4) {
      arg4[0] = -1;
      if ((arg3 ? 1 : 0) == 0) {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         if (!(recoveredValue0 > arg1)) {
            return ((0 & 1) != 0);
         }
         boolean recoveredValue1 = com.spire.presentation.packages.sprgtja.spr_u322E__u20DE__u233E__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprmeja)(arg2), (boolean)(arg3), (int[])(arg4));
         if ((recoveredValue1 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            char recoveredValue2 = ((java.lang.String)(arg0)).charAt((int)(arg1));
            boolean recoveredValue3 = java.lang.Character.isDigit((char)(recoveredValue2));
            if ((recoveredValue3 ? 1 : 0) != 0) {
               return ((0 & 1) != 0);
            } else {
               char recoveredValue4 = ((java.lang.String)(arg0)).charAt((int)(arg1));
               boolean recoveredValue5 = java.lang.Character.isLetter((char)(recoveredValue4));
               if (!((recoveredValue5 ? 1 : 0) == 0)) {
                  return ((0 & 1) != 0);
               }
               arg4[0] = 1;
               return ((1 & 1) != 0);
            }
         }
      } else {
         char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(arg1));
         if (!(recoveredValue6 == 47)) {
            return ((0 & 1) != 0);
         }
         int recoveredValue7 = ((java.lang.String)(arg0)).length();
         if (!(recoveredValue7 > arg1)) {
            return ((0 & 1) != 0);
         }
         boolean recoveredValue8 = com.spire.presentation.packages.sprgtja.spr_u322E__u20DE__u233E__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprmeja)(arg2), (boolean)(arg3), (int[])(arg4));
         if ((recoveredValue8 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            char recoveredValue9 = ((java.lang.String)(arg0)).charAt((int)(arg1));
            boolean recoveredValue10 = java.lang.Character.isDigit((char)(recoveredValue9));
            if ((recoveredValue10 ? 1 : 0) != 0) {
               return ((0 & 1) != 0);
            } else {
               char recoveredValue11 = ((java.lang.String)(arg0)).charAt((int)(arg1));
               boolean recoveredValue12 = java.lang.Character.isLetter((char)(recoveredValue11));
               if (!((recoveredValue12 ? 1 : 0) == 0)) {
                  return ((0 & 1) != 0);
               }
               arg4[0] = 1;
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private static boolean spr_u322E__u20DE__u233E__uFEFF__u2014_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprmeja arg2, boolean arg3, int[] arg4) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprmeja)(arg2)).spr_u2551__u232B__uFEFF__u2014_();
      boolean recoveredValue1 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue0), (int[])(arg4));
      if ((recoveredValue1 ? 1 : 0) != 0) {
         return ((1 & 1) != 0);
      } else {
         if ((arg3 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            java.lang.String recoveredValue2 = ":";
            boolean recoveredValue3 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue2), (int[])(arg4));
            if (!((recoveredValue3 ? 1 : 0) == 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }

   private static boolean spr_u222E__u2440__uFEFF__u2014_(java.lang.String arg0, int arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (arg1 >= recoveredValue0) {
         return ((0 & 1) != 0);
      } else {
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(arg1));
         boolean recoveredValue2 = java.lang.Character.isLetter((char)(recoveredValue1));
         if (!((recoveredValue2 ? 1 : 0) == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }

   private static int spr_uFE3B__u2440__uFEFF__u2014_(java.lang.String arg0, int arg1, int arg2, int arg3, boolean arg4, boolean arg5, int[] arg6) {
      int recoveredValue0 = 0;
      int recoveredValue5;
      joinrecoveredValue1: {
if ((arg5 ? 1 : 0) == 0) {
         recoveredValue5 = (int)((arg4 ? 1 : 0));
         break joinrecoveredValue1;
      } else {
         int recoveredValue3 = 0;
         recoveredValue5 = (int)(recoveredValue3);
         break joinrecoveredValue1;
      }
      }
      if (recoveredValue5 != 0) {
         if (!(arg3 >= arg2)) {
            arg6[0] = -1;
            return (int)(0);
         }
         int recoveredValue6 = ((java.lang.String)(arg0)).length();
         int recoveredValue7 = (recoveredValue6 - arg1);
         if (!(recoveredValue7 >= arg3)) {
            arg6[0] = -1;
            return (int)(0);
         }
         int recoveredValue8 = arg1;
         int recoveredValue9 = (int)(recoveredValue0);
         int recoveredValue10 = (int)(recoveredValue8);
         int recoveredValue11 = (int)(arg1);
         looprecoveredValue12: while (true) {
            int recoveredValue13 = (arg3 + arg1);
            if (recoveredValue11 >= recoveredValue13) {
               arg6[0] = arg3;
               return (int)(recoveredValue9);
            } else {
               char recoveredValue14 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue10));
               char recoveredValue15 = recoveredValue14;
               boolean recoveredValue16 = java.lang.Character.isDigit((char)(recoveredValue14));
               if (!((recoveredValue16 ? 1 : 0) != 0)) {
                  arg6[0] = -1;
                  return (int)(0);
               }
               int recoveredValue17 = (recoveredValue9 * 10);
               int recoveredValue18 = (recoveredValue15 - 48);
               byte recoveredValue19 = (byte)(recoveredValue18);
               int recoveredValue20 = recoveredValue10 + (1);
               int recoveredValue21 = (recoveredValue19 & 255);
               int recoveredValue22 = (recoveredValue17 + recoveredValue21);
               int recoveredValue23 = recoveredValue22;
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(recoveredValue20);
               int recoveredValue26 = (int)(recoveredValue20);
               recoveredValue9 = recoveredValue24;
               recoveredValue10 = recoveredValue25;
               recoveredValue11 = recoveredValue26;
               continue looprecoveredValue12;
            }
         }
      } else {
         int recoveredValue27 = 0;
         int recoveredValue28 = arg1;
         int recoveredValue29 = (int)(recoveredValue28);
         int recoveredValue30 = (int)(recoveredValue27);
         int recoveredValue31 = (int)(arg1);
         looprecoveredValue32: while (true) {
            int recoveredValue33 = ((java.lang.String)(arg0)).length();
            if (recoveredValue31 >= recoveredValue33) {
               int recoveredValue34 = recoveredValue30;
               if (!(recoveredValue34 >= arg2)) {
                  arg6[0] = -1;
                  return (int)(0);
               }
               int recoveredValue35 = ((java.lang.String)(arg0)).length();
               int recoveredValue36 = (recoveredValue35 - arg1);
               if (!(recoveredValue36 >= recoveredValue34)) {
                  arg6[0] = -1;
                  return (int)(0);
               }
               int recoveredValue37 = arg1;
               int recoveredValue38 = (int)(recoveredValue0);
               int recoveredValue39 = (int)(recoveredValue37);
               int recoveredValue40 = (int)(arg1);
               looprecoveredValue41: while (true) {
                  int recoveredValue42 = (recoveredValue34 + arg1);
                  if (recoveredValue40 >= recoveredValue42) {
                     arg6[0] = recoveredValue34;
                     return (int)(recoveredValue38);
                  } else {
                     char recoveredValue43 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue39));
                     char recoveredValue44 = recoveredValue43;
                     boolean recoveredValue45 = java.lang.Character.isDigit((char)(recoveredValue43));
                     if (!((recoveredValue45 ? 1 : 0) != 0)) {
                        arg6[0] = -1;
                        return (int)(0);
                     }
                     int recoveredValue46 = (recoveredValue38 * 10);
                     int recoveredValue47 = (recoveredValue44 - 48);
                     byte recoveredValue48 = (byte)(recoveredValue47);
                     int recoveredValue49 = recoveredValue39 + (1);
                     int recoveredValue50 = (recoveredValue48 & 255);
                     int recoveredValue51 = (recoveredValue46 + recoveredValue50);
                     int recoveredValue52 = recoveredValue51;
                     int recoveredValue53 = (int)(recoveredValue52);
                     int recoveredValue54 = (int)(recoveredValue49);
                     int recoveredValue55 = (int)(recoveredValue49);
                     recoveredValue38 = recoveredValue53;
                     recoveredValue39 = recoveredValue54;
                     recoveredValue40 = recoveredValue55;
                     continue looprecoveredValue41;
                  }
               }
            } else {
               int recoveredValue56 = (arg3 + arg1);
               if (recoveredValue29 >= recoveredValue56) {
                  int recoveredValue57 = recoveredValue30;
                  if (!(recoveredValue57 >= arg2)) {
                     arg6[0] = -1;
                     return (int)(0);
                  }
                  int recoveredValue58 = ((java.lang.String)(arg0)).length();
                  int recoveredValue59 = (recoveredValue58 - arg1);
                  if (!(recoveredValue59 >= recoveredValue57)) {
                     arg6[0] = -1;
                     return (int)(0);
                  }
                  int recoveredValue60 = arg1;
                  int recoveredValue61 = (int)(recoveredValue0);
                  int recoveredValue62 = (int)(recoveredValue60);
                  int recoveredValue63 = (int)(arg1);
                  looprecoveredValue64: while (true) {
                     int recoveredValue65 = (recoveredValue57 + arg1);
                     if (recoveredValue63 >= recoveredValue65) {
                        arg6[0] = recoveredValue57;
                        return (int)(recoveredValue61);
                     } else {
                        char recoveredValue66 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue62));
                        char recoveredValue67 = recoveredValue66;
                        boolean recoveredValue68 = java.lang.Character.isDigit((char)(recoveredValue66));
                        if (!((recoveredValue68 ? 1 : 0) != 0)) {
                           arg6[0] = -1;
                           return (int)(0);
                        }
                        int recoveredValue69 = (recoveredValue61 * 10);
                        int recoveredValue70 = (recoveredValue67 - 48);
                        byte recoveredValue71 = (byte)(recoveredValue70);
                        int recoveredValue72 = recoveredValue62 + (1);
                        int recoveredValue73 = (recoveredValue71 & 255);
                        int recoveredValue74 = (recoveredValue69 + recoveredValue73);
                        int recoveredValue75 = recoveredValue74;
                        int recoveredValue76 = (int)(recoveredValue75);
                        int recoveredValue77 = (int)(recoveredValue72);
                        int recoveredValue78 = (int)(recoveredValue72);
                        recoveredValue61 = recoveredValue76;
                        recoveredValue62 = recoveredValue77;
                        recoveredValue63 = recoveredValue78;
                        continue looprecoveredValue64;
                     }
                  }
               } else {
                  char recoveredValue79 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue29));
                  boolean recoveredValue80 = java.lang.Character.isDigit((char)(recoveredValue79));
                  if ((recoveredValue80 ? 1 : 0) != 0) {
                     int recoveredValue81 = recoveredValue30 + (1);
                     int recoveredValue82 = recoveredValue29 + (1);
                     int recoveredValue83 = (int)(recoveredValue82);
                     int recoveredValue84 = (int)(recoveredValue81);
                     int recoveredValue85 = (int)(recoveredValue82);
                     recoveredValue29 = recoveredValue83;
                     recoveredValue30 = recoveredValue84;
                     recoveredValue31 = recoveredValue85;
                     continue looprecoveredValue32;
                  } else {
                     int recoveredValue86 = recoveredValue30;
                     if (!(recoveredValue86 >= arg2)) {
                        arg6[0] = -1;
                        return (int)(0);
                     }
                     int recoveredValue87 = ((java.lang.String)(arg0)).length();
                     int recoveredValue88 = (recoveredValue87 - arg1);
                     if (!(recoveredValue88 >= recoveredValue86)) {
                        arg6[0] = -1;
                        return (int)(0);
                     }
                     int recoveredValue89 = arg1;
                     int recoveredValue90 = (int)(recoveredValue0);
                     int recoveredValue91 = (int)(recoveredValue89);
                     int recoveredValue92 = (int)(arg1);
                     looprecoveredValue93: while (true) {
                        int recoveredValue94 = (recoveredValue86 + arg1);
                        if (recoveredValue92 >= recoveredValue94) {
                           arg6[0] = recoveredValue86;
                           return (int)(recoveredValue90);
                        } else {
                           char recoveredValue95 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue91));
                           char recoveredValue96 = recoveredValue95;
                           boolean recoveredValue97 = java.lang.Character.isDigit((char)(recoveredValue95));
                           if (!((recoveredValue97 ? 1 : 0) != 0)) {
                              arg6[0] = -1;
                              return (int)(0);
                           }
                           int recoveredValue98 = (recoveredValue90 * 10);
                           int recoveredValue99 = (recoveredValue96 - 48);
                           byte recoveredValue100 = (byte)(recoveredValue99);
                           int recoveredValue101 = recoveredValue91 + (1);
                           int recoveredValue102 = (recoveredValue100 & 255);
                           int recoveredValue103 = (recoveredValue98 + recoveredValue102);
                           int recoveredValue104 = recoveredValue103;
                           int recoveredValue105 = (int)(recoveredValue104);
                           int recoveredValue106 = (int)(recoveredValue101);
                           int recoveredValue107 = (int)(recoveredValue101);
                           recoveredValue90 = recoveredValue105;
                           recoveredValue91 = recoveredValue106;
                           recoveredValue92 = recoveredValue107;
                           continue looprecoveredValue93;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u2013__u2444__uFEFF__u2014_(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3, int[] arg4) {
      if (arg2 > 0) {
         int recoveredValue0 = (arg1 + arg2);
         int recoveredValue1 = ((java.lang.String)(arg0)).length();
         if (recoveredValue0 > recoveredValue1) {
            arg4[0] = -1;
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprvfja recoveredValue2 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
            int recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u2120__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (java.lang.String)(arg3), (int)(0), (int)(arg2), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprvfja)(recoveredValue2));
            if (!(recoveredValue3 != 0)) {
               arg4[0] = arg2;
               return ((1 & 1) != 0);
            }
            arg4[0] = -1;
            return ((0 & 1) != 0);
         }
      } else {
         int recoveredValue4 = ((java.lang.String)(arg3)).length();
         int recoveredValue5 = recoveredValue4;
         int recoveredValue6 = (arg1 + recoveredValue5);
         int recoveredValue7 = ((java.lang.String)(arg0)).length();
         if (recoveredValue6 > recoveredValue7) {
            arg4[0] = -1;
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprvfja recoveredValue8 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
            int recoveredValue9 = com.spire.presentation.packages.sprraia.spr_u2120__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (java.lang.String)(arg3), (int)(0), (int)(recoveredValue5), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprvfja)(recoveredValue8));
            if (!(recoveredValue9 != 0)) {
               arg4[0] = recoveredValue5;
               return ((1 & 1) != 0);
            }
            arg4[0] = -1;
            return ((0 & 1) != 0);
         }
      }
   }

   private static boolean spr_u222C__u2440__uFEFF__u2014_(java.lang.String arg0, int arg1, int arg2, com.spire.presentation.packages.sprmeja arg3, boolean arg4, int[] arg5, int[] arg6) {
      arg5[0] = -1;
      int recoveredValue0 = arg6[0];
      if (!(recoveredValue0 == -1)) {
         return ((0 & 1) != 0);
      }
      boolean recoveredValue1 = com.spire.presentation.packages.sprgtja.spr_u222E__u2440__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1));
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         java.lang.String recoveredValue2 = "";
         java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
         boolean recoveredValue4 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue3));
         if (!((recoveredValue4 ? 1 : 0) != 0)) {
            return ((0 & 1) != 0);
         }
         if ((arg4 ? 1 : 0) == 0) {
            arg5[0] = 0;
            return ((1 & 1) != 0);
         } else {
            arg6[0] = 0;
            arg5[0] = 0;
            return ((1 & 1) != 0);
         }
      }
      com.spire.presentation.packages.sprmeja recoveredValue5 = com.spire.presentation.packages.sprmeja.spr_u2550__u232C__uFEFF__u2014_();
      com.spire.presentation.packages.sprmeja recoveredValue6 = recoveredValue5;
      if ((arg4 ? 1 : 0) != 0) {
         java.lang.String recoveredValue7 = "";
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u2503__u232C__uFEFF__u2014_();
         boolean recoveredValue9 = ((java.lang.String)(recoveredValue7)).equals((java.lang.Object)(recoveredValue8));
         if ((recoveredValue9 ? 1 : 0) != 0) {
            if ((arg4 ? 1 : 0) != 0) {
               java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
               boolean recoveredValue11 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue10), (int[])(arg5));
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  if ((arg4 ? 1 : 0) != 0) {
                     arg6[0] = 0;
                     return ((1 & 1) != 0);
                  } else {
                     int recoveredValue12 = arg5[0];
                     if (recoveredValue12 == 0) {
                        return ((1 & 1) != 0);
                     } else {
                        arg6[0] = 0;
                        return ((1 & 1) != 0);
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprmeja)(recoveredValue6)).spr_u257E__u232B__uFEFF__u2014_();
               boolean recoveredValue14 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue13), (int[])(arg5));
               if ((recoveredValue14 ? 1 : 0) != 0) {
                  if ((arg4 ? 1 : 0) != 0) {
                     arg6[0] = 0;
                     return ((1 & 1) != 0);
                  } else {
                     int recoveredValue15 = arg5[0];
                     if (recoveredValue15 == 0) {
                        return ((1 & 1) != 0);
                     } else {
                        arg6[0] = 0;
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
                  boolean recoveredValue17 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue16), (int[])(arg5));
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     if ((arg4 ? 1 : 0) != 0) {
                        arg6[0] = 0;
                        return ((1 & 1) != 0);
                     } else {
                        int recoveredValue18 = arg5[0];
                        if (recoveredValue18 == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u2503__u232C__uFEFF__u2014_();
            boolean recoveredValue20 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue19), (int[])(arg5));
            if ((recoveredValue20 ? 1 : 0) == 0) {
               if ((arg4 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
                  boolean recoveredValue22 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue21), (int[])(arg5));
                  if ((recoveredValue22 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     if ((arg4 ? 1 : 0) != 0) {
                        arg6[0] = 0;
                        return ((1 & 1) != 0);
                     } else {
                        int recoveredValue23 = arg5[0];
                        if (recoveredValue23 == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprmeja)(recoveredValue6)).spr_u257E__u232B__uFEFF__u2014_();
                  boolean recoveredValue25 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue24), (int[])(arg5));
                  if ((recoveredValue25 ? 1 : 0) != 0) {
                     if ((arg4 ? 1 : 0) != 0) {
                        arg6[0] = 0;
                        return ((1 & 1) != 0);
                     } else {
                        int recoveredValue26 = arg5[0];
                        if (recoveredValue26 == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        }
                     }
                  } else {
                     java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
                     boolean recoveredValue28 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue27), (int[])(arg5));
                     if ((recoveredValue28 ? 1 : 0) == 0) {
                        return ((0 & 1) != 0);
                     } else {
                        if ((arg4 ? 1 : 0) != 0) {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        } else {
                           int recoveredValue29 = arg5[0];
                           if (recoveredValue29 == 0) {
                              return ((1 & 1) != 0);
                           } else {
                              arg6[0] = 0;
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            } else {
               arg6[0] = 1;
               return ((1 & 1) != 0);
            }
         }
      } else {
         java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprmeja)(recoveredValue6)).spr_u2503__u232C__uFEFF__u2014_();
         boolean recoveredValue31 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue30), (int[])(arg5));
         if ((recoveredValue31 ? 1 : 0) != 0) {
            arg6[0] = 1;
            return ((1 & 1) != 0);
         } else {
            java.lang.String recoveredValue32 = "";
            java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u2503__u232C__uFEFF__u2014_();
            boolean recoveredValue34 = ((java.lang.String)(recoveredValue32)).equals((java.lang.Object)(recoveredValue33));
            if ((recoveredValue34 ? 1 : 0) != 0) {
               if ((arg4 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
                  boolean recoveredValue36 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue35), (int[])(arg5));
                  if ((recoveredValue36 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     if ((arg4 ? 1 : 0) != 0) {
                        arg6[0] = 0;
                        return ((1 & 1) != 0);
                     } else {
                        int recoveredValue37 = arg5[0];
                        if (recoveredValue37 == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprmeja)(recoveredValue6)).spr_u257E__u232B__uFEFF__u2014_();
                  boolean recoveredValue39 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue38), (int[])(arg5));
                  if ((recoveredValue39 ? 1 : 0) != 0) {
                     if ((arg4 ? 1 : 0) != 0) {
                        arg6[0] = 0;
                        return ((1 & 1) != 0);
                     } else {
                        int recoveredValue40 = arg5[0];
                        if (recoveredValue40 == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        }
                     }
                  } else {
                     java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
                     boolean recoveredValue42 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue41), (int[])(arg5));
                     if ((recoveredValue42 ? 1 : 0) == 0) {
                        return ((0 & 1) != 0);
                     } else {
                        if ((arg4 ? 1 : 0) != 0) {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        } else {
                           int recoveredValue43 = arg5[0];
                           if (recoveredValue43 == 0) {
                              return ((1 & 1) != 0);
                           } else {
                              arg6[0] = 0;
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u2503__u232C__uFEFF__u2014_();
               boolean recoveredValue45 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue44), (int[])(arg5));
               if ((recoveredValue45 ? 1 : 0) == 0) {
                  if ((arg4 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
                     boolean recoveredValue47 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue46), (int[])(arg5));
                     if ((recoveredValue47 ? 1 : 0) == 0) {
                        return ((0 & 1) != 0);
                     } else {
                        if ((arg4 ? 1 : 0) != 0) {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        } else {
                           int recoveredValue48 = arg5[0];
                           if (recoveredValue48 == 0) {
                              return ((1 & 1) != 0);
                           } else {
                              arg6[0] = 0;
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprmeja)(recoveredValue6)).spr_u257E__u232B__uFEFF__u2014_();
                     boolean recoveredValue50 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue49), (int[])(arg5));
                     if ((recoveredValue50 ? 1 : 0) != 0) {
                        if ((arg4 ? 1 : 0) != 0) {
                           arg6[0] = 0;
                           return ((1 & 1) != 0);
                        } else {
                           int recoveredValue51 = arg5[0];
                           if (recoveredValue51 == 0) {
                              return ((1 & 1) != 0);
                           } else {
                              arg6[0] = 0;
                              return ((1 & 1) != 0);
                           }
                        }
                     } else {
                        java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprmeja)(arg3)).spr_u257E__u232B__uFEFF__u2014_();
                        boolean recoveredValue53 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(recoveredValue52), (int[])(arg5));
                        if ((recoveredValue53 ? 1 : 0) == 0) {
                           return ((0 & 1) != 0);
                        } else {
                           if ((arg4 ? 1 : 0) != 0) {
                              arg6[0] = 0;
                              return ((1 & 1) != 0);
                           } else {
                              int recoveredValue54 = arg5[0];
                              if (recoveredValue54 == 0) {
                                 return ((1 & 1) != 0);
                              } else {
                                 arg6[0] = 0;
                                 return ((1 & 1) != 0);
                              }
                           }
                        }
                     }
                  }
               } else {
                  arg6[0] = 1;
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private static int spr_u2536__u2440__uFEFF__u2014_(java.lang.String arg0, int arg1, java.lang.String[] arg2, java.lang.String[] arg3, boolean arg4, int[] arg5) {
      int recoveredValue0 = arg2.length;
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 < 0) {
            arg5[0] = -1;
            return (int)(-1);
         } else {
            if ((arg4 ? 1 : 0) != 0) {
               java.lang.String recoveredValue6 = arg2[recoveredValue3];
               int recoveredValue7 = ((java.lang.String)(recoveredValue6)).length();
               if (recoveredValue7 <= 0) {
                  if ((arg4 ? 1 : 0) != 0) {
                     int recoveredValue8 = recoveredValue3 + (-1);
                     int recoveredValue9 = (int)(recoveredValue8);
                     int recoveredValue10 = (int)(recoveredValue8);
                     recoveredValue3 = recoveredValue9;
                     recoveredValue4 = recoveredValue10;
                     continue looprecoveredValue5;
                  } else {
                     java.lang.String recoveredValue11 = arg3[recoveredValue3];
                     int recoveredValue12 = ((java.lang.String)(recoveredValue11)).length();
                     if (recoveredValue12 <= 0) {
                        int recoveredValue13 = recoveredValue3 + (-1);
                        int recoveredValue14 = (int)(recoveredValue13);
                        int recoveredValue15 = (int)(recoveredValue13);
                        recoveredValue3 = recoveredValue14;
                        recoveredValue4 = recoveredValue15;
                        continue looprecoveredValue5;
                     } else {
                        java.lang.String recoveredValue16 = arg3[recoveredValue3];
                        boolean recoveredValue17 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue16), (int[])(arg5));
                        if (!((recoveredValue17 ? 1 : 0) == 0)) {
                           return (int)(recoveredValue3);
                        }
                        int recoveredValue18 = recoveredValue3 + (-1);
                        int recoveredValue19 = (int)(recoveredValue18);
                        int recoveredValue20 = (int)(recoveredValue18);
                        recoveredValue3 = recoveredValue19;
                        recoveredValue4 = recoveredValue20;
                        continue looprecoveredValue5;
                     }
                  }
               } else {
                  java.lang.String recoveredValue21 = arg2[recoveredValue3];
                  boolean recoveredValue22 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue21), (int[])(arg5));
                  if (!((recoveredValue22 ? 1 : 0) == 0)) {
                     return (int)(recoveredValue3);
                  }
                  if ((arg4 ? 1 : 0) != 0) {
                     int recoveredValue23 = recoveredValue3 + (-1);
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (int)(recoveredValue23);
                     recoveredValue3 = recoveredValue24;
                     recoveredValue4 = recoveredValue25;
                     continue looprecoveredValue5;
                  } else {
                     java.lang.String recoveredValue26 = arg3[recoveredValue3];
                     int recoveredValue27 = ((java.lang.String)(recoveredValue26)).length();
                     if (recoveredValue27 <= 0) {
                        int recoveredValue28 = recoveredValue3 + (-1);
                        int recoveredValue29 = (int)(recoveredValue28);
                        int recoveredValue30 = (int)(recoveredValue28);
                        recoveredValue3 = recoveredValue29;
                        recoveredValue4 = recoveredValue30;
                        continue looprecoveredValue5;
                     } else {
                        java.lang.String recoveredValue31 = arg3[recoveredValue3];
                        boolean recoveredValue32 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue31), (int[])(arg5));
                        if (!((recoveredValue32 ? 1 : 0) == 0)) {
                           return (int)(recoveredValue3);
                        }
                        int recoveredValue33 = recoveredValue3 + (-1);
                        int recoveredValue34 = (int)(recoveredValue33);
                        int recoveredValue35 = (int)(recoveredValue33);
                        recoveredValue3 = recoveredValue34;
                        recoveredValue4 = recoveredValue35;
                        continue looprecoveredValue5;
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue36 = arg3[recoveredValue3];
               int recoveredValue37 = ((java.lang.String)(recoveredValue36)).length();
               java.lang.String recoveredValue38 = arg2[recoveredValue3];
               int recoveredValue39 = ((java.lang.String)(recoveredValue38)).length();
               if (recoveredValue37 <= recoveredValue39) {
                  java.lang.String recoveredValue40 = arg2[recoveredValue3];
                  int recoveredValue41 = ((java.lang.String)(recoveredValue40)).length();
                  if (recoveredValue41 <= 0) {
                     if ((arg4 ? 1 : 0) != 0) {
                        int recoveredValue42 = recoveredValue3 + (-1);
                        int recoveredValue43 = (int)(recoveredValue42);
                        int recoveredValue44 = (int)(recoveredValue42);
                        recoveredValue3 = recoveredValue43;
                        recoveredValue4 = recoveredValue44;
                        continue looprecoveredValue5;
                     } else {
                        java.lang.String recoveredValue45 = arg3[recoveredValue3];
                        int recoveredValue46 = ((java.lang.String)(recoveredValue45)).length();
                        if (recoveredValue46 <= 0) {
                           int recoveredValue47 = recoveredValue3 + (-1);
                           int recoveredValue48 = (int)(recoveredValue47);
                           int recoveredValue49 = (int)(recoveredValue47);
                           recoveredValue3 = recoveredValue48;
                           recoveredValue4 = recoveredValue49;
                           continue looprecoveredValue5;
                        } else {
                           java.lang.String recoveredValue50 = arg3[recoveredValue3];
                           boolean recoveredValue51 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue50), (int[])(arg5));
                           if (!((recoveredValue51 ? 1 : 0) == 0)) {
                              return (int)(recoveredValue3);
                           }
                           int recoveredValue52 = recoveredValue3 + (-1);
                           int recoveredValue53 = (int)(recoveredValue52);
                           int recoveredValue54 = (int)(recoveredValue52);
                           recoveredValue3 = recoveredValue53;
                           recoveredValue4 = recoveredValue54;
                           continue looprecoveredValue5;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue55 = arg2[recoveredValue3];
                     boolean recoveredValue56 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue55), (int[])(arg5));
                     if (!((recoveredValue56 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue3);
                     }
                     if ((arg4 ? 1 : 0) != 0) {
                        int recoveredValue57 = recoveredValue3 + (-1);
                        int recoveredValue58 = (int)(recoveredValue57);
                        int recoveredValue59 = (int)(recoveredValue57);
                        recoveredValue3 = recoveredValue58;
                        recoveredValue4 = recoveredValue59;
                        continue looprecoveredValue5;
                     } else {
                        java.lang.String recoveredValue60 = arg3[recoveredValue3];
                        int recoveredValue61 = ((java.lang.String)(recoveredValue60)).length();
                        if (recoveredValue61 <= 0) {
                           int recoveredValue62 = recoveredValue3 + (-1);
                           int recoveredValue63 = (int)(recoveredValue62);
                           int recoveredValue64 = (int)(recoveredValue62);
                           recoveredValue3 = recoveredValue63;
                           recoveredValue4 = recoveredValue64;
                           continue looprecoveredValue5;
                        } else {
                           java.lang.String recoveredValue65 = arg3[recoveredValue3];
                           boolean recoveredValue66 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue65), (int[])(arg5));
                           if (!((recoveredValue66 ? 1 : 0) == 0)) {
                              return (int)(recoveredValue3);
                           }
                           int recoveredValue67 = recoveredValue3 + (-1);
                           int recoveredValue68 = (int)(recoveredValue67);
                           int recoveredValue69 = (int)(recoveredValue67);
                           recoveredValue3 = recoveredValue68;
                           recoveredValue4 = recoveredValue69;
                           continue looprecoveredValue5;
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue70 = arg3[recoveredValue3];
                  int recoveredValue71 = ((java.lang.String)(recoveredValue70)).length();
                  if (recoveredValue71 <= 0) {
                     java.lang.String recoveredValue72 = arg2[recoveredValue3];
                     int recoveredValue73 = ((java.lang.String)(recoveredValue72)).length();
                     if (recoveredValue73 <= 0) {
                        int recoveredValue74 = recoveredValue3 + (-1);
                        int recoveredValue75 = (int)(recoveredValue74);
                        int recoveredValue76 = (int)(recoveredValue74);
                        recoveredValue3 = recoveredValue75;
                        recoveredValue4 = recoveredValue76;
                        continue looprecoveredValue5;
                     } else {
                        java.lang.String recoveredValue77 = arg2[recoveredValue3];
                        boolean recoveredValue78 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue77), (int[])(arg5));
                        if (!((recoveredValue78 ? 1 : 0) == 0)) {
                           return (int)(recoveredValue3);
                        }
                        int recoveredValue79 = recoveredValue3 + (-1);
                        int recoveredValue80 = (int)(recoveredValue79);
                        int recoveredValue81 = (int)(recoveredValue79);
                        recoveredValue3 = recoveredValue80;
                        recoveredValue4 = recoveredValue81;
                        continue looprecoveredValue5;
                     }
                  } else {
                     java.lang.String recoveredValue82 = arg3[recoveredValue3];
                     boolean recoveredValue83 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue82), (int[])(arg5));
                     if (!((recoveredValue83 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue3);
                     }
                     java.lang.String recoveredValue84 = arg2[recoveredValue3];
                     int recoveredValue85 = ((java.lang.String)(recoveredValue84)).length();
                     if (recoveredValue85 <= 0) {
                        int recoveredValue86 = recoveredValue3 + (-1);
                        int recoveredValue87 = (int)(recoveredValue86);
                        int recoveredValue88 = (int)(recoveredValue86);
                        recoveredValue3 = recoveredValue87;
                        recoveredValue4 = recoveredValue88;
                        continue looprecoveredValue5;
                     } else {
                        java.lang.String recoveredValue89 = arg2[recoveredValue3];
                        boolean recoveredValue90 = com.spire.presentation.packages.sprgtja.spr_u2013__u2444__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(0), (java.lang.String)(recoveredValue89), (int[])(arg5));
                        if (!((recoveredValue90 ? 1 : 0) == 0)) {
                           return (int)(recoveredValue3);
                        }
                        int recoveredValue91 = recoveredValue3 + (-1);
                        int recoveredValue92 = (int)(recoveredValue91);
                        int recoveredValue93 = (int)(recoveredValue91);
                        recoveredValue3 = recoveredValue92;
                        recoveredValue4 = recoveredValue93;
                        continue looprecoveredValue5;
                     }
                  }
               }
            }
         }
      }
   }
}
