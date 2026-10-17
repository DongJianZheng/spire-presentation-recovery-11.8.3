package com.spire.presentation.packages;


import com.spire.presentation.packages.sprced;
import com.spire.presentation.packages.sprcye;
import com.spire.presentation.packages.sprel;
import com.spire.presentation.packages.sprib;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprund;
import com.spire.presentation.packages.sprupn;
public class spromd implements sprib {
   private byte[] spr_u2020_;
   private sprced spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      if (this.spr_u2031_ + j > 255 * this.spr_u201D_) {
         throw new sprjkd(
            sprupn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "a?m2\t\u0019H\r\t\u001bG\u0018PTK\u0011\t\u0001Z\u0011MTO\u001b[T\u001bA\u001cT\u0003Ta\u0015Z\u001ce\u0011GTK\r]\u0011ZTF\u0012\t\u001b\\\u0000Y\u0001]"
            )
         );
      }

      if (this.spr_u2031_ % this.spr_u201D_ == 0) {
         this.spr_u224B__uFE3C_/* $VF was: spr≋︼ */();
      }

      int k = j;
      int l = this.spr_u2031_ % this.spr_u201D_;
      int i1 = Math.min(this.spr_u201D_ - this.spr_u2031_ % this.spr_u201D_, k);
      System.arraycopy(this.spr_u203C_, l, abyte, i, i1);
      this.spr_u2031_ += i1;
      k -= i1;
      i += i1;

      for (int j1 = k; j1 > 0; j1 = k) {
         this.spr_u224B__uFE3C_/* $VF was: spr≋︼ */();
         i1 = Math.min(this.spr_u201D_, k);
         System.arraycopy(this.spr_u203C_, 0, abyte, i, i1);
         this.spr_u2031_ += i1;
         k -= i1;
         i += i1;
      }

      return j;
   }

   public spromd(sprlc sprlc) {
      this.spr_u2026_ = new sprced(sprlc);
      this.spr_u201D_ = sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      if (!(sprel instanceof sprund)) {
         throw new IllegalArgumentException(
            sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0014>\u00183|\u0005=\u0007=\u00189\u00019\u0007/U.\u0010-\u00005\u00079\u0011|\u00133\u0007|=\u00171\u001a7%\u00019\u0006\u001b\u00102\u0010.\u0014(\u001a."
            )
         );
      }

      sprund sprund;
      spromd spromd;
      if ((sprund = (sprund)sprel).spr_u2590__uFE3C_/* $VF was: spr▐︼ */()) {
         spromd = this;
         this.spr_u2026_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(sprund.spr_u250C__uFE3C_/* $VF was: spr┌︼ */()));
      } else {
         spromd = this;
         this.spr_u2026_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(this.spr_u2159__uFE3B_/* $VF was: spr⅙︻ */(sprund.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprund.spr_u250C__uFE3C_/* $VF was: spr┌︼ */()));
      }

      spromd.spr_u2020_ = sprund.spr_u2154__uFE3B_/* $VF was: spr⅔︻ */();
      this.spr_u2031_ = 0;
      byte[] abyte = new byte[this.spr_u201D_];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   public sprlc spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2026_.spr_u253E__uFE3B_/* $VF was: spr┾︻ */();
   }

   private /* synthetic */ void spr_u224B__uFE3C_() throws sprjkd {
        spromd spromd2 = this;
        int n = spromd2.spr_u2031_ / spromd2.spr_u201D_ + 1;
        if (n >= 256) {
            throw new sprjkd(sprupn.spr_u2156__u201C_((String)"a?m2\t\u0017H\u001aG\u001b]TN\u0011G\u0011[\u0015]\u0011\t\u0019F\u0006LT]\u001cH\u001a\tF\u001cA\t\u0016E\u001bJ\u001fZTF\u0012\t<H\u0007A8L\u001a\t\u0007@\u000eL"));
        }
        if (this.spr_u2031_ != 0) {
            spromd spromd3 = this;
            spromd3.spr_u2026_.spr_u2449_(spromd3.spr_u203C_, 0, this.spr_u201D_);
        }
        spromd spromd4 = this;
        spromd4.spr_u2026_.spr_u2449_(spromd4.spr_u2020_, 0, this.spr_u2020_.length);
        spromd spromd5 = this;
        spromd5.spr_u2026_.spr_u244A_((byte)n);
        spromd5.spr_u2026_.spr_u257E_(this.spr_u203C_, 0);
    }

   private com.spire.presentation.packages.sprnld spr_u2159__uFE3B_(byte[] arg0, byte[] arg1) {
      com.spire.presentation.packages.sprced recoveredValue0 = this.spr_u2026_;
      com.spire.presentation.packages.sprnld recoveredValue2 = new com.spire.presentation.packages.sprnld((byte[])(arg1));
      ((com.spire.presentation.packages.sprced)(recoveredValue0)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue2));
      if (arg0 != null) {
         com.spire.presentation.packages.sprced recoveredValue3 = this.spr_u2026_;
         com.spire.presentation.packages.sprnld recoveredValue5 = new com.spire.presentation.packages.sprnld((byte[])(arg0));
         ((com.spire.presentation.packages.sprced)(recoveredValue3)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue5));
         com.spire.presentation.packages.sprced recoveredValue6 = this.spr_u2026_;
         int recoveredValue7 = arg1.length;
         ((com.spire.presentation.packages.sprced)(recoveredValue6)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue7));
         int recoveredValue8 = this.spr_u201D_;
         byte[] recoveredValue9 = new byte[recoveredValue8];
         byte[] recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprced recoveredValue11 = this.spr_u2026_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprced)(recoveredValue11)).spr_u257E_((byte[])(recoveredValue10), (int)(0));
         com.spire.presentation.packages.sprnld recoveredValue14 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue10));
         return (com.spire.presentation.packages.sprnld)(recoveredValue14);
      } else {
         com.spire.presentation.packages.sprced recoveredValue15 = this.spr_u2026_;
         com.spire.presentation.packages.sprnld recoveredValue19 = new com.spire.presentation.packages.sprnld((byte[])((new byte[(this.spr_u201D_)])));
         ((com.spire.presentation.packages.sprced)(recoveredValue15)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue19));
         com.spire.presentation.packages.sprced recoveredValue20 = this.spr_u2026_;
         int recoveredValue21 = arg1.length;
         ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue21));
         int recoveredValue22 = this.spr_u201D_;
         byte[] recoveredValue23 = new byte[recoveredValue22];
         byte[] recoveredValue24 = recoveredValue23;
         com.spire.presentation.packages.sprced recoveredValue25 = this.spr_u2026_;
         int recoveredValue26 = ((com.spire.presentation.packages.sprced)(recoveredValue25)).spr_u257E_((byte[])(recoveredValue24), (int)(0));
         com.spire.presentation.packages.sprnld recoveredValue28 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue24));
         return (com.spire.presentation.packages.sprnld)(recoveredValue28);
      }
   }
}
