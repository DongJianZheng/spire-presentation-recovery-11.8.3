package com.spire.presentation.packages;

public class sprstk implements sprmr {
   private int[] spr_u2020_ = null;
   private boolean spr_u2026_;
   private static final int spr_u203C_ = 65537;
   private static final int spr_u201D_ = 65535;
   public static final int spr_u2031_ = 8;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   public sprstk() {
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 128));
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (sprbj instanceof sprtpk) {
         byte[] abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */();
         this.spr_u2020_ = this.spr_u2540__u06E9_/* $VF was: spr╀۩ */((boolean)i, abyte);
         this.spr_u2026_ = (boolean)i;
         sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), abyte.length * 8, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("EgZh@`H)\\h^hAlXl^)\\h_zIm\f}C)eMiH\f`B`X)\u0001)"))
               .append(sprbj.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public int spr_u2543_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprstk)(this)).spr_u2020_;
      if (!(recoveredValue0 != null)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxpe.spr_u2156__u201C_((java.lang.String)(("BZN_+{eybpn>eq\u007f>bpbjb\u007fgwx{o"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = (arg1 + 8);
      int recoveredValue6 = arg0.length;
      if (!(recoveredValue5 <= recoveredValue6)) {
         com.spire.presentation.packages.sprddl recoveredValue10 = new com.spire.presentation.packages.sprddl((java.lang.String)((com.spire.presentation.packages.sprjhb.spr_u2156__u201C_((java.lang.String)(("Eg\\|X)N|JoI{\f}Cf\fzDf^}"))))));
         throw recoveredValue10;
      }
      int recoveredValue11 = (arg3 + 8);
      int recoveredValue12 = arg2.length;
      if (!(recoveredValue11 <= recoveredValue12)) {
         com.spire.presentation.packages.sprwjl recoveredValue16 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprxpe.spr_u2156__u201C_((java.lang.String)(("dk\u007fn~j+|~xm{y>\u007fqd>xvdl\u007f"))))));
         throw recoveredValue16;
      }
      int[] recoveredValue17 = ((com.spire.presentation.packages.sprstk)(this)).spr_u2020_;
      this.spr_u2505__u21A1_((int[])(recoveredValue17), (byte[])(arg0), (int)(arg1), (byte[])(arg2), (int)(arg3));
      return (int)(8);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprjhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("eMiH");
   }

   public int spr_u203B__u21A1_/* $VF was: spr※↡ */(int i) {
      return 0 - i & 65535;
   }

   private int[] spr_u2540__u06E9_(boolean arg0, byte[] arg1) {
      if ((arg0 ? 1 : 0) == 0) {
         int[] recoveredValue0 = this.spr_u2507__uFE34_((byte[])(arg1));
         int[] recoveredValue1 = this.spr_u2511__u06E9_((int[])(recoveredValue0));
         return (int[])(recoveredValue1);
      } else {
         int[] recoveredValue2 = this.spr_u2507__uFE34_((byte[])(arg1));
         return (int[])(recoveredValue2);
      }
   }

   private int[] spr_u2507__uFE34_(byte[] arg0) {
      int[] recoveredValue0 = new int[52];
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg0.length;
      if (recoveredValue2 >= 16) {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            if (recoveredValue5 >= 8) {
               int recoveredValue7 = 8;
               int recoveredValue8 = (int)(recoveredValue7);
               int recoveredValue9 = (int)(8);
               looprecoveredValue10: while (true) {
                  if (recoveredValue9 >= 52) {
                     return (int[])(recoveredValue1);
                  } else {
                     int recoveredValue11 = (recoveredValue8 & 7);
                     if (recoveredValue11 >= 6) {
                        int recoveredValue12 = (recoveredValue8 & 7);
                        if (recoveredValue12 != 6) {
                           int recoveredValue13 = (recoveredValue8 - 15);
                           int recoveredValue14 = recoveredValue1[recoveredValue13];
                           int recoveredValue15 = (recoveredValue14 & 127);
                           int recoveredValue16 = (recoveredValue15 << 9);
                           int recoveredValue17 = (recoveredValue8 - 14);
                           int recoveredValue18 = recoveredValue1[recoveredValue17];
                           int recoveredValue19 = (recoveredValue18 >> 7);
                           int recoveredValue20 = (recoveredValue16 | recoveredValue19);
                           int recoveredValue21 = (recoveredValue20 & 65535);
                           recoveredValue1[recoveredValue8] = recoveredValue21;
                           int recoveredValue22 = recoveredValue8 + (1);
                           int recoveredValue23 = (int)(recoveredValue22);
                           int recoveredValue24 = (int)(recoveredValue22);
                           recoveredValue8 = recoveredValue23;
                           recoveredValue9 = recoveredValue24;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue25 = (recoveredValue8 - 7);
                           int recoveredValue26 = recoveredValue1[recoveredValue25];
                           int recoveredValue27 = (recoveredValue26 & 127);
                           int recoveredValue28 = (recoveredValue27 << 9);
                           int recoveredValue29 = (recoveredValue8 - 14);
                           int recoveredValue30 = recoveredValue1[recoveredValue29];
                           int recoveredValue31 = (recoveredValue30 >> 7);
                           int recoveredValue32 = (recoveredValue28 | recoveredValue31);
                           int recoveredValue33 = (recoveredValue32 & 65535);
                           recoveredValue1[recoveredValue8] = recoveredValue33;
                           int recoveredValue34 = recoveredValue8 + (1);
                           int recoveredValue35 = (int)(recoveredValue34);
                           int recoveredValue36 = (int)(recoveredValue34);
                           recoveredValue8 = recoveredValue35;
                           recoveredValue9 = recoveredValue36;
                           continue looprecoveredValue10;
                        }
                     } else {
                        int recoveredValue37 = (recoveredValue8 - 7);
                        int recoveredValue38 = recoveredValue1[recoveredValue37];
                        int recoveredValue39 = (recoveredValue38 & 127);
                        int recoveredValue40 = (recoveredValue39 << 9);
                        int recoveredValue41 = (recoveredValue8 - 6);
                        int recoveredValue42 = recoveredValue1[recoveredValue41];
                        int recoveredValue43 = (recoveredValue42 >> 7);
                        int recoveredValue44 = (recoveredValue40 | recoveredValue43);
                        int recoveredValue45 = (recoveredValue44 & 65535);
                        recoveredValue1[recoveredValue8] = recoveredValue45;
                        int recoveredValue46 = recoveredValue8 + (1);
                        int recoveredValue47 = (int)(recoveredValue46);
                        int recoveredValue48 = (int)(recoveredValue46);
                        recoveredValue8 = recoveredValue47;
                        recoveredValue9 = recoveredValue48;
                        continue looprecoveredValue10;
                     }
                  }
               }
            } else {
               int recoveredValue49 = (recoveredValue4 * 2);
               int recoveredValue50 = this.spr_u2153__uFE3B_((byte[])(arg0), (int)(recoveredValue49));
               int recoveredValue51 = recoveredValue4 + (1);
               recoveredValue1[recoveredValue4] = recoveredValue50;
               int recoveredValue52 = (int)(recoveredValue51);
               int recoveredValue53 = (int)(recoveredValue51);
               recoveredValue4 = recoveredValue52;
               recoveredValue5 = recoveredValue53;
               continue looprecoveredValue6;
            }
         }
      } else {
         byte[] recoveredValue54 = new byte[16];
         byte[] recoveredValue55 = recoveredValue54;
         int recoveredValue56 = recoveredValue55.length;
         int recoveredValue57 = arg0.length;
         int recoveredValue58 = (recoveredValue56 - recoveredValue57);
         int recoveredValue59 = arg0.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue55), (int)(recoveredValue58), (int)(recoveredValue59));
         byte[] recoveredValue60 = recoveredValue55;
         int recoveredValue61 = 0;
         int recoveredValue62 = (int)(recoveredValue61);
         int recoveredValue63 = (int)(0);
         looprecoveredValue64: while (true) {
            if (recoveredValue63 >= 8) {
               int recoveredValue65 = 8;
               int recoveredValue66 = (int)(recoveredValue65);
               int recoveredValue67 = (int)(8);
               looprecoveredValue68: while (true) {
                  if (recoveredValue67 >= 52) {
                     return (int[])(recoveredValue1);
                  } else {
                     int recoveredValue69 = (recoveredValue66 & 7);
                     if (recoveredValue69 >= 6) {
                        int recoveredValue70 = (recoveredValue66 & 7);
                        if (recoveredValue70 != 6) {
                           int recoveredValue71 = (recoveredValue66 - 15);
                           int recoveredValue72 = recoveredValue1[recoveredValue71];
                           int recoveredValue73 = (recoveredValue72 & 127);
                           int recoveredValue74 = (recoveredValue73 << 9);
                           int recoveredValue75 = (recoveredValue66 - 14);
                           int recoveredValue76 = recoveredValue1[recoveredValue75];
                           int recoveredValue77 = (recoveredValue76 >> 7);
                           int recoveredValue78 = (recoveredValue74 | recoveredValue77);
                           int recoveredValue79 = (recoveredValue78 & 65535);
                           recoveredValue1[recoveredValue66] = recoveredValue79;
                           int recoveredValue80 = recoveredValue66 + (1);
                           int recoveredValue81 = (int)(recoveredValue80);
                           int recoveredValue82 = (int)(recoveredValue80);
                           recoveredValue66 = recoveredValue81;
                           recoveredValue67 = recoveredValue82;
                           continue looprecoveredValue68;
                        } else {
                           int recoveredValue83 = (recoveredValue66 - 7);
                           int recoveredValue84 = recoveredValue1[recoveredValue83];
                           int recoveredValue85 = (recoveredValue84 & 127);
                           int recoveredValue86 = (recoveredValue85 << 9);
                           int recoveredValue87 = (recoveredValue66 - 14);
                           int recoveredValue88 = recoveredValue1[recoveredValue87];
                           int recoveredValue89 = (recoveredValue88 >> 7);
                           int recoveredValue90 = (recoveredValue86 | recoveredValue89);
                           int recoveredValue91 = (recoveredValue90 & 65535);
                           recoveredValue1[recoveredValue66] = recoveredValue91;
                           int recoveredValue92 = recoveredValue66 + (1);
                           int recoveredValue93 = (int)(recoveredValue92);
                           int recoveredValue94 = (int)(recoveredValue92);
                           recoveredValue66 = recoveredValue93;
                           recoveredValue67 = recoveredValue94;
                           continue looprecoveredValue68;
                        }
                     } else {
                        int recoveredValue95 = (recoveredValue66 - 7);
                        int recoveredValue96 = recoveredValue1[recoveredValue95];
                        int recoveredValue97 = (recoveredValue96 & 127);
                        int recoveredValue98 = (recoveredValue97 << 9);
                        int recoveredValue99 = (recoveredValue66 - 6);
                        int recoveredValue100 = recoveredValue1[recoveredValue99];
                        int recoveredValue101 = (recoveredValue100 >> 7);
                        int recoveredValue102 = (recoveredValue98 | recoveredValue101);
                        int recoveredValue103 = (recoveredValue102 & 65535);
                        recoveredValue1[recoveredValue66] = recoveredValue103;
                        int recoveredValue104 = recoveredValue66 + (1);
                        int recoveredValue105 = (int)(recoveredValue104);
                        int recoveredValue106 = (int)(recoveredValue104);
                        recoveredValue66 = recoveredValue105;
                        recoveredValue67 = recoveredValue106;
                        continue looprecoveredValue68;
                     }
                  }
               }
            } else {
               int recoveredValue107 = (recoveredValue62 * 2);
               int recoveredValue108 = this.spr_u2153__uFE3B_((byte[])(recoveredValue60), (int)(recoveredValue107));
               int recoveredValue109 = recoveredValue62 + (1);
               recoveredValue1[recoveredValue62] = recoveredValue108;
               int recoveredValue110 = (int)(recoveredValue109);
               int recoveredValue111 = (int)(recoveredValue109);
               recoveredValue62 = recoveredValue110;
               recoveredValue63 = recoveredValue111;
               continue looprecoveredValue64;
            }
         }
      }
   }

   private void spr_u2505__u21A1_(int[] arg0, byte[] arg1, int arg2, byte[] arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = this.spr_u2153__uFE3B_((byte[])(arg1), (int)(arg2));
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg2 + 2);
      int recoveredValue4 = this.spr_u2153__uFE3B_((byte[])(arg1), (int)(recoveredValue3));
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg2 + 4);
      int recoveredValue7 = this.spr_u2153__uFE3B_((byte[])(arg1), (int)(recoveredValue6));
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (arg2 + 6);
      int recoveredValue10 = this.spr_u2153__uFE3B_((byte[])(arg1), (int)(recoveredValue9));
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue2);
      int recoveredValue14 = (int)(recoveredValue5);
      int recoveredValue15 = (int)(recoveredValue8);
      int recoveredValue16 = (int)(recoveredValue11);
      int recoveredValue17 = (int)(recoveredValue0);
      int recoveredValue18 = (int)(recoveredValue12);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         if (recoveredValue19 >= 8) {
            int recoveredValue21 = arg0[recoveredValue17];
            int recoveredValue22 = this.spr_u2508__u21A1_((int)(recoveredValue13), (int)(recoveredValue21));
            int recoveredValue23 = recoveredValue17 + (1);
            this.spr_uFE34__uFE3C_((int)(recoveredValue22), (byte[])(arg3), (int)(arg4));
            int recoveredValue24 = arg0[recoveredValue23];
            int recoveredValue25 = (recoveredValue15 + recoveredValue24);
            int recoveredValue26 = recoveredValue23 + (1);
            int recoveredValue27 = (arg4 + 2);
            this.spr_uFE34__uFE3C_((int)(recoveredValue25), (byte[])(arg3), (int)(recoveredValue27));
            int recoveredValue28 = arg0[recoveredValue26];
            int recoveredValue29 = (recoveredValue14 + recoveredValue28);
            int recoveredValue30 = recoveredValue26 + (1);
            int recoveredValue31 = (arg4 + 4);
            this.spr_uFE34__uFE3C_((int)(recoveredValue29), (byte[])(arg3), (int)(recoveredValue31));
            int recoveredValue32 = arg0[recoveredValue30];
            int recoveredValue33 = this.spr_u2508__u21A1_((int)(recoveredValue16), (int)(recoveredValue32));
            int recoveredValue34 = (arg4 + 6);
            this.spr_uFE34__uFE3C_((int)(recoveredValue33), (byte[])(arg3), (int)(recoveredValue34));
            return;
         } else {
            int recoveredValue35 = arg0[recoveredValue17];
            int recoveredValue36 = this.spr_u2508__u21A1_((int)(recoveredValue13), (int)(recoveredValue35));
            int recoveredValue37 = recoveredValue36;
            int recoveredValue38 = recoveredValue17 + (1);
            int recoveredValue39 = arg0[recoveredValue38];
            int recoveredValue40 = (recoveredValue14 + recoveredValue39);
            int recoveredValue41 = recoveredValue38 + (1);
            int recoveredValue42 = recoveredValue40;
            int recoveredValue43 = (recoveredValue40 & 65535);
            int recoveredValue44 = recoveredValue43;
            int recoveredValue45 = arg0[recoveredValue41];
            int recoveredValue46 = (recoveredValue15 + recoveredValue45);
            int recoveredValue47 = recoveredValue41 + (1);
            int recoveredValue48 = recoveredValue46;
            int recoveredValue49 = (recoveredValue46 & 65535);
            int recoveredValue50 = recoveredValue49;
            int recoveredValue51 = arg0[recoveredValue47];
            int recoveredValue52 = this.spr_u2508__u21A1_((int)(recoveredValue16), (int)(recoveredValue51));
            int recoveredValue53 = recoveredValue52;
            int recoveredValue54 = recoveredValue47 + (1);
            int recoveredValue55 = recoveredValue44;
            int recoveredValue56 = recoveredValue50;
            int recoveredValue57 = (recoveredValue50 ^ recoveredValue37);
            int recoveredValue58 = recoveredValue57;
            int recoveredValue59 = (recoveredValue44 ^ recoveredValue53);
            int recoveredValue60 = recoveredValue59;
            int recoveredValue61 = arg0[recoveredValue54];
            int recoveredValue62 = this.spr_u2508__u21A1_((int)(recoveredValue58), (int)(recoveredValue61));
            int recoveredValue63 = recoveredValue62;
            int recoveredValue64 = recoveredValue54 + (1);
            int recoveredValue65 = (recoveredValue60 + recoveredValue63);
            int recoveredValue66 = recoveredValue65;
            int recoveredValue67 = (recoveredValue65 & 65535);
            int recoveredValue68 = recoveredValue67;
            int recoveredValue69 = arg0[recoveredValue64];
            int recoveredValue70 = this.spr_u2508__u21A1_((int)(recoveredValue67), (int)(recoveredValue69));
            int recoveredValue71 = recoveredValue70;
            int recoveredValue72 = recoveredValue64 + (1);
            int recoveredValue73 = (recoveredValue63 + recoveredValue71);
            int recoveredValue74 = recoveredValue73;
            int recoveredValue75 = (recoveredValue73 & 65535);
            int recoveredValue76 = recoveredValue75;
            int recoveredValue77 = (recoveredValue37 ^ recoveredValue71);
            int recoveredValue78 = recoveredValue77;
            int recoveredValue79 = (recoveredValue53 ^ recoveredValue76);
            int recoveredValue80 = recoveredValue79;
            int recoveredValue81 = (recoveredValue71 ^ recoveredValue56);
            int recoveredValue82 = recoveredValue81;
            int recoveredValue83 = recoveredValue18 + (1);
            int recoveredValue84 = (recoveredValue76 ^ recoveredValue55);
            int recoveredValue85 = recoveredValue84;
            int recoveredValue86 = (int)(recoveredValue78);
            int recoveredValue87 = (int)(recoveredValue82);
            int recoveredValue88 = (int)(recoveredValue85);
            int recoveredValue89 = (int)(recoveredValue80);
            int recoveredValue90 = (int)(recoveredValue72);
            int recoveredValue91 = (int)(recoveredValue83);
            int recoveredValue92 = (int)(recoveredValue83);
            recoveredValue13 = recoveredValue86;
            recoveredValue14 = recoveredValue87;
            recoveredValue15 = recoveredValue88;
            recoveredValue16 = recoveredValue89;
            recoveredValue17 = recoveredValue90;
            recoveredValue18 = recoveredValue91;
            recoveredValue19 = recoveredValue92;
            continue looprecoveredValue20;
         }
      }
   }

   private int[] spr_u2511__u06E9_(int[] arg0) {
      int recoveredValue0 = 52;
      int[] recoveredValue1 = new int[52];
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = arg0[recoveredValue3];
      int recoveredValue5 = this.spr_u3181__u06E9_((int)(recoveredValue4));
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = recoveredValue3 + (1);
      int recoveredValue8 = arg0[recoveredValue7];
      int recoveredValue9 = ((com.spire.presentation.packages.sprstk)(this)).spr_u203B__u21A1_((int)(recoveredValue8));
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = recoveredValue7 + (1);
      int recoveredValue12 = arg0[recoveredValue11];
      int recoveredValue13 = ((com.spire.presentation.packages.sprstk)(this)).spr_u203B__u21A1_((int)(recoveredValue12));
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = recoveredValue11 + (1);
      int recoveredValue16 = arg0[recoveredValue15];
      int recoveredValue17 = this.spr_u3181__u06E9_((int)(recoveredValue16));
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = recoveredValue15 + (1);
      int recoveredValue20 = recoveredValue0 + (-1);
      int recoveredValue21 = recoveredValue20 + (-1);
      recoveredValue2[recoveredValue20] = recoveredValue18;
      int recoveredValue22 = recoveredValue21 + (-1);
      recoveredValue2[recoveredValue21] = recoveredValue14;
      int recoveredValue23 = recoveredValue22 + (-1);
      recoveredValue2[recoveredValue22] = recoveredValue10;
      recoveredValue2[recoveredValue23] = recoveredValue6;
      int recoveredValue24 = 1;
      int recoveredValue25 = (int)(recoveredValue6);
      int recoveredValue26 = (int)(recoveredValue10);
      int recoveredValue27 = (int)(recoveredValue14);
      int recoveredValue28 = (int)(recoveredValue18);
      int recoveredValue29 = (int)(recoveredValue23);
      int recoveredValue30 = (int)(recoveredValue19);
      int recoveredValue31 = (int)(recoveredValue24);
      int recoveredValue32 = (int)(1);
      looprecoveredValue33: while (true) {
         if (recoveredValue32 >= 8) {
            int recoveredValue34 = arg0[recoveredValue30];
            int recoveredValue35 = recoveredValue34;
            int recoveredValue36 = recoveredValue30 + (1);
            int recoveredValue37 = arg0[recoveredValue36];
            int recoveredValue38 = recoveredValue37;
            int recoveredValue39 = recoveredValue36 + (1);
            int recoveredValue40 = recoveredValue29 + (-1);
            int recoveredValue41 = recoveredValue40 + (-1);
            recoveredValue2[recoveredValue40] = recoveredValue38;
            recoveredValue2[recoveredValue41] = recoveredValue35;
            int recoveredValue42 = arg0[recoveredValue39];
            int recoveredValue43 = this.spr_u3181__u06E9_((int)(recoveredValue42));
            int recoveredValue44 = recoveredValue43;
            int recoveredValue45 = recoveredValue39 + (1);
            int recoveredValue46 = arg0[recoveredValue45];
            int recoveredValue47 = ((com.spire.presentation.packages.sprstk)(this)).spr_u203B__u21A1_((int)(recoveredValue46));
            int recoveredValue48 = recoveredValue47;
            int recoveredValue49 = recoveredValue45 + (1);
            int recoveredValue50 = arg0[recoveredValue49];
            int recoveredValue51 = ((com.spire.presentation.packages.sprstk)(this)).spr_u203B__u21A1_((int)(recoveredValue50));
            int recoveredValue52 = recoveredValue51;
            int recoveredValue53 = recoveredValue49 + (1);
            int recoveredValue54 = recoveredValue41 + (-1);
            int recoveredValue55 = arg0[recoveredValue53];
            int recoveredValue56 = this.spr_u3181__u06E9_((int)(recoveredValue55));
            int recoveredValue57 = recoveredValue56;
            int recoveredValue58 = recoveredValue54 + (-1);
            recoveredValue2[recoveredValue54] = recoveredValue57;
            int recoveredValue59 = recoveredValue58 + (-1);
            recoveredValue2[recoveredValue58] = recoveredValue52;
            int recoveredValue60 = recoveredValue59 + (-1);
            recoveredValue2[recoveredValue59] = recoveredValue48;
            recoveredValue2[recoveredValue60] = recoveredValue44;
            return (int[])(recoveredValue2);
         } else {
            int recoveredValue61 = arg0[recoveredValue30];
            int recoveredValue62 = recoveredValue61;
            int recoveredValue63 = recoveredValue30 + (1);
            int recoveredValue64 = arg0[recoveredValue63];
            int recoveredValue65 = recoveredValue64;
            int recoveredValue66 = recoveredValue63 + (1);
            int recoveredValue67 = recoveredValue29 + (-1);
            int recoveredValue68 = recoveredValue67 + (-1);
            recoveredValue2[recoveredValue67] = recoveredValue65;
            recoveredValue2[recoveredValue68] = recoveredValue62;
            int recoveredValue69 = arg0[recoveredValue66];
            int recoveredValue70 = this.spr_u3181__u06E9_((int)(recoveredValue69));
            int recoveredValue71 = recoveredValue70;
            int recoveredValue72 = recoveredValue66 + (1);
            int recoveredValue73 = arg0[recoveredValue72];
            int recoveredValue74 = ((com.spire.presentation.packages.sprstk)(this)).spr_u203B__u21A1_((int)(recoveredValue73));
            int recoveredValue75 = recoveredValue74;
            int recoveredValue76 = recoveredValue72 + (1);
            int recoveredValue77 = arg0[recoveredValue76];
            int recoveredValue78 = ((com.spire.presentation.packages.sprstk)(this)).spr_u203B__u21A1_((int)(recoveredValue77));
            int recoveredValue79 = recoveredValue78;
            int recoveredValue80 = recoveredValue76 + (1);
            int recoveredValue81 = arg0[recoveredValue80];
            int recoveredValue82 = recoveredValue68 + (-1);
            int recoveredValue83 = this.spr_u3181__u06E9_((int)(recoveredValue81));
            int recoveredValue84 = recoveredValue83;
            int recoveredValue85 = recoveredValue80 + (1);
            int recoveredValue86 = recoveredValue82 + (-1);
            recoveredValue2[recoveredValue82] = recoveredValue84;
            int recoveredValue87 = recoveredValue86 + (-1);
            recoveredValue2[recoveredValue86] = recoveredValue75;
            int recoveredValue88 = recoveredValue87 + (-1);
            recoveredValue2[recoveredValue87] = recoveredValue79;
            int recoveredValue89 = recoveredValue31 + (1);
            recoveredValue2[recoveredValue88] = recoveredValue71;
            int recoveredValue90 = (int)(recoveredValue71);
            int recoveredValue91 = (int)(recoveredValue75);
            int recoveredValue92 = (int)(recoveredValue79);
            int recoveredValue93 = (int)(recoveredValue84);
            int recoveredValue94 = (int)(recoveredValue88);
            int recoveredValue95 = (int)(recoveredValue85);
            int recoveredValue96 = (int)(recoveredValue89);
            int recoveredValue97 = (int)(recoveredValue89);
            recoveredValue25 = recoveredValue90;
            recoveredValue26 = recoveredValue91;
            recoveredValue27 = recoveredValue92;
            recoveredValue28 = recoveredValue93;
            recoveredValue29 = recoveredValue94;
            recoveredValue30 = recoveredValue95;
            recoveredValue31 = recoveredValue96;
            recoveredValue32 = recoveredValue97;
            continue looprecoveredValue33;
         }
      }
   }

   private int spr_u2153__uFE3B_(byte[] arg0, int arg1) {
      byte recoveredValue0 = arg0[arg1];
      int recoveredValue1 = (recoveredValue0 << 8);
      int recoveredValue2 = (recoveredValue1 & 65280);
      int recoveredValue3 = (arg1 + 1);
      byte recoveredValue4 = arg0[recoveredValue3];
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = (recoveredValue2 + recoveredValue5);
      return (int)(recoveredValue6);
   }

   private int spr_u2508__u21A1_(int arg0, int arg1) {
      if (arg0 != 0) {
         if (arg1 != 0) {
            int recoveredValue0 = (arg0 * arg1);
            int recoveredValue1 = recoveredValue0;
            int recoveredValue2 = (recoveredValue0 & 65535);
            int recoveredValue3 = recoveredValue2;
            int recoveredValue4 = (recoveredValue1 >>> 16);
            int recoveredValue5 = recoveredValue4;
            int recoveredValue6 = (recoveredValue3 - recoveredValue5);
            if (recoveredValue3 >= recoveredValue5) {
               int recoveredValue7 = (recoveredValue6 + 0);
               int recoveredValue8 = recoveredValue7;
               int recoveredValue9 = (recoveredValue7 & 65535);
               return (int)(recoveredValue9);
            } else {
               int recoveredValue10 = (recoveredValue6 + 1);
               int recoveredValue11 = recoveredValue10;
               int recoveredValue12 = (recoveredValue10 & 65535);
               return (int)(recoveredValue12);
            }
         } else {
            int recoveredValue13 = (65537 - arg0);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (recoveredValue13 & 65535);
            return (int)(recoveredValue15);
         }
      } else {
         int recoveredValue16 = (65537 - arg1);
         int recoveredValue17 = recoveredValue16;
         int recoveredValue18 = (recoveredValue16 & 65535);
         return (int)(recoveredValue18);
      }
   }

   private void spr_uFE34__uFE3C_(int arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg0 >>> 8);
      byte recoveredValue1 = (byte)(recoveredValue0);
      arg1[arg2] = recoveredValue1;
      int recoveredValue2 = (arg2 + 1);
      byte recoveredValue3 = (byte)(arg0);
      arg1[recoveredValue2] = recoveredValue3;
      return;
   }

   private int spr_u3181__u06E9_(int arg0) {
      if (arg0 >= 2) {
         int recoveredValue0 = 1;
         int recoveredValue1 = (65537 / arg0);
         int recoveredValue2 = recoveredValue1;
         int recoveredValue3 = (65537 % arg0);
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = (int)(arg0);
         int recoveredValue6 = (int)(recoveredValue0);
         int recoveredValue7 = (int)(recoveredValue2);
         int recoveredValue8 = (int)(recoveredValue4);
         int recoveredValue9 = (int)(recoveredValue3);
         looprecoveredValue10: while (true) {
            if (recoveredValue9 == 1) {
               int recoveredValue11 = (1 - recoveredValue7);
               int recoveredValue12 = (recoveredValue11 & 65535);
               return (int)(recoveredValue12);
            } else {
               int recoveredValue13 = (recoveredValue5 / recoveredValue8);
               int recoveredValue14 = recoveredValue13;
               int recoveredValue15 = (recoveredValue5 % recoveredValue8);
               int recoveredValue16 = recoveredValue15;
               int recoveredValue17 = (recoveredValue7 * recoveredValue14);
               int recoveredValue18 = (recoveredValue6 + recoveredValue17);
               int recoveredValue19 = (recoveredValue18 & 65535);
               int recoveredValue20 = recoveredValue19;
               if (recoveredValue16 != 1) {
                  int recoveredValue21 = (recoveredValue8 / recoveredValue16);
                  int recoveredValue22 = recoveredValue21;
                  int recoveredValue23 = (recoveredValue8 % recoveredValue16);
                  int recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = (recoveredValue20 * recoveredValue22);
                  int recoveredValue26 = (recoveredValue7 + recoveredValue25);
                  int recoveredValue27 = (recoveredValue26 & 65535);
                  int recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = (int)(recoveredValue16);
                  int recoveredValue30 = (int)(recoveredValue20);
                  int recoveredValue31 = (int)(recoveredValue28);
                  int recoveredValue32 = (int)(recoveredValue24);
                  int recoveredValue33 = (int)(recoveredValue24);
                  recoveredValue5 = recoveredValue29;
                  recoveredValue6 = recoveredValue30;
                  recoveredValue7 = recoveredValue31;
                  recoveredValue8 = recoveredValue32;
                  recoveredValue9 = recoveredValue33;
                  continue looprecoveredValue10;
               } else {
                  return (int)(recoveredValue20);
               }
            }
         }
      } else {
         return (int)(arg0);
      }
   }
}
