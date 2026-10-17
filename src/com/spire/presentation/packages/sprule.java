package com.spire.presentation.packages;

import java.security.cert.PKIXParameters;
import java.util.HashSet;
import java.util.Set;

public abstract class sprule {
   public static java.util.Set spr_u222D__u222D_(com.spire.presentation.packages.sprrme arg0, java.security.cert.PKIXParameters arg1) throws com.spire.presentation.packages.sprlhi {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      try {
         java.util.List recoveredValue3 = ((java.security.cert.PKIXParameters)(arg1)).getCertStores();
         com.spire.presentation.packages.sprule.spr_u222B__u222C_((java.util.HashSet)(recoveredValue2), (com.spire.presentation.packages.sprrme)(arg0), (java.util.List)(recoveredValue3));
         return (java.util.Set)(recoveredValue2);
      } catch (com.spire.presentation.packages.sprlhi recoveredValue4) {
         com.spire.presentation.packages.sprlhi recoveredValue8 = new com.spire.presentation.packages.sprlhi((java.lang.String)((com.spire.presentation.packages.sprywh.spr_u2156__u201C_((java.lang.String)(("\u0002b$\u007f7n.u):(x3{.t.t :$u*j+\u007f3\u007fgY\u0015V44"))))), (java.lang.Throwable)(recoveredValue4));
         throw recoveredValue8;
      }
   }


   public sprule() {
      super();
      return;
   }

   private static void spr_u222B__u222C_(java.util.HashSet arg0, com.spire.presentation.packages.sprrme arg1, java.util.List arg2) throws com.spire.presentation.packages.sprlhi {
      java.lang.Object recoveredValue0 = null;
      int recoveredValue1 = 0;
      java.util.Iterator recoveredValue2 = ((java.util.List)(arg2)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprlhi recoveredValue4 = (com.spire.presentation.packages.sprlhi)((com.spire.presentation.packages.sprlhi)(recoveredValue0));
      int recoveredValue5 = (int)(recoveredValue1);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            if (recoveredValue5 != 0) {
               return;
            } else {
               if (!(recoveredValue4 == null)) {
                  throw recoveredValue4;
               }
               return;
            }
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue3)).next();
            java.lang.Object recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = ((java.lang.Object)(recoveredValue8) instanceof com.spire.presentation.packages.sprile);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               java.security.cert.CertStore recoveredValue11 = (java.security.cert.CertStore)((java.lang.Object)(recoveredValue9));
               java.security.cert.CertStore recoveredValue12 = recoveredValue11;
               int recoveredValue13 = (int)(recoveredValue5);
               int recoveredValue28;
               tryExitrecoveredValue14: {
         try {
                  java.util.Collection recoveredValue15 = ((java.security.cert.CertStore)(recoveredValue12)).getCRLs((java.security.cert.CRLSelector)(arg1));
                  boolean recoveredValue16 = ((java.util.HashSet)(arg0)).addAll((java.util.Collection)(recoveredValue15));
                  int recoveredValue17 = 1;
                  recoveredValue13 = (int)(recoveredValue17);
                  recoveredValue28 = (int)(recoveredValue17);
                  break tryExitrecoveredValue14;
               } catch (java.security.cert.CertStoreException recoveredValue19) {
                  int recoveredValue20 = recoveredValue13;
                  com.spire.presentation.packages.sprlhi recoveredValue24 = new com.spire.presentation.packages.sprlhi((java.lang.String)((com.spire.presentation.packages.sprywh.spr_u2156__u201C_((java.lang.String)(("_?y\"j3s(tgi\"{5y/s)}gs):\u001f4r*~:\u0004H\u000b:4n(h\"4"))))), (java.lang.Throwable)(recoveredValue19));
                  com.spire.presentation.packages.sprlhi recoveredValue25 = recoveredValue24;
                  com.spire.presentation.packages.sprlhi recoveredValue26 = (com.spire.presentation.packages.sprlhi)(recoveredValue25);
                  int recoveredValue27 = (int)(recoveredValue20);
                  recoveredValue4 = recoveredValue26;
                  recoveredValue5 = recoveredValue27;
                  continue looprecoveredValue6;
               }
               }
               com.spire.presentation.packages.sprlhi recoveredValue29 = (com.spire.presentation.packages.sprlhi)(recoveredValue4);
               int recoveredValue30 = (int)(recoveredValue28);
               recoveredValue4 = recoveredValue29;
               recoveredValue5 = recoveredValue30;
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprile recoveredValue31 = (com.spire.presentation.packages.sprile)((java.lang.Object)(recoveredValue9));
               com.spire.presentation.packages.sprile recoveredValue32 = recoveredValue31;
               int recoveredValue33 = (int)(recoveredValue5);
               int recoveredValue48;
               tryExitrecoveredValue34: {
         try {
                  java.util.Collection recoveredValue35 = ((com.spire.presentation.packages.sprile)(recoveredValue32)).spr_u2159_((com.spire.presentation.packages.sprhd)(arg1));
                  boolean recoveredValue36 = ((java.util.HashSet)(arg0)).addAll((java.util.Collection)(recoveredValue35));
                  int recoveredValue37 = 1;
                  recoveredValue33 = (int)(recoveredValue37);
                  recoveredValue48 = (int)(recoveredValue37);
                  break tryExitrecoveredValue34;
               } catch (com.spire.presentation.packages.sprine recoveredValue39) {
                  int recoveredValue40 = recoveredValue33;
                  com.spire.presentation.packages.sprlhi recoveredValue44 = new com.spire.presentation.packages.sprlhi((java.lang.String)((com.spire.presentation.packages.sprseea.spr_u2156__u201C_((java.lang.String)(("6\u0014\u0010\t\u0003\u0018\u001a\u0003\u001dL\u0000\t\u0012\u001e\u0010\u0004\u001a\u0002\u0014L\u001a\u0002S4]YCUS/! S\u001f\u0007\u0003\u0001\t]"))))), (java.lang.Throwable)(recoveredValue39));
                  com.spire.presentation.packages.sprlhi recoveredValue45 = recoveredValue44;
                  com.spire.presentation.packages.sprlhi recoveredValue46 = (com.spire.presentation.packages.sprlhi)(recoveredValue45);
                  int recoveredValue47 = (int)(recoveredValue40);
                  recoveredValue4 = recoveredValue46;
                  recoveredValue5 = recoveredValue47;
                  continue looprecoveredValue6;
               }
               }
               com.spire.presentation.packages.sprlhi recoveredValue49 = (com.spire.presentation.packages.sprlhi)(recoveredValue4);
               int recoveredValue50 = (int)(recoveredValue48);
               recoveredValue4 = recoveredValue49;
               recoveredValue5 = recoveredValue50;
               continue looprecoveredValue6;
            }
         }
      }
   }
}
