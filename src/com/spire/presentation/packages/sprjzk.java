package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfwk;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhnn;
import com.spire.presentation.packages.sprivk;
import com.spire.presentation.packages.sprjs;
import com.spire.presentation.packages.sprkza;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprut;
public class sprjzk implements sprjs {
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private sprfwk spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u2579__u2447_/* $VF was: spr╹⑇ */(byte[] abyte, byte[] abyte1) {
      sprjzk sprjzk;
      if (abyte == null) {
         sprjzk = this;
         byte[] abyte4 = new byte[this.spr_u2020_];
         boolean flag1 = true;
         this.spr_u201D_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprtpk(abyte4));
      } else {
         sprjzk = this;
         this.spr_u201D_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprtpk(abyte));
      }

      sprjzk.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      byte[] abyte3 = new byte[this.spr_u2020_];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return abyte2;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (!(sprut instanceof sprivk)) {
         throw new IllegalArgumentException(
            sprkza.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0\u000e<\u0003X5\u00197\u0019(\u001d1\u001d7\u000be\n \t0\u00117\u001d!X#\u00177X\r\u0013!\u001e\u0007\u00011\u001d6? \u0016 \n$\f*\n"
            )
         );
      }

      sprivk sprivk;
      sprjzk sprjzk;
      if ((sprivk = (sprivk)sprut).spr_u2590__uFE3C_/* $VF was: spr▐︼ */()) {
         sprjzk = this;
         this.spr_u201D_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprtpk(sprivk.spr_u250C__uFE3C_/* $VF was: spr┌︼ */()));
      } else {
         sprjzk = this;
         this.spr_u201D_
            .spr_u2547__u2013_/* $VF was: spr╇– */(new sprtpk(this.spr_u2579__u2447_/* $VF was: spr╹⑇ */(sprivk.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprivk.spr_u250C__uFE3C_/* $VF was: spr┌︼ */())));
      }

      sprjzk.spr_u2026_ = sprivk.spr_u2154__uFE3B_/* $VF was: spr⅔︻ */();
      this.spr_u203C_ = 0;
      byte[] abyte = new byte[this.spr_u2020_];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u201D_.spr_u253E__uFE3B_/* $VF was: spr┾︻ */();
   }

   public sprjzk(sprgf sprgf) {
      this.spr_u201D_ = new sprfwk(sprgf);
      this.spr_u2020_ = sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (this.spr_u203C_ + j > 255 * this.spr_u2020_) {
         throw new sprddl(
            sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "T(X%<\u000e}\u001a<\fr\u000feC~\u0006<\u0016o\u0006xCz\fnC.V)C6CT\u0002o\u000bP\u0006rC~\u001ah\u0006oCs\u0005<\fi\u0017l\u0016h"
            )
         );
      }

      if (this.spr_u203C_ % this.spr_u2020_ == 0) {
         this.spr_u224B__uFE3C_/* $VF was: spr≋︼ */();
      }

      int k = j;
      int l = this.spr_u203C_ % this.spr_u2020_;
      int i1 = Math.min(this.spr_u2020_ - this.spr_u203C_ % this.spr_u2020_, k);
      System.arraycopy(this.spr_u2031_, l, abyte, i, i1);
      this.spr_u203C_ += i1;
      k -= i1;
      i += i1;

      for (int j1 = k; j1 > 0; j1 = k) {
         this.spr_u224B__uFE3C_/* $VF was: spr≋︼ */();
         i1 = Math.min(this.spr_u2020_, k);
         System.arraycopy(this.spr_u2031_, 0, abyte, i, i1);
         this.spr_u203C_ += i1;
         k -= i1;
         i += i1;
      }

      return j;
   }

   private /* synthetic */ void spr_u224B__uFE3C_() throws sprddl {
        sprjzk sprjzk2 = this;
        int n = sprjzk2.spr_u203C_ / sprjzk2.spr_u2020_ + 1;
        if (n >= 256) {
            throw new sprddl(sprkza.spr_u2156__u201C_((String)"0\u000e<\u0003X&\u0019+\u0016*\fe\u001f \u0016 \n$\f X(\u00177\u001de\f-\u0019+XwMpX'\u0014*\u001b.\u000be\u0017#X\r\u00196\u0010\t\u001d+X6\u0011?\u001d"));
        }
        if (this.spr_u203C_ != 0) {
            sprjzk sprjzk3 = this;
            sprjzk3.spr_u201D_.spr_u2449_(sprjzk3.spr_u2031_, 0, this.spr_u2020_);
        }
        sprjzk sprjzk4 = this;
        sprjzk4.spr_u201D_.spr_u2449_(sprjzk4.spr_u2026_, 0, this.spr_u2026_.length);
        sprjzk sprjzk5 = this;
        sprjzk5.spr_u201D_.spr_u244A_((byte)n);
        sprjzk5.spr_u201D_.spr_u257E_(this.spr_u2031_, 0);
    }
}
