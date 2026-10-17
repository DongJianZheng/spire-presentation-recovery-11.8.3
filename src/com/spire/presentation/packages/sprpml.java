package com.spire.presentation.packages;

public class sprpml extends sprlgl {
   private final byte[] spr_u203C_;
   private final spriil spr_u201D_;
   private int spr_u2031_;

   public sprpml(sprpml sprpml) {
      this.spr_u201D_ = sprpml.spr_u201D_;
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprpml.spr_u203C_);
      this.spr_u2031_ = sprpml.spr_u2031_;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_ > 64 - j) {
         throw new IllegalArgumentException(sprlyja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z,Z\"BcG-^6ZcM\"@-A7\u000e!KcC,\\&\u000e7F\"@c\u0018w\u000e!W7K0"));
      }

      System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2031_, j);
      this.spr_u2031_ += j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = 0;
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u203C_);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u000e+\u000e2\u000etZh]");
   }

   public sprpml() {
      this(spriil.spr_u2020_);
   }

   public sprpml(spriil spriil) {
      this.spr_u201D_ = spriil;
      byte[] abyte = new byte[64];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   @Override
   public int spr_u257E_(byte[] arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpml)(this)).spr_u2031_;
      if (!(recoveredValue0 == 64)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlyja.spr_u2156__u201C_((java.lang.String)(("G-^6ZcC6]7\u000e!KcK;O Z/Wc\u0018w\u000e!W7K0"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = arg0.length;
      int recoveredValue6 = (recoveredValue5 - arg1);
      if (!(recoveredValue6 >= 32)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqzz.spr_u2156__u201C_((java.lang.String)(("6\u001a-\u001f,\u001by\u001b6\u0000y\u001c1\u0000+\u001by\u001b6O+\n:\n0\u0019<O=\u0006>\n*\u001b"))))));
         throw recoveredValue10;
      }
      byte[] recoveredValue11 = ((com.spire.presentation.packages.sprpml)(this)).spr_u203C_;
      int recoveredValue12 = this.spr_u253D__u2449_((byte[])(recoveredValue11), (byte[])(arg0), (int)(arg1));
      int recoveredValue13 = recoveredValue12;
      ((com.spire.presentation.packages.sprpml)(this)).spr_u2504_();
      return (int)(recoveredValue13);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2031_ > 63) {
         throw new IllegalArgumentException(sprlyja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z,Z\"BcG-^6ZcM\"@-A7\u000e!KcC,\\&\u000e7F\"@c\u0018w\u000e!W7K0"));
      }

      this.spr_u203C_[this.spr_u2031_++] = (byte)i;
   }

   private int spr_u253D__u2449_(byte[] arg0, byte[] arg1, int arg2) {
      byte[][] recoveredValue0 = new byte[4][16];
      byte[][] recoveredValue1 = recoveredValue0;
      byte[][] recoveredValue2 = new byte[4][16];
      byte[][] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = recoveredValue1[0];
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue4), (int)(0), (int)(16));
      byte[] recoveredValue5 = recoveredValue1[1];
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(16), (java.lang.Object)(recoveredValue5), (int)(0), (int)(16));
      byte[] recoveredValue6 = recoveredValue1[2];
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(32), (java.lang.Object)(recoveredValue6), (int)(0), (int)(16));
      byte[] recoveredValue7 = recoveredValue1[3];
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(48), (java.lang.Object)(recoveredValue7), (int)(0), (int)(16));
      byte[] recoveredValue8 = recoveredValue1[0];
      byte[][] recoveredValue9 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue10 = recoveredValue9[0];
      byte[] recoveredValue11 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue8), (byte[])(recoveredValue10));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue11;
      byte[] recoveredValue12 = recoveredValue1[1];
      byte[][] recoveredValue13 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue14 = recoveredValue13[1];
      byte[] recoveredValue15 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue12), (byte[])(recoveredValue14));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue15;
      byte[] recoveredValue16 = recoveredValue1[2];
      byte[][] recoveredValue17 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue18 = recoveredValue17[2];
      byte[] recoveredValue19 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue16), (byte[])(recoveredValue18));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue19;
      byte[] recoveredValue20 = recoveredValue1[3];
      byte[][] recoveredValue21 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue22 = recoveredValue21[3];
      byte[] recoveredValue23 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue20), (byte[])(recoveredValue22));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue23;
      byte[] recoveredValue24 = recoveredValue1[0];
      byte[][] recoveredValue25 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue26 = recoveredValue25[4];
      byte[] recoveredValue27 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue24), (byte[])(recoveredValue26));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue27;
      byte[] recoveredValue28 = recoveredValue1[1];
      byte[][] recoveredValue29 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue30 = recoveredValue29[5];
      byte[] recoveredValue31 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue28), (byte[])(recoveredValue30));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue31;
      byte[] recoveredValue32 = recoveredValue1[2];
      byte[][] recoveredValue33 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue34 = recoveredValue33[6];
      byte[] recoveredValue35 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue32), (byte[])(recoveredValue34));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue35;
      byte[] recoveredValue36 = recoveredValue1[3];
      byte[][] recoveredValue37 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue38 = recoveredValue37[7];
      byte[] recoveredValue39 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue36), (byte[])(recoveredValue38));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue39;
      this.spr_u3181__u2449_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue40 = recoveredValue3[0];
      byte[][] recoveredValue41 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue42 = recoveredValue41[8];
      byte[] recoveredValue43 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue40), (byte[])(recoveredValue42));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue43;
      byte[] recoveredValue44 = recoveredValue3[1];
      byte[][] recoveredValue45 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue46 = recoveredValue45[9];
      byte[] recoveredValue47 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue44), (byte[])(recoveredValue46));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue47;
      byte[] recoveredValue48 = recoveredValue3[2];
      byte[][] recoveredValue49 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue50 = recoveredValue49[10];
      byte[] recoveredValue51 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue48), (byte[])(recoveredValue50));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue51;
      byte[] recoveredValue52 = recoveredValue3[3];
      byte[][] recoveredValue53 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue54 = recoveredValue53[11];
      byte[] recoveredValue55 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue52), (byte[])(recoveredValue54));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue55;
      byte[] recoveredValue56 = recoveredValue1[0];
      byte[][] recoveredValue57 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue58 = recoveredValue57[12];
      byte[] recoveredValue59 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue56), (byte[])(recoveredValue58));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue59;
      byte[] recoveredValue60 = recoveredValue1[1];
      byte[][] recoveredValue61 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue62 = recoveredValue61[13];
      byte[] recoveredValue63 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue60), (byte[])(recoveredValue62));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue63;
      byte[] recoveredValue64 = recoveredValue1[2];
      byte[][] recoveredValue65 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue66 = recoveredValue65[14];
      byte[] recoveredValue67 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue64), (byte[])(recoveredValue66));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue67;
      byte[] recoveredValue68 = recoveredValue1[3];
      byte[][] recoveredValue69 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue70 = recoveredValue69[15];
      byte[] recoveredValue71 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue68), (byte[])(recoveredValue70));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue71;
      this.spr_u3181__u2449_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue72 = recoveredValue3[0];
      byte[][] recoveredValue73 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue74 = recoveredValue73[16];
      byte[] recoveredValue75 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue72), (byte[])(recoveredValue74));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue75;
      byte[] recoveredValue76 = recoveredValue3[1];
      byte[][] recoveredValue77 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue78 = recoveredValue77[17];
      byte[] recoveredValue79 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue76), (byte[])(recoveredValue78));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue79;
      byte[] recoveredValue80 = recoveredValue3[2];
      byte[][] recoveredValue81 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue82 = recoveredValue81[18];
      byte[] recoveredValue83 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue80), (byte[])(recoveredValue82));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue83;
      byte[] recoveredValue84 = recoveredValue3[3];
      byte[][] recoveredValue85 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue86 = recoveredValue85[19];
      byte[] recoveredValue87 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue84), (byte[])(recoveredValue86));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue87;
      byte[] recoveredValue88 = recoveredValue1[0];
      byte[][] recoveredValue89 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue90 = recoveredValue89[20];
      byte[] recoveredValue91 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue88), (byte[])(recoveredValue90));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue91;
      byte[] recoveredValue92 = recoveredValue1[1];
      byte[][] recoveredValue93 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue94 = recoveredValue93[21];
      byte[] recoveredValue95 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue92), (byte[])(recoveredValue94));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue95;
      byte[] recoveredValue96 = recoveredValue1[2];
      byte[][] recoveredValue97 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue98 = recoveredValue97[22];
      byte[] recoveredValue99 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue96), (byte[])(recoveredValue98));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue99;
      byte[] recoveredValue100 = recoveredValue1[3];
      byte[][] recoveredValue101 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue102 = recoveredValue101[23];
      byte[] recoveredValue103 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue100), (byte[])(recoveredValue102));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue103;
      this.spr_u3181__u2449_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue104 = recoveredValue3[0];
      byte[][] recoveredValue105 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue106 = recoveredValue105[24];
      byte[] recoveredValue107 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue104), (byte[])(recoveredValue106));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue107;
      byte[] recoveredValue108 = recoveredValue3[1];
      byte[][] recoveredValue109 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue110 = recoveredValue109[25];
      byte[] recoveredValue111 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue108), (byte[])(recoveredValue110));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue111;
      byte[] recoveredValue112 = recoveredValue3[2];
      byte[][] recoveredValue113 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue114 = recoveredValue113[26];
      byte[] recoveredValue115 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue112), (byte[])(recoveredValue114));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue115;
      byte[] recoveredValue116 = recoveredValue3[3];
      byte[][] recoveredValue117 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue118 = recoveredValue117[27];
      byte[] recoveredValue119 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue116), (byte[])(recoveredValue118));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue119;
      byte[] recoveredValue120 = recoveredValue1[0];
      byte[][] recoveredValue121 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue122 = recoveredValue121[28];
      byte[] recoveredValue123 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue120), (byte[])(recoveredValue122));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue123;
      byte[] recoveredValue124 = recoveredValue1[1];
      byte[][] recoveredValue125 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue126 = recoveredValue125[29];
      byte[] recoveredValue127 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue124), (byte[])(recoveredValue126));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue127;
      byte[] recoveredValue128 = recoveredValue1[2];
      byte[][] recoveredValue129 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue130 = recoveredValue129[30];
      byte[] recoveredValue131 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue128), (byte[])(recoveredValue130));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue131;
      byte[] recoveredValue132 = recoveredValue1[3];
      byte[][] recoveredValue133 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue134 = recoveredValue133[31];
      byte[] recoveredValue135 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue132), (byte[])(recoveredValue134));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue135;
      this.spr_u3181__u2449_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue136 = recoveredValue3[0];
      byte[][] recoveredValue137 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue138 = recoveredValue137[32];
      byte[] recoveredValue139 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue136), (byte[])(recoveredValue138));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue139;
      byte[] recoveredValue140 = recoveredValue3[1];
      byte[][] recoveredValue141 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue142 = recoveredValue141[33];
      byte[] recoveredValue143 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue140), (byte[])(recoveredValue142));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue143;
      byte[] recoveredValue144 = recoveredValue3[2];
      byte[][] recoveredValue145 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue146 = recoveredValue145[34];
      byte[] recoveredValue147 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue144), (byte[])(recoveredValue146));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue147;
      byte[] recoveredValue148 = recoveredValue3[3];
      byte[][] recoveredValue149 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue150 = recoveredValue149[35];
      byte[] recoveredValue151 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue148), (byte[])(recoveredValue150));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue151;
      byte[] recoveredValue152 = recoveredValue1[0];
      byte[][] recoveredValue153 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue154 = recoveredValue153[36];
      byte[] recoveredValue155 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue152), (byte[])(recoveredValue154));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue155;
      byte[] recoveredValue156 = recoveredValue1[1];
      byte[][] recoveredValue157 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue158 = recoveredValue157[37];
      byte[] recoveredValue159 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue156), (byte[])(recoveredValue158));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue159;
      byte[] recoveredValue160 = recoveredValue1[2];
      byte[][] recoveredValue161 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue162 = recoveredValue161[38];
      byte[] recoveredValue163 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue160), (byte[])(recoveredValue162));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue163;
      byte[] recoveredValue164 = recoveredValue1[3];
      byte[][] recoveredValue165 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue166 = recoveredValue165[39];
      byte[] recoveredValue167 = com.spire.presentation.packages.sprpml.spr_u233B__u2449_((byte[])(recoveredValue164), (byte[])(recoveredValue166));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue167;
      this.spr_u3181__u2449_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue168 = recoveredValue3[0];
      byte[] recoveredValue169 = com.spire.presentation.packages.sprpml.spr_u2018__u2449_((byte[])(recoveredValue168), (byte[])(arg0), (int)(0));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue169;
      byte[] recoveredValue170 = recoveredValue3[1];
      byte[] recoveredValue171 = com.spire.presentation.packages.sprpml.spr_u2018__u2449_((byte[])(recoveredValue170), (byte[])(arg0), (int)(16));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue171;
      byte[] recoveredValue172 = recoveredValue3[2];
      byte[] recoveredValue173 = com.spire.presentation.packages.sprpml.spr_u2018__u2449_((byte[])(recoveredValue172), (byte[])(arg0), (int)(32));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue173;
      byte[] recoveredValue174 = recoveredValue3[3];
      byte[] recoveredValue175 = com.spire.presentation.packages.sprpml.spr_u2018__u2449_((byte[])(recoveredValue174), (byte[])(arg0), (int)(48));
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue175;
      byte[] recoveredValue176 = recoveredValue1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue176), (int)(8), (java.lang.Object)(arg1), (int)(arg2), (int)(8));
      byte[] recoveredValue177 = recoveredValue1[1];
      int recoveredValue178 = (arg2 + 8);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue177), (int)(8), (java.lang.Object)(arg1), (int)(recoveredValue178), (int)(8));
      byte[] recoveredValue179 = recoveredValue1[2];
      int recoveredValue180 = (arg2 + 16);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue179), (int)(0), (java.lang.Object)(arg1), (int)(recoveredValue180), (int)(8));
      byte[] recoveredValue181 = recoveredValue1[3];
      int recoveredValue182 = (arg2 + 24);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue181), (int)(0), (java.lang.Object)(arg1), (int)(recoveredValue182), (int)(8));
      return (int)(32);
   }

   private void spr_u3181__u2449_(byte[][] arg0, byte[][] arg1) {
      byte[] recoveredValue0 = arg0[0];
      byte[] recoveredValue1 = arg1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue0), (int)(12), (java.lang.Object)(recoveredValue1), (int)(0), (int)(4));
      byte[] recoveredValue2 = arg0[2];
      byte[] recoveredValue3 = arg1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(12), (java.lang.Object)(recoveredValue3), (int)(4), (int)(4));
      byte[] recoveredValue4 = arg0[1];
      byte[] recoveredValue5 = arg1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(12), (java.lang.Object)(recoveredValue5), (int)(8), (int)(4));
      byte[] recoveredValue6 = arg0[3];
      byte[] recoveredValue7 = arg1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(12), (java.lang.Object)(recoveredValue7), (int)(12), (int)(4));
      byte[] recoveredValue8 = arg0[2];
      byte[] recoveredValue9 = arg1[1];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(recoveredValue9), (int)(0), (int)(4));
      byte[] recoveredValue10 = arg0[0];
      byte[] recoveredValue11 = arg1[1];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue10), (int)(0), (java.lang.Object)(recoveredValue11), (int)(4), (int)(4));
      byte[] recoveredValue12 = arg0[3];
      byte[] recoveredValue13 = arg1[1];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue13), (int)(8), (int)(4));
      byte[] recoveredValue14 = arg0[1];
      byte[] recoveredValue15 = arg1[1];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue15), (int)(12), (int)(4));
      byte[] recoveredValue16 = arg0[2];
      byte[] recoveredValue17 = arg1[2];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue16), (int)(4), (java.lang.Object)(recoveredValue17), (int)(0), (int)(4));
      byte[] recoveredValue18 = arg0[0];
      byte[] recoveredValue19 = arg1[2];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(4), (java.lang.Object)(recoveredValue19), (int)(4), (int)(4));
      byte[] recoveredValue20 = arg0[3];
      byte[] recoveredValue21 = arg1[2];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(4), (java.lang.Object)(recoveredValue21), (int)(8), (int)(4));
      byte[] recoveredValue22 = arg0[1];
      byte[] recoveredValue23 = arg1[2];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue22), (int)(4), (java.lang.Object)(recoveredValue23), (int)(12), (int)(4));
      byte[] recoveredValue24 = arg0[0];
      byte[] recoveredValue25 = arg1[3];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue24), (int)(8), (java.lang.Object)(recoveredValue25), (int)(0), (int)(4));
      byte[] recoveredValue26 = arg0[2];
      byte[] recoveredValue27 = arg1[3];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(8), (java.lang.Object)(recoveredValue27), (int)(4), (int)(4));
      byte[] recoveredValue28 = arg0[1];
      byte[] recoveredValue29 = arg1[3];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(8), (java.lang.Object)(recoveredValue29), (int)(8), (int)(4));
      byte[] recoveredValue30 = arg0[3];
      byte[] recoveredValue31 = arg1[3];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue30), (int)(8), (java.lang.Object)(recoveredValue31), (int)(12), (int)(4));
      return;
   }
}
