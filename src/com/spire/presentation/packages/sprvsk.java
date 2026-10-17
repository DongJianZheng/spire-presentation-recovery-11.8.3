package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;

public class sprvsk {
   public sprtrk spr_u2021_;
   private sprrs spr_u2022_;
   public sprbj spr_u00AE_;
   private sprpyk spr_u00A9_;
   public byte[] spr_u2019_;
   public boolean spr_u00B6_;
   public spruy spr_u201C_;
   public sprjs spr_u2018_;
   public byte[] spr_u2020_;
   public spraq spr_u2026_;
   private byte[] spr_u203C_;
   public sprbj spr_u201D_;
   public sprirk spr_u2031_;

      public void spr_u2506__u244A_(boolean arg0, com.spire.presentation.packages.sprbj arg1, com.spire.presentation.packages.sprbj arg2, com.spire.presentation.packages.sprbj arg3) {
      ((com.spire.presentation.packages.sprvsk)(this)).spr_u00B6_ = arg0;
      ((com.spire.presentation.packages.sprvsk)(this)).spr_u201D_ = arg1;
      ((com.spire.presentation.packages.sprvsk)(this)).spr_u00AE_ = arg2;
      byte[] recoveredValue0 = new byte[0];
      ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_ = recoveredValue0;
      this.spr_u25A9__u2449_((com.spire.presentation.packages.sprbj)(arg3));
      return;
   }


   public byte[] spr_u2543__u2449_/* $VF was: spr╃⑉ */(byte[] abyte) {
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      if (abyte != null) {
         sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(abyte.length * 8L, abyte1, 0);
      }

      return abyte1;
   }

