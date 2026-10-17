package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbtl;
import com.spire.presentation.packages.sprgr;
import com.spire.presentation.packages.sprixl;
import com.spire.presentation.packages.sprjx;
import com.spire.presentation.packages.sprmcm;
import com.spire.presentation.packages.sprokp;
import com.spire.presentation.packages.sprtrl;
import java.io.IOException;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

public class sprfsl implements sprjx {
   private List spr_u203C_ = new ArrayList();
   private boolean spr_u201D_;
   private static final String spr_u2031_ = "53";

   public sprfsl spr_u2584__u2476_/* $VF was: spr▄⑶ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
      return this;
   }

   @Override
   public sprgr spr_u250D__u2013_/* $VF was: spr┍– */(String s) {
      Hashtable hashtable = new Hashtable();
      hashtable.put(
         sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("RwNw\u0016xY{Qx_8^w[bWdA8QxQbQwT"), sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("w2ysg(zs~3p4:9z.:\u0019z.W2z)q%`\u001bu>`2f$")
      );
      hashtable.put(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("RwNw\u0016xY{Qx_8YcL~WdQbYbQ`]"), this.spr_u201D_ ? "true" : "false");
      if (this.spr_u203C_.size() > 0) {
         StringBuffer stringbuffer = new StringBuffer();

         Iterator iterator;
         for (Iterator iterator1 = iterator = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            if (stringbuffer.length() > 0) {
               stringbuffer.append(" ");
            }

            stringbuffer.append(new StringBuilder().insert(0, sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("p3gg;r")).append(iterator.next()).toString());
         }

         hashtable.put(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("|Y`Y8VwU\u007fVq\u0016fJyN\u007f\\sJ8MdT"), stringbuffer.toString());
      }

      return new sprtrl(this, hashtable, s);
   }

   public sprfsl spr_uFEFF__u2014__u2500_/* $VF was: spr﻿—─ */(String s) {
      this.spr_u203C_.add(s);
      return this;
   }

   public static void spr_u2587__u2476_(com.spire.presentation.packages.sprfsl arg0, java.util.List arg1, java.lang.String arg2, javax.naming.directory.Attribute arg3) throws javax.naming.NamingException, com.spire.presentation.packages.sprixl {
      arg0.spr_u00AE__u2500_((java.util.List)(arg1), (java.lang.String)(arg2), (javax.naming.directory.Attribute)(arg3));
      return;
   }

   private void spr_u00AE__u2500_(java.util.List arg0, java.lang.String arg1, javax.naming.directory.Attribute arg2) throws javax.naming.NamingException, com.spire.presentation.packages.sprixl {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((javax.naming.directory.Attribute)(arg2)).size();
         if (recoveredValue2 == recoveredValue4) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((javax.naming.directory.Attribute)(arg2)).get((int)(recoveredValue1));
            byte[] recoveredValue6 = (byte[])((java.lang.Object)(recoveredValue5));
            byte[] recoveredValue7 = (byte[])((java.lang.Object)(recoveredValue6));
            byte[] recoveredValue8 = recoveredValue7;
            boolean recoveredValue9 = com.spire.presentation.packages.sprbtl.spr_u2594__u2476_((byte[])(recoveredValue7));
            if ((recoveredValue9 ? 1 : 0) == 0) {
               int recoveredValue10 = recoveredValue1 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue1 = recoveredValue11;
               recoveredValue2 = recoveredValue12;
               continue looprecoveredValue3;
            } else {
               tryExitrecoveredValue13: {
         try {
                  com.spire.presentation.packages.sprbtl recoveredValue15 = new com.spire.presentation.packages.sprbtl((java.lang.String)(arg1), (byte[])(recoveredValue8));
                  boolean recoveredValue16 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue15));
                  
                  break tryExitrecoveredValue13;
               } catch (java.io.IOException recoveredValue18) {
                  com.spire.presentation.packages.sprixl recoveredValue28 = new com.spire.presentation.packages.sprixl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0018l>q-`4{34-u/g4z:48z)f$.}"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue18)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue18));
                  throw recoveredValue28;
               }
               }
               int recoveredValue29 = recoveredValue1 + (1);
               int recoveredValue30 = (int)(recoveredValue29);
               int recoveredValue31 = (int)(recoveredValue29);
               recoveredValue1 = recoveredValue30;
               recoveredValue2 = recoveredValue31;
               continue looprecoveredValue3;
            }
         }
      }
   }
}
