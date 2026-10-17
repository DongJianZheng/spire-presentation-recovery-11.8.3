package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprdmp;
import com.spire.presentation.packages.spreyc;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprjlk;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import java.util.Enumeration;
import java.util.Hashtable;

public class spruml implements sprmr {
   private static byte[] spr_u2122_;
   private static byte[] spr_u2021_;
   private static byte[] spr_u2022_;
   private static Hashtable spr_u00AE_ = new Hashtable();
   private static byte[] spr_u00A9_;
   private static byte[] spr_u2019_;
   private boolean spr_u00B6_;
   private static byte[] spr_u201C_;
   public static final int spr_u2018_ = 8;
   private byte[] spr_u2020_;
   private int[] spr_u2026_ = null;
   private static byte[] spr_u203C_;
   private static byte[] spr_u201D_ = new byte[]{
      1,
      11,
      12,
      2,
      9,
      13,
      0,
      15,
      4,
      5,
      8,
      14,
      10,
      7,
      6,
      3,
      0,
      1,
      7,
      13,
      11,
      4,
      5,
      2,
      8,
      14,
      15,
      12,
      9,
      10,
      6,
      3,
      8,
      2,
      5,
      0,
      4,
      9,
      15,
      10,
      3,
      7,
      12,
      13,
      6,
      14,
      1,
      11,
      3,
      6,
      0,
      1,
      5,
      13,
      10,
      8,
      11,
      2,
      9,
      7,
      14,
      15,
      12,
      4,
      8,
      13,
      11,
      0,
      4,
      5,
      1,
      2,
      9,
      3,
      12,
      14,
      6,
      15,
      10,
      7,
      12,
      9,
      11,
      1,
      8,
      14,
      2,
      4,
      7,
      3,
      6,
      5,
      10,
      0,
      15,
      13,
      10,
      9,
      6,
      8,
      13,
      14,
      2,
      0,
      15,
      3,
      5,
      11,
      4,
      1,
      12,
      7,
      7,
      4,
      0,
      5,
      10,
      2,
      15,
      14,
      12,
      6,
      1,
      11,
      13,
      9,
      3,
      8
   };
   private static byte[] spr_u2031_;

