package com.spire.presentation.packages;


import com.spire.presentation.packages.spramja;
import com.spire.presentation.packages.sprjyk;
import com.spire.presentation.packages.sprtxaa;
public class sprssy {
   private boolean spr_u00AE_;
   public static final int spr_u00A9_ = 32768;
   public static final int spr_u2019_ = 8192;
   private int spr_u00B6_;
   private boolean spr_u201C_;
   private boolean spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   public static final int spr_u201D_ = 16384;
   public static final int spr_u2031_ = 8;

   public int spr_u2590__u258C_/* $VF was: spr▐▌ */() {
      return this.spr_u00B6_;
   }

   public sprssy(byte[] abyte) {
      int[] aint5 = new int[1];
      boolean flag = true;
      aint5[0] = this.spr_u00B6_;
      int[] aint = aint5;
      boolean[] aboolean = new boolean[1];
      flag = true;
      aboolean[0] = this.spr_u2018_;
      boolean[] aboolean1 = new boolean[1];
      flag = true;
      aboolean1[0] = this.spr_u00AE_;
      boolean[] aboolean2 = new boolean[1];
      flag = true;
      aboolean2[0] = this.spr_u201C_;
      int[] aint4 = new int[1];
      flag = true;
      aint4[0] = this.spr_u203C_;
      int[] aint1 = aint4;
      aint4 = new int[1];
      flag = true;
      aint4[0] = this.spr_u2020_;
      int[] aint2 = aint4;
      aint4 = new int[1];
      flag = true;
      aint4[0] = this.spr_u2026_;
      int[] a = aint4;
      this.spr_u250A__u258D_/* $VF was: spr┊▍ */(abyte, aint, aboolean, aboolean1, aboolean2, aint1, aint2, a);
      this.spr_u00B6_ = aint[0];
      this.spr_u2018_ = aboolean[0];
      this.spr_u00AE_ = aboolean1[0];
      this.spr_u201C_ = aboolean2[0];
      this.spr_u203C_ = aint1[0];
      this.spr_u2020_ = aint2[0];
      this.spr_u2026_ = a[0];
   }

   public boolean spr_u2159__u258C_/* $VF was: spr⅙▌ */() {
      return this.spr_u201C_;
   }

   public boolean spr_u322D__u20DF__u258D_/* $VF was: spr㈭⃟▍ */() {
      return this.spr_u2018_;
   }

   public int spr_u2120__u258C_/* $VF was: spr℠▌ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u2502__u258D_/* $VF was: spr│▍ */() {
      return this.spr_u00AE_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 2 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 3;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public int spr_u2534__u258D_/* $VF was: spr┴▍ */() {
      return this.spr_u203C_;
   }

   public sprssy(byte[] abyte, int i) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(abyte != null);
      if (abyte == null) {
         throw new IllegalArgumentException("data");
      }

      byte[] aint5 = new byte[8];
      boolean flag = true;
      byte[] a = (byte[])aint5;
      System.arraycopy(abyte, i, a, 0, 8);
      int[] aint5__int_array_735_120 = new int[1];
      flag = true;
      aint5__int_array_735_120[0] = this.spr_u00B6_;
      int[] aint = aint5__int_array_735_120;
      boolean[] aboolean = new boolean[1];
      flag = true;
      aboolean[0] = this.spr_u2018_;
      boolean[] aboolean1 = new boolean[1];
      flag = true;
      aboolean1[0] = this.spr_u00AE_;
      boolean[] aboolean2 = new boolean[1];
      flag = true;
      aboolean2[0] = this.spr_u201C_;
      int[] aint4 = new int[1];
      flag = true;
      aint4[0] = this.spr_u203C_;
      int[] aint1 = aint4;
      aint4 = new int[1];
      flag = true;
      aint4[0] = this.spr_u2020_;
      int[] aint2 = aint4;
      aint4 = new int[1];
      flag = true;
      aint4[0] = this.spr_u2026_;
      int[] ax = aint4;
      this.spr_u250A__u258D_/* $VF was: spr┊▍ */(a, aint, aboolean, aboolean1, aboolean2, aint1, aint2, ax);
      this.spr_u00B6_ = aint[0];
      this.spr_u2018_ = aboolean[0];
      this.spr_u00AE_ = aboolean1[0];
      this.spr_u201C_ = aboolean2[0];
      this.spr_u203C_ = aint1[0];
      this.spr_u2020_ = aint2[0];
      this.spr_u2026_ = aint4[0];
   }

