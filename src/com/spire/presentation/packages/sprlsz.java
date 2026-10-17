package com.spire.presentation.packages;

public final class sprlsz {
   public final int[] spr_u21AE_;
   public static final int spr_u2247_ = 9;
   public final char[] spr_u222D_;
   public final int[] spr_u21A1_;
   public final int[] spr_u2328_;
   public final sprjuz spr_u232E_;
   public int spr_u222B_;
   private static final long[] spr_u21C6_;
   public static final int[] spr_u06E9_;
   private static final int spr_u233A_ = 10240;
   public final sprbuz[] spr_u222C_;
   public final int[] spr_u2326_;
   public final sprjuz spr_u2243_;
   public final int[] spr_u2327_;
   private int spr_u232B_;
   public final sprbuz[] spr_u2339_;
   public final sprbuz[] spr_u21A0_;
   public final sprjcaa spr_u233B_;
   public final int[] spr_u224C_;
   private final sprbuz[] spr_u232D_;
   public final int[] spr_u222E_;
   public int spr_u232C_;
   public final long[] spr_u224B_;
   public final int[] spr_uFE34_;
   public final int[] spr_u2042_;
   public final int[] spr_u2030_;
   public final int[] spr_uFE3C_;
   public final char[] spr_u2023_;
   public static final char[] spr_u2013_;
   public static final char[] spr_uFEFF__u2014_;
   public int spr_u00AC_;
   public final int[] spr_uFE3B_;
   public static final byte[] spr_u203B_;
   public static final int[] spr_u00A7_;
   public final int[] spr_u2046_;
   public final int[] spr_u2122_;
   public final sprjuz spr_u2021_;
   public final int[] spr_u2022_;
   public final int spr_u00AE_;
   public final int spr_u00A9_;
   public final sprbuz[] spr_u2019_;
   public final char[] spr_u00B6_;
   public final spryrz spr_u201C_;
   public final sprjcaa spr_u2018_;
   public final sprbyz spr_u2020_;
   public final int[] spr_u2026_;
   public final int[] spr_u203C_;
   public final int[] spr_u201D_;
   public final int[] spr_u2031_;

   

   public static void spr_u2511__u25A0_/* $VF was: spr┑■ */(char[] achar, int i) {
      int a;
      int l = a = 0;

      while (l < i) {
         int ax;
         if ((ax = a + 65536) > i) {
            ax = i;
         }

         System.arraycopy(spr_u2013_, 0, achar, a, ax - a);
         l = a = ax;
      }
   }

   public final void spr_u2525__u25A0_/* $VF was: spr┥■ */() {
      this.spr_u232B_ = 0;
   }

   static {
      int[] aint1 = new int[65536];
      boolean flag = true;
      spr_u00A7_ = aint1;
      char[] recoveredStaticArray0_0 = new char[65536];
      flag = true;
      spr_u2013_ = (char[])recoveredStaticArray0_0;
      byte[] abyte = new byte[65536];
      flag = true;
      spr_u203B_ = abyte;
      int[] recoveredStaticArray0_1 = new int[65536];
      flag = true;
      spr_u06E9_ = recoveredStaticArray0_1;
      char[] achar = new char[65536];
      flag = true;
      spr_uFEFF__u2014_ = achar;
      long[] along = new long[65536];
      flag = true;
      spr_u21C6_ = along;

      int a;
      for (int j = a = 0; j < 64; j = a) {
         spr_u06E9_[a] = -1;
         spr_uFEFF__u2014_[a] = 1;
         spr_u21C6_[a++] = Long.MAX_VALUE;
      }

      spr_u25CD__u25A0_/* $VF was: spr◍■ */(spr_u06E9_);
      spr_u25CD__u25A0_/* $VF was: spr◍■ */(spr_uFEFF__u2014_);
      spr_u25CD__u25A0_/* $VF was: spr◍■ */(spr_u21C6_);
   }

   public final sprbuz spr_u2535__u25A0_/* $VF was: spr┵■ */(int i, int j, sprbuz sprbuz) {
      sprbuz sprbuzx = this.spr_u232D_[this.spr_u232B_++];
      sprbuzx.spr_u2031_ = i;
      sprbuzx.spr_u203C_ = j;
      sprbuzx.spr_u201D_ = sprbuz;
      return sprbuzx;
   }

   public static void spr_u2518__u25A1_/* $VF was: spr┘□ */(long[] along, int i) {
      int a;
      int l = a = 0;

      while (l < i) {
         int ax;
         if ((ax = a + 65536) > i) {
            ax = i;
         }

         System.arraycopy(spr_u21C6_, 0, along, a, ax - a);
         l = a = ax;
      }
   }

   private static void spr_u25CD__u25A0_(Object array) {
      int a;
      for(int var10000 = a = 64; var10000 < 65536; var10000 = a += a) {
         System.arraycopy(array, 0, array, a, a);
      }

   }


