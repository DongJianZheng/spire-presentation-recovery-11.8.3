package com.spire.presentation.packages;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public final class sprdxp implements spreba {
   @Override
   public sprwda spr_u2444__u00AE_/* $VF was: spr⑄® */(File file1) throws FileNotFoundException {
      try {
         return sprvwp.spr_u2444__u00AE_/* $VF was: spr⑄® */(file1);
      } catch (FileNotFoundException filenotfoundexception) {
         file1.getParentFile().mkdirs();
         return sprvwp.spr_u2444__u00AE_/* $VF was: spr⑄® */(file1);
      }
   }

   @Override
   public void spr_u2594__u00A9_/* $VF was: spr▔© */(File file1, File file2) throws IOException {
      this.spr_u2018__u00AE_/* $VF was: spr‘® */(file2);
      if (!file1.renameTo(file2)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014T\u001bY\u0017QRA\u001d\u0015\u0000P\u001cT\u001fPR"))
               .append(file1)
               .append(sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0006\u0014R"))
               .append(file2)
               .toString()
         );
      }
   }

   @Override
   public long spr_u322C__u20DD__u00A9_/* $VF was: spr㈬⃝© */(File file1) {
      return file1.length();
   }

   @Override
   public void spr_u250E__u00AE_/* $VF was: spr┎® */(File file1) throws IOException {
      File[] afile;
      if ((afile = file1.listFiles()) == null) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u001dARTRG\u0017T\u0016T\u0010Y\u0017\u0015\u0016\\\u0000P\u0011A\u001dG\u000b\u000fR"))
               .append(file1)
               .toString()
         );
      }

      File[] afile1 = afile;
      int i = afile.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         File file2;
         if ((file2 = afile1[j]).isDirectory()) {
            this.spr_u250E__u00AE_/* $VF was: spr┎® */(file2);
         }

         if (!file2.delete()) {
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u001a\u001b\u0017\u0017\u001fR\u000f\u001d[\u0016\u001e\u001e\u001e\u0006\u001eR"))
                  .append(file2)
                  .toString()
            );
         }
      }
   }

   @Override
   public sprwda spr_u215C__u00A9_/* $VF was: spr⅜© */(File file1) throws FileNotFoundException {
      try {
         return sprvwp.spr_u215C__u00A9_/* $VF was: spr⅜© */(file1);
      } catch (FileNotFoundException filenotfoundexception) {
         file1.getParentFile().mkdirs();
         return sprvwp.spr_u215C__u00A9_/* $VF was: spr⅜© */(file1);
      }
   }

   @Override
   public void spr_u2018__u00AE_/* $VF was: spr‘® */(File file1) throws IOException {
      if (!file1.delete() && file1.exists()) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014T\u001bY\u0017QRA\u001d\u0015\u0016P\u001eP\u0006PR"))
               .append(file1)
               .toString()
         );
      }
   }

   @Override
   public sprrca spr_u2586__u00AE_/* $VF was: spr▆® */(File file1) throws FileNotFoundException {
      return sprvwp.spr_u2586__u00AE_/* $VF was: spr▆® */(file1);
   }

   @Override
   public boolean spr_u253C__u00AE_/* $VF was: spr┼® */(File file1) throws IOException {
      return file1.exists();
   }
}
