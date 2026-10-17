package com.spire.presentation.packages;


import com.spire.presentation.packages.sprad;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprko;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprtaz;
import com.spire.presentation.packages.sprxmd;
import com.spire.presentation.packages.sprzeo;
import com.spire.presentation.packages.sprzra;
import java.security.SecureRandom;

public class sprfgd implements sprad {
   private final SecureRandom spr_u203C_;
   private final int spr_u201D_;
   private final sprlc spr_u2031_;

   @Override
   public boolean spr_u2511__uFEFF__u2014_/* $VF was: spr┑﻿— */(sprxmd sprxmd, byte[] abyte) {
      if (abyte.length + sprxmd.spr_u2519__u2013_/* $VF was: spr┙– */().length != this.spr_u201D_) {
         throw new sprjkd(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G_yIk]o\u001akTn\u001a}S~ToIy\u001ay_iHoN*VoTmNbI*^e\u001adU~\u001ag[~Yb\u0014"));
      }

      byte[] abyte1 = this.spr_u246B__u06E9_/* $VF was: spr⑫۩ */(sprxmd.spr_u2519__u2013_/* $VF was: spr┙– */(), abyte);
      return sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(sprxmd.spr_u2440__u21A0_/* $VF was: spr⑀↠ */(), abyte1);
   }

   public sprfgd(sprko sprko, SecureRandom securerandom) {
      this.spr_u2031_ = sprko;
      this.spr_u201D_ = sprko.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
      this.spr_u203C_ = securerandom;
   }

   @Override
   public sprxmd spr_u257B_/* $VF was: spr╻ */(byte[] abyte) {
      if (abyte.length > this.spr_u201D_ / 2) {
         throw new sprjkd(
            sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "E\u000f{\u0019i\rmJ|\u0005(\bmJk\u0005e\u0007a\u001e|\u000flJ|\u0005(\u001eg\u0005(\u0006i\u0018o\u000f(\fg\u0018(\u000ea\rm\u0019|D"
            )
         );
      }

      byte[] abyte2 = new byte[this.spr_u201D_ - abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u203C_.nextBytes(abyte1);
      return new sprxmd(abyte1, this.spr_u246B__u06E9_/* $VF was: spr⑫۩ */(abyte1, abyte));
   }

   private /* synthetic */ byte[] spr_u246B__u06E9_(byte[] arg0, byte[] arg1) {
        sprfgd sprfgd2 = this;
        byte[] byArray = new byte[sprfgd2.spr_u2031_.spr_u2522__uFEFF__u2014_()];
        sprfgd2.spr_u2031_.spr_u2449_(arg0, 0, arg0.length);
        this.spr_u2031_.spr_u2449_(arg1, 0, arg1.length);
        this.spr_u2031_.spr_u257E_(byArray, 0);
        return byArray;
    }
}
