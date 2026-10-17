package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbdd;
import com.spire.presentation.packages.sprbyca;
import com.spire.presentation.packages.sprced;
import com.spire.presentation.packages.sprdxb;
import com.spire.presentation.packages.sprhc;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprlid;
import com.spire.presentation.packages.sprokp;
import com.spire.presentation.packages.sprsyo;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import com.spire.presentation.packages.spruva;
import com.spire.presentation.packages.sprxsb;
import com.spire.presentation.packages.sprzhd;
import com.spire.presentation.packages.sprzra;
import java.io.ByteArrayInputStream;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class spruec extends KeyStoreSpi implements sprhc {
   private static final String spr_u203B_ = "PBEWithSHAAnd3-KeyTripleDES-CBC";
   public static final int spr_u00A7_ = 0;
   public static final int spr_u2046_ = 1;
   public static final int spr_u2122_ = 2;
   private static final int spr_u2021_ = 2;
   private static final String spr_u2022_ = "PBEWithSHAAndTwofish-CBC";
   public static final int spr_u00AE_ = 2;
   private static final int spr_u00A9_ = 20;
   public int spr_u2019_;
   public static final int spr_u00B6_ = 0;
   private static final int spr_u201C_ = 1024;
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 1;
   private static final int spr_u2026_ = 20;
   public static final int spr_u203C_ = 4;
   public Hashtable spr_u201D_ = new Hashtable();
   public SecureRandom spr_u2031_ = new SecureRandom();

   @Override
   public Key engineGetKey(String s, char[] achar) throws NoSuchAlgorithmException, UnrecoverableKeyException {
      sprdxb sprdxb;
      return (sprdxb = (sprdxb)this.spr_u201D_.get(s)) != null && sprdxb.spr_u2583_/* $VF was: spr▃ */() != 1 ? (Key)sprdxb.spr_u2594__u2022_/* $VF was: spr▔• */(achar) : null;
   }

   @Override
   public void engineLoad(java.io.InputStream arg0, char[] arg1) throws java.io.IOException {
      java.util.Hashtable recoveredValue0 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
      ((java.util.Hashtable)(recoveredValue0)).clear();
      if (!(arg0 != null)) {
         return;
      }
      java.io.DataInputStream recoveredValue2 = new java.io.DataInputStream((java.io.InputStream)(arg0));
      java.io.DataInputStream recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((java.io.DataInputStream)(recoveredValue2)).readInt();
      int recoveredValue5 = recoveredValue4;
      if (recoveredValue4 == 2) {
         int recoveredValue6 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
         int recoveredValue7 = recoveredValue6;
         if (!(recoveredValue6 > 0)) {
            java.io.IOException recoveredValue11 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0014z+u1}94.u1`}p8`8w)q9"))))));
            throw recoveredValue11;
         }
         byte[] recoveredValue12 = new byte[recoveredValue7];
         byte[] recoveredValue13 = recoveredValue12;
         ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue13));
         int recoveredValue14 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
         int recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprced recoveredValue19 = new com.spire.presentation.packages.sprced((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
         com.spire.presentation.packages.sprced recoveredValue20 = recoveredValue19;
         if (arg1 == null) {
            ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
            int recoveredValue21 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
            byte[] recoveredValue22 = new byte[recoveredValue21];
            byte[] recoveredValue23 = recoveredValue22;
            ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue23));
            return;
         } else {
            int recoveredValue24 = arg1.length;
            if (recoveredValue24 == 0) {
               ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
               int recoveredValue25 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue26 = new byte[recoveredValue25];
               byte[] recoveredValue27 = recoveredValue26;
               ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue27));
               return;
            } else {
               byte[] recoveredValue28 = com.spire.presentation.packages.sprxsb.spr_u2042__u2030_((char[])(arg1));
               byte[] recoveredValue29 = recoveredValue28;
               com.spire.presentation.packages.sprbyca recoveredValue33 = new com.spire.presentation.packages.sprbyca((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
               com.spire.presentation.packages.sprbyca recoveredValue34 = recoveredValue33;
               ((com.spire.presentation.packages.sprxsb)(recoveredValue34)).spr_u2508__u2031_((byte[])(recoveredValue29), (byte[])(recoveredValue13), (int)(recoveredValue15));
               if (recoveredValue5 == 2) {
                  int recoveredValue35 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  int recoveredValue36 = (recoveredValue35 * 8);
                  com.spire.presentation.packages.sprt recoveredValue37 = ((com.spire.presentation.packages.sprxsb)(recoveredValue34)).spr_u257D__u2030_((int)(recoveredValue36));
                  com.spire.presentation.packages.sprt recoveredValue38 = recoveredValue37;
                  com.spire.presentation.packages.sprzra.spr_u21C7__u2021_((byte[])(recoveredValue29), (byte)((byte)(0)));
                  ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue38));
                  com.spire.presentation.packages.sprbdd recoveredValue40 = new com.spire.presentation.packages.sprbdd((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spruc)(recoveredValue20));
                  com.spire.presentation.packages.sprbdd recoveredValue41 = recoveredValue40;
                  ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue41));
                  int recoveredValue42 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue43 = new byte[recoveredValue42];
                  byte[] recoveredValue44 = recoveredValue43;
                  int recoveredValue45 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u257E_((byte[])(recoveredValue43), (int)(0));
                  int recoveredValue46 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue47 = new byte[recoveredValue46];
                  byte[] recoveredValue48 = recoveredValue47;
                  ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue48));
                  boolean recoveredValue49 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue44), (byte[])(recoveredValue48));
                  if (!((recoveredValue49 ? 1 : 0) != 0)) {
                     java.util.Hashtable recoveredValue50 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                     ((java.util.Hashtable)(recoveredValue50)).clear();
                     java.io.IOException recoveredValue54 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("f\"T\u0014Y(_\"\r.C3H _.Y>\r$E\"N,\r!L.A\"Ii"))))));
                     throw recoveredValue54;
                  }
                  return;
               } else {
                  int recoveredValue55 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  com.spire.presentation.packages.sprt recoveredValue56 = ((com.spire.presentation.packages.sprxsb)(recoveredValue34)).spr_u257D__u2030_((int)(recoveredValue55));
                  com.spire.presentation.packages.sprt recoveredValue57 = recoveredValue56;
                  com.spire.presentation.packages.sprzra.spr_u21C7__u2021_((byte[])(recoveredValue29), (byte)((byte)(0)));
                  ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue57));
                  com.spire.presentation.packages.sprbdd recoveredValue59 = new com.spire.presentation.packages.sprbdd((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spruc)(recoveredValue20));
                  com.spire.presentation.packages.sprbdd recoveredValue60 = recoveredValue59;
                  ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue60));
                  int recoveredValue61 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue62 = new byte[recoveredValue61];
                  byte[] recoveredValue63 = recoveredValue62;
                  int recoveredValue64 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u257E_((byte[])(recoveredValue62), (int)(0));
                  int recoveredValue65 = ((com.spire.presentation.packages.sprced)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue66 = new byte[recoveredValue65];
                  byte[] recoveredValue67 = recoveredValue66;
                  ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue67));
                  boolean recoveredValue68 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue63), (byte[])(recoveredValue67));
                  if (!((recoveredValue68 ? 1 : 0) != 0)) {
                     java.util.Hashtable recoveredValue69 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                     ((java.util.Hashtable)(recoveredValue69)).clear();
                     java.io.IOException recoveredValue73 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("f\"T\u0014Y(_\"\r.C3H _.Y>\r$E\"N,\r!L.A\"Ii"))))));
                     throw recoveredValue73;
                  }
                  return;
               }
            }
         }
      } else {
         if (recoveredValue5 == 0) {
            int recoveredValue74 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
            int recoveredValue75 = recoveredValue74;
            if (!(recoveredValue74 > 0)) {
               java.io.IOException recoveredValue79 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0014z+u1}94.u1`}p8`8w)q9"))))));
               throw recoveredValue79;
            }
            byte[] recoveredValue80 = new byte[recoveredValue75];
            byte[] recoveredValue81 = recoveredValue80;
            ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue81));
            int recoveredValue82 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
            int recoveredValue83 = recoveredValue82;
            com.spire.presentation.packages.sprced recoveredValue87 = new com.spire.presentation.packages.sprced((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
            com.spire.presentation.packages.sprced recoveredValue88 = recoveredValue87;
            if (arg1 == null) {
               ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
               int recoveredValue89 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue90 = new byte[recoveredValue89];
               byte[] recoveredValue91 = recoveredValue90;
               ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue91));
               return;
            } else {
               int recoveredValue92 = arg1.length;
               if (recoveredValue92 == 0) {
                  ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
                  int recoveredValue93 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue94 = new byte[recoveredValue93];
                  byte[] recoveredValue95 = recoveredValue94;
                  ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue95));
                  return;
               } else {
                  byte[] recoveredValue96 = com.spire.presentation.packages.sprxsb.spr_u2042__u2030_((char[])(arg1));
                  byte[] recoveredValue97 = recoveredValue96;
                  com.spire.presentation.packages.sprbyca recoveredValue101 = new com.spire.presentation.packages.sprbyca((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
                  com.spire.presentation.packages.sprbyca recoveredValue102 = recoveredValue101;
                  ((com.spire.presentation.packages.sprxsb)(recoveredValue102)).spr_u2508__u2031_((byte[])(recoveredValue97), (byte[])(recoveredValue81), (int)(recoveredValue83));
                  if (recoveredValue5 == 2) {
                     int recoveredValue103 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue104 = (recoveredValue103 * 8);
                     com.spire.presentation.packages.sprt recoveredValue105 = ((com.spire.presentation.packages.sprxsb)(recoveredValue102)).spr_u257D__u2030_((int)(recoveredValue104));
                     com.spire.presentation.packages.sprt recoveredValue106 = recoveredValue105;
                     com.spire.presentation.packages.sprzra.spr_u21C7__u2021_((byte[])(recoveredValue97), (byte)((byte)(0)));
                     ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue106));
                     com.spire.presentation.packages.sprbdd recoveredValue108 = new com.spire.presentation.packages.sprbdd((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spruc)(recoveredValue88));
                     com.spire.presentation.packages.sprbdd recoveredValue109 = recoveredValue108;
                     ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue109));
                     int recoveredValue110 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue111 = new byte[recoveredValue110];
                     byte[] recoveredValue112 = recoveredValue111;
                     int recoveredValue113 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u257E_((byte[])(recoveredValue111), (int)(0));
                     int recoveredValue114 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue115 = new byte[recoveredValue114];
                     byte[] recoveredValue116 = recoveredValue115;
                     ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue116));
                     boolean recoveredValue117 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue112), (byte[])(recoveredValue116));
                     if (!((recoveredValue117 ? 1 : 0) != 0)) {
                        java.util.Hashtable recoveredValue118 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                        ((java.util.Hashtable)(recoveredValue118)).clear();
                        java.io.IOException recoveredValue122 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("f\"T\u0014Y(_\"\r.C3H _.Y>\r$E\"N,\r!L.A\"Ii"))))));
                        throw recoveredValue122;
                     }
                     return;
                  } else {
                     int recoveredValue123 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     com.spire.presentation.packages.sprt recoveredValue124 = ((com.spire.presentation.packages.sprxsb)(recoveredValue102)).spr_u257D__u2030_((int)(recoveredValue123));
                     com.spire.presentation.packages.sprt recoveredValue125 = recoveredValue124;
                     com.spire.presentation.packages.sprzra.spr_u21C7__u2021_((byte[])(recoveredValue97), (byte)((byte)(0)));
                     ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue125));
                     com.spire.presentation.packages.sprbdd recoveredValue127 = new com.spire.presentation.packages.sprbdd((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spruc)(recoveredValue88));
                     com.spire.presentation.packages.sprbdd recoveredValue128 = recoveredValue127;
                     ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue128));
                     int recoveredValue129 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue130 = new byte[recoveredValue129];
                     byte[] recoveredValue131 = recoveredValue130;
                     int recoveredValue132 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u257E_((byte[])(recoveredValue130), (int)(0));
                     int recoveredValue133 = ((com.spire.presentation.packages.sprced)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue134 = new byte[recoveredValue133];
                     byte[] recoveredValue135 = recoveredValue134;
                     ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue135));
                     boolean recoveredValue136 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue131), (byte[])(recoveredValue135));
                     if (!((recoveredValue136 ? 1 : 0) != 0)) {
                        java.util.Hashtable recoveredValue137 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                        ((java.util.Hashtable)(recoveredValue137)).clear();
                        java.io.IOException recoveredValue141 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("f\"T\u0014Y(_\"\r.C3H _.Y>\r$E\"N,\r!L.A\"Ii"))))));
                        throw recoveredValue141;
                     }
                     return;
                  }
               }
            }
         } else {
            if (!(recoveredValue5 == 1)) {
               java.io.IOException recoveredValue145 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("\u0010_(C \r1H5^.B)\r(KgF\"Tg^3B5Hi"))))));
               throw recoveredValue145;
            }
            int recoveredValue146 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
            int recoveredValue147 = recoveredValue146;
            if (!(recoveredValue146 > 0)) {
               java.io.IOException recoveredValue151 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0014z+u1}94.u1`}p8`8w)q9"))))));
               throw recoveredValue151;
            }
            byte[] recoveredValue152 = new byte[recoveredValue147];
            byte[] recoveredValue153 = recoveredValue152;
            ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue153));
            int recoveredValue154 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
            int recoveredValue155 = recoveredValue154;
            com.spire.presentation.packages.sprced recoveredValue159 = new com.spire.presentation.packages.sprced((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
            com.spire.presentation.packages.sprced recoveredValue160 = recoveredValue159;
            if (arg1 == null) {
               ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
               int recoveredValue161 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue162 = new byte[recoveredValue161];
               byte[] recoveredValue163 = recoveredValue162;
               ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue163));
               return;
            } else {
               int recoveredValue164 = arg1.length;
               if (recoveredValue164 == 0) {
                  ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
                  int recoveredValue165 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue166 = new byte[recoveredValue165];
                  byte[] recoveredValue167 = recoveredValue166;
                  ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue167));
                  return;
               } else {
                  byte[] recoveredValue168 = com.spire.presentation.packages.sprxsb.spr_u2042__u2030_((char[])(arg1));
                  byte[] recoveredValue169 = recoveredValue168;
                  com.spire.presentation.packages.sprbyca recoveredValue173 = new com.spire.presentation.packages.sprbyca((com.spire.presentation.packages.sprlc)((new com.spire.presentation.packages.sprlid())));
                  com.spire.presentation.packages.sprbyca recoveredValue174 = recoveredValue173;
                  ((com.spire.presentation.packages.sprxsb)(recoveredValue174)).spr_u2508__u2031_((byte[])(recoveredValue169), (byte[])(recoveredValue153), (int)(recoveredValue155));
                  if (recoveredValue5 == 2) {
                     int recoveredValue175 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue176 = (recoveredValue175 * 8);
                     com.spire.presentation.packages.sprt recoveredValue177 = ((com.spire.presentation.packages.sprxsb)(recoveredValue174)).spr_u257D__u2030_((int)(recoveredValue176));
                     com.spire.presentation.packages.sprt recoveredValue178 = recoveredValue177;
                     com.spire.presentation.packages.sprzra.spr_u21C7__u2021_((byte[])(recoveredValue169), (byte)((byte)(0)));
                     ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue178));
                     com.spire.presentation.packages.sprbdd recoveredValue180 = new com.spire.presentation.packages.sprbdd((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spruc)(recoveredValue160));
                     com.spire.presentation.packages.sprbdd recoveredValue181 = recoveredValue180;
                     ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue181));
                     int recoveredValue182 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue183 = new byte[recoveredValue182];
                     byte[] recoveredValue184 = recoveredValue183;
                     int recoveredValue185 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u257E_((byte[])(recoveredValue183), (int)(0));
                     int recoveredValue186 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue187 = new byte[recoveredValue186];
                     byte[] recoveredValue188 = recoveredValue187;
                     ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue188));
                     boolean recoveredValue189 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue184), (byte[])(recoveredValue188));
                     if (!((recoveredValue189 ? 1 : 0) != 0)) {
                        java.util.Hashtable recoveredValue190 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                        ((java.util.Hashtable)(recoveredValue190)).clear();
                        java.io.IOException recoveredValue194 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("f\"T\u0014Y(_\"\r.C3H _.Y>\r$E\"N,\r!L.A\"Ii"))))));
                        throw recoveredValue194;
                     }
                     return;
                  } else {
                     int recoveredValue195 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     com.spire.presentation.packages.sprt recoveredValue196 = ((com.spire.presentation.packages.sprxsb)(recoveredValue174)).spr_u257D__u2030_((int)(recoveredValue195));
                     com.spire.presentation.packages.sprt recoveredValue197 = recoveredValue196;
                     com.spire.presentation.packages.sprzra.spr_u21C7__u2021_((byte[])(recoveredValue169), (byte)((byte)(0)));
                     ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue197));
                     com.spire.presentation.packages.sprbdd recoveredValue199 = new com.spire.presentation.packages.sprbdd((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spruc)(recoveredValue160));
                     com.spire.presentation.packages.sprbdd recoveredValue200 = recoveredValue199;
                     ((com.spire.presentation.packages.spruec)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue200));
                     int recoveredValue201 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue202 = new byte[recoveredValue201];
                     byte[] recoveredValue203 = recoveredValue202;
                     int recoveredValue204 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u257E_((byte[])(recoveredValue202), (int)(0));
                     int recoveredValue205 = ((com.spire.presentation.packages.sprced)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue206 = new byte[recoveredValue205];
                     byte[] recoveredValue207 = recoveredValue206;
                     ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue207));
                     boolean recoveredValue208 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue203), (byte[])(recoveredValue207));
                     if (!((recoveredValue208 ? 1 : 0) != 0)) {
                        java.util.Hashtable recoveredValue209 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                        ((java.util.Hashtable)(recoveredValue209)).clear();
                        java.io.IOException recoveredValue213 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("f\"T\u0014Y(_\"\r.C3H _.Y>\r$E\"N,\r!L.A\"Ii"))))));
                        throw recoveredValue213;
                     }
                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public void engineSetKeyEntry(String s, byte[] abyte, Certificate[] acertificate) throws KeyStoreException {
      this.spr_u201D_.put(s, new sprdxb(this, s, abyte, acertificate));
   }

   @Override
   public void spr_u2509__uFEFF__u2014_/* $VF was: spr┉﻿— */(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
   }

   @Override
   public boolean engineIsKeyEntry(String s) {
      sprdxb sprdxb;
      return (sprdxb = (sprdxb)this.spr_u201D_.get(s)) != null && sprdxb.spr_u2583_/* $VF was: spr▃ */() != 1;
   }

   @Override
   public void engineSetCertificateEntry(String s, Certificate certificate) throws KeyStoreException {
      sprdxb sprdxb;
      if ((sprdxb = (sprdxb)this.spr_u201D_.get(s)) != null && sprdxb.spr_u2583_/* $VF was: spr▃ */() != 1) {
         throw new KeyStoreException(
            new StringBuilder().insert(0, sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("6q$4.`2f84<x/q<p$45u.4<46q$48z)f$4*})|}u1}<g}")).append(s).toString()
         );
      }

      this.spr_u201D_.put(s, new sprdxb(this, s, certificate));
   }

   @Override
   public Date engineGetCreationDate(String s) {
      sprdxb sprdxb;
      return (sprdxb = (sprdxb)this.spr_u201D_.get(s)) != null ? sprdxb.spr_u2557__u2031_/* $VF was: spr╗‱ */() : null;
   }

   @Override
   public Certificate[] engineGetCertificateChain(String s) {
      sprdxb sprdxb;
      return (sprdxb = (sprdxb)this.spr_u201D_.get(s)) != null ? sprdxb.spr_u2586__u2031_/* $VF was: spr▆‱ */() : null;
   }

   @Override
   public int engineSize() {
      return this.spr_u201D_.size();
   }

   public Cipher spr_u2528__u2022_/* $VF was: spr┨• */(String s, int i, char[] achar, byte[] abyte, int j) throws IOException {
      try {
         PBEKeySpec pbekeyspec = new PBEKeySpec(achar);
         SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance(s, "BC");
         PBEParameterSpec pbeparameterspec = new PBEParameterSpec(abyte, j);
         Cipher cipher;
         (cipher = Cipher.getInstance(s, "BC")).init(i, secretkeyfactory.generateSecret(pbekeyspec), pbeparameterspec);
         return cipher;
      } catch (Exception exception) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002_5B5\r.C.Y.L+D4D)Jg^3B5HgB!\r,H>\r4Y(_\"\u0017g"))
               .append(exception)
               .toString()
         );
      }
   }

   @Override
   public Enumeration engineAliases() {
      return this.spr_u201D_.keys();
   }

   @Override
   public Certificate engineGetCertificate(String s) {
      sprdxb sprdxb;
      if ((sprdxb = (sprdxb)this.spr_u201D_.get(s)) != null) {
         if (sprdxb.spr_u2583_/* $VF was: spr▃ */() == 1) {
            return (Certificate)sprdxb.spr_u2514__u2022_/* $VF was: spr└• */();
         }

         Certificate[] acertificate;
         if ((acertificate = sprdxb.spr_u2586__u2031_/* $VF was: spr▆‱ */()) != null) {
            return acertificate[0];
         }
      }

      return null;
   }

   public void spr_u215F__u2031_(java.io.InputStream arg0) throws java.io.IOException {
      java.io.DataInputStream recoveredValue1 = new java.io.DataInputStream((java.io.InputStream)(arg0));
      java.io.DataInputStream recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((java.io.DataInputStream)(recoveredValue1)).read();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(recoveredValue3);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 <= 0) {
            return;
         } else {
            java.lang.String recoveredValue8 = ((java.io.DataInputStream)(recoveredValue2)).readUTF();
            java.lang.String recoveredValue9 = recoveredValue8;
            java.util.Date recoveredValue12 = new java.util.Date((long)((((java.io.DataInputStream)(recoveredValue2)).readLong())));
            java.util.Date recoveredValue13 = recoveredValue12;
            int recoveredValue14 = ((java.io.DataInputStream)(recoveredValue2)).readInt();
            int recoveredValue15 = recoveredValue14;
            java.lang.Object recoveredValue16 = null;
            if (recoveredValue15 == 0) {
               switch (recoveredValue5) {
                  case 1: {
                  com.spire.presentation.packages.spruec recoveredValue17 = (com.spire.presentation.packages.spruec)(this);
                  looprecoveredValue18: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.spruec recoveredValue19 = (com.spire.presentation.packages.spruec)(recoveredValue17);
                        recoveredValue17 = recoveredValue19;
                        continue looprecoveredValue18;
                     } else {
                        java.security.cert.Certificate recoveredValue20 = recoveredValue17.spr_u2157__u2031_((java.io.DataInputStream)(recoveredValue2));
                        java.security.cert.Certificate recoveredValue21 = recoveredValue20;
                        java.util.Hashtable recoveredValue22 = ((com.spire.presentation.packages.spruec)(recoveredValue17)).spr_u201D_;
                        com.spire.presentation.packages.sprdxb recoveredValue24 = new com.spire.presentation.packages.sprdxb((com.spire.presentation.packages.spruec)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(1), (java.lang.Object)(recoveredValue21));
                        java.lang.Object recoveredValue25 = ((java.util.Hashtable)(recoveredValue22)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue24));
                        int recoveredValue26 = ((java.io.DataInputStream)(recoveredValue2)).read();
                        int recoveredValue27 = recoveredValue26;
                        int recoveredValue28 = (int)(recoveredValue27);
                        int recoveredValue29 = (int)(recoveredValue26);
                        recoveredValue5 = recoveredValue28;
                        recoveredValue6 = recoveredValue29;
                        continue looprecoveredValue7;
                     }
                  }
                  }
                  case 2: {
                  java.security.Key recoveredValue30 = this.spr_u2531__u2031_((java.io.DataInputStream)(recoveredValue2));
                  java.security.Key recoveredValue31 = recoveredValue30;
                  java.util.Hashtable recoveredValue32 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprdxb recoveredValue34 = new com.spire.presentation.packages.sprdxb((com.spire.presentation.packages.spruec)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(2), (java.lang.Object)(recoveredValue31), (java.security.cert.Certificate[])((java.security.cert.Certificate[])(recoveredValue16)));
                  java.lang.Object recoveredValue35 = ((java.util.Hashtable)(recoveredValue32)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue34));
                  int recoveredValue36 = ((java.io.DataInputStream)(recoveredValue2)).read();
                  int recoveredValue37 = recoveredValue36;
                  int recoveredValue38 = (int)(recoveredValue37);
                  int recoveredValue39 = (int)(recoveredValue36);
                  recoveredValue5 = recoveredValue38;
                  recoveredValue6 = recoveredValue39;
                  continue looprecoveredValue7;
                  }
                  case 3: case 4: {
                  int recoveredValue40 = ((java.io.DataInputStream)(recoveredValue2)).readInt();
                  byte[] recoveredValue41 = new byte[recoveredValue40];
                  byte[] recoveredValue42 = recoveredValue41;
                  ((java.io.DataInputStream)(recoveredValue2)).readFully((byte[])(recoveredValue41));
                  java.util.Hashtable recoveredValue43 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprdxb recoveredValue45 = new com.spire.presentation.packages.sprdxb((com.spire.presentation.packages.spruec)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(recoveredValue5), (java.lang.Object)(recoveredValue42), (java.security.cert.Certificate[])((java.security.cert.Certificate[])(recoveredValue16)));
                  java.lang.Object recoveredValue46 = ((java.util.Hashtable)(recoveredValue43)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue45));
                  int recoveredValue47 = ((java.io.DataInputStream)(recoveredValue2)).read();
                  int recoveredValue48 = recoveredValue47;
                  int recoveredValue49 = (int)(recoveredValue48);
                  int recoveredValue50 = (int)(recoveredValue47);
                  recoveredValue5 = recoveredValue49;
                  recoveredValue6 = recoveredValue50;
                  continue looprecoveredValue7;
                  }
                  default: {
                  java.lang.RuntimeException recoveredValue54 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\bz6z2c342v7q>`}`$d844z}g){/qs"))))));
                  throw recoveredValue54;
                  }
               }
            } else {
               java.security.cert.Certificate[] recoveredValue55 = new java.security.cert.Certificate[recoveredValue15];
               java.security.cert.Certificate[] recoveredValue56 = recoveredValue55;
               int recoveredValue57 = 0;
               int recoveredValue58 = (int)(recoveredValue57);
               int recoveredValue59 = (int)(0);
               looprecoveredValue60: while (true) {
                  if (recoveredValue59 == recoveredValue15) {
                     switch (recoveredValue5) {
                        case 1: {
                        com.spire.presentation.packages.spruec recoveredValue61 = (com.spire.presentation.packages.spruec)(this);
                        looprecoveredValue62: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.spruec recoveredValue63 = (com.spire.presentation.packages.spruec)(recoveredValue61);
                              recoveredValue61 = recoveredValue63;
                              continue looprecoveredValue62;
                           } else {
                              java.security.cert.Certificate recoveredValue64 = recoveredValue61.spr_u2157__u2031_((java.io.DataInputStream)(recoveredValue2));
                              java.security.cert.Certificate recoveredValue65 = recoveredValue64;
                              java.util.Hashtable recoveredValue66 = ((com.spire.presentation.packages.spruec)(recoveredValue61)).spr_u201D_;
                              com.spire.presentation.packages.sprdxb recoveredValue68 = new com.spire.presentation.packages.sprdxb((com.spire.presentation.packages.spruec)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(1), (java.lang.Object)(recoveredValue65));
                              java.lang.Object recoveredValue69 = ((java.util.Hashtable)(recoveredValue66)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue68));
                              int recoveredValue70 = ((java.io.DataInputStream)(recoveredValue2)).read();
                              int recoveredValue71 = recoveredValue70;
                              int recoveredValue72 = (int)(recoveredValue71);
                              int recoveredValue73 = (int)(recoveredValue70);
                              recoveredValue5 = recoveredValue72;
                              recoveredValue6 = recoveredValue73;
                              continue looprecoveredValue7;
                           }
                        }
                        }
                        case 2: {
                        java.security.Key recoveredValue74 = this.spr_u2531__u2031_((java.io.DataInputStream)(recoveredValue2));
                        java.security.Key recoveredValue75 = recoveredValue74;
                        java.util.Hashtable recoveredValue76 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprdxb recoveredValue78 = new com.spire.presentation.packages.sprdxb((com.spire.presentation.packages.spruec)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(2), (java.lang.Object)(recoveredValue75), (java.security.cert.Certificate[])(recoveredValue56));
                        java.lang.Object recoveredValue79 = ((java.util.Hashtable)(recoveredValue76)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue78));
                        int recoveredValue80 = ((java.io.DataInputStream)(recoveredValue2)).read();
                        int recoveredValue81 = recoveredValue80;
                        int recoveredValue82 = (int)(recoveredValue81);
                        int recoveredValue83 = (int)(recoveredValue80);
                        recoveredValue5 = recoveredValue82;
                        recoveredValue6 = recoveredValue83;
                        continue looprecoveredValue7;
                        }
                        case 3: case 4: {
                        int recoveredValue84 = ((java.io.DataInputStream)(recoveredValue2)).readInt();
                        byte[] recoveredValue85 = new byte[recoveredValue84];
                        byte[] recoveredValue86 = recoveredValue85;
                        ((java.io.DataInputStream)(recoveredValue2)).readFully((byte[])(recoveredValue85));
                        java.util.Hashtable recoveredValue87 = ((com.spire.presentation.packages.spruec)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprdxb recoveredValue89 = new com.spire.presentation.packages.sprdxb((com.spire.presentation.packages.spruec)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(recoveredValue5), (java.lang.Object)(recoveredValue86), (java.security.cert.Certificate[])(recoveredValue56));
                        java.lang.Object recoveredValue90 = ((java.util.Hashtable)(recoveredValue87)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue89));
                        int recoveredValue91 = ((java.io.DataInputStream)(recoveredValue2)).read();
                        int recoveredValue92 = recoveredValue91;
                        int recoveredValue93 = (int)(recoveredValue92);
                        int recoveredValue94 = (int)(recoveredValue91);
                        recoveredValue5 = recoveredValue93;
                        recoveredValue6 = recoveredValue94;
                        continue looprecoveredValue7;
                        }
                        default: {
                        java.lang.RuntimeException recoveredValue98 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\bz6z2c342v7q>`}`$d844z}g){/qs"))))));
                        throw recoveredValue98;
                        }
                     }
                  } else {
                     java.security.cert.Certificate recoveredValue99 = this.spr_u2157__u2031_((java.io.DataInputStream)(recoveredValue2));
                     int recoveredValue100 = recoveredValue58 + (1);
                     ((java.lang.Object[])(recoveredValue56))[recoveredValue58] = recoveredValue99;
                     int recoveredValue101 = (int)(recoveredValue100);
                     int recoveredValue102 = (int)(recoveredValue100);
                     recoveredValue58 = recoveredValue101;
                     recoveredValue59 = recoveredValue102;
                     continue looprecoveredValue60;
                  }
               }
            }
         }
      }
   }

   public void spr_u215A__u2031_/* $VF was: spr⅚‱ */(OutputStream outputstream) throws IOException {
      Enumeration enumeration = this.spr_u201D_.elements();
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);

      while (enumeration.hasMoreElements()) {
         sprdxb sprdxbx = (sprdxb)enumeration.nextElement();
         dataoutputstream.write(sprdxbx.spr_u2583_/* $VF was: spr▃ */());
         dataoutputstream.writeUTF(sprdxbx.spr_u257D__u2022_/* $VF was: spr╽• */());
         dataoutputstream.writeLong(sprdxbx.spr_u2557__u2031_/* $VF was: spr╗‱ */().getTime());
         Certificate[] acertificate;
         sprdxb sprdxbx__local258_17 = sprdxbx;
         if ((acertificate = sprdxbx__local258_17.spr_u2586__u2031_/* $VF was: spr▆‱ */()) == null) {
            dataoutputstream.writeInt(0);
         } else {
            dataoutputstream.writeInt(acertificate.length);

            int i;
            for (int j = i = 0; j != acertificate.length; j = i) {
               this.spr_u2013__u2022_/* $VF was: spr–• */(acertificate[i++], dataoutputstream);
            }

         }

         switch (sprdxbx__local258_17.spr_u2583_/* $VF was: spr▃ */()) {
            case 1:

               this.spr_u2013__u2022_/* $VF was: spr–• */((Certificate)sprdxbx__local258_17.spr_u2514__u2022_/* $VF was: spr└• */(), dataoutputstream);
               break;
            case 2:
               this.spr_u2540__u2022_/* $VF was: spr╀• */((Key)sprdxbx__local258_17.spr_u2514__u2022_/* $VF was: spr└• */(), dataoutputstream);
               break;
            case 3:
            case 4:
               byte[] abyte = (byte[])sprdxbx__local258_17.spr_u2514__u2022_/* $VF was: spr└• */();
               dataoutputstream.writeInt(abyte.length);
               dataoutputstream.write(abyte);
               break;
            default:
               throw new RuntimeException(sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012C,C(Z)\r(O-H$YgY>]\"\r.Cg^3B5Hi"));
         }
      }

      dataoutputstream.write(0);
   }

   public spruec(int i) {
      this.spr_u2019_ = i;
   }

   @Override
   public void engineStore(OutputStream outputstream, char[] achar) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      byte[] abyte4 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte4;
      int i = 1024 + (this.spr_u2031_.nextInt() & 1023);
      this.spr_u2031_.nextBytes(abyte);
      dataoutputstream.writeInt(this.spr_u2019_);
      dataoutputstream.writeInt(abyte.length);
      dataoutputstream.write(abyte);
      dataoutputstream.writeInt(i);
      sprced sprced = new sprced(new sprlid());
      sprzhd sprzhd = new sprzhd(sprced);
      sprbyca sprbyca = new sprbyca(new sprlid());
      byte[] abyte1 = sprxsb.spr_u2042__u2030_/* $VF was: spr⁂‰ */(achar);
      sprbyca.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte1, abyte, i);
      if (this.spr_u2019_ < 2) {
         sprced.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprbyca.spr_u257D__u2030_/* $VF was: spr╽‰ */(sprced.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()));
      } else {
         sprced.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprbyca.spr_u257D__u2030_/* $VF was: spr╽‰ */(sprced.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() * 8));
      }

      int j;
      for (int k = j = 0; k != abyte1.length; k = j) {
         abyte1[j++] = 0;
      }

      this.spr_u215A__u2031_/* $VF was: spr⅚‱ */(new spruva(dataoutputstream, sprzhd));
      byte[] abyte3 = new byte[sprced.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      byte[] abyte2 = abyte3;
      sprced.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      dataoutputstream.write(abyte2);
      dataoutputstream.close();
   }

   @Override
   public String engineGetCertificateAlias(Certificate certificate) {
      Enumeration enumeration = this.spr_u201D_.elements();

      while (enumeration.hasMoreElements()) {
         sprdxb sprdxb;
         if ((sprdxb = (sprdxb)enumeration.nextElement()).spr_u2514__u2022_/* $VF was: spr└• */() instanceof Certificate) {
            if (((Certificate)sprdxb.spr_u2514__u2022_/* $VF was: spr└• */()).equals(certificate)) {
               return sprdxb.spr_u257D__u2022_/* $VF was: spr╽• */();
            }
         } else {
            Certificate[] acertificate;
            if ((acertificate = sprdxb.spr_u2586__u2031_/* $VF was: spr▆‱ */()) != null && acertificate[0].equals(certificate)) {
               return sprdxb.spr_u257D__u2022_/* $VF was: spr╽• */();
            }
         }
      }

      return null;
   }

   @Override
   public boolean engineContainsAlias(String s) {
      return this.spr_u201D_.get(s) != null;
   }

   @Override
   public void engineSetKeyEntry(String s, Key key, char[] achar, Certificate[] acertificate) throws KeyStoreException {
      if (key instanceof PrivateKey && acertificate == null) {
         throw new KeyStoreException(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("z24>q/`4r4w<`84>|<}34;{/4-f4b<`846q$"));
      }

      try {
         this.spr_u201D_.put(s, new sprdxb(this, s, key, achar, acertificate));
      } catch (Exception exception) {
         throw new KeyStoreException(exception.toString());
      }
   }

   @Override
   public boolean engineIsCertificateEntry(String s) {
      sprdxb sprdxb;
      return (sprdxb = (sprdxb)this.spr_u201D_.get(s)) != null && sprdxb.spr_u2583_/* $VF was: spr▃ */() == 1;
   }

   @Override
   public void engineDeleteEntry(String s) throws KeyStoreException {
      if (this.spr_u201D_.get(s) != null) {
         this.spr_u201D_.remove(s);
      }
   }

   private /* synthetic */ Certificate spr_u2157__u2031_(DataInputStream arg0) throws IOException {
        DataInputStream dataInputStream = arg0;
        String string = dataInputStream.readUTF();
        byte[] byArray = new byte[dataInputStream.readInt()];
        dataInputStream.readFully(byArray);
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(string, "BC");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            return certificateFactory.generateCertificate(byteArrayInputStream);
        }
        catch (NoSuchProviderException noSuchProviderException) {
            throw new IOException(noSuchProviderException.toString());
        }
        catch (CertificateException certificateException) {
            throw new IOException(certificateException.toString());
        }
    }

   private /* synthetic */ void spr_u2013__u2022_(Certificate arg0, DataOutputStream arg1) throws IOException {
        try {
            byte[] byArray = arg0.getEncoded();
            DataOutputStream dataOutputStream = arg1;
            dataOutputStream.writeUTF(arg0.getType());
            dataOutputStream.writeInt(byArray.length);
            arg1.write(byArray);
            return;
        }
        catch (CertificateEncodingException certificateEncodingException) {
            throw new IOException(certificateEncodingException.toString());
        }
    }

   public static java.security.Key spr_u2545__u2031_(com.spire.presentation.packages.spruec arg0, java.io.DataInputStream arg1) throws java.io.IOException {
      java.security.Key recoveredValue0 = arg0.spr_u2531__u2031_((java.io.DataInputStream)(arg1));
      return recoveredValue0;
   }

   public static void spr_u252B__u2031_(com.spire.presentation.packages.spruec arg0, java.security.Key arg1, java.io.DataOutputStream arg2) throws java.io.IOException {
      arg0.spr_u2540__u2022_((java.security.Key)(arg1), (java.io.DataOutputStream)(arg2));
      return;
   }

   private void spr_u2540__u2022_(java.security.Key arg0, java.io.DataOutputStream arg1) throws java.io.IOException {
      byte[] recoveredValue0 = ((java.security.Key)(arg0)).getEncoded();
      byte[] recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = (arg0 instanceof java.security.PrivateKey);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         boolean recoveredValue3 = (arg0 instanceof java.security.PublicKey);
         if ((recoveredValue3 ? 1 : 0) == 0) {
            ((java.io.DataOutputStream)(arg1)).write((int)(2));
            java.lang.String recoveredValue4 = ((java.security.Key)(arg0)).getFormat();
            ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue4));
            java.lang.String recoveredValue5 = ((java.security.Key)(arg0)).getAlgorithm();
            ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue5));
            int recoveredValue6 = recoveredValue1.length;
            ((java.io.DataOutputStream)(arg1)).writeInt((int)(recoveredValue6));
            ((java.io.DataOutputStream)(arg1)).write((byte[])(recoveredValue1));
            return;
         } else {
            ((java.io.DataOutputStream)(arg1)).write((int)(1));
            java.lang.String recoveredValue7 = ((java.security.Key)(arg0)).getFormat();
            ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue7));
            java.lang.String recoveredValue8 = ((java.security.Key)(arg0)).getAlgorithm();
            ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue8));
            int recoveredValue9 = recoveredValue1.length;
            ((java.io.DataOutputStream)(arg1)).writeInt((int)(recoveredValue9));
            ((java.io.DataOutputStream)(arg1)).write((byte[])(recoveredValue1));
            return;
         }
      } else {
         ((java.io.DataOutputStream)(arg1)).write((int)(0));
         java.lang.String recoveredValue10 = ((java.security.Key)(arg0)).getFormat();
         ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue10));
         java.lang.String recoveredValue11 = ((java.security.Key)(arg0)).getAlgorithm();
         ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue11));
         int recoveredValue12 = recoveredValue1.length;
         ((java.io.DataOutputStream)(arg1)).writeInt((int)(recoveredValue12));
         ((java.io.DataOutputStream)(arg1)).write((byte[])(recoveredValue1));
         return;
      }
   }

   private java.security.Key spr_u2531__u2031_(java.io.DataInputStream arg0) throws java.io.IOException {
      int recoveredValue0 = ((java.io.DataInputStream)(arg0)).read();
      int recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = ((java.io.DataInputStream)(arg0)).readUTF();
      java.lang.String recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = ((java.io.DataInputStream)(arg0)).readUTF();
      java.lang.String recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.io.DataInputStream)(arg0)).readInt();
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      ((java.io.DataInputStream)(arg0)).readFully((byte[])(recoveredValue7));
      java.lang.String recoveredValue9 = "}\fn\u0014\u000e\u007f";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      boolean recoveredValue11 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue10));
      if ((recoveredValue11 ? 1 : 0) != 0) {
         java.security.spec.PKCS8EncodedKeySpec recoveredValue13 = new java.security.spec.PKCS8EncodedKeySpec((byte[])(recoveredValue8));
         java.security.spec.PKCS8EncodedKeySpec recoveredValue14 = recoveredValue13;
         switch ((int)(recoveredValue1)) {
            case 0: {
            java.lang.String recoveredValue15 = (java.lang.String)(recoveredValue5);
            looprecoveredValue16: while (true) {
               try {
                  if (!(0 != 0)) {
                     java.lang.String recoveredValue17 = "BC";
                     java.security.KeyFactory recoveredValue18 = java.security.KeyFactory.getInstance((java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue17));
                     java.security.PrivateKey recoveredValue19 = ((java.security.KeyFactory)(recoveredValue18)).generatePrivate((java.security.spec.KeySpec)(recoveredValue14));
                     return (java.security.Key)(recoveredValue19);
                  }
                  java.lang.String recoveredValue20 = (java.lang.String)(recoveredValue15);
                  recoveredValue15 = recoveredValue20;
                  continue looprecoveredValue16;
               } catch (java.lang.Exception recoveredValue21) {
                  java.io.IOException recoveredValue31 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue21)).toString())))))).toString())));
                  throw recoveredValue31;
               }
            }
            }
            case 1: {
            try {
               java.lang.String recoveredValue32 = "BC";
               java.security.KeyFactory recoveredValue33 = java.security.KeyFactory.getInstance((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue32));
               java.security.PublicKey recoveredValue34 = ((java.security.KeyFactory)(recoveredValue33)).generatePublic((java.security.spec.KeySpec)(recoveredValue14));
               return (java.security.Key)(recoveredValue34);
            } catch (java.lang.Exception recoveredValue35) {
               java.io.IOException recoveredValue45 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue35)).toString())))))).toString())));
               throw recoveredValue45;
            }
            }
            case 2: {
            try {
               java.lang.String recoveredValue46 = "BC";
               javax.crypto.SecretKeyFactory recoveredValue47 = javax.crypto.SecretKeyFactory.getInstance((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue46));
               javax.crypto.SecretKey recoveredValue48 = ((javax.crypto.SecretKeyFactory)(recoveredValue47)).generateSecret((java.security.spec.KeySpec)(recoveredValue14));
               return (java.security.Key)(recoveredValue48);
            } catch (java.lang.Exception recoveredValue49) {
               java.io.IOException recoveredValue59 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue49)).toString())))))).toString())));
               throw recoveredValue59;
            }
            }
            default: {
            try {
               java.io.IOException recoveredValue71 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0016q$4)m-q}"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("\r)B3\r5H$B C.^\"If"))))))))).toString())));
               throw recoveredValue71;
            } catch (java.lang.Exception recoveredValue72) {
               java.io.IOException recoveredValue82 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue72)).toString())))))).toString())));
               throw recoveredValue82;
            }
            }
         }
      } else {
         java.lang.String recoveredValue83 = "\r_\u001eGe";
         java.lang.String recoveredValue84 = com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(recoveredValue83));
         boolean recoveredValue85 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue84));
         if ((recoveredValue85 ? 1 : 0) == 0) {
            java.lang.String recoveredValue86 = "\u001f\u0003r\u001d~";
            java.lang.String recoveredValue87 = com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(recoveredValue86));
            boolean recoveredValue88 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue87));
            if ((recoveredValue88 ? 1 : 0) != 0) {
               java.security.spec.X509EncodedKeySpec recoveredValue90 = new java.security.spec.X509EncodedKeySpec((byte[])(recoveredValue8));
               java.security.spec.X509EncodedKeySpec recoveredValue91 = recoveredValue90;
               switch ((int)(recoveredValue1)) {
                  case 0: {
                  java.lang.String recoveredValue92 = (java.lang.String)(recoveredValue5);
                  looprecoveredValue93: while (true) {
                     try {
                        if (!(0 != 0)) {
                           java.lang.String recoveredValue94 = "BC";
                           java.security.KeyFactory recoveredValue95 = java.security.KeyFactory.getInstance((java.lang.String)(recoveredValue92), (java.lang.String)(recoveredValue94));
                           java.security.PrivateKey recoveredValue96 = ((java.security.KeyFactory)(recoveredValue95)).generatePrivate((java.security.spec.KeySpec)(recoveredValue91));
                           return (java.security.Key)(recoveredValue96);
                        }
                        java.lang.String recoveredValue97 = (java.lang.String)(recoveredValue92);
                        recoveredValue92 = recoveredValue97;
                        continue looprecoveredValue93;
                     } catch (java.lang.Exception recoveredValue98) {
                        java.io.IOException recoveredValue108 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue98)).toString())))))).toString())));
                        throw recoveredValue108;
                     }
                  }
                  }
                  case 1: {
                  try {
                     java.lang.String recoveredValue109 = "BC";
                     java.security.KeyFactory recoveredValue110 = java.security.KeyFactory.getInstance((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue109));
                     java.security.PublicKey recoveredValue111 = ((java.security.KeyFactory)(recoveredValue110)).generatePublic((java.security.spec.KeySpec)(recoveredValue91));
                     return (java.security.Key)(recoveredValue111);
                  } catch (java.lang.Exception recoveredValue112) {
                     java.io.IOException recoveredValue122 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue112)).toString())))))).toString())));
                     throw recoveredValue122;
                  }
                  }
                  case 2: {
                  try {
                     java.lang.String recoveredValue123 = "BC";
                     javax.crypto.SecretKeyFactory recoveredValue124 = javax.crypto.SecretKeyFactory.getInstance((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue123));
                     javax.crypto.SecretKey recoveredValue125 = ((javax.crypto.SecretKeyFactory)(recoveredValue124)).generateSecret((java.security.spec.KeySpec)(recoveredValue91));
                     return (java.security.Key)(recoveredValue125);
                  } catch (java.lang.Exception recoveredValue126) {
                     java.io.IOException recoveredValue136 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue126)).toString())))))).toString())));
                     throw recoveredValue136;
                  }
                  }
                  default: {
                  try {
                     java.io.IOException recoveredValue148 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0016q$4)m-q}"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("\r)B3\r5H$B C.^\"If"))))))))).toString())));
                     throw recoveredValue148;
                  } catch (java.lang.Exception recoveredValue149) {
                     java.io.IOException recoveredValue159 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue149)).toString())))))).toString())));
                     throw recoveredValue159;
                  }
                  }
               }
            } else {
               java.lang.String recoveredValue160 = "Lh$d";
               java.lang.String recoveredValue161 = com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(recoveredValue160));
               boolean recoveredValue162 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue161));
               if ((recoveredValue162 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue163 = "\u0015l\u0010";
                  java.lang.String recoveredValue164 = com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(recoveredValue163));
                  boolean recoveredValue165 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue164));
                  if (!((recoveredValue165 ? 1 : 0) == 0)) {
                     javax.crypto.spec.SecretKeySpec recoveredValue167 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue8), (java.lang.String)(recoveredValue5));
                     return (java.security.Key)(recoveredValue167);
                  }
                  java.io.IOException recoveredValue179 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0016q$4;{/y<`}"))))))))).append((java.lang.String)(recoveredValue3))))).append((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("\r)B3\r5H$B C.^\"If"))))))))).toString())));
                  throw recoveredValue179;
               } else {
                  java.security.spec.X509EncodedKeySpec recoveredValue181 = new java.security.spec.X509EncodedKeySpec((byte[])(recoveredValue8));
                  java.security.spec.X509EncodedKeySpec recoveredValue182 = recoveredValue181;
                  switch ((int)(recoveredValue1)) {
                     case 0: {
                     java.lang.String recoveredValue183 = (java.lang.String)(recoveredValue5);
                     looprecoveredValue184: while (true) {
                        try {
                           if (!(0 != 0)) {
                              java.lang.String recoveredValue185 = "BC";
                              java.security.KeyFactory recoveredValue186 = java.security.KeyFactory.getInstance((java.lang.String)(recoveredValue183), (java.lang.String)(recoveredValue185));
                              java.security.PrivateKey recoveredValue187 = ((java.security.KeyFactory)(recoveredValue186)).generatePrivate((java.security.spec.KeySpec)(recoveredValue182));
                              return (java.security.Key)(recoveredValue187);
                           }
                           java.lang.String recoveredValue188 = (java.lang.String)(recoveredValue183);
                           recoveredValue183 = recoveredValue188;
                           continue looprecoveredValue184;
                        } catch (java.lang.Exception recoveredValue189) {
                           java.io.IOException recoveredValue199 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue189)).toString())))))).toString())));
                           throw recoveredValue199;
                        }
                     }
                     }
                     case 1: {
                     try {
                        java.lang.String recoveredValue200 = "BC";
                        java.security.KeyFactory recoveredValue201 = java.security.KeyFactory.getInstance((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue200));
                        java.security.PublicKey recoveredValue202 = ((java.security.KeyFactory)(recoveredValue201)).generatePublic((java.security.spec.KeySpec)(recoveredValue182));
                        return (java.security.Key)(recoveredValue202);
                     } catch (java.lang.Exception recoveredValue203) {
                        java.io.IOException recoveredValue213 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue203)).toString())))))).toString())));
                        throw recoveredValue213;
                     }
                     }
                     case 2: {
                     try {
                        java.lang.String recoveredValue214 = "BC";
                        javax.crypto.SecretKeyFactory recoveredValue215 = javax.crypto.SecretKeyFactory.getInstance((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue214));
                        javax.crypto.SecretKey recoveredValue216 = ((javax.crypto.SecretKeyFactory)(recoveredValue215)).generateSecret((java.security.spec.KeySpec)(recoveredValue182));
                        return (java.security.Key)(recoveredValue216);
                     } catch (java.lang.Exception recoveredValue217) {
                        java.io.IOException recoveredValue227 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue217)).toString())))))).toString())));
                        throw recoveredValue227;
                     }
                     }
                     default: {
                     try {
                        java.io.IOException recoveredValue239 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0016q$4)m-q}"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("\r)B3\r5H$B C.^\"If"))))))))).toString())));
                        throw recoveredValue239;
                     } catch (java.lang.Exception recoveredValue240) {
                        java.io.IOException recoveredValue250 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue240)).toString())))))).toString())));
                        throw recoveredValue250;
                     }
                     }
                  }
               }
            }
         } else {
            java.security.spec.PKCS8EncodedKeySpec recoveredValue252 = new java.security.spec.PKCS8EncodedKeySpec((byte[])(recoveredValue8));
            java.security.spec.PKCS8EncodedKeySpec recoveredValue253 = recoveredValue252;
            switch ((int)(recoveredValue1)) {
               case 0: {
               java.lang.String recoveredValue254 = (java.lang.String)(recoveredValue5);
               looprecoveredValue255: while (true) {
                  try {
                     if (!(0 != 0)) {
                        java.lang.String recoveredValue256 = "BC";
                        java.security.KeyFactory recoveredValue257 = java.security.KeyFactory.getInstance((java.lang.String)(recoveredValue254), (java.lang.String)(recoveredValue256));
                        java.security.PrivateKey recoveredValue258 = ((java.security.KeyFactory)(recoveredValue257)).generatePrivate((java.security.spec.KeySpec)(recoveredValue253));
                        return (java.security.Key)(recoveredValue258);
                     }
                     java.lang.String recoveredValue259 = (java.lang.String)(recoveredValue254);
                     recoveredValue254 = recoveredValue259;
                     continue looprecoveredValue255;
                  } catch (java.lang.Exception recoveredValue260) {
                     java.io.IOException recoveredValue270 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue260)).toString())))))).toString())));
                     throw recoveredValue270;
                  }
               }
               }
               case 1: {
               try {
                  java.lang.String recoveredValue271 = "BC";
                  java.security.KeyFactory recoveredValue272 = java.security.KeyFactory.getInstance((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue271));
                  java.security.PublicKey recoveredValue273 = ((java.security.KeyFactory)(recoveredValue272)).generatePublic((java.security.spec.KeySpec)(recoveredValue253));
                  return (java.security.Key)(recoveredValue273);
               } catch (java.lang.Exception recoveredValue274) {
                  java.io.IOException recoveredValue284 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue274)).toString())))))).toString())));
                  throw recoveredValue284;
               }
               }
               case 2: {
               try {
                  java.lang.String recoveredValue285 = "BC";
                  javax.crypto.SecretKeyFactory recoveredValue286 = javax.crypto.SecretKeyFactory.getInstance((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue285));
                  javax.crypto.SecretKey recoveredValue287 = ((javax.crypto.SecretKeyFactory)(recoveredValue286)).generateSecret((java.security.spec.KeySpec)(recoveredValue253));
                  return (java.security.Key)(recoveredValue287);
               } catch (java.lang.Exception recoveredValue288) {
                  java.io.IOException recoveredValue298 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue288)).toString())))))).toString())));
                  throw recoveredValue298;
               }
               }
               default: {
               try {
                  java.io.IOException recoveredValue310 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("\u0016q$4)m-q}"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprsyo.spr_u2156__u201C_((java.lang.String)(("\r)B3\r5H$B C.^\"If"))))))))).toString())));
                  throw recoveredValue310;
               } catch (java.lang.Exception recoveredValue311) {
                  java.io.IOException recoveredValue321 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprokp.spr_u2156__u201C_((java.lang.String)(("Q%w8d)}2z}w/q<`4z:46q$.}"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue311)).toString())))))).toString())));
                  throw recoveredValue321;
               }
               }
            }
         }
      }
   }
}
