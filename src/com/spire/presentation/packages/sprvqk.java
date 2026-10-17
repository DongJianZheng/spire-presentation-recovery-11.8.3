package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.spreyc;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprkuh;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprvsz;
public class sprvqk extends sprkuh {
   private sprgf spr_u2031_;

   @Override
   public sprbj spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j) {
      i /= 8;
      j /= 8;
      if (i + j > this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("LKa\r{\nhOaO}K{O/K/NjXf\\jN/AjS/"))
               .append(i + j)
               .append(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001daDwXp\u001doRmZ-"))
               .toString()
         );
      }

      byte[] abyte = this.spr_u25CF__u2446_/* $VF was: spr●⑆ */();
      return new sprkpk(new sprtpk(abyte, 0, i), abyte, i, j);
   }

   @Override
   public sprbj spr_u2122__u2031_/* $VF was: spr™‱ */(int i) {
      if ((i = i / 8) > this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("LKa\r{\nhOaO}K{O/K/NjXf\\jN/AjS/"))
               .append(i)
               .append(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001daDwXp\u001doRmZ-"))
               .toString()
         );
      }

      byte[] abyte = this.spr_u25CF__u2446_/* $VF was: spr●⑆ */();
      return new sprtpk(abyte, 0, i);
   }

   public sprvqk(sprgf sprgf) {
      this.spr_u2031_ = sprgf;
   }

   @Override
   public sprbj spr_u257D__u2030_/* $VF was: spr╽‰ */(int i) {
      return this.spr_u2122__u2031_/* $VF was: spr™‱ */(i);
   }

   private byte[] spr_u25CF__u2446_() {
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.sprvqk)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprgf recoveredValue4 = ((com.spire.presentation.packages.sprvqk)(this)).spr_u2031_;
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprkuh)(this)).spr_u201D_;
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprkuh)(this)).spr_u201D_;
      int recoveredValue7 = recoveredValue6.length;
      ((com.spire.presentation.packages.sprgf)(recoveredValue4)).spr_u2449_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue7));
      com.spire.presentation.packages.sprgf recoveredValue8 = ((com.spire.presentation.packages.sprvqk)(this)).spr_u2031_;
      byte[] recoveredValue9 = ((com.spire.presentation.packages.sprkuh)(this)).spr_u203C_;
      byte[] recoveredValue10 = ((com.spire.presentation.packages.sprkuh)(this)).spr_u203C_;
      int recoveredValue11 = recoveredValue10.length;
      ((com.spire.presentation.packages.sprgf)(recoveredValue8)).spr_u2449_((byte[])(recoveredValue9), (int)(0), (int)(recoveredValue11));
      com.spire.presentation.packages.sprgf recoveredValue12 = ((com.spire.presentation.packages.sprvqk)(this)).spr_u2031_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprgf)(recoveredValue12)).spr_u257E_((byte[])(recoveredValue3), (int)(0));
      int recoveredValue14 = 1;
      int recoveredValue15 = (int)(recoveredValue14);
      int recoveredValue16 = (int)(recoveredValue14);
      looprecoveredValue17: while (true) {
         int recoveredValue18 = ((com.spire.presentation.packages.sprkuh)(this)).spr_u2031_;
         if (recoveredValue16 >= recoveredValue18) {
            return (byte[])(recoveredValue3);
         } else {
            com.spire.presentation.packages.sprgf recoveredValue19 = ((com.spire.presentation.packages.sprvqk)(this)).spr_u2031_;
            int recoveredValue20 = recoveredValue3.length;
            ((com.spire.presentation.packages.sprgf)(recoveredValue19)).spr_u2449_((byte[])(recoveredValue3), (int)(0), (int)(recoveredValue20));
            com.spire.presentation.packages.sprgf recoveredValue21 = ((com.spire.presentation.packages.sprvqk)(this)).spr_u2031_;
            int recoveredValue22 = recoveredValue15 + (1);
            int recoveredValue23 = ((com.spire.presentation.packages.sprgf)(recoveredValue21)).spr_u257E_((byte[])(recoveredValue3), (int)(0));
            int recoveredValue24 = (int)(recoveredValue22);
            int recoveredValue25 = (int)(recoveredValue22);
            recoveredValue15 = recoveredValue24;
            recoveredValue16 = recoveredValue25;
            continue looprecoveredValue17;
         }
      }
   }
}
