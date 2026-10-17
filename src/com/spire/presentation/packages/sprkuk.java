package com.spire.presentation.packages;

import java.util.Vector;

public class sprkuk implements sprzu {
   private byte[] spr_uFE3C_;
   private int spr_u2023_;
   private byte[] spr_u2013_ ;
   private sprmr spr_uFEFF__u2014_;
   private int spr_u00AC_;
   private long spr_uFE3B_;
   private byte[] spr_u203B_;
   private byte[] spr_u00A7_;
   private boolean spr_u2046_;
   private int spr_u2122_;
   private byte[] spr_u2021_;
   private byte[] spr_u2022_;
   private sprmr spr_u00AE_;
   private byte[] spr_u00A9_;
   private byte[] spr_u2019_;
   private long spr_u00B6_;
   private static final int spr_u201C_ = 16;
   private byte[] spr_u2018_;
   private Vector spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u00A9_[this.spr_u2023_] = (byte)i;
      if (++this.spr_u2023_ == this.spr_u00A9_.length) {
         this.spr_u2556__uFE3C_/* $VF was: spr╖︼ */();
      }
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u00AC_;
      if (this.spr_u2046_) {
         return j + this.spr_u2122_;
      } else {
         return j < this.spr_u2122_ ? 0 : j - this.spr_u2122_;
      }
   }

   public static int spr_u25A4__uFE3B_/* $VF was: spr▤︻ */(byte[] abyte, byte[] abyte1) {
      int i = 16;
      int j = 0;

      while (--i >= 0) {
         int k = abyte[i] & 255;
         abyte1[i] = (byte)(k << 1 | j);
         j = k >>> 7 & 1;
      }

      return j;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      boolean flag = this.spr_u2046_;
      this.spr_u2046_ = (boolean)i;
      this.spr_u203B_ = null;
      sprtpk sprtpk;
      byte[] abyte;
      sprkuk sprkuk;
      if (sprbj instanceof sprtxk) {
         sprtxk sprtxk;
         abyte = (sprtxk = (sprtxk)sprbj).spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u201D_ = sprtxk.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         int j;
         if ((j = sprtxk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()) < 64 || j > 128 || j % 8 != 0) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("wkHdRlZ%HdRp[%XjL%sD}%MlD`\u0004%")).append(j).toString()
            );
         }

         sprkuk = this;
         this.spr_u2122_ = j / 8;
         sprtpk = sprtxk.spr_u2447_/* $VF was: spr⑇ */();
      } else {
         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("&_9P#X+\u0011?P=P\"T;T=BoA.B<T+\u0011;^o~\fs"));
         }

         sprkpk sprkpkx;
         sprkpk sprkpkx__local89_17 = sprkpkx = (sprkpk)sprbj;
         abyte = sprkpkx__local89_17.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u201D_ = null;
         this.spr_u2122_ = 16;
         sprtpk = (sprtpk)sprkpkx__local89_17.spr_u25D1_/* $VF was: spr◑ */();
         sprkuk = this;
      }

      byte[] abyte3 = new byte[16];
      boolean flag3 = true;
      sprkuk.spr_u00A9_ = abyte3;
      abyte3 = new byte[i ? 16 : 16 + this.spr_u2122_];
      flag3 = true;
      this.spr_u2026_ = abyte3;
      if (abyte == null) {
         byte[] abyte1 = new byte[0];
         boolean flag2 = true;
         abyte = abyte1;
      }

      if (abyte.length > 15) {
         throw new IllegalArgumentException(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("wS\u001ehKvJ%\\`\u001ekQ%SjL`\u001eqVdP%\u000f0\u001egGq[v"));
      }

      if (sprtpk != null) {
         sprkuk = this;
         this.spr_uFEFF__u2014_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprtpk);
         this.spr_u00AE_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprtpk);
         this.spr_u2013_ = null;
      } else {
         if (flag != i) {
            throw new IllegalArgumentException(
               sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("R._!^;\u0011,Y._(ToT!R=H?E&_(\u0011<E.E*\u00118X;Y D;\u0011?C G&U&_(\u0011$T6\u001f")
            );
         }

         sprkuk = this;
      }

      abyte3 = new byte[16];
      flag3 = true;
      sprkuk.spr_u00A7_ = abyte3;
      this.spr_uFEFF__u2014_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00A7_, 0, this.spr_u00A7_, 0);
      this.spr_u203C_ = spr_u2543__uFE3C_/* $VF was: spr╃︼ */(this.spr_u00A7_);
      this.spr_u2020_ = new Vector();
      this.spr_u2020_.addElement(spr_u2543__uFE3C_/* $VF was: spr╃︼ */(this.spr_u203C_));
      int k1;
      int l1 = (k1 = this.spr_u2583__uFE3C_/* $VF was: spr▃︼ */(abyte)) % 8;
      int k = k1 / 8;
      if (l1 == 0) {
         sprkuk = this;
         System.arraycopy(this.spr_u2022_, k, this.spr_u2021_, 0, 16);
      } else {
         int l;
         for (int i2 = l = 0; i2 < 16; i2 = l) {
            byte b0 = this.spr_u2022_[k];
            k++;
            int i1 = b0 & 255;
            int j1 = this.spr_u2022_[k] & 255;
            int j2 = l;
            b0 = (byte)(i1 << l1 | j1 >>> 8 - l1);
            l++;
            this.spr_u2021_[j2] = b0;
         }

         sprkuk = this;
      }

      sprkuk.spr_u2023_ = 0;
      this.spr_u00AC_ = 0;
      this.spr_u00B6_ = 0L;
      this.spr_uFE3B_ = 0L;
      byte[] abyte5 = new byte[16];
      boolean flag5 = true;
      this.spr_u2019_ = abyte5;
      byte[] abyte4 = new byte[16];
      boolean flag1 = true;
      this.spr_u2031_ = abyte4;
      System.arraycopy(this.spr_u2021_, 0, this.spr_uFE3C_, 0, 16);
      byte[] abyte2 = new byte[16];
      boolean flag4 = true;
      this.spr_u2018_ = abyte2;
      if (this.spr_u201D_ != null) {
         this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u201D_, 0, this.spr_u201D_.length);
      }
   }

   public byte[] spr_u257A__uFE3B_/* $VF was: spr╺︻ */(int i) {
      for (int j = i; j >= this.spr_u2020_.size(); j = i) {
         this.spr_u2020_.addElement(spr_u2543__uFE3C_/* $VF was: spr╃︼ */((byte[])this.spr_u2020_.lastElement()));
      }

      return (byte[])this.spr_u2020_.elementAt(i);
   }

   public void spr_u3004__uFE3B_/* $VF was: spr〄︻ */(byte[] abyte, int i) {
      if (abyte.length < i + 16) {
         throw new sprwjl(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("JKqNpJ%\\pXc[w\u001eqQj\u001evVjLq"));
      }

      if (this.spr_u2046_) {
         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2018_, this.spr_u2026_);
         this.spr_u00AC_ = 0;
      }

      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_uFE3C_, this.spr_u257A__uFE3B_/* $VF was: spr╺︻ */(spr_u25A8__uFE3C_/* $VF was: spr▨︼ */(++this.spr_uFE3B_)));
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_uFE3C_);
      this.spr_u00AE_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u2026_, 0);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, this.spr_uFE3C_);
      System.arraycopy(this.spr_u2026_, 0, abyte, i, 16);
      if (!this.spr_u2046_) {
         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2018_, this.spr_u2026_);
         System.arraycopy(this.spr_u2026_, 16, this.spr_u2026_, 0, this.spr_u2122_);
         this.spr_u00AC_ = this.spr_u2122_;
      }
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      if (this.spr_u203B_ == null) {
         byte[] abyte = new byte[this.spr_u2122_];
         boolean flag = true;
         return abyte;
      } else {
         return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203B_);
      }
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      this.spr_u2026_[this.spr_u00AC_] = (byte)i;
      if (++this.spr_u00AC_ == this.spr_u2026_.length) {
         this.spr_u3004__uFE3B_/* $VF was: spr〄︻ */(abyte, j);
         return 16;
      } else {
         return 0;
      }
   }

   public void spr_u2556__uFE3C_/* $VF was: spr╖︼ */() {
      this.spr_u2515__uFE3C_/* $VF was: spr┕︼ */(this.spr_u257A__uFE3B_/* $VF was: spr╺︻ */(spr_u25A8__uFE3C_/* $VF was: spr▨︼ */(++this.spr_u00B6_)));
      this.spr_u2023_ = 0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (abyte.length < i + j) {
         throw new sprddl(sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006_?D;\u0011-D)W*CoE ^oB'^=E"));
      }

      byte b0 = 0;

      int l;
      for (int i1 = l = 0; i1 < j; i1 = ++l) {
         this.spr_u2026_[this.spr_u00AC_] = abyte[i + l];
         if (++this.spr_u00AC_ == this.spr_u2026_.length) {
            byte b1 = b0;
            b0 += 16;
            this.spr_u3004__uFE3B_/* $VF was: spr〄︻ */(abyte1, k + b1);
         }
      }

      return b0;
   }

   public int spr_u2583__uFE3C_/* $VF was: spr▃︼ */(byte[] abyte) {
      byte[] abyte3 = new byte[16];
      byte b0 = 1;
      byte[] abyte1 = abyte3;
      System.arraycopy(abyte, 0, abyte1, abyte1.length - abyte.length, abyte.length);
      abyte1[0] = (byte)(this.spr_u2122_ << 4);
      abyte1[15 - abyte.length] = (byte)(abyte1[15 - abyte.length] | 1);
      int i = abyte1[15] & 63;
      abyte1[15] = (byte)(abyte1[15] & 192);
      if (this.spr_u2013_ == null || !sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, this.spr_u2013_)) {
         abyte3 = new byte[16];
         b0 = 1;
         byte[] abyte2 = abyte3;
         this.spr_u2013_ = abyte1;
         this.spr_uFEFF__u2014_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2013_, 0, abyte2, 0);
         System.arraycopy(abyte2, 0, this.spr_u2022_, 0, 16);
         int j = 0;

         for (int k = j; k < 8; k = j) {
            int l = 16 + j;
            b0 = (byte)(abyte2[j] ^ abyte2[j + 1]);
            j++;
            this.spr_u2022_[l] = b0;
         }
      }

      return i;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u00AE_.spr_u2589_/* $VF was: spr▉ */()).append(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011J}G")).toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      byte[] abyte1 = null;
      if (!this.spr_u2046_) {
         if (this.spr_u00AC_ < this.spr_u2122_) {
            throw new sprull(sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+P;PoE ^oB'^=E"));
         }

         this.spr_u00AC_ = this.spr_u00AC_ - this.spr_u2122_;
         byte[] abyte4 = new byte[this.spr_u2122_];
         boolean flag1 = true;
         abyte1 = abyte4;
         System.arraycopy(this.spr_u2026_, this.spr_u00AC_, abyte1, 0, this.spr_u2122_);
      }

      if (this.spr_u2023_ > 0) {
         spr_u2154__uFE3C_/* $VF was: spr⅔︼ */(this.spr_u00A9_, this.spr_u2023_);
         this.spr_u2515__uFE3C_/* $VF was: spr┕︼ */(this.spr_u00A7_);
      }

      if (this.spr_u00AC_ > 0) {
         if (this.spr_u2046_) {
            spr_u2154__uFE3C_/* $VF was: spr⅔︼ */(this.spr_u2026_, this.spr_u00AC_);
            spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2018_, this.spr_u2026_);
         }

         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_uFE3C_, this.spr_u00A7_);
         byte[] abyte3 = new byte[16];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         this.spr_uFEFF__u2014_.spr_u2543_/* $VF was: spr╃ */(this.spr_uFE3C_, 0, abyte2, 0);
         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2026_, abyte2);
         if (abyte.length < i + this.spr_u00AC_) {
            throw new sprwjl(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("JKqNpJ%\\pXc[w\u001eqQj\u001evVjLq"));
         }

         System.arraycopy(this.spr_u2026_, 0, abyte, i, this.spr_u00AC_);
         if (!this.spr_u2046_) {
            spr_u2154__uFE3C_/* $VF was: spr⅔︼ */(this.spr_u2026_, this.spr_u00AC_);
            spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2018_, this.spr_u2026_);
         }
      }

      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2018_, this.spr_uFE3C_);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2018_, this.spr_u203C_);
      this.spr_uFEFF__u2014_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2018_, this.spr_u2031_);
      byte[] abyte5 = new byte[this.spr_u2122_];
      boolean flag2 = true;
      this.spr_u203B_ = abyte5;
      System.arraycopy(this.spr_u2018_, 0, this.spr_u203B_, 0, this.spr_u2122_);
      int j = this.spr_u00AC_;
      sprkuk sprkuk;
      if (this.spr_u2046_) {
         if (abyte.length < i + j + this.spr_u2122_) {
            throw new sprwjl(sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("~:E?D;\u0011-D)W*CoE ^oB'^=E"));
         }

         sprkuk = this;
         System.arraycopy(this.spr_u203B_, 0, abyte, i + j, this.spr_u2122_);
         j += this.spr_u2122_;
      } else {
         if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u203B_, abyte1)) {
            throw new sprull(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("h_f\u001efV`]n\u001elP%qF|%XdWi[a"));
         }

         sprkuk = this;
      }

      sprkuk.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(false);
      return j;
   }

   public static void spr_u2154__uFE3C_/* $VF was: spr⅔︼ */(byte[] abyte, int i) {
      abyte[i] = -128;

      while (++i < 16) {
         abyte[i] = 0;
      }
   }

   public void spr_u2515__uFE3C_/* $VF was: spr┕︼ */(byte[] abyte) {
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2019_, abyte);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u00A9_, this.spr_u2019_);
      this.spr_uFEFF__u2014_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00A9_, 0, this.spr_u00A9_, 0);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u2031_, this.spr_u00A9_);
   }

      public sprkuk(com.spire.presentation.packages.sprmr arg0, com.spire.presentation.packages.sprmr arg1) {
      super();
      this.spr_u2013_ = null;
      byte[] recoveredValue0 = new byte[24];
      this.spr_u2022_ = recoveredValue0;
      byte[] recoveredValue1 = new byte[16];
      this.spr_u2021_ = recoveredValue1;
      byte[] recoveredValue2 = new byte[16];
      this.spr_uFE3C_ = recoveredValue2;
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtq.spr_u2156__u201C_((java.lang.String)(("\u0016'P<Y\fX?Y*Ch\u0011,P!_ EoS*\u0011!D#]"))))));
         throw recoveredValue6;
      }
      int recoveredValue7 = ((com.spire.presentation.packages.sprmr)(arg0)).spr_u257C_();
      if (!(recoveredValue7 == 16)) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruip.spr_u2156__u201C_((java.lang.String)(("\"VdMm}lNm[w\u0019%SpMq\u001em_s[%_%\\iQfU%MlD`\u001ejX%\u000f3"))))));
         throw recoveredValue11;
      }
      if (!(arg1 != null)) {
         java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtq.spr_u2156__u201C_((java.lang.String)(("\u0016\"P&_\fX?Y*Ch\u0011,P!_ EoS*\u0011!D#]"))))));
         throw recoveredValue15;
      }
      int recoveredValue16 = ((com.spire.presentation.packages.sprmr)(arg1)).spr_u257C_();
      if (!(recoveredValue16 == 16)) {
         java.lang.IllegalArgumentException recoveredValue20 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruip.spr_u2156__u201C_((java.lang.String)(("\"SdWk}lNm[w\u0019%SpMq\u001em_s[%_%\\iQfU%MlD`\u001ejX%\u000f3"))))));
         throw recoveredValue20;
      }
      java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprmr)(arg0)).spr_u2589_();
      java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprmr)(arg1)).spr_u2589_();
      boolean recoveredValue23 = ((java.lang.String)(recoveredValue21)).equals((java.lang.Object)(recoveredValue22));
      if (!((recoveredValue23 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdtq.spr_u2156__u201C_((java.lang.String)(("hY.B'r&A'T=\u0016oP!Uo\u0016\"P&_\fX?Y*Ch\u0011\"D<EoS*\u0011;Y*\u0011<P\"ToP#V C&E'\\"))))));
         throw recoveredValue27;
      }
      this.spr_uFEFF__u2014_ = arg0;
      this.spr_u00AE_ = arg1;
      return;
   }


   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u00AE_;
   }

   public void spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(boolean i) {
      this.spr_uFEFF__u2014_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u00AE_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u00A9_);
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2026_);
      this.spr_u2023_ = 0;
      this.spr_u00AC_ = 0;
      this.spr_u00B6_ = 0L;
      this.spr_uFE3B_ = 0L;
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2019_);
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2031_);
      System.arraycopy(this.spr_u2021_, 0, this.spr_uFE3C_, 0, 16);
      this.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2018_);
      if (i) {
         this.spr_u203B_ = null;
      }

      if (this.spr_u201D_ != null) {
         this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u201D_, 0, this.spr_u201D_.length);
      }
   }

   public void spr_u2579__uFE3C_/* $VF was: spr╹︼ */(byte[] abyte) {
      if (abyte != null) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte, (byte)0);
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = i + this.spr_u00AC_;
      if (!this.spr_u2046_) {
         if (j < this.spr_u2122_) {
            return 0;
         }

         j -= this.spr_u2122_;
      }

      return j - j % 16;
   }

   public static int spr_u25A8__uFE3C_/* $VF was: spr▨︼ */(long i) {
      return sprtwe.spr_u2121__u222C_/* $VF was: spr℡∬ */(i);
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = ++k) {
         this.spr_u00A9_[this.spr_u2023_] = abyte[i + k];
         if (++this.spr_u2023_ == this.spr_u00A9_.length) {
            this.spr_u2556__uFE3C_/* $VF was: spr╖︼ */();
         }
      }
   }

   public static byte[] spr_u2543__uFE3C_/* $VF was: spr╃︼ */(byte[] abyte) {
      byte[] abyte2 = new byte[16];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int i = spr_u25A4__uFE3B_/* $VF was: spr▤︻ */(abyte, abyte1);
      abyte1[15] = (byte)(abyte1[15] ^ 135 >>> (1 - i << 3));
      return abyte1;
   }

   public static void spr_u25D1__u2046_/* $VF was: spr◑⁆ */(byte[] abyte, byte[] abyte1) {
      int i;
      for (int j = i = 15; j >= 0; j = i) {
         int k = i;
         byte b0 = (byte)(abyte[i] ^ abyte1[i]);
         i--;
         abyte[k] = b0;
      }
   }
}
