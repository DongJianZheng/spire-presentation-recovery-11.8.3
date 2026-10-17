package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprtxe implements sprri {
   private List<List<byte[]>> spr_u2031_;

   @Override
   public sprqgf[] spr_u251A__uFEFF__u2014_/* $VF was: spr┚﻿— */(sprjj sprjj, sprqgf sprqgf, int i) {
      ArrayList arraylist = new ArrayList();
      byte[] abyte = sprohf.spr_u2247__u222D_/* $VF was: spr≇∭ */(sprjj, sprqgf);
      arraylist.add(sprqgf);
      int j = 0;

      for (int k = j; k < this.spr_u2031_.size() - 1; k = j) {
         if (i != this.spr_u2031_.get(j).size() - 1) {
            k = i;
         } else {
            sprtxe sprtxe = this;

            while (true) {
               List list = sprtxe.spr_u2031_.get(j + 1);
               if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, (byte[])list.get(list.size() - 1))) {
                  k = i;
                  break;
               }

               j++;
               i = this.spr_u2031_.get(j).size() - 1;
               sprtxe = this;
            }
         }

         byte[] abyte1;
         ArrayList arraylist1;
         if ((k & 1) == 0) {
            abyte1 = this.spr_u2031_.get(j).get(i + 1);
            arraylist1 = arraylist;
         } else {
            abyte1 = this.spr_u2031_.get(j).get(i - 1);
            arraylist1 = arraylist;
         }

         arraylist1.add(new sprqgf(abyte1));
         abyte = sprohf.spr_u252E__u222C_/* $VF was: spr┮∬ */(sprjj, abyte, abyte1);
         j++;
         i /= 2;
      }

      sprqgf[] asprqgf = new sprqgf[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprqgf[])arraylist.toArray(asprqgf);
   }

   @Override
   public byte[] spr_u00AE__uFEFF__u2014_/* $VF was: spr®﻿— */(sprjj sprjj, sprqgf[] asprqgf) {
      sprlhf sprlhf = new sprlhf();

      int i;
      for (int j = i = 0; j < asprqgf.length; j = i) {
         byte[] abyte = sprohf.spr_u2247__u222D_/* $VF was: spr≇∭ */(sprjj, asprqgf[i]);
         i++;
         sprlhf.spr_uFEFF__u2014__u222D_/* $VF was: spr﻿—∭ */(abyte);
      }

      List list = sprlhf.spr_u2031__u222D_/* $VF was: spr‱∭ */();
      this.spr_u2031_ = new ArrayList<>();
      this.spr_u2031_.add(list);
      if (list.size() > 1) {
         do {
            ArrayList arraylist = new ArrayList(list.size() / 2 + 1);

            byte b0;
            for (byte b1 = b0 = 0; b1 <= list.size() - 2; b1 = b0) {
               byte[] abyte1 = (byte[])list.get(b0);
               byte[] abyte2 = (byte[])list.get(b0 + 1);
               b0 += 2;
               arraylist.add(sprohf.spr_u252E__u222C_/* $VF was: spr┮∬ */(sprjj, abyte1, abyte2));
            }

            if (list.size() % 2 == 1) {
               arraylist.add(list.get(list.size() - 1));
            }

            this.spr_u2031_.add(arraylist);
            list = arraylist;
         } while (list.size() > 1);
      }

      return (byte[])list.get(0);
   }

   @Override
   public byte[] spr_u258B__uFEFF__u2014_/* $VF was: spr▋﻿— */(sprjj sprjj, sprqgf[] asprqgf) {
      byte[] abyte = sprohf.spr_u2247__u222D_/* $VF was: spr≇∭ */(sprjj, asprqgf[0]);

      int i;
      for (int j = i = 1; j < asprqgf.length; j = i) {
         sprqgf sprqgf = asprqgf[i];
         i++;
         abyte = sprohf.spr_u252E__u222C_/* $VF was: spr┮∬ */(sprjj, abyte, sprohf.spr_u2247__u222D_/* $VF was: spr≇∭ */(sprjj, sprqgf));
      }

      return abyte;
   }
}
