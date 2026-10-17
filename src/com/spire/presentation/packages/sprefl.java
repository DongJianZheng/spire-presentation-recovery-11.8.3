package com.spire.presentation.packages;


import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sproci;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpl;
import com.spire.presentation.packages.sprvo;
import com.spire.presentation.packages.sprzll;
import com.spire.presentation.SaveToImageOption;
import java.security.SecureRandom;

public class sprefl implements sprvo {
   private final sprgf spr_u203C_;
   private final SecureRandom spr_u201D_;
   private final int spr_u2031_;

   @Override
   public boolean spr_u2580__u2013_/* $VF was: spr▀– */(sprzll sprzll, byte[] abyte) {
      if (abyte.length + sprzll.spr_u2519__u2013_/* $VF was: spr┙– */().length != this.spr_u2031_) {
         throw new sprddl(
            sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "B\u0007|\u0011n\u0005jBn\fkBx\u000b{\fj\u0011|B|\u0007l\u0010j\u0016/\u000ej\fh\u0016g\u0011/\u0006`Ba\r{Bb\u0003{\u0001gL"
            )
         );
      }

      byte[] abyte1 = this.spr_u246B__u06E9_/* $VF was: spr⑫۩ */(sprzll.spr_u2519__u2013_/* $VF was: spr┙– */(), abyte);
      return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(sprzll.spr_u2440__u21A0_/* $VF was: spr⑀↠ */(), abyte1);
   }

   public sprefl(sprpl sprpl, SecureRandom securerandom) {
      this.spr_u203C_ = sprpl;
      this.spr_u2031_ = sprpl.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
      this.spr_u201D_ = securerandom;
   }

   @Override
   public sprzll spr_u257B_/* $VF was: spr╻ */(byte[] abyte) {
      if (abyte.length > this.spr_u2031_ / 2) {
         throw new sprddl(
            SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*l\u0014z\u0006n\u0002)\u0013fGk\u0002)\u0004f\nd\u000e}\u0013l\u0003)\u0013fG}\bfGe\u0006{\u0000lGo\b{Gm\u000en\u0002z\u0013'"
            )
         );
      }

      byte[] abyte2 = new byte[this.spr_u2031_ - abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201D_.nextBytes(abyte1);
      return new sprzll(abyte1, this.spr_u246B__u06E9_/* $VF was: spr⑫۩ */(abyte1, abyte));
   }

   private /* synthetic */ byte[] spr_u246B__u06E9_(byte[] arg0, byte[] arg1) {
        sprefl sprefl2 = this;
        byte[] byArray = new byte[sprefl2.spr_u203C_.spr_u2522__uFEFF__u2014_()];
        sprefl2.spr_u203C_.spr_u2449_(arg0, 0, arg0.length);
        this.spr_u203C_.spr_u2449_(arg1, 0, arg1.length);
        this.spr_u203C_.spr_u244A_((byte)(arg1.length >>> 8));
        this.spr_u203C_.spr_u244A_((byte)arg1.length);
        this.spr_u203C_.spr_u257E_(byArray, 0);
        return byArray;
    }
}
