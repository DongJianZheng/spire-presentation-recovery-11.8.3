package com.spire.presentation.packages;

import javax.naming.directory.Attribute;


import com.spire.presentation.packages.sprjbr;
import com.spire.presentation.packages.sprqvn;
import com.spire.presentation.packages.sprrai;
import com.spire.presentation.packages.sprrbm;
import com.spire.presentation.packages.sprrzm;
import java.util.Properties;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sprquh extends CertStoreSpi {
   private static String spr_u2018_;
   private static final String spr_u2020_ = "com.sun.jndi.url";
   private sprrai spr_u2026_;
   private static String[] spr_u203C_;
   private static final String spr_u201D_ = "none";
   private static String spr_u2031_;

   @Override
   public Collection engineGetCRLs(CRLSelector crlselector) throws CertStoreException {
      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = this.spr_u2026_.spr_u2247__u2022_/* $VF was: spr≇• */();
      String[] astring = astring1;
      if (!(crlselector instanceof X509CRLSelector)) {
         throw new CertStoreException(sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("YZFZIKEM\nVY\u001fDP^\u001fK\u001fr\n\u001a\u0006imflOSO\\^PX"));
      }

      X509CRLSelector x509crlselector = (X509CRLSelector)crlselector;
      HashSet hashset = new HashSet();
      String s = this.spr_u2026_.spr_u233C__u2022_/* $VF was: spr⌼• */();
      HashSet hashset1 = new HashSet();
      Iterator iterator;
      if (x509crlselector.getIssuerNames() != null) {
         for (Iterator iterator1 = iterator = x509crlselector.getIssuerNames().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            Object object = iterator.next();
            String s1 = null;
            HashSet hashset2;
            if (object instanceof String) {
               String s2 = this.spr_u2026_.spr_u2516__u2022_/* $VF was: spr┖• */();
               s1 = this.spr_u2327__u201C_/* $VF was: spr⌧“ */((String)object, s2);
               hashset2 = hashset1;
            } else {
               String s3 = this.spr_u2026_.spr_u2516__u2022_/* $VF was: spr┖• */();
               s1 = this.spr_u2327__u201C_/* $VF was: spr⌧“ */(new X500Principal((byte[])object).getName(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("GHV?\"9,")), s3);
               hashset2 = hashset1;
            }

            hashset2.addAll(this.spr_u322D__u20DF__u2030_/* $VF was: spr㈭⃟‰ */(s, new StringBuilder().insert(0, "*").append(s1).append("*").toString(), astring));
         }
      } else {
         hashset1.addAll(this.spr_u322D__u20DF__u2030_/* $VF was: spr㈭⃟‰ */(s, "*", astring));
      }

      hashset1.addAll(this.spr_u322D__u20DF__u2030_/* $VF was: spr㈭⃟‰ */(null, "*", astring));
      iterator = hashset1.iterator();

      try {
         CertificateFactory certificatefactory = CertificateFactory.getInstance(sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0011\u001f\u000f\u0013"), "BC");

         while (iterator.hasNext()) {
            CRL crl = certificatefactory.generateCRL(new ByteArrayInputStream((byte[])iterator.next()));
            if (x509crlselector.match(crl)) {
               hashset.add(crl);
            }
         }

         return hashset;
      } catch (Exception exception) {
         throw new CertStoreException(
            new StringBuilder().insert(0, sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\\Y.vo{`zz5lp.va{}a|`makq.s|zc5BQOE.gkf{yz5")).append(exception).toString()
         );
      }
   }

   @Override
   public Collection engineGetCertificates(CertSelector certselector) throws CertStoreException {
      if (!(certselector instanceof X509CertSelector)) {
         throw new CertStoreException(sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("LOSO\\^PX\u001fCL\nQEK\n^\ng\u001f\u000f\u0013|OM^lOSO\\^PX"));
      }

      X509CertSelector x509certselector = (X509CertSelector)certselector;
      HashSet hashset = new HashSet();
      Set set;
      (set = this.spr_u2046__u2031_/* $VF was: spr⁆‱ */(x509certselector)).addAll(this.spr_u2328__u2031_/* $VF was: spr⌨‱ */(x509certselector));
      set.addAll(this.spr_u2593__u2030_/* $VF was: spr▓‰ */(x509certselector));
      Iterator iterator = set.iterator();

      try {
         CertificateFactory certificatefactory = CertificateFactory.getInstance(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("M  >,"), "BC");

         label67:
         while (true) {
            for (Iterator iterator2 = iterator; iterator2.hasNext(); iterator2 = iterator) {
               byte[] abyte;
               if ((abyte = (byte[])iterator.next()) == null) {
                  continue label67;
               }

               if (abyte.length != 0) {
                  ArrayList arraylist;
                  (arraylist = new ArrayList()).add(abyte);

                  label59: {
                     try {
                        sprrbm sprrbmx;
                        sprrbm sprrbmx__local119_32 = sprrbmx = sprrbm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprrzm(abyte).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
                        arraylist.clear();
                        if (sprrbmx__local119_32.spr_u2594__u00A7_/* $VF was: spr▔§ */() != null) {
                           arraylist.add(sprrbmx__local119_32.spr_u2594__u00A7_/* $VF was: spr▔§ */().spr_u2018_/* $VF was: spr‘ */());
                        }

                        if (sprrbmx__local119_32.spr_u322C__u20DD__u2019_/* $VF was: spr㈬⃝’ */() != null) {
                           arraylist.add(sprrbmx__local119_32.spr_u322C__u20DD__u2019_/* $VF was: spr㈬⃝’ */().spr_u2018_/* $VF was: spr‘ */());
                        }
                     } catch (IOException ioexception) {
                        break label59;
                     } catch (IllegalArgumentException illegalargumentexception) {
                     }

                  }

                  Iterator iterator1 = arraylist.iterator();

                  while (iterator1.hasNext()) {
                     ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream((byte[])iterator1.next());

                     try {
                        Certificate certificate = certificatefactory.generateCertificate(bytearrayinputstream);
                        if (x509certselector.match(certificate)) {
                           hashset.add(certificate);
                        }
                     } catch (Exception exception) {
                     }
                  }
                  continue label67;
               }
            }

            return hashset;
         }
      } catch (Exception exception1) {
         throw new CertStoreException(
            new StringBuilder()
               .insert(0, sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\OM^VLVI^^Z\n\\KQDP^\u001fHZ\n\\EQYKXJIKO[\nYXPG\u001ff{ko\nMOL_S^\u0005\n"))
               .append(exception1)
               .toString()
         );
      }
   }

   static {
      String[] astring = new String[93];
      boolean flag = true;
      spr_u203C_ = astring;

      char c0;
      for (char c1 = c0 = 0; c1 < spr_u203C_.length; c1 = ++c0) {
         spr_u203C_[c0] = String.valueOf(c0);
      }

      spr_u203C_[42] = sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I<t");
      spr_u203C_[40] = sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\r\u0012");
      spr_u203C_[41] = sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I<,");
      spr_u203C_[92] = sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\nI");
      spr_u203C_[0] = sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I>%");
      spr_u2031_ = "com.sun.jndi.ldap.LdapCtxFactory";
      spr_u2018_ = "ignore";
   }

   public sprquh(CertStoreParameters certstoreparameters) throws InvalidAlgorithmParameterException {
      super(certstoreparameters);
      if (!(certstoreparameters instanceof sprrai)) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprquh.class.getName())
               .append(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("45~t|tcpzp|5c`}a.wk5o5"))
               .append(sprrai.class.getName())
               .append(sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fE]@ZIK "))
               .append(certstoreparameters.toString())
               .toString()
         );
      }

      this.spr_u2026_ = (sprrai)certstoreparameters;
   }

   private Set spr_u322D__u20DF__u2030_(String arg0, String arg1, String[] arg2) throws CertStoreException {
      String var4 = (new StringBuilder()).insert(0, arg0).append("=").append(arg1).toString();
      if (arg0 == null) {
         var4 = null;
      }

      DirContext var5 = null;
      HashSet var6 = new HashSet();

      try {
         var5 = this.spr_u00AC__u201D_();
         SearchControls var7 = new SearchControls();
         var7.setSearchScope(2);
         var7.setCountLimit(0L);

         for(int var8 = 0; var8 < arg2.length; ++var8) {
            String[] var10000 = new String[1];
            boolean var10002 = true;
            String[] var9 = var10000;
            var9[0] = arg2[var8];
            var7.setReturningAttributes(var9);
            String var10 = (new StringBuilder()).insert(0, sprjbr.spr_u2156__u201C_("\u0002\u0019\u0002")).append(var4).append(sprqvn.spr_u2156__u201C_("'=")).append(var9[0]).append(sprjbr.spr_u2156__u201C_("\u0002\u0000\u0016\u0003")).toString();
            if (var4 == null) {
               var10 = (new StringBuilder()).insert(0, "(").append(var9[0]).append(sprqvn.spr_u2156__u201C_("($<")).toString();
            }

            NamingEnumeration var11 = var5.search(this.spr_u2026_.spr_u251A__u2022_(), var10, var7);

            while(var11.hasMoreElements()) {
               NamingEnumeration var13;
               NamingEnumeration var24 = var13 = ((Attribute)((SearchResult)var11.next()).getAttributes().getAll().next()).getAll();

               while(var24.hasMore()) {
                  var24 = var13;
                  Object var14 = var13.next();
                  var6.add(var14);
               }
            }
         }
      } catch (Exception var22) {
         throw new CertStoreException((new StringBuilder()).insert(0, sprjbr.spr_u2156__u201C_("zXMEM\nXOK^VDX\nMOL_S^L\nYXPG\u001ff{ko\n[CMO\\^PXF\n")).append(var22).toString());
      } finally {
         try {
            if (null != var5) {
               var5.close();
            }
         } catch (Exception var21) {
         }

      }

      return var6;
   }

   private /* synthetic */ String spr_u2327__u201C_(String arg0, String arg1) {
        String string = arg0;
        int n = string.toLowerCase().indexOf(arg1.toLowerCase());
        int n2 = (string = string.substring(n + arg1.length())).indexOf(44);
        if (n2 == -1) {
            n2 = string.length();
        }
        block0: while (true) {
            String string2 = string;
            while (string2.charAt(n2 - 1) == '\\') {
                if ((n2 = string.indexOf(44, n2 + 1)) != -1) continue block0;
                String string3 = string;
                string2 = string3;
                n2 = string3.length();
            }
            break;
        }
        string = string.substring(0, n2);
        n = string.indexOf(61);
        if ((string = string.substring(n + 1)).charAt(0) == ' ') {
            string = string.substring(1);
        }
        if (string.startsWith(sprqvn.spr_u2156__u201C_((String)"7"))) {
            string = string.substring(1);
        }
        if (string.endsWith(sprjbr.spr_u2156__u201C_((String)"\b"))) {
            String string4 = string;
            string = string4.substring(0, string4.length() - 1);
        }
        return this.spr_u2539__u233B_(string);
    }

   private java.util.Set spr_u2593__u2030_(java.security.cert.X509CertSelector arg0) throws java.security.cert.CertStoreException {
      java.lang.String[] recoveredValue0 = new java.lang.String[1];
      com.spire.presentation.packages.sprrai recoveredValue1 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprrai)(recoveredValue1)).spr_u2585__u2031_();
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue2;
      java.lang.String[] recoveredValue3 = recoveredValue0;
      com.spire.presentation.packages.sprrai recoveredValue4 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprrai)(recoveredValue4)).spr_u2542__u2031_();
      java.lang.String recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprrai recoveredValue7 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprrai)(recoveredValue7)).spr_u2122__u2031_();
      java.lang.String recoveredValue9 = recoveredValue8;
      java.util.Set recoveredValue10 = this.spr_u258F__u2030_((java.security.cert.X509CertSelector)(arg0), (java.lang.String[])(recoveredValue3), (java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue9));
      java.util.Set recoveredValue11 = recoveredValue10;
      boolean recoveredValue12 = ((java.util.Set)(recoveredValue10)).isEmpty();
      if ((recoveredValue12 ? 1 : 0) == 0) {
         return (java.util.Set)(recoveredValue11);
      } else {
         java.lang.String recoveredValue13 = "*";
         java.util.Set recoveredValue14 = this.spr_u322D__u20DF__u2030_((java.lang.String)(null), (java.lang.String)(recoveredValue13), (java.lang.String[])(recoveredValue3));
         boolean recoveredValue15 = ((java.util.Set)(recoveredValue11)).addAll((java.util.Collection)(recoveredValue14));
         return (java.util.Set)(recoveredValue11);
      }
   }

   private java.util.Set spr_u2328__u2031_(java.security.cert.X509CertSelector arg0) throws java.security.cert.CertStoreException {
      java.lang.String[] recoveredValue0 = new java.lang.String[1];
      com.spire.presentation.packages.sprrai recoveredValue1 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprrai)(recoveredValue1)).spr_u252F__u2031_();
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue2;
      java.lang.String[] recoveredValue3 = recoveredValue0;
      com.spire.presentation.packages.sprrai recoveredValue4 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprrai)(recoveredValue4)).spr_u257E__u2022_();
      java.lang.String recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprrai recoveredValue7 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprrai)(recoveredValue7)).spr_u25A0__u2022_();
      java.lang.String recoveredValue9 = recoveredValue8;
      java.util.Set recoveredValue10 = this.spr_u258F__u2030_((java.security.cert.X509CertSelector)(arg0), (java.lang.String[])(recoveredValue3), (java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue9));
      java.util.Set recoveredValue11 = recoveredValue10;
      boolean recoveredValue12 = ((java.util.Set)(recoveredValue10)).isEmpty();
      if ((recoveredValue12 ? 1 : 0) == 0) {
         return (java.util.Set)(recoveredValue11);
      } else {
         java.lang.String recoveredValue13 = "*";
         java.util.Set recoveredValue14 = this.spr_u322D__u20DF__u2030_((java.lang.String)(null), (java.lang.String)(recoveredValue13), (java.lang.String[])(recoveredValue3));
         boolean recoveredValue15 = ((java.util.Set)(recoveredValue11)).addAll((java.util.Collection)(recoveredValue14));
         return (java.util.Set)(recoveredValue11);
      }
   }

   private java.util.Set spr_u2046__u2031_(java.security.cert.X509CertSelector arg0) throws java.security.cert.CertStoreException {
      java.lang.String[] recoveredValue0 = new java.lang.String[1];
      com.spire.presentation.packages.sprrai recoveredValue1 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprrai)(recoveredValue1)).spr_u2511__u2022_();
      ((java.lang.Object[])(recoveredValue0))[0] = recoveredValue2;
      java.lang.String[] recoveredValue3 = recoveredValue0;
      com.spire.presentation.packages.sprrai recoveredValue4 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprrai)(recoveredValue4)).spr_u253B__u2031_();
      java.lang.String recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprrai recoveredValue7 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprrai)(recoveredValue7)).spr_u252A__u2031_();
      java.lang.String recoveredValue9 = recoveredValue8;
      java.util.Set recoveredValue10 = this.spr_u258F__u2030_((java.security.cert.X509CertSelector)(arg0), (java.lang.String[])(recoveredValue3), (java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue9));
      return (java.util.Set)(recoveredValue10);
   }

   private javax.naming.directory.DirContext spr_u00AC__u201D_() throws javax.naming.NamingException {
      java.util.Properties recoveredValue1 = new java.util.Properties();
      java.util.Properties recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "\u007foco;`tc|`r sovzz|l |`|z|oy";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprquh.spr_u2031_;
      java.lang.Object recoveredValue6 = ((java.util.Properties)(recoveredValue1)).setProperty((java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue5));
      java.lang.String recoveredValue7 = "@^\\^\u0004QKRCQM\u0011H^^\\BLCEO";
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprjbr.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
      java.lang.String recoveredValue9 = "0";
      java.lang.Object recoveredValue10 = ((java.util.Properties)(recoveredValue2)).setProperty((java.lang.String)(recoveredValue8), (java.lang.String)(recoveredValue9));
      java.lang.String recoveredValue11 = "dtxt {oxg{i;~gacgqkg `|y";
      java.lang.String recoveredValue12 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
      com.spire.presentation.packages.sprrai recoveredValue13 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
      java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprrai)(recoveredValue13)).spr_u2503__u2022_();
      java.lang.Object recoveredValue15 = ((java.util.Properties)(recoveredValue2)).setProperty((java.lang.String)(recoveredValue12), (java.lang.String)(recoveredValue14));
      java.lang.String recoveredValue16 = "UKIK\u0011D^GVDX\u0004YK\\^PXF\u0004JXS\u0004OAXY";
      java.lang.String recoveredValue17 = com.spire.presentation.packages.sprjbr.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
      java.lang.String recoveredValue18 = "com.sun.jndi.url";
      java.lang.Object recoveredValue19 = ((java.util.Properties)(recoveredValue2)).setProperty((java.lang.String)(recoveredValue17), (java.lang.String)(recoveredValue18));
      java.lang.String recoveredValue20 = "dtxt {oxg{i;|php|goy";
      java.lang.String recoveredValue21 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
      java.lang.String recoveredValue22 = com.spire.presentation.packages.sprquh.spr_u2018_;
      java.lang.Object recoveredValue23 = ((java.util.Properties)(recoveredValue2)).setProperty((java.lang.String)(recoveredValue21), (java.lang.String)(recoveredValue22));
      java.lang.String recoveredValue24 = "@^\\^\u0004QKRCQM\u0011YZIJXV^F\u0004^_KBZDKC\\KKCPD";
      java.lang.String recoveredValue25 = com.spire.presentation.packages.sprjbr.spr_u2156__u201C_((java.lang.String)(recoveredValue24));
      java.lang.String recoveredValue26 = "none";
      java.lang.Object recoveredValue27 = ((java.util.Properties)(recoveredValue2)).setProperty((java.lang.String)(recoveredValue25), (java.lang.String)(recoveredValue26));
      javax.naming.directory.InitialDirContext recoveredValue29 = new javax.naming.directory.InitialDirContext((java.util.Hashtable)(recoveredValue2));
      return (javax.naming.directory.DirContext)(recoveredValue29);
   }

   private java.lang.String spr_u2539__u233B_(java.lang.String arg0) {
      if (arg0 != null) {
         java.lang.StringBuilder recoveredValue3 = new java.lang.StringBuilder((int)((((((java.lang.String)(arg0)).length()) * 2))));
         java.lang.StringBuilder recoveredValue4 = recoveredValue3;
         int recoveredValue5 = ((java.lang.String)(arg0)).length();
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            if (recoveredValue9 >= recoveredValue6) {
               java.lang.String recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue4)).toString();
               return (java.lang.String)(recoveredValue11);
            } else {
               char recoveredValue12 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue8));
               char recoveredValue13 = recoveredValue12;
               java.lang.String[] recoveredValue14 = com.spire.presentation.packages.sprquh.spr_u203C_;
               int recoveredValue15 = recoveredValue14.length;
               if (recoveredValue12 >= recoveredValue15) {
                  java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue13));
                  int recoveredValue17 = recoveredValue8 + (1);
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue17);
                  recoveredValue8 = recoveredValue18;
                  recoveredValue9 = recoveredValue19;
                  continue looprecoveredValue10;
               } else {
                  java.lang.String[] recoveredValue20 = com.spire.presentation.packages.sprquh.spr_u203C_;
                  java.lang.String recoveredValue21 = recoveredValue20[recoveredValue13];
                  java.lang.StringBuilder recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue21));
                  int recoveredValue23 = recoveredValue8 + (1);
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(recoveredValue23);
                  recoveredValue8 = recoveredValue24;
                  recoveredValue9 = recoveredValue25;
                  continue looprecoveredValue10;
               }
            }
         }
      } else {
         return (java.lang.String)(null);
      }
   }

   private java.util.Set spr_u258F__u2030_(java.security.cert.X509CertSelector arg0, java.lang.String[] arg1, java.lang.String arg2, java.lang.String arg3) throws java.security.cert.CertStoreException {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      try {
         byte[] recoveredValue3 = ((java.security.cert.X509CertSelector)(arg0)).getSubjectAsBytes();
         if (recoveredValue3 != null) {
            java.lang.Object recoveredValue4 = null;
            java.lang.Object recoveredValue5 = null;
            java.security.cert.X509Certificate recoveredValue6 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
            if (recoveredValue6 == null) {
               byte[] recoveredValue7 = ((java.security.cert.X509CertSelector)(arg0)).getSubjectAsBytes();
               if (recoveredValue7 == null) {
                  java.lang.String recoveredValue8 = ((java.security.cert.X509CertSelector)(arg0)).getSubjectAsString();
                  java.lang.String recoveredValue9 = recoveredValue8;
                  java.lang.String recoveredValue10 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue9), (java.lang.String)(arg3));
                  java.lang.String recoveredValue11 = recoveredValue10;
                  java.lang.StringBuilder recoveredValue13 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue14 = "*";
                  java.lang.StringBuilder recoveredValue15 = ((java.lang.StringBuilder)(recoveredValue13)).append((java.lang.String)(recoveredValue14));
                  java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue15)).append((java.lang.String)(recoveredValue11));
                  java.lang.String recoveredValue17 = "*";
                  java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue16)).append((java.lang.String)(recoveredValue17));
                  java.lang.String recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue18)).toString();
                  java.util.Set recoveredValue20 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue19), (java.lang.String[])(arg1));
                  boolean recoveredValue21 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue20));
                  if (recoveredValue5 == null) {
                     return (java.util.Set)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.sprrai recoveredValue22 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                     java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprrai)(recoveredValue22)).spr_u2550__u2022_();
                     if (recoveredValue23 == null) {
                        return (java.util.Set)(recoveredValue2);
                     } else {
                        java.lang.Object recoveredValue24 = recoveredValue5;
                        com.spire.presentation.packages.sprrai recoveredValue25 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                        java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprrai)(recoveredValue25)).spr_u2550__u2022_();
                        java.lang.String recoveredValue27 = recoveredValue26;
                        java.lang.StringBuilder recoveredValue29 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue30 = "*";
                        java.lang.StringBuilder recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue29)).insert((int)(0), (java.lang.String)(recoveredValue30));
                        java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).append((java.lang.String)((java.lang.String)(recoveredValue24)));
                        java.lang.String recoveredValue33 = "*";
                        java.lang.StringBuilder recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue32)).append((java.lang.String)(recoveredValue33));
                        java.lang.String recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue34)).toString();
                        java.util.Set recoveredValue36 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue35), (java.lang.String[])(arg1));
                        boolean recoveredValue37 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue36));
                        return (java.util.Set)(recoveredValue2);
                     }
                  }
               } else {
                  javax.security.auth.x500.X500Principal recoveredValue40 = new javax.security.auth.x500.X500Principal((byte[])((((java.security.cert.X509CertSelector)(arg0)).getSubjectAsBytes())));
                  java.lang.String recoveredValue41 = "xyi\u000e\u001d\b\u0013";
                  java.lang.String recoveredValue42 = com.spire.presentation.packages.sprjbr.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
                  java.lang.String recoveredValue43 = ((javax.security.auth.x500.X500Principal)(recoveredValue40)).getName((java.lang.String)(recoveredValue42));
                  java.lang.String recoveredValue44 = recoveredValue43;
                  java.lang.String recoveredValue45 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue44), (java.lang.String)(arg3));
                  java.lang.String recoveredValue46 = recoveredValue45;
                  java.lang.StringBuilder recoveredValue48 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue49 = "*";
                  java.lang.StringBuilder recoveredValue50 = ((java.lang.StringBuilder)(recoveredValue48)).append((java.lang.String)(recoveredValue49));
                  java.lang.StringBuilder recoveredValue51 = ((java.lang.StringBuilder)(recoveredValue50)).append((java.lang.String)(recoveredValue46));
                  java.lang.String recoveredValue52 = "*";
                  java.lang.StringBuilder recoveredValue53 = ((java.lang.StringBuilder)(recoveredValue51)).append((java.lang.String)(recoveredValue52));
                  java.lang.String recoveredValue54 = ((java.lang.StringBuilder)(recoveredValue53)).toString();
                  java.util.Set recoveredValue55 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue54), (java.lang.String[])(arg1));
                  boolean recoveredValue56 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue55));
                  if (recoveredValue5 == null) {
                     return (java.util.Set)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.sprrai recoveredValue57 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                     java.lang.String recoveredValue58 = ((com.spire.presentation.packages.sprrai)(recoveredValue57)).spr_u2550__u2022_();
                     if (recoveredValue58 == null) {
                        return (java.util.Set)(recoveredValue2);
                     } else {
                        java.lang.Object recoveredValue59 = recoveredValue5;
                        com.spire.presentation.packages.sprrai recoveredValue60 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                        java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprrai)(recoveredValue60)).spr_u2550__u2022_();
                        java.lang.String recoveredValue62 = recoveredValue61;
                        java.lang.StringBuilder recoveredValue64 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue65 = "*";
                        java.lang.StringBuilder recoveredValue66 = ((java.lang.StringBuilder)(recoveredValue64)).insert((int)(0), (java.lang.String)(recoveredValue65));
                        java.lang.StringBuilder recoveredValue67 = ((java.lang.StringBuilder)(recoveredValue66)).append((java.lang.String)((java.lang.String)(recoveredValue59)));
                        java.lang.String recoveredValue68 = "*";
                        java.lang.StringBuilder recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue67)).append((java.lang.String)(recoveredValue68));
                        java.lang.String recoveredValue70 = ((java.lang.StringBuilder)(recoveredValue69)).toString();
                        java.util.Set recoveredValue71 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue62), (java.lang.String)(recoveredValue70), (java.lang.String[])(arg1));
                        boolean recoveredValue72 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue71));
                        return (java.util.Set)(recoveredValue2);
                     }
                  }
               }
            } else {
               java.security.cert.X509Certificate recoveredValue73 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
               javax.security.auth.x500.X500Principal recoveredValue74 = ((java.security.cert.X509Certificate)(recoveredValue73)).getSubjectX500Principal();
               java.lang.String recoveredValue75 = "GHV?\"9,";
               java.lang.String recoveredValue76 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue75));
               java.lang.String recoveredValue77 = ((javax.security.auth.x500.X500Principal)(recoveredValue74)).getName((java.lang.String)(recoveredValue76));
               java.lang.String recoveredValue78 = recoveredValue77;
               java.security.cert.X509Certificate recoveredValue79 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
               java.math.BigInteger recoveredValue80 = ((java.security.cert.X509Certificate)(recoveredValue79)).getSerialNumber();
               java.lang.String recoveredValue81 = ((java.math.BigInteger)(recoveredValue80)).toString();
               java.lang.String recoveredValue82 = recoveredValue81;
               java.lang.String recoveredValue83 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue78), (java.lang.String)(arg3));
               java.lang.String recoveredValue84 = recoveredValue83;
               java.lang.StringBuilder recoveredValue86 = new java.lang.StringBuilder();
               java.lang.String recoveredValue87 = "*";
               java.lang.StringBuilder recoveredValue88 = ((java.lang.StringBuilder)(recoveredValue86)).append((java.lang.String)(recoveredValue87));
               java.lang.StringBuilder recoveredValue89 = ((java.lang.StringBuilder)(recoveredValue88)).append((java.lang.String)(recoveredValue84));
               java.lang.String recoveredValue90 = "*";
               java.lang.StringBuilder recoveredValue91 = ((java.lang.StringBuilder)(recoveredValue89)).append((java.lang.String)(recoveredValue90));
               java.lang.String recoveredValue92 = ((java.lang.StringBuilder)(recoveredValue91)).toString();
               java.util.Set recoveredValue93 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue92), (java.lang.String[])(arg1));
               boolean recoveredValue94 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue93));
               if (recoveredValue82 == null) {
                  return (java.util.Set)(recoveredValue2);
               } else {
                  com.spire.presentation.packages.sprrai recoveredValue95 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                  java.lang.String recoveredValue96 = ((com.spire.presentation.packages.sprrai)(recoveredValue95)).spr_u2550__u2022_();
                  if (recoveredValue96 == null) {
                     return (java.util.Set)(recoveredValue2);
                  } else {
                     java.lang.String recoveredValue97 = recoveredValue82;
                     com.spire.presentation.packages.sprrai recoveredValue98 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                     java.lang.String recoveredValue99 = ((com.spire.presentation.packages.sprrai)(recoveredValue98)).spr_u2550__u2022_();
                     java.lang.String recoveredValue100 = recoveredValue99;
                     java.lang.StringBuilder recoveredValue102 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue103 = "*";
                     java.lang.StringBuilder recoveredValue104 = ((java.lang.StringBuilder)(recoveredValue102)).insert((int)(0), (java.lang.String)(recoveredValue103));
                     java.lang.StringBuilder recoveredValue105 = ((java.lang.StringBuilder)(recoveredValue104)).append((java.lang.String)(recoveredValue97));
                     java.lang.String recoveredValue106 = "*";
                     java.lang.StringBuilder recoveredValue107 = ((java.lang.StringBuilder)(recoveredValue105)).append((java.lang.String)(recoveredValue106));
                     java.lang.String recoveredValue108 = ((java.lang.StringBuilder)(recoveredValue107)).toString();
                     java.util.Set recoveredValue109 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue100), (java.lang.String)(recoveredValue108), (java.lang.String[])(arg1));
                     boolean recoveredValue110 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue109));
                     return (java.util.Set)(recoveredValue2);
                  }
               }
            }
         } else {
            java.lang.String recoveredValue111 = ((java.security.cert.X509CertSelector)(arg0)).getSubjectAsString();
            if (recoveredValue111 != null) {
               java.lang.Object recoveredValue112 = null;
               java.lang.Object recoveredValue113 = null;
               java.security.cert.X509Certificate recoveredValue114 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
               if (recoveredValue114 == null) {
                  byte[] recoveredValue115 = ((java.security.cert.X509CertSelector)(arg0)).getSubjectAsBytes();
                  if (recoveredValue115 == null) {
                     java.lang.String recoveredValue116 = ((java.security.cert.X509CertSelector)(arg0)).getSubjectAsString();
                     java.lang.String recoveredValue117 = recoveredValue116;
                     java.lang.String recoveredValue118 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue117), (java.lang.String)(arg3));
                     java.lang.String recoveredValue119 = recoveredValue118;
                     java.lang.StringBuilder recoveredValue121 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue122 = "*";
                     java.lang.StringBuilder recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue121)).append((java.lang.String)(recoveredValue122));
                     java.lang.StringBuilder recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue123)).append((java.lang.String)(recoveredValue119));
                     java.lang.String recoveredValue125 = "*";
                     java.lang.StringBuilder recoveredValue126 = ((java.lang.StringBuilder)(recoveredValue124)).append((java.lang.String)(recoveredValue125));
                     java.lang.String recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue126)).toString();
                     java.util.Set recoveredValue128 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue127), (java.lang.String[])(arg1));
                     boolean recoveredValue129 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue128));
                     if (recoveredValue113 == null) {
                        return (java.util.Set)(recoveredValue2);
                     } else {
                        com.spire.presentation.packages.sprrai recoveredValue130 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                        java.lang.String recoveredValue131 = ((com.spire.presentation.packages.sprrai)(recoveredValue130)).spr_u2550__u2022_();
                        if (recoveredValue131 == null) {
                           return (java.util.Set)(recoveredValue2);
                        } else {
                           java.lang.Object recoveredValue132 = recoveredValue113;
                           com.spire.presentation.packages.sprrai recoveredValue133 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                           java.lang.String recoveredValue134 = ((com.spire.presentation.packages.sprrai)(recoveredValue133)).spr_u2550__u2022_();
                           java.lang.String recoveredValue135 = recoveredValue134;
                           java.lang.StringBuilder recoveredValue137 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue138 = "*";
                           java.lang.StringBuilder recoveredValue139 = ((java.lang.StringBuilder)(recoveredValue137)).insert((int)(0), (java.lang.String)(recoveredValue138));
                           java.lang.StringBuilder recoveredValue140 = ((java.lang.StringBuilder)(recoveredValue139)).append((java.lang.String)((java.lang.String)(recoveredValue132)));
                           java.lang.String recoveredValue141 = "*";
                           java.lang.StringBuilder recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue140)).append((java.lang.String)(recoveredValue141));
                           java.lang.String recoveredValue143 = ((java.lang.StringBuilder)(recoveredValue142)).toString();
                           java.util.Set recoveredValue144 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue135), (java.lang.String)(recoveredValue143), (java.lang.String[])(arg1));
                           boolean recoveredValue145 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue144));
                           return (java.util.Set)(recoveredValue2);
                        }
                     }
                  } else {
                     javax.security.auth.x500.X500Principal recoveredValue148 = new javax.security.auth.x500.X500Principal((byte[])((((java.security.cert.X509CertSelector)(arg0)).getSubjectAsBytes())));
                     java.lang.String recoveredValue149 = "xyi\u000e\u001d\b\u0013";
                     java.lang.String recoveredValue150 = com.spire.presentation.packages.sprjbr.spr_u2156__u201C_((java.lang.String)(recoveredValue149));
                     java.lang.String recoveredValue151 = ((javax.security.auth.x500.X500Principal)(recoveredValue148)).getName((java.lang.String)(recoveredValue150));
                     java.lang.String recoveredValue152 = recoveredValue151;
                     java.lang.String recoveredValue153 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue152), (java.lang.String)(arg3));
                     java.lang.String recoveredValue154 = recoveredValue153;
                     java.lang.StringBuilder recoveredValue156 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue157 = "*";
                     java.lang.StringBuilder recoveredValue158 = ((java.lang.StringBuilder)(recoveredValue156)).append((java.lang.String)(recoveredValue157));
                     java.lang.StringBuilder recoveredValue159 = ((java.lang.StringBuilder)(recoveredValue158)).append((java.lang.String)(recoveredValue154));
                     java.lang.String recoveredValue160 = "*";
                     java.lang.StringBuilder recoveredValue161 = ((java.lang.StringBuilder)(recoveredValue159)).append((java.lang.String)(recoveredValue160));
                     java.lang.String recoveredValue162 = ((java.lang.StringBuilder)(recoveredValue161)).toString();
                     java.util.Set recoveredValue163 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue162), (java.lang.String[])(arg1));
                     boolean recoveredValue164 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue163));
                     if (recoveredValue113 == null) {
                        return (java.util.Set)(recoveredValue2);
                     } else {
                        com.spire.presentation.packages.sprrai recoveredValue165 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                        java.lang.String recoveredValue166 = ((com.spire.presentation.packages.sprrai)(recoveredValue165)).spr_u2550__u2022_();
                        if (recoveredValue166 == null) {
                           return (java.util.Set)(recoveredValue2);
                        } else {
                           java.lang.Object recoveredValue167 = recoveredValue113;
                           com.spire.presentation.packages.sprrai recoveredValue168 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                           java.lang.String recoveredValue169 = ((com.spire.presentation.packages.sprrai)(recoveredValue168)).spr_u2550__u2022_();
                           java.lang.String recoveredValue170 = recoveredValue169;
                           java.lang.StringBuilder recoveredValue172 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue173 = "*";
                           java.lang.StringBuilder recoveredValue174 = ((java.lang.StringBuilder)(recoveredValue172)).insert((int)(0), (java.lang.String)(recoveredValue173));
                           java.lang.StringBuilder recoveredValue175 = ((java.lang.StringBuilder)(recoveredValue174)).append((java.lang.String)((java.lang.String)(recoveredValue167)));
                           java.lang.String recoveredValue176 = "*";
                           java.lang.StringBuilder recoveredValue177 = ((java.lang.StringBuilder)(recoveredValue175)).append((java.lang.String)(recoveredValue176));
                           java.lang.String recoveredValue178 = ((java.lang.StringBuilder)(recoveredValue177)).toString();
                           java.util.Set recoveredValue179 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue170), (java.lang.String)(recoveredValue178), (java.lang.String[])(arg1));
                           boolean recoveredValue180 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue179));
                           return (java.util.Set)(recoveredValue2);
                        }
                     }
                  }
               } else {
                  java.security.cert.X509Certificate recoveredValue181 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
                  javax.security.auth.x500.X500Principal recoveredValue182 = ((java.security.cert.X509Certificate)(recoveredValue181)).getSubjectX500Principal();
                  java.lang.String recoveredValue183 = "GHV?\"9,";
                  java.lang.String recoveredValue184 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue183));
                  java.lang.String recoveredValue185 = ((javax.security.auth.x500.X500Principal)(recoveredValue182)).getName((java.lang.String)(recoveredValue184));
                  java.lang.String recoveredValue186 = recoveredValue185;
                  java.security.cert.X509Certificate recoveredValue187 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
                  java.math.BigInteger recoveredValue188 = ((java.security.cert.X509Certificate)(recoveredValue187)).getSerialNumber();
                  java.lang.String recoveredValue189 = ((java.math.BigInteger)(recoveredValue188)).toString();
                  java.lang.String recoveredValue190 = recoveredValue189;
                  java.lang.String recoveredValue191 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue186), (java.lang.String)(arg3));
                  java.lang.String recoveredValue192 = recoveredValue191;
                  java.lang.StringBuilder recoveredValue194 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue195 = "*";
                  java.lang.StringBuilder recoveredValue196 = ((java.lang.StringBuilder)(recoveredValue194)).append((java.lang.String)(recoveredValue195));
                  java.lang.StringBuilder recoveredValue197 = ((java.lang.StringBuilder)(recoveredValue196)).append((java.lang.String)(recoveredValue192));
                  java.lang.String recoveredValue198 = "*";
                  java.lang.StringBuilder recoveredValue199 = ((java.lang.StringBuilder)(recoveredValue197)).append((java.lang.String)(recoveredValue198));
                  java.lang.String recoveredValue200 = ((java.lang.StringBuilder)(recoveredValue199)).toString();
                  java.util.Set recoveredValue201 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue200), (java.lang.String[])(arg1));
                  boolean recoveredValue202 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue201));
                  if (recoveredValue190 == null) {
                     return (java.util.Set)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.sprrai recoveredValue203 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                     java.lang.String recoveredValue204 = ((com.spire.presentation.packages.sprrai)(recoveredValue203)).spr_u2550__u2022_();
                     if (recoveredValue204 == null) {
                        return (java.util.Set)(recoveredValue2);
                     } else {
                        java.lang.String recoveredValue205 = recoveredValue190;
                        com.spire.presentation.packages.sprrai recoveredValue206 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                        java.lang.String recoveredValue207 = ((com.spire.presentation.packages.sprrai)(recoveredValue206)).spr_u2550__u2022_();
                        java.lang.String recoveredValue208 = recoveredValue207;
                        java.lang.StringBuilder recoveredValue210 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue211 = "*";
                        java.lang.StringBuilder recoveredValue212 = ((java.lang.StringBuilder)(recoveredValue210)).insert((int)(0), (java.lang.String)(recoveredValue211));
                        java.lang.StringBuilder recoveredValue213 = ((java.lang.StringBuilder)(recoveredValue212)).append((java.lang.String)(recoveredValue205));
                        java.lang.String recoveredValue214 = "*";
                        java.lang.StringBuilder recoveredValue215 = ((java.lang.StringBuilder)(recoveredValue213)).append((java.lang.String)(recoveredValue214));
                        java.lang.String recoveredValue216 = ((java.lang.StringBuilder)(recoveredValue215)).toString();
                        java.util.Set recoveredValue217 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue208), (java.lang.String)(recoveredValue216), (java.lang.String[])(arg1));
                        boolean recoveredValue218 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue217));
                        return (java.util.Set)(recoveredValue2);
                     }
                  }
               }
            } else {
               java.security.cert.X509Certificate recoveredValue219 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
               if (recoveredValue219 == null) {
                  java.lang.String recoveredValue220 = "*";
                  java.util.Set recoveredValue221 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue220), (java.lang.String[])(arg1));
                  boolean recoveredValue222 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue221));
                  return (java.util.Set)(recoveredValue2);
               } else {
                  java.lang.Object recoveredValue223 = null;
                  java.lang.Object recoveredValue224 = null;
                  java.security.cert.X509Certificate recoveredValue225 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
                  if (recoveredValue225 == null) {
                     byte[] recoveredValue226 = ((java.security.cert.X509CertSelector)(arg0)).getSubjectAsBytes();
                     if (recoveredValue226 == null) {
                        java.lang.String recoveredValue227 = ((java.security.cert.X509CertSelector)(arg0)).getSubjectAsString();
                        java.lang.String recoveredValue228 = recoveredValue227;
                        java.lang.String recoveredValue229 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue228), (java.lang.String)(arg3));
                        java.lang.String recoveredValue230 = recoveredValue229;
                        java.lang.StringBuilder recoveredValue232 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue233 = "*";
                        java.lang.StringBuilder recoveredValue234 = ((java.lang.StringBuilder)(recoveredValue232)).append((java.lang.String)(recoveredValue233));
                        java.lang.StringBuilder recoveredValue235 = ((java.lang.StringBuilder)(recoveredValue234)).append((java.lang.String)(recoveredValue230));
                        java.lang.String recoveredValue236 = "*";
                        java.lang.StringBuilder recoveredValue237 = ((java.lang.StringBuilder)(recoveredValue235)).append((java.lang.String)(recoveredValue236));
                        java.lang.String recoveredValue238 = ((java.lang.StringBuilder)(recoveredValue237)).toString();
                        java.util.Set recoveredValue239 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue238), (java.lang.String[])(arg1));
                        boolean recoveredValue240 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue239));
                        if (recoveredValue224 == null) {
                           return (java.util.Set)(recoveredValue2);
                        } else {
                           com.spire.presentation.packages.sprrai recoveredValue241 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                           java.lang.String recoveredValue242 = ((com.spire.presentation.packages.sprrai)(recoveredValue241)).spr_u2550__u2022_();
                           if (recoveredValue242 == null) {
                              return (java.util.Set)(recoveredValue2);
                           } else {
                              java.lang.Object recoveredValue243 = recoveredValue224;
                              com.spire.presentation.packages.sprrai recoveredValue244 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                              java.lang.String recoveredValue245 = ((com.spire.presentation.packages.sprrai)(recoveredValue244)).spr_u2550__u2022_();
                              java.lang.String recoveredValue246 = recoveredValue245;
                              java.lang.StringBuilder recoveredValue248 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue249 = "*";
                              java.lang.StringBuilder recoveredValue250 = ((java.lang.StringBuilder)(recoveredValue248)).insert((int)(0), (java.lang.String)(recoveredValue249));
                              java.lang.StringBuilder recoveredValue251 = ((java.lang.StringBuilder)(recoveredValue250)).append((java.lang.String)((java.lang.String)(recoveredValue243)));
                              java.lang.String recoveredValue252 = "*";
                              java.lang.StringBuilder recoveredValue253 = ((java.lang.StringBuilder)(recoveredValue251)).append((java.lang.String)(recoveredValue252));
                              java.lang.String recoveredValue254 = ((java.lang.StringBuilder)(recoveredValue253)).toString();
                              java.util.Set recoveredValue255 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue246), (java.lang.String)(recoveredValue254), (java.lang.String[])(arg1));
                              boolean recoveredValue256 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue255));
                              return (java.util.Set)(recoveredValue2);
                           }
                        }
                     } else {
                        javax.security.auth.x500.X500Principal recoveredValue259 = new javax.security.auth.x500.X500Principal((byte[])((((java.security.cert.X509CertSelector)(arg0)).getSubjectAsBytes())));
                        java.lang.String recoveredValue260 = "xyi\u000e\u001d\b\u0013";
                        java.lang.String recoveredValue261 = com.spire.presentation.packages.sprjbr.spr_u2156__u201C_((java.lang.String)(recoveredValue260));
                        java.lang.String recoveredValue262 = ((javax.security.auth.x500.X500Principal)(recoveredValue259)).getName((java.lang.String)(recoveredValue261));
                        java.lang.String recoveredValue263 = recoveredValue262;
                        java.lang.String recoveredValue264 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue263), (java.lang.String)(arg3));
                        java.lang.String recoveredValue265 = recoveredValue264;
                        java.lang.StringBuilder recoveredValue267 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue268 = "*";
                        java.lang.StringBuilder recoveredValue269 = ((java.lang.StringBuilder)(recoveredValue267)).append((java.lang.String)(recoveredValue268));
                        java.lang.StringBuilder recoveredValue270 = ((java.lang.StringBuilder)(recoveredValue269)).append((java.lang.String)(recoveredValue265));
                        java.lang.String recoveredValue271 = "*";
                        java.lang.StringBuilder recoveredValue272 = ((java.lang.StringBuilder)(recoveredValue270)).append((java.lang.String)(recoveredValue271));
                        java.lang.String recoveredValue273 = ((java.lang.StringBuilder)(recoveredValue272)).toString();
                        java.util.Set recoveredValue274 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue273), (java.lang.String[])(arg1));
                        boolean recoveredValue275 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue274));
                        if (recoveredValue224 == null) {
                           return (java.util.Set)(recoveredValue2);
                        } else {
                           com.spire.presentation.packages.sprrai recoveredValue276 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                           java.lang.String recoveredValue277 = ((com.spire.presentation.packages.sprrai)(recoveredValue276)).spr_u2550__u2022_();
                           if (recoveredValue277 == null) {
                              return (java.util.Set)(recoveredValue2);
                           } else {
                              java.lang.Object recoveredValue278 = recoveredValue224;
                              com.spire.presentation.packages.sprrai recoveredValue279 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                              java.lang.String recoveredValue280 = ((com.spire.presentation.packages.sprrai)(recoveredValue279)).spr_u2550__u2022_();
                              java.lang.String recoveredValue281 = recoveredValue280;
                              java.lang.StringBuilder recoveredValue283 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue284 = "*";
                              java.lang.StringBuilder recoveredValue285 = ((java.lang.StringBuilder)(recoveredValue283)).insert((int)(0), (java.lang.String)(recoveredValue284));
                              java.lang.StringBuilder recoveredValue286 = ((java.lang.StringBuilder)(recoveredValue285)).append((java.lang.String)((java.lang.String)(recoveredValue278)));
                              java.lang.String recoveredValue287 = "*";
                              java.lang.StringBuilder recoveredValue288 = ((java.lang.StringBuilder)(recoveredValue286)).append((java.lang.String)(recoveredValue287));
                              java.lang.String recoveredValue289 = ((java.lang.StringBuilder)(recoveredValue288)).toString();
                              java.util.Set recoveredValue290 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue281), (java.lang.String)(recoveredValue289), (java.lang.String[])(arg1));
                              boolean recoveredValue291 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue290));
                              return (java.util.Set)(recoveredValue2);
                           }
                        }
                     }
                  } else {
                     java.security.cert.X509Certificate recoveredValue292 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
                     javax.security.auth.x500.X500Principal recoveredValue293 = ((java.security.cert.X509Certificate)(recoveredValue292)).getSubjectX500Principal();
                     java.lang.String recoveredValue294 = "GHV?\"9,";
                     java.lang.String recoveredValue295 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue294));
                     java.lang.String recoveredValue296 = ((javax.security.auth.x500.X500Principal)(recoveredValue293)).getName((java.lang.String)(recoveredValue295));
                     java.lang.String recoveredValue297 = recoveredValue296;
                     java.security.cert.X509Certificate recoveredValue298 = ((java.security.cert.X509CertSelector)(arg0)).getCertificate();
                     java.math.BigInteger recoveredValue299 = ((java.security.cert.X509Certificate)(recoveredValue298)).getSerialNumber();
                     java.lang.String recoveredValue300 = ((java.math.BigInteger)(recoveredValue299)).toString();
                     java.lang.String recoveredValue301 = recoveredValue300;
                     java.lang.String recoveredValue302 = this.spr_u2327__u201C_((java.lang.String)(recoveredValue297), (java.lang.String)(arg3));
                     java.lang.String recoveredValue303 = recoveredValue302;
                     java.lang.StringBuilder recoveredValue305 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue306 = "*";
                     java.lang.StringBuilder recoveredValue307 = ((java.lang.StringBuilder)(recoveredValue305)).append((java.lang.String)(recoveredValue306));
                     java.lang.StringBuilder recoveredValue308 = ((java.lang.StringBuilder)(recoveredValue307)).append((java.lang.String)(recoveredValue303));
                     java.lang.String recoveredValue309 = "*";
                     java.lang.StringBuilder recoveredValue310 = ((java.lang.StringBuilder)(recoveredValue308)).append((java.lang.String)(recoveredValue309));
                     java.lang.String recoveredValue311 = ((java.lang.StringBuilder)(recoveredValue310)).toString();
                     java.util.Set recoveredValue312 = this.spr_u322D__u20DF__u2030_((java.lang.String)(arg2), (java.lang.String)(recoveredValue311), (java.lang.String[])(arg1));
                     boolean recoveredValue313 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue312));
                     if (recoveredValue301 == null) {
                        return (java.util.Set)(recoveredValue2);
                     } else {
                        com.spire.presentation.packages.sprrai recoveredValue314 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                        java.lang.String recoveredValue315 = ((com.spire.presentation.packages.sprrai)(recoveredValue314)).spr_u2550__u2022_();
                        if (recoveredValue315 == null) {
                           return (java.util.Set)(recoveredValue2);
                        } else {
                           java.lang.String recoveredValue316 = recoveredValue301;
                           com.spire.presentation.packages.sprrai recoveredValue317 = ((com.spire.presentation.packages.sprquh)(this)).spr_u2026_;
                           java.lang.String recoveredValue318 = ((com.spire.presentation.packages.sprrai)(recoveredValue317)).spr_u2550__u2022_();
                           java.lang.String recoveredValue319 = recoveredValue318;
                           java.lang.StringBuilder recoveredValue321 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue322 = "*";
                           java.lang.StringBuilder recoveredValue323 = ((java.lang.StringBuilder)(recoveredValue321)).insert((int)(0), (java.lang.String)(recoveredValue322));
                           java.lang.StringBuilder recoveredValue324 = ((java.lang.StringBuilder)(recoveredValue323)).append((java.lang.String)(recoveredValue316));
                           java.lang.String recoveredValue325 = "*";
                           java.lang.StringBuilder recoveredValue326 = ((java.lang.StringBuilder)(recoveredValue324)).append((java.lang.String)(recoveredValue325));
                           java.lang.String recoveredValue327 = ((java.lang.StringBuilder)(recoveredValue326)).toString();
                           java.util.Set recoveredValue328 = this.spr_u322D__u20DF__u2030_((java.lang.String)(recoveredValue319), (java.lang.String)(recoveredValue327), (java.lang.String[])(arg1));
                           boolean recoveredValue329 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue328));
                           return (java.util.Set)(recoveredValue2);
                        }
                     }
                  }
               }
            }
         }
      } catch (java.io.IOException recoveredValue330) {
         java.security.cert.CertStoreException recoveredValue339 = new java.security.cert.CertStoreException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("pvvkez|a{.e|zmp}fg{i5}pbpmaag45"))))))))).append((java.lang.Object)(recoveredValue330))))).toString())));
         throw recoveredValue339;
      }
   }
}