   @Override
   public int spr_u2543_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.spruml)(this)).spr_u2026_;
      if (!(recoveredValue0 != null)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.spreyc.spr_u2156__u201C_((java.lang.String)(("zLnW\u000f;\f7\n#XmZjSf\u001dmRw\u001djSjIj\\oTpXg"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = (arg1 + 8);
      int recoveredValue6 = arg0.length;
      if (!(recoveredValue5 <= recoveredValue6)) {
         com.spire.presentation.packages.sprddl recoveredValue10 = new com.spire.presentation.packages.sprddl((java.lang.String)((com.spire.presentation.packages.sprdmp.spr_u2156__u201C_((java.lang.String)(("j>s%wpa%e6f\"#$l?##k?q$"))))));
         throw recoveredValue10;
      }
      int recoveredValue11 = (arg3 + 8);
      int recoveredValue12 = arg2.length;
      if (!(recoveredValue11 <= recoveredValue12)) {
         com.spire.presentation.packages.sprwjl recoveredValue16 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.spreyc.spr_u2156__u201C_((java.lang.String)(("lHwMvI#_v[eXq\u001dwRl\u001dpUlOw"))))));
         throw recoveredValue16;
      }
      int[] recoveredValue17 = ((com.spire.presentation.packages.spruml)(this)).spr_u2026_;
      this.spr_u322E__u20DE__u06E9_((int[])(recoveredValue17), (byte[])(arg0), (int)(arg1), (byte[])(arg2), (int)(arg3));
      return (int)(8);
   }

   public static String spr_u251D__u244A_/* $VF was: spr┝⑊ */(byte[] abyte) {
      Enumeration enumeration = spr_u00AE_.keys();

      while (enumeration.hasMoreElements()) {
         String s = (String)enumeration.nextElement();
         if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */((byte[])spr_u00AE_.get(s), abyte)) {
            return s;
         }
      }

      throw new IllegalArgumentException(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0012L\b# q?u9g5gpg9gpm?wpn1spw?#1#;m?t>#?m5"));
   }

   public spruml() {
      this.spr_u2020_ = spr_u2022_;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 178));
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("DrPi1\u00052\t4");
   }

   public static byte[] spr_u233E__u21A1_/* $VF was: spr⌾↡ */(String s) {
      byte[] abyte;
      if ((abyte = (byte[])spr_u00AE_.get(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s))) == null) {
         throw new IllegalArgumentException(
            sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "V>h>l'mpP}A?{p.ps?p#j2o5#$z f#9p!\u0014f6b%o$!|#rF}W5p$!|#rF}Br/p!\u0015.\u0012!|#rF}@r/p!\u0015.\u0014!|#rS1q1n}Yr/p!\u0014.\u0004f#wr/p!\u0014.\u0011!~"
            )
         );
      } else {
         return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprjlk);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtpk);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            if (!(arg1 == null)) {
               java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spreyc.spr_u2156__u201C_((java.lang.String)(("jSu\\oTg\u001ds\\q\\nXwXq\u001ds\\pNfY#Il\u001dDrPi1\u00052\t4\u001djSjI#\u0010#"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg1)).getClass()))).getName())))))).toString())));
               throw recoveredValue12;
            }
            com.spire.presentation.packages.sprfdl recoveredValue16 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.spruml)(this)).spr_u2589_())), (int)(178), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0)))));
            com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue16));
            return;
         } else {
            com.spire.presentation.packages.sprtpk recoveredValue17 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(arg1));
            byte[] recoveredValue18 = ((com.spire.presentation.packages.sprtpk)(recoveredValue17)).spr_u2447_();
            int[] recoveredValue19 = this.spr_u2540__u06E9_((boolean)(arg0), (byte[])(recoveredValue18));
            ((com.spire.presentation.packages.spruml)(this)).spr_u2026_ = recoveredValue19;
            com.spire.presentation.packages.sprfdl recoveredValue23 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.spruml)(this)).spr_u2589_())), (int)(178), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0)))));
            com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue23));
            return;
         }
      } else {
         com.spire.presentation.packages.sprjlk recoveredValue24 = (com.spire.presentation.packages.sprjlk)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprjlk recoveredValue25 = recoveredValue24;
         byte[] recoveredValue26 = ((com.spire.presentation.packages.sprjlk)(recoveredValue24)).spr_u251D__uFE34_();
         byte[] recoveredValue27 = recoveredValue26;
         int recoveredValue28 = recoveredValue26.length;
         byte[] recoveredValue29 = com.spire.presentation.packages.spruml.spr_u2022_;
         int recoveredValue30 = recoveredValue29.length;
         if (!(recoveredValue28 == recoveredValue30)) {
            java.lang.IllegalArgumentException recoveredValue34 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdmp.spr_u2156__u201C_((java.lang.String)(("j>u1o9gpP}a?{ps1p#f4#$lpD\u001fP\u00041h2d4pj>j$"))))));
            throw recoveredValue34;
         }
         byte[] recoveredValue35 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue27));
         ((com.spire.presentation.packages.spruml)(this)).spr_u2020_ = recoveredValue35;
         com.spire.presentation.packages.sprbj recoveredValue36 = ((com.spire.presentation.packages.sprjlk)(recoveredValue25)).spr_u25D1_();
         if (recoveredValue36 == null) {
            com.spire.presentation.packages.sprfdl recoveredValue40 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.spruml)(this)).spr_u2589_())), (int)(178), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0)))));
            com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue40));
            return;
         } else {
            com.spire.presentation.packages.sprbj recoveredValue41 = ((com.spire.presentation.packages.sprjlk)(recoveredValue25)).spr_u25D1_();
            com.spire.presentation.packages.sprtpk recoveredValue42 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue41));
            byte[] recoveredValue43 = ((com.spire.presentation.packages.sprtpk)(recoveredValue42)).spr_u2447_();
            int[] recoveredValue44 = this.spr_u2540__u06E9_((boolean)(arg0), (byte[])(recoveredValue43));
            ((com.spire.presentation.packages.spruml)(this)).spr_u2026_ = recoveredValue44;
            com.spire.presentation.packages.sprfdl recoveredValue48 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.spruml)(this)).spr_u2589_())), (int)(178), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0)))));
            com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue48));
            return;
         }
      }
   }

   static {
      byte[] abyte = new byte[128];
      boolean flag = true;
      abyte[0] = 4;
      abyte[1] = 10;
      abyte[2] = 9;
      abyte[3] = 2;
      abyte[4] = 13;
      abyte[5] = 8;
      abyte[6] = 0;
      abyte[7] = 14;
      abyte[8] = 6;
      abyte[9] = 11;
      abyte[10] = 1;
      abyte[11] = 12;
      abyte[12] = 7;
      abyte[13] = 15;
      abyte[14] = 5;
      abyte[15] = 3;
      abyte[16] = 14;
      abyte[17] = 11;
      abyte[18] = 4;
      abyte[19] = 12;
      abyte[20] = 6;
      abyte[21] = 13;
      abyte[22] = 15;
      abyte[23] = 10;
      abyte[24] = 2;
      abyte[25] = 3;
      abyte[26] = 8;
      abyte[27] = 1;
      abyte[28] = 0;
      abyte[29] = 7;
      abyte[30] = 5;
      abyte[31] = 9;
      abyte[32] = 5;
      abyte[33] = 8;
      abyte[34] = 1;
      abyte[35] = 13;
      abyte[36] = 10;
      abyte[37] = 3;
      abyte[38] = 4;
      abyte[39] = 2;
      abyte[40] = 14;
      abyte[41] = 15;
      abyte[42] = 12;
      abyte[43] = 7;
      abyte[44] = 6;
      abyte[45] = 0;
      abyte[46] = 9;
      abyte[47] = 11;
      abyte[48] = 7;
      abyte[49] = 13;
      abyte[50] = 10;
      abyte[51] = 1;
      abyte[52] = 0;
      abyte[53] = 8;
      abyte[54] = 9;
      abyte[55] = 15;
      abyte[56] = 14;
      abyte[57] = 4;
      abyte[58] = 6;
      abyte[59] = 12;
      abyte[60] = 11;
      abyte[61] = 2;
      abyte[62] = 5;
      abyte[63] = 3;
      abyte[64] = 6;
      abyte[65] = 12;
      abyte[66] = 7;
      abyte[67] = 1;
      abyte[68] = 5;
      abyte[69] = 15;
      abyte[70] = 13;
      abyte[71] = 8;
      abyte[72] = 4;
      abyte[73] = 10;
      abyte[74] = 9;
      abyte[75] = 14;
      abyte[76] = 0;
      abyte[77] = 3;
      abyte[78] = 11;
      abyte[79] = 2;
      abyte[80] = 4;
      abyte[81] = 11;
      abyte[82] = 10;
      abyte[83] = 0;
      abyte[84] = 7;
      abyte[85] = 2;
      abyte[86] = 1;
      abyte[87] = 13;
      abyte[88] = 3;
      abyte[89] = 6;
      abyte[90] = 8;
      abyte[91] = 5;
      abyte[92] = 9;
      abyte[93] = 12;
      abyte[94] = 15;
      abyte[95] = 14;
      abyte[96] = 13;
      abyte[97] = 11;
      abyte[98] = 4;
      abyte[99] = 1;
      abyte[100] = 3;
      abyte[101] = 15;
      abyte[102] = 5;
      abyte[103] = 9;
      abyte[104] = 0;
      abyte[105] = 10;
      abyte[106] = 14;
      abyte[107] = 7;
      abyte[108] = 6;
      abyte[109] = 8;
      abyte[110] = 2;
      abyte[111] = 12;
      abyte[112] = 1;
      abyte[113] = 15;
      abyte[114] = 13;
      abyte[115] = 0;
      abyte[116] = 5;
      abyte[117] = 7;
      abyte[118] = 10;
      abyte[119] = 4;
      abyte[120] = 9;
      abyte[121] = 2;
      abyte[122] = 3;
      abyte[123] = 14;
      abyte[124] = 6;
      abyte[125] = 11;
      abyte[126] = 8;
      abyte[127] = 12;
      spr_u2022_ = abyte;
      abyte = new byte[128];
      flag = true;
      abyte[0] = 4;
      abyte[1] = 2;
      abyte[2] = 15;
      abyte[3] = 5;
      abyte[4] = 9;
      abyte[5] = 1;
      abyte[6] = 0;
      abyte[7] = 8;
      abyte[8] = 14;
      abyte[9] = 3;
      abyte[10] = 11;
      abyte[11] = 12;
      abyte[12] = 13;
      abyte[13] = 7;
      abyte[14] = 10;
      abyte[15] = 6;
      abyte[16] = 12;
      abyte[17] = 9;
      abyte[18] = 15;
      abyte[19] = 14;
      abyte[20] = 8;
      abyte[21] = 1;
      abyte[22] = 3;
      abyte[23] = 10;
      abyte[24] = 2;
      abyte[25] = 7;
      abyte[26] = 4;
      abyte[27] = 13;
      abyte[28] = 6;
      abyte[29] = 0;
      abyte[30] = 11;
      abyte[31] = 5;
      abyte[32] = 13;
      abyte[33] = 8;
      abyte[34] = 14;
      abyte[35] = 12;
      abyte[36] = 7;
      abyte[37] = 3;
      abyte[38] = 9;
      abyte[39] = 10;
      abyte[40] = 1;
      abyte[41] = 5;
      abyte[42] = 2;
      abyte[43] = 4;
      abyte[44] = 6;
      abyte[45] = 15;
      abyte[46] = 0;
      abyte[47] = 11;
      abyte[48] = 14;
      abyte[49] = 9;
      abyte[50] = 11;
      abyte[51] = 2;
      abyte[52] = 5;
      abyte[53] = 15;
      abyte[54] = 7;
      abyte[55] = 1;
      abyte[56] = 0;
      abyte[57] = 13;
      abyte[58] = 12;
      abyte[59] = 6;
      abyte[60] = 10;
      abyte[61] = 4;
      abyte[62] = 3;
      abyte[63] = 8;
      abyte[64] = 3;
      abyte[65] = 14;
      abyte[66] = 5;
      abyte[67] = 9;
      abyte[68] = 6;
      abyte[69] = 8;
      abyte[70] = 0;
      abyte[71] = 13;
      abyte[72] = 10;
      abyte[73] = 11;
      abyte[74] = 7;
      abyte[75] = 12;
      abyte[76] = 2;
      abyte[77] = 1;
      abyte[78] = 15;
      abyte[79] = 4;
      abyte[80] = 8;
      abyte[81] = 15;
      abyte[82] = 6;
      abyte[83] = 11;
      abyte[84] = 1;
      abyte[85] = 9;
      abyte[86] = 12;
      abyte[87] = 5;
      abyte[88] = 13;
      abyte[89] = 3;
      abyte[90] = 7;
      abyte[91] = 10;
      abyte[92] = 0;
      abyte[93] = 14;
      abyte[94] = 2;
      abyte[95] = 4;
      abyte[96] = 9;
      abyte[97] = 11;
      abyte[98] = 12;
      abyte[99] = 0;
      abyte[100] = 3;
      abyte[101] = 6;
      abyte[102] = 7;
      abyte[103] = 5;
      abyte[104] = 4;
      abyte[105] = 8;
      abyte[106] = 14;
      abyte[107] = 15;
      abyte[108] = 1;
      abyte[109] = 10;
      abyte[110] = 2;
      abyte[111] = 13;
      abyte[112] = 12;
      abyte[113] = 6;
      abyte[114] = 5;
      abyte[115] = 2;
      abyte[116] = 11;
      abyte[117] = 0;
      abyte[118] = 9;
      abyte[119] = 13;
      abyte[120] = 3;
      abyte[121] = 14;
      abyte[122] = 7;
      abyte[123] = 10;
      abyte[124] = 15;
      abyte[125] = 4;
      abyte[126] = 1;
      abyte[127] = 8;
      spr_u201C_ = abyte;
      abyte = new byte[128];
      flag = true;
      abyte[0] = 9;
      abyte[1] = 6;
      abyte[2] = 3;
      abyte[3] = 2;
      abyte[4] = 8;
      abyte[5] = 11;
      abyte[6] = 1;
      abyte[7] = 7;
      abyte[8] = 10;
      abyte[9] = 4;
      abyte[10] = 14;
      abyte[11] = 15;
      abyte[12] = 12;
      abyte[13] = 0;
      abyte[14] = 13;
      abyte[15] = 5;
      abyte[16] = 3;
      abyte[17] = 7;
      abyte[18] = 14;
      abyte[19] = 9;
      abyte[20] = 8;
      abyte[21] = 10;
      abyte[22] = 15;
      abyte[23] = 0;
      abyte[24] = 5;
      abyte[25] = 2;
      abyte[26] = 6;
      abyte[27] = 12;
      abyte[28] = 11;
      abyte[29] = 4;
      abyte[30] = 13;
      abyte[31] = 1;
      abyte[32] = 14;
      abyte[33] = 4;
      abyte[34] = 6;
      abyte[35] = 2;
      abyte[36] = 11;
      abyte[37] = 3;
      abyte[38] = 13;
      abyte[39] = 8;
      abyte[40] = 12;
      abyte[41] = 15;
      abyte[42] = 5;
      abyte[43] = 10;
      abyte[44] = 0;
      abyte[45] = 7;
      abyte[46] = 1;
      abyte[47] = 9;
      abyte[48] = 14;
      abyte[49] = 7;
      abyte[50] = 10;
      abyte[51] = 12;
      abyte[52] = 13;
      abyte[53] = 1;
      abyte[54] = 3;
      abyte[55] = 9;
      abyte[56] = 0;
      abyte[57] = 2;
      abyte[58] = 11;
      abyte[59] = 4;
      abyte[60] = 15;
      abyte[61] = 8;
      abyte[62] = 5;
      abyte[63] = 6;
      abyte[64] = 11;
      abyte[65] = 5;
      abyte[66] = 1;
      abyte[67] = 9;
      abyte[68] = 8;
      abyte[69] = 13;
      abyte[70] = 15;
      abyte[71] = 0;
      abyte[72] = 14;
      abyte[73] = 4;
      abyte[74] = 2;
      abyte[75] = 3;
      abyte[76] = 12;
      abyte[77] = 7;
      abyte[78] = 10;
      abyte[79] = 6;
      abyte[80] = 3;
      abyte[81] = 10;
      abyte[82] = 13;
      abyte[83] = 12;
      abyte[84] = 1;
      abyte[85] = 2;
      abyte[86] = 0;
      abyte[87] = 11;
      abyte[88] = 7;
      abyte[89] = 5;
      abyte[90] = 9;
      abyte[91] = 4;
      abyte[92] = 8;
      abyte[93] = 15;
      abyte[94] = 14;
      abyte[95] = 6;
      abyte[96] = 1;
      abyte[97] = 13;
      abyte[98] = 2;
      abyte[99] = 9;
      abyte[100] = 7;
      abyte[101] = 10;
      abyte[102] = 6;
      abyte[103] = 0;
      abyte[104] = 8;
      abyte[105] = 12;
      abyte[106] = 4;
      abyte[107] = 5;
      abyte[108] = 15;
      abyte[109] = 3;
      abyte[110] = 11;
      abyte[111] = 14;
      abyte[112] = 11;
      abyte[113] = 10;
      abyte[114] = 15;
      abyte[115] = 5;
      abyte[116] = 0;
      abyte[117] = 12;
      abyte[118] = 14;
      abyte[119] = 8;
      abyte[120] = 6;
      abyte[121] = 2;
      abyte[122] = 3;
      abyte[123] = 9;
      abyte[124] = 1;
      abyte[125] = 7;
      abyte[126] = 13;
      abyte[127] = 4;
      spr_u00A9_ = abyte;
      abyte = new byte[128];
      flag = true;
      abyte[0] = 8;
      abyte[1] = 4;
      abyte[2] = 11;
      abyte[3] = 1;
      abyte[4] = 3;
      abyte[5] = 5;
      abyte[6] = 0;
      abyte[7] = 9;
      abyte[8] = 2;
      abyte[9] = 14;
      abyte[10] = 10;
      abyte[11] = 12;
      abyte[12] = 13;
      abyte[13] = 6;
      abyte[14] = 7;
      abyte[15] = 15;
      abyte[16] = 0;
      abyte[17] = 1;
      abyte[18] = 2;
      abyte[19] = 10;
      abyte[20] = 4;
      abyte[21] = 13;
      abyte[22] = 5;
      abyte[23] = 12;
      abyte[24] = 9;
      abyte[25] = 7;
      abyte[26] = 3;
      abyte[27] = 15;
      abyte[28] = 11;
      abyte[29] = 8;
      abyte[30] = 6;
      abyte[31] = 14;
      abyte[32] = 14;
      abyte[33] = 12;
      abyte[34] = 0;
      abyte[35] = 10;
      abyte[36] = 9;
      abyte[37] = 2;
      abyte[38] = 13;
      abyte[39] = 11;
      abyte[40] = 7;
      abyte[41] = 5;
      abyte[42] = 8;
      abyte[43] = 15;
      abyte[44] = 3;
      abyte[45] = 6;
      abyte[46] = 1;
      abyte[47] = 4;
      abyte[48] = 7;
      abyte[49] = 5;
      abyte[50] = 0;
      abyte[51] = 13;
      abyte[52] = 11;
      abyte[53] = 6;
      abyte[54] = 1;
      abyte[55] = 2;
      abyte[56] = 3;
      abyte[57] = 10;
      abyte[58] = 12;
      abyte[59] = 15;
      abyte[60] = 4;
      abyte[61] = 14;
      abyte[62] = 9;
      abyte[63] = 8;
      abyte[64] = 2;
      abyte[65] = 7;
      abyte[66] = 12;
      abyte[67] = 15;
      abyte[68] = 9;
      abyte[69] = 5;
      abyte[70] = 10;
      abyte[71] = 11;
      abyte[72] = 1;
      abyte[73] = 4;
      abyte[74] = 0;
      abyte[75] = 13;
      abyte[76] = 6;
      abyte[77] = 8;
      abyte[78] = 14;
      abyte[79] = 3;
      abyte[80] = 8;
      abyte[81] = 3;
      abyte[82] = 2;
      abyte[83] = 6;
      abyte[84] = 4;
      abyte[85] = 13;
      abyte[86] = 14;
      abyte[87] = 11;
      abyte[88] = 12;
      abyte[89] = 1;
      abyte[90] = 7;
      abyte[91] = 15;
      abyte[92] = 10;
      abyte[93] = 0;
      abyte[94] = 9;
      abyte[95] = 5;
      abyte[96] = 5;
      abyte[97] = 2;
      abyte[98] = 10;
      abyte[99] = 11;
      abyte[100] = 9;
      abyte[101] = 1;
      abyte[102] = 12;
      abyte[103] = 3;
      abyte[104] = 7;
      abyte[105] = 4;
      abyte[106] = 13;
      abyte[107] = 0;
      abyte[108] = 6;
      abyte[109] = 15;
      abyte[110] = 8;
      abyte[111] = 14;
      abyte[112] = 0;
      abyte[113] = 4;
      abyte[114] = 11;
      abyte[115] = 14;
      abyte[116] = 8;
      abyte[117] = 3;
      abyte[118] = 7;
      abyte[119] = 1;
      abyte[120] = 10;
      abyte[121] = 2;
      abyte[122] = 9;
      abyte[123] = 6;
      abyte[124] = 15;
      abyte[125] = 13;
      abyte[126] = 5;
      abyte[127] = 12;
      spr_u2021_ = abyte;
      abyte = new byte[128];
      flag = true;
      abyte[0] = 15;
      abyte[1] = 12;
      abyte[2] = 2;
      abyte[3] = 10;
      abyte[4] = 6;
      abyte[5] = 4;
      abyte[6] = 5;
      abyte[7] = 0;
      abyte[8] = 7;
      abyte[9] = 9;
      abyte[10] = 14;
      abyte[11] = 13;
      abyte[12] = 1;
      abyte[13] = 11;
      abyte[14] = 8;
      abyte[15] = 3;
      abyte[16] = 11;
      abyte[17] = 6;
      abyte[18] = 3;
      abyte[19] = 4;
      abyte[20] = 12;
      abyte[21] = 15;
      abyte[22] = 14;
      abyte[23] = 2;
      abyte[24] = 7;
      abyte[25] = 13;
      abyte[26] = 8;
      abyte[27] = 0;
      abyte[28] = 5;
      abyte[29] = 10;
      abyte[30] = 9;
      abyte[31] = 1;
      abyte[32] = 1;
      abyte[33] = 12;
      abyte[34] = 11;
      abyte[35] = 0;
      abyte[36] = 15;
      abyte[37] = 14;
      abyte[38] = 6;
      abyte[39] = 5;
      abyte[40] = 10;
      abyte[41] = 13;
      abyte[42] = 4;
      abyte[43] = 8;
      abyte[44] = 9;
      abyte[45] = 3;
      abyte[46] = 7;
      abyte[47] = 2;
      abyte[48] = 1;
      abyte[49] = 5;
      abyte[50] = 14;
      abyte[51] = 12;
      abyte[52] = 10;
      abyte[53] = 7;
      abyte[54] = 0;
      abyte[55] = 13;
      abyte[56] = 6;
      abyte[57] = 2;
      abyte[58] = 11;
      abyte[59] = 4;
      abyte[60] = 9;
      abyte[61] = 3;
      abyte[62] = 15;
      abyte[63] = 8;
      abyte[64] = 0;
      abyte[65] = 12;
      abyte[66] = 8;
      abyte[67] = 9;
      abyte[68] = 13;
      abyte[69] = 2;
      abyte[70] = 10;
      abyte[71] = 11;
      abyte[72] = 7;
      abyte[73] = 3;
      abyte[74] = 6;
      abyte[75] = 5;
      abyte[76] = 4;
      abyte[77] = 14;
      abyte[78] = 15;
      abyte[79] = 1;
      abyte[80] = 8;
      abyte[81] = 0;
      abyte[82] = 15;
      abyte[83] = 3;
      abyte[84] = 2;
      abyte[85] = 5;
      abyte[86] = 14;
      abyte[87] = 11;
      abyte[88] = 1;
      abyte[89] = 10;
      abyte[90] = 4;
      abyte[91] = 7;
      abyte[92] = 12;
      abyte[93] = 9;
      abyte[94] = 13;
      abyte[95] = 6;
      abyte[96] = 3;
      abyte[97] = 0;
      abyte[98] = 6;
      abyte[99] = 15;
      abyte[100] = 1;
      abyte[101] = 14;
      abyte[102] = 9;
      abyte[103] = 2;
      abyte[104] = 13;
      abyte[105] = 8;
      abyte[106] = 12;
      abyte[107] = 4;
      abyte[108] = 11;
      abyte[109] = 10;
      abyte[110] = 5;
      abyte[111] = 7;
      abyte[112] = 1;
      abyte[113] = 10;
      abyte[114] = 6;
      abyte[115] = 8;
      abyte[116] = 15;
      abyte[117] = 11;
      abyte[118] = 0;
      abyte[119] = 4;
      abyte[120] = 12;
      abyte[121] = 3;
      abyte[122] = 5;
      abyte[123] = 9;
      abyte[124] = 7;
      abyte[125] = 13;
      abyte[126] = 2;
      abyte[127] = 14;
      spr_u2031_ = abyte;
      abyte = new byte[128];
      flag = true;
      abyte[0] = 12;
      abyte[1] = 4;
      abyte[2] = 6;
      abyte[3] = 2;
      abyte[4] = 10;
      abyte[5] = 5;
      abyte[6] = 11;
      abyte[7] = 9;
      abyte[8] = 14;
      abyte[9] = 8;
      abyte[10] = 13;
      abyte[11] = 7;
      abyte[12] = 0;
      abyte[13] = 3;
      abyte[14] = 15;
      abyte[15] = 1;
      abyte[16] = 6;
      abyte[17] = 8;
      abyte[18] = 2;
      abyte[19] = 3;
      abyte[20] = 9;
      abyte[21] = 10;
      abyte[22] = 5;
      abyte[23] = 12;
      abyte[24] = 1;
      abyte[25] = 14;
      abyte[26] = 4;
      abyte[27] = 7;
      abyte[28] = 11;
      abyte[29] = 13;
      abyte[30] = 0;
      abyte[31] = 15;
      abyte[32] = 11;
      abyte[33] = 3;
      abyte[34] = 5;
      abyte[35] = 8;
      abyte[36] = 2;
      abyte[37] = 15;
      abyte[38] = 10;
      abyte[39] = 13;
      abyte[40] = 14;
      abyte[41] = 1;
      abyte[42] = 7;
      abyte[43] = 4;
      abyte[44] = 12;
      abyte[45] = 9;
      abyte[46] = 6;
      abyte[47] = 0;
      abyte[48] = 12;
      abyte[49] = 8;
      abyte[50] = 2;
      abyte[51] = 1;
      abyte[52] = 13;
      abyte[53] = 4;
      abyte[54] = 15;
      abyte[55] = 6;
      abyte[56] = 7;
      abyte[57] = 0;
      abyte[58] = 10;
      abyte[59] = 5;
      abyte[60] = 3;
      abyte[61] = 14;
      abyte[62] = 9;
      abyte[63] = 11;
      abyte[64] = 7;
      abyte[65] = 15;
      abyte[66] = 5;
      abyte[67] = 10;
      abyte[68] = 8;
      abyte[69] = 1;
      abyte[70] = 6;
      abyte[71] = 13;
      abyte[72] = 0;
      abyte[73] = 9;
      abyte[74] = 3;
      abyte[75] = 14;
      abyte[76] = 11;
      abyte[77] = 4;
      abyte[78] = 2;
      abyte[79] = 12;
      abyte[80] = 5;
      abyte[81] = 13;
      abyte[82] = 15;
      abyte[83] = 6;
      abyte[84] = 9;
      abyte[85] = 2;
      abyte[86] = 12;
      abyte[87] = 10;
      abyte[88] = 11;
      abyte[89] = 7;
      abyte[90] = 8;
      abyte[91] = 1;
      abyte[92] = 4;
      abyte[93] = 3;
      abyte[94] = 14;
      abyte[95] = 0;
      abyte[96] = 8;
      abyte[97] = 14;
      abyte[98] = 2;
      abyte[99] = 5;
      abyte[100] = 6;
      abyte[101] = 9;
      abyte[102] = 1;
      abyte[103] = 12;
      abyte[104] = 15;
      abyte[105] = 4;
      abyte[106] = 11;
      abyte[107] = 0;
      abyte[108] = 13;
      abyte[109] = 10;
      abyte[110] = 3;
      abyte[111] = 7;
      abyte[112] = 1;
      abyte[113] = 7;
      abyte[114] = 14;
      abyte[115] = 13;
      abyte[116] = 0;
      abyte[117] = 5;
      abyte[118] = 8;
      abyte[119] = 3;
      abyte[120] = 4;
      abyte[121] = 15;
      abyte[122] = 10;
      abyte[123] = 6;
      abyte[124] = 9;
      abyte[125] = 12;
      abyte[126] = 11;
      abyte[127] = 2;
      spr_u203C_ = abyte;
      abyte = new byte[128];
      flag = true;
      abyte[0] = 4;
      abyte[1] = 10;
      abyte[2] = 9;
      abyte[3] = 2;
      abyte[4] = 13;
      abyte[5] = 8;
      abyte[6] = 0;
      abyte[7] = 14;
      abyte[8] = 6;
      abyte[9] = 11;
      abyte[10] = 1;
      abyte[11] = 12;
      abyte[12] = 7;
      abyte[13] = 15;
      abyte[14] = 5;
      abyte[15] = 3;
      abyte[16] = 14;
      abyte[17] = 11;
      abyte[18] = 4;
      abyte[19] = 12;
      abyte[20] = 6;
      abyte[21] = 13;
      abyte[22] = 15;
      abyte[23] = 10;
      abyte[24] = 2;
      abyte[25] = 3;
      abyte[26] = 8;
      abyte[27] = 1;
      abyte[28] = 0;
      abyte[29] = 7;
      abyte[30] = 5;
      abyte[31] = 9;
      abyte[32] = 5;
      abyte[33] = 8;
      abyte[34] = 1;
      abyte[35] = 13;
      abyte[36] = 10;
      abyte[37] = 3;
      abyte[38] = 4;
      abyte[39] = 2;
      abyte[40] = 14;
      abyte[41] = 15;
      abyte[42] = 12;
      abyte[43] = 7;
      abyte[44] = 6;
      abyte[45] = 0;
      abyte[46] = 9;
      abyte[47] = 11;
      abyte[48] = 7;
      abyte[49] = 13;
      abyte[50] = 10;
      abyte[51] = 1;
      abyte[52] = 0;
      abyte[53] = 8;
      abyte[54] = 9;
      abyte[55] = 15;
      abyte[56] = 14;
      abyte[57] = 4;
      abyte[58] = 6;
      abyte[59] = 12;
      abyte[60] = 11;
      abyte[61] = 2;
      abyte[62] = 5;
      abyte[63] = 3;
      abyte[64] = 6;
      abyte[65] = 12;
      abyte[66] = 7;
      abyte[67] = 1;
      abyte[68] = 5;
      abyte[69] = 15;
      abyte[70] = 13;
      abyte[71] = 8;
      abyte[72] = 4;
      abyte[73] = 10;
      abyte[74] = 9;
      abyte[75] = 14;
      abyte[76] = 0;
      abyte[77] = 3;
      abyte[78] = 11;
      abyte[79] = 2;
      abyte[80] = 4;
      abyte[81] = 11;
      abyte[82] = 10;
      abyte[83] = 0;
      abyte[84] = 7;
      abyte[85] = 2;
      abyte[86] = 1;
      abyte[87] = 13;
      abyte[88] = 3;
      abyte[89] = 6;
      abyte[90] = 8;
      abyte[91] = 5;
      abyte[92] = 9;
      abyte[93] = 12;
      abyte[94] = 15;
      abyte[95] = 14;
      abyte[96] = 13;
      abyte[97] = 11;
      abyte[98] = 4;
      abyte[99] = 1;
      abyte[100] = 3;
      abyte[101] = 15;
      abyte[102] = 5;
      abyte[103] = 9;
      abyte[104] = 0;
      abyte[105] = 10;
      abyte[106] = 14;
      abyte[107] = 7;
      abyte[108] = 6;
      abyte[109] = 8;
      abyte[110] = 2;
      abyte[111] = 12;
      abyte[112] = 1;
      abyte[113] = 15;
      abyte[114] = 13;
      abyte[115] = 0;
      abyte[116] = 5;
      abyte[117] = 7;
      abyte[118] = 10;
      abyte[119] = 4;
      abyte[120] = 9;
      abyte[121] = 2;
      abyte[122] = 3;
      abyte[123] = 14;
      abyte[124] = 6;
      abyte[125] = 11;
      abyte[126] = 8;
      abyte[127] = 12;
      spr_u2122_ = abyte;
      abyte = new byte[128];
      flag = true;
      abyte[0] = 10;
      abyte[1] = 4;
      abyte[2] = 5;
      abyte[3] = 6;
      abyte[4] = 8;
      abyte[5] = 1;
      abyte[6] = 3;
      abyte[7] = 7;
      abyte[8] = 13;
      abyte[9] = 12;
      abyte[10] = 14;
      abyte[11] = 0;
      abyte[12] = 9;
      abyte[13] = 2;
      abyte[14] = 11;
      abyte[15] = 15;
      abyte[16] = 5;
      abyte[17] = 15;
      abyte[18] = 4;
      abyte[19] = 0;
      abyte[20] = 2;
      abyte[21] = 13;
      abyte[22] = 11;
      abyte[23] = 9;
      abyte[24] = 1;
      abyte[25] = 7;
      abyte[26] = 6;
      abyte[27] = 3;
      abyte[28] = 12;
      abyte[29] = 14;
      abyte[30] = 10;
      abyte[31] = 8;
      abyte[32] = 7;
      abyte[33] = 15;
      abyte[34] = 12;
      abyte[35] = 14;
      abyte[36] = 9;
      abyte[37] = 4;
      abyte[38] = 1;
      abyte[39] = 0;
      abyte[40] = 3;
      abyte[41] = 11;
      abyte[42] = 5;
      abyte[43] = 2;
      abyte[44] = 6;
      abyte[45] = 10;
      abyte[46] = 8;
      abyte[47] = 13;
      abyte[48] = 4;
      abyte[49] = 10;
      abyte[50] = 7;
      abyte[51] = 12;
      abyte[52] = 0;
      abyte[53] = 15;
      abyte[54] = 2;
      abyte[55] = 8;
      abyte[56] = 14;
      abyte[57] = 1;
      abyte[58] = 6;
      abyte[59] = 5;
      abyte[60] = 13;
      abyte[61] = 11;
      abyte[62] = 9;
      abyte[63] = 3;
      abyte[64] = 7;
      abyte[65] = 6;
      abyte[66] = 4;
      abyte[67] = 11;
      abyte[68] = 9;
      abyte[69] = 12;
      abyte[70] = 2;
      abyte[71] = 10;
      abyte[72] = 1;
      abyte[73] = 8;
      abyte[74] = 0;
      abyte[75] = 14;
      abyte[76] = 15;
      abyte[77] = 13;
      abyte[78] = 3;
      abyte[79] = 5;
      abyte[80] = 7;
      abyte[81] = 6;
      abyte[82] = 2;
      abyte[83] = 4;
      abyte[84] = 13;
      abyte[85] = 9;
      abyte[86] = 15;
      abyte[87] = 0;
      abyte[88] = 10;
      abyte[89] = 1;
      abyte[90] = 5;
      abyte[91] = 11;
      abyte[92] = 8;
      abyte[93] = 14;
      abyte[94] = 12;
      abyte[95] = 3;
      abyte[96] = 13;
      abyte[97] = 14;
      abyte[98] = 4;
      abyte[99] = 1;
      abyte[100] = 7;
      abyte[101] = 0;
      abyte[102] = 5;
      abyte[103] = 10;
      abyte[104] = 3;
      abyte[105] = 12;
      abyte[106] = 8;
      abyte[107] = 15;
      abyte[108] = 6;
      abyte[109] = 2;
      abyte[110] = 9;
      abyte[111] = 11;
      abyte[112] = 1;
      abyte[113] = 3;
      abyte[114] = 10;
      abyte[115] = 9;
      abyte[116] = 5;
      abyte[117] = 11;
      abyte[118] = 4;
      abyte[119] = 15;
      abyte[120] = 8;
      abyte[121] = 6;
      abyte[122] = 7;
      abyte[123] = 14;
      abyte[124] = 13;
      abyte[125] = 0;
      abyte[126] = 2;
      abyte[127] = 12;
      spr_u2019_ = abyte;
      spr_u2021__u21A1_/* $VF was: spr‡↡ */("Default", spr_u2022_);
      spr_u2021__u21A1_/* $VF was: spr‡↡ */(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("F}W\u0015P\u0004"), spr_u201C_);
      spr_u2021__u21A1_/* $VF was: spr‡↡ */(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0010B"), spr_u00A9_);
      spr_u2021__u21A1_/* $VF was: spr‡↡ */(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015.\u0012"), spr_u2021_);
      spr_u2021__u21A1_/* $VF was: spr‡↡ */(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0010@"), spr_u201D_);
      spr_u2021__u21A1_/* $VF was: spr‡↡ */(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015.\u0014"), spr_u2031_);
      spr_u2021__u21A1_/* $VF was: spr‡↡ */(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\\q\\n\u0010Y"), spr_u203C_);
      spr_u2021__u21A1_/* $VF was: spr‡↡ */(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("G}W\u0015P\u0004"), spr_u2122_);
      spr_u2021__u21A1_/* $VF was: spr‡↡ */(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0010B"), spr_u2019_);
   }

   private static void spr_u2021__u21A1_(String arg0, byte[] arg1) {
      spr_u00AE_.put(sprkoe.spr_u2543__u201D_(arg0), arg1);
   }


   private void spr_u322E__u20DE__u06E9_(int[] arg0, byte[] arg1, int arg2, byte[] arg3, int arg4) {
      int recoveredValue0 = this.spr_u258C__uFE3B_((byte[])(arg1), (int)(arg2));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg2 + 4);
      int recoveredValue3 = this.spr_u258C__uFE3B_((byte[])(arg1), (int)(recoveredValue2));
      int recoveredValue4 = recoveredValue3;
      boolean recoveredValue5 = ((com.spire.presentation.packages.spruml)(this)).spr_u00B6_;
      if ((recoveredValue5 ? 1 : 0) == 0) {
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(recoveredValue1);
         int recoveredValue8 = (int)(recoveredValue4);
         int recoveredValue9 = (int)(recoveredValue6);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 >= 8) {
               int recoveredValue12 = 0;
               int recoveredValue13 = (int)(recoveredValue7);
               int recoveredValue14 = (int)(recoveredValue8);
               int recoveredValue15 = (int)(recoveredValue12);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  if (recoveredValue16 >= 3) {
                     int recoveredValue18 = arg0[0];
                     int recoveredValue19 = this.spr_u222D__u21A1_((int)(recoveredValue13), (int)(recoveredValue18));
                     int recoveredValue20 = (recoveredValue14 ^ recoveredValue19);
                     int recoveredValue21 = recoveredValue20;
                     this.spr_u2517__uFE3C_((int)(recoveredValue13), (byte[])(arg3), (int)(arg4));
                     int recoveredValue22 = (arg4 + 4);
                     this.spr_u2517__uFE3C_((int)(recoveredValue20), (byte[])(arg3), (int)(recoveredValue22));
                     return;
                  } else {
                     int recoveredValue23 = 7;
                     int recoveredValue24 = (int)(recoveredValue13);
                     int recoveredValue25 = (int)(recoveredValue14);
                     int recoveredValue26 = (int)(recoveredValue23);
                     int recoveredValue27 = (int)(7);
                     looprecoveredValue28: while (true) {
                        if (recoveredValue27 < 0) {
                           int recoveredValue29 = recoveredValue15 + (1);
                           int recoveredValue30 = (int)(recoveredValue24);
                           int recoveredValue31 = (int)(recoveredValue25);
                           int recoveredValue32 = (int)(recoveredValue29);
                           int recoveredValue33 = (int)(recoveredValue29);
                           recoveredValue13 = recoveredValue30;
                           recoveredValue14 = recoveredValue31;
                           recoveredValue15 = recoveredValue32;
                           recoveredValue16 = recoveredValue33;
                           continue looprecoveredValue17;
                        } else {
                           if (recoveredValue15 != 2) {
                              int recoveredValue34 = recoveredValue24;
                              int recoveredValue35 = arg0[recoveredValue26];
                              int recoveredValue36 = this.spr_u222D__u21A1_((int)(recoveredValue24), (int)(recoveredValue35));
                              int recoveredValue37 = (recoveredValue25 ^ recoveredValue36);
                              int recoveredValue38 = recoveredValue26 + (-1);
                              int recoveredValue39 = recoveredValue37;
                              int recoveredValue40 = recoveredValue34;
                              int recoveredValue41 = (int)(recoveredValue39);
                              int recoveredValue42 = (int)(recoveredValue40);
                              int recoveredValue43 = (int)(recoveredValue38);
                              int recoveredValue44 = (int)(recoveredValue38);
                              recoveredValue24 = recoveredValue41;
                              recoveredValue25 = recoveredValue42;
                              recoveredValue26 = recoveredValue43;
                              recoveredValue27 = recoveredValue44;
                              continue looprecoveredValue28;
                           } else {
                              if (recoveredValue26 != 0) {
                                 int recoveredValue45 = recoveredValue24;
                                 int recoveredValue46 = arg0[recoveredValue26];
                                 int recoveredValue47 = this.spr_u222D__u21A1_((int)(recoveredValue24), (int)(recoveredValue46));
                                 int recoveredValue48 = (recoveredValue25 ^ recoveredValue47);
                                 int recoveredValue49 = recoveredValue26 + (-1);
                                 int recoveredValue50 = recoveredValue48;
                                 int recoveredValue51 = recoveredValue45;
                                 int recoveredValue52 = (int)(recoveredValue50);
                                 int recoveredValue53 = (int)(recoveredValue51);
                                 int recoveredValue54 = (int)(recoveredValue49);
                                 int recoveredValue55 = (int)(recoveredValue49);
                                 recoveredValue24 = recoveredValue52;
                                 recoveredValue25 = recoveredValue53;
                                 recoveredValue26 = recoveredValue54;
                                 recoveredValue27 = recoveredValue55;
                                 continue looprecoveredValue28;
                              } else {
                                 int recoveredValue56 = recoveredValue15 + (1);
                                 int recoveredValue57 = (int)(recoveredValue24);
                                 int recoveredValue58 = (int)(recoveredValue25);
                                 int recoveredValue59 = (int)(recoveredValue56);
                                 int recoveredValue60 = (int)(recoveredValue56);
                                 recoveredValue13 = recoveredValue57;
                                 recoveredValue14 = recoveredValue58;
                                 recoveredValue15 = recoveredValue59;
                                 recoveredValue16 = recoveredValue60;
                                 continue looprecoveredValue17;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue61 = recoveredValue7;
               int recoveredValue62 = arg0[recoveredValue9];
               int recoveredValue63 = this.spr_u222D__u21A1_((int)(recoveredValue7), (int)(recoveredValue62));
               int recoveredValue64 = (recoveredValue8 ^ recoveredValue63);
               int recoveredValue65 = recoveredValue9 + (1);
               int recoveredValue66 = recoveredValue64;
               int recoveredValue67 = recoveredValue61;
               int recoveredValue68 = (int)(recoveredValue66);
               int recoveredValue69 = (int)(recoveredValue67);
               int recoveredValue70 = (int)(recoveredValue65);
               int recoveredValue71 = (int)(recoveredValue65);
               recoveredValue7 = recoveredValue68;
               recoveredValue8 = recoveredValue69;
               recoveredValue9 = recoveredValue70;
               recoveredValue10 = recoveredValue71;
               continue looprecoveredValue11;
            }
         }
      } else {
         int recoveredValue72 = 0;
         int recoveredValue73 = (int)(recoveredValue1);
         int recoveredValue74 = (int)(recoveredValue4);
         int recoveredValue75 = (int)(recoveredValue72);
         int recoveredValue76 = (int)(0);
         looprecoveredValue77: while (true) {
            if (recoveredValue76 >= 3) {
               int recoveredValue78 = 7;
               int recoveredValue79 = (int)(recoveredValue73);
               int recoveredValue80 = (int)(recoveredValue74);
               int recoveredValue81 = (int)(recoveredValue78);
               int recoveredValue82 = (int)(7);
               looprecoveredValue83: while (true) {
                  if (recoveredValue82 <= 0) {
                     int recoveredValue84 = arg0[0];
                     int recoveredValue85 = this.spr_u222D__u21A1_((int)(recoveredValue79), (int)(recoveredValue84));
                     int recoveredValue86 = (recoveredValue80 ^ recoveredValue85);
                     int recoveredValue87 = recoveredValue86;
                     this.spr_u2517__uFE3C_((int)(recoveredValue79), (byte[])(arg3), (int)(arg4));
                     int recoveredValue88 = (arg4 + 4);
                     this.spr_u2517__uFE3C_((int)(recoveredValue86), (byte[])(arg3), (int)(recoveredValue88));
                     return;
                  } else {
                     int recoveredValue89 = recoveredValue79;
                     int recoveredValue90 = arg0[recoveredValue81];
                     int recoveredValue91 = this.spr_u222D__u21A1_((int)(recoveredValue79), (int)(recoveredValue90));
                     int recoveredValue92 = (recoveredValue80 ^ recoveredValue91);
                     int recoveredValue93 = recoveredValue81 + (-1);
                     int recoveredValue94 = recoveredValue92;
                     int recoveredValue95 = recoveredValue89;
                     int recoveredValue96 = (int)(recoveredValue94);
                     int recoveredValue97 = (int)(recoveredValue95);
                     int recoveredValue98 = (int)(recoveredValue93);
                     int recoveredValue99 = (int)(recoveredValue93);
                     recoveredValue79 = recoveredValue96;
                     recoveredValue80 = recoveredValue97;
                     recoveredValue81 = recoveredValue98;
                     recoveredValue82 = recoveredValue99;
                     continue looprecoveredValue83;
                  }
               }
            } else {
               int recoveredValue100 = 0;
               int recoveredValue101 = (int)(recoveredValue73);
               int recoveredValue102 = (int)(recoveredValue74);
               int recoveredValue103 = (int)(recoveredValue100);
               int recoveredValue104 = (int)(0);
               looprecoveredValue105: while (true) {
                  if (recoveredValue104 >= 8) {
                     int recoveredValue106 = recoveredValue75 + (1);
                     int recoveredValue107 = (int)(recoveredValue101);
                     int recoveredValue108 = (int)(recoveredValue102);
                     int recoveredValue109 = (int)(recoveredValue106);
                     int recoveredValue110 = (int)(recoveredValue106);
                     recoveredValue73 = recoveredValue107;
                     recoveredValue74 = recoveredValue108;
                     recoveredValue75 = recoveredValue109;
                     recoveredValue76 = recoveredValue110;
                     continue looprecoveredValue77;
                  } else {
                     int recoveredValue111 = recoveredValue101;
                     int recoveredValue112 = arg0[recoveredValue103];
                     int recoveredValue113 = this.spr_u222D__u21A1_((int)(recoveredValue101), (int)(recoveredValue112));
                     int recoveredValue114 = (recoveredValue102 ^ recoveredValue113);
                     int recoveredValue115 = recoveredValue103 + (1);
                     int recoveredValue116 = recoveredValue114;
                     int recoveredValue117 = recoveredValue111;
                     int recoveredValue118 = (int)(recoveredValue116);
                     int recoveredValue119 = (int)(recoveredValue117);
                     int recoveredValue120 = (int)(recoveredValue115);
                     int recoveredValue121 = (int)(recoveredValue115);
                     recoveredValue101 = recoveredValue118;
                     recoveredValue102 = recoveredValue119;
                     recoveredValue103 = recoveredValue120;
                     recoveredValue104 = recoveredValue121;
                     continue looprecoveredValue105;
                  }
               }
            }
         }
      }
   }

   private int[] spr_u2540__u06E9_(boolean arg0, byte[] arg1) {
      ((com.spire.presentation.packages.spruml)(this)).spr_u00B6_ = arg0;
      int recoveredValue0 = arg1.length;
      if (!(recoveredValue0 == 32)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spreyc.spr_u2156__u201C_((java.lang.String)(("vfD#QfSdIk\u001djSu\\oTg\u0013#vfD#SfXgN#Il\u001daX#\u000e1\u001daDwX#\u0010#\u000f6\u000b#_jI\"\u001c\""))))));
         throw recoveredValue4;
      }
      int[] recoveredValue5 = new int[8];
      int[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 == 8) {
            return (int[])(recoveredValue6);
         } else {
            int recoveredValue11 = (recoveredValue8 * 4);
            int recoveredValue12 = this.spr_u258C__uFE3B_((byte[])(arg1), (int)(recoveredValue11));
            int recoveredValue13 = recoveredValue8 + (1);
            recoveredValue6[recoveredValue8] = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            recoveredValue8 = recoveredValue14;
            recoveredValue9 = recoveredValue15;
            continue looprecoveredValue10;
         }
      }
   }

   private int spr_u258C__uFE3B_(byte[] arg0, int arg1) {
      int recoveredValue0 = (arg1 + 3);
      byte recoveredValue1 = arg0[recoveredValue0];
      int recoveredValue2 = (recoveredValue1 << 24);
      int recoveredValue3 = (recoveredValue2 & -16777216);
      int recoveredValue4 = (arg1 + 2);
      byte recoveredValue5 = arg0[recoveredValue4];
      int recoveredValue6 = (recoveredValue5 << 16);
      int recoveredValue7 = (recoveredValue6 & 16711680);
      int recoveredValue8 = (recoveredValue3 + recoveredValue7);
      int recoveredValue9 = (arg1 + 1);
      byte recoveredValue10 = arg0[recoveredValue9];
      int recoveredValue11 = (recoveredValue10 << 8);
      int recoveredValue12 = (recoveredValue11 & 65280);
      int recoveredValue13 = (recoveredValue8 + recoveredValue12);
      byte recoveredValue14 = arg0[arg1];
      int recoveredValue15 = (recoveredValue14 & 255);
      int recoveredValue16 = (recoveredValue13 + recoveredValue15);
      return (int)(recoveredValue16);
   }

   private int spr_u222D__u21A1_(int arg0, int arg1) {
      int recoveredValue0 = (arg1 + arg0);
      int recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.spruml)(this)).spr_u2020_;
      int recoveredValue3 = (recoveredValue1 >> 0);
      int recoveredValue4 = (recoveredValue3 & 15);
      int recoveredValue5 = (0 + recoveredValue4);
      byte recoveredValue6 = recoveredValue2[recoveredValue5];
      int recoveredValue7 = (recoveredValue6 << 0);
      int recoveredValue8 = recoveredValue7;
      byte[] recoveredValue9 = ((com.spire.presentation.packages.spruml)(this)).spr_u2020_;
      int recoveredValue10 = (recoveredValue1 >> 4);
      int recoveredValue11 = (recoveredValue10 & 15);
      int recoveredValue12 = (16 + recoveredValue11);
      byte recoveredValue13 = recoveredValue9[recoveredValue12];
      int recoveredValue14 = (recoveredValue13 << 4);
      int recoveredValue15 = (recoveredValue7 + recoveredValue14);
      int recoveredValue16 = recoveredValue15;
      byte[] recoveredValue17 = ((com.spire.presentation.packages.spruml)(this)).spr_u2020_;
      int recoveredValue18 = (recoveredValue1 >> 8);
      int recoveredValue19 = (recoveredValue18 & 15);
      int recoveredValue20 = (32 + recoveredValue19);
      byte recoveredValue21 = recoveredValue17[recoveredValue20];
      int recoveredValue22 = (recoveredValue21 << 8);
      int recoveredValue23 = (recoveredValue15 + recoveredValue22);
      int recoveredValue24 = recoveredValue23;
      byte[] recoveredValue25 = ((com.spire.presentation.packages.spruml)(this)).spr_u2020_;
      int recoveredValue26 = (recoveredValue1 >> 12);
      int recoveredValue27 = (recoveredValue26 & 15);
      int recoveredValue28 = (48 + recoveredValue27);
      byte recoveredValue29 = recoveredValue25[recoveredValue28];
      int recoveredValue30 = (recoveredValue29 << 12);
      int recoveredValue31 = (recoveredValue23 + recoveredValue30);
      int recoveredValue32 = recoveredValue31;
      byte[] recoveredValue33 = ((com.spire.presentation.packages.spruml)(this)).spr_u2020_;
      int recoveredValue34 = (recoveredValue1 >> 16);
      int recoveredValue35 = (recoveredValue34 & 15);
      int recoveredValue36 = (64 + recoveredValue35);
      byte recoveredValue37 = recoveredValue33[recoveredValue36];
      int recoveredValue38 = (recoveredValue37 << 16);
      int recoveredValue39 = (recoveredValue31 + recoveredValue38);
      int recoveredValue40 = recoveredValue39;
      byte[] recoveredValue41 = ((com.spire.presentation.packages.spruml)(this)).spr_u2020_;
      int recoveredValue42 = (recoveredValue1 >> 20);
      int recoveredValue43 = (recoveredValue42 & 15);
      int recoveredValue44 = (80 + recoveredValue43);
      byte recoveredValue45 = recoveredValue41[recoveredValue44];
      int recoveredValue46 = (recoveredValue45 << 20);
      int recoveredValue47 = (recoveredValue39 + recoveredValue46);
      int recoveredValue48 = recoveredValue47;
      byte[] recoveredValue49 = ((com.spire.presentation.packages.spruml)(this)).spr_u2020_;
      int recoveredValue50 = (recoveredValue1 >> 24);
      int recoveredValue51 = (recoveredValue50 & 15);
      int recoveredValue52 = (96 + recoveredValue51);
      byte recoveredValue53 = recoveredValue49[recoveredValue52];
      int recoveredValue54 = (recoveredValue53 << 24);
      int recoveredValue55 = (recoveredValue47 + recoveredValue54);
      int recoveredValue56 = recoveredValue55;
      byte[] recoveredValue57 = ((com.spire.presentation.packages.spruml)(this)).spr_u2020_;
      int recoveredValue58 = (recoveredValue1 >> 28);
      int recoveredValue59 = (recoveredValue58 & 15);
      int recoveredValue60 = (112 + recoveredValue59);
      byte recoveredValue61 = recoveredValue57[recoveredValue60];
      int recoveredValue62 = (recoveredValue61 << 28);
      int recoveredValue63 = (recoveredValue55 + recoveredValue62);
      int recoveredValue64 = recoveredValue63;
      int recoveredValue65 = (recoveredValue63 << 11);
      int recoveredValue66 = (recoveredValue64 >>> 21);
      int recoveredValue67 = (recoveredValue65 | recoveredValue66);
      return (int)(recoveredValue67);
   }

   private void spr_u2517__uFE3C_(int arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg2 + 3);
      int recoveredValue1 = (arg0 >>> 24);
      byte recoveredValue2 = (byte)(recoveredValue1);
      arg1[recoveredValue0] = recoveredValue2;
      int recoveredValue3 = (arg2 + 2);
      int recoveredValue4 = (arg0 >>> 16);
      byte recoveredValue5 = (byte)(recoveredValue4);
      arg1[recoveredValue3] = recoveredValue5;
      int recoveredValue6 = (arg2 + 1);
      int recoveredValue7 = (arg0 >>> 8);
      byte recoveredValue8 = (byte)(recoveredValue7);
      arg1[recoveredValue6] = recoveredValue8;
      byte recoveredValue9 = (byte)(arg0);
      arg1[arg2] = recoveredValue9;
      return;
   }
}
