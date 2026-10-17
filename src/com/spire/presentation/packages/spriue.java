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

public class spriue {
   private static Hashtable spr_u203C_ = new Hashtable();
   private static Set spr_u201D_ = new HashSet();
   private static Hashtable spr_u2031_ = new Hashtable();

   public static Signature spr_u215E__u2019_/* $VF was: spr⅞’ */(String s) throws NoSuchAlgorithmException {
      return Signature.getInstance(s);
   }

   public static byte[] spr_u250D__u222C_/* $VF was: spr┍∬ */(sprlem sprlem, String s, String s1, PrivateKey privatekey, SecureRandom securerandom, sprco sprco) throws IOException, NoSuchProviderException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
      if (sprlem == null) {
         throw new IllegalStateException(
            sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u0014n\b'\u001c \u001a:\u000e<\u001en\u001a\"\u001c!\t'\u000f&\u0016n\b>\u001e-\u0012(\u0012+\u001f")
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

      signature1.update(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      return signature.sign();
   }

   public static Provider spr_u252C__u201C_/* $VF was: spr┬“ */(String s) throws NoSuchProviderException {
      Provider provider;
      if ((provider = Security.getProvider(s)) == null) {
         throw new NoSuchProviderException(
            new StringBuilder()
               .insert(0, sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\n\\\u000eZ\u001cV\n\u0013"))
               .append(s)
               .append(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0015!\u000fn\u001d!\u000e \u001f"))
               .toString()
         );
      } else {
         return provider;
      }
   }

   public static byte[] spr_u2553__u222C_/* $VF was: spr╓∬ */(sprlem sprlem, String s, PrivateKey privatekey, SecureRandom securerandom, sprco sprco) throws IOException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
      if (sprlem == null) {
         throw new IllegalStateException(
            sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\\X@\u0011T\u0016R\fF\nVXR\u0014T\u0017A\u0011G\u0010^X@\bV\u001bZ\u001eZ\u001dW")
         );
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

      signature1.update(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      return signature.sign();
   }

   public static sprque spr_u2517__u201C_/* $VF was: spr┗“ */(String s, String s1) throws NoSuchAlgorithmException {
      Provider[] aprovider = Security.getProviders();

      int i;
      for (int j = i = 0; j != aprovider.length; j = ++i) {
         sprque sprque;
         if ((sprque = spr_u25A9__u201C_/* $VF was: spr▩“ */(s, sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s1), aprovider[i])) != null) {
            return sprque;
         }

         try {
            sprque = spr_u25A9__u201C_/* $VF was: spr▩“ */(s, s1, aprovider[i]);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      throw new NoSuchAlgorithmException(
         new StringBuilder()
            .insert(0, sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018/\u0015 \u0014:[(\u0012 \u001fn\u0012#\u000b\"\u001e#\u001e \u000f/\u000f'\u0014 ["))
            .append(s1)
            .toString()
      );
   }

   public static Signature spr_u2102__u201C_/* $VF was: sprℂ“ */(String s, String s1) throws NoSuchProviderException, NoSuchAlgorithmException {
      return s1 != null ? Signature.getInstance(s, s1) : Signature.getInstance(s);
   }

   public static sprddm spr_u2508__u222C_/* $VF was: spr┈∬ */(sprlem sprlem, String s) {
      if (spr_u201D_.contains(sprlem)) {
         return new sprddm(sprlem);
      }

      s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      return spr_u203C_.containsKey(s) ? new sprddm(sprlem, (sprco)spr_u203C_.get(s)) : new sprddm(sprlem, sprpen.spr_u2031_);
   }

   public static sprque spr_u25A9__u201C_/* $VF was: spr▩“ */(String s, String s1, Provider provider) throws NoSuchAlgorithmException {
      s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s1);

      String s2;
      for (Provider provider1 = provider;
         (
               s2 = provider1.getProperty(
                  new StringBuilder()
                     .insert(0, sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("9_\u001f\u001d9_\u0011R\u000b\u001d"))
                     .append(s)
                     .append(".")
                     .append(s1)
                     .toString()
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

            return new sprque(oclass.newInstance(), provider);
         } catch (ClassNotFoundException classnotfoundexception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0017)\u0014<\u0012:\u0013#["))
                  .append(s1)
                  .append(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0011]XC\n\\\u000eZ\u001cV\n\u0013"))
                  .append(provider.getName())
                  .append(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[,\u000e:[ \u0014n\u0018\"\u001a=\bnY"))
                  .append(s3)
                  .append(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0013\u001e\\\r]\u001c\u0012"))
                  .toString()
            );
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0017)\u0014<\u0012:\u0013#["))
                  .append(s1)
                  .append(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0011]XC\n\\\u000eZ\u001cV\n\u0013"))
                  .append(provider.getName())
                  .append(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0019;\u000fn\u0018\"\u001a=\bnY"))
                  .append(s3)
                  .append(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011XZ\u0016R\u001bP\u001d@\u000bZ\u001a_\u001d\u0012"))
                  .toString()
            );
         }
      } else {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018/\u0015 \u0014:[(\u0012 \u001fn\u0012#\u000b\"\u001e#\u001e \u000f/\u000f'\u0014 ["))
               .append(s1)
               .append(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("XU\u0017AXC\n\\\u000eZ\u001cV\n\u0013"))
               .append(provider.getName())
               .toString()
         );
      }
   }

   public static sprlem spr_u2591__u201C_/* $VF was: spr░“ */(String s) {
      s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      return spr_u2031_.containsKey(s) ? (sprlem)spr_u2031_.get(s) : new sprlem(s);
   }

   public static Iterator spr_u253E__u201C_/* $VF was: spr┾“ */() {
      Enumeration enumeration = spr_u2031_.keys();
      ArrayList arraylist = new ArrayList();
      Enumeration enumeration1 = enumeration;

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         arraylist.add(enumeration.nextElement());
      }

      return arraylist.iterator();
   }

   public static sprdzh spr_u215C__u201C_/* $VF was: spr⅜“ */(X500Principal x500principal) {
      try {
         return new sprdzh(x500principal.getEncoded());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u001a \u0015!\u000fn\u0018!\u00158\u001e<\u000fn\u000b<\u0012 \u0018'\u000b/\u0017")
         );
      }
   }

   static {
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("5wJd1g0a+r=};a!c,z7}"), sprdl.spr_u2518_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003?|,\u0007/\u0006)\u001d:"), sprdl.spr_u2518_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("5wMd1g0a+r=};a!c,z7}"), sprdl.spr_u2514_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003?{,\u0007/\u0006)\u001d:"), sprdl.spr_u2514_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rId1g0a+r=};a!c,z7}"), sprdl.spr_u2538_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:\u007f,\u0007/\u0006)\u001d:"), sprdl.spr_u2538_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rJ\u0001Ld1g0a+r=};a!c,z7}"), sprdl.spr_u246B_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:|Iz,\u0007/\u0006)\u001d:"), sprdl.spr_u246B_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rJ\u0006Nd1g0a+r=};a!c,z7}"), sprdl.spr_u2522_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:|Nx,\u0007/\u0006)\u001d:"), sprdl.spr_u2522_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rK\u000bLd1g0a+r=};a!c,z7}"), sprdl.spr_u2516_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:}Cz,\u0007/\u0006)\u001d:"), sprdl.spr_u2516_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rM\u0002Jd1g0a+r=};a!c,z7}"), sprdl.spr_u2339_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:{J|,\u0007/\u0006)\u001d:"), sprdl.spr_u2339_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("+{9\u0002/z,{*`9r6w5t>\u0002"), sprdl.spr_u2545_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d3\u000fI|O\u00192\u001a3\u001c(\u000f:\u0000?\u0003<\bJ"), sprdl.spr_u2545_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("+{9\u0001M\u0005/z,{*`9r6w5t>\u0002"), sprdl.spr_u2545_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d3\u000fHvO\u00192\u001a3\u001c(\u000f:\u0000?\u0003<\bJ"), sprdl.spr_u2545_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("+{9\u0006I\u0001/z,{*`9r6w5t>\u0002"), sprdl.spr_u2545_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c2\u001e>\u0003?\u007fM~,\u0007/\u0006)\u001d:\u000b5\r)\u0017+\u001a2\u00015"), spris.spr_u232C_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("*z(v5wI\u0005Hd1g0a+r"), spris.spr_u232C_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c2\u001e>\u0003?\u007fIv,\u0007/\u0006)\u001d:\u000b5\r)\u0017+\u001a2\u00015"), spris.spr_u00A9_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("*z(v5wI\u0001@d1g0a+r"), spris.spr_u00A9_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c2\u001e>\u0003?|Nx,\u0007/\u0006)\u001d:\u000b5\r)\u0017+\u001a2\u00015"), spris.spr_u00B6_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("*z(v5wJ\u0006Nd1g0a+r"), spris.spr_u00B6_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:\u007f,\u0007/\u0006?\u001d:"), sprbr.spr_u250C_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("w+r/z,{+{9\u0002"), sprbr.spr_u250C_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:|Iz,\u0007/\u0006?\u001d:"), sprwr.spr_u2046_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rJ\u0006Nd1g0w+r"), sprwr.spr_u2042_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:}Cz,\u0007/\u0006?\u001d:"), sprwr.spr_u232E_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rM\u0002Jd1g0w+r"), sprwr.spr_u250A_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:\u007f,\u0007/\u0006>\r?\u001d:"), sprbr.spr_u21A1_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("v;w+r/z,{+{9\u0002"), sprbr.spr_u21A1_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:|Iz,\u0007/\u0006>\r?\u001d:"), sprbr.spr_u2506_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rJ\u0006Nd1g0v;w+r"), sprbr.spr_u2046_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0006:}Cz,\u0007/\u0006>\r?\u001d:"), sprbr.spr_u2122_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("`0rM\u0002Jd1g0v;w+r"), sprbr.spr_u232D_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t4\u001d/}O\u007fJ\u00192\u001a3\t4\u001d/}O\u007fK"), sprqo.spr_u2122_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("t7`,\u0000L\u0002Id1g0t7`,\u0000L\u0002H\u001eA\u0007"), sprqo.spr_u2122_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t4\u001d/}O\u007fJ\u00192\u001a3\u000b8\t4\u001d/}O\u007fK"), sprqo.spr_uFE3B_);
      spr_u2031_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("t7`,\u0000L\u0002Id1g0v;t7`,\u0000L\u0002H\u001eJ\u0003H\u0002"), sprqo.spr_uFE3B_);
      spr_u2031_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0001(\u001aHzJ\u007f,\u0007/\u0006<\u0001(\u001aHzJ~V|K~J"), sprqo.spr_uFE3B_);
      spr_u201D_.add(sprbr.spr_u21A1_);
      spr_u201D_.add(sprbr.spr_u2506_);
      spr_u201D_.add(sprbr.spr_u2046_);
      spr_u201D_.add(sprbr.spr_u2122_);
      spr_u201D_.add(sprbr.spr_u232D_);
      spr_u201D_.add(sprbr.spr_u250C_);
      spr_u201D_.add(sprgt.spr_u00AE_);
      spr_u201D_.add(sprwr.spr_u2046_);
      spr_u201D_.add(sprwr.spr_u2042_);
      spr_u201D_.add(sprwr.spr_u232E_);
      spr_u201D_.add(sprwr.spr_u250A_);
      spr_u201D_.add(sprqo.spr_u2122_);
      spr_u201D_.add(sprqo.spr_uFE3B_);
      sprddm sprddm = new sprddm(sprgt.spr_u2020_, sprpen.spr_u2031_);
      spr_u203C_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("+{9\u0002/z,{*`9r6w5t>\u0002"), spr_u215B__u222C_/* $VF was: spr⅛∬ */(sprddm, 20));
      sprddm sprddmx = new sprddm(sprwr.spr_u2243_, sprpen.spr_u2031_);
      spr_u203C_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d3\u000fI|O\u00192\u001a3\u001c(\u000f:\u0000?\u0003<\bJ"), spr_u215B__u222C_/* $VF was: spr⅛∬ */(sprddmx, 28));
      sprddm sprddmxx = new sprddm(sprwr.spr_u233B_, sprpen.spr_u2031_);
      spr_u203C_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("+{9\u0001M\u0005/z,{*`9r6w5t>\u0002"), spr_u215B__u222C_/* $VF was: spr⅛∬ */(sprddmxx, 32));
      sprddm sprddmxxx = new sprddm(sprwr.spr_u00B6_, sprpen.spr_u2031_);
      spr_u203C_.put(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d3\u000fHvO\u00192\u001a3\u001c(\u000f:\u0000?\u0003<\bJ"), spr_u215B__u222C_/* $VF was: spr⅛∬ */(sprddmxxx, 48));
      sprddm sprddmxxxx = new sprddm(sprwr.spr_u2013_, sprpen.spr_u2031_);
      spr_u203C_.put(sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */("+{9\u0006I\u0001/z,{*`9r6w5t>\u0002"), spr_u215B__u222C_/* $VF was: spr⅛∬ */(sprddmxxxx, 64));
   }

   private static sprrsm spr_u215B__u222C_(sprddm arg0, int arg1) {
      return new sprrsm(arg0, new sprddm(sprdl.spr_u21C6_, arg0), new sprktm((long)arg1), new sprktm(1L));
   }
}
