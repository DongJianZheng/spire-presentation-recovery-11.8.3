package com.spire.presentation.packages;


import com.spire.presentation.packages.sprael;
import com.spire.presentation.packages.sprawba;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprcal;
import com.spire.presentation.packages.sprgqk;
import com.spire.presentation.packages.spriw;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqcs;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprull;
public class sprdrk {
   private final short spr_u2020_;
   private long spr_u2026_ = 0L;
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private spriw spr_u2031_;

   public byte[] spr_u2520__u2447_/* $VF was: spr┠⑇ */(byte[] abyte, byte[] abyte1) throws sprull {
      switch (this.spr_u2020_) {
         case -1:
         case 0:
         default:
            throw new IllegalStateException(
               sprawba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "$\t\u0011\u001e\u0013\u0005A\u001e\u000f\u001d\u0018Q\f\u001e\u0005\u0014MQ\u0002\u0010\u000f\u001f\u000e\u0005A\u0013\u0004Q\u0014\u0002\u0004\u0015A\u0005\u000eQ\u0012\u0014\u0000\u001dN\u001e\u0011\u0014\u000f"
               )
            );
         case 1:
         case 2:
         case 3:
            sprkpk sprkpk = new sprkpk(new sprtpk(this.spr_u203C_), this.spr_u2242__u2447_/* $VF was: spr≂⑇ */());
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprkpk);
            this.spr_u2031_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, 0, abyte.length);
            byte[] abyte3 = new byte[this.spr_u2031_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(abyte1.length)];
            boolean flag = true;
            byte[] abyte2 = abyte3;
            int i = this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, abyte1.length, abyte2, 0);
            i += this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte2, i);
            this.spr_u2026_++;
            return abyte2;
      }
   }

   public sprdrk(short i, byte[] abyte, byte[] abyte1) {
      this.spr_u203C_ = abyte;
      this.spr_u201D_ = abyte1;
      this.spr_u2020_ = (short)i;
      this.spr_u2026_ = 0L;
      switch (i) {
         case -1:
         case 0:
         default:
            return;
         case 1:
         case 2:

            this.spr_u2031_ = new sprgqk(new sprael());
            return;
         case 3:
            this.spr_u2031_ = new sprcal();
      }
   }

   public byte[] spr_u2030__u2447_/* $VF was: spr‰⑇ */(byte[] abyte, byte[] abyte1) throws sprull {
      switch (this.spr_u2020_) {
         case -1:
         case 0:
         default:
            throw new IllegalStateException(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("o3Z$X?\n$D'SkG$N.\u0006kI*D%E?\n)Ok_8O/\n?EkY.K'\u0005$Z.D"));
         case 1:
         case 2:
         case 3:
            sprkpk sprkpk = new sprkpk(new sprtpk(this.spr_u203C_), this.spr_u2242__u2447_/* $VF was: spr≂⑇ */());
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk);
            this.spr_u2031_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, 0, abyte.length);
            byte[] abyte3 = new byte[this.spr_u2031_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(abyte1.length)];
            boolean flag = true;
            byte[] abyte2 = abyte3;
            int i = this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, abyte1.length, abyte2, 0);
            this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte2, i);
            this.spr_u2026_++;
            return abyte2;
      }
   }

   private /* synthetic */ byte[] spr_u2242__u2447_() {
        int n;
        sprdrk sprdrk2 = this;
        byte[] byArray = sprpxe.spr_u201C__u2021_((long)sprdrk2.spr_u2026_);
        int n2 = sprdrk2.spr_u201D_.length;
        byte[] byArray2 = sproze.spr_u2592__u201D_((byte[])this.spr_u201D_);
        int n3 = n = 0;
        while (n3 < 8) {
            int n4 = n2 - 8 + n;
            byte by = (byte)(byArray2[n4] ^ byArray[n]);
            byArray2[n4] = by;
            n3 = ++n;
        }
        return byArray2;
    }
}
