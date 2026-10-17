package com.spire.presentation.packages;


import com.spire.presentation.packages.sprasp;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhlaa;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpl;
import com.spire.presentation.packages.sprvo;
import com.spire.presentation.packages.sprzll;
import java.security.SecureRandom;

public class sprcml implements sprvo {
   private final sprgf spr_u203C_;
   private final int spr_u201D_;
   private final SecureRandom spr_u2031_;

   public sprcml(sprpl sprpl, SecureRandom securerandom) {
      this.spr_u203C_ = sprpl;
      this.spr_u201D_ = sprpl.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
      this.spr_u2031_ = securerandom;
   }

   @Override
   public sprzll spr_u257B_/* $VF was: spr╻ */(byte[] abyte) {
      if (abyte.length > this.spr_u201D_ / 2) {
         throw new sprddl(sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b#%57!3f\")v$3f5);+?2\"#2f\")v29)v*741#v 94v\"?!35\"h"));
      }

      byte[] abyte2 = new byte[this.spr_u201D_ - abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.nextBytes(abyte1);
      return new sprzll(abyte1, this.spr_u246B__u06E9_/* $VF was: spr⑫۩ */(abyte1, abyte));
   }

   @Override
   public boolean spr_u2580__u2013_/* $VF was: spr▀– */(sprzll sprzll, byte[] abyte) {
      if (abyte.length + sprzll.spr_u2519__u2013_/* $VF was: spr┙– */().length != this.spr_u201D_) {
         throw new sprddl(
            sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8\f\u0006\u001a\u0014\u000e\u0010I\u0014\u0007\u0011I\u0002\u0000\u0001\u0007\u0010\u001a\u0006I\u0006\f\u0016\u001b\u0010\u001dU\u0005\u0010\u0007\u0012\u001d\u001d\u001aU\r\u001aI\u001b\u0006\u0001I\u0018\b\u0001\n\u001dG"
            )
         );
      }

      byte[] abyte1 = this.spr_u246B__u06E9_/* $VF was: spr⑫۩ */(sprzll.spr_u2519__u2013_/* $VF was: spr┙– */(), abyte);
      return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(sprzll.spr_u2440__u21A0_/* $VF was: spr⑀↠ */(), abyte1);
   }

   private /* synthetic */ byte[] spr_u246B__u06E9_(byte[] arg0, byte[] arg1) {
        sprcml sprcml2 = this;
        byte[] byArray = new byte[sprcml2.spr_u203C_.spr_u2522__uFEFF__u2014_()];
        sprcml2.spr_u203C_.spr_u2449_(arg0, 0, arg0.length);
        this.spr_u203C_.spr_u2449_(arg1, 0, arg1.length);
        this.spr_u203C_.spr_u257E_(byArray, 0);
        return byArray;
    }
}
