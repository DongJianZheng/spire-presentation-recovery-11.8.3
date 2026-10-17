package com.spire.presentation.packages;


import com.spire.presentation.packages.spraada;
import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprqk;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprwmr;
public class sprfed implements sprqk {
   private static final int spr_u2019_ = 4;
   private int[] spr_u00B6_;
   private byte[] spr_u201C_;
   private boolean spr_u2018_;
   private byte[] spr_u2020_;
   private int[] spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_ = 4;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("z1\\*Sn\fq\u0005");
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd {
      if (!this.spr_u2018_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fi\tsFn\bn\u0012n\u0007k\u000ft\u0003c"))
               .toString()
         );
      }

      if (i + j > abyte.length) {
         throw new sprjkd(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("*S3H7\u001d!H%[&OcI,RcN+R1I"));
      }

      if (k + j > abyte1.length) {
         throw new spreid(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0013s\u0016r\u0012'\u0004r\u0000a\u0003uFs\thFt\u000eh\u0014s"));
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
   public void spr_u2504_() {
      this.spr_u2031_ = 4;
      byte[] recoveredValue0 = this.spr_u201C_;
      byte[] recoveredValue1 = this.spr_u2020_;
      this.spr_u06E9__uFE3C_((byte[])(recoveredValue0), (byte[])(recoveredValue1));
      this.spr_u3028__u06E9_();
      return;
   }

   public sprfed() {
      this.spr_u2018_ = false;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      if (!(sprt instanceof sprnjd)) {
         throw new IllegalArgumentException(
            spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004O\"T-\u0010r\u000f{\u001d\nS*IcM\"O\"P&I&O0\u001d.H0IcT-^/H'Xc\\-\u001d\nk")
         );
      }

      sprnjd sprnjd;
      byte[] abyte;
      if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()) == null || abyte.length != 12) {
         throw new IllegalArgumentException(
            sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("!u\u0007n\b*W5^'Fu\u0003v\u0013n\u0014b\u0015'\u0003\u007f\u0007d\u0012k\u001f'W5Fe\u001fs\u0003tFh\u0000'/Q")
         );
      }

