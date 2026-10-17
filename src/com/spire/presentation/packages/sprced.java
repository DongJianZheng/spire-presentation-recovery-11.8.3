package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbyfa;
import com.spire.presentation.packages.sprgvda;
import com.spire.presentation.packages.spriwa;
import com.spire.presentation.packages.sprko;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprrj;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import java.util.Hashtable;

public class sprced implements spruc {
   private static Hashtable spr_u00A9_ = new Hashtable();
   private int spr_u2019_;
   private byte[] spr_u00B6_;
   private sprrj spr_u201C_;
   private static final byte spr_u2018_ = 54;
   private static final byte spr_u2020_ = 92;
   private sprrj spr_u2026_;
   private byte[] spr_u203C_;
   private sprlc spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2019_;
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte;
      int i;
      int l;
      if ((i = (abyte = ((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */()).length) > this.spr_u2031_) {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, i);
         this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(this.spr_u00B6_, 0);
         i = this.spr_u2019_;
         l = i;
      } else {
         System.arraycopy(abyte, 0, this.spr_u00B6_, 0, i);
         l = i;
      }

      int j = l;

      for (int k = j; k < this.spr_u00B6_.length; k = j) {
         this.spr_u00B6_[j++] = 0;
      }

      System.arraycopy(this.spr_u00B6_, 0, this.spr_u203C_, 0, this.spr_u2031_);
      spr_u244A__uFE3C_/* $VF was: spr⑊︼ */(this.spr_u00B6_, this.spr_u2031_, (byte)54);
      spr_u244A__uFE3C_/* $VF was: spr⑊︼ */(this.spr_u203C_, this.spr_u2031_, (byte)92);
      if (this.spr_u201D_ instanceof sprrj) {
         this.spr_u2026_ = ((sprrj)this.spr_u201D_).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
         ((sprlc)this.spr_u2026_).spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u2031_);
      }

      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, 0, this.spr_u00B6_.length);
      if (this.spr_u201D_ instanceof sprrj) {
         this.spr_u201C_ = ((sprrj)this.spr_u201D_).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(this.spr_u203C_, this.spr_u2031_);
      sprced sprced;
      if (this.spr_u2026_ != null) {
         ((sprrj)this.spr_u201D_).spr_u2579_/* $VF was: spr╹ */(this.spr_u2026_);
         sprced = this;
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, this.spr_u2031_, this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      } else {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
         sprced = this;
      }

      int j = sprced.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, i);

      int k;
      for (int l = k = this.spr_u2031_; l < this.spr_u203C_.length; l = k) {
         this.spr_u203C_[k++] = 0;
      }

      if (this.spr_u201C_ != null) {
         ((sprrj)this.spr_u201D_).spr_u2579_/* $VF was: spr╹ */(this.spr_u201C_);
         return j;
      } else {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, 0, this.spr_u00B6_.length);
         return j;
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   static {
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u001d\u001e\u0006~f|c"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u00A9_.put(sprgvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\"&"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(16));
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\tf"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u00A9_.put("MD5", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u00A9_.put(sprgvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("F/D#Y\"%T,"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u00A9_.put("RIPEMD160", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u00A9_.put("SHA-1", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u00A9_.put("SHA-224", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u00A9_.put("SHA-256", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u00A9_.put("SHA-384", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u00A9_.put("SHA-512", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006$5( "), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u00A9_.put(sprgvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u000e}\u0014x\u0016{\tx"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
   }

   

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0005\u001f\f\u0011")).toString();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprlc spr_u253E__uFE3B_/* $VF was: spr┾︻ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, 0, this.spr_u00B6_.length);
   }

   private static /* synthetic */ void spr_u244A__uFE3C_(byte[] arg0, int arg1, byte arg2) {
        int n;
        int n2 = n = 0;
        while (n2 < arg1) {
            int n3 = n++;
            arg0[n3] = (byte)(arg0[n3] ^ arg2);
            n2 = n;
        }
    }


    private static  int spr_u25A1__uFE3B_(sprlc arg0) {
        if (arg0 instanceof sprko) {
            return ((sprko)arg0).spr_u258D__uFEFF__u2014_();
        }
        Integer n = (Integer)spr_u00A9_.get(arg0.spr_u2589_());
        if (n == null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprgvda.spr_u2156__u201C_("a\b\u007f\b{\u0011zFp\u000fs\u0003g\u00124\u0016u\u0015g\u0003p\\4")).append(arg0.spr_u2589_()).toString());
        }
        return n;
    }


   public sprced(com.spire.presentation.packages.sprlc arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprced.spr_u25A1__uFE3B_((com.spire.presentation.packages.sprlc)(arg0));
      this((com.spire.presentation.packages.sprlc)(arg0), (int)(recoveredValue0));
      return;
   }

   private sprced(com.spire.presentation.packages.sprlc arg0, int arg1) {
      super();
      this.spr_u201D_ = arg0;
      int recoveredValue0 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2522__uFEFF__u2014_();
      this.spr_u2019_ = recoveredValue0;
      this.spr_u2031_ = arg1;
      int recoveredValue1 = ((com.spire.presentation.packages.sprced)(this)).spr_u2031_;
      byte[] recoveredValue2 = new byte[recoveredValue1];
      this.spr_u00B6_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprced)(this)).spr_u2031_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprced)(this)).spr_u2019_;
      int recoveredValue5 = (recoveredValue3 + recoveredValue4);
      byte[] recoveredValue6 = new byte[recoveredValue5];
      this.spr_u203C_ = recoveredValue6;
      return;
   }
}
