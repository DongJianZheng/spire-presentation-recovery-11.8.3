package com.spire.presentation.packages;


import com.spire.presentation.packages.sprad;
import com.spire.presentation.packages.sprjgz;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprjrf;
import com.spire.presentation.packages.sprko;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprxmd;
import com.spire.presentation.packages.sprzra;
import java.security.SecureRandom;

public class sprqhd implements sprad {
   private final sprlc spr_u203C_;
   private final int spr_u201D_;
   private final SecureRandom spr_u2031_;

   @Override
   public sprxmd spr_u257B_/* $VF was: spr╻ */(byte[] abyte) {
      if (abyte.length > this.spr_u201D_ / 2) {
         throw new sprjkd(
            sprjgz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001e\u0001 \u00172\u00036D'\u000bs\u00066D0\u000b>\t:\u0010'\u00017D'\u000bs\u0010<\u000bs\b2\u00164\u0001s\u0002<\u0016s\u0000:\u00036\u0017'J"
            )
         );
      }

      byte[] abyte2 = new byte[this.spr_u201D_ - abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.nextBytes(abyte1);
      return new sprxmd(abyte1, this.spr_u246B__u06E9_/* $VF was: spr⑫۩ */(abyte1, abyte));
   }

   public sprqhd(sprko sprko, SecureRandom securerandom) {
      this.spr_u203C_ = sprko;
      this.spr_u201D_ = sprko.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
      this.spr_u2031_ = securerandom;
   }

   @Override
   public boolean spr_u2511__uFEFF__u2014_/* $VF was: spr┑﻿— */(sprxmd sprxmd, byte[] abyte) {
      if (abyte.length + sprxmd.spr_u2519__u2013_/* $VF was: spr┙– */().length != this.spr_u201D_) {
         throw new sprjkd(
            sprjrf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "X\u0013f\u0005t\u0011pVt\u0018qVb\u001fa\u0018p\u0005fVf\u0013v\u0004p\u00025\u001ap\u0018r\u0002}\u00055\u0012zV{\u0019aVx\u0017a\u0015}X"
            )
         );
      }

      byte[] abyte1 = this.spr_u246B__u06E9_/* $VF was: spr⑫۩ */(sprxmd.spr_u2519__u2013_/* $VF was: spr┙– */(), abyte);
      return sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(sprxmd.spr_u2440__u21A0_/* $VF was: spr⑀↠ */(), abyte1);
   }

   private /* synthetic */ byte[] spr_u246B__u06E9_(byte[] arg0, byte[] arg1) {
        sprqhd sprqhd2 = this;
        byte[] byArray = new byte[sprqhd2.spr_u203C_.spr_u2522__uFEFF__u2014_()];
        sprqhd2.spr_u203C_.spr_u2449_(arg0, 0, arg0.length);
        this.spr_u203C_.spr_u2449_(arg1, 0, arg1.length);
        this.spr_u203C_.spr_u244A_((byte)(arg1.length >>> 8));
        this.spr_u203C_.spr_u244A_((byte)arg1.length);
        this.spr_u203C_.spr_u257E_(byArray, 0);
        return byArray;
    }
}
