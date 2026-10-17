package com.spire.presentation.packages;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class sprwze extends sprodf {
   public sprwze(File file1) throws FileNotFoundException {
      super(spr_u00A7__u222C_/* $VF was: spr§∬ */(file1));
   }

   public List<sprwze> spr_u2503__u222D_/* $VF was: spr┃∭ */() {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.size(); j = ++i) {
         if (this.spr_u2031_.get(i) instanceof sprwze) {
            arraylist.add((sprwze)this.spr_u2031_.get(i));
         }
      }

      return arraylist;
   }

   public List<sprxdf> spr_u224B__u222C_/* $VF was: spr≋∬ */() {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.size(); j = ++i) {
         if (this.spr_u2031_.get(i) instanceof sprxdf) {
            arraylist.add((sprxdf)this.spr_u2031_.get(i));
         }
      }

      return arraylist;
   }

   private static java.util.List<com.spire.presentation.packages.spren> spr_u00A7__u222C_(java.io.File arg0) throws java.io.FileNotFoundException {
      boolean recoveredValue0 = ((java.io.File)(arg0)).isDirectory();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnica.spr_u2156__u201C_((java.lang.String)(("D\u0014N\u0018\u0002\u000fG\u001bG\u000fG\u0013A\u0018\u0002\u0019M\u0018Q]L\u0012V]P\u0018D\u0018P]V\u0012\u0002\u0019K\u000fG\u001eV\u0012P\u0004"))))));
         throw recoveredValue4;
      } else {
         java.io.File[] recoveredValue5 = ((java.io.File)(arg0)).listFiles();
         java.io.File[] recoveredValue6 = recoveredValue5;
         java.util.ArrayList recoveredValue9 = new java.util.ArrayList((int)((recoveredValue6.length)));
         java.util.ArrayList recoveredValue10 = recoveredValue9;
         int recoveredValue11 = 0;
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = (int)(0);
         looprecoveredValue14: while (true) {
            int recoveredValue15 = recoveredValue6.length;
            if (recoveredValue13 == recoveredValue15) {
               return (java.util.List<com.spire.presentation.packages.spren>)((java.util.List)(recoveredValue10));
            } else {
               java.io.File recoveredValue16 = recoveredValue6[recoveredValue12];
               boolean recoveredValue17 = ((java.io.File)(recoveredValue16)).isDirectory();
               if ((recoveredValue17 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprxdf recoveredValue20 = new com.spire.presentation.packages.sprxdf((java.io.File)((recoveredValue6[recoveredValue12])));
                  boolean recoveredValue21 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue20));
                  int recoveredValue22 = recoveredValue12 + (1);
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue12 = recoveredValue23;
                  recoveredValue13 = recoveredValue24;
                  continue looprecoveredValue14;
               } else {
                  java.io.File recoveredValue25 = recoveredValue6[recoveredValue12];
                  java.io.File[] recoveredValue26 = ((java.io.File)(recoveredValue25)).listFiles();
                  int recoveredValue27 = recoveredValue26.length;
                  if (recoveredValue27 == 0) {
                     int recoveredValue28 = recoveredValue12 + (1);
                     int recoveredValue29 = (int)(recoveredValue28);
                     int recoveredValue30 = (int)(recoveredValue28);
                     recoveredValue12 = recoveredValue29;
                     recoveredValue13 = recoveredValue30;
                     continue looprecoveredValue14;
                  } else {
                     com.spire.presentation.packages.sprwze recoveredValue33 = new com.spire.presentation.packages.sprwze((java.io.File)((recoveredValue6[recoveredValue12])));
                     boolean recoveredValue34 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue33));
                     int recoveredValue35 = recoveredValue12 + (1);
                     int recoveredValue36 = (int)(recoveredValue35);
                     int recoveredValue37 = (int)(recoveredValue35);
                     recoveredValue12 = recoveredValue36;
                     recoveredValue13 = recoveredValue37;
                     continue looprecoveredValue14;
                  }
               }
            }
         }
      }
   }
}
