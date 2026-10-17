package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprdah extends spryvg {
   private int spr_u2018_;
   private SecureRandom spr_u2020_;
   private char[] spr_u2026_;
   private sprsm spr_u203C_;
   private sprpik spr_u201D_;
   private int spr_u2031_ = -1;

   @Override
   public sprzcm spr_u00A7__u232B_/* $VF was: spr§⌫ */(int i, int j, byte[] abyte) throws sprtqg {
      return this.spr_u2013__u232B_/* $VF was: spr–⌫ */(i, abyte);
   }

   public sprdah spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2020_ = securerandom;
      return this;
   }

   @Override
   public com.spire.presentation.packages.sprzcm spr_u2523__u232B_(int arg0, int arg1, byte[] arg2) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprzcm recoveredValue0 = this.spr_uFEFF__u2014__u232B_((int)(arg0), (int)(arg1), (byte[])(arg2));
      return (com.spire.presentation.packages.sprzcm)(recoveredValue0);
   }

   public sprdah(char[] achar, sprmjm sprmjm) {
      this.spr_u2026_ = achar;
      this.spr_u201D_ = new sprpik(sprmjm);
   }

   public sprdah spr_u2510__u2326_/* $VF was: spr┐⌦ */(int i) {
      this.spr_u2031_ = i;
      return this;
   }

   public abstract byte[] spr_u2508__u232B_/* $VF was: spr┈⌫ */(int i, byte[] abyte, byte[] abyte1) throws sprtqg;

   public sprdah(char[] achar, sprsm sprsm, int i) {
      this.spr_u2026_ = achar;
      this.spr_u203C_ = sprsm;
      if (i >= 0 && i <= 255) {
         this.spr_u2018_ = i;
      } else {
         throw new IllegalArgumentException(sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?1N5x4yz{;a/hzb/y)d>hzb<-(l4j?-j-.bz?o8t"));
      }
   }

   @Override
   public sprzcm spr_u2013__u232B_/* $VF was: spr–⌫ */(int i, byte[] abyte) throws sprtqg {
      if (abyte == null) {
         return sprjem.spr_u2444__u2476_/* $VF was: spr⑄⑶ */(i, this.spr_u201D_, null);
      }

      byte[] abyte1 = this.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(i);
      byte[] abyte3 = new byte[abyte.length - 2];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte, 0, abyte2, 0, abyte2.length);
      return sprjem.spr_u2444__u2476_/* $VF was: spr⑄⑶ */(i, this.spr_u201D_, this.spr_u2508__u232B_/* $VF was: spr┈⌫ */(i, abyte1, abyte2));
   }

   public int spr_u2516__u232B_/* $VF was: spr┖⌫ */(int i) {
      return this.spr_u2031_ < 0 ? i : this.spr_u2031_;
   }

   public byte[] spr_u2153__u2326_/* $VF was: spr⅓⌦ */(int i) throws sprtqg {
      if (this.spr_u201D_ == null) {
         byte[] abyte1 = new byte[8];
         boolean flag = true;
         byte[] abyte = abyte1;
         if (this.spr_u2020_ == null) {
            this.spr_u2020_ = new SecureRandom();
         }

         this.spr_u2020_.nextBytes(abyte);
         this.spr_u201D_ = new sprpik(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */(), abyte, this.spr_u2018_);
      }

      return sprbyg.spr_u2556__u2326_/* $VF was: spr╖⌦ */(this.spr_u203C_, i, this.spr_u201D_, this.spr_u2026_);
   }

   public sprdah(char[] achar, sprsm sprsm) {
      this(achar, sprsm, 96);
   }

   private com.spire.presentation.packages.sprzcm spr_uFEFF__u2014__u232B_(int arg0, int arg1, byte[] arg2) throws com.spire.presentation.packages.sprtqg {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprdah)(this)).spr_u2153__u2326_((int)(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[4];
      recoveredValue2[0] = (byte)(-61);
      recoveredValue2[1] = (byte)(6);
      byte recoveredValue3 = (byte)(arg0);
      recoveredValue2[2] = recoveredValue3;
      byte recoveredValue4 = (byte)(arg1);
      recoveredValue2[3] = recoveredValue4;
      byte[] recoveredValue5 = recoveredValue2;
      com.spire.presentation.packages.sprjzk recoveredValue9 = new com.spire.presentation.packages.sprjzk((com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.sprohl())));
      com.spire.presentation.packages.sprjzk recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprivk recoveredValue12 = new com.spire.presentation.packages.sprivk((byte[])(recoveredValue1), (byte[])(null), (byte[])(recoveredValue5));
      ((com.spire.presentation.packages.sprjzk)(recoveredValue10)).spr_u2590__u2013_((com.spire.presentation.packages.sprut)(recoveredValue12));
      int recoveredValue13 = com.spire.presentation.packages.sprycm.spr_u232D__u2476_((int)(arg0));
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      int recoveredValue16 = recoveredValue15.length;
      int recoveredValue17 = ((com.spire.presentation.packages.sprjzk)(recoveredValue10)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue15), (int)(0), (int)(recoveredValue16));
      int recoveredValue18 = arg2.length;
      int recoveredValue19 = (recoveredValue18 - 3);
      byte[] recoveredValue20 = new byte[recoveredValue19];
      byte[] recoveredValue21 = recoveredValue20;
      int recoveredValue22 = recoveredValue21.length;
      java.lang.System.arraycopy((java.lang.Object)(arg2), (int)(1), (java.lang.Object)(recoveredValue21), (int)(0), (int)(recoveredValue22));
      int recoveredValue23 = com.spire.presentation.packages.sprsgm.spr_u2591__u2476_((int)(arg1));
      byte[] recoveredValue24 = new byte[recoveredValue23];
      byte[] recoveredValue25 = recoveredValue24;
      java.security.SecureRandom recoveredValue26 = ((com.spire.presentation.packages.sprdah)(this)).spr_u2020_;
      ((java.security.SecureRandom)(recoveredValue26)).nextBytes((byte[])(recoveredValue25));
      com.spire.presentation.packages.sprzu recoveredValue27 = com.spire.presentation.packages.sprlxg.spr_u2529__u2326_((int)(arg0), (int)(arg1));
      com.spire.presentation.packages.sprzu recoveredValue28 = recoveredValue27;
      com.spire.presentation.packages.sprtxk recoveredValue32 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue15)))), (int)(128), (byte[])(recoveredValue25), (byte[])(recoveredValue5));
      ((com.spire.presentation.packages.spriw)(recoveredValue28)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue32));
      int recoveredValue33 = com.spire.presentation.packages.sprsgm.spr_u258E__u2500_((int)(arg1));
      int recoveredValue34 = recoveredValue33;
      int recoveredValue35 = recoveredValue21.length;
      int recoveredValue36 = ((com.spire.presentation.packages.spriw)(recoveredValue28)).spr_u2584__uFEFF__u2014_((int)(recoveredValue35));
      byte[] recoveredValue37 = new byte[recoveredValue36];
      byte[] recoveredValue38 = recoveredValue37;
      int recoveredValue39 = recoveredValue21.length;
      int recoveredValue40 = ((com.spire.presentation.packages.spriw)(recoveredValue28)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue21), (int)(0), (int)(recoveredValue39), (byte[])(recoveredValue38), (int)(0));
      int recoveredValue41 = recoveredValue40;
      int recoveredValue52;
      tryExitrecoveredValue42: {
try {
         int recoveredValue43 = ((com.spire.presentation.packages.spriw)(recoveredValue28)).spr_u257E_((byte[])(recoveredValue38), (int)(recoveredValue41));
         int recoveredValue44 = (recoveredValue41 + recoveredValue43);
         int recoveredValue45 = recoveredValue44;
         recoveredValue52 = (int)(recoveredValue45);
         break tryExitrecoveredValue42;
      } catch (com.spire.presentation.packages.sprull recoveredValue47) {
         com.spire.presentation.packages.sprtqg recoveredValue51 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprqld.spr_u2156__u201C_((java.lang.String)(("\u0004u\tz\b`Gq\tw\u0015m\u0017`Gg\u0002g\u0014}\bzG}\tr\b"))))), (java.lang.Exception)(recoveredValue47));
         throw recoveredValue51;
      }
      }
      int recoveredValue53 = recoveredValue38.length;
      int recoveredValue54 = (recoveredValue53 - recoveredValue34);
      byte[] recoveredValue55 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue38), (int)(0), (int)(recoveredValue54));
      byte[] recoveredValue56 = recoveredValue55;
      int recoveredValue57 = recoveredValue56.length;
      int recoveredValue58 = recoveredValue38.length;
      byte[] recoveredValue59 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue38), (int)(recoveredValue57), (int)(recoveredValue58));
      byte[] recoveredValue60 = recoveredValue59;
      com.spire.presentation.packages.sprpik recoveredValue61 = ((com.spire.presentation.packages.sprdah)(this)).spr_u201D_;
      com.spire.presentation.packages.sprjem recoveredValue62 = com.spire.presentation.packages.sprjem.spr_u21AE__u2500_((int)(arg0), (int)(arg1), (byte[])(recoveredValue25), (com.spire.presentation.packages.sprpik)(recoveredValue61), (byte[])(recoveredValue56), (byte[])(recoveredValue60));
      return (com.spire.presentation.packages.sprzcm)(recoveredValue62);
   }
}
