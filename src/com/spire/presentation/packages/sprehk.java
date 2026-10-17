package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.util.Hashtable;

public abstract class sprehk {
   private static final Hashtable spr_u2031_ = new Hashtable();

   static {
      spr_u2031_.put(sprws.spr_u2023_, sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@m9[aX`~[m"));
      spr_u2031_.put(sprws.spr_u00AE_, sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("u9gC\u0013GQ\u0018R\u0019t\"g"));
      spr_u2031_.put(sprws.spr_u201C_, sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("[dI\u001d\u007fE|DZ\u007fIMfHEkN\u001d"));
      spr_u2031_.put(sprws.spr_u2021_, sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"n0\u0014D\u0010\u0006O\u0005N#u0G\u001fB<a7\u0017"));
      spr_u2031_.put(sprws.spr_u2022_, sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@m=\u001d:[aX`~[m"));
      spr_u2031_.put(sprws.spr_uFEFF__u2014_, sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"n0\u0013@\u0014\u0006O\u0005N#u0G\u001fB<a7\u0017"));
      spr_u2031_.put(sprws.spr_u2019_, sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@m9[aX`iKh[m"));
      spr_u2031_.put(sprws.spr_u2031_, sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("u9gC\u0014EQ\u0018R\u0019c2b\"g"));
      spr_u2031_.put(sprws.spr_u203B_, "SHA256withECDSA");
      spr_u2031_.put(sprws.spr_u203C_, "SHA384withECDSA");
      spr_u2031_.put(sprws.spr_u2020_, sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@m=\u001d:[aX`iKh[m"));
   }

   public Signature spr_u2122__u2444_/* $VF was: spr™⑄ */(sprlem sprlem) throws NoSuchProviderException, NoSuchAlgorithmException {
      return this.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */((String)spr_u2031_.get(sprlem));
   }

   public abstract Signature spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(String s) throws NoSuchProviderException, NoSuchAlgorithmException;
}
