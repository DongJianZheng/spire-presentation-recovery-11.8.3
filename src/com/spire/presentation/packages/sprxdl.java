package com.spire.presentation.packages;

public class sprxdl extends sprlgl {
   private final spriil spr_u203C_;
   private int spr_u201D_;
   private final byte[] spr_u2031_;

   public sprxdl(spriil spriil) {
      this.spr_u203C_ = spriil;
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 4, spriil));
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = 0;
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2031_);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("mRWRNR\b\u0001\u0010\u0005");
   }

   public sprxdl(sprxdl sprxdl) {
      this.spr_u203C_ = sprxdl.spr_u203C_;
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprxdl.spr_u2031_);
      this.spr_u201D_ = sprxdl.spr_u201D_;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 4, this.spr_u203C_));
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u201D_ > 31) {
         throw new IllegalArgumentException(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("7R7\\/\u001d*S3H7\u001d \\-S,Ic_&\u001d.R1XcI+\\-\u001dp\u000fc_:I&N"));
      }

      this.spr_u2031_[this.spr_u201D_++] = (byte)i;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_ > 32 - j) {
         throw new IllegalArgumentException(
            sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\\QRI\u0013L]UFQ\u0013FRK]JG\u0005Q@\u0013H\\WV\u0005GMRK\u0013\u0016\u0001\u0005Q\\G@@")
         );
      }

      System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u201D_, j);
      this.spr_u201D_ += j;
   }

   public sprxdl() {
      this(spriil.spr_u2020_);
   }

   @Override
   public int spr_u257E_(byte[] arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprxdl)(this)).spr_u201D_;
      if (!(recoveredValue0 == 32)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(("*S3H7\u001d.H0Ic_&\u001d&E\"^7Q:\u001dp\u000fc_:I&N"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = arg0.length;
      int recoveredValue6 = (recoveredValue5 - arg1);
      if (!(recoveredValue6 >= 32)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnas.spr_u2156__u201C_((java.lang.String)(("JFQCPG\u0005GJ\\\u0005@M\\WG\u0005GJ\u0013WVFVLE@\u0013AZBVVG"))))));
         throw recoveredValue10;
      }
      byte[] recoveredValue11 = ((com.spire.presentation.packages.sprxdl)(this)).spr_u2031_;
      int recoveredValue12 = this.spr_u2526__u2449_((byte[])(recoveredValue11), (byte[])(arg0), (int)(arg1));
      int recoveredValue13 = recoveredValue12;
      ((com.spire.presentation.packages.sprxdl)(this)).spr_u2504_();
      return (int)(recoveredValue13);
   }

   private int spr_u2526__u2449_(byte[] arg0, byte[] arg1, int arg2) {
      byte[][] recoveredValue0 = new byte[2][16];
      byte[][] recoveredValue1 = recoveredValue0;
      byte[][] recoveredValue2 = new byte[2][16];
      byte[][] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = recoveredValue1[0];
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue4), (int)(0), (int)(16));
      byte[] recoveredValue5 = recoveredValue1[1];
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(16), (java.lang.Object)(recoveredValue5), (int)(0), (int)(16));
      byte[] recoveredValue6 = recoveredValue1[0];
      byte[][] recoveredValue7 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue8 = recoveredValue7[0];
      byte[] recoveredValue9 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue6), (byte[])(recoveredValue8));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue9;
      byte[] recoveredValue10 = recoveredValue1[1];
      byte[][] recoveredValue11 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue12 = recoveredValue11[1];
      byte[] recoveredValue13 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue10), (byte[])(recoveredValue12));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue13;
      byte[] recoveredValue14 = recoveredValue1[0];
      byte[][] recoveredValue15 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue16 = recoveredValue15[2];
      byte[] recoveredValue17 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue14), (byte[])(recoveredValue16));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue17;
      byte[] recoveredValue18 = recoveredValue1[1];
      byte[][] recoveredValue19 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue20 = recoveredValue19[3];
      byte[] recoveredValue21 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue18), (byte[])(recoveredValue20));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue21;
      this.spr_u232D__u244A_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue22 = recoveredValue3[0];
      byte[][] recoveredValue23 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue24 = recoveredValue23[4];
      byte[] recoveredValue25 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue22), (byte[])(recoveredValue24));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue25;
      byte[] recoveredValue26 = recoveredValue3[1];
      byte[][] recoveredValue27 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue28 = recoveredValue27[5];
      byte[] recoveredValue29 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue26), (byte[])(recoveredValue28));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue29;
      byte[] recoveredValue30 = recoveredValue1[0];
      byte[][] recoveredValue31 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue32 = recoveredValue31[6];
      byte[] recoveredValue33 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue30), (byte[])(recoveredValue32));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue33;
      byte[] recoveredValue34 = recoveredValue1[1];
      byte[][] recoveredValue35 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue36 = recoveredValue35[7];
      byte[] recoveredValue37 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue34), (byte[])(recoveredValue36));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue37;
      this.spr_u232D__u244A_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue38 = recoveredValue3[0];
      byte[][] recoveredValue39 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue40 = recoveredValue39[8];
      byte[] recoveredValue41 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue38), (byte[])(recoveredValue40));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue41;
      byte[] recoveredValue42 = recoveredValue3[1];
      byte[][] recoveredValue43 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue44 = recoveredValue43[9];
      byte[] recoveredValue45 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue42), (byte[])(recoveredValue44));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue45;
      byte[] recoveredValue46 = recoveredValue1[0];
      byte[][] recoveredValue47 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue48 = recoveredValue47[10];
      byte[] recoveredValue49 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue46), (byte[])(recoveredValue48));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue49;
      byte[] recoveredValue50 = recoveredValue1[1];
      byte[][] recoveredValue51 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue52 = recoveredValue51[11];
      byte[] recoveredValue53 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue50), (byte[])(recoveredValue52));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue53;
      this.spr_u232D__u244A_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue54 = recoveredValue3[0];
      byte[][] recoveredValue55 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue56 = recoveredValue55[12];
      byte[] recoveredValue57 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue54), (byte[])(recoveredValue56));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue57;
      byte[] recoveredValue58 = recoveredValue3[1];
      byte[][] recoveredValue59 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue60 = recoveredValue59[13];
      byte[] recoveredValue61 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue58), (byte[])(recoveredValue60));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue61;
      byte[] recoveredValue62 = recoveredValue1[0];
      byte[][] recoveredValue63 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue64 = recoveredValue63[14];
      byte[] recoveredValue65 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue62), (byte[])(recoveredValue64));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue65;
      byte[] recoveredValue66 = recoveredValue1[1];
      byte[][] recoveredValue67 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue68 = recoveredValue67[15];
      byte[] recoveredValue69 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue66), (byte[])(recoveredValue68));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue69;
      this.spr_u232D__u244A_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue70 = recoveredValue3[0];
      byte[][] recoveredValue71 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue72 = recoveredValue71[16];
      byte[] recoveredValue73 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue70), (byte[])(recoveredValue72));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue73;
      byte[] recoveredValue74 = recoveredValue3[1];
      byte[][] recoveredValue75 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue76 = recoveredValue75[17];
      byte[] recoveredValue77 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue74), (byte[])(recoveredValue76));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue77;
      byte[] recoveredValue78 = recoveredValue1[0];
      byte[][] recoveredValue79 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue80 = recoveredValue79[18];
      byte[] recoveredValue81 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue78), (byte[])(recoveredValue80));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue81;
      byte[] recoveredValue82 = recoveredValue1[1];
      byte[][] recoveredValue83 = com.spire.presentation.packages.sprlgl.spr_u201D_;
      byte[] recoveredValue84 = recoveredValue83[19];
      byte[] recoveredValue85 = com.spire.presentation.packages.sprxdl.spr_u233B__u2449_((byte[])(recoveredValue82), (byte[])(recoveredValue84));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue85;
      this.spr_u232D__u244A_((byte[][])(recoveredValue1), (byte[][])(recoveredValue3));
      byte[] recoveredValue86 = recoveredValue3[0];
      byte[] recoveredValue87 = com.spire.presentation.packages.sprxdl.spr_u2018__u2449_((byte[])(recoveredValue86), (byte[])(arg0), (int)(0));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue87;
      byte[] recoveredValue88 = recoveredValue3[1];
      byte[] recoveredValue89 = com.spire.presentation.packages.sprxdl.spr_u2018__u2449_((byte[])(recoveredValue88), (byte[])(arg0), (int)(16));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue89;
      byte[] recoveredValue90 = recoveredValue1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue90), (int)(0), (java.lang.Object)(arg1), (int)(arg2), (int)(16));
      byte[] recoveredValue91 = recoveredValue1[1];
      int recoveredValue92 = (arg2 + 16);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue91), (int)(0), (java.lang.Object)(arg1), (int)(recoveredValue92), (int)(16));
      return (int)(32);
   }

   private void spr_u232D__u244A_(byte[][] arg0, byte[][] arg1) {
      byte[] recoveredValue0 = arg0[0];
      byte[] recoveredValue1 = arg1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(4));
      byte[] recoveredValue2 = arg0[1];
      byte[] recoveredValue3 = arg1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(0), (java.lang.Object)(recoveredValue3), (int)(4), (int)(4));
      byte[] recoveredValue4 = arg0[0];
      byte[] recoveredValue5 = arg1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(4), (java.lang.Object)(recoveredValue5), (int)(8), (int)(4));
      byte[] recoveredValue6 = arg0[1];
      byte[] recoveredValue7 = arg1[0];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(4), (java.lang.Object)(recoveredValue7), (int)(12), (int)(4));
      byte[] recoveredValue8 = arg0[0];
      byte[] recoveredValue9 = arg1[1];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(8), (java.lang.Object)(recoveredValue9), (int)(0), (int)(4));
      byte[] recoveredValue10 = arg0[1];
      byte[] recoveredValue11 = arg1[1];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue10), (int)(8), (java.lang.Object)(recoveredValue11), (int)(4), (int)(4));
      byte[] recoveredValue12 = arg0[0];
      byte[] recoveredValue13 = arg1[1];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(12), (java.lang.Object)(recoveredValue13), (int)(8), (int)(4));
      byte[] recoveredValue14 = arg0[1];
      byte[] recoveredValue15 = arg1[1];
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(12), (java.lang.Object)(recoveredValue15), (int)(12), (int)(4));
      return;
   }
}
