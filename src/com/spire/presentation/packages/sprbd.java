package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Extension;
import java.util.Date;

/** @deprecated */
public interface sprbd extends X509Extension {
   void spr_uFE3B_/* $VF was: spr︻ */(Date date) throws CertificateExpiredException, CertificateNotYetValidException;

   void spr_u2122_/* $VF was: spr™ */() throws CertificateExpiredException, CertificateNotYetValidException;

   sprfle[] spr_u2042_/* $VF was: spr⁂ */();

   Date spr_u2020_/* $VF was: spr† */();

   sprfle[] spr_u00B6_/* $VF was: spr¶ */(String s);

   int spr_u201D_/* $VF was: spr” */();

   void spr_uFE3C_/* $VF was: spr︼ */(PublicKey publickey, String s) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException;

   BigInteger spr_u00AC_/* $VF was: spr¬ */();

   boolean[] spr_u203B_/* $VF was: spr※ */();

   byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException;

   sprnne spr_u00AE_/* $VF was: spr® */();

   sprbve spr_u2022_/* $VF was: spr• */();

   byte[] spr_u2046_/* $VF was: spr⁆ */();

   Date spr_u00A9_/* $VF was: spr© */();
}
