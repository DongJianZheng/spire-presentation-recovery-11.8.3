package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprkqe;
import com.spire.presentation.packages.sprlej;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprtji;
import com.spire.presentation.packages.spruyi;
import com.spire.presentation.packages.sprwvj;
import com.spire.presentation.packages.sprxqr;
import com.spire.presentation.packages.sprxzi;
import com.spire.presentation.packages.sprzyfa;
import java.security.KeyStore;
import java.security.NoSuchProviderException;
import java.util.Map;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.KeyStore.LoadStoreParameter;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprwdj extends KeyStoreSpi {
   private final sprrr spr_u203C_;
   private final Hashtable<String, sprlej> spr_u201D_ = new Hashtable<>();
   private static final String spr_u2031_ = "BC JKS store is read-only and only supports certificate entries";

   @Override
   public void engineSetKeyEntry(String s, byte[] abyte, Certificate[] acertificate) throws KeyStoreException {
      throw new KeyStoreException("BC JKS store is read-only and only supports certificate entries");
   }

   @Override
   public void engineLoad(LoadStoreParameter loadstoreparameter) throws IOException, NoSuchAlgorithmException, CertificateException {
      if (loadstoreparameter == null) {
         this.engineLoad(null, null);
      } else if (loadstoreparameter instanceof sprwvj) {
         sprwvj sprwvj = (sprwvj)loadstoreparameter;
         this.engineLoad(sprwvj.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */(), spruyi.spr_u2593__u233E_/* $VF was: spr▓⌾ */(loadstoreparameter));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0004\u007f\u0018*\u001b/\u0004-\u001f\u007f\r0\u0019\u007fL/\n-\n2L\u007f\u00049K+\u0012/\u000e\u007f")
               )
               .append(loadstoreparameter.getClass().getName())
               .toString()
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 3;
      int l1 = (3 ^ 5) << 3 ^ 1;
      int i2 = 5 << 4 ^ (2 ^ 5) << 1;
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

   @Override
   public Certificate engineGetCertificate(String s) {
      synchronized (this.spr_u201D_) {
         sprlej sprlej;
         return (sprlej = this.spr_u201D_.get(s)) != null ? sprlej.spr_u2031_ : null;
      }
   }

   @Override
   public boolean engineProbe(InputStream inputstream) throws IOException {
      DataInputStream datainputstream;
      int i = (inputstream instanceof DataInputStream ? (datainputstream = (DataInputStream)inputstream) : (datainputstream = new DataInputStream(inputstream)))
         .readInt();
      int j = datainputstream.readInt();
      return i == -17957139 && (j == 1 || j == 2);
   }

   @Override
   public void engineDeleteEntry(String s) throws KeyStoreException {
      throw new KeyStoreException("BC JKS store is read-only and only supports certificate entries");
   }

   @Override
   public void engineStore(OutputStream outputstream, char[] achar) throws IOException, NoSuchAlgorithmException, CertificateException {
      throw new IOException("BC JKS store is read-only and only supports certificate entries");
   }

   @Override
   public int engineSize() {
      return this.spr_u201D_.size();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void engineLoad(InputStream inputstream, char[] achar) throws IOException, NoSuchAlgorithmException, CertificateException {
      if (inputstream != null) {
         sprxzi sprxzix = this.spr_u2592__u233E_/* $VF was: spr▒⌾ */(inputstream, achar);
         synchronized (this.spr_u201D_) {
            try {
               DataInputStream datainputstream;
               DataInputStream datainputstream1 = datainputstream = new DataInputStream(sprxzix);
               int i = datainputstream1.readInt();
               int j = datainputstream1.readInt();
               if (i == -17957139) {
                  CertificateFactory certificatefactory = null;
                  Hashtable hashtable = null;
                  switch (j) {
                     case 1:

                        certificatefactory = this.spr_u215C__u233E_/* $VF was: spr⅜⌾ */(sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007Ej[f"));
                        datainputstream1 = datainputstream;
                        break;
                     case 2:
                        hashtable = new Hashtable();
                        datainputstream1 = datainputstream;
                        break;
                     default:
                        throw new IllegalStateException(
                           sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u00031\u000f<\bp\u0019?M4\u0004#\u000e5\u001f>M#\u0019?\u001f5M&\b\"\u001e9\u0002>")
                        );
                  }

                  int k = datainputstream1.readInt();

                  int l;
                  for (int i1 = l = 0; i1 < k; i1 = ++l) {
                     switch (datainputstream.readInt()) {
                        case 1:
                           throw new IOException("BC JKS store is read-only and only supports certificate entries");
                        case 2:

                           String s;
                           Date date;
                           label188: {
                              s = datainputstream.readUTF();
                              date = new Date(datainputstream.readLong());
                              if (j == 2) {
                                 String s1 = datainputstream.readUTF();
                                 if (hashtable.containsKey(s1)) {
                                    certificatefactory = (CertificateFactory)hashtable.get(s1);
                                    datainputstream1 = datainputstream;
                                    break label188;
                                 }

                                 certificatefactory = this.spr_u215C__u233E_/* $VF was: spr⅜⌾ */(s1);
                                 hashtable.put(s1, certificatefactory);
                              }

                              datainputstream1 = datainputstream;
                           }

                           byte[] abyte1 = new byte[datainputstream1.readInt()];
                           boolean flag = true;
                           byte[] abyte = abyte1;
                           datainputstream.readFully(abyte);
                           sprxzi sprxzix__local179_35 = new sprxzi(abyte, 0, abyte.length);

                           Certificate certificate;
                           try {
                              certificate = certificatefactory.generateCertificate(sprxzix__local179_35);
                              if (sprxzix__local179_35.available() != 0) {
                                 throw new IOException(
                                    sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                       "/\n,\u0018(\u0004-\u000f\u007f\u00021\b0\u0019-\u000e<\u001f\u007f\u0004-K,\u001f0\u0019:K+\n2\u001b:\u0019:\u000f\u007f\u001c6\u001f7"
                                    )
                                 );
                              }
                           } catch (Throwable throwable) {
                              sprxzix__local179_35.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
                              throw throwable;
                           }

                           sprxzix__local179_35.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
                           this.spr_u201D_.put(s, new sprlej(date, certificate));
                           break;
                        default:
                           throw new IllegalStateException(
                              sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018>\f2\u00015M$\u0002p\t9\u001e3\b\"\u0003p\b>\u0019\"\u0014p\u0019)\u001d5")
                           );
                     }
                  }
               }

               if (sprxzix.available() != 0) {
                  throw new IOException(
                     sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "/\n,\u0018(\u0004-\u000f\u007f\u00021\b0\u0019-\u000e<\u001f\u007f\u0004-K,\u001f0\u0019:K+\n2\u001b:\u0019:\u000f\u007f\u001c6\u001f7"
                     )
                  );
               }
            } catch (Throwable throwable1) {
               sprxzix.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
               throw throwable1;
            }

            sprxzix.spr_u2510__u232C_/* $VF was: spr┐⌬ */();
         }
      }
   }

   @Override
   public boolean engineIsCertificateEntry(String s) {
      synchronized (this.spr_u201D_) {
         return this.spr_u201D_.containsKey(s);
      }
   }

   @Override
   public boolean engineIsKeyEntry(String s) {
      return false;
   }

   @Override
   public boolean engineContainsAlias(String s) {
      if (s == null) {
         throw new NullPointerException(sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u00019\f#M&\f<\u00185M9\u001ep\u0003%\u0001<"));
      }

      synchronized (this.spr_u201D_) {
         return this.spr_u201D_.containsKey(s);
      }
   }

   public sprwdj(sprrr sprrr) {
      this.spr_u203C_ = sprrr;
   }

   @Override
   public Enumeration<String> engineAliases() {
      synchronized (this.spr_u201D_) {
         return this.spr_u201D_.keys();
      }
   }

   @Override
   public Key engineGetKey(String s, char[] achar) throws NoSuchAlgorithmException, UnrecoverableKeyException {
      return null;
   }

   @Override
   public void engineSetKeyEntry(String s, Key key, char[] achar, Certificate[] acertificate) throws KeyStoreException {
      throw new KeyStoreException("BC JKS store is read-only and only supports certificate entries");
   }

   @Override
   public Date engineGetCreationDate(String s) {
      synchronized (this.spr_u201D_) {
         sprlej sprlej;
         return (sprlej = this.spr_u201D_.get(s)) != null ? sprlej.spr_u201D_ : null;
      }
   }

   @Override
   public String engineGetCertificateAlias(Certificate certificate) {
      synchronized (this.spr_u201D_) {
         Iterator iterator = this.spr_u201D_.entrySet().iterator();

         while (iterator.hasNext()) {
            Entry entry;
            if (((sprlej)(entry = (Entry)iterator.next()).getValue()).spr_u2031_.equals(certificate)) {
               return (String)entry.getKey();
            }
         }

         return null;
      }
   }

   @Override
   public void engineSetCertificateEntry(String s, Certificate certificate) throws KeyStoreException {
      throw new KeyStoreException("BC JKS store is read-only and only supports certificate entries");
   }

   @Override
   public Certificate[] engineGetCertificateChain(String s) {
      return null;
   }

   private /* synthetic */ CertificateFactory spr_u215C__u233E_(String arg0) throws CertificateException {
        if (this.spr_u203C_ == null) {
            return CertificateFactory.getInstance(arg0);
        }
        try {
            return this.spr_u203C_.spr_u2587_(arg0);
        }
        catch (NoSuchProviderException noSuchProviderException) {
            throw new CertificateException(noSuchProviderException.toString());
        }
    }

   private com.spire.presentation.packages.sprxzi spr_u2592__u233E_(java.io.InputStream arg0, char[] arg1) throws java.io.IOException {
      java.lang.String recoveredValue0 = "SHA-1";
      com.spire.presentation.packages.sprgf recoveredValue1 = com.spire.presentation.packages.sprtji.spr_u257B__u2022_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprgf recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = com.spire.presentation.packages.sprkqe.spr_u203C__u201D_((java.io.InputStream)(arg0));
      byte[] recoveredValue4 = recoveredValue3;
      if (!(arg1 == null)) {
         this.spr_u2533__u233E_((com.spire.presentation.packages.sprgf)(recoveredValue2), (char[])(arg1));
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = ((com.spire.presentation.packages.sprgf)(recoveredValue2)).spr_u2522__uFEFF__u2014_();
         int recoveredValue7 = (recoveredValue5 - recoveredValue6);
         ((com.spire.presentation.packages.sprgf)(recoveredValue2)).spr_u2449_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue7));
         int recoveredValue8 = ((com.spire.presentation.packages.sprgf)(recoveredValue2)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue9 = new byte[recoveredValue8];
         byte[] recoveredValue10 = recoveredValue9;
         int recoveredValue11 = ((com.spire.presentation.packages.sprgf)(recoveredValue2)).spr_u257E_((byte[])(recoveredValue9), (int)(0));
         int recoveredValue12 = recoveredValue10.length;
         byte[] recoveredValue13 = new byte[recoveredValue12];
         byte[] recoveredValue14 = recoveredValue13;
         int recoveredValue15 = recoveredValue4.length;
         int recoveredValue16 = recoveredValue10.length;
         int recoveredValue17 = (recoveredValue15 - recoveredValue16);
         int recoveredValue18 = recoveredValue10.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue17), (java.lang.Object)(recoveredValue14), (int)(0), (int)(recoveredValue18));
         boolean recoveredValue19 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue10), (byte[])(recoveredValue14));
         if (!((recoveredValue19 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue4), (byte)((byte)(0)));
            java.io.IOException recoveredValue23 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprxqr.spr_u2156__u201C_((java.lang.String)((" \f#\u001e'\u0002\"\tp\u0004>\u000e?\u001f\"\b3\u0019p\u0002\"M#\u0019?\u001f5M$\f=\u001d5\u001f5\tp\u001a9\u00198"))))));
            throw recoveredValue23;
         }
         com.spire.presentation.packages.sprxzi recoveredValue28 = new com.spire.presentation.packages.sprxzi((byte[])(recoveredValue4), (int)(0), (int)((((recoveredValue4.length) - (recoveredValue10.length)))));
         return (com.spire.presentation.packages.sprxzi)(recoveredValue28);
      }
      com.spire.presentation.packages.sprxzi recoveredValue33 = new com.spire.presentation.packages.sprxzi((byte[])(recoveredValue4), (int)(0), (int)((((recoveredValue4.length) - (((com.spire.presentation.packages.sprgf)(recoveredValue2)).spr_u2522__uFEFF__u2014_())))));
      return (com.spire.presentation.packages.sprxzi)(recoveredValue33);
   }

   private void spr_u2533__u233E_(com.spire.presentation.packages.sprgf arg0, char[] arg1) throws java.io.IOException {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg1.length;
         if (recoveredValue2 >= recoveredValue4) {
            java.lang.String recoveredValue5 = " 9\n8\u0019)M\u0011\u001d8\u001f?\t9\u00195";
            java.lang.String recoveredValue6 = com.spire.presentation.packages.sprxqr.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
            byte[] recoveredValue7 = com.spire.presentation.packages.sprkoe.spr_u215D__u201D_((java.lang.String)(recoveredValue6));
            ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(recoveredValue7), (int)(0), (int)(16));
            return;
         } else {
            char recoveredValue8 = arg1[recoveredValue1];
            int recoveredValue9 = (recoveredValue8 >> 8);
            byte recoveredValue10 = (byte)(recoveredValue9);
            ((com.spire.presentation.packages.sprgf)(arg0)).spr_u244A_((byte)(recoveredValue10));
            int recoveredValue11 = recoveredValue1 + (1);
            char recoveredValue12 = arg1[recoveredValue1];
            byte recoveredValue13 = (byte)(recoveredValue12);
            ((com.spire.presentation.packages.sprgf)(arg0)).spr_u244A_((byte)(recoveredValue13));
            int recoveredValue14 = (int)(recoveredValue11);
            int recoveredValue15 = (int)(recoveredValue11);
            recoveredValue1 = recoveredValue14;
            recoveredValue2 = recoveredValue15;
            continue looprecoveredValue3;
         }
      }
   }
}
