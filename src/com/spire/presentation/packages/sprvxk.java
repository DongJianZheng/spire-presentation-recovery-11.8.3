package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprezk;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprfr;
import com.spire.presentation.packages.sprgyk;
import com.spire.presentation.packages.spriw;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprlqk;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprrmo;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtqk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprvuk;
import com.spire.presentation.packages.sprvwk;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprwxo;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import java.io.ByteArrayOutputStream;

public class sprvxk implements spriw {
   private boolean spr_u203B_;
   public final int spr_u00A7_ = 16;
   private byte[] spr_u2046_;
   private String spr_u2122_;
   private byte[] spr_u2021_;
   private byte[] spr_u2022_;
   private boolean spr_u00AE_;
   private int spr_u00A9_;
   public final int spr_u2019_;
   private byte[] spr_u00B6_;
   private sprfr spr_u201C_;
   private int spr_u2018_;
   public final int spr_u2020_ = 16;
   private ByteArrayOutputStream spr_u2026_;
   private final ByteArrayOutputStream spr_u203C_;
   private byte[] spr_u201D_;
   private final ByteArrayOutputStream spr_u2031_;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvxk(sprtqk sprtqk) {
      this.spr_u2019_ = 40;
      this.spr_u2026_ = new ByteArrayOutputStream();
      this.spr_u2031_ = new ByteArrayOutputStream();
      this.spr_u203C_ = new ByteArrayOutputStream();
      switch (sprlqk.spr_u2031_[sprtqk.ordinal()]) {
         case 1:

            this.spr_u201C_ = new sprezk(this);
            this.spr_u2122_ = "ISAP-A-128A AEAD";
            return;
         case 2:
            this.spr_u201C_ = new sprgyk(this);
            this.spr_u2122_ = "ISAP-K-128A AEAD";
            return;
         case 3:
            this.spr_u201C_ = new sprvuk(this);
            this.spr_u2122_ = "ISAP-A-128 AEAD";
            return;
         case 4:
            this.spr_u201C_ = new sprvwk(this);
            this.spr_u2122_ = "ISAP-K-128 AEAD";
      }
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u00A9_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (!this.spr_u00AE_) {
         throw new IllegalArgumentException(
            sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7b\u001ccYd\u0018k\u0015'\u0010i\u0010sYa\fi\u001as\u0010h\u0017'\u001bb\u001fh\u000bbYb\u0017d\u000b~\ts\u0010h\u0017(\u001db\u001au\u0000w\rn\u0016i"
            )
         );
      }

      this.spr_u2026_.reset();
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.reset();
      this.spr_u203C_.reset();
   }

