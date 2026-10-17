package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhaj;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.sprpl;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprvmp;
import java.util.Hashtable;

public class sprfwk implements spraq {
   private static final byte spr_u00A9_ = 92;
   private int spr_u2019_;
   private byte[] spr_u00B6_;
   private static final byte spr_u201C_ = 54;
   private sprgf spr_u2018_;
   private sprhx spr_u2020_;
   private static Hashtable spr_u2026_ = new Hashtable();
   private int spr_u203C_;
   private sprhx spr_u201D_;
   private byte[] spr_u2031_;

   static {
      spr_u2026_.put(sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u0013\u0015\buhwm"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u2026_.put(sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("$5["), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(16));
      spr_u2026_.put(sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0002h"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2026_.put("MD5", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2026_.put(sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */(";894$5XCQ"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2026_.put("RIPEMD160", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2026_.put("SHA-1", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2026_.put("SHA-224", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2026_.put("SHA-256", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2026_.put("SHA-384", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u2026_.put("SHA-512", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u2026_.put(sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b/;#."), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2026_.put(sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0019\u0000\u0003\u0005\u0001\u0006\u001e\u0005"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2018_.spr_u2589_/* $VF was: spr▉ */()).append(sprhaj.spr_u2156__u201C_/* $VF was: spr⅖“ */("F9$0*")).toString();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2018_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprgf spr_u253E__uFE3B_/* $VF was: spr┾︻ */() {
      return this.spr_u2018_;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2018_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, this.spr_u203C_);
      sprfwk sprfwk;
      if (this.spr_u201D_ != null) {
         ((sprhx)this.spr_u2018_).spr_u224C__u00AC_/* $VF was: spr≌¬ */(this.spr_u201D_);
         sprfwk = this;
         this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, this.spr_u203C_, this.spr_u2018_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      } else {
         this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
         sprfwk = this;
      }

      int j = sprfwk.spr_u2018_.spr_u257E_/* $VF was: spr╾ */(abyte, i);

      int k;
      for (int l = k = this.spr_u203C_; l < this.spr_u2031_.length; l = k) {
         this.spr_u2031_[k++] = 0;
      }

      if (this.spr_u2020_ != null) {
         ((sprhx)this.spr_u2018_).spr_u224C__u00AC_/* $VF was: spr≌¬ */(this.spr_u2020_);
         return j;
      } else {
         this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, 0, this.spr_u00B6_.length);
         return j;
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2020_ != null) {
         ((sprhx)this.spr_u2018_).spr_u224C__u00AC_/* $VF was: spr≌¬ */(this.spr_u2020_);
      } else {
         this.spr_u2018_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, 0, this.spr_u00B6_.length);
      }
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u2018_.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte;
      int i;
      int l;
      if ((i = (abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */()).length) > this.spr_u203C_) {
         this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, i);
         this.spr_u2018_.spr_u257E_/* $VF was: spr╾ */(this.spr_u00B6_, 0);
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

      System.arraycopy(this.spr_u00B6_, 0, this.spr_u2031_, 0, this.spr_u203C_);
      spr_u244A__uFE3C_/* $VF was: spr⑊︼ */(this.spr_u00B6_, this.spr_u203C_, (byte)54);
      spr_u244A__uFE3C_/* $VF was: spr⑊︼ */(this.spr_u2031_, this.spr_u203C_, (byte)92);
      if (this.spr_u2018_ instanceof sprhx) {
         this.spr_u201D_ = ((sprhx)this.spr_u2018_).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
         ((sprgf)this.spr_u201D_).spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u203C_);
      }

      this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, 0, this.spr_u00B6_.length);
      if (this.spr_u2018_ instanceof sprhx) {
         this.spr_u2020_ = ((sprhx)this.spr_u2018_).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      }
   }

   

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2019_;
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


    private static  int spr_u25A8__u2447_(sprgf arg0) {
        if (arg0 instanceof sprpl) {
            return ((sprpl)arg0).spr_u258D__uFEFF__u2014_();
        }
        Integer n = (Integer)spr_u2026_.get(arg0.spr_u2589_());
        if (n == null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprvmp.spr_u2156__u201C_(")(7(312f8/;#/2|6=5/#8||")).append(arg0.spr_u2589_()).toString());
        }
        return n;
    }


   public sprfwk(com.spire.presentation.packages.sprgf arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprfwk.spr_u25A8__u2447_((com.spire.presentation.packages.sprgf)(arg0));
      this((com.spire.presentation.packages.sprgf)(arg0), (int)(recoveredValue0));
      return;
   }

   private sprfwk(com.spire.presentation.packages.sprgf arg0, int arg1) {
      super();
      this.spr_u2018_ = arg0;
      int recoveredValue0 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2522__uFEFF__u2014_();
      this.spr_u2019_ = recoveredValue0;
      this.spr_u203C_ = arg1;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfwk)(this)).spr_u203C_;
      byte[] recoveredValue2 = new byte[recoveredValue1];
      this.spr_u00B6_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprfwk)(this)).spr_u203C_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprfwk)(this)).spr_u2019_;
      int recoveredValue5 = (recoveredValue3 + recoveredValue4);
      byte[] recoveredValue6 = new byte[recoveredValue5];
      this.spr_u2031_ = recoveredValue6;
      return;
   }
}
