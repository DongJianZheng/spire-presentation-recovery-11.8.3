package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprvxc {
   public static byte[] spr_u2046__u2023_(com.spire.presentation.packages.sprsc arg0, com.spire.presentation.packages.sprmtc arg1, byte[] arg2) {
      com.spire.presentation.packages.sprpxc recoveredValue0 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u2593_();
      com.spire.presentation.packages.sprpxc recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      byte[] recoveredValue3 = new byte[48];
      byte[] recoveredValue4 = recoveredValue3;
      java.security.SecureRandom recoveredValue5 = ((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C6__uFEFF__u2014_();
      ((java.security.SecureRandom)(recoveredValue5)).nextBytes((byte[])(recoveredValue4));
      byte[] recoveredValue6 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(recoveredValue4));
      byte[] recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = (byte[])(recoveredValue7);
      byte[] recoveredValue100;
      com.spire.presentation.packages.sprpmd recoveredValue101;
      tryExitrecoveredValue9: {
try {
         com.spire.presentation.packages.sprpmd recoveredValue13 = new com.spire.presentation.packages.sprpmd((com.spire.presentation.packages.sprh)((new com.spire.presentation.packages.sprrcd())), (byte[])(recoveredValue4));
         com.spire.presentation.packages.sprpmd recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.spraed recoveredValue17 = new com.spire.presentation.packages.spraed((com.spire.presentation.packages.sprt)(arg1), (java.security.SecureRandom)((((com.spire.presentation.packages.sprsc)(arg0)).spr_u21C6__uFEFF__u2014_())));
         ((com.spire.presentation.packages.sprpmd)(recoveredValue14)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue17));
         int recoveredValue18 = arg2.length;
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprpmd)(recoveredValue14)).spr_u250A_((byte[])(arg2), (int)(0), (int)(recoveredValue18));
         byte[] recoveredValue20 = recoveredValue19;
         recoveredValue8 = (byte[])(recoveredValue20);
         recoveredValue100 = (byte[])(recoveredValue20);
recoveredValue101 = (com.spire.presentation.packages.sprpmd)(recoveredValue14);
         break tryExitrecoveredValue9;
      } catch (java.lang.Exception recoveredValue22) {
         byte[] recoveredValue23 = recoveredValue8;
         if (recoveredValue2 == 0) {
            int recoveredValue24 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u2476__uFE34_();
            byte recoveredValue25 = recoveredValue23[0];
            int recoveredValue26 = (recoveredValue25 & 255);
            int recoveredValue27 = (recoveredValue24 ^ recoveredValue26);
            int recoveredValue28 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u25A2__uFE34_();
            byte recoveredValue29 = recoveredValue23[1];
            int recoveredValue30 = (recoveredValue29 & 255);
            int recoveredValue31 = (recoveredValue28 ^ recoveredValue30);
            int recoveredValue32 = (recoveredValue27 | recoveredValue31);
            int recoveredValue33 = recoveredValue32;
            int recoveredValue34 = (recoveredValue32 >> 1);
            int recoveredValue35 = (recoveredValue32 | recoveredValue34);
            int recoveredValue36 = recoveredValue35;
            int recoveredValue37 = (recoveredValue35 >> 2);
            int recoveredValue38 = (recoveredValue35 | recoveredValue37);
            int recoveredValue39 = recoveredValue38;
            int recoveredValue40 = (recoveredValue38 >> 4);
            int recoveredValue41 = (recoveredValue38 | recoveredValue40);
            int recoveredValue42 = recoveredValue41;
            int recoveredValue43 = (recoveredValue41 & 1);
            int recoveredValue44 = (recoveredValue43 - 1);
            int recoveredValue45 = (recoveredValue44 ^ -1);
            int recoveredValue46 = recoveredValue45;
            int recoveredValue47 = 0;
            int recoveredValue48 = (int)(recoveredValue47);
            int recoveredValue49 = (int)(0);
            looprecoveredValue50: while (true) {
               if (recoveredValue49 >= 48) {
                  return (byte[])(recoveredValue23);
               } else {
                  byte recoveredValue51 = recoveredValue23[recoveredValue48];
                  int recoveredValue52 = (recoveredValue46 ^ -1);
                  int recoveredValue53 = (recoveredValue51 & recoveredValue52);
                  byte recoveredValue54 = recoveredValue4[recoveredValue48];
                  int recoveredValue55 = (recoveredValue54 & recoveredValue46);
                  int recoveredValue56 = (recoveredValue53 | recoveredValue55);
                  byte recoveredValue57 = (byte)(recoveredValue56);
                  int recoveredValue58 = recoveredValue48 + (1);
                  recoveredValue23[recoveredValue48] = recoveredValue57;
                  int recoveredValue59 = (int)(recoveredValue58);
                  int recoveredValue60 = (int)(recoveredValue58);
                  recoveredValue48 = recoveredValue59;
                  recoveredValue49 = recoveredValue60;
                  continue looprecoveredValue50;
               }
            }
         } else {
            com.spire.presentation.packages.sprpxc recoveredValue61 = com.spire.presentation.packages.sprpxc.spr_u2018_;
            boolean recoveredValue62 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u2514__uFE3B_((com.spire.presentation.packages.sprpxc)(recoveredValue61));
            if (!((recoveredValue62 ? 1 : 0) == 0)) {
               return (byte[])(recoveredValue23);
            }
            int recoveredValue63 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u2476__uFE34_();
            byte recoveredValue64 = recoveredValue23[0];
            int recoveredValue65 = (recoveredValue64 & 255);
            int recoveredValue66 = (recoveredValue63 ^ recoveredValue65);
            int recoveredValue67 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u25A2__uFE34_();
            byte recoveredValue68 = recoveredValue23[1];
            int recoveredValue69 = (recoveredValue68 & 255);
            int recoveredValue70 = (recoveredValue67 ^ recoveredValue69);
            int recoveredValue71 = (recoveredValue66 | recoveredValue70);
            int recoveredValue72 = recoveredValue71;
            int recoveredValue73 = (recoveredValue71 >> 1);
            int recoveredValue74 = (recoveredValue71 | recoveredValue73);
            int recoveredValue75 = recoveredValue74;
            int recoveredValue76 = (recoveredValue74 >> 2);
            int recoveredValue77 = (recoveredValue74 | recoveredValue76);
            int recoveredValue78 = recoveredValue77;
            int recoveredValue79 = (recoveredValue77 >> 4);
            int recoveredValue80 = (recoveredValue77 | recoveredValue79);
            int recoveredValue81 = recoveredValue80;
            int recoveredValue82 = (recoveredValue80 & 1);
            int recoveredValue83 = (recoveredValue82 - 1);
            int recoveredValue84 = (recoveredValue83 ^ -1);
            int recoveredValue85 = recoveredValue84;
            int recoveredValue86 = 0;
            int recoveredValue87 = (int)(recoveredValue86);
            int recoveredValue88 = (int)(0);
            looprecoveredValue89: while (true) {
               if (recoveredValue88 >= 48) {
                  return (byte[])(recoveredValue23);
               } else {
                  byte recoveredValue90 = recoveredValue23[recoveredValue87];
                  int recoveredValue91 = (recoveredValue85 ^ -1);
                  int recoveredValue92 = (recoveredValue90 & recoveredValue91);
                  byte recoveredValue93 = recoveredValue4[recoveredValue87];
                  int recoveredValue94 = (recoveredValue93 & recoveredValue85);
                  int recoveredValue95 = (recoveredValue92 | recoveredValue94);
                  byte recoveredValue96 = (byte)(recoveredValue95);
                  int recoveredValue97 = recoveredValue87 + (1);
                  recoveredValue23[recoveredValue87] = recoveredValue96;
                  int recoveredValue98 = (int)(recoveredValue97);
                  int recoveredValue99 = (int)(recoveredValue97);
                  recoveredValue87 = recoveredValue98;
                  recoveredValue88 = recoveredValue99;
                  continue looprecoveredValue89;
               }
            }
         }
      }
      }
      if (recoveredValue2 == 0) {
         int recoveredValue102 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u2476__uFE34_();
         byte recoveredValue103 = recoveredValue100[0];
         int recoveredValue104 = (recoveredValue103 & 255);
         int recoveredValue105 = (recoveredValue102 ^ recoveredValue104);
         int recoveredValue106 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u25A2__uFE34_();
         byte recoveredValue107 = recoveredValue100[1];
         int recoveredValue108 = (recoveredValue107 & 255);
         int recoveredValue109 = (recoveredValue106 ^ recoveredValue108);
         int recoveredValue110 = (recoveredValue105 | recoveredValue109);
         int recoveredValue111 = recoveredValue110;
         int recoveredValue112 = (recoveredValue110 >> 1);
         int recoveredValue113 = (recoveredValue110 | recoveredValue112);
         int recoveredValue114 = recoveredValue113;
         int recoveredValue115 = (recoveredValue113 >> 2);
         int recoveredValue116 = (recoveredValue113 | recoveredValue115);
         int recoveredValue117 = recoveredValue116;
         int recoveredValue118 = (recoveredValue116 >> 4);
         int recoveredValue119 = (recoveredValue116 | recoveredValue118);
         int recoveredValue120 = recoveredValue119;
         int recoveredValue121 = (recoveredValue119 & 1);
         int recoveredValue122 = (recoveredValue121 - 1);
         int recoveredValue123 = (recoveredValue122 ^ -1);
         int recoveredValue124 = recoveredValue123;
         int recoveredValue125 = 0;
         int recoveredValue126 = (int)(recoveredValue125);
         int recoveredValue127 = (int)(0);
         looprecoveredValue128: while (true) {
            if (recoveredValue127 >= 48) {
               return (byte[])(recoveredValue100);
            } else {
               byte recoveredValue129 = recoveredValue100[recoveredValue126];
               int recoveredValue130 = (recoveredValue124 ^ -1);
               int recoveredValue131 = (recoveredValue129 & recoveredValue130);
               byte recoveredValue132 = recoveredValue4[recoveredValue126];
               int recoveredValue133 = (recoveredValue132 & recoveredValue124);
               int recoveredValue134 = (recoveredValue131 | recoveredValue133);
               byte recoveredValue135 = (byte)(recoveredValue134);
               int recoveredValue136 = recoveredValue126 + (1);
               recoveredValue100[recoveredValue126] = recoveredValue135;
               int recoveredValue137 = (int)(recoveredValue136);
               int recoveredValue138 = (int)(recoveredValue136);
               recoveredValue126 = recoveredValue137;
               recoveredValue127 = recoveredValue138;
               continue looprecoveredValue128;
            }
         }
      } else {
         com.spire.presentation.packages.sprpxc recoveredValue139 = com.spire.presentation.packages.sprpxc.spr_u2018_;
         boolean recoveredValue140 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u2514__uFE3B_((com.spire.presentation.packages.sprpxc)(recoveredValue139));
         if (!((recoveredValue140 ? 1 : 0) == 0)) {
            return (byte[])(recoveredValue100);
         }
         int recoveredValue141 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u2476__uFE34_();
         byte recoveredValue142 = recoveredValue100[0];
         int recoveredValue143 = (recoveredValue142 & 255);
         int recoveredValue144 = (recoveredValue141 ^ recoveredValue143);
         int recoveredValue145 = ((com.spire.presentation.packages.sprpxc)(recoveredValue1)).spr_u25A2__uFE34_();
         byte recoveredValue146 = recoveredValue100[1];
         int recoveredValue147 = (recoveredValue146 & 255);
         int recoveredValue148 = (recoveredValue145 ^ recoveredValue147);
         int recoveredValue149 = (recoveredValue144 | recoveredValue148);
         int recoveredValue150 = recoveredValue149;
         int recoveredValue151 = (recoveredValue149 >> 1);
         int recoveredValue152 = (recoveredValue149 | recoveredValue151);
         int recoveredValue153 = recoveredValue152;
         int recoveredValue154 = (recoveredValue152 >> 2);
         int recoveredValue155 = (recoveredValue152 | recoveredValue154);
         int recoveredValue156 = recoveredValue155;
         int recoveredValue157 = (recoveredValue155 >> 4);
         int recoveredValue158 = (recoveredValue155 | recoveredValue157);
         int recoveredValue159 = recoveredValue158;
         int recoveredValue160 = (recoveredValue158 & 1);
         int recoveredValue161 = (recoveredValue160 - 1);
         int recoveredValue162 = (recoveredValue161 ^ -1);
         int recoveredValue163 = recoveredValue162;
         int recoveredValue164 = 0;
         int recoveredValue165 = (int)(recoveredValue164);
         int recoveredValue166 = (int)(0);
         looprecoveredValue167: while (true) {
            if (recoveredValue166 >= 48) {
               return (byte[])(recoveredValue100);
            } else {
               byte recoveredValue168 = recoveredValue100[recoveredValue165];
               int recoveredValue169 = (recoveredValue163 ^ -1);
               int recoveredValue170 = (recoveredValue168 & recoveredValue169);
               byte recoveredValue171 = recoveredValue4[recoveredValue165];
               int recoveredValue172 = (recoveredValue171 & recoveredValue163);
               int recoveredValue173 = (recoveredValue170 | recoveredValue172);
               byte recoveredValue174 = (byte)(recoveredValue173);
               int recoveredValue175 = recoveredValue165 + (1);
               recoveredValue100[recoveredValue165] = recoveredValue174;
               int recoveredValue176 = (int)(recoveredValue175);
               int recoveredValue177 = (int)(recoveredValue175);
               recoveredValue165 = recoveredValue176;
               recoveredValue166 = recoveredValue177;
               continue looprecoveredValue167;
            }
         }
      }
   }

   public static byte[] spr_u251D__u2023_/* $VF was: spr┝‣ */(sprsc sprsc, sprmtc sprmtc, OutputStream outputstream) throws IOException {
      byte[] abyte2 = new byte[48];
      boolean flag = true;
      byte[] abyte = abyte2;
      sprsc.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */().nextBytes(abyte);
      sprzsc.spr_uFEFF__u2014__u2023_/* $VF was: spr﻿—‣ */(sprsc.spr_u2593_/* $VF was: spr▓ */(), abyte, 0);
      sprpmd sprpmdx;
      sprpmd sprpmdx__local75_14 = sprpmdx = new sprpmd(new sprrcd());
      boolean flag1 = true;
      sprpmdx__local75_14.spr_u2510_/* $VF was: spr┐ */(true, new spraed(sprmtc, sprsc.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */()));

      try {
         byte[] abyte1 = sprpmdx__local75_14.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         if (sprzsc.spr_u25A9__u2023_/* $VF was: spr▩‣ */(sprsc)) {
            outputstream.write(abyte1);
         } else {
            sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(abyte1, outputstream);
         }

         return abyte;
      } catch (sprpjd sprpjd) {
         throw new spryad((short)80);
      }
   }

   /** @deprecated */
   public static byte[] spr_u2122__u2022_/* $VF was: spr™• */(sprsc sprsc, sprxf sprxf, byte[] abyte) throws IOException {
      return sprxf.spr_u2440__uFEFF__u2014_/* $VF was: spr⑀﻿— */(abyte);
   }
}