   public int spr_u25A0__u2449_/* $VF was: spr■⑉ */() {
      return 16;
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      if (i + j > abyte.length) {
         throw new sprddl(
            new StringBuilder()
               .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("c+z0~eh0l#o7*1e**6b*x1"))
               .append(this.spr_u203B_ ? sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ci\u001au\u0000w\rn\u0016i") : sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("n i7s5~,e+"))
               .toString()
         );
      }

      this.spr_u2026_.write(abyte, i, j);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      if (!this.spr_u00AE_) {
         throw new IllegalArgumentException(
            sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7b\u001ccYd\u0018k\u0015'\u0010i\u0010sYa\fi\u001as\u0010h\u0017'\u001bb\u001fh\u000bbYb\u0017d\u000b~\ts\u0010h\u0017(\u001db\u001au\u0000w\rn\u0016i"
            )
         );
      }

      if (this.spr_u203B_) {
         byte[] abyte1;
         int l = (abyte1 = this.spr_u2031_.toByteArray()).length;
         if (i + l + 16 > abyte.length) {
            throw new sprwjl(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e0~5\u007f1*'\u007f#l xec6*1e**6b*x1"));
         }

         this.spr_u201C_.spr_u2031__u00AC_/* $VF was: spr‱¬ */(abyte1, 0, l, abyte, i, abyte.length);
         this.spr_u203C_.write(abyte, i, l);
         i += l;
         this.spr_u2021_ = this.spr_u2026_.toByteArray();
         this.spr_u201D_ = this.spr_u203C_.toByteArray();
         byte[] abyte2 = new byte[16];
         boolean flag = true;
         this.spr_u2046_ = abyte2;
         this.spr_u201C_.spr_u2557__u2013_/* $VF was: spr╗– */(this.spr_u2021_, this.spr_u2021_.length, this.spr_u201D_, this.spr_u201D_.length, this.spr_u2046_, 0);
         l += 16;
         System.arraycopy(this.spr_u2046_, 0, abyte, i, 16);
         return l;
      } else {
         this.spr_u2021_ = this.spr_u2026_.toByteArray();
         this.spr_u201D_ = this.spr_u2031_.toByteArray();
         byte[] abyte3 = new byte[16];
         boolean flag1 = true;
         this.spr_u2046_ = abyte3;
         int j;
         if ((j = this.spr_u201D_.length - this.spr_u2046_.length) + i > abyte.length) {
            throw new sprwjl(sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016r\rw\fsYe\fa\u001fb\u000b'\u0010tYs\u0016hYt\u0011h\u000bs"));
         }

         this.spr_u201C_.spr_u2557__u2013_/* $VF was: spr╗– */(this.spr_u2021_, this.spr_u2021_.length, this.spr_u201D_, j, this.spr_u2046_, 0);
         int i1 = 0;
         this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();

         for (int k = 0; i1 < 16; i1 = ++k) {
            if (this.spr_u2046_[k] != this.spr_u201D_[j + k]) {
               throw new IllegalArgumentException(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("G$ien*o6*+e1*(k1i-"));
            }
         }

         this.spr_u201C_.spr_u2031__u00AC_/* $VF was: spr‱¬ */(this.spr_u201D_, 0, j, abyte, i, abyte.length);
         return j;
      }
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + 16;
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2046_;
   }

   public int spr_u3180__u2449_/* $VF was: sprㆀ⑉ */() {
      return 16;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2122_;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u203B_ = (boolean)i;
      if (!(sprbj instanceof sprkpk)) {
         throw new IllegalArgumentException(
            sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("0T8WYF<F='\u0010i\u0010sYw\u0018u\u0018j\u001cs\u001cu\n'\u0014r\nsYn\u0017d\u0015r\u001dbYf\u0017'0Q")
         );
      }

      sprkpk sprkpk;
      byte[] abyte;
      if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()) == null || abyte.length != 16) {
         throw new IllegalArgumentException(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fY\u0004ZeK\u0000K\u0001*7o4\u007f,x yeo=k&~)se;w*'s1o6**leC\u0013"));
      }

      if (!(sprkpk.spr_u25D1_/* $VF was: spr◑ */() instanceof sprtpk)) {
         throw new IllegalArgumentException(
            sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("0T8WYF<F='\u0010i\u0010sYw\u0018u\u0018j\u001cs\u001cu\n'\u0014r\nsYn\u0017d\u0015r\u001dbYfYl\u001c~")
         );
      }

      byte[] abyte1;
      if ((abyte1 = ((sprtpk)sprkpk.spr_u25D1_/* $VF was: spr◑ */()).spr_u2447_/* $VF was: spr⑇ */()).length != 16) {
         throw new IllegalArgumentException(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fY\u0004ZeK\u0000K\u0001*.o<*(\u007f6~eh *t8}*'c1yef*d\""));
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 128, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
      byte[] abyte2 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u00B6_ = abyte2;
      abyte2 = new byte[abyte1.length];
      flag = true;
      this.spr_u2022_ = abyte2;
      System.arraycopy(abyte, 0, this.spr_u00B6_, 0, abyte.length);
      System.arraycopy(abyte1, 0, this.spr_u2022_, 0, abyte1.length);
      this.spr_u201C_.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u00AE_ = true;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = (byte)i;
      return this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, 1, abyte, j);
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u2026_.write(i);
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return i;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (!this.spr_u00AE_) {
         throw new IllegalArgumentException(
            sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7b\u001ccYd\u0018k\u0015'\u0010i\u0010sYa\fi\u001as\u0010h\u0017'\u001bb\u001fh\u000bbYb\u0017d\u000b~\ts\u0010h\u0017(\u001db\u001au\u0000w\rn\u0016i"
            )
         );
      }

      if (i + j > abyte.length) {
         throw new sprddl(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("c+z0~eh0l#o7*1e**6b*x1"));
      }

      this.spr_u2031_.write(abyte, i, j);
      if (this.spr_u203B_ && this.spr_u2031_.size() >= this.spr_u00A9_) {
         j = this.spr_u2031_.size() / this.spr_u00A9_ * this.spr_u00A9_;
         if (k + j > abyte1.length) {
            throw new sprwjl(sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016r\rw\fsYe\fa\u001fb\u000b'\u0010tYs\u0016hYt\u0011h\u000bs"));
         }

         byte[] abyte2 = this.spr_u2031_.toByteArray();
         this.spr_u201C_.spr_u2031__u00AC_/* $VF was: spr‱¬ */(abyte2, 0, j, abyte1, k, abyte1.length);
         this.spr_u203C_.write(abyte1, k, j);
         this.spr_u2031_.reset();
         this.spr_u2031_.write(abyte2, j, abyte2.length - j);
         return j;
      } else {
         return 0;
      }
   }

   public static int spr_u254B__u2449_(sprvxk arg0) {
      return arg0.spr_u00A9_;
   }

   public static byte[] spr_u258C__u2449_(sprvxk arg0) {
      return arg0.spr_u00B6_;
   }

   public static byte[] spr_u2440__u2449_(sprvxk arg0) {
      return arg0.spr_u2022_;
   }

   public static /* synthetic */ int spr_u252F__u2449_(sprvxk arg0, int arg1) {
        arg0.spr_u2018_ = arg1;
        return arg0.spr_u2018_;
    }

   public static /* synthetic */ int spr_u25A2__u2449_(sprvxk arg0) {
        return arg0.spr_u2018_;
    }

   public static /* synthetic */ int spr_u2247__u2449_(sprvxk arg0, int arg1) {
        arg0.spr_u00A9_ = arg1;
        return arg0.spr_u00A9_;
    }
}
