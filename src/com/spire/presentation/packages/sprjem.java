package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;

public class sprjem extends sprzcm {
   private byte[] spr_u00AE_;
   private sprpik spr_u00A9_;
   public static final int spr_u2019_ = 6;
   private byte[] spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 5;
   private byte[] spr_u2031_;

   public byte[] spr_u2504__u2500_/* $VF was: spr┄─ */() {
      return this.spr_u00AE_;
   }

   public int spr_u2502__u2500_/* $VF was: spr│─ */() {
      return this.spr_u201C_;
   }

   public static sprjem spr_u2444__u2476_/* $VF was: spr⑄⑶ */(int i, sprpik sprpik, byte[] abyte) {
      return new sprjem(i, sprpik, abyte);
   }

   public sprpik spr_u3181__u2326_/* $VF was: sprㆁ⌦ */() {
      return this.spr_u00A9_;
   }

   public static byte[] spr_u21A0__u2500_/* $VF was: spr↠─ */(int i, int j, int k) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = -61;
      abyte[1] = (byte)(i & 0xFF);
      abyte[2] = (byte)(j & 0xFF);
      abyte[3] = (byte)(k & 0xFF);
      return abyte;
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream;
      sprjah sprjahx;
      label33: {
         bytearrayoutputstream = new ByteArrayOutputStream();
         sprjah sprjahxx;
         (this.spr_u2018_ == 4 ? (sprjahxx = new sprjah(bytearrayoutputstream)) : (sprjahxx = new sprjah(bytearrayoutputstream, true))).write(this.spr_u2018_);
         if (this.spr_u2018_ == 4) {
            sprjahxx.write(this.spr_u201C_);
            sprjahxx.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u00A9_);
            if (this.spr_u2026_ != null && this.spr_u2026_.length > 0) {
               sprjahx = sprjahxx;
               sprjahxx.write(this.spr_u2026_);
               break label33;
            }
         } else if (this.spr_u2018_ == 5 || this.spr_u2018_ == 6) {
            int i = this.spr_u00A9_.spr_u2018_/* $VF was: spr‘ */().length;
            int j = 3 + i + this.spr_u2031_.length;
            sprjahxx.write(j);
            sprjahxx.write(this.spr_u201C_);
            sprjahxx.write(this.spr_u2020_);
            sprjahxx.write(i);
            sprjahxx.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u00A9_);
            sprjahxx.write(this.spr_u2031_);
            if (this.spr_u2026_ != null && this.spr_u2026_.length > 0) {
               sprjahxx.write(this.spr_u2026_);
            }

