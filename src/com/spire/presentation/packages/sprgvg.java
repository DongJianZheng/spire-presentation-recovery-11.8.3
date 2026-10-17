package com.spire.presentation.packages;


import com.spire.presentation.packages.sprce;
import com.spire.presentation.packages.sprcl;
import com.spire.presentation.packages.sprdah;
import com.spire.presentation.packages.spreq;
import com.spire.presentation.packages.sprizg;
import com.spire.presentation.packages.sprjah;
import com.spire.presentation.packages.sprmnja;
import com.spire.presentation.packages.sprmve;
import com.spire.presentation.packages.sprmxg;
import com.spire.presentation.packages.sproam;
import com.spire.presentation.packages.sprojm;
import com.spire.presentation.packages.sprqm;
import com.spire.presentation.packages.sprqqg;
import com.spire.presentation.packages.sprqqo;
import com.spire.presentation.packages.sprsm;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprvd;
import com.spire.presentation.packages.sprwdm;
import com.spire.presentation.packages.spryvg;
import com.spire.presentation.packages.sprzcm;
import com.spire.presentation.packages.sprzrg;
import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class sprgvg implements sprcl, sprqm {
   private OutputStream spr_u232D_;
   public static final int spr_u222E_ = 9;
   private byte[] spr_u232C_;
   private sprjah spr_u224B_;
   private sprsm spr_uFE34_;
   private sprvd spr_u2042_;
   private OutputStream spr_u2030_;
   public static final int spr_uFE3C_ = 8;
   public static final int spr_u2023_ = 11;
   private boolean spr_u2013_ ;
   private List<spryvg> spr_uFEFF__u2014_;
   public static final int spr_u00AC_ = 2;
   private boolean spr_uFE3B_;
   private int spr_u203B_;
   private SecureRandom spr_u00A7_;
   public static final int spr_u2046_ = 10;


   private byte[] spr_u25D1__u232C_(int i, byte[] input) {
      byte[] result = new byte[input.length + 3];
      result[0] = (byte)i;
      System.arraycopy(input, 0, result, 1, input.length);
      int checksum = 0;
      for (int index = 1; index != result.length - 2; index++) {
         checksum += result[index] & 255;
      }
      result[result.length - 2] = (byte)(checksum >> 8);
      result[result.length - 1] = (byte)checksum;
      return result;
   }

   private void spr_u203C__u232C_(spryvg item, byte[] data) throws IOException, sprtqg {
      sprzcm block;
      if (item instanceof sprdah) {
         sprdah special = (sprdah)item;
         block = item.spr_u00A7__u232B_/* $VF was: spr§⌫ */(special.spr_u2516__u232B_/* $VF was: spr┖⌫ */(this.spr_u203B_), this.spr_u2042_.spr_u2247__u2013_/* $VF was: spr≇– */(), data);
      } else {
         block = item.spr_u2013__u232B_/* $VF was: spr–⌫ */(this.spr_u203B_, data);
      }
      this.spr_u224B_.spr_u2595__u232B_/* $VF was: spr▕⌫ */(block);
   }

   private void spr_u2541__u232C_(spryvg item, int index, byte[] data) throws IOException, sprtqg {
      sprzcm block;
      if (item instanceof sprdah) {
         sprdah special = (sprdah)item;
         block = item.spr_u2523__u232B_/* $VF was: spr┣⌫ */(special.spr_u2516__u232B_/* $VF was: spr┖⌫ */(this.spr_u203B_), index, data);
      } else {
         block = item.spr_u2013__u232B_/* $VF was: spr–⌫ */(this.spr_u203B_, data);
      }
      this.spr_u224B_.spr_u2595__u232B_/* $VF was: spr▕⌫ */(block);
   }

   private void spr_u2535__u232C_(spryvg item, byte[] data) throws IOException, sprtqg {
      sprzcm block;
      if (item instanceof sprdah) {
         sprdah special = (sprdah)item;
         block = item.spr_u2013__u232B_/* $VF was: spr–⌫ */(special.spr_u2516__u232B_/* $VF was: spr┖⌫ */(this.spr_u203B_), data);
      } else {
         block = item.spr_u2013__u232B_/* $VF was: spr–⌫ */(this.spr_u203B_, data);
      }
      this.spr_u224B_.spr_u2595__u232B_/* $VF was: spr▕⌫ */(block);
   }

   public OutputStream spr_u233B__u232C_/* $VF was: spr⌻⌬ */(OutputStream outputstream, byte[] abyte) throws IOException, sprtqg {
      return this.spr_u2582__u232C_/* $VF was: spr▂⌬ */(outputstream, 0L, abyte);
   }

   

   public void spr_u2536__u232C_/* $VF was: spr┶⌬ */(boolean i) {
      this.spr_uFE3B_ = (boolean)i;
   }

   public OutputStream spr_u2554__u232B_/* $VF was: spr╔⌫ */(OutputStream outputstream, long i) throws IOException, sprtqg {
      return this.spr_u2582__u232C_/* $VF was: spr▂⌬ */(outputstream, i, null);
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      if (this.spr_u232D_ != null) {
         if (this.spr_uFE34_ != null) {
            new sprjah(this.spr_u2030_, 19, 20L).flush();
            byte[] abyte = this.spr_uFE34_.spr_u2525_/* $VF was: spr┥ */();
            this.spr_u232D_.write(abyte);
         }

         this.spr_u232D_.close();
         this.spr_u232D_ = null;
         this.spr_u224B_ = null;
      }
   }

   public void spr_u251B__u232C_/* $VF was: spr┛⌬ */(spryvg spryvg) {
      this.spr_uFEFF__u2014_.add(spryvg);
   }

   

   private java.io.OutputStream spr_u2582__u232C_(java.io.OutputStream arg0, long arg1, byte[] arg2) throws java.io.IOException, com.spire.presentation.packages.sprtqg, java.lang.IllegalStateException {
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u232D_;
      if (!(recoveredValue0 == null)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("?\u00036\u0003*\u0007,\t*F9\n*\u00039\u0002!F1\bx\t(\u00036F+\u00129\u0012="))))));
         throw recoveredValue4;
      }
      java.util.List recoveredValue5 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFEFF__u2014_;
      int recoveredValue6 = ((java.util.List)(recoveredValue5)).size();
      if (!(recoveredValue6 != 0)) {
         java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqqo.spr_u2156__u201C_((java.lang.String)(("_)\u0011#_%C?A2X)_f\\#E.^\"BfB6T%X X#U"))))));
         throw recoveredValue10;
      }
      boolean recoveredValue12;
      int recoveredValue16;
      com.spire.presentation.packages.sprjah recoveredValue17 = new com.spire.presentation.packages.sprjah((switch (0) { default -> {
         recoveredValue12 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2013_;
         joinrecoveredValue13: {
if ((recoveredValue12 ? 1 : 0) != 0) {
         recoveredValue16 = (int)(0);
         break joinrecoveredValue13;
      } else {
         recoveredValue16 = (int)(1);
         break joinrecoveredValue13;
      }
      }
         yield (java.io.OutputStream)(arg0);
      } }), (boolean)(((recoveredValue16 & 1) != 0)));
      ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue17;
      com.spire.presentation.packages.sprvd recoveredValue18 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprvd)(recoveredValue18)).spr_u250F_();
      ((com.spire.presentation.packages.sprgvg)(this)).spr_u203B_ = recoveredValue19;
      com.spire.presentation.packages.sprvd recoveredValue20 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
      java.security.SecureRandom recoveredValue21 = ((com.spire.presentation.packages.sprvd)(recoveredValue20)).spr_u21C6__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprgvg)(this)).spr_u00A7_ = recoveredValue21;
      boolean recoveredValue22 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFE3B_;
      int recoveredValue33;
      joinrecoveredValue23: {
if ((recoveredValue22 ? 1 : 0) != 0) {
         recoveredValue33 = (int)(0);
         break joinrecoveredValue23;
      } else {
         java.util.List recoveredValue25 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFEFF__u2014_;
         int recoveredValue26 = ((java.util.List)(recoveredValue25)).size();
         if (recoveredValue26 != 1) {
            recoveredValue33 = (int)(0);
            break joinrecoveredValue23;
         } else {
            java.util.List recoveredValue28 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFEFF__u2014_;
            java.lang.Object recoveredValue29 = ((java.util.List)(recoveredValue28)).get((int)(0));
            boolean recoveredValue30 = ((java.lang.Object)(recoveredValue29) instanceof com.spire.presentation.packages.sprdah);
            if ((recoveredValue30 ? 1 : 0) == 0) {
               recoveredValue33 = (int)(0);
               break joinrecoveredValue23;
            } else {
               recoveredValue33 = (int)(1);
               break joinrecoveredValue23;
            }
         }
      }
      }
      int recoveredValue34 = recoveredValue33;
      byte[] recoveredValue54;
      byte[] recoveredValue55;
      byte[] recoveredValue56;
      joinrecoveredValue35: {
if (recoveredValue34 == 0) {
         int recoveredValue36 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u203B_;
         java.security.SecureRandom recoveredValue37 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u00A7_;
         byte[] recoveredValue38 = com.spire.presentation.packages.sprmxg.spr_u2500__u232B_((int)(recoveredValue36), (java.security.SecureRandom)(recoveredValue37));
         byte[] recoveredValue39 = recoveredValue38;
         int recoveredValue40 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u203B_;
         byte[] recoveredValue41 = this.spr_u25D1__u232C_((int)(recoveredValue40), (byte[])(recoveredValue39));
         byte[] recoveredValue42 = recoveredValue41;
         byte[] recoveredValue43 = recoveredValue39;
         recoveredValue54 = (byte[])(recoveredValue39);
recoveredValue55 = (byte[])(recoveredValue42);
recoveredValue56 = (byte[])(recoveredValue43);
         break joinrecoveredValue35;
      } else {
         java.util.List recoveredValue45 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFEFF__u2014_;
         java.lang.Object recoveredValue46 = ((java.util.List)(recoveredValue45)).get((int)(0));
         com.spire.presentation.packages.sprdah recoveredValue47 = (com.spire.presentation.packages.sprdah)((java.lang.Object)(recoveredValue46));
         int recoveredValue48 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u203B_;
         byte[] recoveredValue49 = ((com.spire.presentation.packages.sprdah)(recoveredValue47)).spr_u2153__u2326_((int)(recoveredValue48));
         byte[] recoveredValue50 = recoveredValue49;
         java.lang.Object recoveredValue51 = null;
         byte[] recoveredValue52 = recoveredValue50;
         recoveredValue54 = (byte[])(recoveredValue50);
recoveredValue55 = (byte[])((byte[])(recoveredValue51));
recoveredValue56 = (byte[])(recoveredValue52);
         break joinrecoveredValue35;
      }
      }
      com.spire.presentation.packages.sprvd recoveredValue57 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
      boolean recoveredValue58 = ((com.spire.presentation.packages.sprvd)(recoveredValue57)).spr_u252C__u2013_();
      boolean recoveredValue59 = recoveredValue58;
      com.spire.presentation.packages.sprvd recoveredValue60 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
      int recoveredValue61 = ((com.spire.presentation.packages.sprvd)(recoveredValue60)).spr_u2247__u2013_();
      byte[] recoveredValue79;
      joinrecoveredValue62: {
if (recoveredValue61 == -1) {
         recoveredValue79 = (byte[])(recoveredValue56);
         break joinrecoveredValue62;
      } else {
         if ((recoveredValue59 ? 1 : 0) != 0) {
            recoveredValue79 = (byte[])(recoveredValue56);
            break joinrecoveredValue62;
         } else {
            int recoveredValue65 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u203B_;
            com.spire.presentation.packages.sprvd recoveredValue66 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
            int recoveredValue67 = ((com.spire.presentation.packages.sprvd)(recoveredValue66)).spr_u2247__u2013_();
            com.spire.presentation.packages.sprvd recoveredValue68 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
            int recoveredValue69 = ((com.spire.presentation.packages.sprvd)(recoveredValue68)).spr_u233E__u00AC_();
            byte[] recoveredValue70 = com.spire.presentation.packages.sproam.spr_u2522__u2476_((int)(2), (int)(recoveredValue65), (int)(recoveredValue67), (int)(recoveredValue69));
            byte[] recoveredValue71 = recoveredValue70;
            com.spire.presentation.packages.sprvd recoveredValue72 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
            int recoveredValue73 = ((com.spire.presentation.packages.sprvd)(recoveredValue72)).spr_u2247__u2013_();
            int recoveredValue74 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u203B_;
            byte[] recoveredValue75 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u232C_;
            byte[] recoveredValue76 = com.spire.presentation.packages.sprqqg.spr_u253C__u232B_((int)(recoveredValue73), (int)(recoveredValue74), (byte[])(recoveredValue54), (byte[])(recoveredValue75), (byte[])(recoveredValue71));
            byte[] recoveredValue77 = recoveredValue76;
            recoveredValue79 = (byte[])(recoveredValue77);
            break joinrecoveredValue62;
         }
      }
      }
      com.spire.presentation.packages.sprvd recoveredValue80 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
      com.spire.presentation.packages.sprvl recoveredValue81 = ((com.spire.presentation.packages.sprvd)(recoveredValue80)).spr_u2542__u2013_((byte[])(recoveredValue79));
      com.spire.presentation.packages.sprvl recoveredValue82 = recoveredValue81;
      com.spire.presentation.packages.sprsm recoveredValue83 = ((com.spire.presentation.packages.sprvl)(recoveredValue81)).spr_u2153__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprgvg)(this)).spr_uFE34_ = recoveredValue83;
      int recoveredValue84 = 0;
      int recoveredValue85 = (int)(recoveredValue84);
      int recoveredValue86 = (int)(0);
      looprecoveredValue87: while (true) {
         java.util.List recoveredValue88 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFEFF__u2014_;
         int recoveredValue89 = ((java.util.List)(recoveredValue88)).size();
         if (recoveredValue86 >= recoveredValue89) {
            try {
               boolean recoveredValue90 = ((java.lang.Object)(recoveredValue82) instanceof com.spire.presentation.packages.sprce);
               if (!((recoveredValue90 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprce recoveredValue91 = (com.spire.presentation.packages.sprce)((java.lang.Object)(recoveredValue82));
                  com.spire.presentation.packages.sprce recoveredValue92 = recoveredValue91;
                  if (!((recoveredValue59 ? 1 : 0) == 0)) {
                     byte[] recoveredValue93 = ((com.spire.presentation.packages.sprce)(recoveredValue92)).spr_u252A_();
                     byte[] recoveredValue94 = recoveredValue93;
                     com.spire.presentation.packages.sprojm recoveredValue100 = new com.spire.presentation.packages.sprojm((int)((((com.spire.presentation.packages.sprvd)((((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_))).spr_u250F_())), (int)((((com.spire.presentation.packages.sprce)(recoveredValue92)).spr_u21AE__u00AC_())), (int)((((com.spire.presentation.packages.sprce)(recoveredValue92)).spr_u233E__u00AC_())), (byte[])(recoveredValue94));
                     com.spire.presentation.packages.sprojm recoveredValue101 = recoveredValue100;
                     joinrecoveredValue102: {
               if (arg2 == null) {
                        int recoveredValue103 = ((com.spire.presentation.packages.sprce)(recoveredValue92)).spr_u233E__u00AC_();
                        int recoveredValue104 = (recoveredValue103 + 6);
                        long recoveredValue105 = (1L << recoveredValue104);
                        long recoveredValue106 = recoveredValue105;
                        long recoveredValue107 = (arg1 + recoveredValue106);
                        long recoveredValue108 = (recoveredValue107 - 1L);
                        long recoveredValue109 = (recoveredValue108 / recoveredValue106);
                        long recoveredValue110 = (recoveredValue109 * 16L);
                        long recoveredValue111 = (recoveredValue110 + 16L);
                        long recoveredValue112 = recoveredValue111;
                        com.spire.presentation.packages.sprizg recoveredValue119 = new com.spire.presentation.packages.sprizg((java.io.OutputStream)(arg0), (com.spire.presentation.packages.spreq)(recoveredValue101), (long)(((((((arg1 + recoveredValue112)) + 4L)) + ((long)((recoveredValue94.length)))))));
                        ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue119;
                        
                        break joinrecoveredValue102;
                     } else {
                        com.spire.presentation.packages.sprizg recoveredValue122 = new com.spire.presentation.packages.sprizg((java.io.OutputStream)(arg0), (com.spire.presentation.packages.spreq)(recoveredValue101), (byte[])(arg2));
                        ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue122;
                        
                        break joinrecoveredValue102;
                     }
                     }
                     com.spire.presentation.packages.sprjah recoveredValue124 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_;
                     java.io.OutputStream recoveredValue125 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u2440_((java.io.OutputStream)(recoveredValue124));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u232D_ = recoveredValue125;
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_ = recoveredValue125;
                     com.spire.presentation.packages.sprzrg recoveredValue128 = new com.spire.presentation.packages.sprzrg((java.io.OutputStream)((((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_)), (com.spire.presentation.packages.sprqm)(this));
                     return (java.io.OutputStream)(recoveredValue128);
                  }
                  com.spire.presentation.packages.sprvd recoveredValue129 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
                  int recoveredValue130 = ((com.spire.presentation.packages.sprvd)(recoveredValue129)).spr_u250F_();
                  int recoveredValue131 = ((com.spire.presentation.packages.sprce)(recoveredValue92)).spr_u21AE__u00AC_();
                  int recoveredValue132 = ((com.spire.presentation.packages.sprce)(recoveredValue92)).spr_u233E__u00AC_();
                  byte[] recoveredValue133 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u232C_;
                  com.spire.presentation.packages.sproam recoveredValue134 = com.spire.presentation.packages.sproam.spr_u253D__u2476_((int)(recoveredValue130), (int)(recoveredValue131), (int)(recoveredValue132), (byte[])(recoveredValue133));
                  com.spire.presentation.packages.sproam recoveredValue135 = recoveredValue134;
                  joinrecoveredValue136: {
            if (arg2 == null) {
                     int recoveredValue137 = ((com.spire.presentation.packages.sprce)(recoveredValue92)).spr_u233E__u00AC_();
                     int recoveredValue138 = (recoveredValue137 + 6);
                     long recoveredValue139 = (1L << recoveredValue138);
                     long recoveredValue140 = recoveredValue139;
                     long recoveredValue141 = (arg1 + recoveredValue140);
                     long recoveredValue142 = (recoveredValue141 - 1L);
                     long recoveredValue143 = (recoveredValue142 / recoveredValue140);
                     long recoveredValue144 = (recoveredValue143 * 16L);
                     long recoveredValue145 = (recoveredValue144 + 16L);
                     long recoveredValue146 = recoveredValue145;
                     com.spire.presentation.packages.sprizg recoveredValue154 = new com.spire.presentation.packages.sprizg((java.io.OutputStream)(arg0), (com.spire.presentation.packages.spreq)(recoveredValue135), (long)(((((((arg1 + recoveredValue146)) + 4L)) + ((long)(((((com.spire.presentation.packages.sprgvg)(this)).spr_u232C_).length)))))));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue154;
                     
                     break joinrecoveredValue136;
                  } else {
                     com.spire.presentation.packages.sprizg recoveredValue157 = new com.spire.presentation.packages.sprizg((java.io.OutputStream)(arg0), (com.spire.presentation.packages.spreq)(recoveredValue135), (byte[])(arg2));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue157;
                     
                     break joinrecoveredValue136;
                  }
                  }
                  com.spire.presentation.packages.sprjah recoveredValue159 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_;
                  java.io.OutputStream recoveredValue160 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u2440_((java.io.OutputStream)(recoveredValue159));
                  ((com.spire.presentation.packages.sprgvg)(this)).spr_u232D_ = recoveredValue160;
                  ((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_ = recoveredValue160;
                  com.spire.presentation.packages.sprzrg recoveredValue163 = new com.spire.presentation.packages.sprzrg((java.io.OutputStream)((((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_)), (com.spire.presentation.packages.sprqm)(this));
                  return (java.io.OutputStream)(recoveredValue163);
               }
               com.spire.presentation.packages.sprsm recoveredValue164 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFE34_;
               if (recoveredValue164 == null) {
                  com.spire.presentation.packages.sprwdm recoveredValue166 = new com.spire.presentation.packages.sprwdm();
                  com.spire.presentation.packages.sprwdm recoveredValue167 = recoveredValue166;
                  joinrecoveredValue168: {
            if (arg2 != null) {
                     com.spire.presentation.packages.sprizg recoveredValue170 = new com.spire.presentation.packages.sprizg((java.io.OutputStream)(arg0), (com.spire.presentation.packages.spreq)(recoveredValue167), (byte[])(arg2));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue170;
                     
                     break joinrecoveredValue168;
                  } else {
                     com.spire.presentation.packages.sprsm recoveredValue172 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFE34_;
                     long recoveredValue186;
                     joinrecoveredValue173: {
               if (recoveredValue172 != null) {
                        int recoveredValue174 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u257C_();
                        long recoveredValue175 = (long)(recoveredValue174);
                        long recoveredValue176 = (arg1 + recoveredValue175);
                        long recoveredValue177 = (recoveredValue176 + 2L);
                        long recoveredValue178 = (recoveredValue177 + 1L);
                        long recoveredValue179 = (recoveredValue178 + 22L);
                        recoveredValue186 = (long)(recoveredValue179);
                        break joinrecoveredValue173;
                     } else {
                        int recoveredValue181 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u257C_();
                        long recoveredValue182 = (long)(recoveredValue181);
                        long recoveredValue183 = (arg1 + recoveredValue182);
                        long recoveredValue184 = (recoveredValue183 + 2L);
                        recoveredValue186 = (long)(recoveredValue184);
                        break joinrecoveredValue173;
                     }
                     }
                     long recoveredValue187 = recoveredValue186;
                     com.spire.presentation.packages.sprizg recoveredValue190 = new com.spire.presentation.packages.sprizg((java.io.OutputStream)(arg0), (com.spire.presentation.packages.spreq)(recoveredValue167), (long)(recoveredValue187), (boolean)((((com.spire.presentation.packages.sprgvg)(this)).spr_u2013_)));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue190;
                     
                     break joinrecoveredValue168;
                  }
                  }
                  com.spire.presentation.packages.sprjah recoveredValue192 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_;
                  java.io.OutputStream recoveredValue193 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u2440_((java.io.OutputStream)(recoveredValue192));
                  ((com.spire.presentation.packages.sprgvg)(this)).spr_u232D_ = recoveredValue193;
                  ((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_ = recoveredValue193;
                  com.spire.presentation.packages.sprsm recoveredValue194 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFE34_;
                  joinrecoveredValue195: {
            if (recoveredValue194 == null) {
                     
                     break joinrecoveredValue195;
                  } else {
                     com.spire.presentation.packages.sprmve recoveredValue201 = new com.spire.presentation.packages.sprmve((java.io.OutputStream)((((com.spire.presentation.packages.sprsm)((((com.spire.presentation.packages.sprgvg)(this)).spr_uFE34_))).spr_u233C_())), (java.io.OutputStream)((((com.spire.presentation.packages.sprgvg)(this)).spr_u232D_)));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_ = recoveredValue201;
                     
                     break joinrecoveredValue195;
                  }
                  }
                  int recoveredValue203 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u257C_();
                  int recoveredValue204 = (recoveredValue203 + 2);
                  byte[] recoveredValue205 = new byte[recoveredValue204];
                  byte[] recoveredValue206 = recoveredValue205;
                  java.security.SecureRandom recoveredValue207 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u00A7_;
                  ((java.security.SecureRandom)(recoveredValue207)).nextBytes((byte[])(recoveredValue206));
                  int recoveredValue208 = recoveredValue206.length;
                  int recoveredValue209 = (recoveredValue208 - 1);
                  int recoveredValue210 = recoveredValue206.length;
                  int recoveredValue211 = (recoveredValue210 - 3);
                  byte recoveredValue212 = recoveredValue206[recoveredValue211];
                  recoveredValue206[recoveredValue209] = recoveredValue212;
                  int recoveredValue213 = recoveredValue206.length;
                  int recoveredValue214 = (recoveredValue213 - 2);
                  int recoveredValue215 = recoveredValue206.length;
                  int recoveredValue216 = (recoveredValue215 - 4);
                  byte recoveredValue217 = recoveredValue206[recoveredValue216];
                  recoveredValue206[recoveredValue214] = recoveredValue217;
                  java.io.OutputStream recoveredValue218 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_;
                  ((java.io.OutputStream)(recoveredValue218)).write((byte[])(recoveredValue206));
                  com.spire.presentation.packages.sprzrg recoveredValue221 = new com.spire.presentation.packages.sprzrg((java.io.OutputStream)((((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_)), (com.spire.presentation.packages.sprqm)(this));
                  return (java.io.OutputStream)(recoveredValue221);
               } else {
                  com.spire.presentation.packages.sproam recoveredValue223 = new com.spire.presentation.packages.sproam();
                  com.spire.presentation.packages.sproam recoveredValue224 = recoveredValue223;
                  boolean recoveredValue225 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2013_;
                  if (!((recoveredValue225 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprtqg recoveredValue229 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("+\u001f5\u000b=\u0012*\u000f;K=\b;K1\b,\u0003?\u00141\u0012!F(\u0007;\r=\u0012+F6\t,F+\u0013(\u00167\u0014,\u0003<F1\bx\t4\u0002x6\u001f6x\u00007\u00145\u0007,"))))));
                     throw recoveredValue229;
                  }
                  joinrecoveredValue230: {
            if (arg2 != null) {
                     com.spire.presentation.packages.sprizg recoveredValue232 = new com.spire.presentation.packages.sprizg((java.io.OutputStream)(arg0), (com.spire.presentation.packages.spreq)(recoveredValue224), (byte[])(arg2));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue232;
                     
                     break joinrecoveredValue230;
                  } else {
                     com.spire.presentation.packages.sprsm recoveredValue234 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFE34_;
                     long recoveredValue248;
                     joinrecoveredValue235: {
               if (recoveredValue234 != null) {
                        int recoveredValue236 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u257C_();
                        long recoveredValue237 = (long)(recoveredValue236);
                        long recoveredValue238 = (arg1 + recoveredValue237);
                        long recoveredValue239 = (recoveredValue238 + 2L);
                        long recoveredValue240 = (recoveredValue239 + 1L);
                        long recoveredValue241 = (recoveredValue240 + 22L);
                        recoveredValue248 = (long)(recoveredValue241);
                        break joinrecoveredValue235;
                     } else {
                        int recoveredValue243 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u257C_();
                        long recoveredValue244 = (long)(recoveredValue243);
                        long recoveredValue245 = (arg1 + recoveredValue244);
                        long recoveredValue246 = (recoveredValue245 + 2L);
                        recoveredValue248 = (long)(recoveredValue246);
                        break joinrecoveredValue235;
                     }
                     }
                     long recoveredValue249 = recoveredValue248;
                     com.spire.presentation.packages.sprizg recoveredValue252 = new com.spire.presentation.packages.sprizg((java.io.OutputStream)(arg0), (com.spire.presentation.packages.spreq)(recoveredValue224), (long)(recoveredValue249), (boolean)((((com.spire.presentation.packages.sprgvg)(this)).spr_u2013_)));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_ = recoveredValue252;
                     
                     break joinrecoveredValue230;
                  }
                  }
                  com.spire.presentation.packages.sprjah recoveredValue254 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u224B_;
                  java.io.OutputStream recoveredValue255 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u2440_((java.io.OutputStream)(recoveredValue254));
                  ((com.spire.presentation.packages.sprgvg)(this)).spr_u232D_ = recoveredValue255;
                  ((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_ = recoveredValue255;
                  com.spire.presentation.packages.sprsm recoveredValue256 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFE34_;
                  joinrecoveredValue257: {
            if (recoveredValue256 == null) {
                     
                     break joinrecoveredValue257;
                  } else {
                     com.spire.presentation.packages.sprmve recoveredValue263 = new com.spire.presentation.packages.sprmve((java.io.OutputStream)((((com.spire.presentation.packages.sprsm)((((com.spire.presentation.packages.sprgvg)(this)).spr_uFE34_))).spr_u233C_())), (java.io.OutputStream)((((com.spire.presentation.packages.sprgvg)(this)).spr_u232D_)));
                     ((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_ = recoveredValue263;
                     
                     break joinrecoveredValue257;
                  }
                  }
                  int recoveredValue265 = ((com.spire.presentation.packages.sprvl)(recoveredValue82)).spr_u257C_();
                  int recoveredValue266 = (recoveredValue265 + 2);
                  byte[] recoveredValue267 = new byte[recoveredValue266];
                  byte[] recoveredValue268 = recoveredValue267;
                  java.security.SecureRandom recoveredValue269 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u00A7_;
                  ((java.security.SecureRandom)(recoveredValue269)).nextBytes((byte[])(recoveredValue268));
                  int recoveredValue270 = recoveredValue268.length;
                  int recoveredValue271 = (recoveredValue270 - 1);
                  int recoveredValue272 = recoveredValue268.length;
                  int recoveredValue273 = (recoveredValue272 - 3);
                  byte recoveredValue274 = recoveredValue268[recoveredValue273];
                  recoveredValue268[recoveredValue271] = recoveredValue274;
                  int recoveredValue275 = recoveredValue268.length;
                  int recoveredValue276 = (recoveredValue275 - 2);
                  int recoveredValue277 = recoveredValue268.length;
                  int recoveredValue278 = (recoveredValue277 - 4);
                  byte recoveredValue279 = recoveredValue268[recoveredValue278];
                  recoveredValue268[recoveredValue276] = recoveredValue279;
                  java.io.OutputStream recoveredValue280 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_;
                  ((java.io.OutputStream)(recoveredValue280)).write((byte[])(recoveredValue268));
                  com.spire.presentation.packages.sprzrg recoveredValue283 = new com.spire.presentation.packages.sprzrg((java.io.OutputStream)((((com.spire.presentation.packages.sprgvg)(this)).spr_u2030_)), (com.spire.presentation.packages.sprqm)(this));
                  return (java.io.OutputStream)(recoveredValue283);
               }
            } catch (java.lang.Exception recoveredValue284) {
               com.spire.presentation.packages.sprtqg recoveredValue288 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprqqo.spr_u2156__u201C_((java.lang.String)(("t>R#A2X)_fR4T'E/_!\u0011%X6Y#C"))))), (java.lang.Exception)(recoveredValue284));
               throw recoveredValue288;
            }
         } else {
            java.util.List recoveredValue289 = ((com.spire.presentation.packages.sprgvg)(this)).spr_uFEFF__u2014_;
            java.lang.Object recoveredValue290 = ((java.util.List)(recoveredValue289)).get((int)(recoveredValue85));
            com.spire.presentation.packages.spryvg recoveredValue291 = (com.spire.presentation.packages.spryvg)((java.lang.Object)(recoveredValue290));
            com.spire.presentation.packages.spryvg recoveredValue292 = recoveredValue291;
            boolean recoveredValue293 = ((java.lang.Object)(recoveredValue82) instanceof com.spire.presentation.packages.sprce);
            joinrecoveredValue294: {
      if ((recoveredValue293 ? 1 : 0) == 0) {
               this.spr_u2535__u232C_((com.spire.presentation.packages.spryvg)(recoveredValue292), (byte[])(recoveredValue55));
               
               break joinrecoveredValue294;
            } else {
               com.spire.presentation.packages.sprce recoveredValue296 = (com.spire.presentation.packages.sprce)((java.lang.Object)(recoveredValue82));
               com.spire.presentation.packages.sprce recoveredValue297 = recoveredValue296;
               if ((recoveredValue59 ? 1 : 0) == 0) {
                  int recoveredValue298 = ((com.spire.presentation.packages.sprce)(recoveredValue297)).spr_u21AE__u00AC_();
                  this.spr_u2541__u232C_((com.spire.presentation.packages.spryvg)(recoveredValue292), (int)(recoveredValue298), (byte[])(recoveredValue55));
                  
                  break joinrecoveredValue294;
               } else {
                  this.spr_u203C__u232C_((com.spire.presentation.packages.spryvg)(recoveredValue292), (byte[])(recoveredValue55));
                  
                  break joinrecoveredValue294;
               }
            }
            }
            int recoveredValue301 = recoveredValue85 + (1);
            int recoveredValue302 = (int)(recoveredValue301);
            int recoveredValue303 = (int)(recoveredValue301);
            recoveredValue85 = recoveredValue302;
            recoveredValue86 = recoveredValue303;
            continue looprecoveredValue87;
         }
      }
   }


   public sprgvg(com.spire.presentation.packages.sprvd arg0, boolean arg1) {
      super();
      this.spr_u2013_ = ((0 & 1) != 0);
      byte[] recoveredValue0 = new byte[32];
      this.spr_u232C_ = recoveredValue0;
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList();
      this.spr_uFEFF__u2014_ = (java.util.List<com.spire.presentation.packages.spryvg>)(recoveredValue2);
      this.spr_uFE3B_ = ((0 & 1) != 0);
      this.spr_u2042_ = arg0;
      this.spr_u2013_ = arg1;
      com.spire.presentation.packages.sprvd recoveredValue3 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprvd)(recoveredValue3)).spr_u250F_();
      this.spr_u203B_ = recoveredValue4;
      com.spire.presentation.packages.sprvd recoveredValue5 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u2042_;
      java.security.SecureRandom recoveredValue6 = ((com.spire.presentation.packages.sprvd)(recoveredValue5)).spr_u21C6__uFEFF__u2014_();
      this.spr_u00A7_ = recoveredValue6;
      java.security.SecureRandom recoveredValue7 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u00A7_;
      byte[] recoveredValue8 = ((com.spire.presentation.packages.sprgvg)(this)).spr_u232C_;
      ((java.security.SecureRandom)(recoveredValue7)).nextBytes((byte[])(recoveredValue8));
      return;
   }

   public sprgvg(com.spire.presentation.packages.sprvd arg0) {
      this((com.spire.presentation.packages.sprvd)(arg0), (boolean)(((0 & 1) != 0)));
      return;
   }
}
