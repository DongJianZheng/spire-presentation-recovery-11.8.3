package com.spire.presentation.packages;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageOutputStream;

public class sprivfa {
   public long spr_u2339_;
   public int spr_u21A0_;
   public int spr_u233B_;
   public long spr_u224C_;
   public int spr_u232D_;
   public int spr_u222E_;
   public long spr_u232C_;
   public int spr_u224B_;
   public long spr_uFE34_;
   public long spr_u2042_;
   public int spr_u2030_;
   public int spr_uFE3C_;
   public int spr_u2023_;
   public int spr_u2013_;
   public int spr_uFEFF__u2014_;
   public byte[] spr_u00AC_;
   public long spr_uFE3B_;
   public int spr_u203B_ = 0;
   public int spr_u00A7_;
   public int spr_u2046_;
   public int spr_u2122_ = 0;
   public int spr_u2021_;
   public long spr_u2022_;
   public long spr_u00AE_;
   public boolean spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public long spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public sprivfa(ImageInputStream imageinputstream, spryrfa spryrfa) throws IOException {
      this.spr_uFE3B_ = imageinputstream.readInt();
      sprivfa sprivfa;
      if (this.spr_uFE3B_ == 12L) {
         sprivfa = this;
         this.spr_u2023_ = imageinputstream.readShort();
         this.spr_uFE3C_ = imageinputstream.readShort();
      } else {
         sprivfa = this;
         this.spr_u2023_ = imageinputstream.readInt();
         this.spr_uFE3C_ = imageinputstream.readInt();
      }

      if (sprivfa.spr_uFE3C_ > 0) {
         sprivfa = this;
         this.spr_u00A9_ = true;
      } else {
         sprivfa = this;
         this.spr_u00A9_ = false;
         this.spr_uFE3C_ = -this.spr_uFE3C_;
      }

      sprivfa.spr_u2013_ = imageinputstream.readShort();
      this.spr_u201D_ = imageinputstream.readShort();
      this.spr_u2018_ = 1 << this.spr_u201D_;
      if (this.spr_uFE3B_ == 12L) {
         this.spr_u2019__u201D__uFEFF__u2014_/* $VF was: spr’”﻿— */(imageinputstream, spryrfa);
      } else {
         this.spr_u2022_ = imageinputstream.readUnsignedInt();
         this.spr_uFE34_ = imageinputstream.readUnsignedInt();
         this.spr_u2046_ = imageinputstream.readInt();
         this.spr_u222E_ = imageinputstream.readInt();
         this.spr_u2020_ = imageinputstream.readUnsignedInt();
         this.spr_u2339_ = imageinputstream.readUnsignedInt();
         if (this.spr_uFE3B_ == 40L) {
            this.spr_u25A6__u201D__uFEFF__u2014_/* $VF was: spr▦”﻿— */(imageinputstream, spryrfa);
         } else {
            if (this.spr_uFE3B_ != 108L && this.spr_uFE3B_ != 124L) {
               throw new RuntimeException(sprvqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0019'\u0016=\u001e5W=\u0012?\u0010%\u001fq\u00187W5\u0016%\u0016"));
            }

            this.spr_u2247__u201D__uFEFF__u2014_/* $VF was: spr≇”﻿— */(imageinputstream, spryrfa);
         }
      }
   }

   public void spr_u2543__u2013__uFEFF__u2014_/* $VF was: spr╃–﻿— */(ImageOutputStream imageoutputstream) throws IOException {
      imageoutputstream.writeInt((int)this.spr_uFE3B_);
      imageoutputstream.writeInt(this.spr_u2023_);
      imageoutputstream.writeInt(this.spr_uFE3C_);
      imageoutputstream.writeShort(this.spr_u2013_);
      imageoutputstream.writeShort(this.spr_u201D_);
      imageoutputstream.writeInt((int)this.spr_u2022_);
      imageoutputstream.writeInt((int)this.spr_uFE34_);
      imageoutputstream.writeInt(this.spr_u2046_);
      imageoutputstream.writeInt(this.spr_u222E_);
      imageoutputstream.writeInt((int)this.spr_u2020_);
      imageoutputstream.writeInt((int)this.spr_u2339_);
   }

   public sprivfa() {
      this.spr_uFE3B_ = 40L;
      this.spr_u2023_ = 0;
      this.spr_uFE3C_ = 0;
      this.spr_u00A9_ = true;
      this.spr_u2013_ = 1;
      this.spr_u201D_ = 0;
      this.spr_u2018_ = 0;
      this.spr_u2022_ = 0L;
      this.spr_uFE34_ = 0L;
      this.spr_u2046_ = 0;
      this.spr_u222E_ = 0;
      this.spr_u2020_ = 0L;
      this.spr_u2339_ = 0L;
   }

   private void spr_u2019__u201D__uFEFF__u2014_(javax.imageio.stream.ImageInputStream arg0, com.spire.presentation.packages.spryrfa arg1) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
      if (recoveredValue0 != 1) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
         if (recoveredValue1 != 4) {
            int recoveredValue2 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (recoveredValue2 != 8) {
               int recoveredValue3 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (recoveredValue3 != 24) {
                  long recoveredValue4 = ((com.spire.presentation.packages.spryrfa)(arg1)).spr_u201D_;
                  long recoveredValue5 = (recoveredValue4 - 14L);
                  long recoveredValue6 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
                  long recoveredValue7 = (recoveredValue5 - recoveredValue6);
                  long recoveredValue8 = (recoveredValue7 / 3L);
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (recoveredValue9 * 3);
                  int recoveredValue11 = recoveredValue10;
                  this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue11));
                  return;
               } else {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 3;
                  long recoveredValue12 = ((com.spire.presentation.packages.spryrfa)(arg1)).spr_u201D_;
                  long recoveredValue13 = (recoveredValue12 - 14L);
                  long recoveredValue14 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
                  long recoveredValue15 = (recoveredValue13 - recoveredValue14);
                  long recoveredValue16 = (recoveredValue15 / 3L);
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (recoveredValue17 * 3);
                  int recoveredValue19 = recoveredValue18;
                  this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue19));
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 2;
               long recoveredValue20 = ((com.spire.presentation.packages.spryrfa)(arg1)).spr_u201D_;
               long recoveredValue21 = (recoveredValue20 - 14L);
               long recoveredValue22 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
               long recoveredValue23 = (recoveredValue21 - recoveredValue22);
               long recoveredValue24 = (recoveredValue23 / 3L);
               int recoveredValue25 = (int)(recoveredValue24);
               int recoveredValue26 = (recoveredValue25 * 3);
               int recoveredValue27 = recoveredValue26;
               this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue27));
               return;
            }
         } else {
            ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 1;
            long recoveredValue28 = ((com.spire.presentation.packages.spryrfa)(arg1)).spr_u201D_;
            long recoveredValue29 = (recoveredValue28 - 14L);
            long recoveredValue30 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
            long recoveredValue31 = (recoveredValue29 - recoveredValue30);
            long recoveredValue32 = (recoveredValue31 / 3L);
            int recoveredValue33 = (int)(recoveredValue32);
            int recoveredValue34 = (recoveredValue33 * 3);
            int recoveredValue35 = recoveredValue34;
            this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue35));
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 0;
         long recoveredValue36 = ((com.spire.presentation.packages.spryrfa)(arg1)).spr_u201D_;
         long recoveredValue37 = (recoveredValue36 - 14L);
         long recoveredValue38 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
         long recoveredValue39 = (recoveredValue37 - recoveredValue38);
         long recoveredValue40 = (recoveredValue39 / 3L);
         int recoveredValue41 = (int)(recoveredValue40);
         int recoveredValue42 = (recoveredValue41 * 3);
         int recoveredValue43 = recoveredValue42;
         this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue43));
         return;
      }
   }

   private void spr_u2523__u201D__uFEFF__u2014_(javax.imageio.stream.ImageInputStream arg0, int arg1) throws java.io.IOException {
      byte[] recoveredValue0 = new byte[arg1];
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u00AC_ = recoveredValue0;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u00AC_;
      ((javax.imageio.stream.ImageInputStream)(arg0)).readFully((byte[])(recoveredValue1), (int)(0), (int)(arg1));
      return;
   }

   private void spr_u25A6__u201D__uFEFF__u2014_(javax.imageio.stream.ImageInputStream arg0, com.spire.presentation.packages.spryrfa arg1) throws java.io.IOException {
      long recoveredValue0 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2022_;
      int recoveredValue1 = (int)(recoveredValue0);
      switch (recoveredValue1) {
         case 0: case 1: case 2: {
         com.spire.presentation.packages.spryrfa recoveredValue2 = (com.spire.presentation.packages.spryrfa)(arg1);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.spryrfa recoveredValue4 = (com.spire.presentation.packages.spryrfa)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               long recoveredValue5 = ((com.spire.presentation.packages.spryrfa)(recoveredValue2)).spr_u201D_;
               long recoveredValue6 = (recoveredValue5 - 14L);
               long recoveredValue7 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
               long recoveredValue8 = (recoveredValue6 - recoveredValue7);
               long recoveredValue9 = (recoveredValue8 / 4L);
               int recoveredValue10 = (int)(recoveredValue9);
               int recoveredValue11 = (recoveredValue10 * 4);
               int recoveredValue12 = recoveredValue11;
               this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue12));
               int recoveredValue13 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (!(recoveredValue13 != 1)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 4;
                  return;
               }
               int recoveredValue14 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (!(recoveredValue14 != 4)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 5;
                  return;
               }
               int recoveredValue15 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (!(recoveredValue15 != 8)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 6;
                  return;
               }
               int recoveredValue16 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (!(recoveredValue16 != 24)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 7;
                  return;
               }
               int recoveredValue17 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (!(recoveredValue17 != 16)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 8;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = 31744;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = 992;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = 31;
                  return;
               }
               int recoveredValue18 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (!(recoveredValue18 != 32)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 9;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = 16711680;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = 65280;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = 255;
                  return;
               }
               return;
            }
         }
         }
         case 3: {
         int recoveredValue19 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
         if (recoveredValue19 != 16) {
            int recoveredValue20 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (recoveredValue20 != 32) {
               long recoveredValue21 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
               int recoveredValue22 = (int)(recoveredValue21);
               ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = recoveredValue22;
               long recoveredValue23 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
               int recoveredValue24 = (int)(recoveredValue23);
               ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = recoveredValue24;
               long recoveredValue25 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
               int recoveredValue26 = (int)(recoveredValue25);
               ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = recoveredValue26;
               long recoveredValue27 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2020_;
               int recoveredValue28 = (recoveredValue27 > 0L ? 1 : recoveredValue27 == 0L ? 0 : -1);
               if (!(recoveredValue28 == 0)) {
                  long recoveredValue29 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2020_;
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (recoveredValue30 * 4);
                  this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue31));
                  return;
               }
               return;
            } else {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 9;
               long recoveredValue32 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
               int recoveredValue33 = (int)(recoveredValue32);
               ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = recoveredValue33;
               long recoveredValue34 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
               int recoveredValue35 = (int)(recoveredValue34);
               ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = recoveredValue35;
               long recoveredValue36 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
               int recoveredValue37 = (int)(recoveredValue36);
               ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = recoveredValue37;
               long recoveredValue38 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2020_;
               int recoveredValue39 = (recoveredValue38 > 0L ? 1 : recoveredValue38 == 0L ? 0 : -1);
               if (!(recoveredValue39 == 0)) {
                  long recoveredValue40 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2020_;
                  int recoveredValue41 = (int)(recoveredValue40);
                  int recoveredValue42 = (recoveredValue41 * 4);
                  this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue42));
                  return;
               }
               return;
            }
         } else {
            ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 8;
            long recoveredValue43 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
            int recoveredValue44 = (int)(recoveredValue43);
            ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = recoveredValue44;
            long recoveredValue45 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
            int recoveredValue46 = (int)(recoveredValue45);
            ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = recoveredValue46;
            long recoveredValue47 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
            int recoveredValue48 = (int)(recoveredValue47);
            ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = recoveredValue48;
            long recoveredValue49 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2020_;
            int recoveredValue50 = (recoveredValue49 > 0L ? 1 : recoveredValue49 == 0L ? 0 : -1);
            if (!(recoveredValue50 == 0)) {
               long recoveredValue51 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2020_;
               int recoveredValue52 = (int)(recoveredValue51);
               int recoveredValue53 = (recoveredValue52 * 4);
               this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue53));
               return;
            }
            return;
         }
         }
         case 4: case 5: {
         ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 16;
         return;
         }
         default: {
         java.lang.RuntimeException recoveredValue57 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprtpa.spr_u2156__u201C_((java.lang.String)(("-\u0015\u0012\u001a\b\u0012\u0000[\u0007\u0014\t\u000b\u0016\u001e\u0017\b\r\u0014\n"))))));
         throw recoveredValue57;
         }
      }
   }

   private void spr_u2247__u201D__uFEFF__u2014_(javax.imageio.stream.ImageInputStream arg0, com.spire.presentation.packages.spryrfa arg1) throws java.io.IOException {
      long recoveredValue0 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
      int recoveredValue1 = (int)(recoveredValue0);
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = recoveredValue1;
      long recoveredValue2 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
      int recoveredValue3 = (int)(recoveredValue2);
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = recoveredValue3;
      long recoveredValue4 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
      int recoveredValue5 = (int)(recoveredValue4);
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = recoveredValue5;
      long recoveredValue6 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
      int recoveredValue7 = (int)(recoveredValue6);
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u2019_ = recoveredValue7;
      long recoveredValue8 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u232C_ = recoveredValue8;
      int recoveredValue9 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u233B_ = recoveredValue9;
      int recoveredValue10 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u00B6_ = recoveredValue10;
      int recoveredValue11 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u2021_ = recoveredValue11;
      int recoveredValue12 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u00A7_ = recoveredValue12;
      int recoveredValue13 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u203C_ = recoveredValue13;
      int recoveredValue14 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u2026_ = recoveredValue14;
      int recoveredValue15 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u201C_ = recoveredValue15;
      int recoveredValue16 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u232D_ = recoveredValue16;
      int recoveredValue17 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u2030_ = recoveredValue17;
      long recoveredValue18 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u00AE_ = recoveredValue18;
      long recoveredValue19 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u2042_ = recoveredValue19;
      long recoveredValue20 = ((javax.imageio.stream.ImageInputStream)(arg0)).readUnsignedInt();
      ((com.spire.presentation.packages.sprivfa)(this)).spr_u224C_ = recoveredValue20;
      long recoveredValue21 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
      int recoveredValue22 = (recoveredValue21 > 124L ? 1 : recoveredValue21 == 124L ? 0 : -1);
      if (recoveredValue22 != 0) {
         long recoveredValue23 = ((com.spire.presentation.packages.spryrfa)(arg1)).spr_u201D_;
         long recoveredValue24 = (recoveredValue23 - 14L);
         long recoveredValue25 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
         long recoveredValue26 = (recoveredValue24 - recoveredValue25);
         long recoveredValue27 = (recoveredValue26 / 4L);
         int recoveredValue28 = (int)(recoveredValue27);
         int recoveredValue29 = (recoveredValue28 * 4);
         int recoveredValue30 = recoveredValue29;
         this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue30));
         long recoveredValue31 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2022_;
         int recoveredValue32 = (int)(recoveredValue31);
         switch (recoveredValue32) {
            case 4: case 5: {
            com.spire.presentation.packages.sprivfa recoveredValue33 = (com.spire.presentation.packages.sprivfa)(this);
            looprecoveredValue34: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprivfa recoveredValue35 = (com.spire.presentation.packages.sprivfa)(recoveredValue33);
                  recoveredValue33 = recoveredValue35;
                  continue looprecoveredValue34;
               } else {
                  long recoveredValue36 = ((com.spire.presentation.packages.sprivfa)(recoveredValue33)).spr_uFE3B_;
                  int recoveredValue37 = (recoveredValue36 > 108L ? 1 : recoveredValue36 == 108L ? 0 : -1);
                  if (!(recoveredValue37 != 0)) {
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 17;
                     return;
                  }
                  long recoveredValue38 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
                  int recoveredValue39 = (recoveredValue38 > 124L ? 1 : recoveredValue38 == 124L ? 0 : -1);
                  if (!(recoveredValue39 != 0)) {
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 18;
                     return;
                  }
                  return;
               }
            }
            }
            default: {
            int recoveredValue40 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (!(recoveredValue40 != 1)) {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 10;
               return;
            }
            int recoveredValue41 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (!(recoveredValue41 != 4)) {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 11;
               return;
            }
            int recoveredValue42 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (!(recoveredValue42 != 8)) {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 12;
               return;
            }
            int recoveredValue43 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (recoveredValue43 != 16) {
               int recoveredValue44 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (!(recoveredValue44 != 24)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 14;
                  return;
               }
               int recoveredValue45 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (recoveredValue45 != 32) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 15;
                  long recoveredValue46 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2022_;
                  int recoveredValue47 = (int)(recoveredValue46);
                  if (recoveredValue47 != 0) {
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = 16711680;
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = 65280;
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = 255;
                     return;
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 13;
               long recoveredValue48 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2022_;
               int recoveredValue49 = (int)(recoveredValue48);
               if (!(recoveredValue49 != 0)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = 31744;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = 992;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = 31;
                  return;
               }
               return;
            }
            }
         }
      } else {
         int recoveredValue50 = ((javax.imageio.stream.ImageInputStream)(arg0)).skipBytes((int)(4));
         int recoveredValue51 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
         ((com.spire.presentation.packages.sprivfa)(this)).spr_u203B_ = recoveredValue51;
         int recoveredValue52 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
         ((com.spire.presentation.packages.sprivfa)(this)).spr_u2122_ = recoveredValue52;
         int recoveredValue53 = ((javax.imageio.stream.ImageInputStream)(arg0)).skipBytes((int)(4));
         long recoveredValue54 = ((com.spire.presentation.packages.spryrfa)(arg1)).spr_u201D_;
         long recoveredValue55 = (recoveredValue54 - 14L);
         long recoveredValue56 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
         long recoveredValue57 = (recoveredValue55 - recoveredValue56);
         long recoveredValue58 = (recoveredValue57 / 4L);
         int recoveredValue59 = (int)(recoveredValue58);
         int recoveredValue60 = (recoveredValue59 * 4);
         int recoveredValue61 = recoveredValue60;
         this.spr_u2523__u201D__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue61));
         long recoveredValue62 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2022_;
         int recoveredValue63 = (int)(recoveredValue62);
         switch (recoveredValue63) {
            case 4: case 5: {
            com.spire.presentation.packages.sprivfa recoveredValue64 = (com.spire.presentation.packages.sprivfa)(this);
            looprecoveredValue65: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprivfa recoveredValue66 = (com.spire.presentation.packages.sprivfa)(recoveredValue64);
                  recoveredValue64 = recoveredValue66;
                  continue looprecoveredValue65;
               } else {
                  long recoveredValue67 = ((com.spire.presentation.packages.sprivfa)(recoveredValue64)).spr_uFE3B_;
                  int recoveredValue68 = (recoveredValue67 > 108L ? 1 : recoveredValue67 == 108L ? 0 : -1);
                  if (!(recoveredValue68 != 0)) {
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 17;
                     return;
                  }
                  long recoveredValue69 = ((com.spire.presentation.packages.sprivfa)(this)).spr_uFE3B_;
                  int recoveredValue70 = (recoveredValue69 > 124L ? 1 : recoveredValue69 == 124L ? 0 : -1);
                  if (!(recoveredValue70 != 0)) {
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 18;
                     return;
                  }
                  return;
               }
            }
            }
            default: {
            int recoveredValue71 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (!(recoveredValue71 != 1)) {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 10;
               return;
            }
            int recoveredValue72 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (!(recoveredValue72 != 4)) {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 11;
               return;
            }
            int recoveredValue73 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (!(recoveredValue73 != 8)) {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 12;
               return;
            }
            int recoveredValue74 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
            if (recoveredValue74 != 16) {
               int recoveredValue75 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (!(recoveredValue75 != 24)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 14;
                  return;
               }
               int recoveredValue76 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u201D_;
               if (recoveredValue76 != 32) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 15;
                  long recoveredValue77 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2022_;
                  int recoveredValue78 = (int)(recoveredValue77);
                  if (recoveredValue78 != 0) {
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = 16711680;
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = 65280;
                     ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = 255;
                     return;
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprivfa)(this)).spr_uFEFF__u2014_ = 13;
               long recoveredValue79 = ((com.spire.presentation.packages.sprivfa)(this)).spr_u2022_;
               int recoveredValue80 = (int)(recoveredValue79);
               if (!(recoveredValue80 != 0)) {
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u21A0_ = 31744;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u224B_ = 992;
                  ((com.spire.presentation.packages.sprivfa)(this)).spr_u2031_ = 31;
                  return;
               }
               return;
            }
            }
         }
      }
   }
}
