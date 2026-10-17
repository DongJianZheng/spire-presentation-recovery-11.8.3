package com.spire.presentation.packages;


import com.spire.presentation.packages.sprboe;
import com.spire.presentation.packages.sprcle;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcoca;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprllm;
import com.spire.presentation.packages.sprmh;
import com.spire.presentation.packages.sprng;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprwr;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
public class sprelg implements sprng {
   public static final sprlem spr_u2023_ = sprdl.spr_u232E_;
   public static final sprlem spr_u2013_ = sprdl.spr_u21C7_;
   public static final sprddm spr_uFEFF__u2014_ = new sprddm(sprwr.spr_u201C_, sprpen.spr_u2031_);
   public static final sprddm spr_u00AC_ = new sprddm(sprwr.spr_uFEFF__u2014_, sprpen.spr_u2031_);
   public static final sprddm spr_uFE3B_ = new sprddm(sprdl.spr_u250C__uFEFF__u2014_, sprpen.spr_u2031_);
   public static final sprlem spr_u203B_ = sprwr.spr_u232D_;
   public static final sprddm spr_u00A7_ = new sprddm(sprwr.spr_u203B_, sprpen.spr_u2031_);
   private sprcom spr_u2046_;
   public static final sprlem spr_u2122_ = sprdl.spr_u21AE_;
   private sprmh spr_u2021_;
   public static final sprddm spr_u2022_ = new sprddm(sprqo.spr_u2031_, sprpen.spr_u2031_);
   public static final sprddm spr_u00AE_ = new sprddm(sprdl.spr_u2585_, sprpen.spr_u2031_);
   public static final sprlem spr_u00A9_ = sprdl.spr_u252F_;
   public static final sprddm spr_u2019_ = new sprddm(sprdl.spr_u2503_, sprpen.spr_u2031_);
   public static final sprddm spr_u00B6_ = new sprddm(sprdl.spr_u2247_, sprpen.spr_u2031_);
   public static final sprddm spr_u201C_ = new sprddm(sprdl.spr_u2526_, sprpen.spr_u2031_);
   public static final sprlem spr_u2018_ = sprwr.spr_u2503_;
   public static final sprlem spr_u2020_ = sprwr.spr_uFE3C_;
   public static final sprlem spr_u2026_ = sprdl.spr_u203C_;
   public static final sprlem spr_u203C_ = sprdl.spr_u2013_;
   public static final sprddm spr_u201D_ = new sprddm(sprwr.spr_u222C_, sprpen.spr_u2031_);
   public static final sprlem spr_u2031_ = sprdl.spr_u222F__uFEFF__u2014_;

   public sprelg(sprcom sprcom, sprmh sprmh) {
      this.spr_u2046_ = sprcom;
      this.spr_u2021_ = sprmh;
   }

   @Override
   public sprcle spr_u2023_/* $VF was: spr‣ */() throws sprboe {
      return this.spr_u2021_ != null ? this.spr_u252C__u232B_/* $VF was: spr┬⌫ */(this.spr_u2046_, this.spr_u2021_) : this.spr_u252C__u232B_/* $VF was: spr┬⌫ */(this.spr_u2046_, null);
   }

   private com.spire.presentation.packages.sprcle spr_u252C__u232B_(com.spire.presentation.packages.sprcom arg0, com.spire.presentation.packages.sprmh arg1) throws com.spire.presentation.packages.sprboe {
      try {
         byte[] recoveredValue0 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2018_();
         byte[] recoveredValue1 = recoveredValue0;
         if (!(arg1 != null)) {
            com.spire.presentation.packages.sprcle recoveredValue4 = new com.spire.presentation.packages.sprcle((java.lang.String)(("PRIVATE KEY")), (byte[])(recoveredValue1));
            return (com.spire.presentation.packages.sprcle)(recoveredValue4);
         }
         java.io.ByteArrayOutputStream recoveredValue6 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue7 = recoveredValue6;
         java.io.OutputStream recoveredValue8 = ((com.spire.presentation.packages.sprmh)(arg1)).spr_u2440_((java.io.OutputStream)(recoveredValue7));
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprcom)(arg0)).spr_u2018_();
         ((java.io.OutputStream)(recoveredValue8)).write((byte[])(recoveredValue9));
         ((java.io.OutputStream)(recoveredValue8)).close();
         com.spire.presentation.packages.sprllm recoveredValue13 = new com.spire.presentation.packages.sprllm((com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprmh)(arg1)).spr_u250C_())), (byte[])((((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray())));
         com.spire.presentation.packages.sprllm recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprcle recoveredValue18 = new com.spire.presentation.packages.sprcle((java.lang.String)(("ENCRYPTED PRIVATE KEY")), (byte[])((((com.spire.presentation.packages.sprllm)(recoveredValue14)).spr_u2018_())));
         return (com.spire.presentation.packages.sprcle)(recoveredValue18);
      } catch (java.io.IOException recoveredValue19) {
         com.spire.presentation.packages.sprboe recoveredValue29 = new com.spire.presentation.packages.sprboe((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcoca.spr_u2156__u201C_((java.lang.String)(("\u0001T\u0015X\u0018_TN\u001b\u001a\u0004H\u001bY\u0011I\u0007\u001a\u0011T\u0017U\u0010_\u0010\u001a\u001f_\r\u001a\u0010[\u0000[N\u001a"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue19)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue19));
         throw recoveredValue29;
      }
   }
}
