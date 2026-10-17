package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprmdi {
   private static Map<sprlem, String> spr_u201D_ = new HashMap<>();
   private static Map<String, sprddm> spr_u2031_ = new HashMap<>();

   public static sprddm spr_u254B__u233C_/* $VF was: spr╋⌼ */(String s) {
      if (spr_u2031_.containsKey(s)) {
         return spr_u2031_.get(s);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000w\u001ew\u001an\u001b9\u0011p\u0012|\u0006mO9")).append(s).toString()
         );
      }
   }

   static {
      spr_u201D_.put(sprdl.spr_u06E9_, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b@w"));
      spr_u201D_.put(sprdl.spr_u251D__uFEFF__u2014_, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("T1-"));
      spr_u201D_.put(sprdl.spr_u258F__uFEFF__u2014_, "MD5");
      spr_u201D_.put(sprgt.spr_u2020_, "SHA-1");
      spr_u201D_.put(sprwr.spr_u2243_, "SHA-224");
      spr_u201D_.put(sprwr.spr_u233B_, "SHA-256");
      spr_u201D_.put(sprwr.spr_u00B6_, "SHA-384");
      spr_u201D_.put(sprwr.spr_u2013_, "SHA-512");
      spr_u201D_.put(sprwr.spr_uFE3B_, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\rEh1t6m6w0l"));
      spr_u201D_.put(sprwr.spr_u222B_, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Q44@(G1G,C0"));
      spr_u201D_.put(spris.spr_u2018_, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\fT\u0000I\u0001)t6}"));
      spr_u201D_.put(spris.spr_u2013_, "RIPEMD-160");
      spr_u201D_.put(spris.spr_u2022_, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("'P%\\8]X(G!"));
      spr_u201D_.put(sprip.spr_u201D_, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\fT\u0000I\u0001)t6}"));
      spr_u201D_.put(sprip.spr_u2031_, "RIPEMD-160");
      spr_u201D_.put(sprqo.spr_u00B6_, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("2V&MF-D("));
      spr_u201D_.put(sprxu.spr_u2019_, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011m\"a7"));
      spr_u201D_.put(sprip.spr_u203C_, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u001dp\u0007u\u0005v\u001au"));
      spr_u201D_.put(sprwr.spr_u00AE_, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\rEv)w6q"));
      spr_u201D_.put(sprwr.spr_u2506_, "SHA3-256");
      spr_u201D_.put(sprwr.spr_u2247_, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Q4*X*M-"));
      spr_u201D_.put(sprwr.spr_u2326_, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\rEv)p5w"));
      spr_u201D_.put(sprwr.spr_u2026_, "SHAKE128");
      spr_u201D_.put(sprwr.spr_uFE34_, "SHAKE256");
      spr_u201D_.put(sprrq.spr_u2507_, sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("J8*"));
      spr_u201D_.put(sprow.spr_u2022_, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\tE\u000eAv)w1s"));
      spr_u2031_.put("SHA-1", new sprddm(sprgt.spr_u2020_, sprpen.spr_u2031_));
      spr_u2031_.put("SHA-224", new sprddm(sprwr.spr_u2243_));
      spr_u2031_.put(sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Q4+G-"), new sprddm(sprwr.spr_u2243_));
      spr_u2031_.put("SHA-256", new sprddm(sprwr.spr_u233B_));
      spr_u2031_.put("SHA256", new sprddm(sprwr.spr_u233B_));
      spr_u2031_.put("SHA-384", new sprddm(sprwr.spr_u00B6_));
      spr_u2031_.put("SHA384", new sprddm(sprwr.spr_u00B6_));
      spr_u2031_.put("SHA-512", new sprddm(sprwr.spr_u2013_));
      spr_u2031_.put("SHA512", new sprddm(sprwr.spr_u2013_));
      spr_u2031_.put(sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\rEv)w6q"), new sprddm(sprwr.spr_u00AE_));
      spr_u2031_.put("SHA3-256", new sprddm(sprwr.spr_u2506_));
      spr_u2031_.put(sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Q4*X*M-"), new sprddm(sprwr.spr_u2247_));
      spr_u2031_.put(sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\rEv)p5w"), new sprddm(sprwr.spr_u2326_));
      spr_u2031_.put(sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("7U4R0*X+@/"), new sprddm(sprow.spr_u2022_));
   }

   public static String spr_u2524__u222F_/* $VF was: spr┤∯ */(sprlem sprlem) {
      String s;
      return (s = spr_u201D_.get(sprlem)) != null ? s : sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }
}