   public spraq spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2026_;
   }

   public sprirk spr_u2531_/* $VF was: spr┱ */() {
      return this.spr_u2031_;
   }

   public void spr_u2521__u244A_/* $VF was: spr┡⑊ */(spryye spryye, sprbj sprbj, sprpyk sprpyk) {
      this.spr_u00B6_ = true;
      this.spr_u00AE_ = spryye;
      this.spr_u00A9_ = sprpyk;
      this.spr_u25A9__u2449_/* $VF was: spr▩⑉ */(sprbj);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) throws sprull {
      sprvsk sprvsk;
      label64: {
         if (this.spr_u00B6_) {
            if (this.spr_u00A9_ != null) {
               sprvsk = this;
               sprhml sprhml;
               this.spr_u201D_ = (sprhml = this.spr_u00A9_.spr_u2023_/* $VF was: spr‣ */()).spr_u2542__u21A1_/* $VF was: spr╂↡ */().spr_u252B_/* $VF was: spr┫ */();
               this.spr_u2019_ = sprhml.spr_u3020__u21A1_/* $VF was: spr〠↡ */();
               break label64;
            }
         } else if (this.spr_u2022_ != null) {
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte, i, j);

            try {
               this.spr_u00AE_ = this.spr_u2022_.spr_u2328__uFEFF__u2014_/* $VF was: spr⌨﻿— */(bytearrayinputstream);
            } catch (IOException ioexception) {
               throw new sprull(
                  new StringBuilder()
                     .insert(0, sprkro.spr_u2156__u201C_/* $VF was: spr⅖“ */("UMAALF\u0000WO\u0003RFCLVFR\u0003ESHFMFRBL\u0003PVBOI@\u0000HEZ\u001a\u0003"))
                     .append(ioexception.getMessage())
                     .toString(),
                  ioexception
               );
            } catch (IllegalArgumentException illegalargumentexception) {
               throw new sprull(
                  new StringBuilder()
                     .insert(0, sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("vKbGo@#Ql\u0005q@`Ju@q\u0005fUk@n@qDo\u0005sPaIjF#Nf\\9\u0005"))
                     .append(illegalargumentexception.getMessage())
                     .toString(),
                  illegalargumentexception
               );
            }

            int k = j - bytearrayinputstream.available();
            this.spr_u2019_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + k);
         }

         sprvsk = this;
      }

      sprvsk.spr_u201C_.spr_u2547__u2013_/* $VF was: spr╇– */(this.spr_u201D_);
      BigInteger biginteger = this.spr_u201C_.spr_u2531__u2013_/* $VF was: spr┱– */(this.spr_u00AE_);
      byte[] abyte2 = sprhdf.spr_u2517__u201D_/* $VF was: spr┗” */(this.spr_u201C_.spr_u2588_/* $VF was: spr█ */(), biginteger);
      if (this.spr_u2019_.length != 0) {
         byte[] abyte3 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(this.spr_u2019_, abyte2);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
         abyte2 = abyte3;
      }

      byte[] abyte1;
      try {
         sprook sprook = new sprook(abyte2, this.spr_u2021_.spr_u2527__u2030_/* $VF was: spr┧‰ */());
         this.spr_u2018_.spr_u2590__u2013_/* $VF was: spr▐– */(sprook);
         abyte1 = this.spr_u00B6_ ? this.spr_u203C__u06E9_/* $VF was: spr‼۩ */(abyte, i, j) : this.spr_u2120__uFE3B_/* $VF was: spr℠︻ */(abyte, i, j);
      } catch (Throwable throwable) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
         throw throwable;
      }

      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
      return abyte1;
   }

   public sprvsk(spruy spruy, sprjs sprjs, spraq spraq, sprirk sprirk) {
      this.spr_u201C_ = spruy;
      this.spr_u2018_ = sprjs;
      this.spr_u2026_ = spraq;
      byte[] abyte = new byte[spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2031_ = sprirk;
   }

   public void spr_u246B__u2449_/* $VF was: spr⑫⑉ */(spryye spryye, sprbj sprbj, sprrs sprrs) {
      this.spr_u00B6_ = false;
      this.spr_u201D_ = spryye;
      this.spr_u2022_ = sprrs;
      this.spr_u25A9__u2449_/* $VF was: spr▩⑉ */(sprbj);
   }

   public sprvsk(spruy spruy, sprjs sprjs, spraq spraq) {
      this.spr_u201C_ = spruy;
      this.spr_u2018_ = sprjs;
      this.spr_u2026_ = spraq;
      byte[] abyte = new byte[spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2031_ = null;
   }

   private void spr_u25A9__u2449_(sprbj arg0) {
      if (arg0 instanceof sprkpk) {
         this.spr_u203C_ = ((sprkpk)arg0).spr_u252A_();
         this.spr_u2021_ = (sprtrk)((sprkpk)arg0).spr_u25D1_();
      } else {
         this.spr_u203C_ = null;
         this.spr_u2021_ = (sprtrk)arg0;
      }
   }

   private byte[] spr_u203C__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprull {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      java.lang.Object recoveredValue3 = null;
      com.spire.presentation.packages.sprirk recoveredValue4 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
      if (recoveredValue4 != null) {
         com.spire.presentation.packages.sprtrk recoveredValue5 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
         com.spire.presentation.packages.sprctk recoveredValue6 = (com.spire.presentation.packages.sprctk)(recoveredValue5);
         int recoveredValue7 = ((com.spire.presentation.packages.sprctk)(recoveredValue6)).spr_u2539__u2030_();
         int recoveredValue8 = (recoveredValue7 / 8);
         byte[] recoveredValue9 = new byte[recoveredValue8];
         byte[] recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprtrk recoveredValue11 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprtrk)(recoveredValue11)).spr_u2506__u2031_();
         int recoveredValue13 = (recoveredValue12 / 8);
         byte[] recoveredValue14 = new byte[recoveredValue13];
         byte[] recoveredValue15 = recoveredValue14;
         int recoveredValue16 = recoveredValue10.length;
         int recoveredValue17 = recoveredValue15.length;
         int recoveredValue18 = (recoveredValue16 + recoveredValue17);
         byte[] recoveredValue19 = new byte[recoveredValue18];
         byte[] recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprjs recoveredValue21 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2018_;
         int recoveredValue22 = recoveredValue20.length;
         int recoveredValue23 = ((com.spire.presentation.packages.sprjs)(recoveredValue21)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue22));
         int recoveredValue24 = recoveredValue10.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(recoveredValue24));
         int recoveredValue25 = recoveredValue10.length;
         int recoveredValue26 = recoveredValue15.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(recoveredValue25), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue26));
         byte[] recoveredValue27 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u203C_;
         if (recoveredValue27 == null) {
            com.spire.presentation.packages.sprirk recoveredValue28 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            com.spire.presentation.packages.sprtpk recoveredValue30 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue10));
            ((com.spire.presentation.packages.sprirk)(recoveredValue28)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue30));
            com.spire.presentation.packages.sprirk recoveredValue31 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            int recoveredValue32 = ((com.spire.presentation.packages.sprirk)(recoveredValue31)).spr_u2584__uFEFF__u2014_((int)(arg2));
            byte[] recoveredValue33 = new byte[recoveredValue32];
            byte[] recoveredValue34 = recoveredValue33;
            com.spire.presentation.packages.sprirk recoveredValue35 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            int recoveredValue36 = ((com.spire.presentation.packages.sprirk)(recoveredValue35)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (int)(arg2), (byte[])(recoveredValue34), (int)(0));
            int recoveredValue37 = recoveredValue36;
            com.spire.presentation.packages.sprirk recoveredValue38 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            int recoveredValue39 = ((com.spire.presentation.packages.sprirk)(recoveredValue38)).spr_u257E_((byte[])(recoveredValue34), (int)(recoveredValue37));
            int recoveredValue40 = (recoveredValue36 + recoveredValue39);
            int recoveredValue41 = recoveredValue40;
            com.spire.presentation.packages.sprtrk recoveredValue42 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
            byte[] recoveredValue43 = ((com.spire.presentation.packages.sprtrk)(recoveredValue42)).spr_u2529__u2030_();
            byte[] recoveredValue44 = recoveredValue43;
            java.lang.Object recoveredValue45 = null;
            byte[] recoveredValue46 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue47 = recoveredValue46.length;
            if (recoveredValue47 == 0) {
               com.spire.presentation.packages.spraq recoveredValue48 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue49 = ((com.spire.presentation.packages.spraq)(recoveredValue48)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue50 = new byte[recoveredValue49];
               byte[] recoveredValue51 = recoveredValue50;
               com.spire.presentation.packages.spraq recoveredValue52 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               com.spire.presentation.packages.sprtpk recoveredValue54 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue15));
               ((com.spire.presentation.packages.spraq)(recoveredValue52)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue54));
               com.spire.presentation.packages.spraq recoveredValue55 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue56 = recoveredValue34.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue55)).spr_u2449_((byte[])(recoveredValue34), (int)(0), (int)(recoveredValue56));
               if (recoveredValue44 == null) {
                  byte[] recoveredValue57 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue58 = recoveredValue57.length;
                  if (recoveredValue58 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue59 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue60 = ((com.spire.presentation.packages.spraq)(recoveredValue59)).spr_u257E_((byte[])(recoveredValue51), (int)(0));
                     byte[] recoveredValue61 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue62 = recoveredValue61.length;
                     int recoveredValue63 = (recoveredValue62 + recoveredValue41);
                     int recoveredValue64 = recoveredValue51.length;
                     int recoveredValue65 = (recoveredValue63 + recoveredValue64);
                     byte[] recoveredValue66 = new byte[recoveredValue65];
                     byte[] recoveredValue67 = recoveredValue66;
                     byte[] recoveredValue68 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue69 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue70 = recoveredValue69.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue68), (int)(0), (java.lang.Object)(recoveredValue67), (int)(0), (int)(recoveredValue70));
                     byte[] recoveredValue71 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue72 = recoveredValue71.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(0), (java.lang.Object)(recoveredValue67), (int)(recoveredValue72), (int)(recoveredValue41));
                     byte[] recoveredValue73 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue74 = recoveredValue73.length;
                     int recoveredValue75 = (recoveredValue74 + recoveredValue41);
                     int recoveredValue76 = recoveredValue51.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue51), (int)(0), (java.lang.Object)(recoveredValue67), (int)(recoveredValue75), (int)(recoveredValue76));
                     return (byte[])(recoveredValue67);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue77 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue78 = ((java.lang.Object[])(recoveredValue45)).length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue77)).spr_u2449_((byte[])((byte[])(recoveredValue45)), (int)(0), (int)(recoveredValue78));
                     com.spire.presentation.packages.spraq recoveredValue79 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue80 = ((com.spire.presentation.packages.spraq)(recoveredValue79)).spr_u257E_((byte[])(recoveredValue51), (int)(0));
                     byte[] recoveredValue81 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue82 = recoveredValue81.length;
                     int recoveredValue83 = (recoveredValue82 + recoveredValue41);
                     int recoveredValue84 = recoveredValue51.length;
                     int recoveredValue85 = (recoveredValue83 + recoveredValue84);
                     byte[] recoveredValue86 = new byte[recoveredValue85];
                     byte[] recoveredValue87 = recoveredValue86;
                     byte[] recoveredValue88 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue89 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue90 = recoveredValue89.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue88), (int)(0), (java.lang.Object)(recoveredValue87), (int)(0), (int)(recoveredValue90));
                     byte[] recoveredValue91 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue92 = recoveredValue91.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(0), (java.lang.Object)(recoveredValue87), (int)(recoveredValue92), (int)(recoveredValue41));
                     byte[] recoveredValue93 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue94 = recoveredValue93.length;
                     int recoveredValue95 = (recoveredValue94 + recoveredValue41);
                     int recoveredValue96 = recoveredValue51.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue51), (int)(0), (java.lang.Object)(recoveredValue87), (int)(recoveredValue95), (int)(recoveredValue96));
                     return (byte[])(recoveredValue87);
                  }
               } else {
                  com.spire.presentation.packages.spraq recoveredValue97 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                  int recoveredValue98 = recoveredValue44.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue97)).spr_u2449_((byte[])(recoveredValue44), (int)(0), (int)(recoveredValue98));
                  byte[] recoveredValue99 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue100 = recoveredValue99.length;
                  if (recoveredValue100 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue101 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue102 = ((com.spire.presentation.packages.spraq)(recoveredValue101)).spr_u257E_((byte[])(recoveredValue51), (int)(0));
                     byte[] recoveredValue103 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue104 = recoveredValue103.length;
                     int recoveredValue105 = (recoveredValue104 + recoveredValue41);
                     int recoveredValue106 = recoveredValue51.length;
                     int recoveredValue107 = (recoveredValue105 + recoveredValue106);
                     byte[] recoveredValue108 = new byte[recoveredValue107];
                     byte[] recoveredValue109 = recoveredValue108;
                     byte[] recoveredValue110 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue111 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue112 = recoveredValue111.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue110), (int)(0), (java.lang.Object)(recoveredValue109), (int)(0), (int)(recoveredValue112));
                     byte[] recoveredValue113 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue114 = recoveredValue113.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(0), (java.lang.Object)(recoveredValue109), (int)(recoveredValue114), (int)(recoveredValue41));
                     byte[] recoveredValue115 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue116 = recoveredValue115.length;
                     int recoveredValue117 = (recoveredValue116 + recoveredValue41);
                     int recoveredValue118 = recoveredValue51.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue51), (int)(0), (java.lang.Object)(recoveredValue109), (int)(recoveredValue117), (int)(recoveredValue118));
                     return (byte[])(recoveredValue109);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue119 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue120 = ((java.lang.Object[])(recoveredValue45)).length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue119)).spr_u2449_((byte[])((byte[])(recoveredValue45)), (int)(0), (int)(recoveredValue120));
                     com.spire.presentation.packages.spraq recoveredValue121 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue122 = ((com.spire.presentation.packages.spraq)(recoveredValue121)).spr_u257E_((byte[])(recoveredValue51), (int)(0));
                     byte[] recoveredValue123 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue124 = recoveredValue123.length;
                     int recoveredValue125 = (recoveredValue124 + recoveredValue41);
                     int recoveredValue126 = recoveredValue51.length;
                     int recoveredValue127 = (recoveredValue125 + recoveredValue126);
                     byte[] recoveredValue128 = new byte[recoveredValue127];
                     byte[] recoveredValue129 = recoveredValue128;
                     byte[] recoveredValue130 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue131 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue132 = recoveredValue131.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue130), (int)(0), (java.lang.Object)(recoveredValue129), (int)(0), (int)(recoveredValue132));
                     byte[] recoveredValue133 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue134 = recoveredValue133.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(0), (java.lang.Object)(recoveredValue129), (int)(recoveredValue134), (int)(recoveredValue41));
                     byte[] recoveredValue135 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue136 = recoveredValue135.length;
                     int recoveredValue137 = (recoveredValue136 + recoveredValue41);
                     int recoveredValue138 = recoveredValue51.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue51), (int)(0), (java.lang.Object)(recoveredValue129), (int)(recoveredValue137), (int)(recoveredValue138));
                     return (byte[])(recoveredValue129);
                  }
               }
            } else {
               byte[] recoveredValue139 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2543__u2449_((byte[])(recoveredValue44));
               byte[] recoveredValue140 = recoveredValue139;
               com.spire.presentation.packages.spraq recoveredValue141 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue142 = ((com.spire.presentation.packages.spraq)(recoveredValue141)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue143 = new byte[recoveredValue142];
               byte[] recoveredValue144 = recoveredValue143;
               com.spire.presentation.packages.spraq recoveredValue145 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               com.spire.presentation.packages.sprtpk recoveredValue147 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue15));
               ((com.spire.presentation.packages.spraq)(recoveredValue145)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue147));
               com.spire.presentation.packages.spraq recoveredValue148 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue149 = recoveredValue34.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue148)).spr_u2449_((byte[])(recoveredValue34), (int)(0), (int)(recoveredValue149));
               if (recoveredValue44 == null) {
                  byte[] recoveredValue150 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue151 = recoveredValue150.length;
                  if (recoveredValue151 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue152 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue153 = ((com.spire.presentation.packages.spraq)(recoveredValue152)).spr_u257E_((byte[])(recoveredValue144), (int)(0));
                     byte[] recoveredValue154 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue155 = recoveredValue154.length;
                     int recoveredValue156 = (recoveredValue155 + recoveredValue41);
                     int recoveredValue157 = recoveredValue144.length;
                     int recoveredValue158 = (recoveredValue156 + recoveredValue157);
                     byte[] recoveredValue159 = new byte[recoveredValue158];
                     byte[] recoveredValue160 = recoveredValue159;
                     byte[] recoveredValue161 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue162 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue163 = recoveredValue162.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue161), (int)(0), (java.lang.Object)(recoveredValue160), (int)(0), (int)(recoveredValue163));
                     byte[] recoveredValue164 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue165 = recoveredValue164.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(0), (java.lang.Object)(recoveredValue160), (int)(recoveredValue165), (int)(recoveredValue41));
                     byte[] recoveredValue166 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue167 = recoveredValue166.length;
                     int recoveredValue168 = (recoveredValue167 + recoveredValue41);
                     int recoveredValue169 = recoveredValue144.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue144), (int)(0), (java.lang.Object)(recoveredValue160), (int)(recoveredValue168), (int)(recoveredValue169));
                     return (byte[])(recoveredValue160);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue170 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue171 = recoveredValue140.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue170)).spr_u2449_((byte[])(recoveredValue140), (int)(0), (int)(recoveredValue171));
                     com.spire.presentation.packages.spraq recoveredValue172 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue173 = ((com.spire.presentation.packages.spraq)(recoveredValue172)).spr_u257E_((byte[])(recoveredValue144), (int)(0));
                     byte[] recoveredValue174 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue175 = recoveredValue174.length;
                     int recoveredValue176 = (recoveredValue175 + recoveredValue41);
                     int recoveredValue177 = recoveredValue144.length;
                     int recoveredValue178 = (recoveredValue176 + recoveredValue177);
                     byte[] recoveredValue179 = new byte[recoveredValue178];
                     byte[] recoveredValue180 = recoveredValue179;
                     byte[] recoveredValue181 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue182 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue183 = recoveredValue182.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue181), (int)(0), (java.lang.Object)(recoveredValue180), (int)(0), (int)(recoveredValue183));
                     byte[] recoveredValue184 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue185 = recoveredValue184.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(0), (java.lang.Object)(recoveredValue180), (int)(recoveredValue185), (int)(recoveredValue41));
                     byte[] recoveredValue186 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue187 = recoveredValue186.length;
                     int recoveredValue188 = (recoveredValue187 + recoveredValue41);
                     int recoveredValue189 = recoveredValue144.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue144), (int)(0), (java.lang.Object)(recoveredValue180), (int)(recoveredValue188), (int)(recoveredValue189));
                     return (byte[])(recoveredValue180);
                  }
               } else {
                  com.spire.presentation.packages.spraq recoveredValue190 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                  int recoveredValue191 = recoveredValue44.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue190)).spr_u2449_((byte[])(recoveredValue44), (int)(0), (int)(recoveredValue191));
                  byte[] recoveredValue192 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue193 = recoveredValue192.length;
                  if (recoveredValue193 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue194 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue195 = ((com.spire.presentation.packages.spraq)(recoveredValue194)).spr_u257E_((byte[])(recoveredValue144), (int)(0));
                     byte[] recoveredValue196 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue197 = recoveredValue196.length;
                     int recoveredValue198 = (recoveredValue197 + recoveredValue41);
                     int recoveredValue199 = recoveredValue144.length;
                     int recoveredValue200 = (recoveredValue198 + recoveredValue199);
                     byte[] recoveredValue201 = new byte[recoveredValue200];
                     byte[] recoveredValue202 = recoveredValue201;
                     byte[] recoveredValue203 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue204 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue205 = recoveredValue204.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue203), (int)(0), (java.lang.Object)(recoveredValue202), (int)(0), (int)(recoveredValue205));
                     byte[] recoveredValue206 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue207 = recoveredValue206.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(0), (java.lang.Object)(recoveredValue202), (int)(recoveredValue207), (int)(recoveredValue41));
                     byte[] recoveredValue208 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue209 = recoveredValue208.length;
                     int recoveredValue210 = (recoveredValue209 + recoveredValue41);
                     int recoveredValue211 = recoveredValue144.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue144), (int)(0), (java.lang.Object)(recoveredValue202), (int)(recoveredValue210), (int)(recoveredValue211));
                     return (byte[])(recoveredValue202);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue212 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue213 = recoveredValue140.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue212)).spr_u2449_((byte[])(recoveredValue140), (int)(0), (int)(recoveredValue213));
                     com.spire.presentation.packages.spraq recoveredValue214 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue215 = ((com.spire.presentation.packages.spraq)(recoveredValue214)).spr_u257E_((byte[])(recoveredValue144), (int)(0));
                     byte[] recoveredValue216 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue217 = recoveredValue216.length;
                     int recoveredValue218 = (recoveredValue217 + recoveredValue41);
                     int recoveredValue219 = recoveredValue144.length;
                     int recoveredValue220 = (recoveredValue218 + recoveredValue219);
                     byte[] recoveredValue221 = new byte[recoveredValue220];
                     byte[] recoveredValue222 = recoveredValue221;
                     byte[] recoveredValue223 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue224 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue225 = recoveredValue224.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue223), (int)(0), (java.lang.Object)(recoveredValue222), (int)(0), (int)(recoveredValue225));
                     byte[] recoveredValue226 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue227 = recoveredValue226.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue34), (int)(0), (java.lang.Object)(recoveredValue222), (int)(recoveredValue227), (int)(recoveredValue41));
                     byte[] recoveredValue228 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue229 = recoveredValue228.length;
                     int recoveredValue230 = (recoveredValue229 + recoveredValue41);
                     int recoveredValue231 = recoveredValue144.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue144), (int)(0), (java.lang.Object)(recoveredValue222), (int)(recoveredValue230), (int)(recoveredValue231));
                     return (byte[])(recoveredValue222);
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprirk recoveredValue232 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            com.spire.presentation.packages.sprkpk recoveredValue237 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)((new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue10)))), (byte[])((((com.spire.presentation.packages.sprvsk)(this)).spr_u203C_)));
            ((com.spire.presentation.packages.sprirk)(recoveredValue232)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue237));
            com.spire.presentation.packages.sprirk recoveredValue238 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            int recoveredValue239 = ((com.spire.presentation.packages.sprirk)(recoveredValue238)).spr_u2584__uFEFF__u2014_((int)(arg2));
            byte[] recoveredValue240 = new byte[recoveredValue239];
            byte[] recoveredValue241 = recoveredValue240;
            com.spire.presentation.packages.sprirk recoveredValue242 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            int recoveredValue243 = ((com.spire.presentation.packages.sprirk)(recoveredValue242)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (int)(arg2), (byte[])(recoveredValue241), (int)(0));
            int recoveredValue244 = recoveredValue243;
            com.spire.presentation.packages.sprirk recoveredValue245 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            int recoveredValue246 = ((com.spire.presentation.packages.sprirk)(recoveredValue245)).spr_u257E_((byte[])(recoveredValue241), (int)(recoveredValue244));
            int recoveredValue247 = (recoveredValue243 + recoveredValue246);
            int recoveredValue248 = recoveredValue247;
            com.spire.presentation.packages.sprtrk recoveredValue249 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
            byte[] recoveredValue250 = ((com.spire.presentation.packages.sprtrk)(recoveredValue249)).spr_u2529__u2030_();
            byte[] recoveredValue251 = recoveredValue250;
            java.lang.Object recoveredValue252 = null;
            byte[] recoveredValue253 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue254 = recoveredValue253.length;
            if (recoveredValue254 == 0) {
               com.spire.presentation.packages.spraq recoveredValue255 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue256 = ((com.spire.presentation.packages.spraq)(recoveredValue255)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue257 = new byte[recoveredValue256];
               byte[] recoveredValue258 = recoveredValue257;
               com.spire.presentation.packages.spraq recoveredValue259 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               com.spire.presentation.packages.sprtpk recoveredValue261 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue15));
               ((com.spire.presentation.packages.spraq)(recoveredValue259)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue261));
               com.spire.presentation.packages.spraq recoveredValue262 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue263 = recoveredValue241.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue262)).spr_u2449_((byte[])(recoveredValue241), (int)(0), (int)(recoveredValue263));
               if (recoveredValue251 == null) {
                  byte[] recoveredValue264 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue265 = recoveredValue264.length;
                  if (recoveredValue265 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue266 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue267 = ((com.spire.presentation.packages.spraq)(recoveredValue266)).spr_u257E_((byte[])(recoveredValue258), (int)(0));
                     byte[] recoveredValue268 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue269 = recoveredValue268.length;
                     int recoveredValue270 = (recoveredValue269 + recoveredValue248);
                     int recoveredValue271 = recoveredValue258.length;
                     int recoveredValue272 = (recoveredValue270 + recoveredValue271);
                     byte[] recoveredValue273 = new byte[recoveredValue272];
                     byte[] recoveredValue274 = recoveredValue273;
                     byte[] recoveredValue275 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue276 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue277 = recoveredValue276.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue275), (int)(0), (java.lang.Object)(recoveredValue274), (int)(0), (int)(recoveredValue277));
                     byte[] recoveredValue278 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue279 = recoveredValue278.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue241), (int)(0), (java.lang.Object)(recoveredValue274), (int)(recoveredValue279), (int)(recoveredValue248));
                     byte[] recoveredValue280 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue281 = recoveredValue280.length;
                     int recoveredValue282 = (recoveredValue281 + recoveredValue248);
                     int recoveredValue283 = recoveredValue258.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue258), (int)(0), (java.lang.Object)(recoveredValue274), (int)(recoveredValue282), (int)(recoveredValue283));
                     return (byte[])(recoveredValue274);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue284 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue285 = ((java.lang.Object[])(recoveredValue252)).length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue284)).spr_u2449_((byte[])((byte[])(recoveredValue252)), (int)(0), (int)(recoveredValue285));
                     com.spire.presentation.packages.spraq recoveredValue286 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue287 = ((com.spire.presentation.packages.spraq)(recoveredValue286)).spr_u257E_((byte[])(recoveredValue258), (int)(0));
                     byte[] recoveredValue288 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue289 = recoveredValue288.length;
                     int recoveredValue290 = (recoveredValue289 + recoveredValue248);
                     int recoveredValue291 = recoveredValue258.length;
                     int recoveredValue292 = (recoveredValue290 + recoveredValue291);
                     byte[] recoveredValue293 = new byte[recoveredValue292];
                     byte[] recoveredValue294 = recoveredValue293;
                     byte[] recoveredValue295 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue296 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue297 = recoveredValue296.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue295), (int)(0), (java.lang.Object)(recoveredValue294), (int)(0), (int)(recoveredValue297));
                     byte[] recoveredValue298 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue299 = recoveredValue298.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue241), (int)(0), (java.lang.Object)(recoveredValue294), (int)(recoveredValue299), (int)(recoveredValue248));
                     byte[] recoveredValue300 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue301 = recoveredValue300.length;
                     int recoveredValue302 = (recoveredValue301 + recoveredValue248);
                     int recoveredValue303 = recoveredValue258.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue258), (int)(0), (java.lang.Object)(recoveredValue294), (int)(recoveredValue302), (int)(recoveredValue303));
                     return (byte[])(recoveredValue294);
                  }
               } else {
                  com.spire.presentation.packages.spraq recoveredValue304 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                  int recoveredValue305 = recoveredValue251.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue304)).spr_u2449_((byte[])(recoveredValue251), (int)(0), (int)(recoveredValue305));
                  byte[] recoveredValue306 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue307 = recoveredValue306.length;
                  if (recoveredValue307 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue308 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue309 = ((com.spire.presentation.packages.spraq)(recoveredValue308)).spr_u257E_((byte[])(recoveredValue258), (int)(0));
                     byte[] recoveredValue310 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue311 = recoveredValue310.length;
                     int recoveredValue312 = (recoveredValue311 + recoveredValue248);
                     int recoveredValue313 = recoveredValue258.length;
                     int recoveredValue314 = (recoveredValue312 + recoveredValue313);
                     byte[] recoveredValue315 = new byte[recoveredValue314];
                     byte[] recoveredValue316 = recoveredValue315;
                     byte[] recoveredValue317 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue318 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue319 = recoveredValue318.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue317), (int)(0), (java.lang.Object)(recoveredValue316), (int)(0), (int)(recoveredValue319));
                     byte[] recoveredValue320 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue321 = recoveredValue320.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue241), (int)(0), (java.lang.Object)(recoveredValue316), (int)(recoveredValue321), (int)(recoveredValue248));
                     byte[] recoveredValue322 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue323 = recoveredValue322.length;
                     int recoveredValue324 = (recoveredValue323 + recoveredValue248);
                     int recoveredValue325 = recoveredValue258.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue258), (int)(0), (java.lang.Object)(recoveredValue316), (int)(recoveredValue324), (int)(recoveredValue325));
                     return (byte[])(recoveredValue316);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue326 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue327 = ((java.lang.Object[])(recoveredValue252)).length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue326)).spr_u2449_((byte[])((byte[])(recoveredValue252)), (int)(0), (int)(recoveredValue327));
                     com.spire.presentation.packages.spraq recoveredValue328 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue329 = ((com.spire.presentation.packages.spraq)(recoveredValue328)).spr_u257E_((byte[])(recoveredValue258), (int)(0));
                     byte[] recoveredValue330 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue331 = recoveredValue330.length;
                     int recoveredValue332 = (recoveredValue331 + recoveredValue248);
                     int recoveredValue333 = recoveredValue258.length;
                     int recoveredValue334 = (recoveredValue332 + recoveredValue333);
                     byte[] recoveredValue335 = new byte[recoveredValue334];
                     byte[] recoveredValue336 = recoveredValue335;
                     byte[] recoveredValue337 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue338 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue339 = recoveredValue338.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue337), (int)(0), (java.lang.Object)(recoveredValue336), (int)(0), (int)(recoveredValue339));
                     byte[] recoveredValue340 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue341 = recoveredValue340.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue241), (int)(0), (java.lang.Object)(recoveredValue336), (int)(recoveredValue341), (int)(recoveredValue248));
                     byte[] recoveredValue342 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue343 = recoveredValue342.length;
                     int recoveredValue344 = (recoveredValue343 + recoveredValue248);
                     int recoveredValue345 = recoveredValue258.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue258), (int)(0), (java.lang.Object)(recoveredValue336), (int)(recoveredValue344), (int)(recoveredValue345));
                     return (byte[])(recoveredValue336);
                  }
               }
            } else {
               byte[] recoveredValue346 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2543__u2449_((byte[])(recoveredValue251));
               byte[] recoveredValue347 = recoveredValue346;
               com.spire.presentation.packages.spraq recoveredValue348 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue349 = ((com.spire.presentation.packages.spraq)(recoveredValue348)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue350 = new byte[recoveredValue349];
               byte[] recoveredValue351 = recoveredValue350;
               com.spire.presentation.packages.spraq recoveredValue352 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               com.spire.presentation.packages.sprtpk recoveredValue354 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue15));
               ((com.spire.presentation.packages.spraq)(recoveredValue352)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue354));
               com.spire.presentation.packages.spraq recoveredValue355 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue356 = recoveredValue241.length;
               ((com.spire.presentation.packages.spraq)(recoveredValue355)).spr_u2449_((byte[])(recoveredValue241), (int)(0), (int)(recoveredValue356));
               if (recoveredValue251 == null) {
                  byte[] recoveredValue357 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue358 = recoveredValue357.length;
                  if (recoveredValue358 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue359 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue360 = ((com.spire.presentation.packages.spraq)(recoveredValue359)).spr_u257E_((byte[])(recoveredValue351), (int)(0));
                     byte[] recoveredValue361 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue362 = recoveredValue361.length;
                     int recoveredValue363 = (recoveredValue362 + recoveredValue248);
                     int recoveredValue364 = recoveredValue351.length;
                     int recoveredValue365 = (recoveredValue363 + recoveredValue364);
                     byte[] recoveredValue366 = new byte[recoveredValue365];
                     byte[] recoveredValue367 = recoveredValue366;
                     byte[] recoveredValue368 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue369 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue370 = recoveredValue369.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue368), (int)(0), (java.lang.Object)(recoveredValue367), (int)(0), (int)(recoveredValue370));
                     byte[] recoveredValue371 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue372 = recoveredValue371.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue241), (int)(0), (java.lang.Object)(recoveredValue367), (int)(recoveredValue372), (int)(recoveredValue248));
                     byte[] recoveredValue373 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue374 = recoveredValue373.length;
                     int recoveredValue375 = (recoveredValue374 + recoveredValue248);
                     int recoveredValue376 = recoveredValue351.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue351), (int)(0), (java.lang.Object)(recoveredValue367), (int)(recoveredValue375), (int)(recoveredValue376));
                     return (byte[])(recoveredValue367);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue377 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue378 = recoveredValue347.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue377)).spr_u2449_((byte[])(recoveredValue347), (int)(0), (int)(recoveredValue378));
                     com.spire.presentation.packages.spraq recoveredValue379 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue380 = ((com.spire.presentation.packages.spraq)(recoveredValue379)).spr_u257E_((byte[])(recoveredValue351), (int)(0));
                     byte[] recoveredValue381 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue382 = recoveredValue381.length;
                     int recoveredValue383 = (recoveredValue382 + recoveredValue248);
                     int recoveredValue384 = recoveredValue351.length;
                     int recoveredValue385 = (recoveredValue383 + recoveredValue384);
                     byte[] recoveredValue386 = new byte[recoveredValue385];
                     byte[] recoveredValue387 = recoveredValue386;
                     byte[] recoveredValue388 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue389 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue390 = recoveredValue389.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue388), (int)(0), (java.lang.Object)(recoveredValue387), (int)(0), (int)(recoveredValue390));
                     byte[] recoveredValue391 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue392 = recoveredValue391.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue241), (int)(0), (java.lang.Object)(recoveredValue387), (int)(recoveredValue392), (int)(recoveredValue248));
                     byte[] recoveredValue393 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue394 = recoveredValue393.length;
                     int recoveredValue395 = (recoveredValue394 + recoveredValue248);
                     int recoveredValue396 = recoveredValue351.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue351), (int)(0), (java.lang.Object)(recoveredValue387), (int)(recoveredValue395), (int)(recoveredValue396));
                     return (byte[])(recoveredValue387);
                  }
               } else {
                  com.spire.presentation.packages.spraq recoveredValue397 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                  int recoveredValue398 = recoveredValue251.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue397)).spr_u2449_((byte[])(recoveredValue251), (int)(0), (int)(recoveredValue398));
                  byte[] recoveredValue399 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue400 = recoveredValue399.length;
                  if (recoveredValue400 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue401 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue402 = ((com.spire.presentation.packages.spraq)(recoveredValue401)).spr_u257E_((byte[])(recoveredValue351), (int)(0));
                     byte[] recoveredValue403 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue404 = recoveredValue403.length;
                     int recoveredValue405 = (recoveredValue404 + recoveredValue248);
                     int recoveredValue406 = recoveredValue351.length;
                     int recoveredValue407 = (recoveredValue405 + recoveredValue406);
                     byte[] recoveredValue408 = new byte[recoveredValue407];
                     byte[] recoveredValue409 = recoveredValue408;
                     byte[] recoveredValue410 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue411 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue412 = recoveredValue411.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue410), (int)(0), (java.lang.Object)(recoveredValue409), (int)(0), (int)(recoveredValue412));
                     byte[] recoveredValue413 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue414 = recoveredValue413.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue241), (int)(0), (java.lang.Object)(recoveredValue409), (int)(recoveredValue414), (int)(recoveredValue248));
                     byte[] recoveredValue415 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue416 = recoveredValue415.length;
                     int recoveredValue417 = (recoveredValue416 + recoveredValue248);
                     int recoveredValue418 = recoveredValue351.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue351), (int)(0), (java.lang.Object)(recoveredValue409), (int)(recoveredValue417), (int)(recoveredValue418));
                     return (byte[])(recoveredValue409);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue419 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue420 = recoveredValue347.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue419)).spr_u2449_((byte[])(recoveredValue347), (int)(0), (int)(recoveredValue420));
                     com.spire.presentation.packages.spraq recoveredValue421 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue422 = ((com.spire.presentation.packages.spraq)(recoveredValue421)).spr_u257E_((byte[])(recoveredValue351), (int)(0));
                     byte[] recoveredValue423 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue424 = recoveredValue423.length;
                     int recoveredValue425 = (recoveredValue424 + recoveredValue248);
                     int recoveredValue426 = recoveredValue351.length;
                     int recoveredValue427 = (recoveredValue425 + recoveredValue426);
                     byte[] recoveredValue428 = new byte[recoveredValue427];
                     byte[] recoveredValue429 = recoveredValue428;
                     byte[] recoveredValue430 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     byte[] recoveredValue431 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue432 = recoveredValue431.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue430), (int)(0), (java.lang.Object)(recoveredValue429), (int)(0), (int)(recoveredValue432));
                     byte[] recoveredValue433 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue434 = recoveredValue433.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue241), (int)(0), (java.lang.Object)(recoveredValue429), (int)(recoveredValue434), (int)(recoveredValue248));
                     byte[] recoveredValue435 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue436 = recoveredValue435.length;
                     int recoveredValue437 = (recoveredValue436 + recoveredValue248);
                     int recoveredValue438 = recoveredValue351.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue351), (int)(0), (java.lang.Object)(recoveredValue429), (int)(recoveredValue437), (int)(recoveredValue438));
                     return (byte[])(recoveredValue429);
                  }
               }
            }
         }
      } else {
         byte[] recoveredValue439 = new byte[arg2];
         byte[] recoveredValue440 = recoveredValue439;
         com.spire.presentation.packages.sprtrk recoveredValue441 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
         int recoveredValue442 = ((com.spire.presentation.packages.sprtrk)(recoveredValue441)).spr_u2506__u2031_();
         int recoveredValue443 = (recoveredValue442 / 8);
         byte[] recoveredValue444 = new byte[recoveredValue443];
         byte[] recoveredValue445 = recoveredValue444;
         int recoveredValue446 = recoveredValue440.length;
         int recoveredValue447 = recoveredValue445.length;
         int recoveredValue448 = (recoveredValue446 + recoveredValue447);
         byte[] recoveredValue449 = new byte[recoveredValue448];
         byte[] recoveredValue450 = recoveredValue449;
         com.spire.presentation.packages.sprjs recoveredValue451 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2018_;
         int recoveredValue452 = recoveredValue450.length;
         int recoveredValue453 = ((com.spire.presentation.packages.sprjs)(recoveredValue451)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue450), (int)(0), (int)(recoveredValue452));
         byte[] recoveredValue454 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
         int recoveredValue455 = recoveredValue454.length;
         if (recoveredValue455 == 0) {
            int recoveredValue456 = recoveredValue440.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue450), (int)(0), (java.lang.Object)(recoveredValue440), (int)(0), (int)(recoveredValue456));
            int recoveredValue457 = recoveredValue445.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue450), (int)(arg2), (java.lang.Object)(recoveredValue445), (int)(0), (int)(recoveredValue457));
            byte[] recoveredValue458 = new byte[arg2];
            byte[] recoveredValue459 = recoveredValue458;
            int recoveredValue460 = 0;
            int recoveredValue461 = (int)(recoveredValue460);
            int recoveredValue462 = (int)(0);
            looprecoveredValue463: while (true) {
               if (recoveredValue462 == arg2) {
                  int recoveredValue464 = arg2;
                  com.spire.presentation.packages.sprtrk recoveredValue465 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
                  byte[] recoveredValue466 = ((com.spire.presentation.packages.sprtrk)(recoveredValue465)).spr_u2529__u2030_();
                  byte[] recoveredValue467 = recoveredValue466;
                  java.lang.Object recoveredValue468 = null;
                  byte[] recoveredValue469 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue470 = recoveredValue469.length;
                  if (recoveredValue470 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue471 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue472 = ((com.spire.presentation.packages.spraq)(recoveredValue471)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue473 = new byte[recoveredValue472];
                     byte[] recoveredValue474 = recoveredValue473;
                     com.spire.presentation.packages.spraq recoveredValue475 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtpk recoveredValue477 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue445));
                     ((com.spire.presentation.packages.spraq)(recoveredValue475)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue477));
                     com.spire.presentation.packages.spraq recoveredValue478 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue479 = recoveredValue459.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue478)).spr_u2449_((byte[])(recoveredValue459), (int)(0), (int)(recoveredValue479));
                     if (recoveredValue467 == null) {
                        byte[] recoveredValue480 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue481 = recoveredValue480.length;
                        if (recoveredValue481 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue482 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue483 = ((com.spire.presentation.packages.spraq)(recoveredValue482)).spr_u257E_((byte[])(recoveredValue474), (int)(0));
                           byte[] recoveredValue484 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue485 = recoveredValue484.length;
                           int recoveredValue486 = (recoveredValue485 + recoveredValue464);
                           int recoveredValue487 = recoveredValue474.length;
                           int recoveredValue488 = (recoveredValue486 + recoveredValue487);
                           byte[] recoveredValue489 = new byte[recoveredValue488];
                           byte[] recoveredValue490 = recoveredValue489;
                           byte[] recoveredValue491 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue492 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue493 = recoveredValue492.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue491), (int)(0), (java.lang.Object)(recoveredValue490), (int)(0), (int)(recoveredValue493));
                           byte[] recoveredValue494 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue495 = recoveredValue494.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue459), (int)(0), (java.lang.Object)(recoveredValue490), (int)(recoveredValue495), (int)(recoveredValue464));
                           byte[] recoveredValue496 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue497 = recoveredValue496.length;
                           int recoveredValue498 = (recoveredValue497 + recoveredValue464);
                           int recoveredValue499 = recoveredValue474.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue474), (int)(0), (java.lang.Object)(recoveredValue490), (int)(recoveredValue498), (int)(recoveredValue499));
                           return (byte[])(recoveredValue490);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue500 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue501 = ((java.lang.Object[])(recoveredValue468)).length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue500)).spr_u2449_((byte[])((byte[])(recoveredValue468)), (int)(0), (int)(recoveredValue501));
                           com.spire.presentation.packages.spraq recoveredValue502 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue503 = ((com.spire.presentation.packages.spraq)(recoveredValue502)).spr_u257E_((byte[])(recoveredValue474), (int)(0));
                           byte[] recoveredValue504 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue505 = recoveredValue504.length;
                           int recoveredValue506 = (recoveredValue505 + recoveredValue464);
                           int recoveredValue507 = recoveredValue474.length;
                           int recoveredValue508 = (recoveredValue506 + recoveredValue507);
                           byte[] recoveredValue509 = new byte[recoveredValue508];
                           byte[] recoveredValue510 = recoveredValue509;
                           byte[] recoveredValue511 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue512 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue513 = recoveredValue512.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue511), (int)(0), (java.lang.Object)(recoveredValue510), (int)(0), (int)(recoveredValue513));
                           byte[] recoveredValue514 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue515 = recoveredValue514.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue459), (int)(0), (java.lang.Object)(recoveredValue510), (int)(recoveredValue515), (int)(recoveredValue464));
                           byte[] recoveredValue516 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue517 = recoveredValue516.length;
                           int recoveredValue518 = (recoveredValue517 + recoveredValue464);
                           int recoveredValue519 = recoveredValue474.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue474), (int)(0), (java.lang.Object)(recoveredValue510), (int)(recoveredValue518), (int)(recoveredValue519));
                           return (byte[])(recoveredValue510);
                        }
                     } else {
                        com.spire.presentation.packages.spraq recoveredValue520 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                        int recoveredValue521 = recoveredValue467.length;
                        ((com.spire.presentation.packages.spraq)(recoveredValue520)).spr_u2449_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue521));
                        byte[] recoveredValue522 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue523 = recoveredValue522.length;
                        if (recoveredValue523 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue524 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue525 = ((com.spire.presentation.packages.spraq)(recoveredValue524)).spr_u257E_((byte[])(recoveredValue474), (int)(0));
                           byte[] recoveredValue526 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue527 = recoveredValue526.length;
                           int recoveredValue528 = (recoveredValue527 + recoveredValue464);
                           int recoveredValue529 = recoveredValue474.length;
                           int recoveredValue530 = (recoveredValue528 + recoveredValue529);
                           byte[] recoveredValue531 = new byte[recoveredValue530];
                           byte[] recoveredValue532 = recoveredValue531;
                           byte[] recoveredValue533 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue534 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue535 = recoveredValue534.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue533), (int)(0), (java.lang.Object)(recoveredValue532), (int)(0), (int)(recoveredValue535));
                           byte[] recoveredValue536 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue537 = recoveredValue536.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue459), (int)(0), (java.lang.Object)(recoveredValue532), (int)(recoveredValue537), (int)(recoveredValue464));
                           byte[] recoveredValue538 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue539 = recoveredValue538.length;
                           int recoveredValue540 = (recoveredValue539 + recoveredValue464);
                           int recoveredValue541 = recoveredValue474.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue474), (int)(0), (java.lang.Object)(recoveredValue532), (int)(recoveredValue540), (int)(recoveredValue541));
                           return (byte[])(recoveredValue532);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue542 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue543 = ((java.lang.Object[])(recoveredValue468)).length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue542)).spr_u2449_((byte[])((byte[])(recoveredValue468)), (int)(0), (int)(recoveredValue543));
                           com.spire.presentation.packages.spraq recoveredValue544 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue545 = ((com.spire.presentation.packages.spraq)(recoveredValue544)).spr_u257E_((byte[])(recoveredValue474), (int)(0));
                           byte[] recoveredValue546 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue547 = recoveredValue546.length;
                           int recoveredValue548 = (recoveredValue547 + recoveredValue464);
                           int recoveredValue549 = recoveredValue474.length;
                           int recoveredValue550 = (recoveredValue548 + recoveredValue549);
                           byte[] recoveredValue551 = new byte[recoveredValue550];
                           byte[] recoveredValue552 = recoveredValue551;
                           byte[] recoveredValue553 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue554 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue555 = recoveredValue554.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue553), (int)(0), (java.lang.Object)(recoveredValue552), (int)(0), (int)(recoveredValue555));
                           byte[] recoveredValue556 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue557 = recoveredValue556.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue459), (int)(0), (java.lang.Object)(recoveredValue552), (int)(recoveredValue557), (int)(recoveredValue464));
                           byte[] recoveredValue558 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue559 = recoveredValue558.length;
                           int recoveredValue560 = (recoveredValue559 + recoveredValue464);
                           int recoveredValue561 = recoveredValue474.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue474), (int)(0), (java.lang.Object)(recoveredValue552), (int)(recoveredValue560), (int)(recoveredValue561));
                           return (byte[])(recoveredValue552);
                        }
                     }
                  } else {
                     byte[] recoveredValue562 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2543__u2449_((byte[])(recoveredValue467));
                     byte[] recoveredValue563 = recoveredValue562;
                     com.spire.presentation.packages.spraq recoveredValue564 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue565 = ((com.spire.presentation.packages.spraq)(recoveredValue564)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue566 = new byte[recoveredValue565];
                     byte[] recoveredValue567 = recoveredValue566;
                     com.spire.presentation.packages.spraq recoveredValue568 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtpk recoveredValue570 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue445));
                     ((com.spire.presentation.packages.spraq)(recoveredValue568)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue570));
                     com.spire.presentation.packages.spraq recoveredValue571 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue572 = recoveredValue459.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue571)).spr_u2449_((byte[])(recoveredValue459), (int)(0), (int)(recoveredValue572));
                     if (recoveredValue467 == null) {
                        byte[] recoveredValue573 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue574 = recoveredValue573.length;
                        if (recoveredValue574 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue575 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue576 = ((com.spire.presentation.packages.spraq)(recoveredValue575)).spr_u257E_((byte[])(recoveredValue567), (int)(0));
                           byte[] recoveredValue577 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue578 = recoveredValue577.length;
                           int recoveredValue579 = (recoveredValue578 + recoveredValue464);
                           int recoveredValue580 = recoveredValue567.length;
                           int recoveredValue581 = (recoveredValue579 + recoveredValue580);
                           byte[] recoveredValue582 = new byte[recoveredValue581];
                           byte[] recoveredValue583 = recoveredValue582;
                           byte[] recoveredValue584 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue585 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue586 = recoveredValue585.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue584), (int)(0), (java.lang.Object)(recoveredValue583), (int)(0), (int)(recoveredValue586));
                           byte[] recoveredValue587 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue588 = recoveredValue587.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue459), (int)(0), (java.lang.Object)(recoveredValue583), (int)(recoveredValue588), (int)(recoveredValue464));
                           byte[] recoveredValue589 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue590 = recoveredValue589.length;
                           int recoveredValue591 = (recoveredValue590 + recoveredValue464);
                           int recoveredValue592 = recoveredValue567.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue567), (int)(0), (java.lang.Object)(recoveredValue583), (int)(recoveredValue591), (int)(recoveredValue592));
                           return (byte[])(recoveredValue583);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue593 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue594 = recoveredValue563.length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue593)).spr_u2449_((byte[])(recoveredValue563), (int)(0), (int)(recoveredValue594));
                           com.spire.presentation.packages.spraq recoveredValue595 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue596 = ((com.spire.presentation.packages.spraq)(recoveredValue595)).spr_u257E_((byte[])(recoveredValue567), (int)(0));
                           byte[] recoveredValue597 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue598 = recoveredValue597.length;
                           int recoveredValue599 = (recoveredValue598 + recoveredValue464);
                           int recoveredValue600 = recoveredValue567.length;
                           int recoveredValue601 = (recoveredValue599 + recoveredValue600);
                           byte[] recoveredValue602 = new byte[recoveredValue601];
                           byte[] recoveredValue603 = recoveredValue602;
                           byte[] recoveredValue604 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue605 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue606 = recoveredValue605.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue604), (int)(0), (java.lang.Object)(recoveredValue603), (int)(0), (int)(recoveredValue606));
                           byte[] recoveredValue607 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue608 = recoveredValue607.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue459), (int)(0), (java.lang.Object)(recoveredValue603), (int)(recoveredValue608), (int)(recoveredValue464));
                           byte[] recoveredValue609 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue610 = recoveredValue609.length;
                           int recoveredValue611 = (recoveredValue610 + recoveredValue464);
                           int recoveredValue612 = recoveredValue567.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue567), (int)(0), (java.lang.Object)(recoveredValue603), (int)(recoveredValue611), (int)(recoveredValue612));
                           return (byte[])(recoveredValue603);
                        }
                     } else {
                        com.spire.presentation.packages.spraq recoveredValue613 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                        int recoveredValue614 = recoveredValue467.length;
                        ((com.spire.presentation.packages.spraq)(recoveredValue613)).spr_u2449_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue614));
                        byte[] recoveredValue615 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue616 = recoveredValue615.length;
                        if (recoveredValue616 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue617 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue618 = ((com.spire.presentation.packages.spraq)(recoveredValue617)).spr_u257E_((byte[])(recoveredValue567), (int)(0));
                           byte[] recoveredValue619 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue620 = recoveredValue619.length;
                           int recoveredValue621 = (recoveredValue620 + recoveredValue464);
                           int recoveredValue622 = recoveredValue567.length;
                           int recoveredValue623 = (recoveredValue621 + recoveredValue622);
                           byte[] recoveredValue624 = new byte[recoveredValue623];
                           byte[] recoveredValue625 = recoveredValue624;
                           byte[] recoveredValue626 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue627 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue628 = recoveredValue627.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue626), (int)(0), (java.lang.Object)(recoveredValue625), (int)(0), (int)(recoveredValue628));
                           byte[] recoveredValue629 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue630 = recoveredValue629.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue459), (int)(0), (java.lang.Object)(recoveredValue625), (int)(recoveredValue630), (int)(recoveredValue464));
                           byte[] recoveredValue631 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue632 = recoveredValue631.length;
                           int recoveredValue633 = (recoveredValue632 + recoveredValue464);
                           int recoveredValue634 = recoveredValue567.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue567), (int)(0), (java.lang.Object)(recoveredValue625), (int)(recoveredValue633), (int)(recoveredValue634));
                           return (byte[])(recoveredValue625);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue635 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue636 = recoveredValue563.length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue635)).spr_u2449_((byte[])(recoveredValue563), (int)(0), (int)(recoveredValue636));
                           com.spire.presentation.packages.spraq recoveredValue637 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue638 = ((com.spire.presentation.packages.spraq)(recoveredValue637)).spr_u257E_((byte[])(recoveredValue567), (int)(0));
                           byte[] recoveredValue639 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue640 = recoveredValue639.length;
                           int recoveredValue641 = (recoveredValue640 + recoveredValue464);
                           int recoveredValue642 = recoveredValue567.length;
                           int recoveredValue643 = (recoveredValue641 + recoveredValue642);
                           byte[] recoveredValue644 = new byte[recoveredValue643];
                           byte[] recoveredValue645 = recoveredValue644;
                           byte[] recoveredValue646 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue647 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue648 = recoveredValue647.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue646), (int)(0), (java.lang.Object)(recoveredValue645), (int)(0), (int)(recoveredValue648));
                           byte[] recoveredValue649 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue650 = recoveredValue649.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue459), (int)(0), (java.lang.Object)(recoveredValue645), (int)(recoveredValue650), (int)(recoveredValue464));
                           byte[] recoveredValue651 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue652 = recoveredValue651.length;
                           int recoveredValue653 = (recoveredValue652 + recoveredValue464);
                           int recoveredValue654 = recoveredValue567.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue567), (int)(0), (java.lang.Object)(recoveredValue645), (int)(recoveredValue653), (int)(recoveredValue654));
                           return (byte[])(recoveredValue645);
                        }
                     }
                  }
               } else {
                  int recoveredValue655 = (arg1 + recoveredValue461);
                  byte recoveredValue656 = arg0[recoveredValue655];
                  byte recoveredValue657 = recoveredValue440[recoveredValue461];
                  int recoveredValue658 = (recoveredValue656 ^ recoveredValue657);
                  byte recoveredValue659 = (byte)(recoveredValue658);
                  int recoveredValue660 = recoveredValue461 + (1);
                  recoveredValue459[recoveredValue461] = recoveredValue659;
                  int recoveredValue661 = (int)(recoveredValue660);
                  int recoveredValue662 = (int)(recoveredValue660);
                  recoveredValue461 = recoveredValue661;
                  recoveredValue462 = recoveredValue662;
                  continue looprecoveredValue463;
               }
            }
         } else {
            int recoveredValue663 = recoveredValue445.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue450), (int)(0), (java.lang.Object)(recoveredValue445), (int)(0), (int)(recoveredValue663));
            int recoveredValue664 = recoveredValue445.length;
            int recoveredValue665 = recoveredValue440.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue450), (int)(recoveredValue664), (java.lang.Object)(recoveredValue440), (int)(0), (int)(recoveredValue665));
            byte[] recoveredValue666 = new byte[arg2];
            byte[] recoveredValue667 = recoveredValue666;
            int recoveredValue668 = 0;
            int recoveredValue669 = (int)(recoveredValue668);
            int recoveredValue670 = (int)(0);
            looprecoveredValue671: while (true) {
               if (recoveredValue670 == arg2) {
                  int recoveredValue672 = arg2;
                  com.spire.presentation.packages.sprtrk recoveredValue673 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
                  byte[] recoveredValue674 = ((com.spire.presentation.packages.sprtrk)(recoveredValue673)).spr_u2529__u2030_();
                  byte[] recoveredValue675 = recoveredValue674;
                  java.lang.Object recoveredValue676 = null;
                  byte[] recoveredValue677 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue678 = recoveredValue677.length;
                  if (recoveredValue678 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue679 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue680 = ((com.spire.presentation.packages.spraq)(recoveredValue679)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue681 = new byte[recoveredValue680];
                     byte[] recoveredValue682 = recoveredValue681;
                     com.spire.presentation.packages.spraq recoveredValue683 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtpk recoveredValue685 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue445));
                     ((com.spire.presentation.packages.spraq)(recoveredValue683)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue685));
                     com.spire.presentation.packages.spraq recoveredValue686 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue687 = recoveredValue667.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue686)).spr_u2449_((byte[])(recoveredValue667), (int)(0), (int)(recoveredValue687));
                     if (recoveredValue675 == null) {
                        byte[] recoveredValue688 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue689 = recoveredValue688.length;
                        if (recoveredValue689 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue690 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue691 = ((com.spire.presentation.packages.spraq)(recoveredValue690)).spr_u257E_((byte[])(recoveredValue682), (int)(0));
                           byte[] recoveredValue692 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue693 = recoveredValue692.length;
                           int recoveredValue694 = (recoveredValue693 + recoveredValue672);
                           int recoveredValue695 = recoveredValue682.length;
                           int recoveredValue696 = (recoveredValue694 + recoveredValue695);
                           byte[] recoveredValue697 = new byte[recoveredValue696];
                           byte[] recoveredValue698 = recoveredValue697;
                           byte[] recoveredValue699 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue700 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue701 = recoveredValue700.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue699), (int)(0), (java.lang.Object)(recoveredValue698), (int)(0), (int)(recoveredValue701));
                           byte[] recoveredValue702 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue703 = recoveredValue702.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue667), (int)(0), (java.lang.Object)(recoveredValue698), (int)(recoveredValue703), (int)(recoveredValue672));
                           byte[] recoveredValue704 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue705 = recoveredValue704.length;
                           int recoveredValue706 = (recoveredValue705 + recoveredValue672);
                           int recoveredValue707 = recoveredValue682.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue682), (int)(0), (java.lang.Object)(recoveredValue698), (int)(recoveredValue706), (int)(recoveredValue707));
                           return (byte[])(recoveredValue698);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue708 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue709 = ((java.lang.Object[])(recoveredValue676)).length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue708)).spr_u2449_((byte[])((byte[])(recoveredValue676)), (int)(0), (int)(recoveredValue709));
                           com.spire.presentation.packages.spraq recoveredValue710 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue711 = ((com.spire.presentation.packages.spraq)(recoveredValue710)).spr_u257E_((byte[])(recoveredValue682), (int)(0));
                           byte[] recoveredValue712 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue713 = recoveredValue712.length;
                           int recoveredValue714 = (recoveredValue713 + recoveredValue672);
                           int recoveredValue715 = recoveredValue682.length;
                           int recoveredValue716 = (recoveredValue714 + recoveredValue715);
                           byte[] recoveredValue717 = new byte[recoveredValue716];
                           byte[] recoveredValue718 = recoveredValue717;
                           byte[] recoveredValue719 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue720 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue721 = recoveredValue720.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue719), (int)(0), (java.lang.Object)(recoveredValue718), (int)(0), (int)(recoveredValue721));
                           byte[] recoveredValue722 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue723 = recoveredValue722.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue667), (int)(0), (java.lang.Object)(recoveredValue718), (int)(recoveredValue723), (int)(recoveredValue672));
                           byte[] recoveredValue724 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue725 = recoveredValue724.length;
                           int recoveredValue726 = (recoveredValue725 + recoveredValue672);
                           int recoveredValue727 = recoveredValue682.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue682), (int)(0), (java.lang.Object)(recoveredValue718), (int)(recoveredValue726), (int)(recoveredValue727));
                           return (byte[])(recoveredValue718);
                        }
                     } else {
                        com.spire.presentation.packages.spraq recoveredValue728 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                        int recoveredValue729 = recoveredValue675.length;
                        ((com.spire.presentation.packages.spraq)(recoveredValue728)).spr_u2449_((byte[])(recoveredValue675), (int)(0), (int)(recoveredValue729));
                        byte[] recoveredValue730 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue731 = recoveredValue730.length;
                        if (recoveredValue731 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue732 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue733 = ((com.spire.presentation.packages.spraq)(recoveredValue732)).spr_u257E_((byte[])(recoveredValue682), (int)(0));
                           byte[] recoveredValue734 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue735 = recoveredValue734.length;
                           int recoveredValue736 = (recoveredValue735 + recoveredValue672);
                           int recoveredValue737 = recoveredValue682.length;
                           int recoveredValue738 = (recoveredValue736 + recoveredValue737);
                           byte[] recoveredValue739 = new byte[recoveredValue738];
                           byte[] recoveredValue740 = recoveredValue739;
                           byte[] recoveredValue741 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue742 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue743 = recoveredValue742.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue741), (int)(0), (java.lang.Object)(recoveredValue740), (int)(0), (int)(recoveredValue743));
                           byte[] recoveredValue744 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue745 = recoveredValue744.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue667), (int)(0), (java.lang.Object)(recoveredValue740), (int)(recoveredValue745), (int)(recoveredValue672));
                           byte[] recoveredValue746 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue747 = recoveredValue746.length;
                           int recoveredValue748 = (recoveredValue747 + recoveredValue672);
                           int recoveredValue749 = recoveredValue682.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue682), (int)(0), (java.lang.Object)(recoveredValue740), (int)(recoveredValue748), (int)(recoveredValue749));
                           return (byte[])(recoveredValue740);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue750 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue751 = ((java.lang.Object[])(recoveredValue676)).length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue750)).spr_u2449_((byte[])((byte[])(recoveredValue676)), (int)(0), (int)(recoveredValue751));
                           com.spire.presentation.packages.spraq recoveredValue752 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue753 = ((com.spire.presentation.packages.spraq)(recoveredValue752)).spr_u257E_((byte[])(recoveredValue682), (int)(0));
                           byte[] recoveredValue754 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue755 = recoveredValue754.length;
                           int recoveredValue756 = (recoveredValue755 + recoveredValue672);
                           int recoveredValue757 = recoveredValue682.length;
                           int recoveredValue758 = (recoveredValue756 + recoveredValue757);
                           byte[] recoveredValue759 = new byte[recoveredValue758];
                           byte[] recoveredValue760 = recoveredValue759;
                           byte[] recoveredValue761 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue762 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue763 = recoveredValue762.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue761), (int)(0), (java.lang.Object)(recoveredValue760), (int)(0), (int)(recoveredValue763));
                           byte[] recoveredValue764 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue765 = recoveredValue764.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue667), (int)(0), (java.lang.Object)(recoveredValue760), (int)(recoveredValue765), (int)(recoveredValue672));
                           byte[] recoveredValue766 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue767 = recoveredValue766.length;
                           int recoveredValue768 = (recoveredValue767 + recoveredValue672);
                           int recoveredValue769 = recoveredValue682.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue682), (int)(0), (java.lang.Object)(recoveredValue760), (int)(recoveredValue768), (int)(recoveredValue769));
                           return (byte[])(recoveredValue760);
                        }
                     }
                  } else {
                     byte[] recoveredValue770 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2543__u2449_((byte[])(recoveredValue675));
                     byte[] recoveredValue771 = recoveredValue770;
                     com.spire.presentation.packages.spraq recoveredValue772 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue773 = ((com.spire.presentation.packages.spraq)(recoveredValue772)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue774 = new byte[recoveredValue773];
                     byte[] recoveredValue775 = recoveredValue774;
                     com.spire.presentation.packages.spraq recoveredValue776 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtpk recoveredValue778 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue445));
                     ((com.spire.presentation.packages.spraq)(recoveredValue776)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue778));
                     com.spire.presentation.packages.spraq recoveredValue779 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue780 = recoveredValue667.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue779)).spr_u2449_((byte[])(recoveredValue667), (int)(0), (int)(recoveredValue780));
                     if (recoveredValue675 == null) {
                        byte[] recoveredValue781 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue782 = recoveredValue781.length;
                        if (recoveredValue782 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue783 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue784 = ((com.spire.presentation.packages.spraq)(recoveredValue783)).spr_u257E_((byte[])(recoveredValue775), (int)(0));
                           byte[] recoveredValue785 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue786 = recoveredValue785.length;
                           int recoveredValue787 = (recoveredValue786 + recoveredValue672);
                           int recoveredValue788 = recoveredValue775.length;
                           int recoveredValue789 = (recoveredValue787 + recoveredValue788);
                           byte[] recoveredValue790 = new byte[recoveredValue789];
                           byte[] recoveredValue791 = recoveredValue790;
                           byte[] recoveredValue792 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue793 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue794 = recoveredValue793.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue792), (int)(0), (java.lang.Object)(recoveredValue791), (int)(0), (int)(recoveredValue794));
                           byte[] recoveredValue795 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue796 = recoveredValue795.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue667), (int)(0), (java.lang.Object)(recoveredValue791), (int)(recoveredValue796), (int)(recoveredValue672));
                           byte[] recoveredValue797 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue798 = recoveredValue797.length;
                           int recoveredValue799 = (recoveredValue798 + recoveredValue672);
                           int recoveredValue800 = recoveredValue775.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue775), (int)(0), (java.lang.Object)(recoveredValue791), (int)(recoveredValue799), (int)(recoveredValue800));
                           return (byte[])(recoveredValue791);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue801 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue802 = recoveredValue771.length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue801)).spr_u2449_((byte[])(recoveredValue771), (int)(0), (int)(recoveredValue802));
                           com.spire.presentation.packages.spraq recoveredValue803 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue804 = ((com.spire.presentation.packages.spraq)(recoveredValue803)).spr_u257E_((byte[])(recoveredValue775), (int)(0));
                           byte[] recoveredValue805 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue806 = recoveredValue805.length;
                           int recoveredValue807 = (recoveredValue806 + recoveredValue672);
                           int recoveredValue808 = recoveredValue775.length;
                           int recoveredValue809 = (recoveredValue807 + recoveredValue808);
                           byte[] recoveredValue810 = new byte[recoveredValue809];
                           byte[] recoveredValue811 = recoveredValue810;
                           byte[] recoveredValue812 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue813 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue814 = recoveredValue813.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue812), (int)(0), (java.lang.Object)(recoveredValue811), (int)(0), (int)(recoveredValue814));
                           byte[] recoveredValue815 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue816 = recoveredValue815.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue667), (int)(0), (java.lang.Object)(recoveredValue811), (int)(recoveredValue816), (int)(recoveredValue672));
                           byte[] recoveredValue817 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue818 = recoveredValue817.length;
                           int recoveredValue819 = (recoveredValue818 + recoveredValue672);
                           int recoveredValue820 = recoveredValue775.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue775), (int)(0), (java.lang.Object)(recoveredValue811), (int)(recoveredValue819), (int)(recoveredValue820));
                           return (byte[])(recoveredValue811);
                        }
                     } else {
                        com.spire.presentation.packages.spraq recoveredValue821 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                        int recoveredValue822 = recoveredValue675.length;
                        ((com.spire.presentation.packages.spraq)(recoveredValue821)).spr_u2449_((byte[])(recoveredValue675), (int)(0), (int)(recoveredValue822));
                        byte[] recoveredValue823 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue824 = recoveredValue823.length;
                        if (recoveredValue824 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue825 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue826 = ((com.spire.presentation.packages.spraq)(recoveredValue825)).spr_u257E_((byte[])(recoveredValue775), (int)(0));
                           byte[] recoveredValue827 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue828 = recoveredValue827.length;
                           int recoveredValue829 = (recoveredValue828 + recoveredValue672);
                           int recoveredValue830 = recoveredValue775.length;
                           int recoveredValue831 = (recoveredValue829 + recoveredValue830);
                           byte[] recoveredValue832 = new byte[recoveredValue831];
                           byte[] recoveredValue833 = recoveredValue832;
                           byte[] recoveredValue834 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue835 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue836 = recoveredValue835.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue834), (int)(0), (java.lang.Object)(recoveredValue833), (int)(0), (int)(recoveredValue836));
                           byte[] recoveredValue837 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue838 = recoveredValue837.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue667), (int)(0), (java.lang.Object)(recoveredValue833), (int)(recoveredValue838), (int)(recoveredValue672));
                           byte[] recoveredValue839 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue840 = recoveredValue839.length;
                           int recoveredValue841 = (recoveredValue840 + recoveredValue672);
                           int recoveredValue842 = recoveredValue775.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue775), (int)(0), (java.lang.Object)(recoveredValue833), (int)(recoveredValue841), (int)(recoveredValue842));
                           return (byte[])(recoveredValue833);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue843 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue844 = recoveredValue771.length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue843)).spr_u2449_((byte[])(recoveredValue771), (int)(0), (int)(recoveredValue844));
                           com.spire.presentation.packages.spraq recoveredValue845 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue846 = ((com.spire.presentation.packages.spraq)(recoveredValue845)).spr_u257E_((byte[])(recoveredValue775), (int)(0));
                           byte[] recoveredValue847 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue848 = recoveredValue847.length;
                           int recoveredValue849 = (recoveredValue848 + recoveredValue672);
                           int recoveredValue850 = recoveredValue775.length;
                           int recoveredValue851 = (recoveredValue849 + recoveredValue850);
                           byte[] recoveredValue852 = new byte[recoveredValue851];
                           byte[] recoveredValue853 = recoveredValue852;
                           byte[] recoveredValue854 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           byte[] recoveredValue855 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue856 = recoveredValue855.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue854), (int)(0), (java.lang.Object)(recoveredValue853), (int)(0), (int)(recoveredValue856));
                           byte[] recoveredValue857 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue858 = recoveredValue857.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue667), (int)(0), (java.lang.Object)(recoveredValue853), (int)(recoveredValue858), (int)(recoveredValue672));
                           byte[] recoveredValue859 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                           int recoveredValue860 = recoveredValue859.length;
                           int recoveredValue861 = (recoveredValue860 + recoveredValue672);
                           int recoveredValue862 = recoveredValue775.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue775), (int)(0), (java.lang.Object)(recoveredValue853), (int)(recoveredValue861), (int)(recoveredValue862));
                           return (byte[])(recoveredValue853);
                        }
                     }
                  }
               } else {
                  int recoveredValue863 = (arg1 + recoveredValue669);
                  byte recoveredValue864 = arg0[recoveredValue863];
                  byte recoveredValue865 = recoveredValue440[recoveredValue669];
                  int recoveredValue866 = (recoveredValue864 ^ recoveredValue865);
                  byte recoveredValue867 = (byte)(recoveredValue866);
                  int recoveredValue868 = recoveredValue669 + (1);
                  recoveredValue667[recoveredValue669] = recoveredValue867;
                  int recoveredValue869 = (int)(recoveredValue868);
                  int recoveredValue870 = (int)(recoveredValue868);
                  recoveredValue669 = recoveredValue869;
                  recoveredValue670 = recoveredValue870;
                  continue looprecoveredValue671;
               }
            }
         }
      }
   }

   private byte[] spr_u2120__uFE3B_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprull {
      int recoveredValue0 = 0;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
      int recoveredValue2 = recoveredValue1.length;
      com.spire.presentation.packages.spraq recoveredValue3 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
      int recoveredValue4 = ((com.spire.presentation.packages.spraq)(recoveredValue3)).spr_u2542__uFEFF__u2014_();
      int recoveredValue5 = (recoveredValue2 + recoveredValue4);
      if (!(arg2 >= recoveredValue5)) {
         com.spire.presentation.packages.sprull recoveredValue9 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprkro.spr_u2156__u201C_((java.lang.String)(("oEMGWH\u0003OE\u0000JNSUW\u0000NUPT\u0003BF\u0000DRFAWEQ\u0000WHBN\u0003TKE\u0003mbc\u0003AMD\u0003v\u0003CLMAIMEG"))))));
         throw recoveredValue9;
      }
      com.spire.presentation.packages.sprirk recoveredValue10 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
      if (recoveredValue10 != null) {
         com.spire.presentation.packages.sprtrk recoveredValue11 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
         com.spire.presentation.packages.sprctk recoveredValue12 = (com.spire.presentation.packages.sprctk)((java.lang.Object)(recoveredValue11));
         int recoveredValue13 = ((com.spire.presentation.packages.sprctk)(recoveredValue12)).spr_u2539__u2030_();
         int recoveredValue14 = (recoveredValue13 / 8);
         byte[] recoveredValue15 = new byte[recoveredValue14];
         byte[] recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprtrk recoveredValue17 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
         int recoveredValue18 = ((com.spire.presentation.packages.sprtrk)(recoveredValue17)).spr_u2506__u2031_();
         int recoveredValue19 = (recoveredValue18 / 8);
         byte[] recoveredValue20 = new byte[recoveredValue19];
         byte[] recoveredValue21 = recoveredValue20;
         int recoveredValue22 = recoveredValue16.length;
         int recoveredValue23 = recoveredValue21.length;
         int recoveredValue24 = (recoveredValue22 + recoveredValue23);
         byte[] recoveredValue25 = new byte[recoveredValue24];
         byte[] recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.sprjs recoveredValue27 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2018_;
         int recoveredValue28 = recoveredValue26.length;
         int recoveredValue29 = ((com.spire.presentation.packages.sprjs)(recoveredValue27)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue26), (int)(0), (int)(recoveredValue28));
         int recoveredValue30 = recoveredValue16.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue16), (int)(0), (int)(recoveredValue30));
         int recoveredValue31 = recoveredValue16.length;
         int recoveredValue32 = recoveredValue21.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(recoveredValue31), (java.lang.Object)(recoveredValue21), (int)(0), (int)(recoveredValue32));
         com.spire.presentation.packages.sprtpk recoveredValue34 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue16));
         com.spire.presentation.packages.sprtpk recoveredValue35 = recoveredValue34;
         byte[] recoveredValue36 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u203C_;
         if (recoveredValue36 == null) {
            com.spire.presentation.packages.sprirk recoveredValue37 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprirk)(recoveredValue37)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue35));
            com.spire.presentation.packages.sprirk recoveredValue38 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            byte[] recoveredValue39 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue40 = recoveredValue39.length;
            int recoveredValue41 = (arg2 - recoveredValue40);
            com.spire.presentation.packages.spraq recoveredValue42 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
            int recoveredValue43 = ((com.spire.presentation.packages.spraq)(recoveredValue42)).spr_u2542__uFEFF__u2014_();
            int recoveredValue44 = (recoveredValue41 - recoveredValue43);
            int recoveredValue45 = ((com.spire.presentation.packages.sprirk)(recoveredValue38)).spr_u2584__uFEFF__u2014_((int)(recoveredValue44));
            byte[] recoveredValue46 = new byte[recoveredValue45];
            byte[] recoveredValue47 = recoveredValue46;
            com.spire.presentation.packages.sprirk recoveredValue48 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            byte[] recoveredValue49 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue50 = recoveredValue49.length;
            int recoveredValue51 = (arg1 + recoveredValue50);
            byte[] recoveredValue52 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue53 = recoveredValue52.length;
            int recoveredValue54 = (arg2 - recoveredValue53);
            com.spire.presentation.packages.spraq recoveredValue55 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
            int recoveredValue56 = ((com.spire.presentation.packages.spraq)(recoveredValue55)).spr_u2542__uFEFF__u2014_();
            int recoveredValue57 = (recoveredValue54 - recoveredValue56);
            int recoveredValue58 = ((com.spire.presentation.packages.sprirk)(recoveredValue48)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue51), (int)(recoveredValue57), (byte[])(recoveredValue47), (int)(0));
            int recoveredValue59 = recoveredValue58;
            com.spire.presentation.packages.sprtrk recoveredValue60 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
            byte[] recoveredValue61 = ((com.spire.presentation.packages.sprtrk)(recoveredValue60)).spr_u2529__u2030_();
            byte[] recoveredValue62 = recoveredValue61;
            java.lang.Object recoveredValue63 = null;
            byte[] recoveredValue64 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue65 = recoveredValue64.length;
            if (recoveredValue65 == 0) {
               int recoveredValue66 = (arg1 + arg2);
               int recoveredValue67 = recoveredValue66;
               com.spire.presentation.packages.spraq recoveredValue68 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue69 = ((com.spire.presentation.packages.spraq)(recoveredValue68)).spr_u2542__uFEFF__u2014_();
               int recoveredValue70 = (recoveredValue67 - recoveredValue69);
               byte[] recoveredValue71 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue70), (int)(recoveredValue67));
               byte[] recoveredValue72 = recoveredValue71;
               int recoveredValue73 = recoveredValue71.length;
               byte[] recoveredValue74 = new byte[recoveredValue73];
               byte[] recoveredValue75 = recoveredValue74;
               com.spire.presentation.packages.spraq recoveredValue76 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               com.spire.presentation.packages.sprtpk recoveredValue78 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue21));
               ((com.spire.presentation.packages.spraq)(recoveredValue76)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue78));
               com.spire.presentation.packages.spraq recoveredValue79 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               byte[] recoveredValue80 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
               int recoveredValue81 = recoveredValue80.length;
               int recoveredValue82 = (arg1 + recoveredValue81);
               byte[] recoveredValue83 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
               int recoveredValue84 = recoveredValue83.length;
               int recoveredValue85 = (arg2 - recoveredValue84);
               int recoveredValue86 = recoveredValue75.length;
               int recoveredValue87 = (recoveredValue85 - recoveredValue86);
               ((com.spire.presentation.packages.spraq)(recoveredValue79)).spr_u2449_((byte[])(arg0), (int)(recoveredValue82), (int)(recoveredValue87));
               if (recoveredValue62 == null) {
                  byte[] recoveredValue88 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue89 = recoveredValue88.length;
                  if (recoveredValue89 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue90 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue91 = ((com.spire.presentation.packages.spraq)(recoveredValue90)).spr_u257E_((byte[])(recoveredValue75), (int)(0));
                     boolean recoveredValue92 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue72), (byte[])(recoveredValue75));
                     if (!((recoveredValue92 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue96 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue96;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue97 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue97 != null)) {
                        return (byte[])(recoveredValue47);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue98 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue99 = ((com.spire.presentation.packages.sprirk)(recoveredValue98)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
                     int recoveredValue100 = (recoveredValue59 + recoveredValue99);
                     int recoveredValue101 = recoveredValue100;
                     byte[] recoveredValue102 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue101));
                     return (byte[])(recoveredValue102);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue103 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue104 = ((java.lang.Object[])(recoveredValue63)).length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue103)).spr_u2449_((byte[])((byte[])(recoveredValue63)), (int)(0), (int)(recoveredValue104));
                     com.spire.presentation.packages.spraq recoveredValue105 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue106 = ((com.spire.presentation.packages.spraq)(recoveredValue105)).spr_u257E_((byte[])(recoveredValue75), (int)(0));
                     boolean recoveredValue107 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue72), (byte[])(recoveredValue75));
                     if (!((recoveredValue107 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue111 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue111;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue112 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue112 != null)) {
                        return (byte[])(recoveredValue47);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue113 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue114 = ((com.spire.presentation.packages.sprirk)(recoveredValue113)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
                     int recoveredValue115 = (recoveredValue59 + recoveredValue114);
                     int recoveredValue116 = recoveredValue115;
                     byte[] recoveredValue117 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue116));
                     return (byte[])(recoveredValue117);
                  }
               } else {
                  com.spire.presentation.packages.spraq recoveredValue118 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                  int recoveredValue119 = recoveredValue62.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue118)).spr_u2449_((byte[])(recoveredValue62), (int)(0), (int)(recoveredValue119));
                  byte[] recoveredValue120 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue121 = recoveredValue120.length;
                  if (recoveredValue121 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue122 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue123 = ((com.spire.presentation.packages.spraq)(recoveredValue122)).spr_u257E_((byte[])(recoveredValue75), (int)(0));
                     boolean recoveredValue124 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue72), (byte[])(recoveredValue75));
                     if (!((recoveredValue124 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue128 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue128;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue129 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue129 != null)) {
                        return (byte[])(recoveredValue47);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue130 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue131 = ((com.spire.presentation.packages.sprirk)(recoveredValue130)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
                     int recoveredValue132 = (recoveredValue59 + recoveredValue131);
                     int recoveredValue133 = recoveredValue132;
                     byte[] recoveredValue134 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue133));
                     return (byte[])(recoveredValue134);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue135 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue136 = ((java.lang.Object[])(recoveredValue63)).length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue135)).spr_u2449_((byte[])((byte[])(recoveredValue63)), (int)(0), (int)(recoveredValue136));
                     com.spire.presentation.packages.spraq recoveredValue137 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue138 = ((com.spire.presentation.packages.spraq)(recoveredValue137)).spr_u257E_((byte[])(recoveredValue75), (int)(0));
                     boolean recoveredValue139 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue72), (byte[])(recoveredValue75));
                     if (!((recoveredValue139 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue143 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue143;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue144 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue144 != null)) {
                        return (byte[])(recoveredValue47);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue145 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue146 = ((com.spire.presentation.packages.sprirk)(recoveredValue145)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
                     int recoveredValue147 = (recoveredValue59 + recoveredValue146);
                     int recoveredValue148 = recoveredValue147;
                     byte[] recoveredValue149 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue148));
                     return (byte[])(recoveredValue149);
                  }
               }
            } else {
               byte[] recoveredValue150 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2543__u2449_((byte[])(recoveredValue62));
               byte[] recoveredValue151 = recoveredValue150;
               int recoveredValue152 = (arg1 + arg2);
               int recoveredValue153 = recoveredValue152;
               com.spire.presentation.packages.spraq recoveredValue154 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue155 = ((com.spire.presentation.packages.spraq)(recoveredValue154)).spr_u2542__uFEFF__u2014_();
               int recoveredValue156 = (recoveredValue153 - recoveredValue155);
               byte[] recoveredValue157 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue156), (int)(recoveredValue153));
               byte[] recoveredValue158 = recoveredValue157;
               int recoveredValue159 = recoveredValue157.length;
               byte[] recoveredValue160 = new byte[recoveredValue159];
               byte[] recoveredValue161 = recoveredValue160;
               com.spire.presentation.packages.spraq recoveredValue162 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               com.spire.presentation.packages.sprtpk recoveredValue164 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue21));
               ((com.spire.presentation.packages.spraq)(recoveredValue162)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue164));
               com.spire.presentation.packages.spraq recoveredValue165 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               byte[] recoveredValue166 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
               int recoveredValue167 = recoveredValue166.length;
               int recoveredValue168 = (arg1 + recoveredValue167);
               byte[] recoveredValue169 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
               int recoveredValue170 = recoveredValue169.length;
               int recoveredValue171 = (arg2 - recoveredValue170);
               int recoveredValue172 = recoveredValue161.length;
               int recoveredValue173 = (recoveredValue171 - recoveredValue172);
               ((com.spire.presentation.packages.spraq)(recoveredValue165)).spr_u2449_((byte[])(arg0), (int)(recoveredValue168), (int)(recoveredValue173));
               if (recoveredValue62 == null) {
                  byte[] recoveredValue174 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue175 = recoveredValue174.length;
                  if (recoveredValue175 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue176 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue177 = ((com.spire.presentation.packages.spraq)(recoveredValue176)).spr_u257E_((byte[])(recoveredValue161), (int)(0));
                     boolean recoveredValue178 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue158), (byte[])(recoveredValue161));
                     if (!((recoveredValue178 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue182 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue182;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue183 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue183 != null)) {
                        return (byte[])(recoveredValue47);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue184 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue185 = ((com.spire.presentation.packages.sprirk)(recoveredValue184)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
                     int recoveredValue186 = (recoveredValue59 + recoveredValue185);
                     int recoveredValue187 = recoveredValue186;
                     byte[] recoveredValue188 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue187));
                     return (byte[])(recoveredValue188);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue189 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue190 = recoveredValue151.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue189)).spr_u2449_((byte[])(recoveredValue151), (int)(0), (int)(recoveredValue190));
                     com.spire.presentation.packages.spraq recoveredValue191 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue192 = ((com.spire.presentation.packages.spraq)(recoveredValue191)).spr_u257E_((byte[])(recoveredValue161), (int)(0));
                     boolean recoveredValue193 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue158), (byte[])(recoveredValue161));
                     if (!((recoveredValue193 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue197 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue197;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue198 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue198 != null)) {
                        return (byte[])(recoveredValue47);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue199 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue200 = ((com.spire.presentation.packages.sprirk)(recoveredValue199)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
                     int recoveredValue201 = (recoveredValue59 + recoveredValue200);
                     int recoveredValue202 = recoveredValue201;
                     byte[] recoveredValue203 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue202));
                     return (byte[])(recoveredValue203);
                  }
               } else {
                  com.spire.presentation.packages.spraq recoveredValue204 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                  int recoveredValue205 = recoveredValue62.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue204)).spr_u2449_((byte[])(recoveredValue62), (int)(0), (int)(recoveredValue205));
                  byte[] recoveredValue206 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue207 = recoveredValue206.length;
                  if (recoveredValue207 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue208 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue209 = ((com.spire.presentation.packages.spraq)(recoveredValue208)).spr_u257E_((byte[])(recoveredValue161), (int)(0));
                     boolean recoveredValue210 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue158), (byte[])(recoveredValue161));
                     if (!((recoveredValue210 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue214 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue214;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue215 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue215 != null)) {
                        return (byte[])(recoveredValue47);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue216 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue217 = ((com.spire.presentation.packages.sprirk)(recoveredValue216)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
                     int recoveredValue218 = (recoveredValue59 + recoveredValue217);
                     int recoveredValue219 = recoveredValue218;
                     byte[] recoveredValue220 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue219));
                     return (byte[])(recoveredValue220);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue221 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue222 = recoveredValue151.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue221)).spr_u2449_((byte[])(recoveredValue151), (int)(0), (int)(recoveredValue222));
                     com.spire.presentation.packages.spraq recoveredValue223 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue224 = ((com.spire.presentation.packages.spraq)(recoveredValue223)).spr_u257E_((byte[])(recoveredValue161), (int)(0));
                     boolean recoveredValue225 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue158), (byte[])(recoveredValue161));
                     if (!((recoveredValue225 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue229 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue229;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue230 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue230 != null)) {
                        return (byte[])(recoveredValue47);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue231 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue232 = ((com.spire.presentation.packages.sprirk)(recoveredValue231)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
                     int recoveredValue233 = (recoveredValue59 + recoveredValue232);
                     int recoveredValue234 = recoveredValue233;
                     byte[] recoveredValue235 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue234));
                     return (byte[])(recoveredValue235);
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprkpk recoveredValue238 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue35), (byte[])((((com.spire.presentation.packages.sprvsk)(this)).spr_u203C_)));
            com.spire.presentation.packages.sprkpk recoveredValue239 = recoveredValue238;
            com.spire.presentation.packages.sprirk recoveredValue240 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprirk)(recoveredValue240)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue239));
            com.spire.presentation.packages.sprirk recoveredValue241 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            byte[] recoveredValue242 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue243 = recoveredValue242.length;
            int recoveredValue244 = (arg2 - recoveredValue243);
            com.spire.presentation.packages.spraq recoveredValue245 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
            int recoveredValue246 = ((com.spire.presentation.packages.spraq)(recoveredValue245)).spr_u2542__uFEFF__u2014_();
            int recoveredValue247 = (recoveredValue244 - recoveredValue246);
            int recoveredValue248 = ((com.spire.presentation.packages.sprirk)(recoveredValue241)).spr_u2584__uFEFF__u2014_((int)(recoveredValue247));
            byte[] recoveredValue249 = new byte[recoveredValue248];
            byte[] recoveredValue250 = recoveredValue249;
            com.spire.presentation.packages.sprirk recoveredValue251 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
            byte[] recoveredValue252 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue253 = recoveredValue252.length;
            int recoveredValue254 = (arg1 + recoveredValue253);
            byte[] recoveredValue255 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue256 = recoveredValue255.length;
            int recoveredValue257 = (arg2 - recoveredValue256);
            com.spire.presentation.packages.spraq recoveredValue258 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
            int recoveredValue259 = ((com.spire.presentation.packages.spraq)(recoveredValue258)).spr_u2542__uFEFF__u2014_();
            int recoveredValue260 = (recoveredValue257 - recoveredValue259);
            int recoveredValue261 = ((com.spire.presentation.packages.sprirk)(recoveredValue251)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue254), (int)(recoveredValue260), (byte[])(recoveredValue250), (int)(0));
            int recoveredValue262 = recoveredValue261;
            com.spire.presentation.packages.sprtrk recoveredValue263 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
            byte[] recoveredValue264 = ((com.spire.presentation.packages.sprtrk)(recoveredValue263)).spr_u2529__u2030_();
            byte[] recoveredValue265 = recoveredValue264;
            java.lang.Object recoveredValue266 = null;
            byte[] recoveredValue267 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
            int recoveredValue268 = recoveredValue267.length;
            if (recoveredValue268 == 0) {
               int recoveredValue269 = (arg1 + arg2);
               int recoveredValue270 = recoveredValue269;
               com.spire.presentation.packages.spraq recoveredValue271 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue272 = ((com.spire.presentation.packages.spraq)(recoveredValue271)).spr_u2542__uFEFF__u2014_();
               int recoveredValue273 = (recoveredValue270 - recoveredValue272);
               byte[] recoveredValue274 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue273), (int)(recoveredValue270));
               byte[] recoveredValue275 = recoveredValue274;
               int recoveredValue276 = recoveredValue274.length;
               byte[] recoveredValue277 = new byte[recoveredValue276];
               byte[] recoveredValue278 = recoveredValue277;
               com.spire.presentation.packages.spraq recoveredValue279 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               com.spire.presentation.packages.sprtpk recoveredValue281 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue21));
               ((com.spire.presentation.packages.spraq)(recoveredValue279)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue281));
               com.spire.presentation.packages.spraq recoveredValue282 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               byte[] recoveredValue283 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
               int recoveredValue284 = recoveredValue283.length;
               int recoveredValue285 = (arg1 + recoveredValue284);
               byte[] recoveredValue286 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
               int recoveredValue287 = recoveredValue286.length;
               int recoveredValue288 = (arg2 - recoveredValue287);
               int recoveredValue289 = recoveredValue278.length;
               int recoveredValue290 = (recoveredValue288 - recoveredValue289);
               ((com.spire.presentation.packages.spraq)(recoveredValue282)).spr_u2449_((byte[])(arg0), (int)(recoveredValue285), (int)(recoveredValue290));
               if (recoveredValue265 == null) {
                  byte[] recoveredValue291 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue292 = recoveredValue291.length;
                  if (recoveredValue292 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue293 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue294 = ((com.spire.presentation.packages.spraq)(recoveredValue293)).spr_u257E_((byte[])(recoveredValue278), (int)(0));
                     boolean recoveredValue295 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue275), (byte[])(recoveredValue278));
                     if (!((recoveredValue295 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue299 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue299;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue300 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue300 != null)) {
                        return (byte[])(recoveredValue250);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue301 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue302 = ((com.spire.presentation.packages.sprirk)(recoveredValue301)).spr_u257E_((byte[])(recoveredValue250), (int)(recoveredValue262));
                     int recoveredValue303 = (recoveredValue262 + recoveredValue302);
                     int recoveredValue304 = recoveredValue303;
                     byte[] recoveredValue305 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue250), (int)(0), (int)(recoveredValue304));
                     return (byte[])(recoveredValue305);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue306 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue307 = ((java.lang.Object[])(recoveredValue266)).length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue306)).spr_u2449_((byte[])((byte[])(recoveredValue266)), (int)(0), (int)(recoveredValue307));
                     com.spire.presentation.packages.spraq recoveredValue308 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue309 = ((com.spire.presentation.packages.spraq)(recoveredValue308)).spr_u257E_((byte[])(recoveredValue278), (int)(0));
                     boolean recoveredValue310 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue275), (byte[])(recoveredValue278));
                     if (!((recoveredValue310 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue314 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue314;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue315 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue315 != null)) {
                        return (byte[])(recoveredValue250);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue316 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue317 = ((com.spire.presentation.packages.sprirk)(recoveredValue316)).spr_u257E_((byte[])(recoveredValue250), (int)(recoveredValue262));
                     int recoveredValue318 = (recoveredValue262 + recoveredValue317);
                     int recoveredValue319 = recoveredValue318;
                     byte[] recoveredValue320 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue250), (int)(0), (int)(recoveredValue319));
                     return (byte[])(recoveredValue320);
                  }
               } else {
                  com.spire.presentation.packages.spraq recoveredValue321 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                  int recoveredValue322 = recoveredValue265.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue321)).spr_u2449_((byte[])(recoveredValue265), (int)(0), (int)(recoveredValue322));
                  byte[] recoveredValue323 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue324 = recoveredValue323.length;
                  if (recoveredValue324 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue325 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue326 = ((com.spire.presentation.packages.spraq)(recoveredValue325)).spr_u257E_((byte[])(recoveredValue278), (int)(0));
                     boolean recoveredValue327 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue275), (byte[])(recoveredValue278));
                     if (!((recoveredValue327 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue331 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue331;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue332 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue332 != null)) {
                        return (byte[])(recoveredValue250);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue333 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue334 = ((com.spire.presentation.packages.sprirk)(recoveredValue333)).spr_u257E_((byte[])(recoveredValue250), (int)(recoveredValue262));
                     int recoveredValue335 = (recoveredValue262 + recoveredValue334);
                     int recoveredValue336 = recoveredValue335;
                     byte[] recoveredValue337 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue250), (int)(0), (int)(recoveredValue336));
                     return (byte[])(recoveredValue337);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue338 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue339 = ((java.lang.Object[])(recoveredValue266)).length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue338)).spr_u2449_((byte[])((byte[])(recoveredValue266)), (int)(0), (int)(recoveredValue339));
                     com.spire.presentation.packages.spraq recoveredValue340 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue341 = ((com.spire.presentation.packages.spraq)(recoveredValue340)).spr_u257E_((byte[])(recoveredValue278), (int)(0));
                     boolean recoveredValue342 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue275), (byte[])(recoveredValue278));
                     if (!((recoveredValue342 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue346 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue346;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue347 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue347 != null)) {
                        return (byte[])(recoveredValue250);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue348 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue349 = ((com.spire.presentation.packages.sprirk)(recoveredValue348)).spr_u257E_((byte[])(recoveredValue250), (int)(recoveredValue262));
                     int recoveredValue350 = (recoveredValue262 + recoveredValue349);
                     int recoveredValue351 = recoveredValue350;
                     byte[] recoveredValue352 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue250), (int)(0), (int)(recoveredValue351));
                     return (byte[])(recoveredValue352);
                  }
               }
            } else {
               byte[] recoveredValue353 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2543__u2449_((byte[])(recoveredValue265));
               byte[] recoveredValue354 = recoveredValue353;
               int recoveredValue355 = (arg1 + arg2);
               int recoveredValue356 = recoveredValue355;
               com.spire.presentation.packages.spraq recoveredValue357 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               int recoveredValue358 = ((com.spire.presentation.packages.spraq)(recoveredValue357)).spr_u2542__uFEFF__u2014_();
               int recoveredValue359 = (recoveredValue356 - recoveredValue358);
               byte[] recoveredValue360 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue359), (int)(recoveredValue356));
               byte[] recoveredValue361 = recoveredValue360;
               int recoveredValue362 = recoveredValue360.length;
               byte[] recoveredValue363 = new byte[recoveredValue362];
               byte[] recoveredValue364 = recoveredValue363;
               com.spire.presentation.packages.spraq recoveredValue365 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               com.spire.presentation.packages.sprtpk recoveredValue367 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue21));
               ((com.spire.presentation.packages.spraq)(recoveredValue365)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue367));
               com.spire.presentation.packages.spraq recoveredValue368 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
               byte[] recoveredValue369 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
               int recoveredValue370 = recoveredValue369.length;
               int recoveredValue371 = (arg1 + recoveredValue370);
               byte[] recoveredValue372 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
               int recoveredValue373 = recoveredValue372.length;
               int recoveredValue374 = (arg2 - recoveredValue373);
               int recoveredValue375 = recoveredValue364.length;
               int recoveredValue376 = (recoveredValue374 - recoveredValue375);
               ((com.spire.presentation.packages.spraq)(recoveredValue368)).spr_u2449_((byte[])(arg0), (int)(recoveredValue371), (int)(recoveredValue376));
               if (recoveredValue265 == null) {
                  byte[] recoveredValue377 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue378 = recoveredValue377.length;
                  if (recoveredValue378 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue379 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue380 = ((com.spire.presentation.packages.spraq)(recoveredValue379)).spr_u257E_((byte[])(recoveredValue364), (int)(0));
                     boolean recoveredValue381 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue361), (byte[])(recoveredValue364));
                     if (!((recoveredValue381 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue385 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue385;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue386 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue386 != null)) {
                        return (byte[])(recoveredValue250);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue387 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue388 = ((com.spire.presentation.packages.sprirk)(recoveredValue387)).spr_u257E_((byte[])(recoveredValue250), (int)(recoveredValue262));
                     int recoveredValue389 = (recoveredValue262 + recoveredValue388);
                     int recoveredValue390 = recoveredValue389;
                     byte[] recoveredValue391 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue250), (int)(0), (int)(recoveredValue390));
                     return (byte[])(recoveredValue391);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue392 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue393 = recoveredValue354.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue392)).spr_u2449_((byte[])(recoveredValue354), (int)(0), (int)(recoveredValue393));
                     com.spire.presentation.packages.spraq recoveredValue394 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue395 = ((com.spire.presentation.packages.spraq)(recoveredValue394)).spr_u257E_((byte[])(recoveredValue364), (int)(0));
                     boolean recoveredValue396 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue361), (byte[])(recoveredValue364));
                     if (!((recoveredValue396 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue400 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue400;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue401 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue401 != null)) {
                        return (byte[])(recoveredValue250);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue402 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue403 = ((com.spire.presentation.packages.sprirk)(recoveredValue402)).spr_u257E_((byte[])(recoveredValue250), (int)(recoveredValue262));
                     int recoveredValue404 = (recoveredValue262 + recoveredValue403);
                     int recoveredValue405 = recoveredValue404;
                     byte[] recoveredValue406 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue250), (int)(0), (int)(recoveredValue405));
                     return (byte[])(recoveredValue406);
                  }
               } else {
                  com.spire.presentation.packages.spraq recoveredValue407 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                  int recoveredValue408 = recoveredValue265.length;
                  ((com.spire.presentation.packages.spraq)(recoveredValue407)).spr_u2449_((byte[])(recoveredValue265), (int)(0), (int)(recoveredValue408));
                  byte[] recoveredValue409 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue410 = recoveredValue409.length;
                  if (recoveredValue410 == 0) {
                     com.spire.presentation.packages.spraq recoveredValue411 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue412 = ((com.spire.presentation.packages.spraq)(recoveredValue411)).spr_u257E_((byte[])(recoveredValue364), (int)(0));
                     boolean recoveredValue413 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue361), (byte[])(recoveredValue364));
                     if (!((recoveredValue413 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue417 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue417;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue418 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue418 != null)) {
                        return (byte[])(recoveredValue250);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue419 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue420 = ((com.spire.presentation.packages.sprirk)(recoveredValue419)).spr_u257E_((byte[])(recoveredValue250), (int)(recoveredValue262));
                     int recoveredValue421 = (recoveredValue262 + recoveredValue420);
                     int recoveredValue422 = recoveredValue421;
                     byte[] recoveredValue423 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue250), (int)(0), (int)(recoveredValue422));
                     return (byte[])(recoveredValue423);
                  } else {
                     com.spire.presentation.packages.spraq recoveredValue424 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue425 = recoveredValue354.length;
                     ((com.spire.presentation.packages.spraq)(recoveredValue424)).spr_u2449_((byte[])(recoveredValue354), (int)(0), (int)(recoveredValue425));
                     com.spire.presentation.packages.spraq recoveredValue426 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue427 = ((com.spire.presentation.packages.spraq)(recoveredValue426)).spr_u257E_((byte[])(recoveredValue364), (int)(0));
                     boolean recoveredValue428 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue361), (byte[])(recoveredValue364));
                     if (!((recoveredValue428 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprull recoveredValue432 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                        throw recoveredValue432;
                     }
                     com.spire.presentation.packages.sprirk recoveredValue433 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     if (!(recoveredValue433 != null)) {
                        return (byte[])(recoveredValue250);
                     }
                     com.spire.presentation.packages.sprirk recoveredValue434 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                     int recoveredValue435 = ((com.spire.presentation.packages.sprirk)(recoveredValue434)).spr_u257E_((byte[])(recoveredValue250), (int)(recoveredValue262));
                     int recoveredValue436 = (recoveredValue262 + recoveredValue435);
                     int recoveredValue437 = recoveredValue436;
                     byte[] recoveredValue438 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue250), (int)(0), (int)(recoveredValue437));
                     return (byte[])(recoveredValue438);
                  }
               }
            }
         }
      } else {
         byte[] recoveredValue439 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
         int recoveredValue440 = recoveredValue439.length;
         int recoveredValue441 = (arg2 - recoveredValue440);
         com.spire.presentation.packages.spraq recoveredValue442 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
         int recoveredValue443 = ((com.spire.presentation.packages.spraq)(recoveredValue442)).spr_u2542__uFEFF__u2014_();
         int recoveredValue444 = (recoveredValue441 - recoveredValue443);
         byte[] recoveredValue445 = new byte[recoveredValue444];
         byte[] recoveredValue446 = recoveredValue445;
         com.spire.presentation.packages.sprtrk recoveredValue447 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
         int recoveredValue448 = ((com.spire.presentation.packages.sprtrk)(recoveredValue447)).spr_u2506__u2031_();
         int recoveredValue449 = (recoveredValue448 / 8);
         byte[] recoveredValue450 = new byte[recoveredValue449];
         byte[] recoveredValue451 = recoveredValue450;
         int recoveredValue452 = recoveredValue446.length;
         int recoveredValue453 = recoveredValue451.length;
         int recoveredValue454 = (recoveredValue452 + recoveredValue453);
         byte[] recoveredValue455 = new byte[recoveredValue454];
         byte[] recoveredValue456 = recoveredValue455;
         com.spire.presentation.packages.sprjs recoveredValue457 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2018_;
         int recoveredValue458 = recoveredValue456.length;
         int recoveredValue459 = ((com.spire.presentation.packages.sprjs)(recoveredValue457)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue456), (int)(0), (int)(recoveredValue458));
         byte[] recoveredValue460 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
         int recoveredValue461 = recoveredValue460.length;
         if (recoveredValue461 == 0) {
            int recoveredValue462 = recoveredValue446.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue456), (int)(0), (java.lang.Object)(recoveredValue446), (int)(0), (int)(recoveredValue462));
            int recoveredValue463 = recoveredValue446.length;
            int recoveredValue464 = recoveredValue451.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue456), (int)(recoveredValue463), (java.lang.Object)(recoveredValue451), (int)(0), (int)(recoveredValue464));
            int recoveredValue465 = recoveredValue446.length;
            byte[] recoveredValue466 = new byte[recoveredValue465];
            byte[] recoveredValue467 = recoveredValue466;
            int recoveredValue468 = 0;
            int recoveredValue469 = (int)(recoveredValue468);
            int recoveredValue470 = (int)(0);
            looprecoveredValue471: while (true) {
               int recoveredValue472 = recoveredValue446.length;
               if (recoveredValue470 == recoveredValue472) {
                  com.spire.presentation.packages.sprtrk recoveredValue473 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
                  byte[] recoveredValue474 = ((com.spire.presentation.packages.sprtrk)(recoveredValue473)).spr_u2529__u2030_();
                  byte[] recoveredValue475 = recoveredValue474;
                  java.lang.Object recoveredValue476 = null;
                  byte[] recoveredValue477 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue478 = recoveredValue477.length;
                  if (recoveredValue478 == 0) {
                     int recoveredValue479 = (arg1 + arg2);
                     int recoveredValue480 = recoveredValue479;
                     com.spire.presentation.packages.spraq recoveredValue481 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue482 = ((com.spire.presentation.packages.spraq)(recoveredValue481)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue483 = (recoveredValue480 - recoveredValue482);
                     byte[] recoveredValue484 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue483), (int)(recoveredValue480));
                     byte[] recoveredValue485 = recoveredValue484;
                     int recoveredValue486 = recoveredValue484.length;
                     byte[] recoveredValue487 = new byte[recoveredValue486];
                     byte[] recoveredValue488 = recoveredValue487;
                     com.spire.presentation.packages.spraq recoveredValue489 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtpk recoveredValue491 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue451));
                     ((com.spire.presentation.packages.spraq)(recoveredValue489)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue491));
                     com.spire.presentation.packages.spraq recoveredValue492 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     byte[] recoveredValue493 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue494 = recoveredValue493.length;
                     int recoveredValue495 = (arg1 + recoveredValue494);
                     byte[] recoveredValue496 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue497 = recoveredValue496.length;
                     int recoveredValue498 = (arg2 - recoveredValue497);
                     int recoveredValue499 = recoveredValue488.length;
                     int recoveredValue500 = (recoveredValue498 - recoveredValue499);
                     ((com.spire.presentation.packages.spraq)(recoveredValue492)).spr_u2449_((byte[])(arg0), (int)(recoveredValue495), (int)(recoveredValue500));
                     if (recoveredValue475 == null) {
                        byte[] recoveredValue501 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue502 = recoveredValue501.length;
                        if (recoveredValue502 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue503 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue504 = ((com.spire.presentation.packages.spraq)(recoveredValue503)).spr_u257E_((byte[])(recoveredValue488), (int)(0));
                           boolean recoveredValue505 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue485), (byte[])(recoveredValue488));
                           if (!((recoveredValue505 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue509 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue509;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue510 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue510 != null)) {
                              return (byte[])(recoveredValue467);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue511 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue512 = ((com.spire.presentation.packages.sprirk)(recoveredValue511)).spr_u257E_((byte[])(recoveredValue467), (int)(recoveredValue0));
                           int recoveredValue513 = (recoveredValue0 + recoveredValue512);
                           int recoveredValue514 = recoveredValue513;
                           byte[] recoveredValue515 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue514));
                           return (byte[])(recoveredValue515);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue516 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue517 = ((java.lang.Object[])(recoveredValue476)).length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue516)).spr_u2449_((byte[])((byte[])(recoveredValue476)), (int)(0), (int)(recoveredValue517));
                           com.spire.presentation.packages.spraq recoveredValue518 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue519 = ((com.spire.presentation.packages.spraq)(recoveredValue518)).spr_u257E_((byte[])(recoveredValue488), (int)(0));
                           boolean recoveredValue520 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue485), (byte[])(recoveredValue488));
                           if (!((recoveredValue520 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue524 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue524;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue525 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue525 != null)) {
                              return (byte[])(recoveredValue467);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue526 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue527 = ((com.spire.presentation.packages.sprirk)(recoveredValue526)).spr_u257E_((byte[])(recoveredValue467), (int)(recoveredValue0));
                           int recoveredValue528 = (recoveredValue0 + recoveredValue527);
                           int recoveredValue529 = recoveredValue528;
                           byte[] recoveredValue530 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue529));
                           return (byte[])(recoveredValue530);
                        }
                     } else {
                        com.spire.presentation.packages.spraq recoveredValue531 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                        int recoveredValue532 = recoveredValue475.length;
                        ((com.spire.presentation.packages.spraq)(recoveredValue531)).spr_u2449_((byte[])(recoveredValue475), (int)(0), (int)(recoveredValue532));
                        byte[] recoveredValue533 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue534 = recoveredValue533.length;
                        if (recoveredValue534 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue535 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue536 = ((com.spire.presentation.packages.spraq)(recoveredValue535)).spr_u257E_((byte[])(recoveredValue488), (int)(0));
                           boolean recoveredValue537 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue485), (byte[])(recoveredValue488));
                           if (!((recoveredValue537 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue541 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue541;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue542 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue542 != null)) {
                              return (byte[])(recoveredValue467);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue543 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue544 = ((com.spire.presentation.packages.sprirk)(recoveredValue543)).spr_u257E_((byte[])(recoveredValue467), (int)(recoveredValue0));
                           int recoveredValue545 = (recoveredValue0 + recoveredValue544);
                           int recoveredValue546 = recoveredValue545;
                           byte[] recoveredValue547 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue546));
                           return (byte[])(recoveredValue547);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue548 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue549 = ((java.lang.Object[])(recoveredValue476)).length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue548)).spr_u2449_((byte[])((byte[])(recoveredValue476)), (int)(0), (int)(recoveredValue549));
                           com.spire.presentation.packages.spraq recoveredValue550 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue551 = ((com.spire.presentation.packages.spraq)(recoveredValue550)).spr_u257E_((byte[])(recoveredValue488), (int)(0));
                           boolean recoveredValue552 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue485), (byte[])(recoveredValue488));
                           if (!((recoveredValue552 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue556 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue556;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue557 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue557 != null)) {
                              return (byte[])(recoveredValue467);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue558 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue559 = ((com.spire.presentation.packages.sprirk)(recoveredValue558)).spr_u257E_((byte[])(recoveredValue467), (int)(recoveredValue0));
                           int recoveredValue560 = (recoveredValue0 + recoveredValue559);
                           int recoveredValue561 = recoveredValue560;
                           byte[] recoveredValue562 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue561));
                           return (byte[])(recoveredValue562);
                        }
                     }
                  } else {
                     byte[] recoveredValue563 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2543__u2449_((byte[])(recoveredValue475));
                     byte[] recoveredValue564 = recoveredValue563;
                     int recoveredValue565 = (arg1 + arg2);
                     int recoveredValue566 = recoveredValue565;
                     com.spire.presentation.packages.spraq recoveredValue567 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue568 = ((com.spire.presentation.packages.spraq)(recoveredValue567)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue569 = (recoveredValue566 - recoveredValue568);
                     byte[] recoveredValue570 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue569), (int)(recoveredValue566));
                     byte[] recoveredValue571 = recoveredValue570;
                     int recoveredValue572 = recoveredValue570.length;
                     byte[] recoveredValue573 = new byte[recoveredValue572];
                     byte[] recoveredValue574 = recoveredValue573;
                     com.spire.presentation.packages.spraq recoveredValue575 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtpk recoveredValue577 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue451));
                     ((com.spire.presentation.packages.spraq)(recoveredValue575)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue577));
                     com.spire.presentation.packages.spraq recoveredValue578 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     byte[] recoveredValue579 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue580 = recoveredValue579.length;
                     int recoveredValue581 = (arg1 + recoveredValue580);
                     byte[] recoveredValue582 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue583 = recoveredValue582.length;
                     int recoveredValue584 = (arg2 - recoveredValue583);
                     int recoveredValue585 = recoveredValue574.length;
                     int recoveredValue586 = (recoveredValue584 - recoveredValue585);
                     ((com.spire.presentation.packages.spraq)(recoveredValue578)).spr_u2449_((byte[])(arg0), (int)(recoveredValue581), (int)(recoveredValue586));
                     if (recoveredValue475 == null) {
                        byte[] recoveredValue587 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue588 = recoveredValue587.length;
                        if (recoveredValue588 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue589 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue590 = ((com.spire.presentation.packages.spraq)(recoveredValue589)).spr_u257E_((byte[])(recoveredValue574), (int)(0));
                           boolean recoveredValue591 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue571), (byte[])(recoveredValue574));
                           if (!((recoveredValue591 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue595 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue595;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue596 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue596 != null)) {
                              return (byte[])(recoveredValue467);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue597 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue598 = ((com.spire.presentation.packages.sprirk)(recoveredValue597)).spr_u257E_((byte[])(recoveredValue467), (int)(recoveredValue0));
                           int recoveredValue599 = (recoveredValue0 + recoveredValue598);
                           int recoveredValue600 = recoveredValue599;
                           byte[] recoveredValue601 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue600));
                           return (byte[])(recoveredValue601);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue602 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue603 = recoveredValue564.length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue602)).spr_u2449_((byte[])(recoveredValue564), (int)(0), (int)(recoveredValue603));
                           com.spire.presentation.packages.spraq recoveredValue604 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue605 = ((com.spire.presentation.packages.spraq)(recoveredValue604)).spr_u257E_((byte[])(recoveredValue574), (int)(0));
                           boolean recoveredValue606 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue571), (byte[])(recoveredValue574));
                           if (!((recoveredValue606 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue610 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue610;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue611 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue611 != null)) {
                              return (byte[])(recoveredValue467);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue612 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue613 = ((com.spire.presentation.packages.sprirk)(recoveredValue612)).spr_u257E_((byte[])(recoveredValue467), (int)(recoveredValue0));
                           int recoveredValue614 = (recoveredValue0 + recoveredValue613);
                           int recoveredValue615 = recoveredValue614;
                           byte[] recoveredValue616 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue615));
                           return (byte[])(recoveredValue616);
                        }
                     } else {
                        com.spire.presentation.packages.spraq recoveredValue617 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                        int recoveredValue618 = recoveredValue475.length;
                        ((com.spire.presentation.packages.spraq)(recoveredValue617)).spr_u2449_((byte[])(recoveredValue475), (int)(0), (int)(recoveredValue618));
                        byte[] recoveredValue619 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue620 = recoveredValue619.length;
                        if (recoveredValue620 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue621 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue622 = ((com.spire.presentation.packages.spraq)(recoveredValue621)).spr_u257E_((byte[])(recoveredValue574), (int)(0));
                           boolean recoveredValue623 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue571), (byte[])(recoveredValue574));
                           if (!((recoveredValue623 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue627 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue627;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue628 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue628 != null)) {
                              return (byte[])(recoveredValue467);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue629 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue630 = ((com.spire.presentation.packages.sprirk)(recoveredValue629)).spr_u257E_((byte[])(recoveredValue467), (int)(recoveredValue0));
                           int recoveredValue631 = (recoveredValue0 + recoveredValue630);
                           int recoveredValue632 = recoveredValue631;
                           byte[] recoveredValue633 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue632));
                           return (byte[])(recoveredValue633);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue634 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue635 = recoveredValue564.length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue634)).spr_u2449_((byte[])(recoveredValue564), (int)(0), (int)(recoveredValue635));
                           com.spire.presentation.packages.spraq recoveredValue636 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue637 = ((com.spire.presentation.packages.spraq)(recoveredValue636)).spr_u257E_((byte[])(recoveredValue574), (int)(0));
                           boolean recoveredValue638 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue571), (byte[])(recoveredValue574));
                           if (!((recoveredValue638 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue642 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue642;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue643 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue643 != null)) {
                              return (byte[])(recoveredValue467);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue644 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue645 = ((com.spire.presentation.packages.sprirk)(recoveredValue644)).spr_u257E_((byte[])(recoveredValue467), (int)(recoveredValue0));
                           int recoveredValue646 = (recoveredValue0 + recoveredValue645);
                           int recoveredValue647 = recoveredValue646;
                           byte[] recoveredValue648 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue467), (int)(0), (int)(recoveredValue647));
                           return (byte[])(recoveredValue648);
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue649 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue650 = recoveredValue649.length;
                  int recoveredValue651 = (arg1 + recoveredValue650);
                  int recoveredValue652 = (recoveredValue651 + recoveredValue469);
                  byte recoveredValue653 = arg0[recoveredValue652];
                  byte recoveredValue654 = recoveredValue446[recoveredValue469];
                  int recoveredValue655 = (recoveredValue653 ^ recoveredValue654);
                  byte recoveredValue656 = (byte)(recoveredValue655);
                  int recoveredValue657 = recoveredValue469 + (1);
                  recoveredValue467[recoveredValue469] = recoveredValue656;
                  int recoveredValue658 = (int)(recoveredValue657);
                  int recoveredValue659 = (int)(recoveredValue657);
                  recoveredValue469 = recoveredValue658;
                  recoveredValue470 = recoveredValue659;
                  continue looprecoveredValue471;
               }
            }
         } else {
            int recoveredValue660 = recoveredValue451.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue456), (int)(0), (java.lang.Object)(recoveredValue451), (int)(0), (int)(recoveredValue660));
            int recoveredValue661 = recoveredValue451.length;
            int recoveredValue662 = recoveredValue446.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue456), (int)(recoveredValue661), (java.lang.Object)(recoveredValue446), (int)(0), (int)(recoveredValue662));
            int recoveredValue663 = recoveredValue446.length;
            byte[] recoveredValue664 = new byte[recoveredValue663];
            byte[] recoveredValue665 = recoveredValue664;
            int recoveredValue666 = 0;
            int recoveredValue667 = (int)(recoveredValue666);
            int recoveredValue668 = (int)(0);
            looprecoveredValue669: while (true) {
               int recoveredValue670 = recoveredValue446.length;
               if (recoveredValue668 == recoveredValue670) {
                  com.spire.presentation.packages.sprtrk recoveredValue671 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2021_;
                  byte[] recoveredValue672 = ((com.spire.presentation.packages.sprtrk)(recoveredValue671)).spr_u2529__u2030_();
                  byte[] recoveredValue673 = recoveredValue672;
                  java.lang.Object recoveredValue674 = null;
                  byte[] recoveredValue675 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue676 = recoveredValue675.length;
                  if (recoveredValue676 == 0) {
                     int recoveredValue677 = (arg1 + arg2);
                     int recoveredValue678 = recoveredValue677;
                     com.spire.presentation.packages.spraq recoveredValue679 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue680 = ((com.spire.presentation.packages.spraq)(recoveredValue679)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue681 = (recoveredValue678 - recoveredValue680);
                     byte[] recoveredValue682 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue681), (int)(recoveredValue678));
                     byte[] recoveredValue683 = recoveredValue682;
                     int recoveredValue684 = recoveredValue682.length;
                     byte[] recoveredValue685 = new byte[recoveredValue684];
                     byte[] recoveredValue686 = recoveredValue685;
                     com.spire.presentation.packages.spraq recoveredValue687 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtpk recoveredValue689 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue451));
                     ((com.spire.presentation.packages.spraq)(recoveredValue687)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue689));
                     com.spire.presentation.packages.spraq recoveredValue690 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     byte[] recoveredValue691 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue692 = recoveredValue691.length;
                     int recoveredValue693 = (arg1 + recoveredValue692);
                     byte[] recoveredValue694 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue695 = recoveredValue694.length;
                     int recoveredValue696 = (arg2 - recoveredValue695);
                     int recoveredValue697 = recoveredValue686.length;
                     int recoveredValue698 = (recoveredValue696 - recoveredValue697);
                     ((com.spire.presentation.packages.spraq)(recoveredValue690)).spr_u2449_((byte[])(arg0), (int)(recoveredValue693), (int)(recoveredValue698));
                     if (recoveredValue673 == null) {
                        byte[] recoveredValue699 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue700 = recoveredValue699.length;
                        if (recoveredValue700 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue701 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue702 = ((com.spire.presentation.packages.spraq)(recoveredValue701)).spr_u257E_((byte[])(recoveredValue686), (int)(0));
                           boolean recoveredValue703 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue683), (byte[])(recoveredValue686));
                           if (!((recoveredValue703 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue707 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue707;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue708 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue708 != null)) {
                              return (byte[])(recoveredValue665);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue709 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue710 = ((com.spire.presentation.packages.sprirk)(recoveredValue709)).spr_u257E_((byte[])(recoveredValue665), (int)(recoveredValue0));
                           int recoveredValue711 = (recoveredValue0 + recoveredValue710);
                           int recoveredValue712 = recoveredValue711;
                           byte[] recoveredValue713 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue665), (int)(0), (int)(recoveredValue712));
                           return (byte[])(recoveredValue713);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue714 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue715 = ((java.lang.Object[])(recoveredValue674)).length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue714)).spr_u2449_((byte[])((byte[])(recoveredValue674)), (int)(0), (int)(recoveredValue715));
                           com.spire.presentation.packages.spraq recoveredValue716 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue717 = ((com.spire.presentation.packages.spraq)(recoveredValue716)).spr_u257E_((byte[])(recoveredValue686), (int)(0));
                           boolean recoveredValue718 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue683), (byte[])(recoveredValue686));
                           if (!((recoveredValue718 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue722 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue722;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue723 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue723 != null)) {
                              return (byte[])(recoveredValue665);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue724 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue725 = ((com.spire.presentation.packages.sprirk)(recoveredValue724)).spr_u257E_((byte[])(recoveredValue665), (int)(recoveredValue0));
                           int recoveredValue726 = (recoveredValue0 + recoveredValue725);
                           int recoveredValue727 = recoveredValue726;
                           byte[] recoveredValue728 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue665), (int)(0), (int)(recoveredValue727));
                           return (byte[])(recoveredValue728);
                        }
                     } else {
                        com.spire.presentation.packages.spraq recoveredValue729 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                        int recoveredValue730 = recoveredValue673.length;
                        ((com.spire.presentation.packages.spraq)(recoveredValue729)).spr_u2449_((byte[])(recoveredValue673), (int)(0), (int)(recoveredValue730));
                        byte[] recoveredValue731 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue732 = recoveredValue731.length;
                        if (recoveredValue732 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue733 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue734 = ((com.spire.presentation.packages.spraq)(recoveredValue733)).spr_u257E_((byte[])(recoveredValue686), (int)(0));
                           boolean recoveredValue735 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue683), (byte[])(recoveredValue686));
                           if (!((recoveredValue735 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue739 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue739;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue740 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue740 != null)) {
                              return (byte[])(recoveredValue665);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue741 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue742 = ((com.spire.presentation.packages.sprirk)(recoveredValue741)).spr_u257E_((byte[])(recoveredValue665), (int)(recoveredValue0));
                           int recoveredValue743 = (recoveredValue0 + recoveredValue742);
                           int recoveredValue744 = recoveredValue743;
                           byte[] recoveredValue745 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue665), (int)(0), (int)(recoveredValue744));
                           return (byte[])(recoveredValue745);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue746 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue747 = ((java.lang.Object[])(recoveredValue674)).length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue746)).spr_u2449_((byte[])((byte[])(recoveredValue674)), (int)(0), (int)(recoveredValue747));
                           com.spire.presentation.packages.spraq recoveredValue748 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue749 = ((com.spire.presentation.packages.spraq)(recoveredValue748)).spr_u257E_((byte[])(recoveredValue686), (int)(0));
                           boolean recoveredValue750 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue683), (byte[])(recoveredValue686));
                           if (!((recoveredValue750 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue754 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue754;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue755 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue755 != null)) {
                              return (byte[])(recoveredValue665);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue756 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue757 = ((com.spire.presentation.packages.sprirk)(recoveredValue756)).spr_u257E_((byte[])(recoveredValue665), (int)(recoveredValue0));
                           int recoveredValue758 = (recoveredValue0 + recoveredValue757);
                           int recoveredValue759 = recoveredValue758;
                           byte[] recoveredValue760 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue665), (int)(0), (int)(recoveredValue759));
                           return (byte[])(recoveredValue760);
                        }
                     }
                  } else {
                     byte[] recoveredValue761 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2543__u2449_((byte[])(recoveredValue673));
                     byte[] recoveredValue762 = recoveredValue761;
                     int recoveredValue763 = (arg1 + arg2);
                     int recoveredValue764 = recoveredValue763;
                     com.spire.presentation.packages.spraq recoveredValue765 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     int recoveredValue766 = ((com.spire.presentation.packages.spraq)(recoveredValue765)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue767 = (recoveredValue764 - recoveredValue766);
                     byte[] recoveredValue768 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue767), (int)(recoveredValue764));
                     byte[] recoveredValue769 = recoveredValue768;
                     int recoveredValue770 = recoveredValue768.length;
                     byte[] recoveredValue771 = new byte[recoveredValue770];
                     byte[] recoveredValue772 = recoveredValue771;
                     com.spire.presentation.packages.spraq recoveredValue773 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprtpk recoveredValue775 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue451));
                     ((com.spire.presentation.packages.spraq)(recoveredValue773)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue775));
                     com.spire.presentation.packages.spraq recoveredValue776 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                     byte[] recoveredValue777 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue778 = recoveredValue777.length;
                     int recoveredValue779 = (arg1 + recoveredValue778);
                     byte[] recoveredValue780 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                     int recoveredValue781 = recoveredValue780.length;
                     int recoveredValue782 = (arg2 - recoveredValue781);
                     int recoveredValue783 = recoveredValue772.length;
                     int recoveredValue784 = (recoveredValue782 - recoveredValue783);
                     ((com.spire.presentation.packages.spraq)(recoveredValue776)).spr_u2449_((byte[])(arg0), (int)(recoveredValue779), (int)(recoveredValue784));
                     if (recoveredValue673 == null) {
                        byte[] recoveredValue785 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue786 = recoveredValue785.length;
                        if (recoveredValue786 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue787 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue788 = ((com.spire.presentation.packages.spraq)(recoveredValue787)).spr_u257E_((byte[])(recoveredValue772), (int)(0));
                           boolean recoveredValue789 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue769), (byte[])(recoveredValue772));
                           if (!((recoveredValue789 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue793 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue793;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue794 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue794 != null)) {
                              return (byte[])(recoveredValue665);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue795 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue796 = ((com.spire.presentation.packages.sprirk)(recoveredValue795)).spr_u257E_((byte[])(recoveredValue665), (int)(recoveredValue0));
                           int recoveredValue797 = (recoveredValue0 + recoveredValue796);
                           int recoveredValue798 = recoveredValue797;
                           byte[] recoveredValue799 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue665), (int)(0), (int)(recoveredValue798));
                           return (byte[])(recoveredValue799);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue800 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue801 = recoveredValue762.length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue800)).spr_u2449_((byte[])(recoveredValue762), (int)(0), (int)(recoveredValue801));
                           com.spire.presentation.packages.spraq recoveredValue802 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue803 = ((com.spire.presentation.packages.spraq)(recoveredValue802)).spr_u257E_((byte[])(recoveredValue772), (int)(0));
                           boolean recoveredValue804 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue769), (byte[])(recoveredValue772));
                           if (!((recoveredValue804 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue808 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue808;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue809 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue809 != null)) {
                              return (byte[])(recoveredValue665);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue810 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue811 = ((com.spire.presentation.packages.sprirk)(recoveredValue810)).spr_u257E_((byte[])(recoveredValue665), (int)(recoveredValue0));
                           int recoveredValue812 = (recoveredValue0 + recoveredValue811);
                           int recoveredValue813 = recoveredValue812;
                           byte[] recoveredValue814 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue665), (int)(0), (int)(recoveredValue813));
                           return (byte[])(recoveredValue814);
                        }
                     } else {
                        com.spire.presentation.packages.spraq recoveredValue815 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                        int recoveredValue816 = recoveredValue673.length;
                        ((com.spire.presentation.packages.spraq)(recoveredValue815)).spr_u2449_((byte[])(recoveredValue673), (int)(0), (int)(recoveredValue816));
                        byte[] recoveredValue817 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                        int recoveredValue818 = recoveredValue817.length;
                        if (recoveredValue818 == 0) {
                           com.spire.presentation.packages.spraq recoveredValue819 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue820 = ((com.spire.presentation.packages.spraq)(recoveredValue819)).spr_u257E_((byte[])(recoveredValue772), (int)(0));
                           boolean recoveredValue821 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue769), (byte[])(recoveredValue772));
                           if (!((recoveredValue821 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue825 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue825;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue826 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue826 != null)) {
                              return (byte[])(recoveredValue665);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue827 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue828 = ((com.spire.presentation.packages.sprirk)(recoveredValue827)).spr_u257E_((byte[])(recoveredValue665), (int)(recoveredValue0));
                           int recoveredValue829 = (recoveredValue0 + recoveredValue828);
                           int recoveredValue830 = recoveredValue829;
                           byte[] recoveredValue831 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue665), (int)(0), (int)(recoveredValue830));
                           return (byte[])(recoveredValue831);
                        } else {
                           com.spire.presentation.packages.spraq recoveredValue832 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue833 = recoveredValue762.length;
                           ((com.spire.presentation.packages.spraq)(recoveredValue832)).spr_u2449_((byte[])(recoveredValue762), (int)(0), (int)(recoveredValue833));
                           com.spire.presentation.packages.spraq recoveredValue834 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2026_;
                           int recoveredValue835 = ((com.spire.presentation.packages.spraq)(recoveredValue834)).spr_u257E_((byte[])(recoveredValue772), (int)(0));
                           boolean recoveredValue836 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue769), (byte[])(recoveredValue772));
                           if (!((recoveredValue836 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprull recoveredValue840 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("LmSbIjA#hBf"))))));
                              throw recoveredValue840;
                           }
                           com.spire.presentation.packages.sprirk recoveredValue841 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           if (!(recoveredValue841 != null)) {
                              return (byte[])(recoveredValue665);
                           }
                           com.spire.presentation.packages.sprirk recoveredValue842 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2031_;
                           int recoveredValue843 = ((com.spire.presentation.packages.sprirk)(recoveredValue842)).spr_u257E_((byte[])(recoveredValue665), (int)(recoveredValue0));
                           int recoveredValue844 = (recoveredValue0 + recoveredValue843);
                           int recoveredValue845 = recoveredValue844;
                           byte[] recoveredValue846 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue665), (int)(0), (int)(recoveredValue845));
                           return (byte[])(recoveredValue846);
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue847 = ((com.spire.presentation.packages.sprvsk)(this)).spr_u2019_;
                  int recoveredValue848 = recoveredValue847.length;
                  int recoveredValue849 = (arg1 + recoveredValue848);
                  int recoveredValue850 = (recoveredValue849 + recoveredValue667);
                  byte recoveredValue851 = arg0[recoveredValue850];
                  byte recoveredValue852 = recoveredValue446[recoveredValue667];
                  int recoveredValue853 = (recoveredValue851 ^ recoveredValue852);
                  byte recoveredValue854 = (byte)(recoveredValue853);
                  int recoveredValue855 = recoveredValue667 + (1);
                  recoveredValue665[recoveredValue667] = recoveredValue854;
                  int recoveredValue856 = (int)(recoveredValue855);
                  int recoveredValue857 = (int)(recoveredValue855);
                  recoveredValue667 = recoveredValue856;
                  recoveredValue668 = recoveredValue857;
                  continue looprecoveredValue669;
               }
            }
         }
      }
   }
}
