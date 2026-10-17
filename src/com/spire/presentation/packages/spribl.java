package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprnnaa;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprvv;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.sprywa;
public class spribl implements sprvv {
   private boolean spr_u2019_;
   private int spr_u00B6_ = 2;
   private byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private int[] spr_u2020_;
   private static final int spr_u2026_ = 5;
   private int spr_u203C_;
   private int[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (!this.spr_u2019_) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bAD[\u000bFEF_FJCB\\NK")).toString()
         );
      }

      if (i + j > abyte.length) {
         throw new sprddl(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2y+b/79b=q>e{c4x{d3x)c"));
      }

      if (k + j > abyte1.length) {
         throw new sprwjl(sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@^[[Z_\u000fIZMIN]\u000b[D@\u000b\\C@Y["));
      }

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         int j1 = k + l;
         byte b0 = (byte)(abyte[i + l] ^ this.spr_u257E__u06E9_/* $VF was: spr╾۩ */());
         l++;
         abyte1[j1] = b0;
      }

      return j;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      if (!(sprbj instanceof sprkpk)) {
         throw new IllegalArgumentException(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("P)v2y{aj72y2c{g:e:z>c>e(76b(c{~5t7b?r{v57\u0012A"));
      }

      sprkpk sprkpk;
      byte[] abyte;
      if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()) == null || abyte.length != 8) {
         throw new IllegalArgumentException(
            sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hYNBA\u000bY\u001a\u000fYJZZB]N\\\u000bJSNH[GV\u000b\u0017\u000bMR[N\\\u000b@M\u000fby")
         );
      }

      if (!(sprkpk.spr_u25D1_/* $VF was: spr◑ */() instanceof sprtpk)) {
         throw new IllegalArgumentException(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("P)v2y{aj72y2c{g:e:z>c>e(76b(c{~5t7b?r{v{|>n"));
      }

      byte[] abyte1;
      if ((abyte1 = ((sprtpk)sprkpk.spr_u25D1_/* $VF was: spr◑ */()).spr_u2447_/* $VF was: spr⑇ */()).length != 10) {
         throw new IllegalArgumentException(
            sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hYNBA\u000bY\u001a\u000f@JR\u000fFZX[\u000bMN\u000f\u0013\u001f\u000bMB[X\u000fG@EH")
         );
      }

      byte[] abyte3 = new byte[abyte1.length];
      boolean flag2 = true;
      this.spr_u2018_ = abyte3;
      abyte3 = new byte[abyte1.length];
      flag2 = true;
      this.spr_u201C_ = abyte3;
      int[] aint1 = new int[5];
      boolean flag3 = true;
      this.spr_u201D_ = aint1;
      int[] aint = new int[5];
      boolean flag1 = true;
      this.spr_u2020_ = aint;
      byte[] abyte2 = new byte[2];
      boolean flag = true;
      this.spr_u2031_ = abyte2;
      System.arraycopy(abyte, 0, this.spr_u2018_, 0, abyte.length);
      System.arraycopy(abyte1, 0, this.spr_u201C_, 0, abyte1.length);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 80, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ce:~57-&");
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      if (!this.spr_u2019_) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bAD[\u000bFEF_FJCB\\NK")).toString()
         );
      } else {
         return (byte)(i ^ this.spr_u257E__u06E9_/* $VF was: spr╾۩ */());
      }
   }

   @Override
   public void spr_u2504_() {
      this.spr_u00B6_ = 2;
      byte[] recoveredValue0 = this.spr_u201C_;
      byte[] recoveredValue1 = this.spr_u2018_;
      this.spr_u06E9__uFE3C_((byte[])(recoveredValue0), (byte[])(recoveredValue1));
      this.spr_u3028__u06E9_();
      return;
   }

   public spribl() {
      this.spr_u2019_ = false;
   }

   private /* synthetic */ byte spr_u257E__u06E9_() {
        if (this.spr_u00B6_ > 1) {
            this.spr_u222D__u06E9_();
            this.spr_u00B6_ = 0;
        }
        return this.spr_u2031_[this.spr_u00B6_++];
    }

   private void spr_u222D__u06E9_() {
      int recoveredValue0 = this.spr_uFE3C__u21A1_();
      this.spr_u203C_ = recoveredValue0;
      byte[] recoveredValue2 = this.spr_u2031_;
      int recoveredValue3 = this.spr_u203C_;
      byte recoveredValue4 = (byte)(recoveredValue3);
      recoveredValue2[0] = recoveredValue4;
      byte[] recoveredValue6 = this.spr_u2031_;
      int recoveredValue7 = this.spr_u203C_;
      int recoveredValue8 = (recoveredValue7 >> 8);
      byte recoveredValue9 = (byte)(recoveredValue8);
      recoveredValue6[1] = recoveredValue9;
      int[] recoveredValue11 = this.spr_u2020_;
      int recoveredValue12 = this.spr_u232B__u21A1_();
      int[] recoveredValue13 = this.spr_u201D_;
      int recoveredValue14 = recoveredValue13[0];
      int recoveredValue15 = (recoveredValue12 ^ recoveredValue14);
      int[] recoveredValue16 = this.spr_u25A2__u06E9_((int[])(recoveredValue11), (int)(recoveredValue15));
      this.spr_u2020_ = recoveredValue16;
      int[] recoveredValue18 = this.spr_u201D_;
      int recoveredValue19 = this.spr_u322D__u20DF__u06E9_();
      int[] recoveredValue20 = this.spr_u25A2__u06E9_((int[])(recoveredValue18), (int)(recoveredValue19));
      this.spr_u201D_ = recoveredValue20;
      return;
   }

   private int[] spr_u25A2__u06E9_(int[] arg0, int arg1) {
      int recoveredValue0 = arg0[1];
      arg0[0] = recoveredValue0;
      int recoveredValue1 = arg0[2];
      arg0[1] = recoveredValue1;
      int recoveredValue2 = arg0[3];
      arg0[2] = recoveredValue2;
      int recoveredValue3 = arg0[4];
      arg0[3] = recoveredValue3;
      arg0[4] = arg1;
      return (int[])(arg0);
   }

   private int spr_u232B__u21A1_() {
      int[] recoveredValue0 = this.spr_u2020_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = this.spr_u2020_;
      int recoveredValue4 = recoveredValue3[0];
      int recoveredValue5 = (recoveredValue4 >>> 9);
      int[] recoveredValue6 = this.spr_u2020_;
      int recoveredValue7 = recoveredValue6[1];
      int recoveredValue8 = (recoveredValue7 << 7);
      int recoveredValue9 = (recoveredValue5 | recoveredValue8);
      int recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = this.spr_u2020_;
      int recoveredValue12 = recoveredValue11[0];
      int recoveredValue13 = (recoveredValue12 >>> 14);
      int[] recoveredValue14 = this.spr_u2020_;
      int recoveredValue15 = recoveredValue14[1];
      int recoveredValue16 = (recoveredValue15 << 2);
      int recoveredValue17 = (recoveredValue13 | recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int[] recoveredValue19 = this.spr_u2020_;
      int recoveredValue20 = recoveredValue19[0];
      int recoveredValue21 = (recoveredValue20 >>> 15);
      int[] recoveredValue22 = this.spr_u2020_;
      int recoveredValue23 = recoveredValue22[1];
      int recoveredValue24 = (recoveredValue23 << 1);
      int recoveredValue25 = (recoveredValue21 | recoveredValue24);
      int recoveredValue26 = recoveredValue25;
      int[] recoveredValue27 = this.spr_u2020_;
      int recoveredValue28 = recoveredValue27[1];
      int recoveredValue29 = (recoveredValue28 >>> 5);
      int[] recoveredValue30 = this.spr_u2020_;
      int recoveredValue31 = recoveredValue30[2];
      int recoveredValue32 = (recoveredValue31 << 11);
      int recoveredValue33 = (recoveredValue29 | recoveredValue32);
      int recoveredValue34 = recoveredValue33;
      int[] recoveredValue35 = this.spr_u2020_;
      int recoveredValue36 = recoveredValue35[1];
      int recoveredValue37 = (recoveredValue36 >>> 12);
      int[] recoveredValue38 = this.spr_u2020_;
      int recoveredValue39 = recoveredValue38[2];
      int recoveredValue40 = (recoveredValue39 << 4);
      int recoveredValue41 = (recoveredValue37 | recoveredValue40);
      int recoveredValue42 = recoveredValue41;
      int[] recoveredValue43 = this.spr_u2020_;
      int recoveredValue44 = recoveredValue43[2];
      int recoveredValue45 = (recoveredValue44 >>> 1);
      int[] recoveredValue46 = this.spr_u2020_;
      int recoveredValue47 = recoveredValue46[3];
      int recoveredValue48 = (recoveredValue47 << 15);
      int recoveredValue49 = (recoveredValue45 | recoveredValue48);
      int recoveredValue50 = recoveredValue49;
      int[] recoveredValue51 = this.spr_u2020_;
      int recoveredValue52 = recoveredValue51[2];
      int recoveredValue53 = (recoveredValue52 >>> 5);
      int[] recoveredValue54 = this.spr_u2020_;
      int recoveredValue55 = recoveredValue54[3];
      int recoveredValue56 = (recoveredValue55 << 11);
      int recoveredValue57 = (recoveredValue53 | recoveredValue56);
      int recoveredValue58 = recoveredValue57;
      int[] recoveredValue59 = this.spr_u2020_;
      int recoveredValue60 = recoveredValue59[2];
      int recoveredValue61 = (recoveredValue60 >>> 13);
      int[] recoveredValue62 = this.spr_u2020_;
      int recoveredValue63 = recoveredValue62[3];
      int recoveredValue64 = (recoveredValue63 << 3);
      int recoveredValue65 = (recoveredValue61 | recoveredValue64);
      int recoveredValue66 = recoveredValue65;
      int[] recoveredValue67 = this.spr_u2020_;
      int recoveredValue68 = recoveredValue67[3];
      int recoveredValue69 = (recoveredValue68 >>> 4);
      int[] recoveredValue70 = this.spr_u2020_;
      int recoveredValue71 = recoveredValue70[4];
      int recoveredValue72 = (recoveredValue71 << 12);
      int recoveredValue73 = (recoveredValue69 | recoveredValue72);
      int recoveredValue74 = recoveredValue73;
      int[] recoveredValue75 = this.spr_u2020_;
      int recoveredValue76 = recoveredValue75[3];
      int recoveredValue77 = (recoveredValue76 >>> 12);
      int[] recoveredValue78 = this.spr_u2020_;
      int recoveredValue79 = recoveredValue78[4];
      int recoveredValue80 = (recoveredValue79 << 4);
      int recoveredValue81 = (recoveredValue77 | recoveredValue80);
      int recoveredValue82 = recoveredValue81;
      int[] recoveredValue83 = this.spr_u2020_;
      int recoveredValue84 = recoveredValue83[3];
      int recoveredValue85 = (recoveredValue84 >>> 14);
      int[] recoveredValue86 = this.spr_u2020_;
      int recoveredValue87 = recoveredValue86[4];
      int recoveredValue88 = (recoveredValue87 << 2);
      int recoveredValue89 = (recoveredValue85 | recoveredValue88);
      int recoveredValue90 = recoveredValue89;
      int[] recoveredValue91 = this.spr_u2020_;
      int recoveredValue92 = recoveredValue91[3];
      int recoveredValue93 = (recoveredValue92 >>> 15);
      int[] recoveredValue94 = this.spr_u2020_;
      int recoveredValue95 = recoveredValue94[4];
      int recoveredValue96 = (recoveredValue95 << 1);
      int recoveredValue97 = (recoveredValue93 | recoveredValue96);
      int recoveredValue98 = recoveredValue97;
      int recoveredValue99 = (recoveredValue90 ^ recoveredValue82);
      int recoveredValue100 = (recoveredValue99 ^ recoveredValue74);
      int recoveredValue101 = (recoveredValue100 ^ recoveredValue66);
      int recoveredValue102 = (recoveredValue101 ^ recoveredValue58);
      int recoveredValue103 = (recoveredValue102 ^ recoveredValue50);
      int recoveredValue104 = (recoveredValue103 ^ recoveredValue42);
      int recoveredValue105 = (recoveredValue104 ^ recoveredValue34);
      int recoveredValue106 = (recoveredValue105 ^ recoveredValue18);
      int recoveredValue107 = (recoveredValue106 ^ recoveredValue10);
      int recoveredValue108 = (recoveredValue107 ^ recoveredValue2);
      int recoveredValue109 = (recoveredValue98 & recoveredValue82);
      int recoveredValue110 = (recoveredValue108 ^ recoveredValue109);
      int recoveredValue111 = (recoveredValue58 & recoveredValue50);
      int recoveredValue112 = (recoveredValue110 ^ recoveredValue111);
      int recoveredValue113 = (recoveredValue26 & recoveredValue10);
      int recoveredValue114 = (recoveredValue112 ^ recoveredValue113);
      int recoveredValue115 = (recoveredValue82 & recoveredValue74);
      int recoveredValue116 = (recoveredValue115 & recoveredValue66);
      int recoveredValue117 = (recoveredValue114 ^ recoveredValue116);
      int recoveredValue118 = (recoveredValue50 & recoveredValue42);
      int recoveredValue119 = (recoveredValue118 & recoveredValue34);
      int recoveredValue120 = (recoveredValue117 ^ recoveredValue119);
      int recoveredValue121 = (recoveredValue98 & recoveredValue66);
      int recoveredValue122 = (recoveredValue121 & recoveredValue42);
      int recoveredValue123 = (recoveredValue122 & recoveredValue10);
      int recoveredValue124 = (recoveredValue120 ^ recoveredValue123);
      int recoveredValue125 = (recoveredValue82 & recoveredValue74);
      int recoveredValue126 = (recoveredValue125 & recoveredValue58);
      int recoveredValue127 = (recoveredValue126 & recoveredValue50);
      int recoveredValue128 = (recoveredValue124 ^ recoveredValue127);
      int recoveredValue129 = (recoveredValue98 & recoveredValue82);
      int recoveredValue130 = (recoveredValue129 & recoveredValue34);
      int recoveredValue131 = (recoveredValue130 & recoveredValue26);
      int recoveredValue132 = (recoveredValue128 ^ recoveredValue131);
      int recoveredValue133 = (recoveredValue98 & recoveredValue82);
      int recoveredValue134 = (recoveredValue133 & recoveredValue74);
      int recoveredValue135 = (recoveredValue134 & recoveredValue66);
      int recoveredValue136 = (recoveredValue135 & recoveredValue58);
      int recoveredValue137 = (recoveredValue132 ^ recoveredValue136);
      int recoveredValue138 = (recoveredValue50 & recoveredValue42);
      int recoveredValue139 = (recoveredValue138 & recoveredValue34);
      int recoveredValue140 = (recoveredValue139 & recoveredValue26);
      int recoveredValue141 = (recoveredValue140 & recoveredValue10);
      int recoveredValue142 = (recoveredValue137 ^ recoveredValue141);
      int recoveredValue143 = (recoveredValue74 & recoveredValue66);
      int recoveredValue144 = (recoveredValue143 & recoveredValue58);
      int recoveredValue145 = (recoveredValue144 & recoveredValue50);
      int recoveredValue146 = (recoveredValue145 & recoveredValue42);
      int recoveredValue147 = (recoveredValue146 & recoveredValue34);
      int recoveredValue148 = (recoveredValue142 ^ recoveredValue147);
      int recoveredValue149 = (recoveredValue148 & 65535);
      return (int)(recoveredValue149);
   }

   private int spr_u322D__u20DF__u06E9_() {
      int[] recoveredValue0 = this.spr_u201D_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = this.spr_u201D_;
      int recoveredValue4 = recoveredValue3[0];
      int recoveredValue5 = (recoveredValue4 >>> 13);
      int[] recoveredValue6 = this.spr_u201D_;
      int recoveredValue7 = recoveredValue6[1];
      int recoveredValue8 = (recoveredValue7 << 3);
      int recoveredValue9 = (recoveredValue5 | recoveredValue8);
      int recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = this.spr_u201D_;
      int recoveredValue12 = recoveredValue11[1];
      int recoveredValue13 = (recoveredValue12 >>> 7);
      int[] recoveredValue14 = this.spr_u201D_;
      int recoveredValue15 = recoveredValue14[2];
      int recoveredValue16 = (recoveredValue15 << 9);
      int recoveredValue17 = (recoveredValue13 | recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int[] recoveredValue19 = this.spr_u201D_;
      int recoveredValue20 = recoveredValue19[2];
      int recoveredValue21 = (recoveredValue20 >>> 6);
      int[] recoveredValue22 = this.spr_u201D_;
      int recoveredValue23 = recoveredValue22[3];
      int recoveredValue24 = (recoveredValue23 << 10);
      int recoveredValue25 = (recoveredValue21 | recoveredValue24);
      int recoveredValue26 = recoveredValue25;
      int[] recoveredValue27 = this.spr_u201D_;
      int recoveredValue28 = recoveredValue27[3];
      int recoveredValue29 = (recoveredValue28 >>> 3);
      int[] recoveredValue30 = this.spr_u201D_;
      int recoveredValue31 = recoveredValue30[4];
      int recoveredValue32 = (recoveredValue31 << 13);
      int recoveredValue33 = (recoveredValue29 | recoveredValue32);
      int recoveredValue34 = recoveredValue33;
      int[] recoveredValue35 = this.spr_u201D_;
      int recoveredValue36 = recoveredValue35[3];
      int recoveredValue37 = (recoveredValue36 >>> 14);
      int[] recoveredValue38 = this.spr_u201D_;
      int recoveredValue39 = recoveredValue38[4];
      int recoveredValue40 = (recoveredValue39 << 2);
      int recoveredValue41 = (recoveredValue37 | recoveredValue40);
      int recoveredValue42 = recoveredValue41;
      int recoveredValue43 = (recoveredValue2 ^ recoveredValue10);
      int recoveredValue44 = (recoveredValue43 ^ recoveredValue18);
      int recoveredValue45 = (recoveredValue44 ^ recoveredValue26);
      int recoveredValue46 = (recoveredValue45 ^ recoveredValue34);
      int recoveredValue47 = (recoveredValue46 ^ recoveredValue42);
      int recoveredValue48 = (recoveredValue47 & 65535);
      return (int)(recoveredValue48);
   }

   private int spr_uFE3C__u21A1_() {
      int[] recoveredValue0 = this.spr_u2020_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = (recoveredValue1 >>> 1);
      int[] recoveredValue3 = this.spr_u2020_;
      int recoveredValue4 = recoveredValue3[1];
      int recoveredValue5 = (recoveredValue4 << 15);
      int recoveredValue6 = (recoveredValue2 | recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = this.spr_u2020_;
      int recoveredValue9 = recoveredValue8[0];
      int recoveredValue10 = (recoveredValue9 >>> 2);
      int[] recoveredValue11 = this.spr_u2020_;
      int recoveredValue12 = recoveredValue11[1];
      int recoveredValue13 = (recoveredValue12 << 14);
      int recoveredValue14 = (recoveredValue10 | recoveredValue13);
      int recoveredValue15 = recoveredValue14;
      int[] recoveredValue16 = this.spr_u2020_;
      int recoveredValue17 = recoveredValue16[0];
      int recoveredValue18 = (recoveredValue17 >>> 4);
      int[] recoveredValue19 = this.spr_u2020_;
      int recoveredValue20 = recoveredValue19[1];
      int recoveredValue21 = (recoveredValue20 << 12);
      int recoveredValue22 = (recoveredValue18 | recoveredValue21);
      int recoveredValue23 = recoveredValue22;
      int[] recoveredValue24 = this.spr_u2020_;
      int recoveredValue25 = recoveredValue24[0];
      int recoveredValue26 = (recoveredValue25 >>> 10);
      int[] recoveredValue27 = this.spr_u2020_;
      int recoveredValue28 = recoveredValue27[1];
      int recoveredValue29 = (recoveredValue28 << 6);
      int recoveredValue30 = (recoveredValue26 | recoveredValue29);
      int recoveredValue31 = recoveredValue30;
      int[] recoveredValue32 = this.spr_u2020_;
      int recoveredValue33 = recoveredValue32[1];
      int recoveredValue34 = (recoveredValue33 >>> 15);
      int[] recoveredValue35 = this.spr_u2020_;
      int recoveredValue36 = recoveredValue35[2];
      int recoveredValue37 = (recoveredValue36 << 1);
      int recoveredValue38 = (recoveredValue34 | recoveredValue37);
      int recoveredValue39 = recoveredValue38;
      int[] recoveredValue40 = this.spr_u2020_;
      int recoveredValue41 = recoveredValue40[2];
      int recoveredValue42 = (recoveredValue41 >>> 11);
      int[] recoveredValue43 = this.spr_u2020_;
      int recoveredValue44 = recoveredValue43[3];
      int recoveredValue45 = (recoveredValue44 << 5);
      int recoveredValue46 = (recoveredValue42 | recoveredValue45);
      int recoveredValue47 = recoveredValue46;
      int[] recoveredValue48 = this.spr_u2020_;
      int recoveredValue49 = recoveredValue48[3];
      int recoveredValue50 = (recoveredValue49 >>> 8);
      int[] recoveredValue51 = this.spr_u2020_;
      int recoveredValue52 = recoveredValue51[4];
      int recoveredValue53 = (recoveredValue52 << 8);
      int recoveredValue54 = (recoveredValue50 | recoveredValue53);
      int recoveredValue55 = recoveredValue54;
      int[] recoveredValue56 = this.spr_u2020_;
      int recoveredValue57 = recoveredValue56[3];
      int recoveredValue58 = (recoveredValue57 >>> 15);
      int[] recoveredValue59 = this.spr_u2020_;
      int recoveredValue60 = recoveredValue59[4];
      int recoveredValue61 = (recoveredValue60 << 1);
      int recoveredValue62 = (recoveredValue58 | recoveredValue61);
      int recoveredValue63 = recoveredValue62;
      int[] recoveredValue64 = this.spr_u201D_;
      int recoveredValue65 = recoveredValue64[0];
      int recoveredValue66 = (recoveredValue65 >>> 3);
      int[] recoveredValue67 = this.spr_u201D_;
      int recoveredValue68 = recoveredValue67[1];
      int recoveredValue69 = (recoveredValue68 << 13);
      int recoveredValue70 = (recoveredValue66 | recoveredValue69);
      int recoveredValue71 = recoveredValue70;
      int[] recoveredValue72 = this.spr_u201D_;
      int recoveredValue73 = recoveredValue72[1];
      int recoveredValue74 = (recoveredValue73 >>> 9);
      int[] recoveredValue75 = this.spr_u201D_;
      int recoveredValue76 = recoveredValue75[2];
      int recoveredValue77 = (recoveredValue76 << 7);
      int recoveredValue78 = (recoveredValue74 | recoveredValue77);
      int recoveredValue79 = recoveredValue78;
      int[] recoveredValue80 = this.spr_u201D_;
      int recoveredValue81 = recoveredValue80[2];
      int recoveredValue82 = (recoveredValue81 >>> 14);
      int[] recoveredValue83 = this.spr_u201D_;
      int recoveredValue84 = recoveredValue83[3];
      int recoveredValue85 = (recoveredValue84 << 2);
      int recoveredValue86 = (recoveredValue82 | recoveredValue85);
      int recoveredValue87 = recoveredValue86;
      int[] recoveredValue88 = this.spr_u201D_;
      int recoveredValue89 = recoveredValue88[4];
      int recoveredValue90 = recoveredValue89;
      int recoveredValue91 = (recoveredValue79 ^ recoveredValue63);
      int recoveredValue92 = (recoveredValue71 & recoveredValue90);
      int recoveredValue93 = (recoveredValue91 ^ recoveredValue92);
      int recoveredValue94 = (recoveredValue87 & recoveredValue90);
      int recoveredValue95 = (recoveredValue93 ^ recoveredValue94);
      int recoveredValue96 = (recoveredValue90 & recoveredValue63);
      int recoveredValue97 = (recoveredValue95 ^ recoveredValue96);
      int recoveredValue98 = (recoveredValue71 & recoveredValue79);
      int recoveredValue99 = (recoveredValue98 & recoveredValue87);
      int recoveredValue100 = (recoveredValue97 ^ recoveredValue99);
      int recoveredValue101 = (recoveredValue71 & recoveredValue87);
      int recoveredValue102 = (recoveredValue101 & recoveredValue90);
      int recoveredValue103 = (recoveredValue100 ^ recoveredValue102);
      int recoveredValue104 = (recoveredValue71 & recoveredValue87);
      int recoveredValue105 = (recoveredValue104 & recoveredValue63);
      int recoveredValue106 = (recoveredValue103 ^ recoveredValue105);
      int recoveredValue107 = (recoveredValue79 & recoveredValue87);
      int recoveredValue108 = (recoveredValue107 & recoveredValue63);
      int recoveredValue109 = (recoveredValue106 ^ recoveredValue108);
      int recoveredValue110 = (recoveredValue87 & recoveredValue90);
      int recoveredValue111 = (recoveredValue110 & recoveredValue63);
      int recoveredValue112 = (recoveredValue109 ^ recoveredValue111);
      int recoveredValue113 = (recoveredValue112 ^ recoveredValue7);
      int recoveredValue114 = (recoveredValue113 ^ recoveredValue15);
      int recoveredValue115 = (recoveredValue114 ^ recoveredValue23);
      int recoveredValue116 = (recoveredValue115 ^ recoveredValue31);
      int recoveredValue117 = (recoveredValue116 ^ recoveredValue39);
      int recoveredValue118 = (recoveredValue117 ^ recoveredValue47);
      int recoveredValue119 = (recoveredValue118 ^ recoveredValue55);
      int recoveredValue120 = (recoveredValue119 & 65535);
      return (int)(recoveredValue120);
   }

   private void spr_u3028__u06E9_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 10) {
            ((com.spire.presentation.packages.spribl)(this)).spr_u2019_ = ((1 & 1) != 0);
            return;
         } else {
            int recoveredValue4 = this.spr_uFE3C__u21A1_();
            ((com.spire.presentation.packages.spribl)(this)).spr_u203C_ = recoveredValue4;
            int[] recoveredValue5 = ((com.spire.presentation.packages.spribl)(this)).spr_u2020_;
            int recoveredValue6 = this.spr_u232B__u21A1_();
            int[] recoveredValue7 = ((com.spire.presentation.packages.spribl)(this)).spr_u201D_;
            int recoveredValue8 = recoveredValue7[0];
            int recoveredValue9 = (recoveredValue6 ^ recoveredValue8);
            int recoveredValue10 = ((com.spire.presentation.packages.spribl)(this)).spr_u203C_;
            int recoveredValue11 = (recoveredValue9 ^ recoveredValue10);
            int[] recoveredValue12 = this.spr_u25A2__u06E9_((int[])(recoveredValue5), (int)(recoveredValue11));
            ((com.spire.presentation.packages.spribl)(this)).spr_u2020_ = recoveredValue12;
            int[] recoveredValue13 = ((com.spire.presentation.packages.spribl)(this)).spr_u201D_;
            int recoveredValue14 = this.spr_u322D__u20DF__u06E9_();
            int recoveredValue15 = ((com.spire.presentation.packages.spribl)(this)).spr_u203C_;
            int recoveredValue16 = recoveredValue1 + (1);
            int recoveredValue17 = (recoveredValue14 ^ recoveredValue15);
            int[] recoveredValue18 = this.spr_u25A2__u06E9_((int[])(recoveredValue13), (int)(recoveredValue17));
            ((com.spire.presentation.packages.spribl)(this)).spr_u201D_ = recoveredValue18;
            int recoveredValue19 = (int)(recoveredValue16);
            int recoveredValue20 = (int)(recoveredValue16);
            recoveredValue1 = recoveredValue19;
            recoveredValue2 = recoveredValue20;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u06E9__uFE3C_(byte[] arg0, byte[] arg1) {
      arg1[8] = (byte)(-1);
      arg1[9] = (byte)(-1);
      ((com.spire.presentation.packages.spribl)(this)).spr_u201C_ = arg0;
      ((com.spire.presentation.packages.spribl)(this)).spr_u2018_ = arg1;
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int[] recoveredValue6 = ((com.spire.presentation.packages.spribl)(this)).spr_u2020_;
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue4 >= recoveredValue7) {
            return;
         } else {
            int[] recoveredValue8 = ((com.spire.presentation.packages.spribl)(this)).spr_u2020_;
            byte[] recoveredValue9 = ((com.spire.presentation.packages.spribl)(this)).spr_u201C_;
            int recoveredValue10 = (recoveredValue2 + 1);
            byte recoveredValue11 = recoveredValue9[recoveredValue10];
            int recoveredValue12 = (recoveredValue11 << 8);
            byte[] recoveredValue13 = ((com.spire.presentation.packages.spribl)(this)).spr_u201C_;
            byte recoveredValue14 = recoveredValue13[recoveredValue2];
            int recoveredValue15 = (recoveredValue14 & 255);
            int recoveredValue16 = (recoveredValue12 | recoveredValue15);
            int recoveredValue17 = (recoveredValue16 & 65535);
            recoveredValue8[recoveredValue3] = recoveredValue17;
            int[] recoveredValue18 = ((com.spire.presentation.packages.spribl)(this)).spr_u201D_;
            byte[] recoveredValue19 = ((com.spire.presentation.packages.spribl)(this)).spr_u2018_;
            int recoveredValue20 = (recoveredValue2 + 1);
            byte recoveredValue21 = recoveredValue19[recoveredValue20];
            int recoveredValue22 = (recoveredValue21 << 8);
            byte[] recoveredValue23 = ((com.spire.presentation.packages.spribl)(this)).spr_u2018_;
            byte recoveredValue24 = recoveredValue23[recoveredValue2];
            int recoveredValue25 = (recoveredValue24 & 255);
            int recoveredValue26 = (recoveredValue22 | recoveredValue25);
            int recoveredValue27 = (recoveredValue26 & 65535);
            int recoveredValue28 = recoveredValue2 + (2);
            recoveredValue18[recoveredValue3] = recoveredValue27;
            int recoveredValue29 = recoveredValue3 + (1);
            int recoveredValue30 = (int)(recoveredValue28);
            int recoveredValue31 = (int)(recoveredValue29);
            int recoveredValue32 = (int)(recoveredValue29);
            recoveredValue2 = recoveredValue30;
            recoveredValue3 = recoveredValue31;
            recoveredValue4 = recoveredValue32;
            continue looprecoveredValue5;
         }
      }
   }
}
