package com.spire.presentation.packages;

import java.io.OutputStream;
import java.util.LinkedHashMap;
import java.util.Map;

public class sprslh {
   private final Map<String, String> spr_u2020_;
   private static final String[] spr_u2026_;
   private final sprfwl spr_u203C_;
   private static final String[] spr_u201D_;
   public String spr_u2031_;

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "Content-Type";
      astring[1] = sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("cVNMEWT\u0014dPSIOJIMIVN");
      astring[2] = "Content-Transfer-Encoding";
      astring[3] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u0001\u007f\u001at\u0000eCU\u000bb\rc\u0007a\u001ax\u0001\u007f");
      spr_u201D_ = astring;
      astring = new String[4];
      flag = true;
      astring[0] = sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "AIPUIZAMIVN\u0016PRCJ\u0017\u0014MPM\\\u001b\u0019NXM\\\u001d\u001bSTITE\u0017P\u000eM\u001b\u001b\u0019STITE\u0014T@P\\\u001d\\NOEUOIE]\r]AMA"
      );
      astring[1] = sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fe\u001ap\ry\u0003t\u0000eU1\bx\u0002t\u0000p\u0003tS3\u001d|\u0007|\u000b?\u001e&\u00033");
      astring[2] = "base64";
      astring[3] = sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u000ftite\u0019eWCKYIT\\D\u0019m\\SJA^E");
      spr_u2026_ = astring;
   }

   public sprslh spr_u2153__u233A_/* $VF was: spr⅓⌺ */(String s, String s1) {
      this.spr_u2020_.put(s, s1);
      return this;
   }

   public sprslh spr_u00A7__u233B_/* $VF was: spr§⌻ */(sprnpl sprnpl) {
      this.spr_u203C_.spr_u00A7__u233B_/* $VF was: spr§⌻ */(sprnpl);
      return this;
   }

   public sprslh spr_u253B__u21A1_/* $VF was: spr┻↡ */(int i) {
      this.spr_u203C_.spr_u253B__u21A1_/* $VF was: spr┻↡ */(i);
      return this;
   }

   public sprslh spr_u257C__u233A_/* $VF was: spr╼⌺ */(sprfz sprfz) {
      this.spr_u203C_.spr_u257C__u233A_/* $VF was: spr╼⌺ */(sprfz);
      return this;
   }

   public sprslh() {
      super();
      int j = 0;
      this.spr_u203C_ = new sprfwl();
      this.spr_u2020_ = new LinkedHashMap<>();
      this.spr_u2031_ = "base64";

      for (int i = 0; j != spr_u201D_.length; j = i) {
         this.spr_u2020_.put(spr_u201D_[i], spr_u2026_[i++]);
      }
   }

   public sprslh spr_u215F__u2339_/* $VF was: spr⅟⌹ */(sprak sprak) {
      this.spr_u203C_.spr_u215F__u2339_/* $VF was: spr⅟⌹ */(sprak);
      return this;
   }

   public com.spire.presentation.packages.sprjmh spr_u215E__u233A_(java.io.OutputStream arg0, com.spire.presentation.packages.sprmh arg1) {
      com.spire.presentation.packages.sprjmh recoveredValue2 = new com.spire.presentation.packages.sprjmh((com.spire.presentation.packages.sprslh)(this), (com.spire.presentation.packages.sprmh)(arg1), (java.io.OutputStream)((com.spire.presentation.packages.sprich.spr_u00B6__u233A_((java.io.OutputStream)(arg0)))), (com.spire.presentation.packages.sprpih)(null));
      return (com.spire.presentation.packages.sprjmh)(recoveredValue2);
   }

   public static com.spire.presentation.packages.sprfwl spr_u250E__u233A_(com.spire.presentation.packages.sprslh arg0) {
      com.spire.presentation.packages.sprfwl recoveredValue0 = ((com.spire.presentation.packages.sprslh)(arg0)).spr_u203C_;
      return (com.spire.presentation.packages.sprfwl)(recoveredValue0);
   }

   public static java.util.Map spr_u2528__u233A_(com.spire.presentation.packages.sprslh arg0) {
      java.util.Map recoveredValue0 = ((com.spire.presentation.packages.sprslh)(arg0)).spr_u2020_;
      return (java.util.Map)(recoveredValue0);
   }
}