      if (!(sprnjd.spr_u25D1_/* $VF was: spr◑ */() instanceof sprnld)) {
         throw new IllegalArgumentException(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004O\"T-\u0010r\u000f{\u001d\nS*IcM\"O\"P&I&O0\u001d.H0IcT-^/H'Xc\\cV&D"));
      }

      sprnld sprnld = (sprnld)sprnjd.spr_u25D1_/* $VF was: spr◑ */();
      byte[] abyte2 = new byte[sprnld.spr_u2447_/* $VF was: spr⑇ */().length];
      boolean flag2 = true;
      this.spr_u2020_ = abyte2;
      abyte2 = new byte[sprnld.spr_u2447_/* $VF was: spr⑇ */().length];
      flag2 = true;
      this.spr_u201C_ = abyte2;
      int[] aint1 = new int[4];
      boolean flag3 = true;
      this.spr_u00B6_ = aint1;
      int[] aint = new int[4];
      boolean flag1 = true;
      this.spr_u2026_ = aint;
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      this.spr_u203C_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2020_, 0, abyte.length);
      System.arraycopy(sprnld.spr_u2447_/* $VF was: spr⑇ */(), 0, this.spr_u201C_, 0, sprnld.spr_u2447_/* $VF was: spr⑇ */().length);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      if (!this.spr_u2018_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fi\tsFn\bn\u0012n\u0007k\u000ft\u0003c"))
               .toString()
         );
      } else {
         return (byte)(i ^ this.spr_u257E__u06E9_/* $VF was: spr╾۩ */());
      }
   }

   private /* synthetic */ byte spr_u257E__u06E9_() {
        if (this.spr_u2031_ > 3) {
            this.spr_u222D__u06E9_();
            this.spr_u2031_ = 0;
        }
        return this.spr_u203C_[this.spr_u2031_++];
    }

   private void spr_u222D__u06E9_() {
      int recoveredValue0 = this.spr_uFE3C__u21A1_();
      this.spr_u201D_ = recoveredValue0;
      byte[] recoveredValue2 = this.spr_u203C_;
      int recoveredValue3 = this.spr_u201D_;
      byte recoveredValue4 = (byte)(recoveredValue3);
      recoveredValue2[0] = recoveredValue4;
      byte[] recoveredValue6 = this.spr_u203C_;
      int recoveredValue7 = this.spr_u201D_;
      int recoveredValue8 = (recoveredValue7 >> 8);
      byte recoveredValue9 = (byte)(recoveredValue8);
      recoveredValue6[1] = recoveredValue9;
      byte[] recoveredValue11 = this.spr_u203C_;
      int recoveredValue12 = this.spr_u201D_;
      int recoveredValue13 = (recoveredValue12 >> 16);
      byte recoveredValue14 = (byte)(recoveredValue13);
      recoveredValue11[2] = recoveredValue14;
      byte[] recoveredValue16 = this.spr_u203C_;
      int recoveredValue17 = this.spr_u201D_;
      int recoveredValue18 = (recoveredValue17 >> 24);
      byte recoveredValue19 = (byte)(recoveredValue18);
      recoveredValue16[3] = recoveredValue19;
      int[] recoveredValue21 = this.spr_u2026_;
      int recoveredValue22 = this.spr_u232B__u21A1_();
      int[] recoveredValue23 = this.spr_u00B6_;
      int recoveredValue24 = recoveredValue23[0];
      int recoveredValue25 = (recoveredValue22 ^ recoveredValue24);
      int[] recoveredValue26 = this.spr_u25A2__u06E9_((int[])(recoveredValue21), (int)(recoveredValue25));
      this.spr_u2026_ = recoveredValue26;
      int[] recoveredValue28 = this.spr_u00B6_;
      int recoveredValue29 = this.spr_u322D__u20DF__u06E9_();
      int[] recoveredValue30 = this.spr_u25A2__u06E9_((int[])(recoveredValue28), (int)(recoveredValue29));
      this.spr_u00B6_ = recoveredValue30;
      return;
   }

   private int spr_u322D__u20DF__u06E9_() {
      int[] recoveredValue0 = this.spr_u00B6_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = this.spr_u00B6_;
      int recoveredValue4 = recoveredValue3[0];
      int recoveredValue5 = (recoveredValue4 >>> 7);
      int[] recoveredValue6 = this.spr_u00B6_;
      int recoveredValue7 = recoveredValue6[1];
      int recoveredValue8 = (recoveredValue7 << 25);
      int recoveredValue9 = (recoveredValue5 | recoveredValue8);
      int recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = this.spr_u00B6_;
      int recoveredValue12 = recoveredValue11[1];
      int recoveredValue13 = (recoveredValue12 >>> 6);
      int[] recoveredValue14 = this.spr_u00B6_;
      int recoveredValue15 = recoveredValue14[2];
      int recoveredValue16 = (recoveredValue15 << 26);
      int recoveredValue17 = (recoveredValue13 | recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int[] recoveredValue19 = this.spr_u00B6_;
      int recoveredValue20 = recoveredValue19[2];
      int recoveredValue21 = (recoveredValue20 >>> 6);
      int[] recoveredValue22 = this.spr_u00B6_;
      int recoveredValue23 = recoveredValue22[3];
      int recoveredValue24 = (recoveredValue23 << 26);
      int recoveredValue25 = (recoveredValue21 | recoveredValue24);
      int recoveredValue26 = recoveredValue25;
      int[] recoveredValue27 = this.spr_u00B6_;
      int recoveredValue28 = recoveredValue27[2];
      int recoveredValue29 = (recoveredValue28 >>> 17);
      int[] recoveredValue30 = this.spr_u00B6_;
      int recoveredValue31 = recoveredValue30[3];
      int recoveredValue32 = (recoveredValue31 << 15);
      int recoveredValue33 = (recoveredValue29 | recoveredValue32);
      int recoveredValue34 = recoveredValue33;
      int[] recoveredValue35 = this.spr_u00B6_;
      int recoveredValue36 = recoveredValue35[3];
      int recoveredValue37 = recoveredValue36;
      int recoveredValue38 = (recoveredValue2 ^ recoveredValue10);
      int recoveredValue39 = (recoveredValue38 ^ recoveredValue18);
      int recoveredValue40 = (recoveredValue39 ^ recoveredValue26);
      int recoveredValue41 = (recoveredValue40 ^ recoveredValue34);
      int recoveredValue42 = (recoveredValue41 ^ recoveredValue37);
      return (int)(recoveredValue42);
   }

   private int[] spr_u25A2__u06E9_(int[] arg0, int arg1) {
      int recoveredValue0 = arg0[1];
      arg0[0] = recoveredValue0;
      int recoveredValue1 = arg0[2];
      arg0[1] = recoveredValue1;
      int recoveredValue2 = arg0[3];
      arg0[2] = recoveredValue2;
      arg0[3] = arg1;
      return (int[])(arg0);
   }

   private int spr_u232B__u21A1_() {
      int[] recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = this.spr_u2026_;
      int recoveredValue4 = recoveredValue3[0];
      int recoveredValue5 = (recoveredValue4 >>> 3);
      int[] recoveredValue6 = this.spr_u2026_;
      int recoveredValue7 = recoveredValue6[1];
      int recoveredValue8 = (recoveredValue7 << 29);
      int recoveredValue9 = (recoveredValue5 | recoveredValue8);
      int recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = this.spr_u2026_;
      int recoveredValue12 = recoveredValue11[0];
      int recoveredValue13 = (recoveredValue12 >>> 11);
      int[] recoveredValue14 = this.spr_u2026_;
      int recoveredValue15 = recoveredValue14[1];
      int recoveredValue16 = (recoveredValue15 << 21);
      int recoveredValue17 = (recoveredValue13 | recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int[] recoveredValue19 = this.spr_u2026_;
      int recoveredValue20 = recoveredValue19[0];
      int recoveredValue21 = (recoveredValue20 >>> 13);
      int[] recoveredValue22 = this.spr_u2026_;
      int recoveredValue23 = recoveredValue22[1];
      int recoveredValue24 = (recoveredValue23 << 19);
      int recoveredValue25 = (recoveredValue21 | recoveredValue24);
      int recoveredValue26 = recoveredValue25;
      int[] recoveredValue27 = this.spr_u2026_;
      int recoveredValue28 = recoveredValue27[0];
      int recoveredValue29 = (recoveredValue28 >>> 17);
      int[] recoveredValue30 = this.spr_u2026_;
      int recoveredValue31 = recoveredValue30[1];
      int recoveredValue32 = (recoveredValue31 << 15);
      int recoveredValue33 = (recoveredValue29 | recoveredValue32);
      int recoveredValue34 = recoveredValue33;
      int[] recoveredValue35 = this.spr_u2026_;
      int recoveredValue36 = recoveredValue35[0];
      int recoveredValue37 = (recoveredValue36 >>> 18);
      int[] recoveredValue38 = this.spr_u2026_;
      int recoveredValue39 = recoveredValue38[1];
      int recoveredValue40 = (recoveredValue39 << 14);
      int recoveredValue41 = (recoveredValue37 | recoveredValue40);
      int recoveredValue42 = recoveredValue41;
      int[] recoveredValue43 = this.spr_u2026_;
      int recoveredValue44 = recoveredValue43[0];
      int recoveredValue45 = (recoveredValue44 >>> 26);
      int[] recoveredValue46 = this.spr_u2026_;
      int recoveredValue47 = recoveredValue46[1];
      int recoveredValue48 = (recoveredValue47 << 6);
      int recoveredValue49 = (recoveredValue45 | recoveredValue48);
      int recoveredValue50 = recoveredValue49;
      int[] recoveredValue51 = this.spr_u2026_;
      int recoveredValue52 = recoveredValue51[0];
      int recoveredValue53 = (recoveredValue52 >>> 27);
      int[] recoveredValue54 = this.spr_u2026_;
      int recoveredValue55 = recoveredValue54[1];
      int recoveredValue56 = (recoveredValue55 << 5);
      int recoveredValue57 = (recoveredValue53 | recoveredValue56);
      int recoveredValue58 = recoveredValue57;
      int[] recoveredValue59 = this.spr_u2026_;
      int recoveredValue60 = recoveredValue59[1];
      int recoveredValue61 = (recoveredValue60 >>> 8);
      int[] recoveredValue62 = this.spr_u2026_;
      int recoveredValue63 = recoveredValue62[2];
      int recoveredValue64 = (recoveredValue63 << 24);
      int recoveredValue65 = (recoveredValue61 | recoveredValue64);
      int recoveredValue66 = recoveredValue65;
      int[] recoveredValue67 = this.spr_u2026_;
      int recoveredValue68 = recoveredValue67[1];
      int recoveredValue69 = (recoveredValue68 >>> 16);
      int[] recoveredValue70 = this.spr_u2026_;
      int recoveredValue71 = recoveredValue70[2];
      int recoveredValue72 = (recoveredValue71 << 16);
      int recoveredValue73 = (recoveredValue69 | recoveredValue72);
      int recoveredValue74 = recoveredValue73;
      int[] recoveredValue75 = this.spr_u2026_;
      int recoveredValue76 = recoveredValue75[1];
      int recoveredValue77 = (recoveredValue76 >>> 24);
      int[] recoveredValue78 = this.spr_u2026_;
      int recoveredValue79 = recoveredValue78[2];
      int recoveredValue80 = (recoveredValue79 << 8);
      int recoveredValue81 = (recoveredValue77 | recoveredValue80);
      int recoveredValue82 = recoveredValue81;
      int[] recoveredValue83 = this.spr_u2026_;
      int recoveredValue84 = recoveredValue83[1];
      int recoveredValue85 = (recoveredValue84 >>> 27);
      int[] recoveredValue86 = this.spr_u2026_;
      int recoveredValue87 = recoveredValue86[2];
      int recoveredValue88 = (recoveredValue87 << 5);
      int recoveredValue89 = (recoveredValue85 | recoveredValue88);
      int recoveredValue90 = recoveredValue89;
      int[] recoveredValue91 = this.spr_u2026_;
      int recoveredValue92 = recoveredValue91[1];
      int recoveredValue93 = (recoveredValue92 >>> 29);
      int[] recoveredValue94 = this.spr_u2026_;
      int recoveredValue95 = recoveredValue94[2];
      int recoveredValue96 = (recoveredValue95 << 3);
      int recoveredValue97 = (recoveredValue93 | recoveredValue96);
      int recoveredValue98 = recoveredValue97;
      int[] recoveredValue99 = this.spr_u2026_;
      int recoveredValue100 = recoveredValue99[2];
      int recoveredValue101 = (recoveredValue100 >>> 1);
      int[] recoveredValue102 = this.spr_u2026_;
      int recoveredValue103 = recoveredValue102[3];
      int recoveredValue104 = (recoveredValue103 << 31);
      int recoveredValue105 = (recoveredValue101 | recoveredValue104);
      int recoveredValue106 = recoveredValue105;
      int[] recoveredValue107 = this.spr_u2026_;
      int recoveredValue108 = recoveredValue107[2];
      int recoveredValue109 = (recoveredValue108 >>> 3);
      int[] recoveredValue110 = this.spr_u2026_;
      int recoveredValue111 = recoveredValue110[3];
      int recoveredValue112 = (recoveredValue111 << 29);
      int recoveredValue113 = (recoveredValue109 | recoveredValue112);
      int recoveredValue114 = recoveredValue113;
      int[] recoveredValue115 = this.spr_u2026_;
      int recoveredValue116 = recoveredValue115[2];
      int recoveredValue117 = (recoveredValue116 >>> 4);
      int[] recoveredValue118 = this.spr_u2026_;
      int recoveredValue119 = recoveredValue118[3];
      int recoveredValue120 = (recoveredValue119 << 28);
      int recoveredValue121 = (recoveredValue117 | recoveredValue120);
      int recoveredValue122 = recoveredValue121;
      int[] recoveredValue123 = this.spr_u2026_;
      int recoveredValue124 = recoveredValue123[2];
      int recoveredValue125 = (recoveredValue124 >>> 20);
      int[] recoveredValue126 = this.spr_u2026_;
      int recoveredValue127 = recoveredValue126[3];
      int recoveredValue128 = (recoveredValue127 << 12);
      int recoveredValue129 = (recoveredValue125 | recoveredValue128);
      int recoveredValue130 = recoveredValue129;
      int[] recoveredValue131 = this.spr_u2026_;
      int recoveredValue132 = recoveredValue131[2];
      int recoveredValue133 = (recoveredValue132 >>> 27);
      int[] recoveredValue134 = this.spr_u2026_;
      int recoveredValue135 = recoveredValue134[3];
      int recoveredValue136 = (recoveredValue135 << 5);
      int recoveredValue137 = (recoveredValue133 | recoveredValue136);
      int recoveredValue138 = recoveredValue137;
      int[] recoveredValue139 = this.spr_u2026_;
      int recoveredValue140 = recoveredValue139[3];
      int recoveredValue141 = recoveredValue140;
      int recoveredValue142 = (recoveredValue2 ^ recoveredValue50);
      int recoveredValue143 = (recoveredValue142 ^ recoveredValue82);
      int recoveredValue144 = (recoveredValue143 ^ recoveredValue138);
      int recoveredValue145 = (recoveredValue144 ^ recoveredValue141);
      int recoveredValue146 = (recoveredValue10 & recoveredValue114);
      int recoveredValue147 = (recoveredValue145 ^ recoveredValue146);
      int recoveredValue148 = (recoveredValue18 & recoveredValue26);
      int recoveredValue149 = (recoveredValue147 ^ recoveredValue148);
      int recoveredValue150 = (recoveredValue34 & recoveredValue42);
      int recoveredValue151 = (recoveredValue149 ^ recoveredValue150);
      int recoveredValue152 = (recoveredValue58 & recoveredValue90);
      int recoveredValue153 = (recoveredValue151 ^ recoveredValue152);
      int recoveredValue154 = (recoveredValue66 & recoveredValue74);
      int recoveredValue155 = (recoveredValue153 ^ recoveredValue154);
      int recoveredValue156 = (recoveredValue98 & recoveredValue106);
      int recoveredValue157 = (recoveredValue155 ^ recoveredValue156);
      int recoveredValue158 = (recoveredValue122 & recoveredValue130);
      int recoveredValue159 = (recoveredValue157 ^ recoveredValue158);
      return (int)(recoveredValue159);
   }

   private int spr_uFE3C__u21A1_() {
      int[] recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = (recoveredValue1 >>> 2);
      int[] recoveredValue3 = this.spr_u2026_;
      int recoveredValue4 = recoveredValue3[1];
      int recoveredValue5 = (recoveredValue4 << 30);
      int recoveredValue6 = (recoveredValue2 | recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = this.spr_u2026_;
      int recoveredValue9 = recoveredValue8[0];
      int recoveredValue10 = (recoveredValue9 >>> 12);
      int[] recoveredValue11 = this.spr_u2026_;
      int recoveredValue12 = recoveredValue11[1];
      int recoveredValue13 = (recoveredValue12 << 20);
      int recoveredValue14 = (recoveredValue10 | recoveredValue13);
      int recoveredValue15 = recoveredValue14;
      int[] recoveredValue16 = this.spr_u2026_;
      int recoveredValue17 = recoveredValue16[0];
      int recoveredValue18 = (recoveredValue17 >>> 15);
      int[] recoveredValue19 = this.spr_u2026_;
      int recoveredValue20 = recoveredValue19[1];
      int recoveredValue21 = (recoveredValue20 << 17);
      int recoveredValue22 = (recoveredValue18 | recoveredValue21);
      int recoveredValue23 = recoveredValue22;
      int[] recoveredValue24 = this.spr_u2026_;
      int recoveredValue25 = recoveredValue24[1];
      int recoveredValue26 = (recoveredValue25 >>> 4);
      int[] recoveredValue27 = this.spr_u2026_;
      int recoveredValue28 = recoveredValue27[2];
      int recoveredValue29 = (recoveredValue28 << 28);
      int recoveredValue30 = (recoveredValue26 | recoveredValue29);
      int recoveredValue31 = recoveredValue30;
      int[] recoveredValue32 = this.spr_u2026_;
      int recoveredValue33 = recoveredValue32[1];
      int recoveredValue34 = (recoveredValue33 >>> 13);
      int[] recoveredValue35 = this.spr_u2026_;
      int recoveredValue36 = recoveredValue35[2];
      int recoveredValue37 = (recoveredValue36 << 19);
      int recoveredValue38 = (recoveredValue34 | recoveredValue37);
      int recoveredValue39 = recoveredValue38;
      int[] recoveredValue40 = this.spr_u2026_;
      int recoveredValue41 = recoveredValue40[2];
      int recoveredValue42 = recoveredValue41;
      int[] recoveredValue43 = this.spr_u2026_;
      int recoveredValue44 = recoveredValue43[2];
      int recoveredValue45 = (recoveredValue44 >>> 9);
      int[] recoveredValue46 = this.spr_u2026_;
      int recoveredValue47 = recoveredValue46[3];
      int recoveredValue48 = (recoveredValue47 << 23);
      int recoveredValue49 = (recoveredValue45 | recoveredValue48);
      int recoveredValue50 = recoveredValue49;
      int[] recoveredValue51 = this.spr_u2026_;
      int recoveredValue52 = recoveredValue51[2];
      int recoveredValue53 = (recoveredValue52 >>> 25);
      int[] recoveredValue54 = this.spr_u2026_;
      int recoveredValue55 = recoveredValue54[3];
      int recoveredValue56 = (recoveredValue55 << 7);
      int recoveredValue57 = (recoveredValue53 | recoveredValue56);
      int recoveredValue58 = recoveredValue57;
      int[] recoveredValue59 = this.spr_u2026_;
      int recoveredValue60 = recoveredValue59[2];
      int recoveredValue61 = (recoveredValue60 >>> 31);
      int[] recoveredValue62 = this.spr_u2026_;
      int recoveredValue63 = recoveredValue62[3];
      int recoveredValue64 = (recoveredValue63 << 1);
      int recoveredValue65 = (recoveredValue61 | recoveredValue64);
      int recoveredValue66 = recoveredValue65;
      int[] recoveredValue67 = this.spr_u00B6_;
      int recoveredValue68 = recoveredValue67[0];
      int recoveredValue69 = (recoveredValue68 >>> 8);
      int[] recoveredValue70 = this.spr_u00B6_;
      int recoveredValue71 = recoveredValue70[1];
      int recoveredValue72 = (recoveredValue71 << 24);
      int recoveredValue73 = (recoveredValue69 | recoveredValue72);
      int recoveredValue74 = recoveredValue73;
      int[] recoveredValue75 = this.spr_u00B6_;
      int recoveredValue76 = recoveredValue75[0];
      int recoveredValue77 = (recoveredValue76 >>> 13);
      int[] recoveredValue78 = this.spr_u00B6_;
      int recoveredValue79 = recoveredValue78[1];
      int recoveredValue80 = (recoveredValue79 << 19);
      int recoveredValue81 = (recoveredValue77 | recoveredValue80);
      int recoveredValue82 = recoveredValue81;
      int[] recoveredValue83 = this.spr_u00B6_;
      int recoveredValue84 = recoveredValue83[0];
      int recoveredValue85 = (recoveredValue84 >>> 20);
      int[] recoveredValue86 = this.spr_u00B6_;
      int recoveredValue87 = recoveredValue86[1];
      int recoveredValue88 = (recoveredValue87 << 12);
      int recoveredValue89 = (recoveredValue85 | recoveredValue88);
      int recoveredValue90 = recoveredValue89;
      int[] recoveredValue91 = this.spr_u00B6_;
      int recoveredValue92 = recoveredValue91[1];
      int recoveredValue93 = (recoveredValue92 >>> 10);
      int[] recoveredValue94 = this.spr_u00B6_;
      int recoveredValue95 = recoveredValue94[2];
      int recoveredValue96 = (recoveredValue95 << 22);
      int recoveredValue97 = (recoveredValue93 | recoveredValue96);
      int recoveredValue98 = recoveredValue97;
      int[] recoveredValue99 = this.spr_u00B6_;
      int recoveredValue100 = recoveredValue99[1];
      int recoveredValue101 = (recoveredValue100 >>> 28);
      int[] recoveredValue102 = this.spr_u00B6_;
      int recoveredValue103 = recoveredValue102[2];
      int recoveredValue104 = (recoveredValue103 << 4);
      int recoveredValue105 = (recoveredValue101 | recoveredValue104);
      int recoveredValue106 = recoveredValue105;
      int[] recoveredValue107 = this.spr_u00B6_;
      int recoveredValue108 = recoveredValue107[2];
      int recoveredValue109 = (recoveredValue108 >>> 15);
      int[] recoveredValue110 = this.spr_u00B6_;
      int recoveredValue111 = recoveredValue110[3];
      int recoveredValue112 = (recoveredValue111 << 17);
      int recoveredValue113 = (recoveredValue109 | recoveredValue112);
      int recoveredValue114 = recoveredValue113;
      int[] recoveredValue115 = this.spr_u00B6_;
      int recoveredValue116 = recoveredValue115[2];
      int recoveredValue117 = (recoveredValue116 >>> 29);
      int[] recoveredValue118 = this.spr_u00B6_;
      int recoveredValue119 = recoveredValue118[3];
      int recoveredValue120 = (recoveredValue119 << 3);
      int recoveredValue121 = (recoveredValue117 | recoveredValue120);
      int recoveredValue122 = recoveredValue121;
      int[] recoveredValue123 = this.spr_u00B6_;
      int recoveredValue124 = recoveredValue123[2];
      int recoveredValue125 = (recoveredValue124 >>> 31);
      int[] recoveredValue126 = this.spr_u00B6_;
      int recoveredValue127 = recoveredValue126[3];
      int recoveredValue128 = (recoveredValue127 << 1);
      int recoveredValue129 = (recoveredValue125 | recoveredValue128);
      int recoveredValue130 = recoveredValue129;
      int recoveredValue131 = (recoveredValue15 & recoveredValue74);
      int recoveredValue132 = (recoveredValue82 & recoveredValue90);
      int recoveredValue133 = (recoveredValue131 ^ recoveredValue132);
      int recoveredValue134 = (recoveredValue66 & recoveredValue98);
      int recoveredValue135 = (recoveredValue133 ^ recoveredValue134);
      int recoveredValue136 = (recoveredValue106 & recoveredValue114);
      int recoveredValue137 = (recoveredValue135 ^ recoveredValue136);
      int recoveredValue138 = (recoveredValue15 & recoveredValue66);
      int recoveredValue139 = (recoveredValue138 & recoveredValue130);
      int recoveredValue140 = (recoveredValue137 ^ recoveredValue139);
      int recoveredValue141 = (recoveredValue140 ^ recoveredValue122);
      int recoveredValue142 = (recoveredValue141 ^ recoveredValue7);
      int recoveredValue143 = (recoveredValue142 ^ recoveredValue23);
      int recoveredValue144 = (recoveredValue143 ^ recoveredValue31);
      int recoveredValue145 = (recoveredValue144 ^ recoveredValue39);
      int recoveredValue146 = (recoveredValue145 ^ recoveredValue42);
      int recoveredValue147 = (recoveredValue146 ^ recoveredValue50);
      int recoveredValue148 = (recoveredValue147 ^ recoveredValue58);
      return (int)(recoveredValue148);
   }

   private void spr_u06E9__uFE3C_(byte[] arg0, byte[] arg1) {
      arg1[12] = (byte)(-1);
      arg1[13] = (byte)(-1);
      arg1[14] = (byte)(-1);
      arg1[15] = (byte)(-1);
      ((com.spire.presentation.packages.sprfed)(this)).spr_u201C_ = arg0;
      ((com.spire.presentation.packages.sprfed)(this)).spr_u2020_ = arg1;
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int[] recoveredValue6 = ((com.spire.presentation.packages.sprfed)(this)).spr_u2026_;
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue4 >= recoveredValue7) {
            return;
         } else {
            int[] recoveredValue8 = ((com.spire.presentation.packages.sprfed)(this)).spr_u2026_;
            byte[] recoveredValue9 = ((com.spire.presentation.packages.sprfed)(this)).spr_u201C_;
            int recoveredValue10 = (recoveredValue2 + 3);
            byte recoveredValue11 = recoveredValue9[recoveredValue10];
            int recoveredValue12 = (recoveredValue11 << 24);
            byte[] recoveredValue13 = ((com.spire.presentation.packages.sprfed)(this)).spr_u201C_;
            int recoveredValue14 = (recoveredValue2 + 2);
            byte recoveredValue15 = recoveredValue13[recoveredValue14];
            int recoveredValue16 = (recoveredValue15 << 16);
            int recoveredValue17 = (recoveredValue16 & 16711680);
            int recoveredValue18 = (recoveredValue12 | recoveredValue17);
            byte[] recoveredValue19 = ((com.spire.presentation.packages.sprfed)(this)).spr_u201C_;
            int recoveredValue20 = (recoveredValue2 + 1);
            byte recoveredValue21 = recoveredValue19[recoveredValue20];
            int recoveredValue22 = (recoveredValue21 << 8);
            int recoveredValue23 = (recoveredValue22 & 65280);
            int recoveredValue24 = (recoveredValue18 | recoveredValue23);
            byte[] recoveredValue25 = ((com.spire.presentation.packages.sprfed)(this)).spr_u201C_;
            byte recoveredValue26 = recoveredValue25[recoveredValue2];
            int recoveredValue27 = (recoveredValue26 & 255);
            int recoveredValue28 = (recoveredValue24 | recoveredValue27);
            recoveredValue8[recoveredValue3] = recoveredValue28;
            int[] recoveredValue29 = ((com.spire.presentation.packages.sprfed)(this)).spr_u00B6_;
            byte[] recoveredValue30 = ((com.spire.presentation.packages.sprfed)(this)).spr_u2020_;
            int recoveredValue31 = (recoveredValue2 + 3);
            byte recoveredValue32 = recoveredValue30[recoveredValue31];
            int recoveredValue33 = (recoveredValue32 << 24);
            byte[] recoveredValue34 = ((com.spire.presentation.packages.sprfed)(this)).spr_u2020_;
            int recoveredValue35 = (recoveredValue2 + 2);
            byte recoveredValue36 = recoveredValue34[recoveredValue35];
            int recoveredValue37 = (recoveredValue36 << 16);
            int recoveredValue38 = (recoveredValue37 & 16711680);
            int recoveredValue39 = (recoveredValue33 | recoveredValue38);
            byte[] recoveredValue40 = ((com.spire.presentation.packages.sprfed)(this)).spr_u2020_;
            int recoveredValue41 = (recoveredValue2 + 1);
            byte recoveredValue42 = recoveredValue40[recoveredValue41];
            int recoveredValue43 = (recoveredValue42 << 8);
            int recoveredValue44 = (recoveredValue43 & 65280);
            int recoveredValue45 = (recoveredValue39 | recoveredValue44);
            byte[] recoveredValue46 = ((com.spire.presentation.packages.sprfed)(this)).spr_u2020_;
            byte recoveredValue47 = recoveredValue46[recoveredValue2];
            int recoveredValue48 = (recoveredValue47 & 255);
            int recoveredValue49 = (recoveredValue45 | recoveredValue48);
            int recoveredValue50 = recoveredValue2 + (4);
            recoveredValue29[recoveredValue3] = recoveredValue49;
            int recoveredValue51 = recoveredValue3 + (1);
            int recoveredValue52 = (int)(recoveredValue50);
            int recoveredValue53 = (int)(recoveredValue51);
            int recoveredValue54 = (int)(recoveredValue51);
            recoveredValue2 = recoveredValue52;
            recoveredValue3 = recoveredValue53;
            recoveredValue4 = recoveredValue54;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u3028__u06E9_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 8) {
            ((com.spire.presentation.packages.sprfed)(this)).spr_u2018_ = ((1 & 1) != 0);
            return;
         } else {
            int recoveredValue4 = this.spr_uFE3C__u21A1_();
            ((com.spire.presentation.packages.sprfed)(this)).spr_u201D_ = recoveredValue4;
            int[] recoveredValue5 = ((com.spire.presentation.packages.sprfed)(this)).spr_u2026_;
            int recoveredValue6 = this.spr_u232B__u21A1_();
            int[] recoveredValue7 = ((com.spire.presentation.packages.sprfed)(this)).spr_u00B6_;
            int recoveredValue8 = recoveredValue7[0];
            int recoveredValue9 = (recoveredValue6 ^ recoveredValue8);
            int recoveredValue10 = ((com.spire.presentation.packages.sprfed)(this)).spr_u201D_;
            int recoveredValue11 = (recoveredValue9 ^ recoveredValue10);
            int[] recoveredValue12 = this.spr_u25A2__u06E9_((int[])(recoveredValue5), (int)(recoveredValue11));
            ((com.spire.presentation.packages.sprfed)(this)).spr_u2026_ = recoveredValue12;
            int[] recoveredValue13 = ((com.spire.presentation.packages.sprfed)(this)).spr_u00B6_;
            int recoveredValue14 = this.spr_u322D__u20DF__u06E9_();
            int recoveredValue15 = ((com.spire.presentation.packages.sprfed)(this)).spr_u201D_;
            int recoveredValue16 = recoveredValue1 + (1);
            int recoveredValue17 = (recoveredValue14 ^ recoveredValue15);
            int[] recoveredValue18 = this.spr_u25A2__u06E9_((int[])(recoveredValue13), (int)(recoveredValue17));
            ((com.spire.presentation.packages.sprfed)(this)).spr_u00B6_ = recoveredValue18;
            int recoveredValue19 = (int)(recoveredValue16);
            int recoveredValue20 = (int)(recoveredValue16);
            recoveredValue1 = recoveredValue19;
            recoveredValue2 = recoveredValue20;
            continue looprecoveredValue3;
         }
      }
   }
}
