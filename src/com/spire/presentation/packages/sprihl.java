package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;

public class sprihl {
   public sprbj spr_u2122_;
   public sprjs spr_u2021_;
   public byte[] spr_u2022_;
   public sprtrk spr_u00AE_;
   private sprpyk spr_u00A9_;
   private byte[] spr_u2019_;
   public byte[] spr_u00B6_;
   public spruy spr_u201C_;
   public spraq spr_u2018_;
   public byte[] spr_u2020_;
   public boolean spr_u2026_;
   private sprrs spr_u203C_;
   public sprbj spr_u201D_;
   public sprirk spr_u2031_;

   public byte[] spr_u2543__u2449_/* $VF was: spr╃⑉ */(byte[] abyte) {
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      if (abyte != null) {
         sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(abyte.length * 8L, abyte1, 0);
      }

      return abyte1;
   }

   public sprihl(spruy spruy, sprjs sprjs, spraq spraq, byte[] abyte, sprirk sprirk) {
      this.spr_u201C_ = spruy;
      this.spr_u2021_ = sprjs;
      this.spr_u2018_ = spraq;
      byte[] abyte1 = new byte[spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u00B6_ = abyte1;
      this.spr_u2020_ = abyte;
      this.spr_u2031_ = sprirk;
   }

   public sprihl(spruy spruy, sprjs sprjs, spraq spraq, byte[] abyte) {
      this.spr_u201C_ = spruy;
      this.spr_u2021_ = sprjs;
      this.spr_u2018_ = spraq;
      byte[] abyte1 = new byte[spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u00B6_ = abyte1;
      this.spr_u2020_ = abyte;
      this.spr_u2031_ = null;
   }

   public void spr_u246B__u2449_/* $VF was: spr⑫⑉ */(spryye spryye, sprbj sprbj, sprrs sprrs) {
      this.spr_u2026_ = false;
      this.spr_u2122_ = spryye;
      this.spr_u203C_ = sprrs;
      this.spr_u25A9__u2449_/* $VF was: spr▩⑉ */(sprbj);
   }

   public void spr_u2521__u244A_/* $VF was: spr┡⑊ */(spryye spryye, sprbj sprbj, sprpyk sprpyk) {
      this.spr_u2026_ = true;
      this.spr_u201D_ = spryye;
      this.spr_u00A9_ = sprpyk;
      this.spr_u25A9__u2449_/* $VF was: spr▩⑉ */(sprbj);
   }

   public spraq spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2018_;
   }

   public sprirk spr_u2531_/* $VF was: spr┱ */() {
      return this.spr_u2031_;
   }

      public void spr_u2506__u244A_(boolean arg0, com.spire.presentation.packages.sprbj arg1, com.spire.presentation.packages.sprbj arg2, com.spire.presentation.packages.sprbj arg3) {
      ((com.spire.presentation.packages.sprihl)(this)).spr_u2026_ = arg0;
      ((com.spire.presentation.packages.sprihl)(this)).spr_u2122_ = arg1;
      ((com.spire.presentation.packages.sprihl)(this)).spr_u201D_ = arg2;
      byte[] recoveredValue0 = new byte[0];
      ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_ = recoveredValue0;
      this.spr_u25A9__u2449_((com.spire.presentation.packages.sprbj)(arg3));
      return;
   }


   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) throws sprull {
      sprihl sprihl;
      label64: {
         if (this.spr_u2026_) {
            if (this.spr_u00A9_ != null) {
               sprihl = this;
               sprhml sprhml;
               this.spr_u2122_ = (sprhml = this.spr_u00A9_.spr_u2023_/* $VF was: spr‣ */()).spr_u2542__u21A1_/* $VF was: spr╂↡ */().spr_u252B_/* $VF was: spr┫ */();
               this.spr_u2022_ = sprhml.spr_u3020__u21A1_/* $VF was: spr〠↡ */();
               break label64;
            }
         } else if (this.spr_u203C_ != null) {
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte, i, j);

            try {
               this.spr_u201D_ = this.spr_u203C_.spr_u2328__uFEFF__u2014_/* $VF was: spr⌨﻿— */(bytearrayinputstream);
            } catch (IOException ioexception) {
               throw new sprull(
                  new StringBuilder()
                     .insert(0, spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("{'o+b,.=ai|,m&x,|ik9f,c,|(bi~<l%g*.\"k04i"))
                     .append(ioexception.getMessage())
                     .toString(),
                  ioexception
               );
            } catch (IllegalArgumentException illegalargumentexception) {
               throw new sprull(
                  new StringBuilder()
                     .insert(
                        0,
                        sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u0007o\u0013c\u001edRu\u001d!\u0000d\u0011n\u0004d\u0000!\u0017q\u001ad\u001fd\u0000`\u001e!\u0002t\u0010m\u001bbRj\u0017xH!"
                        )
                     )
                     .append(illegalargumentexception.getMessage())
                     .toString(),
                  illegalargumentexception
               );
            }

            int k = j - bytearrayinputstream.available();
            this.spr_u2022_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + k);
         }

         sprihl = this;
      }

      sprihl.spr_u201C_.spr_u2547__u2013_/* $VF was: spr╇– */(this.spr_u2122_);
      BigInteger biginteger = this.spr_u201C_.spr_u2531__u2013_/* $VF was: spr┱– */(this.spr_u201D_);
      byte[] abyte2 = sprhdf.spr_u2517__u201D_/* $VF was: spr┗” */(this.spr_u201C_.spr_u2588_/* $VF was: spr█ */(), biginteger);
      if (this.spr_u2022_.length != 0) {
         byte[] abyte3 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(this.spr_u2022_, abyte2);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
         abyte2 = abyte3;
      }

      byte[] abyte1;
      try {
         sprook sprook = new sprook(abyte2, this.spr_u00AE_.spr_u2527__u2030_/* $VF was: spr┧‰ */());
         this.spr_u2021_.spr_u2590__u2013_/* $VF was: spr▐– */(sprook);
         abyte1 = this.spr_u2026_ ? this.spr_u203C__u06E9_/* $VF was: spr‼۩ */(abyte, i, j) : this.spr_u2120__uFE3B_/* $VF was: spr℠︻ */(abyte, i, j);
      } catch (Throwable throwable) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
         throw throwable;
      }

      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
      return abyte1;
   }

   private void spr_u25A9__u2449_(sprbj arg0) {
      if (arg0 instanceof sprkpk) {
         this.spr_u2019_ = ((sprkpk)arg0).spr_u252A_();
         this.spr_u00AE_ = (sprtrk)((sprkpk)arg0).spr_u25D1_();
      } else {
         this.spr_u2019_ = null;
         this.spr_u00AE_ = (sprtrk)arg0;
      }
   }

   private byte[] spr_u2120__uFE3B_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprull {
      int recoveredValue0 = 0;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
      int recoveredValue2 = recoveredValue1.length;
      com.spire.presentation.packages.spraq recoveredValue3 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
      int recoveredValue4 = ((com.spire.presentation.packages.spraq)(recoveredValue3)).spr_u2542__uFEFF__u2014_();
      int recoveredValue5 = (recoveredValue2 + recoveredValue4);
      if (!(arg2 >= recoveredValue5)) {
         com.spire.presentation.packages.sprull recoveredValue9 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spruqb.spr_u2156__u201C_((java.lang.String)(("%k'i=fia/. `9{=.${:zil,..|,o=k;.=f(`iz!kiC\bMio'jiXim&c+g'k-"))))));
         throw recoveredValue9;
      }
      com.spire.presentation.packages.sprirk recoveredValue10 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
      if (recoveredValue10 != null) {
         com.spire.presentation.packages.sprtrk recoveredValue11 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
         com.spire.presentation.packages.sprctk recoveredValue12 = (com.spire.presentation.packages.sprctk)((java.lang.Object)(recoveredValue11));
         int recoveredValue13 = ((com.spire.presentation.packages.sprctk)(recoveredValue12)).spr_u2539__u2030_();
         int recoveredValue14 = (recoveredValue13 / 8);
         byte[] recoveredValue15 = new byte[recoveredValue14];
         byte[] recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprtrk recoveredValue17 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
         int recoveredValue18 = ((com.spire.presentation.packages.sprtrk)(recoveredValue17)).spr_u2506__u2031_();
         int recoveredValue19 = (recoveredValue18 / 8);
         byte[] recoveredValue20 = new byte[recoveredValue19];
         byte[] recoveredValue21 = recoveredValue20;
         int recoveredValue22 = recoveredValue16.length;
         int recoveredValue23 = recoveredValue21.length;
         int recoveredValue24 = (recoveredValue22 + recoveredValue23);
         byte[] recoveredValue25 = new byte[recoveredValue24];
         byte[] recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.sprjs recoveredValue27 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2021_;
         int recoveredValue28 = recoveredValue26.length;
         int recoveredValue29 = ((com.spire.presentation.packages.sprjs)(recoveredValue27)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue26), (int)(0), (int)(recoveredValue28));
         int recoveredValue30 = recoveredValue16.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue16), (int)(0), (int)(recoveredValue30));
         int recoveredValue31 = recoveredValue16.length;
         int recoveredValue32 = recoveredValue21.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(recoveredValue31), (java.lang.Object)(recoveredValue21), (int)(0), (int)(recoveredValue32));
         com.spire.presentation.packages.sprtpk recoveredValue34 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue16));
         com.spire.presentation.packages.sprtpk recoveredValue35 = recoveredValue34;
         byte[] recoveredValue36 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
         java.lang.Object recoveredValue44;
         joinrecoveredValue37: {
   if (recoveredValue36 == null) {
            recoveredValue44 = (java.lang.Object)(recoveredValue35);
            break joinrecoveredValue37;
         } else {
            com.spire.presentation.packages.sprkpk recoveredValue41 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue35), (byte[])((((com.spire.presentation.packages.sprihl)(this)).spr_u2019_)));
            com.spire.presentation.packages.sprkpk recoveredValue42 = recoveredValue41;
            recoveredValue44 = (java.lang.Object)(recoveredValue42);
            break joinrecoveredValue37;
         }
         }
         com.spire.presentation.packages.sprirk recoveredValue45 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprirk)(recoveredValue45)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue44));
         com.spire.presentation.packages.sprirk recoveredValue46 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
         byte[] recoveredValue47 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue48 = recoveredValue47.length;
         int recoveredValue49 = (arg2 - recoveredValue48);
         com.spire.presentation.packages.spraq recoveredValue50 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         int recoveredValue51 = ((com.spire.presentation.packages.spraq)(recoveredValue50)).spr_u2542__uFEFF__u2014_();
         int recoveredValue52 = (recoveredValue49 - recoveredValue51);
         int recoveredValue53 = ((com.spire.presentation.packages.sprirk)(recoveredValue46)).spr_u2584__uFEFF__u2014_((int)(recoveredValue52));
         byte[] recoveredValue54 = new byte[recoveredValue53];
         byte[] recoveredValue55 = recoveredValue54;
         com.spire.presentation.packages.sprirk recoveredValue56 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
         byte[] recoveredValue57 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue58 = recoveredValue57.length;
         int recoveredValue59 = (arg1 + recoveredValue58);
         byte[] recoveredValue60 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue61 = recoveredValue60.length;
         int recoveredValue62 = (arg2 - recoveredValue61);
         com.spire.presentation.packages.spraq recoveredValue63 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         int recoveredValue64 = ((com.spire.presentation.packages.spraq)(recoveredValue63)).spr_u2542__uFEFF__u2014_();
         int recoveredValue65 = (recoveredValue62 - recoveredValue64);
         int recoveredValue66 = ((com.spire.presentation.packages.sprirk)(recoveredValue56)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue59), (int)(recoveredValue65), (byte[])(recoveredValue55), (int)(0));
         int recoveredValue67 = recoveredValue66;
         com.spire.presentation.packages.sprtrk recoveredValue68 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
         byte[] recoveredValue69 = ((com.spire.presentation.packages.sprtrk)(recoveredValue68)).spr_u2529__u2030_();
         byte[] recoveredValue70 = recoveredValue69;
         java.lang.Object recoveredValue71 = null;
         byte[] recoveredValue72 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue73 = recoveredValue72.length;
         byte[] recoveredValue79;
         joinrecoveredValue74: {
   if (recoveredValue73 == 0) {
            recoveredValue79 = (byte[])((byte[])(recoveredValue71));
            break joinrecoveredValue74;
         } else {
            byte[] recoveredValue76 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2543__u2449_((byte[])(recoveredValue70));
            byte[] recoveredValue77 = recoveredValue76;
            recoveredValue79 = (byte[])(recoveredValue77);
            break joinrecoveredValue74;
         }
         }
         int recoveredValue80 = (arg1 + arg2);
         int recoveredValue81 = recoveredValue80;
         com.spire.presentation.packages.spraq recoveredValue82 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         int recoveredValue83 = ((com.spire.presentation.packages.spraq)(recoveredValue82)).spr_u2542__uFEFF__u2014_();
         int recoveredValue84 = (recoveredValue81 - recoveredValue83);
         byte[] recoveredValue85 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue84), (int)(recoveredValue81));
         byte[] recoveredValue86 = recoveredValue85;
         int recoveredValue87 = recoveredValue85.length;
         byte[] recoveredValue88 = new byte[recoveredValue87];
         byte[] recoveredValue89 = recoveredValue88;
         com.spire.presentation.packages.spriq recoveredValue90 = com.spire.presentation.packages.sprohl.spr_u258F__u2449_();
         com.spire.presentation.packages.spriq recoveredValue91 = recoveredValue90;
         int recoveredValue92 = ((com.spire.presentation.packages.sprgf)(recoveredValue90)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue93 = new byte[recoveredValue92];
         byte[] recoveredValue94 = recoveredValue93;
         ((com.spire.presentation.packages.sprgf)(recoveredValue90)).spr_u2504_();
         int recoveredValue95 = recoveredValue21.length;
         ((com.spire.presentation.packages.sprgf)(recoveredValue90)).spr_u2449_((byte[])(recoveredValue21), (int)(0), (int)(recoveredValue95));
         int recoveredValue96 = ((com.spire.presentation.packages.sprgf)(recoveredValue91)).spr_u257E_((byte[])(recoveredValue94), (int)(0));
         com.spire.presentation.packages.spraq recoveredValue97 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         com.spire.presentation.packages.sprtpk recoveredValue99 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue94));
         ((com.spire.presentation.packages.spraq)(recoveredValue97)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue99));
         com.spire.presentation.packages.spraq recoveredValue100 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         byte[] recoveredValue101 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
         byte[] recoveredValue102 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
         int recoveredValue103 = recoveredValue102.length;
         ((com.spire.presentation.packages.spraq)(recoveredValue100)).spr_u2449_((byte[])(recoveredValue101), (int)(0), (int)(recoveredValue103));
         com.spire.presentation.packages.spraq recoveredValue104 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         byte[] recoveredValue105 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue106 = recoveredValue105.length;
         int recoveredValue107 = (arg1 + recoveredValue106);
         byte[] recoveredValue108 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue109 = recoveredValue108.length;
         int recoveredValue110 = (arg2 - recoveredValue109);
         int recoveredValue111 = recoveredValue89.length;
         int recoveredValue112 = (recoveredValue110 - recoveredValue111);
         ((com.spire.presentation.packages.spraq)(recoveredValue104)).spr_u2449_((byte[])(arg0), (int)(recoveredValue107), (int)(recoveredValue112));
         joinrecoveredValue113: {
   if (recoveredValue70 == null) {
            
            break joinrecoveredValue113;
         } else {
            com.spire.presentation.packages.spraq recoveredValue115 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
            int recoveredValue116 = recoveredValue70.length;
            ((com.spire.presentation.packages.spraq)(recoveredValue115)).spr_u2449_((byte[])(recoveredValue70), (int)(0), (int)(recoveredValue116));
            
            break joinrecoveredValue113;
         }
         }
         byte[] recoveredValue118 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue119 = recoveredValue118.length;
         joinrecoveredValue120: {
   if (recoveredValue119 == 0) {
            
            break joinrecoveredValue120;
         } else {
            com.spire.presentation.packages.spraq recoveredValue122 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
            int recoveredValue123 = recoveredValue79.length;
            ((com.spire.presentation.packages.spraq)(recoveredValue122)).spr_u2449_((byte[])(recoveredValue79), (int)(0), (int)(recoveredValue123));
            
            break joinrecoveredValue120;
         }
         }
         com.spire.presentation.packages.spraq recoveredValue125 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         byte[] recoveredValue126 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2020_;
         byte[] recoveredValue127 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2020_;
         int recoveredValue128 = recoveredValue127.length;
         ((com.spire.presentation.packages.spraq)(recoveredValue125)).spr_u2449_((byte[])(recoveredValue126), (int)(0), (int)(recoveredValue128));
         com.spire.presentation.packages.spraq recoveredValue129 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         int recoveredValue130 = ((com.spire.presentation.packages.spraq)(recoveredValue129)).spr_u257E_((byte[])(recoveredValue89), (int)(0));
         boolean recoveredValue131 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue86), (byte[])(recoveredValue89));
         if (!((recoveredValue131 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprull recoveredValue135 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbuy.spr_u2156__u201C_((java.lang.String)(("h\u001cw\u0013m\u001beRL3B"))))));
            throw recoveredValue135;
         }
         com.spire.presentation.packages.sprirk recoveredValue136 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
         if (!(recoveredValue136 != null)) {
            return (byte[])(recoveredValue55);
         }
         com.spire.presentation.packages.sprirk recoveredValue137 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
         int recoveredValue138 = ((com.spire.presentation.packages.sprirk)(recoveredValue137)).spr_u257E_((byte[])(recoveredValue55), (int)(recoveredValue67));
         int recoveredValue139 = (recoveredValue67 + recoveredValue138);
         int recoveredValue140 = recoveredValue139;
         byte[] recoveredValue141 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue55), (int)(0), (int)(recoveredValue140));
         return (byte[])(recoveredValue141);
      } else {
         byte[] recoveredValue142 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue143 = recoveredValue142.length;
         int recoveredValue144 = (arg2 - recoveredValue143);
         com.spire.presentation.packages.spraq recoveredValue145 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         int recoveredValue146 = ((com.spire.presentation.packages.spraq)(recoveredValue145)).spr_u2542__uFEFF__u2014_();
         int recoveredValue147 = (recoveredValue144 - recoveredValue146);
         byte[] recoveredValue148 = new byte[recoveredValue147];
         byte[] recoveredValue149 = recoveredValue148;
         com.spire.presentation.packages.sprtrk recoveredValue150 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
         int recoveredValue151 = ((com.spire.presentation.packages.sprtrk)(recoveredValue150)).spr_u2506__u2031_();
         int recoveredValue152 = (recoveredValue151 / 8);
         byte[] recoveredValue153 = new byte[recoveredValue152];
         byte[] recoveredValue154 = recoveredValue153;
         int recoveredValue155 = recoveredValue149.length;
         int recoveredValue156 = recoveredValue154.length;
         int recoveredValue157 = (recoveredValue155 + recoveredValue156);
         byte[] recoveredValue158 = new byte[recoveredValue157];
         byte[] recoveredValue159 = recoveredValue158;
         com.spire.presentation.packages.sprjs recoveredValue160 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2021_;
         int recoveredValue161 = recoveredValue159.length;
         int recoveredValue162 = ((com.spire.presentation.packages.sprjs)(recoveredValue160)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue159), (int)(0), (int)(recoveredValue161));
         byte[] recoveredValue163 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue164 = recoveredValue163.length;
         joinrecoveredValue165: {
   if (recoveredValue164 == 0) {
            int recoveredValue166 = recoveredValue149.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue159), (int)(0), (java.lang.Object)(recoveredValue149), (int)(0), (int)(recoveredValue166));
            int recoveredValue167 = recoveredValue149.length;
            int recoveredValue168 = recoveredValue154.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue159), (int)(recoveredValue167), (java.lang.Object)(recoveredValue154), (int)(0), (int)(recoveredValue168));
            
            break joinrecoveredValue165;
         } else {
            int recoveredValue170 = recoveredValue154.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue159), (int)(0), (java.lang.Object)(recoveredValue154), (int)(0), (int)(recoveredValue170));
            int recoveredValue171 = recoveredValue154.length;
            int recoveredValue172 = recoveredValue149.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue159), (int)(recoveredValue171), (java.lang.Object)(recoveredValue149), (int)(0), (int)(recoveredValue172));
            
            break joinrecoveredValue165;
         }
         }
         int recoveredValue174 = recoveredValue149.length;
         byte[] recoveredValue175 = new byte[recoveredValue174];
         byte[] recoveredValue176 = recoveredValue175;
         int recoveredValue177 = 0;
         int recoveredValue178 = (int)(recoveredValue177);
         int recoveredValue179 = (int)(0);
         looprecoveredValue180: while (true) {
            int recoveredValue181 = recoveredValue149.length;
            if (recoveredValue179 == recoveredValue181) {
               com.spire.presentation.packages.sprtrk recoveredValue182 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
               byte[] recoveredValue183 = ((com.spire.presentation.packages.sprtrk)(recoveredValue182)).spr_u2529__u2030_();
               byte[] recoveredValue184 = recoveredValue183;
               java.lang.Object recoveredValue185 = null;
               byte[] recoveredValue186 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue187 = recoveredValue186.length;
               byte[] recoveredValue193;
               joinrecoveredValue188: {
         if (recoveredValue187 == 0) {
                  recoveredValue193 = (byte[])((byte[])(recoveredValue185));
                  break joinrecoveredValue188;
               } else {
                  byte[] recoveredValue190 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2543__u2449_((byte[])(recoveredValue184));
                  byte[] recoveredValue191 = recoveredValue190;
                  recoveredValue193 = (byte[])(recoveredValue191);
                  break joinrecoveredValue188;
               }
               }
               int recoveredValue194 = (arg1 + arg2);
               int recoveredValue195 = recoveredValue194;
               com.spire.presentation.packages.spraq recoveredValue196 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               int recoveredValue197 = ((com.spire.presentation.packages.spraq)(recoveredValue196)).spr_u2542__uFEFF__u2014_();
               int recoveredValue198 = (recoveredValue195 - recoveredValue197);
               byte[] recoveredValue199 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue198), (int)(recoveredValue195));
               byte[] recoveredValue200 = recoveredValue199;
               int recoveredValue201 = recoveredValue199.length;
               byte[] recoveredValue202 = new byte[recoveredValue201];
               byte[] recoveredValue203 = recoveredValue202;
               com.spire.presentation.packages.spriq recoveredValue204 = com.spire.presentation.packages.sprohl.spr_u258F__u2449_();
               com.spire.presentation.packages.spriq recoveredValue205 = recoveredValue204;
               int recoveredValue206 = ((com.spire.presentation.packages.sprgf)(recoveredValue204)).spr_u2522__uFEFF__u2014_();
               byte[] recoveredValue207 = new byte[recoveredValue206];
               byte[] recoveredValue208 = recoveredValue207;
               ((com.spire.presentation.packages.sprgf)(recoveredValue204)).spr_u2504_();
               int recoveredValue209 = recoveredValue154.length;
               ((com.spire.presentation.packages.sprgf)(recoveredValue204)).spr_u2449_((byte[])(recoveredValue154), (int)(0), (int)(recoveredValue209));
               int recoveredValue210 = ((com.spire.presentation.packages.sprgf)(recoveredValue205)).spr_u257E_((byte[])(recoveredValue208), (int)(0));
               com.spire.presentation.packages.spraq recoveredValue211 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               com.spire.presentation.packages.sprtpk recoveredValue213 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue208));
               ((com.spire.presentation.packages.spraq)(recoveredValue211)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue213));
               com.spire.presentation.packages.spraq recoveredValue214 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               byte[] recoveredValue215 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
               byte[] recoveredValue216 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
               int recoveredValue217 = recoveredValue216.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue214)).spr_u2449_((byte[])(recoveredValue215), (int)(0), (int)(recoveredValue217));
               com.spire.presentation.packages.spraq recoveredValue218 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               byte[] recoveredValue219 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue220 = recoveredValue219.length;
               int recoveredValue221 = (arg1 + recoveredValue220);
               byte[] recoveredValue222 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue223 = recoveredValue222.length;
               int recoveredValue224 = (arg2 - recoveredValue223);
               int recoveredValue225 = recoveredValue203.length;
               int recoveredValue226 = (recoveredValue224 - recoveredValue225);
               ((com.spire.presentation.packages.spraq)(recoveredValue218)).spr_u2449_((byte[])(arg0), (int)(recoveredValue221), (int)(recoveredValue226));
               joinrecoveredValue227: {
         if (recoveredValue184 == null) {
                  
                  break joinrecoveredValue227;
               } else {
                  com.spire.presentation.packages.spraq recoveredValue229 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
                  int recoveredValue230 = recoveredValue184.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue229)).spr_u2449_((byte[])(recoveredValue184), (int)(0), (int)(recoveredValue230));
                  
                  break joinrecoveredValue227;
               }
               }
               byte[] recoveredValue232 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue233 = recoveredValue232.length;
               joinrecoveredValue234: {
         if (recoveredValue233 == 0) {
                  
                  break joinrecoveredValue234;
               } else {
                  com.spire.presentation.packages.spraq recoveredValue236 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
                  int recoveredValue237 = recoveredValue193.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue236)).spr_u2449_((byte[])(recoveredValue193), (int)(0), (int)(recoveredValue237));
                  
                  break joinrecoveredValue234;
               }
               }
               com.spire.presentation.packages.spraq recoveredValue239 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               byte[] recoveredValue240 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2020_;
               byte[] recoveredValue241 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2020_;
               int recoveredValue242 = recoveredValue241.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue239)).spr_u2449_((byte[])(recoveredValue240), (int)(0), (int)(recoveredValue242));
               com.spire.presentation.packages.spraq recoveredValue243 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               int recoveredValue244 = ((com.spire.presentation.packages.spraq)(recoveredValue243)).spr_u257E_((byte[])(recoveredValue203), (int)(0));
               boolean recoveredValue245 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue200), (byte[])(recoveredValue203));
               if (!((recoveredValue245 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue249 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbuy.spr_u2156__u201C_((java.lang.String)(("h\u001cw\u0013m\u001beRL3B"))))));
                  throw recoveredValue249;
               }
               com.spire.presentation.packages.sprirk recoveredValue250 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
               if (!(recoveredValue250 != null)) {
                  return (byte[])(recoveredValue176);
               }
               com.spire.presentation.packages.sprirk recoveredValue251 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
               int recoveredValue252 = ((com.spire.presentation.packages.sprirk)(recoveredValue251)).spr_u257E_((byte[])(recoveredValue176), (int)(recoveredValue0));
               int recoveredValue253 = (recoveredValue0 + recoveredValue252);
               int recoveredValue254 = recoveredValue253;
               byte[] recoveredValue255 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue176), (int)(0), (int)(recoveredValue254));
               return (byte[])(recoveredValue255);
            } else {
               byte[] recoveredValue256 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue257 = recoveredValue256.length;
               int recoveredValue258 = (arg1 + recoveredValue257);
               int recoveredValue259 = (recoveredValue258 + recoveredValue178);
               byte recoveredValue260 = arg0[recoveredValue259];
               byte recoveredValue261 = recoveredValue149[recoveredValue178];
               int recoveredValue262 = (recoveredValue260 ^ recoveredValue261);
               byte recoveredValue263 = (byte)(recoveredValue262);
               int recoveredValue264 = recoveredValue178 + (1);
               recoveredValue176[recoveredValue178] = recoveredValue263;
               int recoveredValue265 = (int)(recoveredValue264);
               int recoveredValue266 = (int)(recoveredValue264);
               recoveredValue178 = recoveredValue265;
               recoveredValue179 = recoveredValue266;
               continue looprecoveredValue180;
            }
         }
      }
   }

   private byte[] spr_u203C__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprull {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      java.lang.Object recoveredValue3 = null;
      com.spire.presentation.packages.sprirk recoveredValue4 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
      if (recoveredValue4 != null) {
         com.spire.presentation.packages.sprtrk recoveredValue5 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
         com.spire.presentation.packages.sprctk recoveredValue6 = (com.spire.presentation.packages.sprctk)((java.lang.Object)(recoveredValue5));
         int recoveredValue7 = ((com.spire.presentation.packages.sprctk)(recoveredValue6)).spr_u2539__u2030_();
         int recoveredValue8 = (recoveredValue7 / 8);
         byte[] recoveredValue9 = new byte[recoveredValue8];
         byte[] recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprtrk recoveredValue11 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprtrk)(recoveredValue11)).spr_u2506__u2031_();
         int recoveredValue13 = (recoveredValue12 / 8);
         byte[] recoveredValue14 = new byte[recoveredValue13];
         byte[] recoveredValue15 = recoveredValue14;
         int recoveredValue16 = recoveredValue10.length;
         int recoveredValue17 = recoveredValue15.length;
         int recoveredValue18 = (recoveredValue16 + recoveredValue17);
         byte[] recoveredValue19 = new byte[recoveredValue18];
         byte[] recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprjs recoveredValue21 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2021_;
         int recoveredValue22 = recoveredValue20.length;
         int recoveredValue23 = ((com.spire.presentation.packages.sprjs)(recoveredValue21)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue22));
         int recoveredValue24 = recoveredValue10.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(recoveredValue24));
         int recoveredValue25 = recoveredValue10.length;
         int recoveredValue26 = recoveredValue15.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(recoveredValue25), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue26));
         byte[] recoveredValue27 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
         joinrecoveredValue28: {
   if (recoveredValue27 == null) {
            com.spire.presentation.packages.sprirk recoveredValue29 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
            com.spire.presentation.packages.sprtpk recoveredValue31 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue10));
            ((com.spire.presentation.packages.sprirk)(recoveredValue29)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue31));
            
            break joinrecoveredValue28;
         } else {
            com.spire.presentation.packages.sprirk recoveredValue33 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
            com.spire.presentation.packages.sprkpk recoveredValue38 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)((new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue10)))), (byte[])((((com.spire.presentation.packages.sprihl)(this)).spr_u2019_)));
            ((com.spire.presentation.packages.sprirk)(recoveredValue33)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue38));
            
            break joinrecoveredValue28;
         }
         }
         com.spire.presentation.packages.sprirk recoveredValue40 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
         int recoveredValue41 = ((com.spire.presentation.packages.sprirk)(recoveredValue40)).spr_u2584__uFEFF__u2014_((int)(arg2));
         byte[] recoveredValue42 = new byte[recoveredValue41];
         byte[] recoveredValue43 = recoveredValue42;
         com.spire.presentation.packages.sprirk recoveredValue44 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
         int recoveredValue45 = ((com.spire.presentation.packages.sprirk)(recoveredValue44)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (int)(arg2), (byte[])(recoveredValue43), (int)(0));
         int recoveredValue46 = recoveredValue45;
         com.spire.presentation.packages.sprirk recoveredValue47 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2031_;
         int recoveredValue48 = ((com.spire.presentation.packages.sprirk)(recoveredValue47)).spr_u257E_((byte[])(recoveredValue43), (int)(recoveredValue46));
         int recoveredValue49 = (recoveredValue45 + recoveredValue48);
         int recoveredValue50 = recoveredValue49;
         com.spire.presentation.packages.sprtrk recoveredValue51 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
         byte[] recoveredValue52 = ((com.spire.presentation.packages.sprtrk)(recoveredValue51)).spr_u2529__u2030_();
         byte[] recoveredValue53 = recoveredValue52;
         java.lang.Object recoveredValue54 = null;
         byte[] recoveredValue55 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue56 = recoveredValue55.length;
         byte[] recoveredValue62;
         joinrecoveredValue57: {
   if (recoveredValue56 == 0) {
            recoveredValue62 = (byte[])((byte[])(recoveredValue54));
            break joinrecoveredValue57;
         } else {
            byte[] recoveredValue59 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2543__u2449_((byte[])(recoveredValue53));
            byte[] recoveredValue60 = recoveredValue59;
            recoveredValue62 = (byte[])(recoveredValue60);
            break joinrecoveredValue57;
         }
         }
         com.spire.presentation.packages.spraq recoveredValue63 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         int recoveredValue64 = ((com.spire.presentation.packages.spraq)(recoveredValue63)).spr_u2542__uFEFF__u2014_();
         byte[] recoveredValue65 = new byte[recoveredValue64];
         byte[] recoveredValue66 = recoveredValue65;
         com.spire.presentation.packages.spriq recoveredValue67 = com.spire.presentation.packages.sprohl.spr_u258F__u2449_();
         com.spire.presentation.packages.spriq recoveredValue68 = recoveredValue67;
         int recoveredValue69 = ((com.spire.presentation.packages.sprgf)(recoveredValue67)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue70 = new byte[recoveredValue69];
         byte[] recoveredValue71 = recoveredValue70;
         ((com.spire.presentation.packages.sprgf)(recoveredValue67)).spr_u2504_();
         int recoveredValue72 = recoveredValue15.length;
         ((com.spire.presentation.packages.sprgf)(recoveredValue67)).spr_u2449_((byte[])(recoveredValue15), (int)(0), (int)(recoveredValue72));
         int recoveredValue73 = ((com.spire.presentation.packages.sprgf)(recoveredValue68)).spr_u257E_((byte[])(recoveredValue71), (int)(0));
         com.spire.presentation.packages.spraq recoveredValue74 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         com.spire.presentation.packages.sprtpk recoveredValue76 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue71));
         ((com.spire.presentation.packages.spraq)(recoveredValue74)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue76));
         com.spire.presentation.packages.spraq recoveredValue77 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         byte[] recoveredValue78 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
         byte[] recoveredValue79 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
         int recoveredValue80 = recoveredValue79.length;
         ((com.spire.presentation.packages.spraq)(recoveredValue77)).spr_u2449_((byte[])(recoveredValue78), (int)(0), (int)(recoveredValue80));
         com.spire.presentation.packages.spraq recoveredValue81 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         int recoveredValue82 = recoveredValue43.length;
         ((com.spire.presentation.packages.spraq)(recoveredValue81)).spr_u2449_((byte[])(recoveredValue43), (int)(0), (int)(recoveredValue82));
         joinrecoveredValue83: {
   if (recoveredValue53 == null) {
            
            break joinrecoveredValue83;
         } else {
            com.spire.presentation.packages.spraq recoveredValue85 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
            int recoveredValue86 = recoveredValue53.length;
            ((com.spire.presentation.packages.spraq)(recoveredValue85)).spr_u2449_((byte[])(recoveredValue53), (int)(0), (int)(recoveredValue86));
            
            break joinrecoveredValue83;
         }
         }
         byte[] recoveredValue88 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue89 = recoveredValue88.length;
         joinrecoveredValue90: {
   if (recoveredValue89 == 0) {
            
            break joinrecoveredValue90;
         } else {
            com.spire.presentation.packages.spraq recoveredValue92 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
            int recoveredValue93 = recoveredValue62.length;
            ((com.spire.presentation.packages.spraq)(recoveredValue92)).spr_u2449_((byte[])(recoveredValue62), (int)(0), (int)(recoveredValue93));
            
            break joinrecoveredValue90;
         }
         }
         com.spire.presentation.packages.spraq recoveredValue95 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         byte[] recoveredValue96 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2020_;
         byte[] recoveredValue97 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2020_;
         int recoveredValue98 = recoveredValue97.length;
         ((com.spire.presentation.packages.spraq)(recoveredValue95)).spr_u2449_((byte[])(recoveredValue96), (int)(0), (int)(recoveredValue98));
         com.spire.presentation.packages.spraq recoveredValue99 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
         int recoveredValue100 = ((com.spire.presentation.packages.spraq)(recoveredValue99)).spr_u257E_((byte[])(recoveredValue66), (int)(0));
         byte[] recoveredValue101 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue102 = recoveredValue101.length;
         int recoveredValue103 = (recoveredValue102 + recoveredValue50);
         int recoveredValue104 = recoveredValue66.length;
         int recoveredValue105 = (recoveredValue103 + recoveredValue104);
         byte[] recoveredValue106 = new byte[recoveredValue105];
         byte[] recoveredValue107 = recoveredValue106;
         byte[] recoveredValue108 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         byte[] recoveredValue109 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue110 = recoveredValue109.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue108), (int)(0), (java.lang.Object)(recoveredValue107), (int)(0), (int)(recoveredValue110));
         byte[] recoveredValue111 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue112 = recoveredValue111.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue43), (int)(0), (java.lang.Object)(recoveredValue107), (int)(recoveredValue112), (int)(recoveredValue50));
         byte[] recoveredValue113 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue114 = recoveredValue113.length;
         int recoveredValue115 = (recoveredValue114 + recoveredValue50);
         int recoveredValue116 = recoveredValue66.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue66), (int)(0), (java.lang.Object)(recoveredValue107), (int)(recoveredValue115), (int)(recoveredValue116));
         return (byte[])(recoveredValue107);
      } else {
         byte[] recoveredValue117 = new byte[arg2];
         byte[] recoveredValue118 = recoveredValue117;
         com.spire.presentation.packages.sprtrk recoveredValue119 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
         int recoveredValue120 = ((com.spire.presentation.packages.sprtrk)(recoveredValue119)).spr_u2506__u2031_();
         int recoveredValue121 = (recoveredValue120 / 8);
         byte[] recoveredValue122 = new byte[recoveredValue121];
         byte[] recoveredValue123 = recoveredValue122;
         int recoveredValue124 = recoveredValue118.length;
         int recoveredValue125 = recoveredValue123.length;
         int recoveredValue126 = (recoveredValue124 + recoveredValue125);
         byte[] recoveredValue127 = new byte[recoveredValue126];
         byte[] recoveredValue128 = recoveredValue127;
         com.spire.presentation.packages.sprjs recoveredValue129 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2021_;
         int recoveredValue130 = recoveredValue128.length;
         int recoveredValue131 = ((com.spire.presentation.packages.sprjs)(recoveredValue129)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue128), (int)(0), (int)(recoveredValue130));
         byte[] recoveredValue132 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
         int recoveredValue133 = recoveredValue132.length;
         joinrecoveredValue134: {
   if (recoveredValue133 == 0) {
            int recoveredValue135 = recoveredValue118.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue128), (int)(0), (java.lang.Object)(recoveredValue118), (int)(0), (int)(recoveredValue135));
            int recoveredValue136 = recoveredValue123.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue128), (int)(arg2), (java.lang.Object)(recoveredValue123), (int)(0), (int)(recoveredValue136));
            
            break joinrecoveredValue134;
         } else {
            int recoveredValue138 = recoveredValue123.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue128), (int)(0), (java.lang.Object)(recoveredValue123), (int)(0), (int)(recoveredValue138));
            int recoveredValue139 = recoveredValue123.length;
            int recoveredValue140 = recoveredValue118.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue128), (int)(recoveredValue139), (java.lang.Object)(recoveredValue118), (int)(0), (int)(recoveredValue140));
            
            break joinrecoveredValue134;
         }
         }
         byte[] recoveredValue142 = new byte[arg2];
         byte[] recoveredValue143 = recoveredValue142;
         int recoveredValue144 = 0;
         int recoveredValue145 = (int)(recoveredValue144);
         int recoveredValue146 = (int)(0);
         looprecoveredValue147: while (true) {
            if (recoveredValue146 == arg2) {
               int recoveredValue148 = arg2;
               com.spire.presentation.packages.sprtrk recoveredValue149 = ((com.spire.presentation.packages.sprihl)(this)).spr_u00AE_;
               byte[] recoveredValue150 = ((com.spire.presentation.packages.sprtrk)(recoveredValue149)).spr_u2529__u2030_();
               byte[] recoveredValue151 = recoveredValue150;
               java.lang.Object recoveredValue152 = null;
               byte[] recoveredValue153 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue154 = recoveredValue153.length;
               byte[] recoveredValue160;
               joinrecoveredValue155: {
         if (recoveredValue154 == 0) {
                  recoveredValue160 = (byte[])((byte[])(recoveredValue152));
                  break joinrecoveredValue155;
               } else {
                  byte[] recoveredValue157 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2543__u2449_((byte[])(recoveredValue151));
                  byte[] recoveredValue158 = recoveredValue157;
                  recoveredValue160 = (byte[])(recoveredValue158);
                  break joinrecoveredValue155;
               }
               }
               com.spire.presentation.packages.spraq recoveredValue161 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               int recoveredValue162 = ((com.spire.presentation.packages.spraq)(recoveredValue161)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue163 = new byte[recoveredValue162];
               byte[] recoveredValue164 = recoveredValue163;
               com.spire.presentation.packages.spriq recoveredValue165 = com.spire.presentation.packages.sprohl.spr_u258F__u2449_();
               com.spire.presentation.packages.spriq recoveredValue166 = recoveredValue165;
               int recoveredValue167 = ((com.spire.presentation.packages.sprgf)(recoveredValue165)).spr_u2522__uFEFF__u2014_();
               byte[] recoveredValue168 = new byte[recoveredValue167];
               byte[] recoveredValue169 = recoveredValue168;
               ((com.spire.presentation.packages.sprgf)(recoveredValue165)).spr_u2504_();
               int recoveredValue170 = recoveredValue123.length;
               ((com.spire.presentation.packages.sprgf)(recoveredValue165)).spr_u2449_((byte[])(recoveredValue123), (int)(0), (int)(recoveredValue170));
               int recoveredValue171 = ((com.spire.presentation.packages.sprgf)(recoveredValue166)).spr_u257E_((byte[])(recoveredValue169), (int)(0));
               com.spire.presentation.packages.spraq recoveredValue172 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               com.spire.presentation.packages.sprtpk recoveredValue174 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue169));
               ((com.spire.presentation.packages.spraq)(recoveredValue172)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue174));
               com.spire.presentation.packages.spraq recoveredValue175 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               byte[] recoveredValue176 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
               byte[] recoveredValue177 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2019_;
               int recoveredValue178 = recoveredValue177.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue175)).spr_u2449_((byte[])(recoveredValue176), (int)(0), (int)(recoveredValue178));
               com.spire.presentation.packages.spraq recoveredValue179 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               int recoveredValue180 = recoveredValue143.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue179)).spr_u2449_((byte[])(recoveredValue143), (int)(0), (int)(recoveredValue180));
               joinrecoveredValue181: {
         if (recoveredValue151 == null) {
                  
                  break joinrecoveredValue181;
               } else {
                  com.spire.presentation.packages.spraq recoveredValue183 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
                  int recoveredValue184 = recoveredValue151.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue183)).spr_u2449_((byte[])(recoveredValue151), (int)(0), (int)(recoveredValue184));
                  
                  break joinrecoveredValue181;
               }
               }
               byte[] recoveredValue186 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue187 = recoveredValue186.length;
               joinrecoveredValue188: {
         if (recoveredValue187 == 0) {
                  
                  break joinrecoveredValue188;
               } else {
                  com.spire.presentation.packages.spraq recoveredValue190 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
                  int recoveredValue191 = recoveredValue160.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue190)).spr_u2449_((byte[])(recoveredValue160), (int)(0), (int)(recoveredValue191));
                  
                  break joinrecoveredValue188;
               }
               }
               com.spire.presentation.packages.spraq recoveredValue193 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               byte[] recoveredValue194 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2020_;
               byte[] recoveredValue195 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2020_;
               int recoveredValue196 = recoveredValue195.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue193)).spr_u2449_((byte[])(recoveredValue194), (int)(0), (int)(recoveredValue196));
               com.spire.presentation.packages.spraq recoveredValue197 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2018_;
               int recoveredValue198 = ((com.spire.presentation.packages.spraq)(recoveredValue197)).spr_u257E_((byte[])(recoveredValue164), (int)(0));
               byte[] recoveredValue199 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue200 = recoveredValue199.length;
               int recoveredValue201 = (recoveredValue200 + recoveredValue148);
               int recoveredValue202 = recoveredValue164.length;
               int recoveredValue203 = (recoveredValue201 + recoveredValue202);
               byte[] recoveredValue204 = new byte[recoveredValue203];
               byte[] recoveredValue205 = recoveredValue204;
               byte[] recoveredValue206 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               byte[] recoveredValue207 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue208 = recoveredValue207.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue206), (int)(0), (java.lang.Object)(recoveredValue205), (int)(0), (int)(recoveredValue208));
               byte[] recoveredValue209 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue210 = recoveredValue209.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue143), (int)(0), (java.lang.Object)(recoveredValue205), (int)(recoveredValue210), (int)(recoveredValue148));
               byte[] recoveredValue211 = ((com.spire.presentation.packages.sprihl)(this)).spr_u2022_;
               int recoveredValue212 = recoveredValue211.length;
               int recoveredValue213 = (recoveredValue212 + recoveredValue148);
               int recoveredValue214 = recoveredValue164.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue164), (int)(0), (java.lang.Object)(recoveredValue205), (int)(recoveredValue213), (int)(recoveredValue214));
               return (byte[])(recoveredValue205);
            } else {
               int recoveredValue215 = (arg1 + recoveredValue145);
               byte recoveredValue216 = arg0[recoveredValue215];
               byte recoveredValue217 = recoveredValue118[recoveredValue145];
               int recoveredValue218 = (recoveredValue216 ^ recoveredValue217);
               byte recoveredValue219 = (byte)(recoveredValue218);
               int recoveredValue220 = recoveredValue145 + (1);
               recoveredValue143[recoveredValue145] = recoveredValue219;
               int recoveredValue221 = (int)(recoveredValue220);
               int recoveredValue222 = (int)(recoveredValue220);
               recoveredValue145 = recoveredValue221;
               recoveredValue146 = recoveredValue222;
               continue looprecoveredValue147;
            }
         }
      }
   }
}
