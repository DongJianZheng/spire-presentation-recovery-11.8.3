package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class sprckm extends sprqqe {
   public static final int spr_u00AE_ = 128;
   private byte spr_u00A9_;
   public static final int spr_u2019_ = 64;
   private sprlem spr_u00B6_;
   public static final int spr_u201C_ = 0;
   public static final sprlem spr_u2018_ = sprws.spr_u2013_.spr_uFE34__u21AE_/* $VF was: spr︴↮ */(DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("A_C_@_C"));
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 2;
   public static Map spr_u203C_ = new HashMap();
   public static final int spr_u201D_ = 192;
   public static sprbtm spr_u2031_ = new sprbtm();

   public sprlem spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u00B6_;
   }

   public static int spr_u2509__u2501_/* $VF was: spr┉━ */(String s) {
      Integer integer;
      if ((integer = (Integer)spr_u2031_.spr_u2528__u21C6_/* $VF was: spr┨⇆ */(s)) == null) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001c\u001a\u001c\u001e\u0005\u001fR\u0007\u0013\u001d\u0007\u0014R"))
               .append(s)
               .toString()
         );
      } else {
         return integer;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u00B6_);
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = this.spr_u00A9_;
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprjlm.spr_u2501__u2501_/* $VF was: spr━━ */(19, abyte));
      return sprjlm.spr_u2581__u2500_/* $VF was: spr▁─ */(76, new sprcen(sprrvm));
   }

   public sprckm(sprlem sprlem, int i) throws IOException {
      this.spr_u2042__u2501_/* $VF was: spr⁂━ */(sprlem);
      this.spr_u2525__u21C7_/* $VF was: spr┥⇇ */((byte)i);
   }

   public sprckm(sprnvm sprnvm) throws IOException {
      if (sprnvm.spr_u2476__u2013_/* $VF was: spr⑶– */(64, 76)) {
         this.spr_u2578__u2501_/* $VF was: spr╸━ */(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u25A4__u2501_/* $VF was: spr▤━ */(false, 16)));
      } else {
         throw new IllegalArgumentException(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dR:Y+S/R!F-XhS*V-_<\u001c!Rh\u007f-N<U+]<Y\u0000S$X-N\tI<T'N!F)H!S&"));
      }
   }

   static {
      spr_u203C_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(2), sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a}\f{|"));
      spr_u203C_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(1), DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 066A"));
      spr_u2031_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192), sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001e\u007f\t"));
      spr_u2031_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128), DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("6'-5=<7\"&81"));
      spr_u2031_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64), sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u001ec\u000es\u001ay\u0001{\u0006"));
      spr_u2031_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(0), DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("8!"));
   }

   public static String spr_u251F__u2501_/* $VF was: spr┟━ */(int i) {
      return (String)spr_u2031_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i));
   }

   public int spr_u251E__u21C6_/* $VF was: spr┞⇆ */() {
      return this.spr_u00A9_ & 0xFF;
   }

   private void spr_u2525__u21C7_(byte arg0) {
      this.spr_u00A9_ = arg0;
      return;
   }

   private void spr_u2042__u2501_(com.spire.presentation.packages.sprlem arg0) {
      this.spr_u00B6_ = arg0;
      return;
   }

   private void spr_u2578__u2501_(com.spire.presentation.packages.sprszm arg0) {
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprxgf recoveredValue1 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprxgf recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((java.lang.Object)(recoveredValue1) instanceof com.spire.presentation.packages.sprlem);
      if ((recoveredValue3 ? 1 : 0) == 0) {
         java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("R'\u001c\u0007U,\u001c!Rh\u007f-N<U+]<Y\u0000S$X-N\tI<T'N!F)H!S&"))))));
         throw recoveredValue7;
      } else {
         com.spire.presentation.packages.sprlem recoveredValue8 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue2));
         ((com.spire.presentation.packages.sprckm)(this)).spr_u00B6_ = recoveredValue8;
         com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprxgf recoveredValue10 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue9));
         com.spire.presentation.packages.sprxgf recoveredValue11 = recoveredValue10;
         boolean recoveredValue12 = ((java.lang.Object)(recoveredValue10) instanceof com.spire.presentation.packages.sprnvm);
         if (!((recoveredValue12 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprnvm recoveredValue13 = com.spire.presentation.packages.sprnvm.spr_u322C__u20DD__u2440_((java.lang.Object)(recoveredValue11), (int)(64), (int)(19));
            com.spire.presentation.packages.sprnvm recoveredValue14 = recoveredValue13;
            com.spire.presentation.packages.sprxgf recoveredValue15 = ((com.spire.presentation.packages.sprnvm)(recoveredValue14)).spr_u25A4__u2501_((boolean)(((0 & 1) != 0)), (int)(4));
            com.spire.presentation.packages.sproug recoveredValue16 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
            byte[] recoveredValue17 = ((com.spire.presentation.packages.sproug)(recoveredValue16)).spr_u222D__u21C6_();
            byte recoveredValue18 = recoveredValue17[0];
            ((com.spire.presentation.packages.sprckm)(this)).spr_u00A9_ = recoveredValue18;
            return;
         }
         java.lang.IllegalArgumentException recoveredValue22 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.data.table.DataColumn.spr_u2156__u201C_((java.lang.String)(("?\u001dQ\u0013\u0012\u0011\u0014\u0001\u0002R\u0003\u001b\u0016\u001a\u0005\u0001Q\u001b\u001fR2\u0017\u0003\u0006\u0018\u0011\u0010\u0006\u0014:\u001e\u001e\u0015\u0017\u00033\u0004\u0006\u0019\u001d\u0003\u001b\u000b\u0013\u0005\u001b\u001e\u001c"))))));
         throw recoveredValue22;
      }
   }
}
