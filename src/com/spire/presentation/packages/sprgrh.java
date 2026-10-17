package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprine;
import com.spire.presentation.packages.sprjyk;
import com.spire.presentation.packages.sprkhb;
import com.spire.presentation.packages.sprlhi;
import com.spire.presentation.packages.sprlxj;
import com.spire.presentation.packages.sprug;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public abstract class sprgrh {
   public static Set spr_u2247__u2326_/* $VF was: spr≇⌦ */(sprlxj sprlxj, Date date, List list, List list1) throws sprlhi {
      HashSet hashset = new HashSet();

      try {
         spr_u215F__u2327_/* $VF was: spr⅟⌧ */(hashset, sprlxj, list1);
         spr_u215F__u2327_/* $VF was: spr⅟⌧ */(hashset, sprlxj, list);
      } catch (sprlhi sprlhi) {
         throw new sprlhi(sprkhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u001c}\u0001n\u0010w\u000bpDq\u0006j\u0005w\nw\nyD}\u000bs\u0014r\u0001j\u0001>'L(mJ"), sprlhi);
      }

      HashSet hashset1 = new HashSet();
      Iterator iterator = hashset.iterator();

      while (iterator.hasNext()) {
         X509CRL x509crl;
         Date date1;
         if ((date1 = (x509crl = (X509CRL)iterator.next()).getNextUpdate()) == null || date1.after(date)) {
            X509Certificate x509certificate = sprlxj.spr_u215B__u2440_/* $VF was: spr⅛⑀ */();
            if (null == x509certificate || x509crl.getThisUpdate().before(x509certificate.getNotAfter())) {
               hashset1.add(x509crl);
            }
         }
      }

      return hashset1;
   }

   private static void spr_u215F__u2327_(java.util.HashSet arg0, com.spire.presentation.packages.sprlxj arg1, java.util.List arg2) throws com.spire.presentation.packages.sprlhi {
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
            boolean recoveredValue10 = ((java.lang.Object)(recoveredValue8) instanceof com.spire.presentation.packages.sprug);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               java.security.cert.CertStore recoveredValue11 = (java.security.cert.CertStore)((java.lang.Object)(recoveredValue9));
               java.security.cert.CertStore recoveredValue12 = recoveredValue11;
               int recoveredValue13 = (int)(recoveredValue5);
               int recoveredValue28;
               tryExitrecoveredValue14: {
         try {
                  java.util.Collection recoveredValue15 = com.spire.presentation.packages.sprlxj.spr_u00A7__u2440_((com.spire.presentation.packages.sprlxj)(arg1), (java.security.cert.CertStore)(recoveredValue12));
                  boolean recoveredValue16 = ((java.util.HashSet)(arg0)).addAll((java.util.Collection)(recoveredValue15));
                  int recoveredValue17 = 1;
                  recoveredValue13 = (int)(recoveredValue17);
                  recoveredValue28 = (int)(recoveredValue17);
                  break tryExitrecoveredValue14;
               } catch (java.security.cert.CertStoreException recoveredValue19) {
                  int recoveredValue20 = recoveredValue13;
                  com.spire.presentation.packages.sprlhi recoveredValue24 = new com.spire.presentation.packages.sprlhi((java.lang.String)((com.spire.presentation.packages.sprjyk.spr_u2156__u201C_((java.lang.String)(("k8M%^4G/@`]%O2M(G.I`G.\u000e\u0018\u0000u\u001ey\u000e\u0003|\f\u000e3Z/\\%\u0000"))))), (java.lang.Throwable)(recoveredValue19));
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
               com.spire.presentation.packages.sprug recoveredValue31 = (com.spire.presentation.packages.sprug)((java.lang.Object)(recoveredValue9));
               com.spire.presentation.packages.sprug recoveredValue32 = recoveredValue31;
               int recoveredValue33 = (int)(recoveredValue5);
               int recoveredValue48;
               tryExitrecoveredValue34: {
         try {
                  java.util.Collection recoveredValue35 = ((com.spire.presentation.packages.sprug)(recoveredValue32)).spr_u2159_((com.spire.presentation.packages.sprhd)(arg1));
                  boolean recoveredValue36 = ((java.util.HashSet)(arg0)).addAll((java.util.Collection)(recoveredValue35));
                  int recoveredValue37 = 1;
                  recoveredValue33 = (int)(recoveredValue37);
                  recoveredValue48 = (int)(recoveredValue37);
                  break tryExitrecoveredValue34;
               } catch (com.spire.presentation.packages.sprine recoveredValue39) {
                  int recoveredValue40 = recoveredValue33;
                  com.spire.presentation.packages.sprlhi recoveredValue44 = new com.spire.presentation.packages.sprlhi((java.lang.String)((com.spire.presentation.packages.sprkhb.spr_u2156__u201C_((java.lang.String)(("!f\u0007{\u0014j\rq\n>\u0017{\u0005l\u0007v\rp\u0003>\rpDFJ+T'D]6RDm\u0010q\u0016{J"))))), (java.lang.Throwable)(recoveredValue39));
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


   public sprgrh() {
      super();
      return;
   }
}
