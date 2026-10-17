package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprdzf implements sprgm {
   private sprkzf spr_u201C_;
   private SecureRandom spr_u2018_;
   private static final int spr_u2020_ = 65536;
   private sprjvf spr_u2026_ = new sprjvf();
   private sprrvf spr_u203C_;
   private sprgf spr_u201D_;
   public int spr_u2031_;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte4 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte2 = abyte4;
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      int i = this.spr_u201C_.spr_u25D1_/* $VF was: spr◑ */().spr_u21AE__u2042_/* $VF was: spr↮⁂ */();
      int j = this.spr_u201C_.spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      sprkvf sprkvf = new sprkvf(this.spr_u201C_.spr_u25D1_/* $VF was: spr◑ */());
      byte[] abyte3 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte1, j, abyte1.length);
      byte[] abyte5 = new byte[i];
      boolean flag1 = true;
      short[] ashort = this.spr_u2247__u2042_/* $VF was: spr≇⁂ */(sprluf.spr_u2157__u2242_/* $VF was: spr⅗≂ */(this.spr_u201D_, abyte2, abyte3, abyte5));
      short[] ashort1 = sprluf.spr_u2026__u2042_/* $VF was: spr…⁂ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte1, 0, j));
      short[] ashort2;
      short[] ashort3;
      switch (sprocg.spr_u2031_[this.spr_u203C_.ordinal()]) {
         case 1: {

            sprkdg sprkdgx = (sprkdg)this.spr_u201C_;
            ashort2 = sprkvf.spr_u2444__u2242_/* $VF was: spr⑄≂ */(sprkdgx, ashort1);
            ashort3 = ashort;
            break;
         }
         case 2:
         case 3: {
            sprkdg sprkdg = (sprkdg)this.spr_u201C_;
            ashort2 = sprkvf.spr_u215B__u2242_/* $VF was: spr⅛≂ */(sprkdg, ashort1);
            ashort3 = ashort;
            break;
         }
         default:
            throw new IllegalArgumentException(
               sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Us;jzprx;j~nhutr5<Kp~}hy;\u007fssto~<tr~<tz;hsy;ztpwsluu{!<xpzohux0;\u007frnxivf~rrhs}w0;\u007ftqkn~ohy\u007f")
            );
      }

      return sprluf.spr_u2531__u2046_/* $VF was: spr┱⁆ */(ashort3, ashort2);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprdzf sprdzf;
      if (i) {
         sprkzf sprkzf;
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgk = (sprbgk)sprbj;
            this.spr_u2018_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            sprkzf = (sprkzf)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
            sprdzf = this;
         } else {
            sprkzf = (sprkzf)sprbj;
            SecureRandom securerandom = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            byte[] abyte1 = new byte[sprkzf.spr_u25D1_/* $VF was: spr◑ */().spr_u3027__u2242_/* $VF was: spr〧≂ */()];
            boolean flag = true;
            byte[] abyte = abyte1;
            securerandom.nextBytes(abyte);
            sprdzf = this;
            this.spr_u2018_ = new sprdcg(abyte, sprkzf.spr_u25D1_/* $VF was: spr◑ */().spr_u322D__u20DF__u2242_/* $VF was: spr㈭⃟≂ */());
         }

         sprdzf.spr_u203C_ = sprkzf.spr_u25D1_/* $VF was: spr◑ */().spr_u201D_/* $VF was: spr” */();
         sprdzf = this;
         this.spr_u201C_ = sprkzf;
      } else {
         this.spr_u201C_ = (sprkzf)sprbj;
         sprdzf = this;
         this.spr_u203C_ = this.spr_u201C_.spr_u25D1_/* $VF was: spr◑ */().spr_u201D_/* $VF was: spr” */();
      }

      sprdzf.spr_u2031_ = this.spr_u201C_.spr_u258D__u2046_/* $VF was: spr▍⁆ */();
      this.spr_u201D_ = this.spr_u201C_.spr_u25D1_/* $VF was: spr◑ */().spr_u322D__u20DF__u2242_/* $VF was: spr㈭⃟≂ */();
   }

   @Override
   public byte[] spr_u2476_(byte[] arg0) {
      byte[] recoveredValue0 = this.spr_u2531__u2243_((byte[])(arg0));
      return (byte[])(recoveredValue0);
   }

   private short[] spr_u2247__u2042_(byte[] arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2031_;
      short[] recoveredValue1 = new short[recoveredValue0];
      short[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue4);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 < recoveredValue8) {
            byte recoveredValue9 = arg0[recoveredValue5];
            int recoveredValue10 = (recoveredValue9 & 255);
            short recoveredValue11 = (short)(recoveredValue10);
            int recoveredValue12 = recoveredValue5 + (1);
            recoveredValue2[recoveredValue6] = recoveredValue11;
            int recoveredValue13 = recoveredValue6 + (1);
            int recoveredValue14 = recoveredValue2.length;
            if (recoveredValue13 < recoveredValue14) {
               int recoveredValue15 = (int)(recoveredValue12);
               int recoveredValue16 = (int)(recoveredValue13);
               recoveredValue5 = recoveredValue15;
               recoveredValue6 = recoveredValue16;
               continue looprecoveredValue7;
            } else {
               return (short[])(recoveredValue2);
            }
         } else {
            return (short[])(recoveredValue2);
         }
      }
   }

   private byte[] spr_u2531__u2243_(byte[] arg0) {
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprgf recoveredValue4 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201D_;
      int recoveredValue5 = arg0.length;
      ((com.spire.presentation.packages.sprgf)(recoveredValue4)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue5));
      com.spire.presentation.packages.sprgf recoveredValue6 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201D_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprgf)(recoveredValue6)).spr_u257E_((byte[])(recoveredValue3), (int)(0));
      com.spire.presentation.packages.sprkzf recoveredValue8 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201C_;
      com.spire.presentation.packages.sprivf recoveredValue9 = ((com.spire.presentation.packages.sprkzf)(recoveredValue8)).spr_u25D1_();
      int recoveredValue10 = ((com.spire.presentation.packages.sprivf)(recoveredValue9)).spr_u2588__u203B_();
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprkzf recoveredValue12 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201C_;
      com.spire.presentation.packages.sprivf recoveredValue13 = ((com.spire.presentation.packages.sprkzf)(recoveredValue12)).spr_u25D1_();
      int recoveredValue14 = ((com.spire.presentation.packages.sprivf)(recoveredValue13)).spr_u2476__u2242_();
      int recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprkzf recoveredValue16 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201C_;
      com.spire.presentation.packages.sprivf recoveredValue17 = ((com.spire.presentation.packages.sprkzf)(recoveredValue16)).spr_u25D1_();
      int recoveredValue18 = ((com.spire.presentation.packages.sprivf)(recoveredValue17)).spr_u224B__u2243_();
      int recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprkzf recoveredValue20 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201C_;
      com.spire.presentation.packages.sprivf recoveredValue21 = ((com.spire.presentation.packages.sprkzf)(recoveredValue20)).spr_u25D1_();
      int recoveredValue22 = ((com.spire.presentation.packages.sprivf)(recoveredValue21)).spr_u21AE__u2042_();
      int recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sprkzf recoveredValue24 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201C_;
      com.spire.presentation.packages.sprivf recoveredValue25 = ((com.spire.presentation.packages.sprkzf)(recoveredValue24)).spr_u25D1_();
      int recoveredValue26 = ((com.spire.presentation.packages.sprivf)(recoveredValue25)).spr_u2444__u00AC_();
      int recoveredValue27 = recoveredValue26;
      com.spire.presentation.packages.sprkzf recoveredValue28 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201C_;
      com.spire.presentation.packages.sprozf recoveredValue29 = (com.spire.presentation.packages.sprozf)((java.lang.Object)(recoveredValue28));
      com.spire.presentation.packages.sprozf recoveredValue30 = recoveredValue29;
      com.spire.presentation.packages.sprgf recoveredValue31 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201D_;
      byte[] recoveredValue32 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2019_;
      com.spire.presentation.packages.sprgf recoveredValue33 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201D_;
      int recoveredValue34 = ((com.spire.presentation.packages.sprgf)(recoveredValue33)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue35 = new byte[recoveredValue34];
      byte[] recoveredValue36 = com.spire.presentation.packages.sprluf.spr_u2157__u2242_((com.spire.presentation.packages.sprgf)(recoveredValue31), (byte[])(recoveredValue32), (byte[])(recoveredValue3), (byte[])(recoveredValue35));
      byte[] recoveredValue37 = recoveredValue36;
      com.spire.presentation.packages.sprdcg recoveredValue41 = new com.spire.presentation.packages.sprdcg((byte[])(recoveredValue37), (com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.sprivf)((((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u25D1_()))).spr_u322D__u20DF__u2242_())));
      ((com.spire.presentation.packages.sprdzf)(this)).spr_u2018_ = recoveredValue41;
      short[] recoveredValue42 = new short[recoveredValue11];
      short[] recoveredValue43 = recoveredValue42;
      short[][] recoveredValue44 = (short[][])((java.lang.Object)(null));
      short[][] recoveredValue45 = recoveredValue44;
      short[] recoveredValue46 = new short[recoveredValue15];
      short[] recoveredValue47 = recoveredValue46;
      short[] recoveredValue48 = new short[recoveredValue19];
      short[] recoveredValue49 = recoveredValue48;
      short[] recoveredValue50 = new short[recoveredValue19];
      short[] recoveredValue51 = recoveredValue50;
      short[][] recoveredValue52 = new short[recoveredValue19][recoveredValue15];
      short[][] recoveredValue53 = recoveredValue52;
      short[][] recoveredValue54 = new short[recoveredValue19][recoveredValue19];
      short[][] recoveredValue55 = recoveredValue54;
      com.spire.presentation.packages.sprivf recoveredValue56 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u25D1_();
      int recoveredValue57 = ((com.spire.presentation.packages.sprivf)(recoveredValue56)).spr_u2589__u2242_();
      byte[] recoveredValue58 = new byte[recoveredValue57];
      byte[] recoveredValue59 = recoveredValue58;
      short[] recoveredValue60 = new short[recoveredValue23];
      short[] recoveredValue61 = recoveredValue60;
      short[] recoveredValue62 = new short[recoveredValue15];
      short[] recoveredValue63 = recoveredValue62;
      java.lang.Object recoveredValue64 = null;
      int recoveredValue65 = 0;
      short[][] recoveredValue66 = (short[][])(recoveredValue45);
      int recoveredValue67 = (int)(recoveredValue65);
      short[][] recoveredValue68 = (short[][])(recoveredValue45);
      looprecoveredValue69: while (true) {
         if (recoveredValue68 != null) {
            int recoveredValue70 = 0;
            int recoveredValue71 = (int)(recoveredValue70);
            int recoveredValue72 = (int)(0);
            looprecoveredValue73: while (true) {
               if (recoveredValue72 >= recoveredValue15) {
                  int recoveredValue74 = 0;
                  int recoveredValue75 = (int)(recoveredValue74);
                  int recoveredValue76 = (int)(0);
                  looprecoveredValue77: while (true) {
                     if (recoveredValue76 >= recoveredValue11) {
                        byte[] recoveredValue78 = new byte[recoveredValue23];
                        byte[] recoveredValue79 = recoveredValue78;
                        short[] recoveredValue80 = (short[])(recoveredValue63);
                        short[] recoveredValue81 = (short[])((short[])(recoveredValue64));
                        int recoveredValue82 = (int)(recoveredValue67);
                        short[] recoveredValue83 = (short[])((short[])(recoveredValue64));
                        looprecoveredValue84: while (true) {
                           if (recoveredValue83 != null) {
                              short[] recoveredValue89;
                              joinrecoveredValue85: {
                        if (recoveredValue81 != null) {
                                 recoveredValue89 = (short[])(recoveredValue81);
                                 break joinrecoveredValue85;
                              } else {
                                 short[] recoveredValue87 = new short[recoveredValue19];
                                 recoveredValue89 = (short[])(recoveredValue87);
                                 break joinrecoveredValue85;
                              }
                              }
                              short[] recoveredValue90 = recoveredValue89;
                              com.spire.presentation.packages.sprjvf recoveredValue91 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                              short[][] recoveredValue92 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u203C_;
                              short[] recoveredValue93 = ((com.spire.presentation.packages.sprjvf)(recoveredValue91)).spr_u251E__u2046_((short[][])(recoveredValue92), (short[])(recoveredValue80));
                              short[] recoveredValue94 = recoveredValue93;
                              com.spire.presentation.packages.sprjvf recoveredValue95 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                              short[] recoveredValue96 = ((com.spire.presentation.packages.sprjvf)(recoveredValue95)).spr_u2514__u2046_((short[])(recoveredValue43), (short[])(recoveredValue94));
                              short[] recoveredValue97 = recoveredValue96;
                              com.spire.presentation.packages.sprjvf recoveredValue98 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                              short[][] recoveredValue99 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2018_;
                              short[] recoveredValue100 = ((com.spire.presentation.packages.sprjvf)(recoveredValue98)).spr_u251E__u2046_((short[][])(recoveredValue99), (short[])(recoveredValue90));
                              short[] recoveredValue101 = recoveredValue100;
                              com.spire.presentation.packages.sprjvf recoveredValue102 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                              short[] recoveredValue103 = ((com.spire.presentation.packages.sprjvf)(recoveredValue102)).spr_u2514__u2046_((short[])(recoveredValue97), (short[])(recoveredValue101));
                              short[] recoveredValue104 = recoveredValue103;
                              com.spire.presentation.packages.sprjvf recoveredValue105 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                              short[][] recoveredValue106 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u201C_;
                              short[] recoveredValue107 = ((com.spire.presentation.packages.sprjvf)(recoveredValue105)).spr_u251E__u2046_((short[][])(recoveredValue106), (short[])(recoveredValue90));
                              short[] recoveredValue108 = recoveredValue107;
                              com.spire.presentation.packages.sprjvf recoveredValue109 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                              short[] recoveredValue110 = ((com.spire.presentation.packages.sprjvf)(recoveredValue109)).spr_u2514__u2046_((short[])(recoveredValue80), (short[])(recoveredValue108));
                              short[] recoveredValue111 = recoveredValue110;
                              short[] recoveredValue112 = com.spire.presentation.packages.sproze.spr_u2339__u222C_((short[])(recoveredValue104), (int)(recoveredValue27));
                              short[] recoveredValue113 = recoveredValue112;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue111), (int)(0), (java.lang.Object)(recoveredValue113), (int)(recoveredValue11), (int)(recoveredValue15));
                              int recoveredValue114 = (recoveredValue15 + recoveredValue11);
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue90), (int)(0), (java.lang.Object)(recoveredValue113), (int)(recoveredValue114), (int)(recoveredValue19));
                              if (!(recoveredValue82 != 65536)) {
                                 java.lang.IllegalStateException recoveredValue118 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("{^oRbU.Da\u0010iU`U|QzU.CgW`QzE|U.\u001d.|Kc.^aD.Ca\\xQl\\k"))))));
                                 throw recoveredValue118;
                              }
                              byte[] recoveredValue119 = com.spire.presentation.packages.sprluf.spr_u2500__u2046_((short[])(recoveredValue113));
                              byte[] recoveredValue120 = recoveredValue119;
                              byte[] recoveredValue121 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue119), (byte[])(recoveredValue59));
                              return (byte[])(recoveredValue121);
                           } else {
                              if (recoveredValue82 >= 65536) {
                                 short[] recoveredValue126;
                                 joinrecoveredValue122: {
                           if (recoveredValue81 != null) {
                                    recoveredValue126 = (short[])(recoveredValue81);
                                    break joinrecoveredValue122;
                                 } else {
                                    short[] recoveredValue124 = new short[recoveredValue19];
                                    recoveredValue126 = (short[])(recoveredValue124);
                                    break joinrecoveredValue122;
                                 }
                                 }
                                 short[] recoveredValue127 = recoveredValue126;
                                 com.spire.presentation.packages.sprjvf recoveredValue128 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[][] recoveredValue129 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u203C_;
                                 short[] recoveredValue130 = ((com.spire.presentation.packages.sprjvf)(recoveredValue128)).spr_u251E__u2046_((short[][])(recoveredValue129), (short[])(recoveredValue80));
                                 short[] recoveredValue131 = recoveredValue130;
                                 com.spire.presentation.packages.sprjvf recoveredValue132 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue133 = ((com.spire.presentation.packages.sprjvf)(recoveredValue132)).spr_u2514__u2046_((short[])(recoveredValue43), (short[])(recoveredValue131));
                                 short[] recoveredValue134 = recoveredValue133;
                                 com.spire.presentation.packages.sprjvf recoveredValue135 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[][] recoveredValue136 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2018_;
                                 short[] recoveredValue137 = ((com.spire.presentation.packages.sprjvf)(recoveredValue135)).spr_u251E__u2046_((short[][])(recoveredValue136), (short[])(recoveredValue127));
                                 short[] recoveredValue138 = recoveredValue137;
                                 com.spire.presentation.packages.sprjvf recoveredValue139 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue140 = ((com.spire.presentation.packages.sprjvf)(recoveredValue139)).spr_u2514__u2046_((short[])(recoveredValue134), (short[])(recoveredValue138));
                                 short[] recoveredValue141 = recoveredValue140;
                                 com.spire.presentation.packages.sprjvf recoveredValue142 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[][] recoveredValue143 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u201C_;
                                 short[] recoveredValue144 = ((com.spire.presentation.packages.sprjvf)(recoveredValue142)).spr_u251E__u2046_((short[][])(recoveredValue143), (short[])(recoveredValue127));
                                 short[] recoveredValue145 = recoveredValue144;
                                 com.spire.presentation.packages.sprjvf recoveredValue146 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue147 = ((com.spire.presentation.packages.sprjvf)(recoveredValue146)).spr_u2514__u2046_((short[])(recoveredValue80), (short[])(recoveredValue145));
                                 short[] recoveredValue148 = recoveredValue147;
                                 short[] recoveredValue149 = com.spire.presentation.packages.sproze.spr_u2339__u222C_((short[])(recoveredValue141), (int)(recoveredValue27));
                                 short[] recoveredValue150 = recoveredValue149;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue148), (int)(0), (java.lang.Object)(recoveredValue150), (int)(recoveredValue11), (int)(recoveredValue15));
                                 int recoveredValue151 = (recoveredValue15 + recoveredValue11);
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue127), (int)(0), (java.lang.Object)(recoveredValue150), (int)(recoveredValue151), (int)(recoveredValue19));
                                 if (!(recoveredValue82 != 65536)) {
                                    java.lang.IllegalStateException recoveredValue155 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("{^oRbU.Da\u0010iU`U|QzU.CgW`QzE|U.\u001d.|Kc.^aD.Ca\\xQl\\k"))))));
                                    throw recoveredValue155;
                                 }
                                 byte[] recoveredValue156 = com.spire.presentation.packages.sprluf.spr_u2500__u2046_((short[])(recoveredValue150));
                                 byte[] recoveredValue157 = recoveredValue156;
                                 byte[] recoveredValue158 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue156), (byte[])(recoveredValue59));
                                 return (byte[])(recoveredValue158);
                              } else {
                                 short[][] recoveredValue159 = new short[recoveredValue19][recoveredValue19];
                                 short[][] recoveredValue160 = recoveredValue159;
                                 java.security.SecureRandom recoveredValue161 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2018_;
                                 ((java.security.SecureRandom)(recoveredValue161)).nextBytes((byte[])(recoveredValue59));
                                 com.spire.presentation.packages.sprgf recoveredValue162 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201D_;
                                 byte[] recoveredValue163 = com.spire.presentation.packages.sprluf.spr_u2157__u2242_((com.spire.presentation.packages.sprgf)(recoveredValue162), (byte[])(recoveredValue3), (byte[])(recoveredValue59), (byte[])(recoveredValue79));
                                 short[] recoveredValue164 = this.spr_u2247__u2042_((byte[])(recoveredValue163));
                                 short[] recoveredValue165 = recoveredValue164;
                                 com.spire.presentation.packages.sprjvf recoveredValue166 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[][] recoveredValue167 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u00A9_;
                                 short[] recoveredValue168 = com.spire.presentation.packages.sproze.spr_u251E__u222C_((short[])(recoveredValue165), (int)(recoveredValue15), (int)(recoveredValue23));
                                 short[] recoveredValue169 = ((com.spire.presentation.packages.sprjvf)(recoveredValue166)).spr_u251E__u2046_((short[][])(recoveredValue167), (short[])(recoveredValue168));
                                 short[] recoveredValue170 = recoveredValue169;
                                 com.spire.presentation.packages.sprjvf recoveredValue171 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue172 = com.spire.presentation.packages.sproze.spr_u2339__u222C_((short[])(recoveredValue165), (int)(recoveredValue15));
                                 short[] recoveredValue173 = ((com.spire.presentation.packages.sprjvf)(recoveredValue171)).spr_u2514__u2046_((short[])(recoveredValue172), (short[])(recoveredValue170));
                                 short[] recoveredValue174 = recoveredValue173;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue174), (int)(0), (java.lang.Object)(recoveredValue61), (int)(0), (int)(recoveredValue15));
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue165), (int)(recoveredValue15), (java.lang.Object)(recoveredValue61), (int)(recoveredValue15), (int)(recoveredValue19));
                                 com.spire.presentation.packages.sprjvf recoveredValue175 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue176 = com.spire.presentation.packages.sproze.spr_u2339__u222C_((short[])(recoveredValue61), (int)(recoveredValue15));
                                 short[] recoveredValue177 = ((com.spire.presentation.packages.sprjvf)(recoveredValue175)).spr_u2514__u2046_((short[])(recoveredValue47), (short[])(recoveredValue176));
                                 short[] recoveredValue178 = recoveredValue177;
                                 com.spire.presentation.packages.sprjvf recoveredValue179 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue180 = ((com.spire.presentation.packages.sprjvf)(recoveredValue179)).spr_u251E__u2046_((short[][])(recoveredValue66), (short[])(recoveredValue178));
                                 short[] recoveredValue181 = recoveredValue180;
                                 com.spire.presentation.packages.sprjvf recoveredValue182 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue183 = ((com.spire.presentation.packages.sprjvf)(recoveredValue182)).spr_u251E__u2046_((short[][])(recoveredValue53), (short[])(recoveredValue181));
                                 short[] recoveredValue184 = recoveredValue183;
                                 int recoveredValue185 = 0;
                                 int recoveredValue186 = (int)(recoveredValue185);
                                 int recoveredValue187 = (int)(0);
                                 looprecoveredValue188: while (true) {
                                    if (recoveredValue187 >= recoveredValue19) {
                                       com.spire.presentation.packages.sprjvf recoveredValue189 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                       short[] recoveredValue190 = ((com.spire.presentation.packages.sprjvf)(recoveredValue189)).spr_u2514__u2046_((short[])(recoveredValue184), (short[])(recoveredValue51));
                                       short[] recoveredValue191 = recoveredValue190;
                                       com.spire.presentation.packages.sprjvf recoveredValue192 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                       short[] recoveredValue193 = ((com.spire.presentation.packages.sprjvf)(recoveredValue192)).spr_u2514__u2046_((short[])(recoveredValue191), (short[])(recoveredValue49));
                                       short[] recoveredValue194 = recoveredValue193;
                                       com.spire.presentation.packages.sprjvf recoveredValue195 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                       short[] recoveredValue196 = com.spire.presentation.packages.sproze.spr_u251E__u222C_((short[])(recoveredValue61), (int)(recoveredValue15), (int)(recoveredValue23));
                                       short[] recoveredValue197 = ((com.spire.presentation.packages.sprjvf)(recoveredValue195)).spr_u2514__u2046_((short[])(recoveredValue194), (short[])(recoveredValue196));
                                       short[] recoveredValue198 = recoveredValue197;
                                       int recoveredValue199 = 0;
                                       int recoveredValue200 = (int)(recoveredValue199);
                                       int recoveredValue201 = (int)(0);
                                       looprecoveredValue202: while (true) {
                                          if (recoveredValue201 >= recoveredValue15) {
                                             com.spire.presentation.packages.sprjvf recoveredValue203 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                             short[][] recoveredValue204 = ((com.spire.presentation.packages.sprjvf)(recoveredValue203)).spr_u252D__u2242_((short[][])(recoveredValue160), (short[][])(recoveredValue55));
                                             short[][] recoveredValue205 = recoveredValue204;
                                             com.spire.presentation.packages.sprjvf recoveredValue206 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                             int recoveredValue207 = recoveredValue82 + (1);
                                             short[] recoveredValue208 = ((com.spire.presentation.packages.sprjvf)(recoveredValue206)).spr_u2578__u2046_((short[][])(recoveredValue205), (short[])(recoveredValue198));
                                             short[] recoveredValue209 = recoveredValue208;
                                             short[] recoveredValue210 = (short[])(recoveredValue181);
                                             short[] recoveredValue211 = (short[])(recoveredValue209);
                                             int recoveredValue212 = (int)(recoveredValue207);
                                             short[] recoveredValue213 = (short[])(recoveredValue209);
                                             recoveredValue80 = recoveredValue210;
                                             recoveredValue81 = recoveredValue211;
                                             recoveredValue82 = recoveredValue212;
                                             recoveredValue83 = recoveredValue213;
                                             continue looprecoveredValue84;
                                          } else {
                                             int recoveredValue214 = 0;
                                             int recoveredValue215 = (int)(recoveredValue214);
                                             int recoveredValue216 = (int)(0);
                                             looprecoveredValue217: while (true) {
                                                if (recoveredValue216 >= recoveredValue19) {
                                                   int recoveredValue218 = recoveredValue200 + (1);
                                                   int recoveredValue219 = (int)(recoveredValue218);
                                                   int recoveredValue220 = (int)(recoveredValue218);
                                                   recoveredValue200 = recoveredValue219;
                                                   recoveredValue201 = recoveredValue220;
                                                   continue looprecoveredValue202;
                                                } else {
                                                   int recoveredValue221 = 0;
                                                   int recoveredValue222 = (int)(recoveredValue221);
                                                   int recoveredValue223 = (int)(0);
                                                   looprecoveredValue224: while (true) {
                                                      if (recoveredValue223 >= recoveredValue19) {
                                                         int recoveredValue225 = recoveredValue215 + (1);
                                                         int recoveredValue226 = (int)(recoveredValue225);
                                                         int recoveredValue227 = (int)(recoveredValue225);
                                                         recoveredValue215 = recoveredValue226;
                                                         recoveredValue216 = recoveredValue227;
                                                         continue looprecoveredValue217;
                                                      } else {
                                                         short[][][] recoveredValue228 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u201D_;
                                                         short[][] recoveredValue229 = recoveredValue228[recoveredValue215];
                                                         short[] recoveredValue230 = recoveredValue229[recoveredValue200];
                                                         short recoveredValue231 = recoveredValue230[recoveredValue222];
                                                         short recoveredValue232 = recoveredValue181[recoveredValue200];
                                                         short recoveredValue233 = com.spire.presentation.packages.sprszf.spr_u2545__u2046_((short)(recoveredValue231), (short)(recoveredValue232));
                                                         short recoveredValue234 = recoveredValue233;
                                                         short[] recoveredValue235 = recoveredValue160[recoveredValue215];
                                                         short[] recoveredValue236 = recoveredValue160[recoveredValue215];
                                                         short recoveredValue237 = recoveredValue236[recoveredValue222];
                                                         short recoveredValue238 = com.spire.presentation.packages.sprszf.spr_u2585__u2046_((short)(recoveredValue237), (short)(recoveredValue234));
                                                         int recoveredValue239 = recoveredValue222 + (1);
                                                         recoveredValue235[recoveredValue222] = recoveredValue238;
                                                         int recoveredValue240 = (int)(recoveredValue239);
                                                         int recoveredValue241 = (int)(recoveredValue239);
                                                         recoveredValue222 = recoveredValue240;
                                                         recoveredValue223 = recoveredValue241;
                                                         continue looprecoveredValue224;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprjvf recoveredValue242 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                       short[][][] recoveredValue243 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2031_;
                                       short[][] recoveredValue244 = recoveredValue243[recoveredValue186];
                                       short recoveredValue245 = ((com.spire.presentation.packages.sprjvf)(recoveredValue242)).spr_u201D__u2243_((short[][])(recoveredValue244), (short[])(recoveredValue181));
                                       int recoveredValue246 = recoveredValue186 + (1);
                                       recoveredValue51[recoveredValue186] = recoveredValue245;
                                       int recoveredValue247 = (int)(recoveredValue246);
                                       int recoveredValue248 = (int)(recoveredValue246);
                                       recoveredValue186 = recoveredValue247;
                                       recoveredValue187 = recoveredValue248;
                                       continue looprecoveredValue188;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue249 = 0;
                        int recoveredValue250 = (int)(recoveredValue249);
                        int recoveredValue251 = (int)(0);
                        looprecoveredValue252: while (true) {
                           if (recoveredValue251 >= recoveredValue19) {
                              int recoveredValue253 = recoveredValue75 + (1);
                              int recoveredValue254 = (int)(recoveredValue253);
                              int recoveredValue255 = (int)(recoveredValue253);
                              recoveredValue75 = recoveredValue254;
                              recoveredValue76 = recoveredValue255;
                              continue looprecoveredValue77;
                           } else {
                              com.spire.presentation.packages.sprjvf recoveredValue256 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                              short[][][] recoveredValue257 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2021_;
                              short[][] recoveredValue258 = recoveredValue257[recoveredValue250];
                              short recoveredValue259 = ((com.spire.presentation.packages.sprjvf)(recoveredValue256)).spr_u201D__u2243_((short[][])(recoveredValue258), (short[])(recoveredValue43));
                              recoveredValue49[recoveredValue250] = recoveredValue259;
                              int recoveredValue260 = 0;
                              int recoveredValue261 = (int)(recoveredValue260);
                              int recoveredValue262 = (int)(0);
                              looprecoveredValue263: while (true) {
                                 if (recoveredValue262 >= recoveredValue15) {
                                    int recoveredValue264 = 0;
                                    int recoveredValue265 = (int)(recoveredValue264);
                                    int recoveredValue266 = (int)(0);
                                    looprecoveredValue267: while (true) {
                                       if (recoveredValue266 >= recoveredValue19) {
                                          int recoveredValue268 = recoveredValue250 + (1);
                                          int recoveredValue269 = (int)(recoveredValue268);
                                          int recoveredValue270 = (int)(recoveredValue268);
                                          recoveredValue250 = recoveredValue269;
                                          recoveredValue251 = recoveredValue270;
                                          continue looprecoveredValue252;
                                       } else {
                                          short[][][] recoveredValue271 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2026_;
                                          short[][] recoveredValue272 = recoveredValue271[recoveredValue250];
                                          short[] recoveredValue273 = recoveredValue272[recoveredValue75];
                                          short recoveredValue274 = recoveredValue273[recoveredValue265];
                                          short recoveredValue275 = recoveredValue43[recoveredValue75];
                                          short recoveredValue276 = com.spire.presentation.packages.sprszf.spr_u2545__u2046_((short)(recoveredValue274), (short)(recoveredValue275));
                                          short recoveredValue277 = recoveredValue276;
                                          short[] recoveredValue278 = recoveredValue55[recoveredValue250];
                                          short[] recoveredValue279 = recoveredValue55[recoveredValue250];
                                          short recoveredValue280 = recoveredValue279[recoveredValue265];
                                          short recoveredValue281 = com.spire.presentation.packages.sprszf.spr_u2585__u2046_((short)(recoveredValue280), (short)(recoveredValue277));
                                          int recoveredValue282 = recoveredValue265 + (1);
                                          recoveredValue278[recoveredValue265] = recoveredValue281;
                                          int recoveredValue283 = (int)(recoveredValue282);
                                          int recoveredValue284 = (int)(recoveredValue282);
                                          recoveredValue265 = recoveredValue283;
                                          recoveredValue266 = recoveredValue284;
                                          continue looprecoveredValue267;
                                       }
                                    }
                                 } else {
                                    short[][][] recoveredValue285 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u00B6_;
                                    short[][] recoveredValue286 = recoveredValue285[recoveredValue250];
                                    short[] recoveredValue287 = recoveredValue286[recoveredValue75];
                                    short recoveredValue288 = recoveredValue287[recoveredValue261];
                                    short recoveredValue289 = recoveredValue43[recoveredValue75];
                                    short recoveredValue290 = com.spire.presentation.packages.sprszf.spr_u2545__u2046_((short)(recoveredValue288), (short)(recoveredValue289));
                                    short recoveredValue291 = recoveredValue290;
                                    short[] recoveredValue292 = recoveredValue53[recoveredValue250];
                                    short[] recoveredValue293 = recoveredValue53[recoveredValue250];
                                    short recoveredValue294 = recoveredValue293[recoveredValue261];
                                    short recoveredValue295 = com.spire.presentation.packages.sprszf.spr_u2585__u2046_((short)(recoveredValue294), (short)(recoveredValue291));
                                    int recoveredValue296 = recoveredValue261 + (1);
                                    recoveredValue292[recoveredValue261] = recoveredValue295;
                                    int recoveredValue297 = (int)(recoveredValue296);
                                    int recoveredValue298 = (int)(recoveredValue296);
                                    recoveredValue261 = recoveredValue297;
                                    recoveredValue262 = recoveredValue298;
                                    continue looprecoveredValue263;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprjvf recoveredValue299 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                  short[][][] recoveredValue300 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2022_;
                  short[][] recoveredValue301 = recoveredValue300[recoveredValue71];
                  short recoveredValue302 = ((com.spire.presentation.packages.sprjvf)(recoveredValue299)).spr_u201D__u2243_((short[][])(recoveredValue301), (short[])(recoveredValue43));
                  int recoveredValue303 = recoveredValue71 + (1);
                  recoveredValue47[recoveredValue71] = recoveredValue302;
                  int recoveredValue304 = (int)(recoveredValue303);
                  int recoveredValue305 = (int)(recoveredValue303);
                  recoveredValue71 = recoveredValue304;
                  recoveredValue72 = recoveredValue305;
                  continue looprecoveredValue73;
               }
            }
         } else {
            if (recoveredValue67 >= 65536) {
               int recoveredValue306 = 0;
               int recoveredValue307 = (int)(recoveredValue306);
               int recoveredValue308 = (int)(0);
               looprecoveredValue309: while (true) {
                  if (recoveredValue308 >= recoveredValue15) {
                     int recoveredValue310 = 0;
                     int recoveredValue311 = (int)(recoveredValue310);
                     int recoveredValue312 = (int)(0);
                     looprecoveredValue313: while (true) {
                        if (recoveredValue312 >= recoveredValue11) {
                           byte[] recoveredValue314 = new byte[recoveredValue23];
                           byte[] recoveredValue315 = recoveredValue314;
                           short[] recoveredValue316 = (short[])(recoveredValue63);
                           short[] recoveredValue317 = (short[])((short[])(recoveredValue64));
                           int recoveredValue318 = (int)(recoveredValue67);
                           short[] recoveredValue319 = (short[])((short[])(recoveredValue64));
                           looprecoveredValue320: while (true) {
                              if (recoveredValue319 != null) {
                                 short[] recoveredValue325;
                                 joinrecoveredValue321: {
                           if (recoveredValue317 != null) {
                                    recoveredValue325 = (short[])(recoveredValue317);
                                    break joinrecoveredValue321;
                                 } else {
                                    short[] recoveredValue323 = new short[recoveredValue19];
                                    recoveredValue325 = (short[])(recoveredValue323);
                                    break joinrecoveredValue321;
                                 }
                                 }
                                 short[] recoveredValue326 = recoveredValue325;
                                 com.spire.presentation.packages.sprjvf recoveredValue327 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[][] recoveredValue328 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u203C_;
                                 short[] recoveredValue329 = ((com.spire.presentation.packages.sprjvf)(recoveredValue327)).spr_u251E__u2046_((short[][])(recoveredValue328), (short[])(recoveredValue316));
                                 short[] recoveredValue330 = recoveredValue329;
                                 com.spire.presentation.packages.sprjvf recoveredValue331 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue332 = ((com.spire.presentation.packages.sprjvf)(recoveredValue331)).spr_u2514__u2046_((short[])(recoveredValue43), (short[])(recoveredValue330));
                                 short[] recoveredValue333 = recoveredValue332;
                                 com.spire.presentation.packages.sprjvf recoveredValue334 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[][] recoveredValue335 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2018_;
                                 short[] recoveredValue336 = ((com.spire.presentation.packages.sprjvf)(recoveredValue334)).spr_u251E__u2046_((short[][])(recoveredValue335), (short[])(recoveredValue326));
                                 short[] recoveredValue337 = recoveredValue336;
                                 com.spire.presentation.packages.sprjvf recoveredValue338 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue339 = ((com.spire.presentation.packages.sprjvf)(recoveredValue338)).spr_u2514__u2046_((short[])(recoveredValue333), (short[])(recoveredValue337));
                                 short[] recoveredValue340 = recoveredValue339;
                                 com.spire.presentation.packages.sprjvf recoveredValue341 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[][] recoveredValue342 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u201C_;
                                 short[] recoveredValue343 = ((com.spire.presentation.packages.sprjvf)(recoveredValue341)).spr_u251E__u2046_((short[][])(recoveredValue342), (short[])(recoveredValue326));
                                 short[] recoveredValue344 = recoveredValue343;
                                 com.spire.presentation.packages.sprjvf recoveredValue345 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[] recoveredValue346 = ((com.spire.presentation.packages.sprjvf)(recoveredValue345)).spr_u2514__u2046_((short[])(recoveredValue316), (short[])(recoveredValue344));
                                 short[] recoveredValue347 = recoveredValue346;
                                 short[] recoveredValue348 = com.spire.presentation.packages.sproze.spr_u2339__u222C_((short[])(recoveredValue340), (int)(recoveredValue27));
                                 short[] recoveredValue349 = recoveredValue348;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue347), (int)(0), (java.lang.Object)(recoveredValue349), (int)(recoveredValue11), (int)(recoveredValue15));
                                 int recoveredValue350 = (recoveredValue15 + recoveredValue11);
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue326), (int)(0), (java.lang.Object)(recoveredValue349), (int)(recoveredValue350), (int)(recoveredValue19));
                                 if (!(recoveredValue318 != 65536)) {
                                    java.lang.IllegalStateException recoveredValue354 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("{^oRbU.Da\u0010iU`U|QzU.CgW`QzE|U.\u001d.|Kc.^aD.Ca\\xQl\\k"))))));
                                    throw recoveredValue354;
                                 }
                                 byte[] recoveredValue355 = com.spire.presentation.packages.sprluf.spr_u2500__u2046_((short[])(recoveredValue349));
                                 byte[] recoveredValue356 = recoveredValue355;
                                 byte[] recoveredValue357 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue355), (byte[])(recoveredValue59));
                                 return (byte[])(recoveredValue357);
                              } else {
                                 if (recoveredValue318 >= 65536) {
                                    short[] recoveredValue362;
                                    joinrecoveredValue358: {
                              if (recoveredValue317 != null) {
                                       recoveredValue362 = (short[])(recoveredValue317);
                                       break joinrecoveredValue358;
                                    } else {
                                       short[] recoveredValue360 = new short[recoveredValue19];
                                       recoveredValue362 = (short[])(recoveredValue360);
                                       break joinrecoveredValue358;
                                    }
                                    }
                                    short[] recoveredValue363 = recoveredValue362;
                                    com.spire.presentation.packages.sprjvf recoveredValue364 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[][] recoveredValue365 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u203C_;
                                    short[] recoveredValue366 = ((com.spire.presentation.packages.sprjvf)(recoveredValue364)).spr_u251E__u2046_((short[][])(recoveredValue365), (short[])(recoveredValue316));
                                    short[] recoveredValue367 = recoveredValue366;
                                    com.spire.presentation.packages.sprjvf recoveredValue368 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[] recoveredValue369 = ((com.spire.presentation.packages.sprjvf)(recoveredValue368)).spr_u2514__u2046_((short[])(recoveredValue43), (short[])(recoveredValue367));
                                    short[] recoveredValue370 = recoveredValue369;
                                    com.spire.presentation.packages.sprjvf recoveredValue371 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[][] recoveredValue372 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2018_;
                                    short[] recoveredValue373 = ((com.spire.presentation.packages.sprjvf)(recoveredValue371)).spr_u251E__u2046_((short[][])(recoveredValue372), (short[])(recoveredValue363));
                                    short[] recoveredValue374 = recoveredValue373;
                                    com.spire.presentation.packages.sprjvf recoveredValue375 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[] recoveredValue376 = ((com.spire.presentation.packages.sprjvf)(recoveredValue375)).spr_u2514__u2046_((short[])(recoveredValue370), (short[])(recoveredValue374));
                                    short[] recoveredValue377 = recoveredValue376;
                                    com.spire.presentation.packages.sprjvf recoveredValue378 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[][] recoveredValue379 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u201C_;
                                    short[] recoveredValue380 = ((com.spire.presentation.packages.sprjvf)(recoveredValue378)).spr_u251E__u2046_((short[][])(recoveredValue379), (short[])(recoveredValue363));
                                    short[] recoveredValue381 = recoveredValue380;
                                    com.spire.presentation.packages.sprjvf recoveredValue382 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[] recoveredValue383 = ((com.spire.presentation.packages.sprjvf)(recoveredValue382)).spr_u2514__u2046_((short[])(recoveredValue316), (short[])(recoveredValue381));
                                    short[] recoveredValue384 = recoveredValue383;
                                    short[] recoveredValue385 = com.spire.presentation.packages.sproze.spr_u2339__u222C_((short[])(recoveredValue377), (int)(recoveredValue27));
                                    short[] recoveredValue386 = recoveredValue385;
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue384), (int)(0), (java.lang.Object)(recoveredValue386), (int)(recoveredValue11), (int)(recoveredValue15));
                                    int recoveredValue387 = (recoveredValue15 + recoveredValue11);
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue363), (int)(0), (java.lang.Object)(recoveredValue386), (int)(recoveredValue387), (int)(recoveredValue19));
                                    if (!(recoveredValue318 != 65536)) {
                                       java.lang.IllegalStateException recoveredValue391 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("{^oRbU.Da\u0010iU`U|QzU.CgW`QzE|U.\u001d.|Kc.^aD.Ca\\xQl\\k"))))));
                                       throw recoveredValue391;
                                    }
                                    byte[] recoveredValue392 = com.spire.presentation.packages.sprluf.spr_u2500__u2046_((short[])(recoveredValue386));
                                    byte[] recoveredValue393 = recoveredValue392;
                                    byte[] recoveredValue394 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue392), (byte[])(recoveredValue59));
                                    return (byte[])(recoveredValue394);
                                 } else {
                                    short[][] recoveredValue395 = new short[recoveredValue19][recoveredValue19];
                                    short[][] recoveredValue396 = recoveredValue395;
                                    java.security.SecureRandom recoveredValue397 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2018_;
                                    ((java.security.SecureRandom)(recoveredValue397)).nextBytes((byte[])(recoveredValue59));
                                    com.spire.presentation.packages.sprgf recoveredValue398 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u201D_;
                                    byte[] recoveredValue399 = com.spire.presentation.packages.sprluf.spr_u2157__u2242_((com.spire.presentation.packages.sprgf)(recoveredValue398), (byte[])(recoveredValue3), (byte[])(recoveredValue59), (byte[])(recoveredValue315));
                                    short[] recoveredValue400 = this.spr_u2247__u2042_((byte[])(recoveredValue399));
                                    short[] recoveredValue401 = recoveredValue400;
                                    com.spire.presentation.packages.sprjvf recoveredValue402 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[][] recoveredValue403 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u00A9_;
                                    short[] recoveredValue404 = com.spire.presentation.packages.sproze.spr_u251E__u222C_((short[])(recoveredValue401), (int)(recoveredValue15), (int)(recoveredValue23));
                                    short[] recoveredValue405 = ((com.spire.presentation.packages.sprjvf)(recoveredValue402)).spr_u251E__u2046_((short[][])(recoveredValue403), (short[])(recoveredValue404));
                                    short[] recoveredValue406 = recoveredValue405;
                                    com.spire.presentation.packages.sprjvf recoveredValue407 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[] recoveredValue408 = com.spire.presentation.packages.sproze.spr_u2339__u222C_((short[])(recoveredValue401), (int)(recoveredValue15));
                                    short[] recoveredValue409 = ((com.spire.presentation.packages.sprjvf)(recoveredValue407)).spr_u2514__u2046_((short[])(recoveredValue408), (short[])(recoveredValue406));
                                    short[] recoveredValue410 = recoveredValue409;
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue410), (int)(0), (java.lang.Object)(recoveredValue61), (int)(0), (int)(recoveredValue15));
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue401), (int)(recoveredValue15), (java.lang.Object)(recoveredValue61), (int)(recoveredValue15), (int)(recoveredValue19));
                                    com.spire.presentation.packages.sprjvf recoveredValue411 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[] recoveredValue412 = com.spire.presentation.packages.sproze.spr_u2339__u222C_((short[])(recoveredValue61), (int)(recoveredValue15));
                                    short[] recoveredValue413 = ((com.spire.presentation.packages.sprjvf)(recoveredValue411)).spr_u2514__u2046_((short[])(recoveredValue47), (short[])(recoveredValue412));
                                    short[] recoveredValue414 = recoveredValue413;
                                    com.spire.presentation.packages.sprjvf recoveredValue415 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[] recoveredValue416 = ((com.spire.presentation.packages.sprjvf)(recoveredValue415)).spr_u251E__u2046_((short[][])(recoveredValue66), (short[])(recoveredValue414));
                                    short[] recoveredValue417 = recoveredValue416;
                                    com.spire.presentation.packages.sprjvf recoveredValue418 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                    short[] recoveredValue419 = ((com.spire.presentation.packages.sprjvf)(recoveredValue418)).spr_u251E__u2046_((short[][])(recoveredValue53), (short[])(recoveredValue417));
                                    short[] recoveredValue420 = recoveredValue419;
                                    int recoveredValue421 = 0;
                                    int recoveredValue422 = (int)(recoveredValue421);
                                    int recoveredValue423 = (int)(0);
                                    looprecoveredValue424: while (true) {
                                       if (recoveredValue423 >= recoveredValue19) {
                                          com.spire.presentation.packages.sprjvf recoveredValue425 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                          short[] recoveredValue426 = ((com.spire.presentation.packages.sprjvf)(recoveredValue425)).spr_u2514__u2046_((short[])(recoveredValue420), (short[])(recoveredValue51));
                                          short[] recoveredValue427 = recoveredValue426;
                                          com.spire.presentation.packages.sprjvf recoveredValue428 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                          short[] recoveredValue429 = ((com.spire.presentation.packages.sprjvf)(recoveredValue428)).spr_u2514__u2046_((short[])(recoveredValue427), (short[])(recoveredValue49));
                                          short[] recoveredValue430 = recoveredValue429;
                                          com.spire.presentation.packages.sprjvf recoveredValue431 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                          short[] recoveredValue432 = com.spire.presentation.packages.sproze.spr_u251E__u222C_((short[])(recoveredValue61), (int)(recoveredValue15), (int)(recoveredValue23));
                                          short[] recoveredValue433 = ((com.spire.presentation.packages.sprjvf)(recoveredValue431)).spr_u2514__u2046_((short[])(recoveredValue430), (short[])(recoveredValue432));
                                          short[] recoveredValue434 = recoveredValue433;
                                          int recoveredValue435 = 0;
                                          int recoveredValue436 = (int)(recoveredValue435);
                                          int recoveredValue437 = (int)(0);
                                          looprecoveredValue438: while (true) {
                                             if (recoveredValue437 >= recoveredValue15) {
                                                com.spire.presentation.packages.sprjvf recoveredValue439 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                                short[][] recoveredValue440 = ((com.spire.presentation.packages.sprjvf)(recoveredValue439)).spr_u252D__u2242_((short[][])(recoveredValue396), (short[][])(recoveredValue55));
                                                short[][] recoveredValue441 = recoveredValue440;
                                                com.spire.presentation.packages.sprjvf recoveredValue442 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                                int recoveredValue443 = recoveredValue318 + (1);
                                                short[] recoveredValue444 = ((com.spire.presentation.packages.sprjvf)(recoveredValue442)).spr_u2578__u2046_((short[][])(recoveredValue441), (short[])(recoveredValue434));
                                                short[] recoveredValue445 = recoveredValue444;
                                                short[] recoveredValue446 = (short[])(recoveredValue417);
                                                short[] recoveredValue447 = (short[])(recoveredValue445);
                                                int recoveredValue448 = (int)(recoveredValue443);
                                                short[] recoveredValue449 = (short[])(recoveredValue445);
                                                recoveredValue316 = recoveredValue446;
                                                recoveredValue317 = recoveredValue447;
                                                recoveredValue318 = recoveredValue448;
                                                recoveredValue319 = recoveredValue449;
                                                continue looprecoveredValue320;
                                             } else {
                                                int recoveredValue450 = 0;
                                                int recoveredValue451 = (int)(recoveredValue450);
                                                int recoveredValue452 = (int)(0);
                                                looprecoveredValue453: while (true) {
                                                   if (recoveredValue452 >= recoveredValue19) {
                                                      int recoveredValue454 = recoveredValue436 + (1);
                                                      int recoveredValue455 = (int)(recoveredValue454);
                                                      int recoveredValue456 = (int)(recoveredValue454);
                                                      recoveredValue436 = recoveredValue455;
                                                      recoveredValue437 = recoveredValue456;
                                                      continue looprecoveredValue438;
                                                   } else {
                                                      int recoveredValue457 = 0;
                                                      int recoveredValue458 = (int)(recoveredValue457);
                                                      int recoveredValue459 = (int)(0);
                                                      looprecoveredValue460: while (true) {
                                                         if (recoveredValue459 >= recoveredValue19) {
                                                            int recoveredValue461 = recoveredValue451 + (1);
                                                            int recoveredValue462 = (int)(recoveredValue461);
                                                            int recoveredValue463 = (int)(recoveredValue461);
                                                            recoveredValue451 = recoveredValue462;
                                                            recoveredValue452 = recoveredValue463;
                                                            continue looprecoveredValue453;
                                                         } else {
                                                            short[][][] recoveredValue464 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u201D_;
                                                            short[][] recoveredValue465 = recoveredValue464[recoveredValue451];
                                                            short[] recoveredValue466 = recoveredValue465[recoveredValue436];
                                                            short recoveredValue467 = recoveredValue466[recoveredValue458];
                                                            short recoveredValue468 = recoveredValue417[recoveredValue436];
                                                            short recoveredValue469 = com.spire.presentation.packages.sprszf.spr_u2545__u2046_((short)(recoveredValue467), (short)(recoveredValue468));
                                                            short recoveredValue470 = recoveredValue469;
                                                            short[] recoveredValue471 = recoveredValue396[recoveredValue451];
                                                            short[] recoveredValue472 = recoveredValue396[recoveredValue451];
                                                            short recoveredValue473 = recoveredValue472[recoveredValue458];
                                                            short recoveredValue474 = com.spire.presentation.packages.sprszf.spr_u2585__u2046_((short)(recoveredValue473), (short)(recoveredValue470));
                                                            int recoveredValue475 = recoveredValue458 + (1);
                                                            recoveredValue471[recoveredValue458] = recoveredValue474;
                                                            int recoveredValue476 = (int)(recoveredValue475);
                                                            int recoveredValue477 = (int)(recoveredValue475);
                                                            recoveredValue458 = recoveredValue476;
                                                            recoveredValue459 = recoveredValue477;
                                                            continue looprecoveredValue460;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprjvf recoveredValue478 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                          short[][][] recoveredValue479 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2031_;
                                          short[][] recoveredValue480 = recoveredValue479[recoveredValue422];
                                          short recoveredValue481 = ((com.spire.presentation.packages.sprjvf)(recoveredValue478)).spr_u201D__u2243_((short[][])(recoveredValue480), (short[])(recoveredValue417));
                                          int recoveredValue482 = recoveredValue422 + (1);
                                          recoveredValue51[recoveredValue422] = recoveredValue481;
                                          int recoveredValue483 = (int)(recoveredValue482);
                                          int recoveredValue484 = (int)(recoveredValue482);
                                          recoveredValue422 = recoveredValue483;
                                          recoveredValue423 = recoveredValue484;
                                          continue looprecoveredValue424;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue485 = 0;
                           int recoveredValue486 = (int)(recoveredValue485);
                           int recoveredValue487 = (int)(0);
                           looprecoveredValue488: while (true) {
                              if (recoveredValue487 >= recoveredValue19) {
                                 int recoveredValue489 = recoveredValue311 + (1);
                                 int recoveredValue490 = (int)(recoveredValue489);
                                 int recoveredValue491 = (int)(recoveredValue489);
                                 recoveredValue311 = recoveredValue490;
                                 recoveredValue312 = recoveredValue491;
                                 continue looprecoveredValue313;
                              } else {
                                 com.spire.presentation.packages.sprjvf recoveredValue492 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                                 short[][][] recoveredValue493 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2021_;
                                 short[][] recoveredValue494 = recoveredValue493[recoveredValue486];
                                 short recoveredValue495 = ((com.spire.presentation.packages.sprjvf)(recoveredValue492)).spr_u201D__u2243_((short[][])(recoveredValue494), (short[])(recoveredValue43));
                                 recoveredValue49[recoveredValue486] = recoveredValue495;
                                 int recoveredValue496 = 0;
                                 int recoveredValue497 = (int)(recoveredValue496);
                                 int recoveredValue498 = (int)(0);
                                 looprecoveredValue499: while (true) {
                                    if (recoveredValue498 >= recoveredValue15) {
                                       int recoveredValue500 = 0;
                                       int recoveredValue501 = (int)(recoveredValue500);
                                       int recoveredValue502 = (int)(0);
                                       looprecoveredValue503: while (true) {
                                          if (recoveredValue502 >= recoveredValue19) {
                                             int recoveredValue504 = recoveredValue486 + (1);
                                             int recoveredValue505 = (int)(recoveredValue504);
                                             int recoveredValue506 = (int)(recoveredValue504);
                                             recoveredValue486 = recoveredValue505;
                                             recoveredValue487 = recoveredValue506;
                                             continue looprecoveredValue488;
                                          } else {
                                             short[][][] recoveredValue507 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2026_;
                                             short[][] recoveredValue508 = recoveredValue507[recoveredValue486];
                                             short[] recoveredValue509 = recoveredValue508[recoveredValue311];
                                             short recoveredValue510 = recoveredValue509[recoveredValue501];
                                             short recoveredValue511 = recoveredValue43[recoveredValue311];
                                             short recoveredValue512 = com.spire.presentation.packages.sprszf.spr_u2545__u2046_((short)(recoveredValue510), (short)(recoveredValue511));
                                             short recoveredValue513 = recoveredValue512;
                                             short[] recoveredValue514 = recoveredValue55[recoveredValue486];
                                             short[] recoveredValue515 = recoveredValue55[recoveredValue486];
                                             short recoveredValue516 = recoveredValue515[recoveredValue501];
                                             short recoveredValue517 = com.spire.presentation.packages.sprszf.spr_u2585__u2046_((short)(recoveredValue516), (short)(recoveredValue513));
                                             int recoveredValue518 = recoveredValue501 + (1);
                                             recoveredValue514[recoveredValue501] = recoveredValue517;
                                             int recoveredValue519 = (int)(recoveredValue518);
                                             int recoveredValue520 = (int)(recoveredValue518);
                                             recoveredValue501 = recoveredValue519;
                                             recoveredValue502 = recoveredValue520;
                                             continue looprecoveredValue503;
                                          }
                                       }
                                    } else {
                                       short[][][] recoveredValue521 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u00B6_;
                                       short[][] recoveredValue522 = recoveredValue521[recoveredValue486];
                                       short[] recoveredValue523 = recoveredValue522[recoveredValue311];
                                       short recoveredValue524 = recoveredValue523[recoveredValue497];
                                       short recoveredValue525 = recoveredValue43[recoveredValue311];
                                       short recoveredValue526 = com.spire.presentation.packages.sprszf.spr_u2545__u2046_((short)(recoveredValue524), (short)(recoveredValue525));
                                       short recoveredValue527 = recoveredValue526;
                                       short[] recoveredValue528 = recoveredValue53[recoveredValue486];
                                       short[] recoveredValue529 = recoveredValue53[recoveredValue486];
                                       short recoveredValue530 = recoveredValue529[recoveredValue497];
                                       short recoveredValue531 = com.spire.presentation.packages.sprszf.spr_u2585__u2046_((short)(recoveredValue530), (short)(recoveredValue527));
                                       int recoveredValue532 = recoveredValue497 + (1);
                                       recoveredValue528[recoveredValue497] = recoveredValue531;
                                       int recoveredValue533 = (int)(recoveredValue532);
                                       int recoveredValue534 = (int)(recoveredValue532);
                                       recoveredValue497 = recoveredValue533;
                                       recoveredValue498 = recoveredValue534;
                                       continue looprecoveredValue499;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprjvf recoveredValue535 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                     short[][][] recoveredValue536 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2022_;
                     short[][] recoveredValue537 = recoveredValue536[recoveredValue307];
                     short recoveredValue538 = ((com.spire.presentation.packages.sprjvf)(recoveredValue535)).spr_u201D__u2243_((short[][])(recoveredValue537), (short[])(recoveredValue43));
                     int recoveredValue539 = recoveredValue307 + (1);
                     recoveredValue47[recoveredValue307] = recoveredValue538;
                     int recoveredValue540 = (int)(recoveredValue539);
                     int recoveredValue541 = (int)(recoveredValue539);
                     recoveredValue307 = recoveredValue540;
                     recoveredValue308 = recoveredValue541;
                     continue looprecoveredValue309;
                  }
               }
            } else {
               byte[] recoveredValue542 = new byte[recoveredValue11];
               byte[] recoveredValue543 = recoveredValue542;
               java.security.SecureRandom recoveredValue544 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2018_;
               ((java.security.SecureRandom)(recoveredValue544)).nextBytes((byte[])(recoveredValue543));
               int recoveredValue545 = 0;
               int recoveredValue546 = (int)(recoveredValue545);
               int recoveredValue547 = (int)(0);
               looprecoveredValue548: while (true) {
                  if (recoveredValue547 >= recoveredValue11) {
                     short[][] recoveredValue549 = new short[recoveredValue15][recoveredValue15];
                     short[][] recoveredValue550 = recoveredValue549;
                     int recoveredValue551 = 0;
                     int recoveredValue552 = (int)(recoveredValue551);
                     int recoveredValue553 = (int)(0);
                     looprecoveredValue554: while (true) {
                        if (recoveredValue553 >= recoveredValue11) {
                           com.spire.presentation.packages.sprjvf recoveredValue555 = ((com.spire.presentation.packages.sprdzf)(this)).spr_u2026_;
                           int recoveredValue556 = recoveredValue67 + (1);
                           short[][] recoveredValue557 = ((com.spire.presentation.packages.sprjvf)(recoveredValue555)).spr_u201D__u2042_((short[][])(recoveredValue550));
                           short[][] recoveredValue558 = recoveredValue557;
                           short[][] recoveredValue559 = (short[][])(recoveredValue558);
                           int recoveredValue560 = (int)(recoveredValue556);
                           short[][] recoveredValue561 = (short[][])(recoveredValue558);
                           recoveredValue66 = recoveredValue559;
                           recoveredValue67 = recoveredValue560;
                           recoveredValue68 = recoveredValue561;
                           continue looprecoveredValue69;
                        } else {
                           int recoveredValue562 = 0;
                           int recoveredValue563 = (int)(recoveredValue562);
                           int recoveredValue564 = (int)(0);
                           looprecoveredValue565: while (true) {
                              if (recoveredValue564 >= recoveredValue15) {
                                 int recoveredValue566 = recoveredValue552 + (1);
                                 int recoveredValue567 = (int)(recoveredValue566);
                                 int recoveredValue568 = (int)(recoveredValue566);
                                 recoveredValue552 = recoveredValue567;
                                 recoveredValue553 = recoveredValue568;
                                 continue looprecoveredValue554;
                              } else {
                                 int recoveredValue569 = 0;
                                 int recoveredValue570 = (int)(recoveredValue569);
                                 int recoveredValue571 = (int)(0);
                                 looprecoveredValue572: while (true) {
                                    if (recoveredValue571 >= recoveredValue15) {
                                       int recoveredValue573 = recoveredValue563 + (1);
                                       int recoveredValue574 = (int)(recoveredValue573);
                                       int recoveredValue575 = (int)(recoveredValue573);
                                       recoveredValue563 = recoveredValue574;
                                       recoveredValue564 = recoveredValue575;
                                       continue looprecoveredValue565;
                                    } else {
                                       short[][][] recoveredValue576 = ((com.spire.presentation.packages.sprozf)(recoveredValue30)).spr_u2122_;
                                       short[][] recoveredValue577 = recoveredValue576[recoveredValue563];
                                       short[] recoveredValue578 = recoveredValue577[recoveredValue552];
                                       short recoveredValue579 = recoveredValue578[recoveredValue570];
                                       short recoveredValue580 = recoveredValue43[recoveredValue552];
                                       short recoveredValue581 = com.spire.presentation.packages.sprszf.spr_u2545__u2046_((short)(recoveredValue579), (short)(recoveredValue580));
                                       short recoveredValue582 = recoveredValue581;
                                       short[] recoveredValue583 = recoveredValue550[recoveredValue563];
                                       short[] recoveredValue584 = recoveredValue550[recoveredValue563];
                                       short recoveredValue585 = recoveredValue584[recoveredValue570];
                                       short recoveredValue586 = com.spire.presentation.packages.sprszf.spr_u2585__u2046_((short)(recoveredValue585), (short)(recoveredValue582));
                                       int recoveredValue587 = recoveredValue570 + (1);
                                       recoveredValue583[recoveredValue570] = recoveredValue586;
                                       int recoveredValue588 = (int)(recoveredValue587);
                                       int recoveredValue589 = (int)(recoveredValue587);
                                       recoveredValue570 = recoveredValue588;
                                       recoveredValue571 = recoveredValue589;
                                       continue looprecoveredValue572;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     byte recoveredValue590 = recoveredValue543[recoveredValue546];
                     int recoveredValue591 = (recoveredValue590 & 255);
                     short recoveredValue592 = (short)(recoveredValue591);
                     int recoveredValue593 = recoveredValue546 + (1);
                     recoveredValue43[recoveredValue546] = recoveredValue592;
                     int recoveredValue594 = (int)(recoveredValue593);
                     int recoveredValue595 = (int)(recoveredValue593);
                     recoveredValue546 = recoveredValue594;
                     recoveredValue547 = recoveredValue595;
                     continue looprecoveredValue548;
                  }
               }
            }
         }
      }
   }
}
