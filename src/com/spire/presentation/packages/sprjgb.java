package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbbe;
import com.spire.presentation.packages.sprdg;
import com.spire.presentation.packages.sprfpf;
import com.spire.presentation.packages.sprm;
import com.spire.presentation.packages.sprmke;
import com.spire.presentation.packages.sproa;
import com.spire.presentation.packages.sprpva;
import com.spire.presentation.packages.sprq;
import com.spire.presentation.packages.sprqla;
import com.spire.presentation.packages.sprtzd;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
public class sprjgb implements sprq {
   public static final sprtzd spr_u2022_ = sprm.spr_u2520_;
   public static final sprtzd spr_u00AE_ = sprdg.spr_u2022_;
   private sproa spr_u00A9_;
   public static final sprtzd spr_u2019_ = sprm.spr_u21AE_;
   public static final sprtzd spr_u00B6_ = sprm.spr_u2528_;
   public static final sprtzd spr_u201C_ = sprm.spr_u201C_;
   public static final sprtzd spr_u2018_ = sprm.spr_u2513_;
   public static final sprtzd spr_u2020_ = sprdg.spr_u224C_;
   public static final sprtzd spr_u2026_ = sprdg.spr_u2019_;
   public static final sprtzd spr_u203C_ = sprm.spr_u251E_;
   private sprmke spr_u201D_;
   public static final sprtzd spr_u2031_ = sprm.spr_u246B_;

   public sprjgb(sprmke sprmke, sproa sproa) {
      this.spr_u201D_ = sprmke;
      this.spr_u00A9_ = sproa;
   }

   @Override
   public sprpva spr_u2023_/* $VF was: spr‣ */() throws sprqla {
      return this.spr_u00A9_ != null ? this.spr_u2530__u2042_/* $VF was: spr┰⁂ */(this.spr_u201D_, this.spr_u00A9_) : this.spr_u2530__u2042_/* $VF was: spr┰⁂ */(this.spr_u201D_, null);
   }

   private com.spire.presentation.packages.sprpva spr_u2530__u2042_(com.spire.presentation.packages.sprmke arg0, com.spire.presentation.packages.sproa arg1) throws com.spire.presentation.packages.sprqla {
      try {
         byte[] recoveredValue0 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2018_();
         byte[] recoveredValue1 = recoveredValue0;
         if (!(arg1 != null)) {
            com.spire.presentation.packages.sprpva recoveredValue4 = new com.spire.presentation.packages.sprpva((java.lang.String)(("PRIVATE KEY")), (byte[])(recoveredValue1));
            return (com.spire.presentation.packages.sprpva)(recoveredValue4);
         }
         java.io.ByteArrayOutputStream recoveredValue6 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue7 = recoveredValue6;
         java.io.OutputStream recoveredValue8 = ((com.spire.presentation.packages.sproa)(arg1)).spr_u2440_((java.io.OutputStream)(recoveredValue7));
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprmke)(arg0)).spr_u2018_();
         ((java.io.OutputStream)(recoveredValue8)).write((byte[])(recoveredValue9));
         ((java.io.OutputStream)(recoveredValue8)).close();
         com.spire.presentation.packages.sprbbe recoveredValue13 = new com.spire.presentation.packages.sprbbe((com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sproa)(arg1)).spr_u250C_())), (byte[])((((java.io.ByteArrayOutputStream)(recoveredValue7)).toByteArray())));
         com.spire.presentation.packages.sprbbe recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprpva recoveredValue18 = new com.spire.presentation.packages.sprpva((java.lang.String)(("ENCRYPTED PRIVATE KEY")), (byte[])((((com.spire.presentation.packages.sprbbe)(recoveredValue14)).spr_u2018_())));
         return (com.spire.presentation.packages.sprpva)(recoveredValue18);
      } catch (java.io.IOException recoveredValue19) {
         com.spire.presentation.packages.sprqla recoveredValue29 = new com.spire.presentation.packages.sprqla((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfpf.spr_u2156__u201C_((java.lang.String)(("v,b o'#6lbs0l!f1pbf,`-g'gbh'zbg#w#9b"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue19)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue19));
         throw recoveredValue29;
      }
   }
}
