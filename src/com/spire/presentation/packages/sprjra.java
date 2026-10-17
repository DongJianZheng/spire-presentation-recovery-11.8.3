package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sprjra {
   private static Hashtable spr_u203C_ = new Hashtable();
   private static Hashtable spr_u201D_ = new Hashtable();
   private static Set spr_u2031_ = new HashSet();

   public static sprnla spr_u25A9__u201C_/* $VF was: spr▩“ */(String s, String s1, Provider provider) throws NoSuchAlgorithmException {
      s1 = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s1);

      String s2;
      for (Provider provider1 = provider;
         (
               s2 = provider1.getProperty(
                  new StringBuilder().insert(0, sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("3m\u0015/3m\u001b`\u0001/")).append(s).append(".").append(s1).toString()
               )
            )
            != null;
         provider1 = provider
      ) {
         s1 = s2;
      }

      String s3;
      if ((s3 = provider.getProperty(new StringBuilder().insert(0, s).append(".").append(s1).toString())) != null) {
         try {
            Class oclass;
            ClassLoader classloader;
            if ((classloader = provider.getClass().getClassLoader()) != null) {
               oclass = classloader.loadClass(s3);
            } else {
               oclass = Class.forName(s3);
            }

            return new sprnla(oclass.newInstance(), provider);
         } catch (ClassNotFoundException classnotfoundexception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("0s6p#v%w<?"))
                  .append(s1)
                  .append(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u001boRq\u0000n\u0004h\u0016d\u0000!"))
                  .append(provider.getName())
                  .append(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("?3j%??pq|=~\"lq="))
                  .append(s3)
                  .append(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P!\u0014n\u0007o\u0016 "))
                  .toString()
            );
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("0s6p#v%w<?"))
                  .append(s1)
                  .append(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u001boRq\u0000n\u0004h\u0016d\u0000!"))
                  .append(provider.getName())
                  .append(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("q}$kq|=~\"lq="))
                  .append(s3)
                  .append(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#Rh\u001c`\u0011b\u0017r\u0001h\u0010m\u0017 "))
                  .toString()
            );
         }
      } else {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("|0q?p%?7v?{qv<o=z<z?k0k8p??"))
               .append(s1)
               .append(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rg\u001dsRq\u0000n\u0004h\u0016d\u0000!"))
               .append(provider.getName())
               .toString()
         );
      }
   }

   public static sprnla spr_u2517__u201C_/* $VF was: spr┗“ */(String s, String s1) throws NoSuchAlgorithmException {
      Provider[] aprovider = Security.getProviders();

      int i;
      for (int j = i = 0; j != aprovider.length; j = ++i) {
         sprnla sprnla;
         if ((sprnla = spr_u25A9__u201C_/* $VF was: spr▩“ */(s, sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s1), aprovider[i])) != null) {
            return sprnla;
         }

         try {
            sprnla = spr_u25A9__u201C_/* $VF was: spr▩“ */(s, s1, aprovider[i]);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      throw new NoSuchAlgorithmException(new StringBuilder().insert(0, sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("|0q?p%?7v?{qv<o=z<z?k0k8p??")).append(s1).toString());
   }

   public static byte[] spr_u2583__u2019_/* $VF was: spr▃’ */(sprtzd sprtzd, String s, String s1, PrivateKey privatekey, SecureRandom securerandom, spra spra) throws IOException, NoSuchProviderException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
      if (sprtzd == null) {
         throw new IllegalStateException(
            sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cnRr\u001bf\u001c`\u0006t\u0000dR`\u001ef\u001ds\u001bu\u001alRr\u0002d\u0011h\u0014h\u0017e")
         );
      }

      Signature signature = spr_u2102__u201C_/* $VF was: sprℂ“ */(s, s1);
      Signature signature1;
      if (securerandom != null) {
         signature1 = signature;
         signature.initSign(privatekey, securerandom);
      } else {
         signature1 = signature;
         signature.initSign(privatekey);
      }

      signature1.update(spra.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      return signature.sign();
   }

   public static sprtzd spr_u2591__u201C_/* $VF was: spr░“ */(String s) {
      s = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      return spr_u203C_.containsKey(s) ? (sprtzd)spr_u203C_.get(s) : new sprtzd(s);
   }

   public static Signature spr_u2102__u201C_/* $VF was: sprℂ“ */(String s, String s1) throws NoSuchProviderException, NoSuchAlgorithmException {
      return s1 != null ? Signature.getInstance(s, s1) : Signature.getInstance(s);
   }

   public static sprije spr_u2447__u201C_/* $VF was: spr⑇“ */(sprtzd sprtzd, String s) {
      if (spr_u2031_.contains(sprtzd)) {
         return new sprije(sprtzd);
      }

      s = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      return spr_u201D_.containsKey(s) ? new sprije(sprtzd, (spra)spr_u201D_.get(s)) : new sprije(sprtzd, sprume.spr_u201D_);
   }

   public static Iterator spr_u253E__u201C_/* $VF was: spr┾“ */() {
      Enumeration enumeration = spr_u203C_.keys();
      ArrayList arraylist = new ArrayList();
      Enumeration enumeration1 = enumeration;

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         arraylist.add(enumeration.nextElement());
      }

      return arraylist.iterator();
   }

   public static Signature spr_u215E__u2019_/* $VF was: spr⅞’ */(String s) throws NoSuchAlgorithmException {
      return Signature.getInstance(s);
   }

   public static Provider spr_u252C__u201C_/* $VF was: spr┬“ */(String s) throws NoSuchProviderException {
      Provider provider;
      if ((provider = Security.getProvider(s)) == null) {
         throw new NoSuchProviderException(
            new StringBuilder()
               .insert(0, sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("O#p'v5z#?"))
               .append(s)
               .append(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ro\u001duRg\u001dt\u001ce"))
               .toString()
         );
      } else {
         return provider;
      }
   }

   public static byte[] spr_u2579__u201C_/* $VF was: spr╹“ */(sprtzd sprtzd, String s, PrivateKey privatekey, SecureRandom securerandom, spra spra) throws IOException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
      if (sprtzd == null) {
         throw new IllegalStateException(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("?pql8x?~%j#zq~=x>m8k9rql!z2v7v4{"));
      }

      Signature signature = spr_u215E__u2019_/* $VF was: spr⅞’ */(s);
      Signature signature1;
      if (securerandom != null) {
         signature1 = signature;
         signature.initSign(privatekey, securerandom);
      } else {
         signature1 = signature;
         signature.initSign(privatekey);
      }

      signature1.update(spra.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      return signature.sign();
   }

   public static sprfjb spr_u215C__u201C_/* $VF was: spr⅜“ */(X500Principal x500principal) {
      try {
         return new sprfjb(x500principal.getEncoded());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011`\u001co\u001duRb\u001do\u0004d\u0000uRq\u0000h\u001cb\u001bq\u0013m"));
      }
   }

   static {
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c[cH\u0018K\u0019M\u0002^\u0014Q\u0012M\bO\u0005V\u001eQ"), sprm.spr_u2476_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("?E@V;U:S!@"), sprm.spr_u2476_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c[dH\u0018K\u0019M\u0002^\u0014Q\u0012M\bO\u0005V\u001eQ"), sprm.spr_u2030_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("?EGV;U:S!@"), sprm.spr_u2030_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^`H\u0018K\u0019M\u0002^\u0014Q\u0012M\bO\u0005V\u001eQ"), sprm.spr_u233E_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@CV;U:S!@"), sprm.spr_u233E_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^c-eH\u0018K\u0019M\u0002^\u0014Q\u0012M\bO\u0005V\u001eQ"), sprm.spr_u2326_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@@3FV;U:S!@"), sprm.spr_u2326_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^c*gH\u0018K\u0019M\u0002^\u0014Q\u0012M\bO\u0005V\u001eQ"), sprm.spr_u2506_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@@4DV;U:S!@"), sprm.spr_u2506_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^b'eH\u0018K\u0019M\u0002^\u0014Q\u0012M\bO\u0005V\u001eQ"), sprm.spr_u2506__uFEFF__u2014_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@A9FV;U:S!@"), sprm.spr_u2506__uFEFF__u2014_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^d.cH\u0018K\u0019M\u0002^\u0014Q\u0012M\bO\u0005V\u001eQ"), sprm.spr_u2122_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@G0@V;U:S!@"), sprm.spr_u2122_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002W\u0010.\u0006V\u0005W\u0003L\u0010^\u001f[\u001cX\u0017."), sprm.spr_u2247_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!I33@5%H&I R3@<E?F40"), sprm.spr_u2247_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002W\u0010-d)\u0006V\u0005W\u0003L\u0010^\u001f[\u001cX\u0017."), sprm.spr_u2247_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!I32J5%H&I R3@<E?F40"), sprm.spr_u2247_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002W\u0010*`-\u0006V\u0005W\u0003L\u0010^\u001f[\u001cX\u0017."), sprm.spr_u2247_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" H\"D?EC7BV;U:S!@7O1S+Q&H=O"), spryk.spr_u203C_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V\u0001Z\u001c[`)aH\u0018K\u0019M\u0002^"), spryk.spr_u203C_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" H\"D?EC3JV;U:S!@7O1S+Q&H=O"), spryk.spr_u2042_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V\u0001Z\u001c[`-iH\u0018K\u0019M\u0002^"), spryk.spr_u2042_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" H\"D?E@4DV;U:S!@7O1S+Q&H=O"), spryk.spr_uFE34_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V\u0001Z\u001c[c*gH\u0018K\u0019M\u0002^"), spryk.spr_uFE34_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@CV;U:E!@"), sprtk.spr_u2021_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0002^\u0006V\u0005W\u0002W\u0010."), sprtk.spr_u2021_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@@3FV;U:E!@"), sprdg.spr_u2031_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^c*gH\u0018K\u0019[\u0002^"), sprdg.spr_u2026_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@A9FV;U:E!@"), sprdg.spr_u232C_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^d.cH\u0018K\u0019[\u0002^"), sprdg.spr_u2023_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@CV;U:D1E!@"), sprtk.spr_u2031_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0012[\u0002^\u0006V\u0005W\u0002W\u0010."), sprtk.spr_u2031_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@@3FV;U:D1E!@"), sprtk.spr_u2242_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^c*gH\u0018K\u0019Z\u0012[\u0002^"), sprtk.spr_u2018_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:@A9FV;U:D1E!@"), sprtk.spr_u21C6_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0019^d.cH\u0018K\u0019Z\u0012[\u0002^"), sprtk.spr_u250B_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5N!UA5C0%H&I5N!UA5C1"), sprji.spr_uFE3C_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u001eL\u0005,e.`H\u0018K\u0019X\u001eL\u0005,e.a2h+"), sprji.spr_uFE3C_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5N!UA5C0%H&I7B5N!UA5C1"), sprji.spr_u00A7_);
      spr_u203C_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u001eL\u0005,e.`H\u0018K\u0019Z\u0012X\u001eL\u0005,e.a2c/a."), sprji.spr_u00A7_);
      spr_u203C_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F=R&2F0CV;U:F=R&2F0B,@1B0"), sprji.spr_u00A7_);
      spr_u2031_.add(sprtk.spr_u2031_);
      spr_u2031_.add(sprtk.spr_u2242_);
      spr_u2031_.add(sprtk.spr_u2018_);
      spr_u2031_.add(sprtk.spr_u21C6_);
      spr_u2031_.add(sprtk.spr_u250B_);
      spr_u2031_.add(sprtk.spr_u2021_);
      spr_u2031_.add(sprdg.spr_u2031_);
      spr_u2031_.add(sprdg.spr_u2026_);
      spr_u2031_.add(sprdg.spr_u232C_);
      spr_u2031_.add(sprdg.spr_u2023_);
      spr_u2031_.add(sprji.spr_uFE3C_);
      spr_u2031_.add(sprji.spr_u00A7_);
      sprije sprije = new sprije(sprdh.spr_u00A9_, sprume.spr_u201D_);
      spr_u201D_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002W\u0010.\u0006V\u0005W\u0003L\u0010^\u001f[\u001cX\u0017."), spr_u2153__u201C_/* $VF was: spr⅓“ */(sprije, 20));
      sprije sprijex = new sprije(sprdg.spr_uFE34_, sprume.spr_u201D_);
      spr_u201D_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!I33@5%H&I R3@<E?F40"), spr_u2153__u201C_/* $VF was: spr⅓“ */(sprijex, 28));
      sprije sprijexx = new sprije(sprdg.spr_u201C_, sprume.spr_u201D_);
      spr_u201D_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002W\u0010-d)\u0006V\u0005W\u0003L\u0010^\u001f[\u001cX\u0017."), spr_u2153__u201C_/* $VF was: spr⅓“ */(sprijexx, 32));
      sprije sprijexxx = new sprije(sprdg.spr_u00B6_, sprume.spr_u201D_);
      spr_u201D_.put(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!I32J5%H&I R3@<E?F40"), spr_u2153__u201C_/* $VF was: spr⅓“ */(sprijexxx, 48));
      sprije sprijexxxx = new sprije(sprdg.spr_u2122_, sprume.spr_u201D_);
      spr_u201D_.put(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002W\u0010*`-\u0006V\u0005W\u0003L\u0010^\u001f[\u001cX\u0017."), spr_u2153__u201C_/* $VF was: spr⅓“ */(sprijexxxx, 64));
   }

   private static sprqhe spr_u2153__u201C_(sprije arg0, int arg1) {
      return new sprqhe(arg0, new sprije(sprm.spr_u2521_, arg0), new sprooe((long)arg1), new sprooe(1L));
   }
}