   public sprlsz(int arg0) {
      super();
      com.spire.presentation.packages.sprbuz[] recoveredValue0 = new com.spire.presentation.packages.sprbuz[15];
      this.spr_u2339_ = recoveredValue0;
      com.spire.presentation.packages.sprbuz[] recoveredValue1 = new com.spire.presentation.packages.sprbuz[15];
      this.spr_u222C_ = recoveredValue1;
      com.spire.presentation.packages.sprbuz[] recoveredValue2 = new com.spire.presentation.packages.sprbuz[288];
      this.spr_u2019_ = recoveredValue2;
      com.spire.presentation.packages.sprbuz[] recoveredValue3 = new com.spire.presentation.packages.sprbuz[288];
      this.spr_u21A0_ = recoveredValue3;
      com.spire.presentation.packages.sprbuz[] recoveredValue4 = new com.spire.presentation.packages.sprbuz[10240];
      this.spr_u232D_ = recoveredValue4;
      int[] recoveredValue5 = new int[320];
      this.spr_uFE3C_ = recoveredValue5;
      int[] recoveredValue6 = new int[320];
      this.spr_u21A1_ = recoveredValue6;
      int[] recoveredValue7 = new int[320];
      this.spr_u21AE_ = recoveredValue7;
      int[] recoveredValue8 = new int[288];
      this.spr_u2022_ = recoveredValue8;
      int[] recoveredValue9 = new int[288];
      this.spr_u201D_ = recoveredValue9;
      int[] recoveredValue10 = new int[288];
      this.spr_u2327_ = recoveredValue10;
      int[] recoveredValue11 = new int[289];
      this.spr_u2328_ = recoveredValue11;
      char[] recoveredValue12 = new char[259];
      this.spr_u00B6_ = recoveredValue12;
      int[] recoveredValue13 = new int[32];
      this.spr_u2030_ = recoveredValue13;
      int[] recoveredValue14 = new int[32];
      this.spr_u2122_ = recoveredValue14;
      int[] recoveredValue15 = new int[32];
      this.spr_uFE34_ = recoveredValue15;
      int[] recoveredValue16 = new int[19];
      this.spr_u2046_ = recoveredValue16;
      int[] recoveredValue17 = new int[19];
      this.spr_u2326_ = recoveredValue17;
      int[] recoveredValue18 = new int[19];
      this.spr_u2026_ = recoveredValue18;
      int[] recoveredValue19 = new int[16];
      this.spr_uFE3B_ = recoveredValue19;
      int[] recoveredValue20 = new int[16];
      this.spr_u222E_ = recoveredValue20;
      int[] recoveredValue21 = new int[9];
      this.spr_u2031_ = recoveredValue21;
      int[] recoveredValue22 = new int[9];
      this.spr_u203C_ = recoveredValue22;
      com.spire.presentation.packages.sprjuz recoveredValue24 = new com.spire.presentation.packages.sprjuz();
      this.spr_u2021_ = recoveredValue24;
      com.spire.presentation.packages.sprjuz recoveredValue26 = new com.spire.presentation.packages.sprjuz();
      this.spr_u2243_ = recoveredValue26;
      com.spire.presentation.packages.sprjuz recoveredValue28 = new com.spire.presentation.packages.sprjuz();
      this.spr_u232E_ = recoveredValue28;
      com.spire.presentation.packages.sprbyz recoveredValue30 = new com.spire.presentation.packages.sprbyz();
      this.spr_u2020_ = recoveredValue30;
      this.spr_u232C_ = 42;
      this.spr_u00A9_ = 15;
      this.spr_u00AE_ = arg0;
      int recoveredValue31 = 0;
      int recoveredValue32 = (int)(recoveredValue31);
      int recoveredValue33 = (int)(0);
      looprecoveredValue34: while (true) {
         if (recoveredValue33 >= 10240) {
            int[] recoveredValue35 = new int[16];
            this.spr_u2042_ = recoveredValue35;
            int[] recoveredValue36 = new int[16];
            this.spr_u224C_ = recoveredValue36;
            int recoveredValue37 = (arg0 + 1);
            char[] recoveredValue38 = new char[recoveredValue37];
            this.spr_u222D_ = recoveredValue38;
            int recoveredValue39 = (arg0 + 1);
            long[] recoveredValue40 = new long[recoveredValue39];
            this.spr_u224B_ = recoveredValue40;
            int recoveredValue41 = (arg0 + 1);
            char[] recoveredValue42 = new char[recoveredValue41];
            this.spr_u2023_ = recoveredValue42;
            com.spire.presentation.packages.spryrz recoveredValue44 = new com.spire.presentation.packages.spryrz((int)(arg0));
            this.spr_u201C_ = recoveredValue44;
            com.spire.presentation.packages.sprjcaa recoveredValue46 = new com.spire.presentation.packages.sprjcaa((int)(arg0));
            this.spr_u233B_ = recoveredValue46;
            com.spire.presentation.packages.sprjcaa recoveredValue48 = new com.spire.presentation.packages.sprjcaa((int)(arg0));
            this.spr_u2018_ = recoveredValue48;
            return;
         } else {
            com.spire.presentation.packages.sprbuz[] recoveredValue49 = ((com.spire.presentation.packages.sprlsz)(this)).spr_u232D_;
            com.spire.presentation.packages.sprbuz recoveredValue51 = new com.spire.presentation.packages.sprbuz();
            int recoveredValue52 = recoveredValue32 + (1);
            ((java.lang.Object[])(recoveredValue49))[recoveredValue32] = recoveredValue51;
            int recoveredValue53 = (int)(recoveredValue52);
            int recoveredValue54 = (int)(recoveredValue52);
            recoveredValue32 = recoveredValue53;
            recoveredValue33 = recoveredValue54;
            continue looprecoveredValue34;
         }
      }
   }
}
