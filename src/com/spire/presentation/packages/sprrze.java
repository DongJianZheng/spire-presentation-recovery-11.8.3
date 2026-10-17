package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprrze {
   private final sprlj spr_u2031_;

   public sprycf spr_u250B__u222C_/* $VF was: spr┋∬ */(sprbff sprbff) throws sprahf, spruef {
      return new sprycf(new sproim(null, null, sprbff.spr_u2509__u201D_/* $VF was: spr┉” */()), this.spr_u2031_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3 << 1;
      int i2 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprrze(sprlj sprlj) {
      this.spr_u2031_ = sprlj;
   }

   public List<sprycf> spr_u251C__u222C_/* $VF was: spr├∬ */(List<sprbff> list) throws sprahf, spruef {
      ArrayList arraylist = new ArrayList(list.size());

      int i;
      for (int j = i = 0; j != list.size(); j = i) {
         sproim sproim = new sproim(null, null, ((sprbff)list.get(i)).spr_u2509__u201D_/* $VF was: spr┉” */());
         i++;
         arraylist.add(new sprycf(sproim, this.spr_u2031_));
      }

      return arraylist;
   }
}