   public int spr_u2102__u258C_/* $VF was: sprℂ▌ */() {
      return this.spr_u2026_;
   }


   private void spr_u250A__u258D_(byte[] arg0, int[] arg1, boolean[] arg2, boolean[] arg3, boolean[] arg4, int[] arg5, int[] arg6, int[] arg7) {
      int recoveredValue0 = arg0.length;
      if (recoveredValue0 != 8) {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
         if (arg0 == null) {
            java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjyk.spr_u2156__u201C_((java.lang.String)(("})T%\u000e3F/[,J`L%\u000ex\u0000M$\u0010O2O-K4K2\u000e.O-Kz\u000e$O4O"))))));
            throw recoveredValue4;
         } else {
            int recoveredValue5 = arg0.length;
            if (!(recoveredValue5 == 8)) {
               java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjyk.spr_u2156__u201C_((java.lang.String)(("})T%\u000e3F/[,J`L%\u000ex\u0000M$\u0010O2O-K4K2\u000e.O-Kz\u000e$O4O"))))));
               throw recoveredValue9;
            }
            int recoveredValue10 = 0;
            int recoveredValue11 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue10));
            int recoveredValue12 = recoveredValue10 + (2);
            int recoveredValue13 = (recoveredValue11 & 65535);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (recoveredValue14 & 65535);
            int recoveredValue16 = (recoveredValue15 & 8192);
            if (recoveredValue16 == 0) {
               arg2[0] = ((0 & 1) != 0);
               int recoveredValue17 = (recoveredValue14 & 65535);
               int recoveredValue18 = (recoveredValue17 & 16384);
               if (recoveredValue18 == 0) {
                  arg3[0] = ((0 & 1) != 0);
                  int recoveredValue19 = (recoveredValue14 & 65535);
                  int recoveredValue20 = (recoveredValue19 & 32768);
                  if (recoveredValue20 == 0) {
                     arg4[0] = ((0 & 1) != 0);
                     int recoveredValue21 = (recoveredValue14 & 65535);
                     int recoveredValue22 = (recoveredValue21 & 255);
                     int recoveredValue23 = recoveredValue22;
                     arg1[0] = recoveredValue23;
                     int recoveredValue24 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue12));
                     int recoveredValue25 = recoveredValue12 + (2);
                     arg5[0] = recoveredValue24;
                     int recoveredValue26 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue25));
                     int recoveredValue27 = recoveredValue25 + (2);
                     arg6[0] = recoveredValue26;
                     int recoveredValue28 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue27));
                     arg7[0] = recoveredValue28;
                     return;
                  } else {
                     arg4[0] = ((1 & 1) != 0);
                     int recoveredValue29 = (recoveredValue14 & 65535);
                     int recoveredValue30 = (recoveredValue29 & 255);
                     int recoveredValue31 = recoveredValue30;
                     arg1[0] = recoveredValue31;
                     int recoveredValue32 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue12));
                     int recoveredValue33 = recoveredValue12 + (2);
                     arg5[0] = recoveredValue32;
                     int recoveredValue34 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue33));
                     int recoveredValue35 = recoveredValue33 + (2);
                     arg6[0] = recoveredValue34;
                     int recoveredValue36 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue35));
                     arg7[0] = recoveredValue36;
                     return;
                  }
               } else {
                  arg3[0] = ((1 & 1) != 0);
                  int recoveredValue37 = (recoveredValue14 & 65535);
                  int recoveredValue38 = (recoveredValue37 & 32768);
                  if (recoveredValue38 == 0) {
                     arg4[0] = ((0 & 1) != 0);
                     int recoveredValue39 = (recoveredValue14 & 65535);
                     int recoveredValue40 = (recoveredValue39 & 255);
                     int recoveredValue41 = recoveredValue40;
                     arg1[0] = recoveredValue41;
                     int recoveredValue42 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue12));
                     int recoveredValue43 = recoveredValue12 + (2);
                     arg5[0] = recoveredValue42;
                     int recoveredValue44 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue43));
                     int recoveredValue45 = recoveredValue43 + (2);
                     arg6[0] = recoveredValue44;
                     int recoveredValue46 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue45));
                     arg7[0] = recoveredValue46;
                     return;
                  } else {
                     arg4[0] = ((1 & 1) != 0);
                     int recoveredValue47 = (recoveredValue14 & 65535);
                     int recoveredValue48 = (recoveredValue47 & 255);
                     int recoveredValue49 = recoveredValue48;
                     arg1[0] = recoveredValue49;
                     int recoveredValue50 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue12));
                     int recoveredValue51 = recoveredValue12 + (2);
                     arg5[0] = recoveredValue50;
                     int recoveredValue52 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue51));
                     int recoveredValue53 = recoveredValue51 + (2);
                     arg6[0] = recoveredValue52;
                     int recoveredValue54 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue53));
                     arg7[0] = recoveredValue54;
                     return;
                  }
               }
            } else {
               arg2[0] = ((1 & 1) != 0);
               int recoveredValue55 = (recoveredValue14 & 65535);
               int recoveredValue56 = (recoveredValue55 & 16384);
               if (recoveredValue56 == 0) {
                  arg3[0] = ((0 & 1) != 0);
                  int recoveredValue57 = (recoveredValue14 & 65535);
                  int recoveredValue58 = (recoveredValue57 & 32768);
                  if (recoveredValue58 == 0) {
                     arg4[0] = ((0 & 1) != 0);
                     int recoveredValue59 = (recoveredValue14 & 65535);
                     int recoveredValue60 = (recoveredValue59 & 255);
                     int recoveredValue61 = recoveredValue60;
                     arg1[0] = recoveredValue61;
                     int recoveredValue62 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue12));
                     int recoveredValue63 = recoveredValue12 + (2);
                     arg5[0] = recoveredValue62;
                     int recoveredValue64 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue63));
                     int recoveredValue65 = recoveredValue63 + (2);
                     arg6[0] = recoveredValue64;
                     int recoveredValue66 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue65));
                     arg7[0] = recoveredValue66;
                     return;
                  } else {
                     arg4[0] = ((1 & 1) != 0);
                     int recoveredValue67 = (recoveredValue14 & 65535);
                     int recoveredValue68 = (recoveredValue67 & 255);
                     int recoveredValue69 = recoveredValue68;
                     arg1[0] = recoveredValue69;
                     int recoveredValue70 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue12));
                     int recoveredValue71 = recoveredValue12 + (2);
                     arg5[0] = recoveredValue70;
                     int recoveredValue72 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue71));
                     int recoveredValue73 = recoveredValue71 + (2);
                     arg6[0] = recoveredValue72;
                     int recoveredValue74 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue73));
                     arg7[0] = recoveredValue74;
                     return;
                  }
               } else {
                  arg3[0] = ((1 & 1) != 0);
                  int recoveredValue75 = (recoveredValue14 & 65535);
                  int recoveredValue76 = (recoveredValue75 & 32768);
                  if (recoveredValue76 == 0) {
                     arg4[0] = ((0 & 1) != 0);
                     int recoveredValue77 = (recoveredValue14 & 65535);
                     int recoveredValue78 = (recoveredValue77 & 255);
                     int recoveredValue79 = recoveredValue78;
                     arg1[0] = recoveredValue79;
                     int recoveredValue80 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue12));
                     int recoveredValue81 = recoveredValue12 + (2);
                     arg5[0] = recoveredValue80;
                     int recoveredValue82 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue81));
                     int recoveredValue83 = recoveredValue81 + (2);
                     arg6[0] = recoveredValue82;
                     int recoveredValue84 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue83));
                     arg7[0] = recoveredValue84;
                     return;
                  } else {
                     arg4[0] = ((1 & 1) != 0);
                     int recoveredValue85 = (recoveredValue14 & 65535);
                     int recoveredValue86 = (recoveredValue85 & 255);
                     int recoveredValue87 = recoveredValue86;
                     arg1[0] = recoveredValue87;
                     int recoveredValue88 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue12));
                     int recoveredValue89 = recoveredValue12 + (2);
                     arg5[0] = recoveredValue88;
                     int recoveredValue90 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue89));
                     int recoveredValue91 = recoveredValue89 + (2);
                     arg6[0] = recoveredValue90;
                     int recoveredValue92 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue91));
                     arg7[0] = recoveredValue92;
                     return;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
         if (arg0 == null) {
            java.lang.IllegalArgumentException recoveredValue96 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjyk.spr_u2156__u201C_((java.lang.String)(("})T%\u000e3F/[,J`L%\u000ex\u0000M$\u0010O2O-K4K2\u000e.O-Kz\u000e$O4O"))))));
            throw recoveredValue96;
         } else {
            int recoveredValue97 = arg0.length;
            if (!(recoveredValue97 == 8)) {
               java.lang.IllegalArgumentException recoveredValue101 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjyk.spr_u2156__u201C_((java.lang.String)(("})T%\u000e3F/[,J`L%\u000ex\u0000M$\u0010O2O-K4K2\u000e.O-Kz\u000e$O4O"))))));
               throw recoveredValue101;
            }
            int recoveredValue102 = 0;
            int recoveredValue103 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue102));
            int recoveredValue104 = recoveredValue102 + (2);
            int recoveredValue105 = (recoveredValue103 & 65535);
            int recoveredValue106 = recoveredValue105;
            int recoveredValue107 = (recoveredValue106 & 65535);
            int recoveredValue108 = (recoveredValue107 & 8192);
            if (recoveredValue108 == 0) {
               arg2[0] = ((0 & 1) != 0);
               int recoveredValue109 = (recoveredValue106 & 65535);
               int recoveredValue110 = (recoveredValue109 & 16384);
               if (recoveredValue110 == 0) {
                  arg3[0] = ((0 & 1) != 0);
                  int recoveredValue111 = (recoveredValue106 & 65535);
                  int recoveredValue112 = (recoveredValue111 & 32768);
                  if (recoveredValue112 == 0) {
                     arg4[0] = ((0 & 1) != 0);
                     int recoveredValue113 = (recoveredValue106 & 65535);
                     int recoveredValue114 = (recoveredValue113 & 255);
                     int recoveredValue115 = recoveredValue114;
                     arg1[0] = recoveredValue115;
                     int recoveredValue116 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue104));
                     int recoveredValue117 = recoveredValue104 + (2);
                     arg5[0] = recoveredValue116;
                     int recoveredValue118 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue117));
                     int recoveredValue119 = recoveredValue117 + (2);
                     arg6[0] = recoveredValue118;
                     int recoveredValue120 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue119));
                     arg7[0] = recoveredValue120;
                     return;
                  } else {
                     arg4[0] = ((1 & 1) != 0);
                     int recoveredValue121 = (recoveredValue106 & 65535);
                     int recoveredValue122 = (recoveredValue121 & 255);
                     int recoveredValue123 = recoveredValue122;
                     arg1[0] = recoveredValue123;
                     int recoveredValue124 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue104));
                     int recoveredValue125 = recoveredValue104 + (2);
                     arg5[0] = recoveredValue124;
                     int recoveredValue126 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue125));
                     int recoveredValue127 = recoveredValue125 + (2);
                     arg6[0] = recoveredValue126;
                     int recoveredValue128 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue127));
                     arg7[0] = recoveredValue128;
                     return;
                  }
               } else {
                  arg3[0] = ((1 & 1) != 0);
                  int recoveredValue129 = (recoveredValue106 & 65535);
                  int recoveredValue130 = (recoveredValue129 & 32768);
                  if (recoveredValue130 == 0) {
                     arg4[0] = ((0 & 1) != 0);
                     int recoveredValue131 = (recoveredValue106 & 65535);
                     int recoveredValue132 = (recoveredValue131 & 255);
                     int recoveredValue133 = recoveredValue132;
                     arg1[0] = recoveredValue133;
                     int recoveredValue134 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue104));
                     int recoveredValue135 = recoveredValue104 + (2);
                     arg5[0] = recoveredValue134;
                     int recoveredValue136 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue135));
                     int recoveredValue137 = recoveredValue135 + (2);
                     arg6[0] = recoveredValue136;
                     int recoveredValue138 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue137));
                     arg7[0] = recoveredValue138;
                     return;
                  } else {
                     arg4[0] = ((1 & 1) != 0);
                     int recoveredValue139 = (recoveredValue106 & 65535);
                     int recoveredValue140 = (recoveredValue139 & 255);
                     int recoveredValue141 = recoveredValue140;
                     arg1[0] = recoveredValue141;
                     int recoveredValue142 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue104));
                     int recoveredValue143 = recoveredValue104 + (2);
                     arg5[0] = recoveredValue142;
                     int recoveredValue144 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue143));
                     int recoveredValue145 = recoveredValue143 + (2);
                     arg6[0] = recoveredValue144;
                     int recoveredValue146 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue145));
                     arg7[0] = recoveredValue146;
                     return;
                  }
               }
            } else {
               arg2[0] = ((1 & 1) != 0);
               int recoveredValue147 = (recoveredValue106 & 65535);
               int recoveredValue148 = (recoveredValue147 & 16384);
               if (recoveredValue148 == 0) {
                  arg3[0] = ((0 & 1) != 0);
                  int recoveredValue149 = (recoveredValue106 & 65535);
                  int recoveredValue150 = (recoveredValue149 & 32768);
                  if (recoveredValue150 == 0) {
                     arg4[0] = ((0 & 1) != 0);
                     int recoveredValue151 = (recoveredValue106 & 65535);
                     int recoveredValue152 = (recoveredValue151 & 255);
                     int recoveredValue153 = recoveredValue152;
                     arg1[0] = recoveredValue153;
                     int recoveredValue154 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue104));
                     int recoveredValue155 = recoveredValue104 + (2);
                     arg5[0] = recoveredValue154;
                     int recoveredValue156 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue155));
                     int recoveredValue157 = recoveredValue155 + (2);
                     arg6[0] = recoveredValue156;
                     int recoveredValue158 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue157));
                     arg7[0] = recoveredValue158;
                     return;
                  } else {
                     arg4[0] = ((1 & 1) != 0);
                     int recoveredValue159 = (recoveredValue106 & 65535);
                     int recoveredValue160 = (recoveredValue159 & 255);
                     int recoveredValue161 = recoveredValue160;
                     arg1[0] = recoveredValue161;
                     int recoveredValue162 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue104));
                     int recoveredValue163 = recoveredValue104 + (2);
                     arg5[0] = recoveredValue162;
                     int recoveredValue164 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue163));
                     int recoveredValue165 = recoveredValue163 + (2);
                     arg6[0] = recoveredValue164;
                     int recoveredValue166 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue165));
                     arg7[0] = recoveredValue166;
                     return;
                  }
               } else {
                  arg3[0] = ((1 & 1) != 0);
                  int recoveredValue167 = (recoveredValue106 & 65535);
                  int recoveredValue168 = (recoveredValue167 & 32768);
                  if (recoveredValue168 == 0) {
                     arg4[0] = ((0 & 1) != 0);
                     int recoveredValue169 = (recoveredValue106 & 65535);
                     int recoveredValue170 = (recoveredValue169 & 255);
                     int recoveredValue171 = recoveredValue170;
                     arg1[0] = recoveredValue171;
                     int recoveredValue172 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue104));
                     int recoveredValue173 = recoveredValue104 + (2);
                     arg5[0] = recoveredValue172;
                     int recoveredValue174 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue173));
                     int recoveredValue175 = recoveredValue173 + (2);
                     arg6[0] = recoveredValue174;
                     int recoveredValue176 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue175));
                     arg7[0] = recoveredValue176;
                     return;
                  } else {
                     arg4[0] = ((1 & 1) != 0);
                     int recoveredValue177 = (recoveredValue106 & 65535);
                     int recoveredValue178 = (recoveredValue177 & 255);
                     int recoveredValue179 = recoveredValue178;
                     arg1[0] = recoveredValue179;
                     int recoveredValue180 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue104));
                     int recoveredValue181 = recoveredValue104 + (2);
                     arg5[0] = recoveredValue180;
                     int recoveredValue182 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue181));
                     int recoveredValue183 = recoveredValue181 + (2);
                     arg6[0] = recoveredValue182;
                     int recoveredValue184 = com.spire.presentation.packages.sprtxaa.spr_u2536__u25A4_((byte[])(arg0), (int)(recoveredValue183));
                     arg7[0] = recoveredValue184;
                     return;
                  }
               }
            }
         }
      }
   }
}