            sprjahxx.write(this.spr_u00AE_);
         }

         sprjahx = sprjahxx;
      }

      sprjahx.close();
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(3, bytearrayoutputstream.toByteArray());
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2018_;
   }

   

   public static com.spire.presentation.packages.sprjem spr_u21AE__u2500_(int arg0, int arg1, byte[] arg2, com.spire.presentation.packages.sprpik arg3, byte[] arg4, byte[] arg5) {
      com.spire.presentation.packages.sprjem recoveredValue1 = new com.spire.presentation.packages.sprjem((int)(6), (int)(arg0), (int)(arg1), (byte[])(arg2), (com.spire.presentation.packages.sprpik)(arg3), (byte[])(arg4), (byte[])(arg5));
      return (com.spire.presentation.packages.sprjem)(recoveredValue1);
   }

   /** @deprecated */
   

   public byte[] spr_u21AE__u2476_/* $VF was: spr↮⑶ */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u2533__u2476_/* $VF was: spr┳⑶ */() {
      return spr_u21A0__u2500_/* $VF was: spr↠─ */(this.spr_u201D_/* $VF was: spr” */(), this.spr_u2502__u2500_/* $VF was: spr│─ */(), this.spr_u2247__u2013_/* $VF was: spr≇– */());
   }

   public byte[] spr_u25A6__u2476_/* $VF was: spr▦⑶ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprjem spr_u250E__u2476_(int arg0, int arg1, byte[] arg2, com.spire.presentation.packages.sprpik arg3, byte[] arg4, byte[] arg5) {
      com.spire.presentation.packages.sprjem recoveredValue1 = new com.spire.presentation.packages.sprjem((int)(5), (int)(arg0), (int)(arg1), (byte[])(arg2), (com.spire.presentation.packages.sprpik)(arg3), (byte[])(arg4), (byte[])(arg5));
      return (com.spire.presentation.packages.sprjem)(recoveredValue1);
   }

   public int spr_u2247__u2013_/* $VF was: spr≇– */() {
      return this.spr_u2020_;
   }


   public sprjem(com.spire.presentation.packages.sprmam arg0) throws java.io.IOException {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
      this.spr_u2018_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2018_;
      if (!(recoveredValue1 != 4)) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
         this.spr_u201C_ = recoveredValue2;
         com.spire.presentation.packages.sprpik recoveredValue4 = new com.spire.presentation.packages.sprpik((java.io.InputStream)(arg0));
         this.spr_u00A9_ = recoveredValue4;
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprmam)(arg0)).spr_uFEFF__u2014_();
         this.spr_u2026_ = recoveredValue5;
         return;
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2018_;
      if (recoveredValue6 == 5) {
         int recoveredValue7 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
         this.spr_u201C_ = recoveredValue9;
         int recoveredValue10 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
         this.spr_u2020_ = recoveredValue10;
         int recoveredValue11 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
         int recoveredValue12 = recoveredValue11;
         byte[] recoveredValue13 = new byte[recoveredValue12];
         this.spr_u00B6_ = recoveredValue13;
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sprjem)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprmam)(arg0)).spr_u21A0__u00A9_((byte[])(recoveredValue14));
         tryExitrecoveredValue15: {
   try {
            com.spire.presentation.packages.sprpik recoveredValue20 = new com.spire.presentation.packages.sprpik((java.io.InputStream)((new java.io.ByteArrayInputStream((byte[])((((com.spire.presentation.packages.sprjem)(this)).spr_u00B6_))))));
            this.spr_u00A9_ = recoveredValue20;
            
            break tryExitrecoveredValue15;
         } catch (com.spire.presentation.packages.sprwhm recoveredValue22) {
            int recoveredValue23 = (recoveredValue8 - 3);
            int recoveredValue24 = (recoveredValue23 - recoveredValue12);
            int recoveredValue25 = recoveredValue24;
            byte[] recoveredValue26 = new byte[recoveredValue25];
            this.spr_u2031_ = recoveredValue26;
            byte[] recoveredValue27 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2031_;
            int recoveredValue28 = ((com.spire.presentation.packages.sprmam)(arg0)).read((byte[])(recoveredValue27));
            byte[] recoveredValue29 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2031_;
            int recoveredValue30 = recoveredValue29.length;
            if (!(recoveredValue28 == recoveredValue30)) {
               java.io.EOFException recoveredValue34 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprihp.spr_u2156__u201C_((java.lang.String)(("d<Q#U:A<QnQ Pn[(\u0014=@<Q/Y`"))))));
               throw recoveredValue34;
            }
            int recoveredValue35 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2020_;
            int recoveredValue36 = com.spire.presentation.packages.sprsgm.spr_u258E__u2500_((int)(recoveredValue35));
            int recoveredValue37 = recoveredValue36;
            byte[] recoveredValue38 = new byte[recoveredValue36];
            this.spr_u00AE_ = recoveredValue38;
            byte[] recoveredValue39 = ((com.spire.presentation.packages.sprmam)(arg0)).spr_uFEFF__u2014_();
            byte[] recoveredValue40 = recoveredValue39;
            int recoveredValue41 = recoveredValue39.length;
            int recoveredValue42 = (recoveredValue41 - recoveredValue37);
            byte[] recoveredValue43 = new byte[recoveredValue42];
            this.spr_u2026_ = recoveredValue43;
            byte[] recoveredValue44 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
            byte[] recoveredValue45 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
            int recoveredValue46 = recoveredValue45.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue40), (int)(0), (java.lang.Object)(recoveredValue44), (int)(0), (int)(recoveredValue46));
            byte[] recoveredValue47 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
            int recoveredValue48 = recoveredValue47.length;
            byte[] recoveredValue49 = ((com.spire.presentation.packages.sprjem)(this)).spr_u00AE_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue40), (int)(recoveredValue48), (java.lang.Object)(recoveredValue49), (int)(0), (int)(recoveredValue37));
            return;
         }
         }
         int recoveredValue50 = (recoveredValue8 - 3);
         int recoveredValue51 = (recoveredValue50 - recoveredValue12);
         int recoveredValue52 = recoveredValue51;
         byte[] recoveredValue53 = new byte[recoveredValue52];
         this.spr_u2031_ = recoveredValue53;
         byte[] recoveredValue54 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2031_;
         int recoveredValue55 = ((com.spire.presentation.packages.sprmam)(arg0)).read((byte[])(recoveredValue54));
         byte[] recoveredValue56 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2031_;
         int recoveredValue57 = recoveredValue56.length;
         if (!(recoveredValue55 == recoveredValue57)) {
            java.io.EOFException recoveredValue61 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprihp.spr_u2156__u201C_((java.lang.String)(("d<Q#U:A<QnQ Pn[(\u0014=@<Q/Y`"))))));
            throw recoveredValue61;
         }
         int recoveredValue62 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2020_;
         int recoveredValue63 = com.spire.presentation.packages.sprsgm.spr_u258E__u2500_((int)(recoveredValue62));
         int recoveredValue64 = recoveredValue63;
         byte[] recoveredValue65 = new byte[recoveredValue63];
         this.spr_u00AE_ = recoveredValue65;
         byte[] recoveredValue66 = ((com.spire.presentation.packages.sprmam)(arg0)).spr_uFEFF__u2014_();
         byte[] recoveredValue67 = recoveredValue66;
         int recoveredValue68 = recoveredValue66.length;
         int recoveredValue69 = (recoveredValue68 - recoveredValue64);
         byte[] recoveredValue70 = new byte[recoveredValue69];
         this.spr_u2026_ = recoveredValue70;
         byte[] recoveredValue71 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
         byte[] recoveredValue72 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
         int recoveredValue73 = recoveredValue72.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue67), (int)(0), (java.lang.Object)(recoveredValue71), (int)(0), (int)(recoveredValue73));
         byte[] recoveredValue74 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
         int recoveredValue75 = recoveredValue74.length;
         byte[] recoveredValue76 = ((com.spire.presentation.packages.sprjem)(this)).spr_u00AE_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue67), (int)(recoveredValue75), (java.lang.Object)(recoveredValue76), (int)(0), (int)(recoveredValue64));
         return;
      } else {
         int recoveredValue77 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2018_;
         if (!(recoveredValue77 != 6)) {
            int recoveredValue78 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
            int recoveredValue79 = recoveredValue78;
            int recoveredValue80 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
            this.spr_u201C_ = recoveredValue80;
            int recoveredValue81 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
            this.spr_u2020_ = recoveredValue81;
            int recoveredValue82 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
            int recoveredValue83 = recoveredValue82;
            byte[] recoveredValue84 = new byte[recoveredValue83];
            this.spr_u00B6_ = recoveredValue84;
            byte[] recoveredValue85 = ((com.spire.presentation.packages.sprjem)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprmam)(arg0)).spr_u21A0__u00A9_((byte[])(recoveredValue85));
            tryExitrecoveredValue86: {
      try {
               com.spire.presentation.packages.sprpik recoveredValue91 = new com.spire.presentation.packages.sprpik((java.io.InputStream)((new java.io.ByteArrayInputStream((byte[])((((com.spire.presentation.packages.sprjem)(this)).spr_u00B6_))))));
               this.spr_u00A9_ = recoveredValue91;
               
               break tryExitrecoveredValue86;
            } catch (com.spire.presentation.packages.sprwhm recoveredValue93) {
               int recoveredValue94 = (recoveredValue79 - 3);
               int recoveredValue95 = (recoveredValue94 - recoveredValue83);
               int recoveredValue96 = recoveredValue95;
               byte[] recoveredValue97 = new byte[recoveredValue96];
               this.spr_u2031_ = recoveredValue97;
               byte[] recoveredValue98 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2031_;
               int recoveredValue99 = ((com.spire.presentation.packages.sprmam)(arg0)).read((byte[])(recoveredValue98));
               byte[] recoveredValue100 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2031_;
               int recoveredValue101 = recoveredValue100.length;
               if (!(recoveredValue99 == recoveredValue101)) {
                  java.io.EOFException recoveredValue105 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprihp.spr_u2156__u201C_((java.lang.String)(("d<Q#U:A<QnQ Pn[(\u0014=@<Q/Y`"))))));
                  throw recoveredValue105;
               }
               int recoveredValue106 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2020_;
               int recoveredValue107 = com.spire.presentation.packages.sprsgm.spr_u258E__u2500_((int)(recoveredValue106));
               int recoveredValue108 = recoveredValue107;
               byte[] recoveredValue109 = new byte[recoveredValue107];
               this.spr_u00AE_ = recoveredValue109;
               byte[] recoveredValue110 = ((com.spire.presentation.packages.sprmam)(arg0)).spr_uFEFF__u2014_();
               byte[] recoveredValue111 = recoveredValue110;
               int recoveredValue112 = recoveredValue110.length;
               int recoveredValue113 = (recoveredValue112 - recoveredValue108);
               byte[] recoveredValue114 = new byte[recoveredValue113];
               this.spr_u2026_ = recoveredValue114;
               byte[] recoveredValue115 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
               byte[] recoveredValue116 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
               int recoveredValue117 = recoveredValue116.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue111), (int)(0), (java.lang.Object)(recoveredValue115), (int)(0), (int)(recoveredValue117));
               byte[] recoveredValue118 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
               int recoveredValue119 = recoveredValue118.length;
               byte[] recoveredValue120 = ((com.spire.presentation.packages.sprjem)(this)).spr_u00AE_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue111), (int)(recoveredValue119), (java.lang.Object)(recoveredValue120), (int)(0), (int)(recoveredValue108));
               return;
            }
            }
            int recoveredValue121 = (recoveredValue79 - 3);
            int recoveredValue122 = (recoveredValue121 - recoveredValue83);
            int recoveredValue123 = recoveredValue122;
            byte[] recoveredValue124 = new byte[recoveredValue123];
            this.spr_u2031_ = recoveredValue124;
            byte[] recoveredValue125 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2031_;
            int recoveredValue126 = ((com.spire.presentation.packages.sprmam)(arg0)).read((byte[])(recoveredValue125));
            byte[] recoveredValue127 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2031_;
            int recoveredValue128 = recoveredValue127.length;
            if (!(recoveredValue126 == recoveredValue128)) {
               java.io.EOFException recoveredValue132 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprihp.spr_u2156__u201C_((java.lang.String)(("d<Q#U:A<QnQ Pn[(\u0014=@<Q/Y`"))))));
               throw recoveredValue132;
            }
            int recoveredValue133 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2020_;
            int recoveredValue134 = com.spire.presentation.packages.sprsgm.spr_u258E__u2500_((int)(recoveredValue133));
            int recoveredValue135 = recoveredValue134;
            byte[] recoveredValue136 = new byte[recoveredValue134];
            this.spr_u00AE_ = recoveredValue136;
            byte[] recoveredValue137 = ((com.spire.presentation.packages.sprmam)(arg0)).spr_uFEFF__u2014_();
            byte[] recoveredValue138 = recoveredValue137;
            int recoveredValue139 = recoveredValue137.length;
            int recoveredValue140 = (recoveredValue139 - recoveredValue135);
            byte[] recoveredValue141 = new byte[recoveredValue140];
            this.spr_u2026_ = recoveredValue141;
            byte[] recoveredValue142 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
            byte[] recoveredValue143 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
            int recoveredValue144 = recoveredValue143.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue138), (int)(0), (java.lang.Object)(recoveredValue142), (int)(0), (int)(recoveredValue144));
            byte[] recoveredValue145 = ((com.spire.presentation.packages.sprjem)(this)).spr_u2026_;
            int recoveredValue146 = recoveredValue145.length;
            byte[] recoveredValue147 = ((com.spire.presentation.packages.sprjem)(this)).spr_u00AE_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue138), (int)(recoveredValue146), (java.lang.Object)(recoveredValue147), (int)(0), (int)(recoveredValue135));
            return;
         }
         com.spire.presentation.packages.sprwhm recoveredValue157 = new com.spire.presentation.packages.sprwhm((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdsh.spr_u2156__u201C_((java.lang.String)(("\u0014M2V1S.Q5F%\u0003\u0011d\u0011\u00032Z,N$W3J\"\u000e*F8\u0003$M\"Q8S5F%\u00032F2P(L/\u0003*F8\u00031B\"H$WaU$Q2J.MaF/@.V/W$Q$G{\u0003"))))))))).append((int)((((com.spire.presentation.packages.sprjem)(this)).spr_u2018_)))))).toString())));
         throw recoveredValue157;
      }
   }

   private sprjem(int arg0, int arg1, int arg2, byte[] arg3, com.spire.presentation.packages.sprpik arg4, byte[] arg5, byte[] arg6) {
      super();
      this.spr_u2018_ = arg0;
      this.spr_u201C_ = arg1;
      this.spr_u2020_ = arg2;
      this.spr_u00A9_ = arg4;
      this.spr_u2026_ = arg5;
      int recoveredValue0 = com.spire.presentation.packages.sprsgm.spr_u2591__u2476_((int)(arg2));
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg3.length;
      if (!(recoveredValue0 == recoveredValue2)) {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprihp.spr_u2156__u201C_((java.lang.String)(("y'G#U:W&Q*\u0014\u000fq\u000fpn}\u0018\u0014\"Q S:\\`\u0014\u000bL>Q-@+Pn"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprdsh.spr_u2156__u201C_((java.lang.String)(("m\u0003&L5\u0003"))))))))).append((int)((arg3.length)))))).toString())));
         throw recoveredValue16;
      }
      this.spr_u2031_ = arg3;
      int recoveredValue17 = com.spire.presentation.packages.sprsgm.spr_u258E__u2500_((int)(arg2));
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = arg6.length;
      if (!(recoveredValue17 == recoveredValue19)) {
         java.lang.IllegalArgumentException recoveredValue33 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprihp.spr_u2156__u201C_((java.lang.String)(("\u0003]=Y/@-\\+Pnu\u000bu\n\u0014\u000fA:\\\u001aU)\u0014\"Q S:\\`\u0014\u000bL>Q-@+Pn"))))))))).append((int)(recoveredValue18))))).append((java.lang.String)((com.spire.presentation.packages.sprdsh.spr_u2156__u201C_((java.lang.String)(("m\u0003&L5\u0003"))))))))).append((int)((arg6.length)))))).toString())));
         throw recoveredValue33;
      }
      this.spr_u00AE_ = arg6;
      return;
   }

   public sprjem(int arg0, com.spire.presentation.packages.sprpik arg1, byte[] arg2) {
      super();
      this.spr_u2018_ = 4;
      this.spr_u201C_ = arg0;
      this.spr_u00A9_ = arg1;
      this.spr_u2026_ = arg2;
      return;
   }
}
