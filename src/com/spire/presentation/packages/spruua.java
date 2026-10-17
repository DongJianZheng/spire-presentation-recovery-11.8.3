package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class spruua {
   public InputStream spr_u201D_;
   public sprgre spr_u2031_;

   public spruua(InputStream inputstream) throws sprlqd {
      this.spr_u201D_ = inputstream;

      try {
         sprkwe sprkwe = new sprkwe(inputstream);
         this.spr_u2031_ = new sprgre((sprao)sprkwe.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
      } catch (IOException ioexception) {
         throw new sprlqd(sprkro.spr_u2156__u201C_/* $VF was: spr⅖“ */("ile[CFPWILN\u0003RFAGIMG\u0003CLNWEMT\r"), ioexception);
      } catch (ClassCastException classcastexception) {
         throw new sprlqd(
            sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */("-c\u001du\bh\u001by\u001diXb\u001ag\u001dn\f-\nh\u0019i\u0011c\u001f-\u001bb\u0016y\u001dc\f#"),
            classcastexception
         );
      }
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u201D_.close();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int k1 = 2 << 3 ^ 3;
      int l1 = 4 << 4 ^ 2 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
