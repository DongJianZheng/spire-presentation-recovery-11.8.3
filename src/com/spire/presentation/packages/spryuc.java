package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Vector;

public class spryuc extends sprkxc {
   public short spr_u201C_;
   public sproc spr_u2018_;
   public sprqi spr_u2020_ = null;
   public sprmzc spr_u2026_ = null;
   public sprsj spr_u203C_;
   public sprgg spr_u201D_;
   public sprfrc spr_u2031_;

   public void spr_u2546__u2023_/* $VF was: spr╆‣ */() throws IOException {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprzsc.spr_u2102__u2023_/* $VF was: sprℂ‣ */((short)14, abyte, 0);
      sprzsc.spr_u258B__u2023_/* $VF was: spr▋‣ */(0, abyte, 1);
      this.spr_u252C__u2023_/* $VF was: spr┬‣ */(abyte, 0, abyte.length);
   }

   public void spr_u203B__u2023_/* $VF was: spr※‣ */(sprvyc sprvyc) throws IOException {
      sprfcd sprfcd = new sprfcd(this, (short)22);
      sprvyc.spr_u251C__u2023_/* $VF was: spr├‣ */(sprfcd);
      sprfcd.spr_u232D__u2023_/* $VF was: spr⌭‣ */();
   }

   public void spr_u250F__u2023_/* $VF was: spr┏‣ */(ByteArrayInputStream bytearrayinputstream) throws IOException {
      sprpbd sprpbd = com.spire.presentation.packages.sprpbd.spr_u232B__uFE34_/* $VF was: spr⌫︴ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), bytearrayinputstream);
      spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      boolean flag = false;

      boolean flag1;
      label24: {
         try {
            byte[] abyte;
            spryuc spryuc;
            if (sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */())) {
               spryuc = this;
               abyte = this.spr_u201D_.spr_u253B_/* $VF was: spr┻ */(sprpbd.spr_u250F_/* $VF was: spr┏ */().spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */());
            } else {
               spryuc = this;
               abyte = sprkxc.spr_u222E__u2023_/* $VF was: spr∮‣ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), this.spr_u201D_, null);
            }

            sprhgb sprhgb = sprhcd.spr_u322B__u20E1__u2023_/* $VF was: spr㈫⃡‣ */(spryuc.spr_u2019_.spr_u250A__uFE3B_/* $VF was: spr┊︻ */(0).spr_u2503__u203B_/* $VF was: spr┃※ */());
            sprkc sprkc = sprzsc.spr_u2042__uFE34_/* $VF was: spr⁂︴ */(this.spr_u201C_);
            sprkc.spr_u252F_/* $VF was: spr┯ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */());
            flag = sprkc.spr_u252B__uFEFF__u2014_/* $VF was: spr┫﻿— */(sprpbd.spr_u250F_/* $VF was: spr┏ */(), sprpbd.spr_u2046_/* $VF was: spr⁆ */(), sprhgb, abyte);
         } catch (Exception exception) {
            flag1 = flag;
            break label24;
         }

         flag1 = flag;
      }

      if (!flag1) {
         throw new spryad((short)51);
      }
   }

   public void spr_u222E__uFE34_() throws java.io.IOException {
      com.spire.presentation.packages.sprfcd recoveredValue1 = new com.spire.presentation.packages.sprfcd((com.spire.presentation.packages.sprkxc)(this), (short)((short)(2)));
      com.spire.presentation.packages.sprfcd recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprqi recoveredValue3 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
      com.spire.presentation.packages.sprpxc recoveredValue4 = ((com.spire.presentation.packages.sprqi)(recoveredValue3)).spr_u252D_();
      com.spire.presentation.packages.sprpxc recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprcrc recoveredValue6 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
      com.spire.presentation.packages.sprpxc recoveredValue7 = ((com.spire.presentation.packages.sprcrc)(recoveredValue6)).spr_u2593_();
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprpxc)(recoveredValue4)).spr_u2514__uFE3B_((com.spire.presentation.packages.sprpxc)(recoveredValue7));
      if (!((recoveredValue8 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.spryad recoveredValue10 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprgcd recoveredValue11 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
      ((com.spire.presentation.packages.sprgcd)(recoveredValue11)).spr_u2538__uFE3B_((com.spire.presentation.packages.sprpxc)(recoveredValue5));
      com.spire.presentation.packages.sprgcd recoveredValue12 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
      ((com.spire.presentation.packages.sprgcd)(recoveredValue12)).spr_u233B__uFE34_((com.spire.presentation.packages.sprpxc)(recoveredValue5));
      com.spire.presentation.packages.sprgcd recoveredValue13 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
      ((com.spire.presentation.packages.sprgcd)(recoveredValue13)).spr_u233C__uFE3B_((boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprcrc recoveredValue14 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
      ((com.spire.presentation.packages.sprcrc)(recoveredValue14)).spr_u2520__u2023_((com.spire.presentation.packages.sprpxc)(recoveredValue5));
      com.spire.presentation.packages.sprzsc.spr_u322C__u20DD__u2022_((com.spire.presentation.packages.sprpxc)(recoveredValue5), (java.io.OutputStream)(recoveredValue2));
      com.spire.presentation.packages.sprgbd recoveredValue15 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
      byte[] recoveredValue16 = ((com.spire.presentation.packages.sprgbd)(recoveredValue15)).spr_u00AE_;
      ((com.spire.presentation.packages.sprfcd)(recoveredValue2)).write((byte[])(recoveredValue16));
      byte[] recoveredValue17 = com.spire.presentation.packages.sprzsc.spr_u2026_;
      com.spire.presentation.packages.sprzsc.spr_u2243__uFE34_((byte[])(recoveredValue17), (java.io.OutputStream)(recoveredValue2));
      com.spire.presentation.packages.sprqi recoveredValue18 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprqi)(recoveredValue18)).spr_u2595_();
      int recoveredValue20 = recoveredValue19;
      int[] recoveredValue21 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u233A_;
      boolean recoveredValue22 = com.spire.presentation.packages.sprzra.spr_u2514__u2021_((int[])(recoveredValue21), (int)(recoveredValue20));
      if ((recoveredValue22 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spryad recoveredValue24 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue24;
      } else {
         if (recoveredValue20 == 0) {
            com.spire.presentation.packages.spryad recoveredValue26 = new com.spire.presentation.packages.spryad((short)((short)(80)));
            throw recoveredValue26;
         } else {
            if (recoveredValue20 == 255) {
               com.spire.presentation.packages.spryad recoveredValue28 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue28;
            } else {
               boolean recoveredValue29 = com.spire.presentation.packages.sprzsc.spr_u25A2__u2023_((int)(recoveredValue20), (com.spire.presentation.packages.sprpxc)(recoveredValue5));
               if (!((recoveredValue29 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.spryad recoveredValue31 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                  throw recoveredValue31;
               }
               com.spire.presentation.packages.sprgbd recoveredValue32 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
               ((com.spire.presentation.packages.sprgbd)(recoveredValue32)).spr_u2031_ = recoveredValue20;
               com.spire.presentation.packages.sprqi recoveredValue33 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
               short recoveredValue34 = ((com.spire.presentation.packages.sprqi)(recoveredValue33)).spr_u25D0_();
               short recoveredValue35 = recoveredValue34;
               short[] recoveredValue36 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u201D_;
               boolean recoveredValue37 = com.spire.presentation.packages.sprzra.spr_u251D__u201D_((short[])(recoveredValue36), (short)(recoveredValue35));
               if (!((recoveredValue37 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.spryad recoveredValue39 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                  throw recoveredValue39;
               }
               com.spire.presentation.packages.sprgbd recoveredValue40 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
               ((com.spire.presentation.packages.sprgbd)(recoveredValue40)).spr_u201C_ = recoveredValue35;
               com.spire.presentation.packages.sprzsc.spr_u232E__u2023_((int)(recoveredValue20), (java.io.OutputStream)(recoveredValue2));
               com.spire.presentation.packages.sprzsc.spr_u2159__u2023_((short)(recoveredValue35), (java.io.OutputStream)(recoveredValue2));
               com.spire.presentation.packages.sprqi recoveredValue41 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
               java.util.Hashtable recoveredValue42 = ((com.spire.presentation.packages.sprqi)(recoveredValue41)).spr_u258C_();
               ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_ = recoveredValue42;
               boolean recoveredValue43 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2013_;
               joinrecoveredValue44: {
         if ((recoveredValue43 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue44;
               } else {
                  java.util.Hashtable recoveredValue46 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                  java.lang.Integer recoveredValue47 = com.spire.presentation.packages.sprkxc.spr_u00A9_;
                  byte[] recoveredValue48 = com.spire.presentation.packages.sprzsc.spr_u2120__u2022_((java.util.Hashtable)(recoveredValue46), (java.lang.Integer)(recoveredValue47));
                  byte[] recoveredValue49 = recoveredValue48;
                  int recoveredValue53;
                  joinrecoveredValue50: {
            if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue49))) {
                     recoveredValue53 = (int)(0);
                     break joinrecoveredValue50;
                  } else {
                     recoveredValue53 = (int)(1);
                     break joinrecoveredValue50;
                  }
                  }
                  int recoveredValue54 = recoveredValue53;
                  if (recoveredValue54 == 0) {
                     
                     break joinrecoveredValue44;
                  } else {
                     java.util.Hashtable recoveredValue56 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                     java.util.Hashtable recoveredValue57 = com.spire.presentation.packages.sprbcd.spr_u25A4__u2023_((java.util.Hashtable)(recoveredValue56));
                     ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_ = recoveredValue57;
                     java.util.Hashtable recoveredValue58 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                     java.lang.Integer recoveredValue59 = com.spire.presentation.packages.sprkxc.spr_u00A9_;
                     byte[] recoveredValue60 = com.spire.presentation.packages.sprzsc.spr_u2026_;
                     byte[] recoveredValue61 = com.spire.presentation.packages.spryuc.spr_u2554__u2023_((byte[])(recoveredValue60));
                     java.lang.Object recoveredValue62 = ((java.util.Hashtable)(recoveredValue58)).put((java.lang.Object)(recoveredValue59), (java.lang.Object)(recoveredValue61));
                     
                     break joinrecoveredValue44;
                  }
               }
               }
               java.util.Hashtable recoveredValue64 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
               joinrecoveredValue65: {
         if (recoveredValue64 == null) {
                  
                  break joinrecoveredValue65;
               } else {
                  com.spire.presentation.packages.sprgbd recoveredValue67 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
                  java.util.Hashtable recoveredValue68 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                  boolean recoveredValue69 = com.spire.presentation.packages.sprbcd.spr_u3181__u2023_((java.util.Hashtable)(recoveredValue68));
                  ((com.spire.presentation.packages.sprgbd)(recoveredValue67)).spr_u2026_ = recoveredValue69;
                  com.spire.presentation.packages.sprgbd recoveredValue70 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
                  java.util.Hashtable recoveredValue71 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
                  java.util.Hashtable recoveredValue72 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                  short recoveredValue73 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2326__uFE34_((java.util.Hashtable)(recoveredValue71), (java.util.Hashtable)(recoveredValue72), (short)((short)(80)));
                  ((com.spire.presentation.packages.sprgbd)(recoveredValue70)).spr_u00B6_ = recoveredValue73;
                  com.spire.presentation.packages.sprgbd recoveredValue74 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
                  java.util.Hashtable recoveredValue75 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                  boolean recoveredValue76 = com.spire.presentation.packages.sprbcd.spr_u2021__uFE34_((java.util.Hashtable)(recoveredValue75));
                  ((com.spire.presentation.packages.sprgbd)(recoveredValue74)).spr_u2020_ = recoveredValue76;
                  boolean recoveredValue77 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2022_;
                  int recoveredValue85;
                  joinrecoveredValue78: {
            if ((recoveredValue77 ? 1 : 0) != 0) {
                     recoveredValue85 = (int)(0);
                     break joinrecoveredValue78;
                  } else {
                     java.util.Hashtable recoveredValue80 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                     java.lang.Integer recoveredValue81 = com.spire.presentation.packages.sprbcd.spr_u2020_;
                     boolean recoveredValue82 = com.spire.presentation.packages.sprzsc.spr_u2026__uFE34_((java.util.Hashtable)(recoveredValue80), (java.lang.Integer)(recoveredValue81), (short)((short)(80)));
                     if ((recoveredValue82 ? 1 : 0) == 0) {
                        recoveredValue85 = (int)(0);
                        break joinrecoveredValue78;
                     } else {
                        recoveredValue85 = (int)(1);
                        break joinrecoveredValue78;
                     }
                  }
                  }
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u2018_ = ((recoveredValue85 & 1) != 0);
                  boolean recoveredValue86 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2022_;
                  int recoveredValue94;
                  joinrecoveredValue87: {
            if ((recoveredValue86 ? 1 : 0) != 0) {
                     recoveredValue94 = (int)(0);
                     break joinrecoveredValue87;
                  } else {
                     java.util.Hashtable recoveredValue89 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                     java.lang.Integer recoveredValue90 = com.spire.presentation.packages.sprkxc.spr_u2339_;
                     boolean recoveredValue91 = com.spire.presentation.packages.sprzsc.spr_u2026__uFE34_((java.util.Hashtable)(recoveredValue89), (java.lang.Integer)(recoveredValue90), (short)((short)(80)));
                     if ((recoveredValue91 ? 1 : 0) == 0) {
                        recoveredValue94 = (int)(0);
                        break joinrecoveredValue87;
                     } else {
                        recoveredValue94 = (int)(1);
                        break joinrecoveredValue87;
                     }
                  }
                  }
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u232D_ = ((recoveredValue94 & 1) != 0);
                  java.util.Hashtable recoveredValue95 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3B_;
                  com.spire.presentation.packages.spryuc.spr_u258D__u2023_((java.io.OutputStream)(recoveredValue2), (java.util.Hashtable)(recoveredValue95));
                  
                  break joinrecoveredValue65;
               }
               }
               com.spire.presentation.packages.sprgbd recoveredValue97 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
               short recoveredValue98 = ((com.spire.presentation.packages.sprgbd)(recoveredValue97)).spr_u00B6_;
               joinrecoveredValue99: {
         if (recoveredValue98 < 0) {
                  
                  break joinrecoveredValue99;
               } else {
                  com.spire.presentation.packages.sprgbd recoveredValue101 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
                  short recoveredValue102 = ((com.spire.presentation.packages.sprgbd)(recoveredValue101)).spr_u00B6_;
                  int recoveredValue103 = (8 + recoveredValue102);
                  int recoveredValue104 = (1 << recoveredValue103);
                  int recoveredValue105 = recoveredValue104;
                  com.spire.presentation.packages.sprgcd recoveredValue106 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                  ((com.spire.presentation.packages.sprgcd)(recoveredValue106)).spr_u2018__uFE3B_((int)(recoveredValue105));
                  
                  break joinrecoveredValue99;
               }
               }
               com.spire.presentation.packages.sprgbd recoveredValue108 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
               com.spire.presentation.packages.sprcrc recoveredValue109 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
               com.spire.presentation.packages.sprgbd recoveredValue110 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
               int recoveredValue111 = ((com.spire.presentation.packages.sprgbd)(recoveredValue110)).spr_u2579__uFE34_();
               int recoveredValue112 = com.spire.presentation.packages.spryuc.spr_u203B__uFE34_((com.spire.presentation.packages.sprsc)(recoveredValue109), (int)(recoveredValue111));
               ((com.spire.presentation.packages.sprgbd)(recoveredValue108)).spr_u2018_ = recoveredValue112;
               com.spire.presentation.packages.sprgbd recoveredValue113 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
               ((com.spire.presentation.packages.sprgbd)(recoveredValue113)).spr_u201D_ = 12;
               ((com.spire.presentation.packages.sprfcd)(recoveredValue2)).spr_u232D__u2023_();
               com.spire.presentation.packages.sprgcd recoveredValue114 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
               ((com.spire.presentation.packages.sprgcd)(recoveredValue114)).spr_u25A0__uFE34_();
               return;
            }
         }
      }
   }

   public void spr_u2557__u2023_/* $VF was: spr╗‣ */(ByteArrayInputStream bytearrayinputstream) throws IOException {
      sprbbd sprbbd = com.spire.presentation.packages.sprbbd.spr_u2592__uFE34_/* $VF was: spr▒︴ */(bytearrayinputstream);
      spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      this.spr_u215B_/* $VF was: spr⅛ */(sprbbd);
   }

   @Override
   public sprhj spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2020_;
   }

   public void spr_u215B_/* $VF was: spr⅛ */(sprbbd sprbbd) throws IOException {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException();
      }

      if (this.spr_u2019_ != null) {
         throw new spryad((short)10);
      }

      this.spr_u2019_ = sprbbd;
      spryuc spryuc;
      if (sprbbd.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         spryuc = this;
         this.spr_u2018_.spr_u252C_/* $VF was: spr┬ */();
      } else {
         spryuc = this;
         this.spr_u201C_ = sprzsc.spr_u2121__u2023_/* $VF was: spr℡‣ */(sprbbd, this.spr_u203C_.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */());
         this.spr_u2018_.spr_u2447__uFEFF__u2014_/* $VF was: spr⑇﻿— */(sprbbd);
      }

      spryuc.spr_u2020_.spr_u215B_/* $VF was: spr⅛ */(sprbbd);
   }

   public spryuc(InputStream inputstream, OutputStream outputstream, SecureRandom securerandom) {
      super(inputstream, outputstream, securerandom);
      this.spr_u2018_ = null;
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u201C_ = -1;
      this.spr_u201D_ = null;
   }

   public void spr_u257B__u2023_(java.io.ByteArrayInputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprpxc recoveredValue0 = com.spire.presentation.packages.sprzsc.spr_u2030__uFE34_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprpxc recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprpxc)(recoveredValue0)).spr_u322D__u20DF__uFE34_();
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spryad recoveredValue4 = new com.spire.presentation.packages.spryad((short)((short)(47)));
         throw recoveredValue4;
      }
      byte[] recoveredValue5 = com.spire.presentation.packages.sprzsc.spr_u2511__u2023_((int)(32), (java.io.InputStream)(arg0));
      byte[] recoveredValue6 = recoveredValue5;
      byte[] recoveredValue7 = com.spire.presentation.packages.sprzsc.spr_u25A5__u2022_((java.io.InputStream)(arg0));
      int recoveredValue8 = recoveredValue7.length;
      if (!(recoveredValue8 <= 32)) {
         com.spire.presentation.packages.spryad recoveredValue10 = new com.spire.presentation.packages.spryad((short)((short)(47)));
         throw recoveredValue10;
      }
      int recoveredValue11 = com.spire.presentation.packages.sprzsc.spr_u2339__uFE34_((java.io.InputStream)(arg0));
      int recoveredValue12 = recoveredValue11;
      if (recoveredValue11 < 2) {
         com.spire.presentation.packages.spryad recoveredValue14 = new com.spire.presentation.packages.spryad((short)((short)(50)));
         throw recoveredValue14;
      } else {
         int recoveredValue15 = (recoveredValue12 & 1);
         if (!(recoveredValue15 == 0)) {
            com.spire.presentation.packages.spryad recoveredValue17 = new com.spire.presentation.packages.spryad((short)((short)(50)));
            throw recoveredValue17;
         }
         int recoveredValue18 = (recoveredValue12 / 2);
         int[] recoveredValue19 = com.spire.presentation.packages.sprzsc.spr_u2524__u2023_((int)(recoveredValue18), (java.io.InputStream)(arg0));
         ((com.spire.presentation.packages.sprkxc)(this)).spr_u233A_ = recoveredValue19;
         short recoveredValue20 = com.spire.presentation.packages.sprzsc.spr_u2327__u2023_((java.io.InputStream)(arg0));
         short recoveredValue21 = recoveredValue20;
         if (!(recoveredValue20 >= 1)) {
            com.spire.presentation.packages.spryad recoveredValue23 = new com.spire.presentation.packages.spryad((short)((short)(47)));
            throw recoveredValue23;
         }
         short[] recoveredValue24 = com.spire.presentation.packages.sprzsc.spr_u224B__u2023_((int)(recoveredValue21), (java.io.InputStream)(arg0));
         ((com.spire.presentation.packages.sprkxc)(this)).spr_u201D_ = recoveredValue24;
         java.util.Hashtable recoveredValue25 = com.spire.presentation.packages.spryuc.spr_u2031__uFE34_((java.io.ByteArrayInputStream)(arg0));
         ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_ = recoveredValue25;
         com.spire.presentation.packages.sprcrc recoveredValue26 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
         ((com.spire.presentation.packages.sprcrc)(recoveredValue26)).spr_u2536__u2023_((com.spire.presentation.packages.sprpxc)(recoveredValue1));
         com.spire.presentation.packages.sprqi recoveredValue27 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
         ((com.spire.presentation.packages.sprqi)(recoveredValue27)).spr_u2553__uFEFF__u2014_((com.spire.presentation.packages.sprpxc)(recoveredValue1));
         com.spire.presentation.packages.sprgbd recoveredValue28 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2030_;
         ((com.spire.presentation.packages.sprgbd)(recoveredValue28)).spr_u00A9_ = recoveredValue6;
         com.spire.presentation.packages.sprqi recoveredValue29 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
         int[] recoveredValue30 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u233A_;
         ((com.spire.presentation.packages.sprqi)(recoveredValue29)).spr_u2540__uFEFF__u2014_((int[])(recoveredValue30));
         com.spire.presentation.packages.sprqi recoveredValue31 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
         short[] recoveredValue32 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprqi)(recoveredValue31)).spr_u2517__uFEFF__u2014_((short[])(recoveredValue32));
         int[] recoveredValue33 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u233A_;
         boolean recoveredValue34 = com.spire.presentation.packages.sprzra.spr_u2514__u2021_((int[])(recoveredValue33), (int)(255));
         if ((recoveredValue34 ? 1 : 0) == 0) {
            java.util.Hashtable recoveredValue35 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
            java.lang.Integer recoveredValue36 = com.spire.presentation.packages.sprkxc.spr_u00A9_;
            byte[] recoveredValue37 = com.spire.presentation.packages.sprzsc.spr_u2120__u2022_((java.util.Hashtable)(recoveredValue35), (java.lang.Integer)(recoveredValue36));
            byte[] recoveredValue38 = recoveredValue37;
            if (recoveredValue37 == null) {
               com.spire.presentation.packages.sprqi recoveredValue39 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
               boolean recoveredValue40 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2013_;
               ((com.spire.presentation.packages.sprqi)(recoveredValue39)).spr_u25A2_((boolean)(recoveredValue40));
               java.util.Hashtable recoveredValue41 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
               if (recoveredValue41 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprqi recoveredValue42 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                  java.util.Hashtable recoveredValue43 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprqi)(recoveredValue42)).spr_u3020_((java.util.Hashtable)(recoveredValue43));
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u2013_ = ((1 & 1) != 0);
               byte[] recoveredValue44 = com.spire.presentation.packages.sprzsc.spr_u2026_;
               byte[] recoveredValue45 = com.spire.presentation.packages.spryuc.spr_u2554__u2023_((byte[])(recoveredValue44));
               boolean recoveredValue46 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue38), (byte[])(recoveredValue45));
               if (!((recoveredValue46 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.spryad recoveredValue48 = new com.spire.presentation.packages.spryad((short)((short)(40)));
                  throw recoveredValue48;
               }
               com.spire.presentation.packages.sprqi recoveredValue49 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
               boolean recoveredValue50 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2013_;
               ((com.spire.presentation.packages.sprqi)(recoveredValue49)).spr_u25A2_((boolean)(recoveredValue50));
               java.util.Hashtable recoveredValue51 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
               if (recoveredValue51 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprqi recoveredValue52 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                  java.util.Hashtable recoveredValue53 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprqi)(recoveredValue52)).spr_u3020_((java.util.Hashtable)(recoveredValue53));
                  return;
               }
            }
         } else {
            ((com.spire.presentation.packages.sprkxc)(this)).spr_u2013_ = ((1 & 1) != 0);
            java.util.Hashtable recoveredValue54 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
            java.lang.Integer recoveredValue55 = com.spire.presentation.packages.sprkxc.spr_u00A9_;
            byte[] recoveredValue56 = com.spire.presentation.packages.sprzsc.spr_u2120__u2022_((java.util.Hashtable)(recoveredValue54), (java.lang.Integer)(recoveredValue55));
            byte[] recoveredValue57 = recoveredValue56;
            if (recoveredValue56 == null) {
               com.spire.presentation.packages.sprqi recoveredValue58 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
               boolean recoveredValue59 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2013_;
               ((com.spire.presentation.packages.sprqi)(recoveredValue58)).spr_u25A2_((boolean)(recoveredValue59));
               java.util.Hashtable recoveredValue60 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
               if (recoveredValue60 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprqi recoveredValue61 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                  java.util.Hashtable recoveredValue62 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprqi)(recoveredValue61)).spr_u3020_((java.util.Hashtable)(recoveredValue62));
                  return;
               }
            } else {
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u2013_ = ((1 & 1) != 0);
               byte[] recoveredValue63 = com.spire.presentation.packages.sprzsc.spr_u2026_;
               byte[] recoveredValue64 = com.spire.presentation.packages.spryuc.spr_u2554__u2023_((byte[])(recoveredValue63));
               boolean recoveredValue65 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue57), (byte[])(recoveredValue64));
               if (!((recoveredValue65 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.spryad recoveredValue67 = new com.spire.presentation.packages.spryad((short)((short)(40)));
                  throw recoveredValue67;
               }
               com.spire.presentation.packages.sprqi recoveredValue68 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
               boolean recoveredValue69 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2013_;
               ((com.spire.presentation.packages.sprqi)(recoveredValue68)).spr_u25A2_((boolean)(recoveredValue69));
               java.util.Hashtable recoveredValue70 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
               if (recoveredValue70 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprqi recoveredValue71 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                  java.util.Hashtable recoveredValue72 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprqi)(recoveredValue71)).spr_u3020_((java.util.Hashtable)(recoveredValue72));
                  return;
               }
            }
         }
      }
   }

   public void spr_u2521__u2023_/* $VF was: spr┡‣ */(ByteArrayInputStream bytearrayinputstream) throws IOException {
      this.spr_u2018_.spr_u2594_/* $VF was: spr▔ */(bytearrayinputstream);
      spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      spr_u25D0__u2023_/* $VF was: spr◐‣ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), this.spr_u2018_);
      this.spr_u232C_
         .spr_u254B__uFE34_/* $VF was: spr╋︴ */(this.spr_u21A1__u2023_/* $VF was: spr↡‣ */().spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */(), this.spr_u21A1__u2023_/* $VF was: spr↡‣ */().spr_u2531_/* $VF was: spr┱ */());
      this.spr_u201D_ = this.spr_u232C_.spr_u2542__uFE34_/* $VF was: spr╂︴ */();
      if (!this.spr_u232D_) {
         this.spr_u06E9__u2023_/* $VF was: spr۩‣ */();
      }
   }

   public void spr_u2592__u2023_/* $VF was: spr▒‣ */(sprqi sprqi) throws IOException {
      if (sprqi == null) {
         throw new IllegalArgumentException(sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("-Zf]YKxXo\\-\u000eiOd@eZ*Lo\u000ed[fB"));
      }

      if (this.spr_u2020_ != null) {
         throw new IllegalStateException(
            sprnkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0013g\u0011a\u0002pU$\u0011e\u001c$\u001dj\u001e}Rf\u0017$\u0011e\u001eh\u0017`Rk\u001cg\u0017")
         );
      }

      this.spr_u2020_ = sprqi;
      this.spr_u2030_ = new sprgbd();
      this.spr_u2030_.spr_u203C_ = 0;
      this.spr_u2026_ = new sprmzc(this.spr_u222B_, this.spr_u2030_);
      this.spr_u2030_.spr_u00AE_ = spr_u2022__uFE34_/* $VF was: spr•︴ */(sprqi.spr_u2586_/* $VF was: spr▆ */(), this.spr_u2026_.spr_u2580_/* $VF was: spr▀ */());
      this.spr_u2020_.spr_u2102_(this.spr_u2026_);
      this.spr_u232C_.spr_u252F_/* $VF was: spr┯ */(this.spr_u2026_);
      this.spr_u232C_.spr_u233C__uFE3B_/* $VF was: spr⌼︻ */(false);
      this.spr_u2157__u2022_/* $VF was: spr⅗• */();
   }

   public void spr_u322B__u20E1__u2022_/* $VF was: spr㈫⃡• */(sprfrc sprfrc) throws IOException {
      sprfcd sprfcd = new sprfcd(this, (short)13);
      sprfrc.spr_u251C__u2023_/* $VF was: spr├‣ */(sprfcd);
      sprfcd.spr_u232D__u2023_/* $VF was: spr⌭‣ */();
   }

   @Override
   public void spr_u253A__u2023_/* $VF was: spr┺‣ */(short i) throws IOException {
      switch (i) {
         case 41:

            if (sprzsc.spr_u25A9__u2023_/* $VF was: spr▩‣ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */()) && this.spr_u2031_ != null) {
               this.spr_u215B_/* $VF was: spr⅛ */(sprbbd.spr_u2031_);
               return;
            }
            break;
         default:
            super.spr_u253A__u2023_/* $VF was: spr┺‣ */((short)i);
      }
   }

   @Override
   public sprcrc spr_u2531__u00AC_/* $VF was: spr┱¬ */() {
      return this.spr_u2026_;
   }

   public void spr_u2594__u2023_/* $VF was: spr▔‣ */(sprbuc sprbuc) throws IOException {
      if (sprbuc == null) {
         throw new spryad((short)80);
      }

      sprfcd sprfcd = new sprfcd(this, (short)4);
      sprbuc.spr_u251C__u2023_/* $VF was: spr├‣ */(sprfcd);
      sprfcd.spr_u232D__u2023_/* $VF was: spr⌭‣ */();
   }

   @Override
   public void spr_u232D__uFE34_/* $VF was: spr⌭︴ */() {
      super.spr_u232D__uFE34_/* $VF was: spr⌭︴ */();
      this.spr_u2018_ = null;
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u201D_ = null;
   }

   public void spr_u25A0__u2023_/* $VF was: spr■‣ */(byte[] abyte) throws IOException {
      sprfcd sprfcd = new sprfcd(this, (short)12, abyte.length);
      sprfcd.write(abyte);
      sprfcd.spr_u232D__u2023_/* $VF was: spr⌭‣ */();
   }

   @Override
   public void spr_u250C__u2023_(short arg0, byte[] arg1) throws java.io.IOException {
      java.io.ByteArrayInputStream recoveredValue1 = new java.io.ByteArrayInputStream((byte[])(arg1));
      java.io.ByteArrayInputStream recoveredValue2 = recoveredValue1;
      switch (arg0) {
         case 0: case 2: case 3: case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 12: case 13: case 14: case 17: case 18: case 19: case 21: case 22: default: {
         com.spire.presentation.packages.spryad recoveredValue4 = new com.spire.presentation.packages.spryad((short)((short)(10)));
         throw recoveredValue4;
         }
         case 1: {
         com.spire.presentation.packages.spryuc recoveredValue5 = (com.spire.presentation.packages.spryuc)(this);
         looprecoveredValue6: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.spryuc recoveredValue7 = (com.spire.presentation.packages.spryuc)(recoveredValue5);
               recoveredValue5 = recoveredValue7;
               continue looprecoveredValue6;
            } else {
               short recoveredValue8 = ((com.spire.presentation.packages.sprkxc)(recoveredValue5)).spr_u21C6_;
               switch (recoveredValue8) {
                  case 0: {
                  com.spire.presentation.packages.spryuc recoveredValue9 = (com.spire.presentation.packages.spryuc)(this);
                  looprecoveredValue10: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.spryuc recoveredValue11 = (com.spire.presentation.packages.spryuc)(recoveredValue9);
                        recoveredValue9 = recoveredValue11;
                        continue looprecoveredValue10;
                     } else {
                        ((com.spire.presentation.packages.spryuc)(this)).spr_u257B__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(1);
                        ((com.spire.presentation.packages.spryuc)(this)).spr_u222E__uFE34_();
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(2);
                        com.spire.presentation.packages.sprqi recoveredValue12 = ((com.spire.presentation.packages.spryuc)(recoveredValue9)).spr_u2020_;
                        java.util.Vector recoveredValue13 = ((com.spire.presentation.packages.sprqi)(recoveredValue12)).spr_u257C__uFEFF__u2014_();
                        java.util.Vector recoveredValue14 = recoveredValue13;
                        joinrecoveredValue15: {
                  if (recoveredValue13 == null) {
                           
                           break joinrecoveredValue15;
                        } else {
                           ((com.spire.presentation.packages.spryuc)(this)).spr_u25CD__u2023_((java.util.Vector)(recoveredValue14));
                           
                           break joinrecoveredValue15;
                        }
                        }
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(3);
                        com.spire.presentation.packages.sprqi recoveredValue18 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                        com.spire.presentation.packages.sproc recoveredValue19 = ((com.spire.presentation.packages.sprqi)(recoveredValue18)).spr_u2590__uFEFF__u2014_();
                        ((com.spire.presentation.packages.spryuc)(this)).spr_u2018_ = recoveredValue19;
                        com.spire.presentation.packages.sproc recoveredValue20 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprcrc recoveredValue21 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
                        ((com.spire.presentation.packages.sproc)(recoveredValue20)).spr_u252F_((com.spire.presentation.packages.sprsc)(recoveredValue21));
                        com.spire.presentation.packages.sprqi recoveredValue22 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                        com.spire.presentation.packages.sprsj recoveredValue23 = ((com.spire.presentation.packages.sprqi)(recoveredValue22)).spr_u25A8_();
                        ((com.spire.presentation.packages.spryuc)(this)).spr_u203C_ = recoveredValue23;
                        java.lang.Object recoveredValue24 = null;
                        com.spire.presentation.packages.sprsj recoveredValue25 = ((com.spire.presentation.packages.spryuc)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprbbd recoveredValue35;
                        joinrecoveredValue26: {
                  if (recoveredValue25 != null) {
                           com.spire.presentation.packages.sproc recoveredValue27 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprsj recoveredValue28 = ((com.spire.presentation.packages.spryuc)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sproc)(recoveredValue27)).spr_u3027_((com.spire.presentation.packages.sprsj)(recoveredValue28));
                           com.spire.presentation.packages.sprsj recoveredValue29 = ((com.spire.presentation.packages.spryuc)(this)).spr_u203C_;
                           com.spire.presentation.packages.sprbbd recoveredValue30 = ((com.spire.presentation.packages.sprsj)(recoveredValue29)).spr_u2023__uFEFF__u2014_();
                           com.spire.presentation.packages.sprbbd recoveredValue31 = recoveredValue30;
                           ((com.spire.presentation.packages.spryuc)(this)).spr_u215C__u2022_((com.spire.presentation.packages.sprbbd)(recoveredValue30));
                           recoveredValue35 = (com.spire.presentation.packages.sprbbd)(recoveredValue31);
                           break joinrecoveredValue26;
                        } else {
                           com.spire.presentation.packages.sproc recoveredValue33 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2018_;
                           ((com.spire.presentation.packages.sproc)(recoveredValue33)).spr_u2521__uFEFF__u2014_();
                           recoveredValue35 = (com.spire.presentation.packages.sprbbd)((com.spire.presentation.packages.sprbbd)(recoveredValue24));
                           break joinrecoveredValue26;
                        }
                        }
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(4);
                        joinrecoveredValue36: {
                  if (recoveredValue35 == null) {
                           ((com.spire.presentation.packages.sprkxc)(this)).spr_u2018_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue36;
                        } else {
                           boolean recoveredValue38 = ((com.spire.presentation.packages.sprbbd)(recoveredValue35)).spr_u250A__u2013_();
                           if ((recoveredValue38 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue36;
                           } else {
                              ((com.spire.presentation.packages.sprkxc)(this)).spr_u2018_ = ((0 & 1) != 0);
                              
                              break joinrecoveredValue36;
                           }
                        }
                        }
                        boolean recoveredValue41 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2018_;
                        joinrecoveredValue42: {
                  if ((recoveredValue41 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue42;
                        } else {
                           com.spire.presentation.packages.sprqi recoveredValue44 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                           com.spire.presentation.packages.sprvyc recoveredValue45 = ((com.spire.presentation.packages.sprqi)(recoveredValue44)).spr_u2042__uFEFF__u2014_();
                           com.spire.presentation.packages.sprvyc recoveredValue46 = recoveredValue45;
                           if (recoveredValue45 == null) {
                              
                              break joinrecoveredValue42;
                           } else {
                              ((com.spire.presentation.packages.spryuc)(this)).spr_u203B__u2023_((com.spire.presentation.packages.sprvyc)(recoveredValue46));
                              
                              break joinrecoveredValue42;
                           }
                        }
                        }
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(5);
                        com.spire.presentation.packages.sproc recoveredValue49 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2018_;
                        byte[] recoveredValue50 = ((com.spire.presentation.packages.sproc)(recoveredValue49)).spr_u25A1__uFEFF__u2014_();
                        byte[] recoveredValue51 = recoveredValue50;
                        joinrecoveredValue52: {
                  if (recoveredValue50 == null) {
                           
                           break joinrecoveredValue52;
                        } else {
                           ((com.spire.presentation.packages.spryuc)(this)).spr_u25A0__u2023_((byte[])(recoveredValue51));
                           
                           break joinrecoveredValue52;
                        }
                        }
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(6);
                        com.spire.presentation.packages.sprsj recoveredValue55 = ((com.spire.presentation.packages.spryuc)(this)).spr_u203C_;
                        joinrecoveredValue56: {
                  if (recoveredValue55 == null) {
                           
                           break joinrecoveredValue56;
                        } else {
                           com.spire.presentation.packages.sprqi recoveredValue58 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                           com.spire.presentation.packages.sprfrc recoveredValue59 = ((com.spire.presentation.packages.sprqi)(recoveredValue58)).spr_u2546_();
                           ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_ = recoveredValue59;
                           com.spire.presentation.packages.sprfrc recoveredValue60 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_;
                           if (recoveredValue60 == null) {
                              
                              break joinrecoveredValue56;
                           } else {
                              com.spire.presentation.packages.sproc recoveredValue62 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2018_;
                              com.spire.presentation.packages.sprfrc recoveredValue63 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_;
                              ((com.spire.presentation.packages.sproc)(recoveredValue62)).spr_u246B__uFEFF__u2014_((com.spire.presentation.packages.sprfrc)(recoveredValue63));
                              com.spire.presentation.packages.sprfrc recoveredValue64 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_;
                              ((com.spire.presentation.packages.spryuc)(this)).spr_u322B__u20E1__u2022_((com.spire.presentation.packages.sprfrc)(recoveredValue64));
                              com.spire.presentation.packages.sprgcd recoveredValue65 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                              com.spire.presentation.packages.sprgg recoveredValue66 = ((com.spire.presentation.packages.sprgcd)(recoveredValue65)).spr_u252F__uFE3B_();
                              com.spire.presentation.packages.sprfrc recoveredValue67 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_;
                              java.util.Vector recoveredValue68 = ((com.spire.presentation.packages.sprfrc)(recoveredValue67)).spr_u2513__uFE34_();
                              com.spire.presentation.packages.sprzsc.spr_u2013__uFE34_((com.spire.presentation.packages.sprgg)(recoveredValue66), (java.util.Vector)(recoveredValue68));
                              
                              break joinrecoveredValue56;
                           }
                        }
                        }
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(7);
                        ((com.spire.presentation.packages.spryuc)(this)).spr_u2546__u2023_();
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(8);
                        com.spire.presentation.packages.sprgcd recoveredValue70 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                        com.spire.presentation.packages.sprgg recoveredValue71 = ((com.spire.presentation.packages.sprgcd)(recoveredValue70)).spr_u252F__uFE3B_();
                        ((com.spire.presentation.packages.sprgg)(recoveredValue71)).spr_u25A4_();
                        return;
                     }
                  }
                  }
                  default: {
                  com.spire.presentation.packages.spryad recoveredValue73 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                  throw recoveredValue73;
                  }
               }
            }
         }
         }
         case 11: {
         short recoveredValue74 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_;
         switch (recoveredValue74) {
            case 8: {
            com.spire.presentation.packages.spryuc recoveredValue75 = (com.spire.presentation.packages.spryuc)(this);
            looprecoveredValue76: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spryuc recoveredValue77 = (com.spire.presentation.packages.spryuc)(recoveredValue75);
                  recoveredValue75 = recoveredValue77;
                  continue looprecoveredValue76;
               } else {
                  com.spire.presentation.packages.sprqi recoveredValue78 = ((com.spire.presentation.packages.spryuc)(recoveredValue75)).spr_u2020_;
                  ((com.spire.presentation.packages.sprqi)(recoveredValue78)).spr_u258B_((java.util.Vector)(null));
                  com.spire.presentation.packages.sprfrc recoveredValue79 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_;
                  if (!(recoveredValue79 != null)) {
                     com.spire.presentation.packages.spryad recoveredValue81 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                     throw recoveredValue81;
                  }
                  ((com.spire.presentation.packages.spryuc)(this)).spr_u2557__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(10);
                  return;
               }
            }
            }
            case 9: {
            com.spire.presentation.packages.sprfrc recoveredValue82 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_;
            if (!(recoveredValue82 != null)) {
               com.spire.presentation.packages.spryad recoveredValue84 = new com.spire.presentation.packages.spryad((short)((short)(10)));
               throw recoveredValue84;
            }
            ((com.spire.presentation.packages.spryuc)(this)).spr_u2557__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
            ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(10);
            return;
            }
            default: {
            com.spire.presentation.packages.spryad recoveredValue86 = new com.spire.presentation.packages.spryad((short)((short)(10)));
            throw recoveredValue86;
            }
         }
         }
         case 15: {
         short recoveredValue87 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_;
         switch (recoveredValue87) {
            case 11: {
            com.spire.presentation.packages.spryuc recoveredValue88 = (com.spire.presentation.packages.spryuc)(this);
            looprecoveredValue89: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spryuc recoveredValue90 = (com.spire.presentation.packages.spryuc)(recoveredValue88);
                  recoveredValue88 = recoveredValue90;
                  continue looprecoveredValue89;
               } else {
                  boolean recoveredValue91 = ((com.spire.presentation.packages.spryuc)(recoveredValue88)).spr_u2157__u2023_();
                  if (!((recoveredValue91 ? 1 : 0) != 0)) {
                     com.spire.presentation.packages.spryad recoveredValue93 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                     throw recoveredValue93;
                  }
                  ((com.spire.presentation.packages.spryuc)(this)).spr_u250F__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(12);
                  return;
               }
            }
            }
            default: {
            com.spire.presentation.packages.spryad recoveredValue95 = new com.spire.presentation.packages.spryad((short)((short)(10)));
            throw recoveredValue95;
            }
         }
         }
         case 16: {
         short recoveredValue96 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_;
         switch (recoveredValue96) {
            case 8: {
            com.spire.presentation.packages.spryuc recoveredValue97 = (com.spire.presentation.packages.spryuc)(this);
            looprecoveredValue98: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spryuc recoveredValue99 = (com.spire.presentation.packages.spryuc)(recoveredValue97);
                  recoveredValue97 = recoveredValue99;
                  continue looprecoveredValue98;
               } else {
                  com.spire.presentation.packages.sprqi recoveredValue100 = ((com.spire.presentation.packages.spryuc)(recoveredValue97)).spr_u2020_;
                  ((com.spire.presentation.packages.sprqi)(recoveredValue100)).spr_u258B_((java.util.Vector)(null));
                  com.spire.presentation.packages.sprfrc recoveredValue101 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_;
                  if (recoveredValue101 != null) {
                     com.spire.presentation.packages.sprcrc recoveredValue102 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
                     boolean recoveredValue103 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue102));
                     if (!((recoveredValue103 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.spryad recoveredValue105 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                        throw recoveredValue105;
                     }
                     com.spire.presentation.packages.sprcrc recoveredValue106 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
                     boolean recoveredValue107 = com.spire.presentation.packages.sprzsc.spr_u25A9__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue106));
                     if ((recoveredValue107 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprbbd recoveredValue108 = com.spire.presentation.packages.sprbbd.spr_u2031_;
                        ((com.spire.presentation.packages.spryuc)(this)).spr_u215B_((com.spire.presentation.packages.sprbbd)(recoveredValue108));
                        ((com.spire.presentation.packages.spryuc)(this)).spr_u2521__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(11);
                        return;
                     } else {
                        com.spire.presentation.packages.sprbbd recoveredValue109 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2019_;
                        if (!(recoveredValue109 != null)) {
                           com.spire.presentation.packages.spryad recoveredValue111 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                           throw recoveredValue111;
                        }
                        ((com.spire.presentation.packages.spryuc)(this)).spr_u2521__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(11);
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sproc recoveredValue112 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2018_;
                     ((com.spire.presentation.packages.sproc)(recoveredValue112)).spr_u252C_();
                     ((com.spire.presentation.packages.spryuc)(this)).spr_u2521__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                     ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(11);
                     return;
                  }
               }
            }
            }
            case 9: {
            com.spire.presentation.packages.sprfrc recoveredValue113 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2031_;
            if (recoveredValue113 != null) {
               com.spire.presentation.packages.sprcrc recoveredValue114 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
               boolean recoveredValue115 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue114));
               if (!((recoveredValue115 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.spryad recoveredValue117 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                  throw recoveredValue117;
               }
               com.spire.presentation.packages.sprcrc recoveredValue118 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2531__u00AC_();
               boolean recoveredValue119 = com.spire.presentation.packages.sprzsc.spr_u25A9__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue118));
               if ((recoveredValue119 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprbbd recoveredValue120 = com.spire.presentation.packages.sprbbd.spr_u2031_;
                  ((com.spire.presentation.packages.spryuc)(this)).spr_u215B_((com.spire.presentation.packages.sprbbd)(recoveredValue120));
                  ((com.spire.presentation.packages.spryuc)(this)).spr_u2521__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(11);
                  return;
               } else {
                  com.spire.presentation.packages.sprbbd recoveredValue121 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2019_;
                  if (!(recoveredValue121 != null)) {
                     com.spire.presentation.packages.spryad recoveredValue123 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                     throw recoveredValue123;
                  }
                  ((com.spire.presentation.packages.spryuc)(this)).spr_u2521__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(11);
                  return;
               }
            } else {
               com.spire.presentation.packages.sproc recoveredValue124 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2018_;
               ((com.spire.presentation.packages.sproc)(recoveredValue124)).spr_u252C_();
               ((com.spire.presentation.packages.spryuc)(this)).spr_u2521__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(11);
               return;
            }
            }
            case 10: {
            ((com.spire.presentation.packages.spryuc)(this)).spr_u2521__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
            ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(11);
            return;
            }
            default: {
            com.spire.presentation.packages.spryad recoveredValue126 = new com.spire.presentation.packages.spryad((short)((short)(10)));
            throw recoveredValue126;
            }
         }
         }
         case 20: {
         short recoveredValue127 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_;
         switch (recoveredValue127) {
            case 11: {
            com.spire.presentation.packages.spryuc recoveredValue128 = (com.spire.presentation.packages.spryuc)(this);
            looprecoveredValue129: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spryuc recoveredValue130 = (com.spire.presentation.packages.spryuc)(recoveredValue128);
                  recoveredValue128 = recoveredValue130;
                  continue looprecoveredValue129;
               } else {
                  boolean recoveredValue131 = ((com.spire.presentation.packages.spryuc)(recoveredValue128)).spr_u2157__u2023_();
                  if (!((recoveredValue131 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.spryad recoveredValue133 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                     throw recoveredValue133;
                  }
                  ((com.spire.presentation.packages.spryuc)(this)).spr_u2544__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(13);
                  boolean recoveredValue134 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232D_;
                  joinrecoveredValue135: {
            if ((recoveredValue134 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue135;
                  } else {
                     com.spire.presentation.packages.sprqi recoveredValue137 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                     com.spire.presentation.packages.sprbuc recoveredValue138 = ((com.spire.presentation.packages.sprqi)(recoveredValue137)).spr_u2527__uFEFF__u2014_();
                     ((com.spire.presentation.packages.spryuc)(this)).spr_u2594__u2023_((com.spire.presentation.packages.sprbuc)(recoveredValue138));
                     ((com.spire.presentation.packages.spryuc)(this)).spr_u06E9__u2023_();
                     
                     break joinrecoveredValue135;
                  }
                  }
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(14);
                  ((com.spire.presentation.packages.spryuc)(this)).spr_u215F__u2023_();
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(15);
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(16);
                  return;
               }
            }
            }
            case 12: {
            ((com.spire.presentation.packages.spryuc)(this)).spr_u2544__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
            ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(13);
            boolean recoveredValue140 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232D_;
            joinrecoveredValue141: {
      if ((recoveredValue140 ? 1 : 0) == 0) {
               
               break joinrecoveredValue141;
            } else {
               com.spire.presentation.packages.sprqi recoveredValue143 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
               com.spire.presentation.packages.sprbuc recoveredValue144 = ((com.spire.presentation.packages.sprqi)(recoveredValue143)).spr_u2527__uFEFF__u2014_();
               ((com.spire.presentation.packages.spryuc)(this)).spr_u2594__u2023_((com.spire.presentation.packages.sprbuc)(recoveredValue144));
               ((com.spire.presentation.packages.spryuc)(this)).spr_u06E9__u2023_();
               
               break joinrecoveredValue141;
            }
            }
            ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(14);
            ((com.spire.presentation.packages.spryuc)(this)).spr_u215F__u2023_();
            ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(15);
            ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_ = (short)(16);
            return;
            }
            default: {
            com.spire.presentation.packages.spryad recoveredValue147 = new com.spire.presentation.packages.spryad((short)((short)(10)));
            throw recoveredValue147;
            }
         }
         }
         case 23: {
         short recoveredValue148 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u21C6_;
         switch (recoveredValue148) {
            case 8: {
            com.spire.presentation.packages.spryuc recoveredValue149 = (com.spire.presentation.packages.spryuc)(this);
            looprecoveredValue150: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spryuc recoveredValue151 = (com.spire.presentation.packages.spryuc)(recoveredValue149);
                  recoveredValue149 = recoveredValue151;
                  continue looprecoveredValue150;
               } else {
                  com.spire.presentation.packages.sprqi recoveredValue152 = ((com.spire.presentation.packages.spryuc)(this)).spr_u2020_;
                  java.util.Vector recoveredValue153 = com.spire.presentation.packages.spryuc.spr_u2526__u2023_((java.io.ByteArrayInputStream)(recoveredValue2));
                  ((com.spire.presentation.packages.sprqi)(recoveredValue152)).spr_u258B_((java.util.Vector)(recoveredValue153));
                  ((com.spire.presentation.packages.sprkxc)(recoveredValue149)).spr_u21C6_ = (short)(9);
                  return;
               }
            }
            }
            default: {
            com.spire.presentation.packages.spryad recoveredValue155 = new com.spire.presentation.packages.spryad((short)((short)(10)));
            throw recoveredValue155;
            }
         }
         }
      }
   }

   public boolean spr_u2157__u2023_/* $VF was: spr⅗‣ */() {
      return this.spr_u201C_ >= 0 && sprzsc.spr_u25A6__u2022_/* $VF was: spr▦• */(this.spr_u201C_);
   }
}
