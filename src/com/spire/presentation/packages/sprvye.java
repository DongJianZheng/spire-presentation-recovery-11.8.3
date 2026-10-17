package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import java.io.IOException;
import java.io.InputStream;

public class sprvye {
   public InputStream spr_u201D_;
   public sprjvm spr_u2031_;

   public sprvye(InputStream inputstream) throws sprlyl {
      this.spr_u201D_ = inputstream;

      try {
         sprqp sprqp;
         if ((sprqp = (sprqp)new sprden(inputstream).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) == null) {
            throw new sprlyl(DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u001eR\u0012\u001d\u001f\u0006\u0014\u001c\u0005R\u0017\u001d\u0004\u001c\u0015\\"));
         }

         this.spr_u2031_ = new sprjvm(sprqp);
      } catch (IOException ioexception) {
         throw new sprlyl(sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u001f\u0011(75$$=?:p&554=>3p7?:$1> ~"), ioexception);
      } catch (ClassCastException classcastexception) {
         throw new sprlyl(
            DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "$\u001c\u0014\n\u0001\u0017\u0012\u0006\u0014\u0016Q\u001d\u0013\u0018\u0014\u0011\u0005R\u0003\u0017\u0010\u0016\u0018\u001c\u0016R\u0012\u001d\u001f\u0006\u0014\u001c\u0005\\"
            ),
            classcastexception
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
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

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u201D_.close();
   }
}
